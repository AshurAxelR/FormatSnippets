package com.xrbpowered.snippets;

import java.io.PrintStream;

public abstract class SnippetOutput {

	protected String newline;

	public SnippetOutput() {
		setSystemNewline(true);
	}

	public final String getNewline() {
		return newline;
	}

	public final SnippetOutput setNewline(String newline) {
		this.newline = newline;
		return this;
	}

	public final SnippetOutput setSystemNewline(boolean system) {
		return setNewline(system ? System.lineSeparator() : "\n");
	}

	@Override
	public String toString() {
		return getResult();
	}

	public SnippetOutput newline() {
		append(System.lineSeparator());
		return this;
	}

	public abstract SnippetOutput append(char ch);
	public abstract SnippetOutput append(String s);
	public abstract String getResult();

	public static class StringBuilderOutput extends SnippetOutput {
		private final StringBuilder sb = new StringBuilder();

		@Override
		public StringBuilderOutput append(char ch) {
			sb.append(ch);
			return this;
		}

		@Override
		public StringBuilderOutput append(String s) {
			sb.append(s);
			return this;
		}

		@Override
		public String getResult() {
			return sb.toString();
		}
	}

	public static class PrintStreamOutput extends SnippetOutput {
		private final PrintStream out;

		public PrintStreamOutput(PrintStream out) {
			this.out = out;
		}

		@Override
		public PrintStreamOutput append(char ch) {
			out.print(ch);
			return this;
		}

		@Override
		public PrintStreamOutput append(String s) {
			out.print(s);
			return this;
		}

		@Override
		public String getResult() {
			return null;
		}
	}

}
