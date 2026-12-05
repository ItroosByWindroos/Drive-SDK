package pl.windroos.sd.sdk;

/**
 * Edytowalna reprezentacja treści dokumentu (publiczne SDK).
 * Dla Markdowna: contentType = text/markdown, text = surowy Markdown.
 */
public record EditableContent(String contentType, String text) {
}
