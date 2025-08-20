package X0;

import com.google.protobuf.AbstractC0482m;
import java.math.RoundingMode;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class b extends AbstractC0708h {
    public final /* synthetic */ int d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ c f2239e;

    public /* synthetic */ b(c cVar, int i3) {
        this.d = i3;
        this.f2239e = cVar;
    }

    @Override // p0.AbstractC0708h
    public final void b0(AbstractC0482m abstractC0482m) {
        switch (this.d) {
            case 0:
                e eVar = this.f2239e.f2240a;
                for (int i3 = 0; i3 < abstractC0482m.size(); i3++) {
                    eVar.b(abstractC0482m.h(i3));
                }
                eVar.d((byte) 0);
                eVar.d((byte) 1);
                return;
            default:
                e eVar2 = this.f2239e.f2240a;
                for (int i4 = 0; i4 < abstractC0482m.size(); i4++) {
                    eVar2.c(abstractC0482m.h(i4));
                }
                eVar2.e((byte) 0);
                eVar2.e((byte) 1);
                return;
        }
    }

    @Override // p0.AbstractC0708h
    public final void c0(double d) {
        long j3;
        long j4;
        switch (this.d) {
            case 0:
                e eVar = this.f2239e.f2240a;
                long doubleToLongBits = Double.doubleToLongBits(d);
                if (doubleToLongBits < 0) {
                    j3 = -1;
                } else {
                    j3 = Long.MIN_VALUE;
                }
                long j5 = doubleToLongBits ^ j3;
                int r3 = AbstractC0832d.r(64 - Long.numberOfLeadingZeros(j5), 8, RoundingMode.UP);
                eVar.a(r3 + 1);
                byte[] bArr = eVar.f2245a;
                int i3 = eVar.f2246b;
                int i4 = i3 + 1;
                eVar.f2246b = i4;
                bArr[i3] = (byte) r3;
                int i5 = i4 + r3;
                while (true) {
                    i5--;
                    int i6 = eVar.f2246b;
                    if (i5 >= i6) {
                        eVar.f2245a[i5] = (byte) (255 & j5);
                        j5 >>>= 8;
                    } else {
                        eVar.f2246b = i6 + r3;
                        return;
                    }
                }
            default:
                e eVar2 = this.f2239e.f2240a;
                long doubleToLongBits2 = Double.doubleToLongBits(d);
                if (doubleToLongBits2 < 0) {
                    j4 = -1;
                } else {
                    j4 = Long.MIN_VALUE;
                }
                long j6 = doubleToLongBits2 ^ j4;
                int r4 = AbstractC0832d.r(64 - Long.numberOfLeadingZeros(j6), 8, RoundingMode.UP);
                eVar2.a(r4 + 1);
                byte[] bArr2 = eVar2.f2245a;
                int i7 = eVar2.f2246b;
                int i8 = i7 + 1;
                eVar2.f2246b = i8;
                bArr2[i7] = (byte) (~r4);
                int i9 = i8 + r4;
                while (true) {
                    i9--;
                    int i10 = eVar2.f2246b;
                    if (i9 >= i10) {
                        eVar2.f2245a[i9] = (byte) (~(255 & j6));
                        j6 >>>= 8;
                    } else {
                        eVar2.f2246b = i10 + r4;
                        return;
                    }
                }
        }
    }

    @Override // p0.AbstractC0708h
    public final void d0() {
        switch (this.d) {
            case 0:
                e eVar = this.f2239e.f2240a;
                eVar.d((byte) -1);
                eVar.d((byte) -1);
                return;
            default:
                e eVar2 = this.f2239e.f2240a;
                eVar2.e((byte) -1);
                eVar2.e((byte) -1);
                return;
        }
    }

    @Override // p0.AbstractC0708h
    public final void e0(long j3) {
        switch (this.d) {
            case 0:
                this.f2239e.f2240a.f(j3);
                return;
            default:
                this.f2239e.f2240a.f(~j3);
                return;
        }
    }

    @Override // p0.AbstractC0708h
    public final void f0(String str) {
        switch (this.d) {
            case 0:
                e eVar = this.f2239e.f2240a;
                int length = str.length();
                int i3 = 0;
                while (i3 < length) {
                    char charAt = str.charAt(i3);
                    if (charAt < 128) {
                        eVar.b((byte) charAt);
                    } else if (charAt < 2048) {
                        eVar.b((byte) ((charAt >>> 6) | 960));
                        eVar.b((byte) ((charAt & '?') | 128));
                    } else if (charAt >= 55296 && 57343 >= charAt) {
                        int codePointAt = Character.codePointAt(str, i3);
                        i3++;
                        eVar.b((byte) ((codePointAt >>> 18) | 240));
                        eVar.b((byte) (((codePointAt >>> 12) & 63) | 128));
                        eVar.b((byte) (((codePointAt >>> 6) & 63) | 128));
                        eVar.b((byte) ((codePointAt & 63) | 128));
                    } else {
                        eVar.b((byte) ((charAt >>> '\f') | 480));
                        eVar.b((byte) (((charAt >>> 6) & 63) | 128));
                        eVar.b((byte) ((charAt & '?') | 128));
                    }
                    i3++;
                }
                eVar.d((byte) 0);
                eVar.d((byte) 1);
                return;
            default:
                e eVar2 = this.f2239e.f2240a;
                int length2 = str.length();
                int i4 = 0;
                while (i4 < length2) {
                    char charAt2 = str.charAt(i4);
                    if (charAt2 < 128) {
                        eVar2.c((byte) charAt2);
                    } else if (charAt2 < 2048) {
                        eVar2.c((byte) ((charAt2 >>> 6) | 960));
                        eVar2.c((byte) ((charAt2 & '?') | 128));
                    } else if (charAt2 >= 55296 && 57343 >= charAt2) {
                        int codePointAt2 = Character.codePointAt(str, i4);
                        i4++;
                        eVar2.c((byte) ((codePointAt2 >>> 18) | 240));
                        eVar2.c((byte) (((codePointAt2 >>> 12) & 63) | 128));
                        eVar2.c((byte) (((codePointAt2 >>> 6) & 63) | 128));
                        eVar2.c((byte) ((codePointAt2 & 63) | 128));
                    } else {
                        eVar2.c((byte) ((charAt2 >>> '\f') | 480));
                        eVar2.c((byte) (((charAt2 >>> 6) & 63) | 128));
                        eVar2.c((byte) ((charAt2 & '?') | 128));
                    }
                    i4++;
                }
                eVar2.e((byte) 0);
                eVar2.e((byte) 1);
                return;
        }
    }
}
