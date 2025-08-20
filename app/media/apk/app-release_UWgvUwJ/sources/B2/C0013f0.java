package B2;

import java.util.concurrent.CancellationException;
/* renamed from: B2.f0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0013f0 extends CancellationException {

    /* renamed from: a  reason: collision with root package name */
    public final transient InterfaceC0011e0 f132a;

    public C0013f0(String str, Throwable th, InterfaceC0011e0 interfaceC0011e0) {
        super(str);
        this.f132a = interfaceC0011e0;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C0013f0) {
                C0013f0 c0013f0 = (C0013f0) obj;
                if (!kotlin.jvm.internal.i.a(c0013f0.getMessage(), getMessage()) || !kotlin.jvm.internal.i.a(c0013f0.f132a, this.f132a) || !kotlin.jvm.internal.i.a(c0013f0.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int i3;
        String message = getMessage();
        kotlin.jvm.internal.i.b(message);
        int hashCode = (this.f132a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            i3 = cause.hashCode();
        } else {
            i3 = 0;
        }
        return hashCode + i3;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f132a;
    }
}
