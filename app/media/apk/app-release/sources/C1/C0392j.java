package c1;

import Y1.AbstractC0218x;
import Y1.C0204i;
import Y1.W;
import Y1.Y;
import Y1.b0;
import java.util.BitSet;
/* renamed from: c1.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0392j extends AbstractC0218x {

    /* renamed from: c  reason: collision with root package name */
    public static final W f3731c;
    public static final W d;

    /* renamed from: a  reason: collision with root package name */
    public final U0.d f3732a;

    /* renamed from: b  reason: collision with root package name */
    public final U0.a f3733b;

    static {
        C0204i c0204i = b0.d;
        BitSet bitSet = Y.d;
        f3731c = new W("Authorization", c0204i);
        d = new W("x-firebase-appcheck", c0204i);
    }

    public C0392j(U0.d dVar, U0.a aVar) {
        this.f3732a = dVar;
        this.f3733b = aVar;
    }
}
