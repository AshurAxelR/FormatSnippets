package com.xrbpowered.snippets;

import static com.xrbpowered.snippets.HtmlAttrSnippet.styleAttr;

import java.awt.Color;

import com.xrbpowered.snippets.SnippetContext.MarkdownSnippetContext;

public class HtmlSnippets extends FormatSnippets {

	public static final ValueCache<Color, String> COLOR_VALUES = new ValueCache<>() {
		@Override
		public String create(Color color) {
			return String.format("#%06x", color.getRGB() & 0xffffff);
		}
	};

	HtmlSnippets() {
	}

	public static SnippetList startHtml() {
		return new SnippetList() {
			@Override
			public void build(SnippetContext ctx) {
				if(ctx.getFlavor() == SnippetFlavor.HTML)
					ctx.append("<html>");
				super.build(ctx);
			}
		};
	}

	public static SnippetList startHtmlBody() {
		return new SnippetList() {
			@Override
			public void build(SnippetContext ctx) {
				if(ctx.getFlavor() == SnippetFlavor.HTML) {
					ctx.append("<html><body>");
					ctx.newline();
				}
				super.build(ctx);
			}
		};
	}

	public static Snippet html(Object t) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				boolean html = false;
				if(ctx instanceof MarkdownSnippetContext mdCtx)
					html = mdCtx.forceHtml(true);
				build(ctx, t);
				if(ctx instanceof MarkdownSnippetContext mdCtx)
					mdCtx.forceHtml(html);
			}
		};
	}

	public static Snippet color(Color color, Object t) {
		return tag("span", styleAttr("color", COLOR_VALUES.get(color)), t);
	}

	public static Snippet span(HtmlAttrSnippet attributes, Object t) {
		return tag("span", attributes, t);
	}

	public static Snippet div(HtmlAttrSnippet attributes, Object t) {
		return tagBlock("div", attributes, t);
	}

	public static Snippet tag(String tag, Object t) {
		return tag(tag, null, t);
	}

	public static Snippet tagBlock(String tag, Object t) {
		return tagBlock(tag, null, t);
	}

	public static Snippet tag(String tag, HtmlAttrSnippet attributes, Object t) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				boolean html = false;
				SnippetFlavor flavor = ctx.getFlavor();
				switch(flavor) {
					case HTML:
					case MARKDOWN:
						if(ctx instanceof MarkdownSnippetContext mdCtx)
							html = mdCtx.forceHtml(true);
						openHtmlTag(ctx, attributes, tag);
						break;
					case PLAIN:
						break;
				}

				build(ctx, t);

				switch(flavor) {
					case MARKDOWN:
					case HTML:
						closeHtmlTag(ctx, tag);
						if(ctx instanceof MarkdownSnippetContext mdCtx)
							mdCtx.forceHtml(html);
						break;
					case PLAIN:
						break;
				}
			}
		};
	}

	public static Snippet tagBlock(String tag, HtmlAttrSnippet attributes, Object t) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				boolean html = false;
				SnippetFlavor flavor = ctx.getFlavor();
				switch(flavor) {
					case HTML:
					case MARKDOWN:
						if(ctx instanceof MarkdownSnippetContext mdCtx) {
							mdCtx.paragraph();
							html = mdCtx.forceHtml(true);
						}
						openHtmlTag(ctx, attributes, tag);
						break;
					case PLAIN:
						break;
				}

				build(ctx, t);

				switch(flavor) {
					case MARKDOWN:
					case HTML:
						closeHtmlTag(ctx, tag);
						if(ctx instanceof MarkdownSnippetContext mdCtx) {
							mdCtx.forceHtml(html);
							mdCtx.paragraph();
						}
						break;
					case PLAIN:
						break;
				}
			}
		};
	}

	static void openHtmlTag(SnippetContext ctx, Snippet attributes, String tag) {
		ctx.append("<");
		ctx.append(tag);
		if(attributes != null)
			attributes.build(ctx);
		ctx.append(">");
	}

	static void openHtmlTag(SnippetContext ctx, String tag) {
		ctx.append("<");
		ctx.append(tag);
		ctx.append(">");
	}

	static void closeHtmlTag(SnippetContext ctx, String tag) {
		ctx.append("</");
		ctx.append(tag);
		ctx.append(">");
	}

}
