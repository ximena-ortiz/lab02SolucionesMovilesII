package d2;

import java.util.Arrays;
/* renamed from: d2.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0524d {

    /* renamed from: a  reason: collision with root package name */
    public final L2.d f4705a;

    /* renamed from: c  reason: collision with root package name */
    public int f4707c;

    /* renamed from: e  reason: collision with root package name */
    public int f4708e;

    /* renamed from: b  reason: collision with root package name */
    public C0522b[] f4706b = new C0522b[8];
    public int d = 7;

    public C0524d(L2.d dVar) {
        this.f4705a = dVar;
    }

    public final void a(C0522b c0522b) {
        int i3;
        int i4 = c0522b.f4697c;
        if (i4 > 4096) {
            Arrays.fill(this.f4706b, (Object) null);
            this.d = this.f4706b.length - 1;
            this.f4707c = 0;
            this.f4708e = 0;
            return;
        }
        int i5 = (this.f4708e + i4) - 4096;
        if (i5 > 0) {
            int length = this.f4706b.length - 1;
            int i6 = 0;
            while (true) {
                i3 = this.d;
                if (length < i3 || i5 <= 0) {
                    break;
                }
                int i7 = this.f4706b[length].f4697c;
                i5 -= i7;
                this.f4708e -= i7;
                this.f4707c--;
                i6++;
                length--;
            }
            C0522b[] c0522bArr = this.f4706b;
            int i8 = i3 + 1;
            System.arraycopy(c0522bArr, i8, c0522bArr, i8 + i6, this.f4707c);
            this.d += i6;
        }
        int i9 = this.f4707c + 1;
        C0522b[] c0522bArr2 = this.f4706b;
        if (i9 > c0522bArr2.length) {
            C0522b[] c0522bArr3 = new C0522b[c0522bArr2.length * 2];
            System.arraycopy(c0522bArr2, 0, c0522bArr3, c0522bArr2.length, c0522bArr2.length);
            this.d = this.f4706b.length - 1;
            this.f4706b = c0522bArr3;
        }
        int i10 = this.d;
        this.d = i10 - 1;
        this.f4706b[i10] = c0522b;
        this.f4707c++;
        this.f4708e += i4;
    }

    public final void b(L2.f fVar) {
        c(fVar.b(), 127, 0);
        fVar.l(this.f4705a, fVar.b());
    }

    public final void c(int i3, int i4, int i5) {
        L2.d dVar = this.f4705a;
        if (i3 < i4) {
            dVar.o(i3 | i5);
            return;
        }
        dVar.o(i5 | i4);
        int i6 = i3 - i4;
        while (i6 >= 128) {
            dVar.o(128 | (i6 & 127));
            i6 >>>= 7;
        }
        dVar.o(i6);
    }
}
