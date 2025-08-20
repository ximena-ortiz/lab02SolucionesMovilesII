package n;

import android.graphics.Color;
import o.AbstractC0688a;
/* renamed from: n.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0636a {

    /* renamed from: a  reason: collision with root package name */
    public final float f5433a;

    /* renamed from: b  reason: collision with root package name */
    public final float f5434b;

    /* renamed from: c  reason: collision with root package name */
    public final float f5435c;
    public final float d;

    /* renamed from: e  reason: collision with root package name */
    public final float f5436e;

    /* renamed from: f  reason: collision with root package name */
    public final float f5437f;

    public C0636a(float f3, float f4, float f5, float f6, float f7, float f8) {
        this.f5433a = f3;
        this.f5434b = f4;
        this.f5435c = f5;
        this.d = f6;
        this.f5436e = f7;
        this.f5437f = f8;
    }

    public static C0636a a(int i3) {
        float f3;
        float pow;
        C0643h c0643h = C0643h.f5450k;
        float b3 = AbstractC0637b.b(Color.red(i3));
        float b4 = AbstractC0637b.b(Color.green(i3));
        float b5 = AbstractC0637b.b(Color.blue(i3));
        float[][] fArr = AbstractC0637b.d;
        float[] fArr2 = fArr[0];
        float f4 = (fArr2[2] * b5) + (fArr2[1] * b4) + (fArr2[0] * b3);
        float[] fArr3 = fArr[1];
        float f5 = (fArr3[2] * b5) + (fArr3[1] * b4) + (fArr3[0] * b3);
        float[] fArr4 = fArr[2];
        float f6 = (b5 * fArr4[2]) + (b4 * fArr4[1]) + (b3 * fArr4[0]);
        float[][] fArr5 = AbstractC0637b.f5438a;
        float[] fArr6 = fArr5[0];
        float f7 = (fArr6[2] * f6) + (fArr6[1] * f5) + (fArr6[0] * f4);
        float[] fArr7 = fArr5[1];
        float f8 = fArr7[1] * f5;
        float f9 = fArr7[2] * f6;
        float[] fArr8 = fArr5[2];
        float f10 = f4 * fArr8[0];
        float f11 = f6 * fArr8[2];
        float[] fArr9 = c0643h.f5456g;
        float f12 = fArr9[0] * f7;
        float f13 = fArr9[1] * (f9 + f8 + (fArr7[0] * f4));
        float f14 = fArr9[2] * (f11 + (f5 * fArr8[1]) + f10);
        float abs = Math.abs(f12);
        float f15 = c0643h.f5457h;
        float pow2 = (float) Math.pow((abs * f15) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((Math.abs(f13) * f15) / 100.0d, 0.42d);
        float pow4 = (float) Math.pow((Math.abs(f14) * f15) / 100.0d, 0.42d);
        float signum = ((Math.signum(f12) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum2 = ((Math.signum(f13) * 400.0f) * pow3) / (pow3 + 27.13f);
        float signum3 = ((Math.signum(f14) * 400.0f) * pow4) / (pow4 + 27.13f);
        double d = signum3;
        float f16 = ((float) (((signum2 * (-12.0d)) + (signum * 11.0d)) + d)) / 11.0f;
        float f17 = ((float) ((signum + signum2) - (d * 2.0d))) / 9.0f;
        float f18 = signum2 * 20.0f;
        float f19 = ((21.0f * signum3) + ((signum * 20.0f) + f18)) / 20.0f;
        float f20 = (((signum * 40.0f) + f18) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f17, f16)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f21 = atan2;
        float f22 = (3.1415927f * f21) / 180.0f;
        float f23 = f20 * c0643h.f5452b;
        float f24 = c0643h.f5451a;
        float f25 = c0643h.d;
        float pow5 = ((float) Math.pow(f23 / f24, c0643h.f5459j * f25)) * 100.0f;
        Math.sqrt(pow5 / 100.0f);
        float f26 = f24 + 4.0f;
        if (f21 < 20.14d) {
            f3 = 360.0f + f21;
        } else {
            f3 = f21;
        }
        float pow6 = ((float) Math.pow(1.64d - Math.pow(0.29d, c0643h.f5455f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((f3 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c0643h.f5454e) * c0643h.f5453c) * ((float) Math.sqrt((f17 * f17) + (f16 * f16)))) / (f19 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow5 / 100.0d));
        Math.sqrt((pow * f25) / f26);
        float f27 = (1.7f * pow5) / ((0.007f * pow5) + 1.0f);
        float log = ((float) Math.log((c0643h.f5458i * pow6 * 0.0228f) + 1.0f)) * 43.85965f;
        double d3 = f22;
        return new C0636a(f21, pow6, pow5, f27, log * ((float) Math.cos(d3)), log * ((float) Math.sin(d3)));
    }

    public static C0636a b(float f3, float f4, float f5) {
        C0643h c0643h;
        double d;
        float f6 = C0643h.f5450k.d;
        Math.sqrt(f3 / 100.0d);
        Math.sqrt(((f4 / ((float) Math.sqrt(d))) * c0643h.d) / (c0643h.f5451a + 4.0f));
        float f7 = (1.7f * f3) / ((0.007f * f3) + 1.0f);
        float log = ((float) Math.log((c0643h.f5458i * f4 * 0.0228d) + 1.0d)) * 43.85965f;
        double d3 = (3.1415927f * f5) / 180.0f;
        return new C0636a(f5, f4, f3, f7, log * ((float) Math.cos(d3)), log * ((float) Math.sin(d3)));
    }

    public final int c(C0643h c0643h) {
        float f3;
        float[] fArr;
        float f4 = this.f5434b;
        int i3 = (f4 > 0.0d ? 1 : (f4 == 0.0d ? 0 : -1));
        float f5 = this.f5435c;
        if (i3 != 0) {
            double d = f5;
            if (d != 0.0d) {
                f3 = f4 / ((float) Math.sqrt(d / 100.0d));
                float pow = (float) Math.pow(f3 / Math.pow(1.64d - Math.pow(0.29d, c0643h.f5455f), 0.73d), 1.1111111111111112d);
                double d3 = (this.f5433a * 3.1415927f) / 180.0f;
                float pow2 = c0643h.f5451a * ((float) Math.pow(f5 / 100.0d, (1.0d / c0643h.d) / c0643h.f5459j));
                float cos = ((float) (Math.cos(2.0d + d3) + 3.8d)) * 0.25f * 3846.1538f * c0643h.f5454e * c0643h.f5453c;
                float f6 = pow2 / c0643h.f5452b;
                float sin = (float) Math.sin(d3);
                float cos2 = (float) Math.cos(d3);
                float f7 = (((0.305f + f6) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (((11.0f * pow) * cos2) + (cos * 23.0f)));
                float f8 = cos2 * f7;
                float f9 = f7 * sin;
                float f10 = f6 * 460.0f;
                float f11 = ((288.0f * f9) + ((451.0f * f8) + f10)) / 1403.0f;
                float f12 = ((f10 - (891.0f * f8)) - (261.0f * f9)) / 1403.0f;
                float f13 = ((f10 - (f8 * 220.0f)) - (f9 * 6300.0f)) / 1403.0f;
                float max = (float) Math.max(0.0d, (Math.abs(f11) * 27.13d) / (400.0d - Math.abs(f11)));
                float signum = Math.signum(f11);
                float f14 = 100.0f / c0643h.f5457h;
                float pow3 = signum * f14 * ((float) Math.pow(max, 2.380952380952381d));
                float signum2 = Math.signum(f12) * f14 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f12) * 27.13d) / (400.0d - Math.abs(f12))), 2.380952380952381d));
                float[] fArr2 = c0643h.f5456g;
                float f15 = pow3 / fArr2[0];
                float f16 = signum2 / fArr2[1];
                float signum3 = ((Math.signum(f13) * f14) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f13) * 27.13d) / (400.0d - Math.abs(f13))), 2.380952380952381d))) / fArr2[2];
                float[][] fArr3 = AbstractC0637b.f5439b;
                float[] fArr4 = fArr3[0];
                float f17 = (fArr4[2] * signum3) + (fArr4[1] * f16) + (fArr4[0] * f15);
                float[] fArr5 = fArr3[1];
                float f18 = fArr5[1] * f16;
                float f19 = fArr5[2] * signum3;
                float f20 = f15 * fArr3[2][0];
                return AbstractC0688a.a(f17, f19 + f18 + (fArr5[0] * f15), (signum3 * fArr[2]) + (f16 * fArr[1]) + f20);
            }
        }
        f3 = 0.0f;
        float pow4 = (float) Math.pow(f3 / Math.pow(1.64d - Math.pow(0.29d, c0643h.f5455f), 0.73d), 1.1111111111111112d);
        double d32 = (this.f5433a * 3.1415927f) / 180.0f;
        float pow22 = c0643h.f5451a * ((float) Math.pow(f5 / 100.0d, (1.0d / c0643h.d) / c0643h.f5459j));
        float cos3 = ((float) (Math.cos(2.0d + d32) + 3.8d)) * 0.25f * 3846.1538f * c0643h.f5454e * c0643h.f5453c;
        float f62 = pow22 / c0643h.f5452b;
        float sin2 = (float) Math.sin(d32);
        float cos22 = (float) Math.cos(d32);
        float f72 = (((0.305f + f62) * 23.0f) * pow4) / (((pow4 * 108.0f) * sin2) + (((11.0f * pow4) * cos22) + (cos3 * 23.0f)));
        float f82 = cos22 * f72;
        float f92 = f72 * sin2;
        float f102 = f62 * 460.0f;
        float f112 = ((288.0f * f92) + ((451.0f * f82) + f102)) / 1403.0f;
        float f122 = ((f102 - (891.0f * f82)) - (261.0f * f92)) / 1403.0f;
        float f132 = ((f102 - (f82 * 220.0f)) - (f92 * 6300.0f)) / 1403.0f;
        float max2 = (float) Math.max(0.0d, (Math.abs(f112) * 27.13d) / (400.0d - Math.abs(f112)));
        float signum4 = Math.signum(f112);
        float f142 = 100.0f / c0643h.f5457h;
        float pow32 = signum4 * f142 * ((float) Math.pow(max2, 2.380952380952381d));
        float signum22 = Math.signum(f122) * f142 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f122) * 27.13d) / (400.0d - Math.abs(f122))), 2.380952380952381d));
        float[] fArr22 = c0643h.f5456g;
        float f152 = pow32 / fArr22[0];
        float f162 = signum22 / fArr22[1];
        float signum32 = ((Math.signum(f132) * f142) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f132) * 27.13d) / (400.0d - Math.abs(f132))), 2.380952380952381d))) / fArr22[2];
        float[][] fArr32 = AbstractC0637b.f5439b;
        float[] fArr42 = fArr32[0];
        float f172 = (fArr42[2] * signum32) + (fArr42[1] * f162) + (fArr42[0] * f152);
        float[] fArr52 = fArr32[1];
        float f182 = fArr52[1] * f162;
        float f192 = fArr52[2] * signum32;
        float f202 = f152 * fArr32[2][0];
        return AbstractC0688a.a(f172, f192 + f182 + (fArr52[0] * f152), (signum32 * fArr[2]) + (f162 * fArr[1]) + f202);
    }
}
