package d2;

import C1.AbstractC0046i;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import y.V;
/* renamed from: d2.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0529i implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final L2.h f4723a;

    /* renamed from: b  reason: collision with root package name */
    public final L2.d f4724b;

    /* renamed from: c  reason: collision with root package name */
    public final C0524d f4725c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f4726e;

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, L2.d] */
    public C0529i(L2.h hVar) {
        this.f4723a = hVar;
        ?? obj = new Object();
        this.f4724b = obj;
        this.f4725c = new C0524d(obj);
        this.d = 16384;
    }

    public final void a(int i3, int i4, byte b3, byte b4) {
        Logger logger = C0530j.f4727a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(AbstractC0527g.a(false, i3, i4, b3, b4));
        }
        int i5 = this.d;
        if (i4 <= i5) {
            if ((Integer.MIN_VALUE & i3) == 0) {
                L2.h hVar = this.f4723a;
                hVar.e((i4 >>> 16) & 255);
                hVar.e((i4 >>> 8) & 255);
                hVar.e(i4 & 255);
                hVar.e(b3 & 255);
                hVar.e(b4 & 255);
                hVar.f(i3 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
                return;
            }
            Locale locale = Locale.US;
            throw new IllegalArgumentException(V.d(i3, "reserved bit set: "));
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(AbstractC0046i.d("FRAME_SIZE_ERROR length > ", i5, i4, ": "));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f4726e = true;
        this.f4723a.close();
    }

    public final void d(boolean z3, int i3, ArrayList arrayList) {
        byte b3;
        byte b4;
        int i4;
        int i5;
        if (!this.f4726e) {
            C0524d c0524d = this.f4725c;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                C0522b c0522b = (C0522b) arrayList.get(i6);
                L2.f i7 = c0522b.f4695a.i();
                Integer num = (Integer) AbstractC0525e.f4711c.get(i7);
                L2.f fVar = c0522b.f4696b;
                if (num != null) {
                    int intValue = num.intValue();
                    i5 = intValue + 1;
                    if (i5 >= 2 && i5 <= 7) {
                        C0522b[] c0522bArr = AbstractC0525e.f4710b;
                        if (c0522bArr[intValue].f4696b.equals(fVar)) {
                            i4 = i5;
                        } else if (c0522bArr[i5].f4696b.equals(fVar)) {
                            i5 = intValue + 2;
                            i4 = i5;
                        }
                    }
                    i4 = i5;
                    i5 = -1;
                } else {
                    i4 = -1;
                    i5 = -1;
                }
                if (i5 == -1) {
                    int i8 = c0524d.d + 1;
                    while (true) {
                        C0522b[] c0522bArr2 = c0524d.f4706b;
                        if (i8 >= c0522bArr2.length) {
                            break;
                        }
                        if (c0522bArr2[i8].f4695a.equals(i7)) {
                            if (c0524d.f4706b[i8].f4696b.equals(fVar)) {
                                i5 = (i8 - c0524d.d) + AbstractC0525e.f4710b.length;
                                break;
                            } else if (i4 == -1) {
                                i4 = (i8 - c0524d.d) + AbstractC0525e.f4710b.length;
                            }
                        }
                        i8++;
                    }
                }
                if (i5 != -1) {
                    c0524d.c(i5, 127, 128);
                } else if (i4 == -1) {
                    c0524d.f4705a.o(64);
                    c0524d.b(i7);
                    c0524d.b(fVar);
                    c0524d.a(c0522b);
                } else {
                    L2.f prefix = AbstractC0525e.f4709a;
                    i7.getClass();
                    kotlin.jvm.internal.i.e(prefix, "prefix");
                    if (i7.h(prefix, prefix.f911a.length) && !C0522b.f4694h.equals(i7)) {
                        c0524d.c(i4, 15, 0);
                        c0524d.b(fVar);
                    } else {
                        c0524d.c(i4, 63, 64);
                        c0524d.b(fVar);
                        c0524d.a(c0522b);
                    }
                }
            }
            L2.d dVar = this.f4724b;
            long j3 = dVar.f910b;
            int min = (int) Math.min(this.d, j3);
            long j4 = min;
            int i9 = (j3 > j4 ? 1 : (j3 == j4 ? 0 : -1));
            if (i9 == 0) {
                b3 = 4;
            } else {
                b3 = 0;
            }
            if (z3) {
                b3 = (byte) (b3 | 1);
            }
            a(i3, min, (byte) 1, b3);
            L2.h hVar = this.f4723a;
            hVar.c(dVar, j4);
            if (i9 > 0) {
                long j5 = j3 - j4;
                while (j5 > 0) {
                    int min2 = (int) Math.min(this.d, j5);
                    long j6 = min2;
                    j5 -= j6;
                    if (j5 == 0) {
                        b4 = 4;
                    } else {
                        b4 = 0;
                    }
                    a(i3, min2, (byte) 9, b4);
                    hVar.c(dVar, j6);
                }
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
