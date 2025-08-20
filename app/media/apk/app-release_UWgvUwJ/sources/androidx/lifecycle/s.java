package androidx.lifecycle;
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public EnumC0336l f3404a;

    /* renamed from: b  reason: collision with root package name */
    public p f3405b;

    public final void a(r rVar, EnumC0335k enumC0335k) {
        EnumC0336l a3 = enumC0335k.a();
        EnumC0336l state1 = this.f3404a;
        kotlin.jvm.internal.i.e(state1, "state1");
        if (a3.compareTo(state1) < 0) {
            state1 = a3;
        }
        this.f3404a = state1;
        this.f3405b.l(rVar, enumC0335k);
        this.f3404a = a3;
    }
}
