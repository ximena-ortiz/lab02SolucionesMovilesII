package G2;

import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class g extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public final transient InterfaceC0630i f646a;

    public g(InterfaceC0630i interfaceC0630i) {
        this.f646a = interfaceC0630i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f646a.toString();
    }
}
