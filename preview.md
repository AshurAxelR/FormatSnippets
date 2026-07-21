

# FormatSnippets Demo

## Basic formatting

This is a paragraph. Text can be **bold** or _italic_, or **_both_**.

This is another paragraph. This link will appear only in HTML output, while this [link to Google](https://google.com) will appear in both HTML and markdown.

Coloured text is formatted using HTML `<span>` tag: <span style="color:#aaaaaa">gray text</span>.

This is a paragraph  
 with a line break.

### Code blocks

```
Pre-formatted block of code provided as a String.
Escaping <b>HTML</b> tags.
```

```
If the the contents of a code block is a Snippet
<b>HTML</b> tags are not escaped automatically,
which is fine for Markdown but may break HTML output.
Use escapeCode() to explicitly <i>escape</i> these.
```

## Forced HTML

<p>This paragraph is created explicitly using HTML <code>&lt;p&gt;</code> tag. In this case any internal <i>formatting</i> is also forced into <b>HTML</b> tags in markdown.</p>

<p style="text-align:center">Explicit HTML tags can be used to apply CSS styles like <code>text-align</code>.</p>

<div style="background-color:#eeeeee;padding:8px">Methods <code>span()</code> and <code>div()</code>  automatically force HTML context.</div>

The rendering can be conditioned to a specific type of output. Now we are rendering **Markdown**.

## Lazy snippets

Since snippets are constructed as an in-memory data structure, it can be beneficial to delay their construction until needed using `lazy()` method.

