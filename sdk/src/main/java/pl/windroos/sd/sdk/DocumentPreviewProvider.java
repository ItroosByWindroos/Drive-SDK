package pl.windroos.sd.sdk;

/**
 * Extension point podglądu dokumentów (ADR 0003, BACKLOG_8 PLUG-2.1-BE).
 *
 * Provider deklaruje typ podglądu obsługiwany dla danego dokumentu (np.
 * {@code image}, {@code pdf}, {@code text} albo typ własny). Core wybiera
 * provider deterministycznie i ma fallback do wbudowanego podglądu, gdy
 * provider nie istnieje albo jest wyłączony. Renderowanie podglądu pozostaje
 * po stronie frontendu (jak dla typów wbudowanych).
 */
public interface DocumentPreviewProvider {

    /** Stabilny identyfikator providera, np. {@code simple-drive.markdown}. */
    String providerId();

    /** Czy provider obsługuje podgląd danego dokumentu (po MIME albo rozszerzeniu). */
    boolean supports(DocumentDescriptor document);

    /** Kanoniczny typ podglądu, np. {@code image}, {@code pdf}, {@code text} lub własny. */
    String previewType();
}
