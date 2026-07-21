package com.xrbpowered.snippets;

import static com.xrbpowered.snippets.HtmlSnippets.closeHtmlTag;
import static com.xrbpowered.snippets.HtmlSnippets.openHtmlTag;
import static com.xrbpowered.snippets.SnippetList.concat;

import com.xrbpowered.snippets.SnippetContext.MarkdownSnippetContext;

public class FormatSnippets {

	FormatSnippets() {
	}

	// TODO list, numList, quote, image, table

	public static Snippet bold(Object t) {
		return wrapInline("b", "**", t);
	}

	public static Snippet italic(Object t) {
		return wrapInline("i", "_", t);
	}

	public static Snippet code(Snippet t) {
		return wrapInline("code", "`", t);
	}

	public static Snippet code(String s) {
		return wrapInline("code", "`", HtmlEscape.codeSnippet(s));
	}

	public static Snippet par(Object t) {
		return wrapBlock("p", null, null, t, false);
	}

	public static Snippet codeBlock(Snippet t) {
		return wrapBlock("pre", "```", "```", t, true);
	}

	public static Snippet codeBlock(String s) {
		return wrapBlock("pre", "```", "```", HtmlEscape.codeSnippet(s), true);
	}

	public static Snippet header1(Object t) {
		return wrapBlock("h1", "# ", null, t, false);
	}

	public static Snippet header2(Object t) {
		return wrapBlock("h2", "## ", null, t, false);
	}

	public static Snippet header3(Object t) {
		return wrapBlock("h3", "### ", null, t, false);
	}

	public static Snippet header4(Object t) {
		return wrapBlock("h4", "#### ", null, t, false);
	}

	public static Snippet header5(Object t) {
		return wrapBlock("h5", "##### ", null, t, false);
	}

	public static Snippet link(Object href, Object mref, Object t) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				SnippetFlavor flavor = ctx.getFlavor();
				switch(flavor) {
					case HTML:
						openHtmlTag(ctx, concat(" href=\"", href, "\""), "a");
						break;
					case MARKDOWN:
						if(mref != null)
							ctx.append("[");
						break;
					case PLAIN:
						break;
				}

				build(ctx, t);

				switch(flavor) {
					case HTML:
						closeHtmlTag(ctx, "a");
						break;
					case MARKDOWN:
						if(mref != null) {
							ctx.append("](");
							build(ctx, mref);
							ctx.append(")");
						}
						break;
					case PLAIN:
						break;
				}
			}
		};
	}

	public static Snippet link(Object href, Object t) {
		return link(href, href, t);
	}

	public static final Snippet BR = new Snippet() {
		@Override
		public void build(SnippetContext ctx) {
			switch(ctx.flavor) {
				case HTML:
					ctx.append("<br>");
					break;
				case MARKDOWN:
					ctx.append("  ");
					ctx.newline();
					break;
				case PLAIN:
					ctx.newline();
					break;
			}
		}
	};

	private static Snippet wrapInline(String tag, String md, Object t) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				SnippetFlavor flavor = ctx.getFlavor();
				switch(flavor) {
					case HTML:
						openHtmlTag(ctx, tag);
						break;
					case MARKDOWN:
						if(md != null)
							ctx.append(md);
						break;
					case PLAIN:
						break;
				}

				build(ctx, t);

				switch(flavor) {
					case HTML:
						closeHtmlTag(ctx, tag);
						break;
					case MARKDOWN:
						if(md != null)
							ctx.append(md);
						break;
					case PLAIN:
						break;
				}
			}
		};
	}

	private static Snippet wrapBlock(String tag, String mdOpen, String mdClose, Object t, boolean innerNewlines) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				SnippetFlavor flavor = ctx.getFlavor();
				switch(flavor) {
					case HTML:
						openHtmlTag(ctx, tag);
						break;
					case MARKDOWN:
						((MarkdownSnippetContext) ctx).paragraph();
						if(mdOpen != null)
							ctx.append(mdOpen);
						break;
					case PLAIN:
						break;
				}

				if(innerNewlines && flavor != SnippetFlavor.PLAIN)
					ctx.newline();
				build(ctx, t);
				if(innerNewlines && flavor != SnippetFlavor.PLAIN)
					ctx.newline();

				switch(flavor) {
					case HTML:
						closeHtmlTag(ctx, tag);
						ctx.newline();
						break;
					case MARKDOWN:
						if(mdClose != null)
							ctx.append(mdClose);
						((MarkdownSnippetContext) ctx).paragraph();
						break;
					case PLAIN:
						ctx.newline();
						break;
				}
			}
		};
	}

}
