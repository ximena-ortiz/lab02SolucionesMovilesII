package c1;

import W0.K;
import Y1.AbstractC0201f;
import Y1.AbstractC0218x;
import Y1.b0;
import Y1.m0;
import a2.C0263f;
import com.google.protobuf.AbstractC0458a;
/* renamed from: c1.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0393k extends AbstractC0218x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ K f3734a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AbstractC0201f[] f3735b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0396n f3736c;

    public C0393k(C0396n c0396n, K k3, AbstractC0201f[] abstractC0201fArr) {
        this.f3736c = c0396n;
        this.f3734a = k3;
        this.f3735b = abstractC0201fArr;
    }

    @Override // Y1.AbstractC0218x
    public final void g(m0 m0Var, b0 b0Var) {
        try {
            K k3 = this.f3734a;
            ((C0263f) k3.f1819c).a(new E.g(25, k3, m0Var));
        } catch (Throwable th) {
            this.f3736c.f3747a.c(th);
        }
    }

    @Override // Y1.AbstractC0218x
    public final void h(b0 b0Var) {
        try {
            K k3 = this.f3734a;
            ((C0263f) k3.f1819c).a(new E.g(24, k3, b0Var));
        } catch (Throwable th) {
            this.f3736c.f3747a.c(th);
        }
    }

    @Override // Y1.AbstractC0218x
    public final void i(AbstractC0458a abstractC0458a) {
        try {
            K k3 = this.f3734a;
            int i3 = k3.f1818b + 1;
            ((C0263f) k3.f1819c).a(new E.a(k3, i3, 2, abstractC0458a));
            k3.f1818b = i3;
            this.f3735b[0].c(1);
        } catch (Throwable th) {
            this.f3736c.f3747a.c(th);
        }
    }

    @Override // Y1.AbstractC0218x
    public final void j() {
    }
}
