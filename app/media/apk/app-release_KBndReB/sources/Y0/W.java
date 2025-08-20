package Y0;

import com.google.protobuf.AbstractC0482m;
import java.util.Objects;
/* loaded from: classes.dex */
public final class W {

    /* renamed from: a  reason: collision with root package name */
    public final W0.I f2319a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2320b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2321c;
    public final A d;

    /* renamed from: e  reason: collision with root package name */
    public final Z0.n f2322e;

    /* renamed from: f  reason: collision with root package name */
    public final Z0.n f2323f;

    /* renamed from: g  reason: collision with root package name */
    public final AbstractC0482m f2324g;

    /* renamed from: h  reason: collision with root package name */
    public final Integer f2325h;

    public W(W0.I i3, int i4, long j3, A a3, Z0.n nVar, Z0.n nVar2, AbstractC0482m abstractC0482m, Integer num) {
        i3.getClass();
        this.f2319a = i3;
        this.f2320b = i4;
        this.f2321c = j3;
        this.f2323f = nVar2;
        this.d = a3;
        nVar.getClass();
        this.f2322e = nVar;
        abstractC0482m.getClass();
        this.f2324g = abstractC0482m;
        this.f2325h = num;
    }

    public final W a(AbstractC0482m abstractC0482m, Z0.n nVar) {
        return new W(this.f2319a, this.f2320b, this.f2321c, this.d, nVar, this.f2323f, abstractC0482m, null);
    }

    public final W b(long j3) {
        return new W(this.f2319a, this.f2320b, j3, this.d, this.f2322e, this.f2323f, this.f2324g, this.f2325h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || W.class != obj.getClass()) {
            return false;
        }
        W w3 = (W) obj;
        if (this.f2319a.equals(w3.f2319a) && this.f2320b == w3.f2320b && this.f2321c == w3.f2321c && this.d.equals(w3.d) && this.f2322e.equals(w3.f2322e) && this.f2323f.equals(w3.f2323f) && this.f2324g.equals(w3.f2324g) && Objects.equals(this.f2325h, w3.f2325h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.d.hashCode();
        int hashCode2 = this.f2322e.f2662a.hashCode();
        int hashCode3 = this.f2323f.f2662a.hashCode();
        int hashCode4 = this.f2324g.hashCode();
        return Objects.hashCode(this.f2325h) + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (((((this.f2319a.hashCode() * 31) + this.f2320b) * 31) + ((int) this.f2321c)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TargetData{target=" + this.f2319a + ", targetId=" + this.f2320b + ", sequenceNumber=" + this.f2321c + ", purpose=" + this.d + ", snapshotVersion=" + this.f2322e + ", lastLimboFreeSnapshotVersion=" + this.f2323f + ", resumeToken=" + this.f2324g + ", expectedCount=" + this.f2325h + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public W(W0.I r11, int r12, long r13, Y0.A r15) {
        /*
            r10 = this;
            Z0.n r7 = Z0.n.f2661b
            com.google.protobuf.l r8 = c1.C0381D.f3691s
            r9 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r5 = r15
            r6 = r7
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.W.<init>(W0.I, int, long, Y0.A):void");
    }
}
