package pl.windroos.sd.sdk;

/**
 * Editable representation of document content (public SDK).
 * For Markdown: contentType = text/markdown, text = raw Markdown.
 */
public record EditableContent(String contentType, String text) {
}
