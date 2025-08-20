package androidx.constraintlayout.core.parser;
/* loaded from: classes3.dex */
public class CLParsingException extends Exception {
    private final String mElementClass;
    private final int mLineNumber;
    private final String mReason;

    public CLParsingException(String str, CLElement cLElement) {
        this.mReason = str;
        if (cLElement != null) {
            this.mElementClass = cLElement.getStrClass();
            this.mLineNumber = cLElement.getLine();
            return;
        }
        this.mElementClass = "unknown";
        this.mLineNumber = 0;
    }

    public String reason() {
        String str = this.mReason;
        String str2 = this.mElementClass;
        int i = this.mLineNumber;
        return str + " (" + str2 + " at line " + i + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        int hashCode = hashCode();
        String reason = reason();
        return "CLParsingException (" + hashCode + ") : " + reason;
    }
}
