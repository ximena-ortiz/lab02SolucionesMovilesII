package a2;

import Y1.AbstractC0218x;
import Y1.EnumC0207l;
/* renamed from: a2.o1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0292o1 {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0218x f3234a;

    /* renamed from: b  reason: collision with root package name */
    public EnumC0207l f3235b;

    /* renamed from: c  reason: collision with root package name */
    public final C0283l1 f3236c;
    public boolean d;

    public C0292o1(AbstractC0218x abstractC0218x, C0283l1 c0283l1) {
        EnumC0207l enumC0207l = EnumC0207l.d;
        this.d = false;
        this.f3234a = abstractC0218x;
        this.f3235b = enumC0207l;
        this.f3236c = c0283l1;
    }

    public static void a(C0292o1 c0292o1, EnumC0207l enumC0207l) {
        c0292o1.f3235b = enumC0207l;
        if (enumC0207l != EnumC0207l.f2499b && enumC0207l != EnumC0207l.f2500c) {
            if (enumC0207l == EnumC0207l.d) {
                c0292o1.d = false;
                return;
            }
            return;
        }
        c0292o1.d = true;
    }
}
