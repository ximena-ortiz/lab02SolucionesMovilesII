package com.google.protobuf;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class H0 {

    /* renamed from: f  reason: collision with root package name */
    public static final H0 f4422f = new H0(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    public int f4423a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f4424b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f4425c;
    public int d = -1;

    /* renamed from: e  reason: collision with root package name */
    public boolean f4426e;

    public H0(int i3, int[] iArr, Object[] objArr, boolean z3) {
        this.f4423a = i3;
        this.f4424b = iArr;
        this.f4425c = objArr;
        this.f4426e = z3;
    }

    public static H0 c() {
        return new H0(0, new int[8], new Object[8], true);
    }

    public final void a(int i3) {
        int[] iArr = this.f4424b;
        if (i3 > iArr.length) {
            int i4 = this.f4423a;
            int i5 = (i4 / 2) + i4;
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 < 8) {
                i3 = 8;
            }
            this.f4424b = Arrays.copyOf(iArr, i3);
            this.f4425c = Arrays.copyOf(this.f4425c, i3);
        }
    }

    public final int b() {
        int s02;
        int i3 = this.d;
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f4423a; i5++) {
            int i6 = this.f4424b[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 == 5) {
                                ((Integer) this.f4425c[i5]).getClass();
                                s02 = AbstractC0497u.c0(i7);
                            } else {
                                throw new IllegalStateException(Q.d());
                            }
                        } else {
                            i4 = ((H0) this.f4425c[i5]).b() + (AbstractC0497u.p0(i7) * 2) + i4;
                        }
                    } else {
                        s02 = AbstractC0497u.Y(i7, (AbstractC0482m) this.f4425c[i5]);
                    }
                } else {
                    ((Long) this.f4425c[i5]).getClass();
                    s02 = AbstractC0497u.d0(i7);
                }
            } else {
                s02 = AbstractC0497u.s0(i7, ((Long) this.f4425c[i5]).longValue());
            }
            i4 = s02 + i4;
        }
        this.d = i4;
        return i4;
    }

    public final void d(int i3, Object obj) {
        if (this.f4426e) {
            a(this.f4423a + 1);
            int[] iArr = this.f4424b;
            int i4 = this.f4423a;
            iArr[i4] = i3;
            this.f4425c[i4] = obj;
            this.f4423a = i4 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void e(C0461b0 c0461b0) {
        if (this.f4423a == 0) {
            return;
        }
        c0461b0.getClass();
        for (int i3 = 0; i3 < this.f4423a; i3++) {
            int i4 = this.f4424b[i3];
            Object obj = this.f4425c[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 5) {
                                c0461b0.f(i5, ((Integer) obj).intValue());
                            } else {
                                throw new RuntimeException(Q.d());
                            }
                        } else {
                            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
                            abstractC0497u.K0(i5, 3);
                            ((H0) obj).e(c0461b0);
                            abstractC0497u.K0(i5, 4);
                        }
                    } else {
                        c0461b0.c(i5, (AbstractC0482m) obj);
                    }
                } else {
                    c0461b0.g(i5, ((Long) obj).longValue());
                }
            } else {
                c0461b0.k(i5, ((Long) obj).longValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof H0)) {
            return false;
        }
        H0 h02 = (H0) obj;
        int i3 = this.f4423a;
        if (i3 == h02.f4423a) {
            int[] iArr = this.f4424b;
            int[] iArr2 = h02.f4424b;
            int i4 = 0;
            while (true) {
                if (i4 < i3) {
                    if (iArr[i4] != iArr2[i4]) {
                        break;
                    }
                    i4++;
                } else {
                    Object[] objArr = this.f4425c;
                    Object[] objArr2 = h02.f4425c;
                    int i5 = this.f4423a;
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (objArr[i6].equals(objArr2[i6])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.f4423a;
        int i4 = (527 + i3) * 31;
        int[] iArr = this.f4424b;
        int i5 = 17;
        int i6 = 17;
        for (int i7 = 0; i7 < i3; i7++) {
            i6 = (i6 * 31) + iArr[i7];
        }
        int i8 = (i4 + i6) * 31;
        Object[] objArr = this.f4425c;
        int i9 = this.f4423a;
        for (int i10 = 0; i10 < i9; i10++) {
            i5 = (i5 * 31) + objArr[i10].hashCode();
        }
        return i8 + i5;
    }
}
