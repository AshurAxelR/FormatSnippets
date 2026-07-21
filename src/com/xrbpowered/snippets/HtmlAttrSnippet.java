package com.xrbpowered.snippets;

public class HtmlAttrSnippet extends Snippet {

	private final String name;
	private final Object v;

	private HtmlAttrSnippet nextAttr;

	public HtmlAttrSnippet(String name, Object v) {
		this.name = name;
		this.v = v;
		this.nextAttr = null;
	}

	@Override
	public void build(SnippetContext ctx) {
		ctx.append(" ");
		ctx.append(name);
		ctx.append("=\"");
		build(ctx, v);
		ctx.append("\"");

		if(nextAttr != null)
			nextAttr.build(ctx);
	}

	public HtmlAttrSnippet next(HtmlAttrSnippet next) {
		this.nextAttr = next;
		return this;
	}

	public HtmlAttrSnippet next(String name, Object v) {
		this.nextAttr = new HtmlAttrSnippet(name, v);
		return this;
	}

	public static HtmlAttrSnippet attr(String name, Object v) {
		return new HtmlAttrSnippet(name, v);
	}

	public static HtmlAttrSnippet styleAttr(Object... styles) {
		return new HtmlAttrSnippet("style", new Snippet() {
			@Override
			public void build(SnippetContext ctx) {
				boolean first = true;
				boolean name = true;
				for(Object s : styles) {
					if(name) {
						if(!first)
							ctx.append(";");
						first = false;
						build(ctx, s);
						ctx.append(":");
					}
					else
						build(ctx, s);
					name = !name;
				}
			}
		});
	}

	public static HtmlAttrSnippet classAttr(Object cls) {
		return new HtmlAttrSnippet("class", cls);
	}

}
