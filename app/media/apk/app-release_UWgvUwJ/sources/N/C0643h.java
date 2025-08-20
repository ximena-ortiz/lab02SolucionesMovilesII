package n;
/* renamed from: n.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0643h {

    /* renamed from: k  reason: collision with root package name */
    public static final C0643h f5450k;

    /* renamed from: a  reason: collision with root package name */
    public final float f5451a;

    /* renamed from: b  reason: collision with root package name */
    public final float f5452b;

    /* renamed from: c  reason: collision with root package name */
    public final float f5453c;
    public final float d;

    /* renamed from: e  reason: collision with root package name */
    public final float f5454e;

    /* renamed from: f  reason: collision with root package name */
    public final float f5455f;

    /* renamed from: g  reason: collision with root package name */
    public final float[] f5456g;

    /* renamed from: h  reason: collision with root package name */
    public final float f5457h;

    /* renamed from: i  reason: collision with root package name */
    public final float f5458i;

    /* renamed from: j  reason: collision with root package name */
    public final float f5459j;

    static {
        float f3;
        float[] fArr = AbstractC0637b.f5440c;
        float c3 = (float) ((AbstractC0637b.c() * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = AbstractC0637b.f5438a;
        float f4 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f5 = fArr[1];
        float f6 = (fArr3[1] * f5) + (fArr3[0] * f4);
        float f7 = fArr[2];
        float f8 = (fArr3[2] * f7) + f6;
        float[] fArr4 = fArr2[1];
        float f9 = (fArr4[2] * f7) + (fArr4[1] * f5) + (fArr4[0] * f4);
        float[] fArr5 = fArr2[2];
        float f10 = (f7 * fArr5[2]) + (f5 * fArr5[1]) + (f4 * fArr5[0]);
        if (1.0f >= 0.9d) {
            f3 = 0.69f;
        } else {
            f3 = 0.655f;
        }
        float f11 = f3;
        float exp = (1.0f - (((float) Math.exp(((-c3) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d = exp;
        if (d > 1.0d) {
            exp = 1.0f;
        } else if (d < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f8) * exp) + 1.0f) - exp, (((100.0f / f9) * exp) + 1.0f) - exp, (((100.0f / f10) * exp) + 1.0f) - exp};
        float f12 = 1.0f / ((5.0f * c3) + 1.0f);
        float f13 = f12 * f12 * f12 * f12;
        float f14 = 1.0f - f13;
        float cbrt = (0.1f * f14 * f14 * ((float) Math.cbrt(c3 * 5.0d))) + (f13 * c3);
        float c4 = AbstractC0637b.c() / fArr[1];
        double d3 = c4;
        float sqrt = ((float) Math.sqrt(d3)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d3, 0.2d));
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * cbrt) * f8) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * cbrt) * f9) / 100.0d, 0.42d), (float) Math.pow(((fArr6[2] * cbrt) * f10) / 100.0d, 0.42d)};
        float f15 = fArr7[0];
        float f16 = (f15 * 400.0f) / (f15 + 27.13f);
        float f17 = fArr7[1];
        float f18 = (f17 * 400.0f) / (f17 + 27.13f);
        float f19 = fArr7[2];
        float[] fArr8 = {f16, f18, (400.0f * f19) / (f19 + 27.13f)};
        f5450k = new C0643h(c4, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * pow, pow, pow, f11, 1.0f, fArr6, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    public C0643h(float f3, float f4, float f5, float f6, float f7, float f8, float[] fArr, float f9, float f10, float f11) {
        this.f5455f = f3;
        this.f5451a = f4;
        this.f5452b = f5;
        this.f5453c = f6;
        this.d = f7;
        this.f5454e = f8;
        this.f5456g = fArr;
        this.f5457h = f9;
        this.f5458i = f10;
        this.f5459j = f11;
    }
}
