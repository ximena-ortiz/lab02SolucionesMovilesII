package l2;

import java.io.Serializable;
import u2.p;
/* renamed from: l2.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0631j implements InterfaceC0630i, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final C0631j f5426a = new Object();

    @Override // l2.InterfaceC0630i
    public final InterfaceC0628g get(InterfaceC0629h key) {
        kotlin.jvm.internal.i.e(key, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0630i minusKey(InterfaceC0629h key) {
        kotlin.jvm.internal.i.e(key, "key");
        return this;
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0630i plus(InterfaceC0630i context) {
        kotlin.jvm.internal.i.e(context, "context");
        return context;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // l2.InterfaceC0630i
    public final Object fold(Object obj, p pVar) {
        return obj;
    }
}
