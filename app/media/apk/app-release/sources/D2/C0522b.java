package d2;

import W0.z;
import w0.AbstractC0822g;
/* renamed from: d2.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0522b {
    public static final L2.f d;

    /* renamed from: e  reason: collision with root package name */
    public static final L2.f f4691e;

    /* renamed from: f  reason: collision with root package name */
    public static final L2.f f4692f;

    /* renamed from: g  reason: collision with root package name */
    public static final L2.f f4693g;

    /* renamed from: h  reason: collision with root package name */
    public static final L2.f f4694h;

    /* renamed from: a  reason: collision with root package name */
    public final L2.f f4695a;

    /* renamed from: b  reason: collision with root package name */
    public final L2.f f4696b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4697c;

    static {
        L2.f fVar = L2.f.d;
        d = AbstractC0822g.d(":status");
        f4691e = AbstractC0822g.d(":method");
        f4692f = AbstractC0822g.d(":path");
        f4693g = AbstractC0822g.d(":scheme");
        f4694h = AbstractC0822g.d(":authority");
        AbstractC0822g.d(":host");
        AbstractC0822g.d(":version");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0522b(L2.f fVar, String str) {
        this(fVar, AbstractC0822g.d(str));
        L2.f fVar2 = L2.f.d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0522b)) {
            return false;
        }
        C0522b c0522b = (C0522b) obj;
        if (!this.f4695a.equals(c0522b.f4695a) || !this.f4696b.equals(c0522b.f4696b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f4696b.hashCode() + ((this.f4695a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return z.g(this.f4695a.k(), ": ", this.f4696b.k());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0522b(String str, String str2) {
        this(AbstractC0822g.d(str), AbstractC0822g.d(str2));
        L2.f fVar = L2.f.d;
    }

    public C0522b(L2.f fVar, L2.f fVar2) {
        this.f4695a = fVar;
        this.f4696b = fVar2;
        this.f4697c = fVar2.b() + fVar.b() + 32;
    }
}
