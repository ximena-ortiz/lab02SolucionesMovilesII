package a2;

import Y1.AbstractC0203h;
import x0.AbstractC0832d;
/* renamed from: a2.a0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0249a0 extends C0277j1 {

    /* renamed from: b  reason: collision with root package name */
    public boolean f3061b;

    /* renamed from: c  reason: collision with root package name */
    public final Y1.m0 f3062c;
    public final EnumC0313w d;

    /* renamed from: e  reason: collision with root package name */
    public final AbstractC0203h[] f3063e;

    public C0249a0(Y1.m0 m0Var, EnumC0313w enumC0313w, AbstractC0203h[] abstractC0203hArr) {
        AbstractC0832d.d("error must not be OK", !m0Var.e());
        this.f3062c = m0Var;
        this.d = enumC0313w;
        this.f3063e = abstractC0203hArr;
    }

    @Override // a2.C0277j1, a2.InterfaceC0310v
    public final void e(j1.c cVar) {
        cVar.j(this.f3062c, "error");
        cVar.j(this.d, "progress");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [Y1.b0, java.lang.Object] */
    @Override // a2.C0277j1, a2.InterfaceC0310v
    public final void m(InterfaceC0316x interfaceC0316x) {
        AbstractC0832d.l("already started", !this.f3061b);
        this.f3061b = true;
        AbstractC0203h[] abstractC0203hArr = this.f3063e;
        int length = abstractC0203hArr.length;
        int i3 = 0;
        while (true) {
            Y1.m0 m0Var = this.f3062c;
            if (i3 < length) {
                abstractC0203hArr[i3].m(m0Var);
                i3++;
            } else {
                interfaceC0316x.C(m0Var, this.d, new Object());
                return;
            }
        }
    }

    public C0249a0(Y1.m0 m0Var, AbstractC0203h[] abstractC0203hArr) {
        this(m0Var, EnumC0313w.f3302a, abstractC0203hArr);
    }
}
