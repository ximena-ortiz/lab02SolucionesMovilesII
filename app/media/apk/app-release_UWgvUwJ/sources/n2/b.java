package n2;

import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class b implements InterfaceC0625d {

    /* renamed from: a  reason: collision with root package name */
    public static final b f5524a = new Object();

    @Override // l2.InterfaceC0625d
    public final InterfaceC0630i getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // l2.InterfaceC0625d
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
