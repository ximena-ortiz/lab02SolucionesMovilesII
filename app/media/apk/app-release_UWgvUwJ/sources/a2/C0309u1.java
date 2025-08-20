package a2;

import Y1.AbstractC0200e;
import a.AbstractC0221a;
import java.util.Map;
/* renamed from: a2.u1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0309u1 extends Y1.O {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f3298a;

    static {
        boolean z3;
        if (!AbstractC0221a.o(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) && Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST"))) {
            z3 = true;
        } else {
            z3 = false;
        }
        f3298a = z3;
    }

    @Override // Y1.O
    public String a() {
        return "pick_first";
    }

    @Override // Y1.O
    public int b() {
        return 5;
    }

    @Override // Y1.O
    public boolean c() {
        return true;
    }

    @Override // Y1.O
    public final Y1.N d(AbstractC0200e abstractC0200e) {
        if (f3298a) {
            return new C0295p1(abstractC0200e);
        }
        return new C0306t1(abstractC0200e);
    }

    @Override // Y1.O
    public Y1.f0 e(Map map) {
        try {
            return new Y1.f0(new C0300r1(AbstractC0323z0.b(map, "shuffleAddressList")));
        } catch (RuntimeException e3) {
            Y1.m0 f3 = Y1.m0.f2532n.f(e3);
            return new Y1.f0(f3.g("Failed parsing configuration for " + a()));
        }
    }
}
