package com.xrbpowered.snippets;

public class SnippetContext extends SnippetOutput {

	protected final SnippetOutput out;
	protected final SnippetFlavor flavor;

	protected SnippetContext(SnippetFlavor flavor, SnippetOutput out) {
		this.flavor = flavor;
		this.out = out;
	}

	public SnippetFlavor getFlavor() {
		return flavor;
	}

	@Override
	public String getResult() {
		return out.getResult();
	}

	@Override
	public SnippetContext append(String s) {
		out.append(s);
		return this;
	}

	@Override
	public SnippetContext append(char ch) {
		out.append(ch);
		return this;
	}

	public static class MarkdownSnippetContext extends SnippetContext {
		private boolean lastInline;
		private boolean html;

		protected MarkdownSnippetContext(SnippetOutput out) {
			super(SnippetFlavor.MARKDOWN, out);
			this.lastInline = true;
			this.html = false;
		}

		@Override
		public SnippetFlavor getFlavor() {
			return html ? SnippetFlavor.HTML : SnippetFlavor.MARKDOWN;
		}

		public boolean forceHtml(boolean html) {
			boolean prev = this.html;
			this.html = html;
			return prev;
		}

		public void paragraph() {
			if(lastInline && !html) {
				newline();
				newline();
			}
			lastInline = false;
		}

		@Override
		public SnippetContext append(String s) {
			out.append(s);
			lastInline = true;
			return this;
		}

		@Override
		public SnippetContext append(char ch) {
			out.append(ch);
			lastInline = true;
			return this;
		}

	}

	public static SnippetContext forFlavor(SnippetFlavor flavor, SnippetOutput out) {
		switch(flavor) {
			case MARKDOWN:
				return new MarkdownSnippetContext(out);
			default:
				return new SnippetContext(flavor, out);
		}
	}

	public static SnippetContext forFlavor(SnippetFlavor flavor) {
		return forFlavor(flavor, new SnippetOutput.StringBuilderOutput());
	}

}
