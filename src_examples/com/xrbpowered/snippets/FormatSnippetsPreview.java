package com.xrbpowered.snippets;

import static com.xrbpowered.snippets.FormatSnippets.*;
import static com.xrbpowered.snippets.HtmlAttrSnippet.styleAttr;
import static com.xrbpowered.snippets.HtmlSnippets.*;
import static com.xrbpowered.snippets.Snippet.*;
import static com.xrbpowered.snippets.SnippetList.concat;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.io.FileNotFoundException;
import java.io.PrintStream;

import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.event.HyperlinkEvent.EventType;
import javax.swing.text.MutableAttributeSet;
import javax.swing.text.html.HTML;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;

public class FormatSnippetsPreview {

	private static final Color PREVIEW_BG = new Color(0xffffe0);
	private static final Color GRAY = new Color(0xaaaaaa);
	private static final Color GRAY_BG = new Color(0xeeeeee);

	private static Snippet generateOutput() {
		SnippetList html = startHtmlBody();

		html.append(header1("FormatSnippets Demo"));

		html.append(header2("Basic formatting"));
		html.append(par(concat("This is a paragraph. Text can be ", bold("bold"), " or ", italic("italic"), ", or ", bold(italic("both")), ".")));
		html.append(par(concat("This is another paragraph. ", link("test-link", null, "This link"), " will appear only in HTML output, while this ",
				link("https://google.com", "link to Google"), " will appear in both HTML and markdown.")));
		html.append(par(concat("Coloured text is formatted using HTML ", code("<span>"), " tag: ", color(GRAY, "gray text"), ".")));
		html.append(par(concat("This is a paragraph", BR, " with a line break.")));

		html.append(header3("Code blocks"));
		html.append(codeBlock("Pre-formatted block of code provided as a String.\n" +
				"Escaping <b>HTML</b> tags."));
		html.append(codeBlock(concat("If the the contents of a code block is a Snippet", NEWLINE,
				"<b>HTML</b> tags are not escaped automatically,", NEWLINE,
				"which is fine for Markdown but may break HTML output.", NEWLINE,
				"Use escapeCode() to explicitly ", escapeCode("<i>escape</i>"), " these.")));

		html.append(header2("Forced HTML"));
		html.append(tagBlock("p", concat("This paragraph is created explicitly using HTML ", code("<p>"),
				" tag. In this case any internal ", italic("formatting"), " is also forced into ", bold("HTML"), " tags in markdown.")));
		html.append(tagBlock("p", styleAttr("text-align", "center"), concat("Explicit HTML tags can be used to apply CSS styles like ", code("text-align"), ".")));
		html.append(div(styleAttr("background-color", COLOR_VALUES.get(GRAY_BG), "padding", "8px"), concat("Methods ", code("span()"),
				" and ", code("div()"), "  automatically force HTML context.")));
		html.append(par(concat("The rendering can be conditioned to a specific type of output. Now we are rendering ",
				bold(inFlavor(SnippetFlavor.HTML, "HTML", inFlavor(SnippetFlavor.MARKDOWN, "Markdown", "plain text"))), ".")));
		html.append(inFlavor(SnippetFlavor.HTML, par("This paragraph only appears in HTML output.")));

		html.append(header2("Lazy snippets"));
		html.append(lazy(() -> par(concat("Since snippets are constructed as an in-memory data structure," +
				" it can be beneficial to delay their construction until needed using ", code("lazy()"), " method."))));

		return html;
	}

	private static void viewHtml(Snippet output) {
		JFrame frame = new JFrame("View HTML");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JTabbedPane tabs = new JTabbedPane();
		tabs.setPreferredSize(new Dimension(900, 800));

		JEditorPane view = new JEditorPane();
		view.setEditable(false);
		view.setContentType("text/html");
		view.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);
		view.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 17));
		view.setBackground(PREVIEW_BG);

		// set up css rules
		HTMLEditorKit htmlKit = new HTMLEditorKit();
		StyleSheet css = htmlKit.getStyleSheet();
		css.addRule("body {margin: 8}");
		css.addRule("a {color:#0066cc; text-decoration: underline}");
		css.addRule("code {font-size: 100%}");
		view.setEditorKit(htmlKit);

		view.addHyperlinkListener((e) -> {
			if(e.getEventType() == EventType.ACTIVATED) {
				MutableAttributeSet a = (MutableAttributeSet) e.getSourceElement().getAttributes().getAttribute(HTML.Tag.A);
				String href = a.getAttribute(HTML.Attribute.HREF).toString();
				System.out.printf("> Linked clicked: %s%n", href);
			}
		});

		view.setText(output.toHtml());
		tabs.addTab("HTML preview", new JScrollPane(view, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED));

		JTextArea md = new JTextArea();
		md.setEditable(false);
		md.setLineWrap(true);
		md.setWrapStyleWord(true);
		md.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 17));
		md.setText(output.toMarkdown());
		tabs.addTab("Raw markdown", new JScrollPane(md, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED));

		JTextArea plain = new JTextArea();
		plain.setEditable(false);
		plain.setLineWrap(true);
		plain.setWrapStyleWord(true);
		plain.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 17));
		plain.setText(output.toPlaintext());
		tabs.addTab("Plain text", new JScrollPane(plain, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED));

		frame.setContentPane(tabs);
		frame.pack();
		// frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame.setVisible(true);
	}

	public static void main(String[] args) {
		System.setProperty("sun.java2d.uiScale", "1.0");

		Snippet output = generateOutput();

		try(PrintStream out = new PrintStream("preview.md")) {
			output.build(SnippetContext.forFlavor(SnippetFlavor.MARKDOWN,
					new SnippetOutput.PrintStreamOutput(out).setSystemNewline(false)));
		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
		}

		viewHtml(output);
	}

}
