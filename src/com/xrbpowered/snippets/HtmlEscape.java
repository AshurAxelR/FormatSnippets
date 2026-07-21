package com.xrbpowered.snippets;

public class HtmlEscape {

	private HtmlEscape() {
	}

	public static SnippetOutput escape(SnippetOutput ctx, String str) {
		int len = str.length();
		for(int i = 0; i < len; i++) {
			char ch = str.charAt(i);
			switch(ch) {
				case '&':
					ctx.append("&amp;");
					break;
				case '<':
					ctx.append("&lt;");
					break;
				case '>':
					ctx.append("&gt;");
					break;
				case '\"':
					ctx.append("&quot;");
					break;
				case '\'':
					ctx.append("&#39;");
					break;
				default:
					ctx.append(ch);
					break;
			}
		}
		return ctx;
	}

	public static String escape(String str) {
		return escape(new SnippetOutput.StringBuilderOutput(), str).getResult();
	}

	public static Snippet snippet(String str) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				if(ctx.getFlavor() == SnippetFlavor.PLAIN)
					ctx.append(str);
				else
					HtmlEscape.escape(ctx, str);
			}
		};
	}

	public static Snippet codeSnippet(String str) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				if(ctx.getFlavor() != SnippetFlavor.HTML)
					ctx.append(str);
				else
					HtmlEscape.escape(ctx, str);
			}
		};
	}
}
