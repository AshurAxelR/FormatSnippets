package com.xrbpowered.snippets;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class SnippetList extends Snippet {
	private final List<Object> ts = new ArrayList<>();

	public SnippetList append(Object t) {
		ts.add(t);
		return this;
	}

	@Override
	public void build(SnippetContext ctx) {
		for(Object t : ts)
			build(ctx, t);
	}

	public static Snippet concat(Object... ts) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				for(Object t : ts)
					build(ctx, t);
			}
		};
	}

	public static Snippet concat(Collection<?> ts) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				for(Object t : ts)
					build(ctx, t);
			}
		};
	}

	public static Snippet join(Object delimiter, Object... ts) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				boolean next = false;
				for(Object t : ts) {
					if(next)
						build(ctx, delimiter);
					build(ctx, t);
					next = true;
				}
			}
		};
	}

	public static Snippet join(Object delimiter, Collection<?> ts) {
		return new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				boolean next = false;
				for(Object t : ts) {
					if(next)
						build(ctx, delimiter);
					build(ctx, t);
					next = true;
				}
			}
		};
	}

}
