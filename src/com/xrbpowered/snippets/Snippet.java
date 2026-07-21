package com.xrbpowered.snippets;

public abstract class Snippet {

	public abstract void build(SnippetContext ctx);

	@Override
	public String toString() {
		return toPlaintext();
	}

	public String toString(SnippetFlavor flavor) {
		SnippetContext ctx = SnippetContext.forFlavor(flavor);
		build(ctx);
		return ctx.toString();
	}

	public String toHtml() {
		return toString(SnippetFlavor.HTML);
	}

	public String toMarkdown() {
		return toString(SnippetFlavor.MARKDOWN);
	}

	public String toPlaintext() {
		return toString(SnippetFlavor.PLAIN);
	}

	public static final Snippet NEWLINE = new Snippet() {
		@Override
		public void build(SnippetContext ctx) {
			ctx.newline();
		}
	};

	public static Snippet inFlavor(SnippetFlavor flavor, Object tyes, Object tno) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				if(ctx.getFlavor() == flavor)
					build(ctx, tyes);
				else if(tno != null)
					build(ctx, tno);
			}
		};
	}

	public static Snippet inFlavor(SnippetFlavor flavor, Object t) {
		return inFlavor(flavor, t, null);
	}

	public static Snippet lazy(SnippetProvider provider) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				Snippet snip = provider.makeSnippet();
				if(snip != null)
					snip.build(ctx);
			}
		};
	}

	public static Snippet literal(String str) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				ctx.append(str);
			}
		};
	}

	public static Snippet escape(String str) {
		return HtmlEscape.snippet(str);
	}

	public static Snippet escapeCode(String str) {
		return HtmlEscape.codeSnippet(str);
	}

	public static void build(SnippetContext ctx, Object t) {
		if(t == null)
			return;
		if(t instanceof String str)
			ctx.append(str);
		else if(t instanceof Snippet snip)
			snip.build(ctx);
		else if(t instanceof SnippetProvider provider) {
			Snippet snip = provider.makeSnippet();
			if(snip != null)
				snip.build(ctx);
		}
		else
			ctx.append(t.toString());
	}
}
