package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.google.protobuf.q0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0491q0 {

    /* renamed from: c  reason: collision with root package name */
    public static final C0491q0 f4558c = new C0491q0();

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f4560b = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final C0461b0 f4559a = new C0461b0(0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.protobuf.k0] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.google.protobuf.k0] */
    public final InterfaceC0500v0 a(Class cls) {
        C0477j0 B3;
        C0477j0 c0477j0;
        Class cls2;
        O.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f4560b;
        InterfaceC0500v0 interfaceC0500v0 = (InterfaceC0500v0) concurrentHashMap.get(cls);
        if (interfaceC0500v0 == null) {
            C0461b0 c0461b0 = this.f4559a;
            c0461b0.getClass();
            Class cls3 = AbstractC0502w0.f4583a;
            if (!G.class.isAssignableFrom(cls) && (cls2 = AbstractC0502w0.f4583a) != null && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            }
            C0494s0 b3 = ((C0459a0) c0461b0.f4486a).b(cls);
            if ((b3.d & 2) == 2) {
                boolean isAssignableFrom = G.class.isAssignableFrom(cls);
                AbstractC0458a abstractC0458a = b3.f4566a;
                if (isAssignableFrom) {
                    c0477j0 = new C0479k0(AbstractC0502w0.f4585c, AbstractC0507z.f4594a, abstractC0458a);
                } else {
                    I0 i02 = AbstractC0502w0.f4584b;
                    C0505y c0505y = AbstractC0507z.f4595b;
                    if (c0505y != null) {
                        c0477j0 = new C0479k0(i02, c0505y, abstractC0458a);
                    } else {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                }
                B3 = c0477j0;
            } else if (G.class.isAssignableFrom(cls)) {
                if (y.V.g(b3.d()) != 1) {
                    B3 = C0477j0.B(b3, AbstractC0483m0.f4529b, Y.f4468b, AbstractC0502w0.f4585c, AbstractC0507z.f4594a, AbstractC0471g0.f4500b);
                } else {
                    B3 = C0477j0.B(b3, AbstractC0483m0.f4529b, Y.f4468b, AbstractC0502w0.f4585c, null, AbstractC0471g0.f4500b);
                }
            } else if (y.V.g(b3.d()) != 1) {
                C0481l0 c0481l0 = AbstractC0483m0.f4528a;
                W w3 = Y.f4467a;
                I0 i03 = AbstractC0502w0.f4584b;
                C0505y c0505y2 = AbstractC0507z.f4595b;
                if (c0505y2 != null) {
                    B3 = C0477j0.B(b3, c0481l0, w3, i03, c0505y2, AbstractC0471g0.f4499a);
                } else {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
            } else {
                B3 = C0477j0.B(b3, AbstractC0483m0.f4528a, Y.f4467a, AbstractC0502w0.f4584b, null, AbstractC0471g0.f4499a);
            }
            InterfaceC0500v0 interfaceC0500v02 = (InterfaceC0500v0) concurrentHashMap.putIfAbsent(cls, B3);
            if (interfaceC0500v02 != null) {
                return interfaceC0500v02;
            }
            return B3;
        }
        return interfaceC0500v0;
    }
}
