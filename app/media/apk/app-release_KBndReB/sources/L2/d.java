package L2;

import W0.z;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import k2.AbstractC0603f;
import p0.AbstractC0708h;
import y.V;
/* loaded from: classes.dex */
public final class d implements o, ReadableByteChannel, e, Cloneable, ByteChannel {

    /* renamed from: a  reason: collision with root package name */
    public j f909a;

    /* renamed from: b  reason: collision with root package name */
    public long f910b;

    public final long a() {
        long j3 = this.f910b;
        if (j3 == 0) {
            return 0L;
        }
        j jVar = this.f909a;
        kotlin.jvm.internal.i.b(jVar);
        j jVar2 = jVar.f926g;
        kotlin.jvm.internal.i.b(jVar2);
        int i3 = jVar2.f923c;
        if (i3 < 8192 && jVar2.f924e) {
            j3 -= i3 - jVar2.f922b;
        }
        return j3;
    }

    @Override // L2.o
    public final long b(d dVar, long j3) {
        if (j3 >= 0) {
            long j4 = this.f910b;
            if (j4 == 0) {
                return -1L;
            }
            if (j3 > j4) {
                j3 = j4;
            }
            dVar.c(this, j3);
            return j3;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
    }

    @Override // L2.m
    public final void c(d source, long j3) {
        j jVar;
        j jVar2;
        j b3;
        int i3;
        kotlin.jvm.internal.i.e(source, "source");
        if (source != this) {
            AbstractC0708h.e(source.f910b, 0L, j3);
            while (j3 > 0) {
                j jVar3 = source.f909a;
                kotlin.jvm.internal.i.b(jVar3);
                int i4 = jVar3.f923c;
                kotlin.jvm.internal.i.b(source.f909a);
                int i5 = (j3 > (i4 - jVar.f922b) ? 1 : (j3 == (i4 - jVar.f922b) ? 0 : -1));
                int i6 = 0;
                if (i5 < 0) {
                    j jVar4 = this.f909a;
                    if (jVar4 != null) {
                        jVar2 = jVar4.f926g;
                    } else {
                        jVar2 = null;
                    }
                    if (jVar2 != null && jVar2.f924e) {
                        long j4 = jVar2.f923c + j3;
                        if (jVar2.d) {
                            i3 = 0;
                        } else {
                            i3 = jVar2.f922b;
                        }
                        if (j4 - i3 <= 8192) {
                            j jVar5 = source.f909a;
                            kotlin.jvm.internal.i.b(jVar5);
                            jVar5.d(jVar2, (int) j3);
                            source.f910b -= j3;
                            this.f910b += j3;
                            return;
                        }
                    }
                    j jVar6 = source.f909a;
                    kotlin.jvm.internal.i.b(jVar6);
                    int i7 = (int) j3;
                    if (i7 > 0 && i7 <= jVar6.f923c - jVar6.f922b) {
                        if (i7 >= 1024) {
                            b3 = jVar6.c();
                        } else {
                            b3 = k.b();
                            int i8 = jVar6.f922b;
                            AbstractC0603f.N(jVar6.f921a, 0, b3.f921a, i8, i8 + i7);
                        }
                        b3.f923c = b3.f922b + i7;
                        jVar6.f922b += i7;
                        j jVar7 = jVar6.f926g;
                        kotlin.jvm.internal.i.b(jVar7);
                        jVar7.b(b3);
                        source.f909a = b3;
                    } else {
                        throw new IllegalArgumentException("byteCount out of range");
                    }
                }
                j jVar8 = source.f909a;
                kotlin.jvm.internal.i.b(jVar8);
                long j5 = jVar8.f923c - jVar8.f922b;
                source.f909a = jVar8.a();
                j jVar9 = this.f909a;
                if (jVar9 == null) {
                    this.f909a = jVar8;
                    jVar8.f926g = jVar8;
                    jVar8.f925f = jVar8;
                } else {
                    j jVar10 = jVar9.f926g;
                    kotlin.jvm.internal.i.b(jVar10);
                    jVar10.b(jVar8);
                    j jVar11 = jVar8.f926g;
                    if (jVar11 != jVar8) {
                        kotlin.jvm.internal.i.b(jVar11);
                        if (jVar11.f924e) {
                            int i9 = jVar8.f923c - jVar8.f922b;
                            j jVar12 = jVar8.f926g;
                            kotlin.jvm.internal.i.b(jVar12);
                            int i10 = 8192 - jVar12.f923c;
                            j jVar13 = jVar8.f926g;
                            kotlin.jvm.internal.i.b(jVar13);
                            if (!jVar13.d) {
                                j jVar14 = jVar8.f926g;
                                kotlin.jvm.internal.i.b(jVar14);
                                i6 = jVar14.f922b;
                            }
                            if (i9 <= i10 + i6) {
                                j jVar15 = jVar8.f926g;
                                kotlin.jvm.internal.i.b(jVar15);
                                jVar8.d(jVar15, i9);
                                jVar8.a();
                                k.a(jVar8);
                            }
                        }
                    } else {
                        throw new IllegalStateException("cannot compact");
                    }
                }
                source.f910b -= j5;
                this.f910b += j5;
                j3 -= j5;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, L2.d] */
    public final Object clone() {
        ?? obj = new Object();
        if (this.f910b != 0) {
            j jVar = this.f909a;
            kotlin.jvm.internal.i.b(jVar);
            j c3 = jVar.c();
            obj.f909a = c3;
            c3.f926g = c3;
            c3.f925f = c3;
            for (j jVar2 = jVar.f925f; jVar2 != jVar; jVar2 = jVar2.f925f) {
                j jVar3 = c3.f926g;
                kotlin.jvm.internal.i.b(jVar3);
                kotlin.jvm.internal.i.b(jVar2);
                jVar3.b(jVar2.c());
            }
            obj.f910b = this.f910b;
        }
        return obj;
    }

    public final byte d(long j3) {
        AbstractC0708h.e(this.f910b, j3, 1L);
        j jVar = this.f909a;
        if (jVar != null) {
            long j4 = this.f910b;
            if (j4 - j3 < j3) {
                while (j4 > j3) {
                    jVar = jVar.f926g;
                    kotlin.jvm.internal.i.b(jVar);
                    j4 -= jVar.f923c - jVar.f922b;
                }
                return jVar.f921a[(int) ((jVar.f922b + j3) - j4)];
            }
            long j5 = 0;
            while (true) {
                int i3 = jVar.f923c;
                int i4 = jVar.f922b;
                long j6 = (i3 - i4) + j5;
                if (j6 <= j3) {
                    jVar = jVar.f925f;
                    kotlin.jvm.internal.i.b(jVar);
                    j5 = j6;
                } else {
                    return jVar.f921a[(int) ((i4 + j3) - j5)];
                }
            }
        } else {
            kotlin.jvm.internal.i.b(null);
            throw null;
        }
    }

    public final int e(byte[] sink, int i3, int i4) {
        kotlin.jvm.internal.i.e(sink, "sink");
        AbstractC0708h.e(sink.length, i3, i4);
        j jVar = this.f909a;
        if (jVar == null) {
            return -1;
        }
        int min = Math.min(i4, jVar.f923c - jVar.f922b);
        int i5 = jVar.f922b;
        AbstractC0603f.N(jVar.f921a, i3, sink, i5, i5 + min);
        int i6 = jVar.f922b + min;
        jVar.f922b = i6;
        this.f910b -= min;
        if (i6 == jVar.f923c) {
            this.f909a = jVar.a();
            k.a(jVar);
        }
        return min;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d) {
                long j3 = this.f910b;
                d dVar = (d) obj;
                if (j3 == dVar.f910b) {
                    if (j3 != 0) {
                        j jVar = this.f909a;
                        kotlin.jvm.internal.i.b(jVar);
                        j jVar2 = dVar.f909a;
                        kotlin.jvm.internal.i.b(jVar2);
                        int i3 = jVar.f922b;
                        int i4 = jVar2.f922b;
                        long j4 = 0;
                        while (j4 < this.f910b) {
                            long min = Math.min(jVar.f923c - i3, jVar2.f923c - i4);
                            long j5 = 0;
                            while (j5 < min) {
                                int i5 = i3 + 1;
                                byte b3 = jVar.f921a[i3];
                                int i6 = i4 + 1;
                                if (b3 == jVar2.f921a[i4]) {
                                    j5++;
                                    i4 = i6;
                                    i3 = i5;
                                }
                            }
                            if (i3 == jVar.f923c) {
                                j jVar3 = jVar.f925f;
                                kotlin.jvm.internal.i.b(jVar3);
                                i3 = jVar3.f922b;
                                jVar = jVar3;
                            }
                            if (i4 == jVar2.f923c) {
                                jVar2 = jVar2.f925f;
                                kotlin.jvm.internal.i.b(jVar2);
                                i4 = jVar2.f922b;
                            }
                            j4 += min;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final byte f() {
        if (this.f910b != 0) {
            j jVar = this.f909a;
            kotlin.jvm.internal.i.b(jVar);
            int i3 = jVar.f922b;
            int i4 = jVar.f923c;
            int i5 = i3 + 1;
            byte b3 = jVar.f921a[i3];
            this.f910b--;
            if (i5 == i4) {
                this.f909a = jVar.a();
                k.a(jVar);
            } else {
                jVar.f922b = i5;
            }
            return b3;
        }
        throw new EOFException();
    }

    public final byte[] g(long j3) {
        if (j3 >= 0 && j3 <= 2147483647L) {
            if (this.f910b >= j3) {
                int i3 = (int) j3;
                byte[] bArr = new byte[i3];
                int i4 = 0;
                while (i4 < i3) {
                    int e3 = e(bArr, i4, i3 - i4);
                    if (e3 != -1) {
                        i4 += e3;
                    } else {
                        throw new EOFException();
                    }
                }
                return bArr;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j3).toString());
    }

    public final f h(long j3) {
        if (j3 >= 0 && j3 <= 2147483647L) {
            if (this.f910b >= j3) {
                if (j3 >= 4096) {
                    f l3 = l((int) j3);
                    j(j3);
                    return l3;
                }
                return new f(g(j3));
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j3).toString());
    }

    public final int hashCode() {
        j jVar = this.f909a;
        if (jVar == null) {
            return 0;
        }
        int i3 = 1;
        do {
            int i4 = jVar.f923c;
            for (int i5 = jVar.f922b; i5 < i4; i5++) {
                i3 = (i3 * 31) + jVar.f921a[i5];
            }
            jVar = jVar.f925f;
            kotlin.jvm.internal.i.b(jVar);
        } while (jVar != this.f909a);
        return i3;
    }

    public final String i(long j3, Charset charset) {
        kotlin.jvm.internal.i.e(charset, "charset");
        int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if (i3 >= 0 && j3 <= 2147483647L) {
            if (this.f910b >= j3) {
                if (i3 == 0) {
                    return "";
                }
                j jVar = this.f909a;
                kotlin.jvm.internal.i.b(jVar);
                int i4 = jVar.f922b;
                if (i4 + j3 > jVar.f923c) {
                    return new String(g(j3), charset);
                }
                int i5 = (int) j3;
                String str = new String(jVar.f921a, i4, i5, charset);
                int i6 = jVar.f922b + i5;
                jVar.f922b = i6;
                this.f910b -= j3;
                if (i6 == jVar.f923c) {
                    this.f909a = jVar.a();
                    k.a(jVar);
                }
                return str;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j3).toString());
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final void j(long j3) {
        while (j3 > 0) {
            j jVar = this.f909a;
            if (jVar != null) {
                int min = (int) Math.min(j3, jVar.f923c - jVar.f922b);
                long j4 = min;
                this.f910b -= j4;
                j3 -= j4;
                int i3 = jVar.f922b + min;
                jVar.f922b = i3;
                if (i3 == jVar.f923c) {
                    this.f909a = jVar.a();
                    k.a(jVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final f k() {
        long j3 = this.f910b;
        if (j3 <= 2147483647L) {
            return l((int) j3);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f910b).toString());
    }

    public final f l(int i3) {
        if (i3 == 0) {
            return f.d;
        }
        AbstractC0708h.e(this.f910b, 0L, i3);
        j jVar = this.f909a;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            kotlin.jvm.internal.i.b(jVar);
            int i7 = jVar.f923c;
            int i8 = jVar.f922b;
            if (i7 != i8) {
                i5 += i7 - i8;
                i6++;
                jVar = jVar.f925f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i6];
        int[] iArr = new int[i6 * 2];
        j jVar2 = this.f909a;
        int i9 = 0;
        while (i4 < i3) {
            kotlin.jvm.internal.i.b(jVar2);
            bArr[i9] = jVar2.f921a;
            i4 += jVar2.f923c - jVar2.f922b;
            iArr[i9] = Math.min(i4, i3);
            iArr[i9 + i6] = jVar2.f922b;
            jVar2.d = true;
            i9++;
            jVar2 = jVar2.f925f;
        }
        return new l(bArr, iArr);
    }

    public final j m(int i3) {
        if (i3 >= 1 && i3 <= 8192) {
            j jVar = this.f909a;
            if (jVar == null) {
                j b3 = k.b();
                this.f909a = b3;
                b3.f926g = b3;
                b3.f925f = b3;
                return b3;
            }
            j jVar2 = jVar.f926g;
            kotlin.jvm.internal.i.b(jVar2);
            if (jVar2.f923c + i3 <= 8192 && jVar2.f924e) {
                return jVar2;
            }
            j b4 = k.b();
            jVar2.b(b4);
            return b4;
        }
        throw new IllegalArgumentException("unexpected capacity");
    }

    public final void n(byte[] source, int i3, int i4) {
        kotlin.jvm.internal.i.e(source, "source");
        long j3 = i4;
        AbstractC0708h.e(source.length, i3, j3);
        int i5 = i4 + i3;
        while (i3 < i5) {
            j m3 = m(1);
            int min = Math.min(i5 - i3, 8192 - m3.f923c);
            int i6 = i3 + min;
            AbstractC0603f.N(source, m3.f923c, m3.f921a, i3, i6);
            m3.f923c += min;
            i3 = i6;
        }
        this.f910b += j3;
    }

    public final void o(int i3) {
        j m3 = m(1);
        int i4 = m3.f923c;
        m3.f923c = i4 + 1;
        m3.f921a[i4] = (byte) i3;
        this.f910b++;
    }

    public final void p(int i3, String string) {
        char charAt;
        char c3;
        kotlin.jvm.internal.i.e(string, "string");
        if (i3 >= 0) {
            if (i3 <= string.length()) {
                int i4 = 0;
                while (i4 < i3) {
                    char charAt2 = string.charAt(i4);
                    if (charAt2 < 128) {
                        j m3 = m(1);
                        int i5 = m3.f923c - i4;
                        int min = Math.min(i3, 8192 - i5);
                        int i6 = i4 + 1;
                        byte[] bArr = m3.f921a;
                        bArr[i4 + i5] = (byte) charAt2;
                        while (true) {
                            i4 = i6;
                            if (i4 >= min || (charAt = string.charAt(i4)) >= 128) {
                                break;
                            }
                            i6 = i4 + 1;
                            bArr[i4 + i5] = (byte) charAt;
                        }
                        int i7 = m3.f923c;
                        int i8 = (i5 + i4) - i7;
                        m3.f923c = i7 + i8;
                        this.f910b += i8;
                    } else {
                        if (charAt2 < 2048) {
                            j m4 = m(2);
                            int i9 = m4.f923c;
                            byte[] bArr2 = m4.f921a;
                            bArr2[i9] = (byte) ((charAt2 >> 6) | 192);
                            bArr2[i9 + 1] = (byte) ((charAt2 & '?') | 128);
                            m4.f923c = i9 + 2;
                            this.f910b += 2;
                        } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                            int i10 = i4 + 1;
                            if (i10 < i3) {
                                c3 = string.charAt(i10);
                            } else {
                                c3 = 0;
                            }
                            if (charAt2 <= 56319 && 56320 <= c3 && c3 < 57344) {
                                int i11 = (((charAt2 & 1023) << 10) | (c3 & 1023)) + 65536;
                                j m5 = m(4);
                                int i12 = m5.f923c;
                                byte[] bArr3 = m5.f921a;
                                bArr3[i12] = (byte) ((i11 >> 18) | 240);
                                bArr3[i12 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                                bArr3[i12 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                                bArr3[i12 + 3] = (byte) ((i11 & 63) | 128);
                                m5.f923c = i12 + 4;
                                this.f910b += 4;
                                i4 += 2;
                            } else {
                                o(63);
                                i4 = i10;
                            }
                        } else {
                            j m6 = m(3);
                            int i13 = m6.f923c;
                            byte[] bArr4 = m6.f921a;
                            bArr4[i13] = (byte) ((charAt2 >> '\f') | 224);
                            bArr4[i13 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                            bArr4[i13 + 2] = (byte) ((charAt2 & '?') | 128);
                            m6.f923c = i13 + 3;
                            this.f910b += 3;
                        }
                        i4++;
                    }
                }
                return;
            }
            StringBuilder f3 = V.f("endIndex > string.length: ", i3, " > ");
            f3.append(string.length());
            throw new IllegalArgumentException(f3.toString().toString());
        }
        throw new IllegalArgumentException(z.e("endIndex < beginIndex: ", i3, " < 0").toString());
    }

    public final void q(String string) {
        kotlin.jvm.internal.i.e(string, "string");
        p(string.length(), string);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        kotlin.jvm.internal.i.e(sink, "sink");
        j jVar = this.f909a;
        if (jVar == null) {
            return -1;
        }
        int min = Math.min(sink.remaining(), jVar.f923c - jVar.f922b);
        sink.put(jVar.f921a, jVar.f922b, min);
        int i3 = jVar.f922b + min;
        jVar.f922b = i3;
        this.f910b -= min;
        if (i3 == jVar.f923c) {
            this.f909a = jVar.a();
            k.a(jVar);
        }
        return min;
    }

    public final String toString() {
        return k().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        kotlin.jvm.internal.i.e(source, "source");
        int remaining = source.remaining();
        int i3 = remaining;
        while (i3 > 0) {
            j m3 = m(1);
            int min = Math.min(i3, 8192 - m3.f923c);
            source.get(m3.f921a, m3.f923c, min);
            i3 -= min;
            m3.f923c += min;
        }
        this.f910b += remaining;
        return remaining;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, L2.m
    public final void close() {
    }

    @Override // L2.m, java.io.Flushable
    public final void flush() {
    }
}
