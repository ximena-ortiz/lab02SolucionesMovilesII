package c;

import k2.C0602e;
import y.C0837B;
/* loaded from: classes.dex */
public final class v implements InterfaceC0370c {

    /* renamed from: a  reason: collision with root package name */
    public final C0837B f3660a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x f3661b;

    public v(x xVar, C0837B onBackPressedCallback) {
        kotlin.jvm.internal.i.e(onBackPressedCallback, "onBackPressedCallback");
        this.f3661b = xVar;
        this.f3660a = onBackPressedCallback;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [u2.a, kotlin.jvm.internal.h] */
    @Override // c.InterfaceC0370c
    public final void cancel() {
        x xVar = this.f3661b;
        C0602e c0602e = xVar.f3664b;
        C0837B c0837b = this.f3660a;
        c0602e.remove(c0837b);
        if (kotlin.jvm.internal.i.a(xVar.f3665c, c0837b)) {
            c0837b.a();
            xVar.f3665c = null;
        }
        c0837b.f5964b.remove(this);
        ?? r02 = c0837b.f5965c;
        if (r02 != 0) {
            r02.invoke();
        }
        c0837b.f5965c = null;
    }
}
