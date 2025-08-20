package io.github.centrifugal.centrifuge;
/* loaded from: classes6.dex */
public class ErrorEvent {
    private final Throwable exception;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ErrorEvent(Throwable th) {
        this.exception = th;
    }

    public Throwable getException() {
        return this.exception;
    }
}
