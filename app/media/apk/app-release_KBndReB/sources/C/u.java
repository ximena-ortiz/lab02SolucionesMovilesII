package c;

import androidx.lifecycle.AbstractC0337m;
import androidx.lifecycle.EnumC0335k;
import y.C0837B;
/* loaded from: classes.dex */
public final class u implements androidx.lifecycle.p, InterfaceC0370c {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0337m f3657a;

    /* renamed from: b  reason: collision with root package name */
    public final C0837B f3658b;

    /* renamed from: c  reason: collision with root package name */
    public v f3659c;
    public final /* synthetic */ x d;

    public u(x xVar, AbstractC0337m lifecycle, C0837B onBackPressedCallback) {
        kotlin.jvm.internal.i.e(lifecycle, "lifecycle");
        kotlin.jvm.internal.i.e(onBackPressedCallback, "onBackPressedCallback");
        this.d = xVar;
        this.f3657a = lifecycle;
        this.f3658b = onBackPressedCallback;
        lifecycle.a(this);
    }

    @Override // c.InterfaceC0370c
    public final void cancel() {
        this.f3657a.b(this);
        this.f3658b.f5964b.remove(this);
        v vVar = this.f3659c;
        if (vVar != null) {
            vVar.cancel();
        }
        this.f3659c = null;
    }

    @Override // androidx.lifecycle.p
    public final void l(androidx.lifecycle.r rVar, EnumC0335k enumC0335k) {
        if (enumC0335k == EnumC0335k.ON_START) {
            x xVar = this.d;
            C0837B onBackPressedCallback = this.f3658b;
            kotlin.jvm.internal.i.e(onBackPressedCallback, "onBackPressedCallback");
            xVar.f3664b.addLast(onBackPressedCallback);
            v vVar = new v(xVar, onBackPressedCallback);
            onBackPressedCallback.f5964b.add(vVar);
            xVar.c();
            onBackPressedCallback.f5965c = new w(0, xVar, x.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1);
            this.f3659c = vVar;
        } else if (enumC0335k == EnumC0335k.ON_STOP) {
            v vVar2 = this.f3659c;
            if (vVar2 != null) {
                vVar2.cancel();
            }
        } else if (enumC0335k == EnumC0335k.ON_DESTROY) {
            cancel();
        }
    }
}
