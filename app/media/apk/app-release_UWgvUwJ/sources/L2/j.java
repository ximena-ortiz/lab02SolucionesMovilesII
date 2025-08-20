package L2;

import k2.AbstractC0603f;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f921a;

    /* renamed from: b  reason: collision with root package name */
    public int f922b;

    /* renamed from: c  reason: collision with root package name */
    public int f923c;
    public boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f924e;

    /* renamed from: f  reason: collision with root package name */
    public j f925f;

    /* renamed from: g  reason: collision with root package name */
    public j f926g;

    public j() {
        this.f921a = new byte[8192];
        this.f924e = true;
        this.d = false;
    }

    public final j a() {
        j jVar = this.f925f;
        if (jVar == this) {
            jVar = null;
        }
        j jVar2 = this.f926g;
        kotlin.jvm.internal.i.b(jVar2);
        jVar2.f925f = this.f925f;
        j jVar3 = this.f925f;
        kotlin.jvm.internal.i.b(jVar3);
        jVar3.f926g = this.f926g;
        this.f925f = null;
        this.f926g = null;
        return jVar;
    }

    public final void b(j segment) {
        kotlin.jvm.internal.i.e(segment, "segment");
        segment.f926g = this;
        segment.f925f = this.f925f;
        j jVar = this.f925f;
        kotlin.jvm.internal.i.b(jVar);
        jVar.f926g = segment;
        this.f925f = segment;
    }

    public final j c() {
        this.d = true;
        return new j(this.f921a, this.f922b, this.f923c, true);
    }

    public final void d(j sink, int i3) {
        kotlin.jvm.internal.i.e(sink, "sink");
        if (sink.f924e) {
            int i4 = sink.f923c;
            int i5 = i4 + i3;
            byte[] bArr = sink.f921a;
            if (i5 > 8192) {
                if (!sink.d) {
                    int i6 = sink.f922b;
                    if (i5 - i6 <= 8192) {
                        AbstractC0603f.N(bArr, 0, bArr, i6, i4);
                        sink.f923c -= sink.f922b;
                        sink.f922b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            int i7 = sink.f923c;
            int i8 = this.f922b;
            AbstractC0603f.N(this.f921a, i7, bArr, i8, i8 + i3);
            sink.f923c += i3;
            this.f922b += i3;
            return;
        }
        throw new IllegalStateException("only owner can write");
    }

    public j(byte[] data, int i3, int i4, boolean z3) {
        kotlin.jvm.internal.i.e(data, "data");
        this.f921a = data;
        this.f922b = i3;
        this.f923c = i4;
        this.d = z3;
        this.f924e = false;
    }
}
