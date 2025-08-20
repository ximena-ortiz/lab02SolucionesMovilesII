package u1;

import W0.K;
import android.graphics.Bitmap;
import android.graphics.Color;
import i.e;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import t1.C0795a;
import v1.C0814a;
import w1.C0827b;
import y0.C0893z;
import y0.InterfaceC0863C;
/* loaded from: classes.dex */
public final class c implements InterfaceC0863C {

    /* renamed from: m  reason: collision with root package name */
    public static final K f5836m = new K(new int[]{Color.rgb(102, 225, 0), Color.rgb(255, 0, 0)}, new float[]{0.2f, 1.0f}, 1000);

    /* renamed from: a  reason: collision with root package name */
    public C0827b f5837a;

    /* renamed from: b  reason: collision with root package name */
    public List f5838b;

    /* renamed from: c  reason: collision with root package name */
    public C0795a f5839c;
    public int d;

    /* renamed from: g  reason: collision with root package name */
    public K f5840g;

    /* renamed from: h  reason: collision with root package name */
    public int[] f5841h;

    /* renamed from: i  reason: collision with root package name */
    public double[] f5842i;

    /* renamed from: j  reason: collision with root package name */
    public double f5843j;

    /* renamed from: k  reason: collision with root package name */
    public double[] f5844k;

    /* renamed from: l  reason: collision with root package name */
    public double f5845l;

    public static double[] a(int i3, double d) {
        double[] dArr = new double[(i3 * 2) + 1];
        for (int i4 = -i3; i4 <= i3; i4++) {
            dArr[i4 + i3] = Math.exp(((-i4) * i4) / ((2.0d * d) * d));
        }
        return dArr;
    }

    @Override // y0.InterfaceC0863C
    public final C0893z B(int i3, int i4, int i5) {
        int i6;
        double d;
        boolean z3;
        int i7;
        int i8;
        double pow = 1.0d / Math.pow(2.0d, i5);
        double d3 = (this.d * pow) / 512.0d;
        int i9 = 2;
        double d4 = ((d3 * 2.0d) + pow) / ((i6 * 2) + 512);
        double d5 = (i3 * pow) - d3;
        double d6 = ((i3 + 1) * pow) + d3;
        double d7 = (i4 * pow) - d3;
        double d8 = ((i4 + 1) * pow) + d3;
        ArrayList arrayList = new ArrayList();
        if (d5 < 0.0d) {
            C0795a c0795a = new C0795a(d5 + 1.0d, 1.0d, d7, d8);
            C0827b c0827b = this.f5837a;
            c0827b.getClass();
            ArrayList arrayList2 = new ArrayList();
            c0827b.c(c0795a, arrayList2);
            d = -1.0d;
            arrayList = arrayList2;
        } else if (d6 > 1.0d) {
            C0795a c0795a2 = new C0795a(0.0d, d6 - 1.0d, d7, d8);
            C0827b c0827b2 = this.f5837a;
            c0827b2.getClass();
            ArrayList arrayList3 = new ArrayList();
            c0827b2.c(c0795a2, arrayList3);
            arrayList = arrayList3;
            d = 1.0d;
        } else {
            d = 0.0d;
        }
        C0795a c0795a3 = new C0795a(d5, d6, d7, d8);
        C0795a c0795a4 = this.f5839c;
        ArrayList<d> arrayList4 = arrayList;
        double d9 = c0795a4.f5807c + d3;
        double d10 = c0795a4.f5806b - d3;
        double d11 = c0795a4.d + d3;
        int i10 = 0;
        if (c0795a4.f5805a - d3 < d6 && d5 < d9 && d10 < d8 && d7 < d11) {
            z3 = true;
        } else {
            z3 = false;
        }
        C0893z c0893z = InterfaceC0863C.f6198f;
        if (!z3) {
            return c0893z;
        }
        C0827b c0827b3 = this.f5837a;
        c0827b3.getClass();
        ArrayList arrayList5 = new ArrayList();
        c0827b3.c(c0795a3, arrayList5);
        if (arrayList5.isEmpty()) {
            return c0893z;
        }
        int i11 = (this.d * 2) + 512;
        double[][] dArr = (double[][]) Array.newInstance(Double.TYPE, i11, i11);
        Iterator it = arrayList5.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            C0814a c0814a = dVar.f5846a;
            int i12 = (int) ((c0814a.f5909b - d7) / d4);
            double[] dArr2 = dArr[(int) ((c0814a.f5908a - d5) / d4)];
            dArr2[i12] = dArr2[i12] + dVar.f5847b;
        }
        for (d dVar2 : arrayList4) {
            C0814a c0814a2 = dVar2.f5846a;
            int i13 = (int) ((c0814a2.f5909b - d7) / d4);
            double[] dArr3 = dArr[(int) (((c0814a2.f5908a + d) - d5) / d4)];
            dArr3[i13] = dArr3[i13] + dVar2.f5847b;
        }
        double[] dArr4 = this.f5842i;
        int floor = (int) Math.floor(dArr4.length / 2.0d);
        int length = dArr.length;
        int i14 = length - (floor * 2);
        int i15 = floor + i14;
        int i16 = i15 - 1;
        double[][] dArr5 = (double[][]) Array.newInstance(Double.TYPE, length, length);
        int i17 = 0;
        while (i17 < length) {
            for (int i18 = i10; i18 < length; i18++) {
                double d12 = dArr[i17][i18];
                if (d12 != 0.0d) {
                    int i19 = i17 + floor;
                    if (i16 < i19) {
                        i19 = i16;
                    }
                    int i20 = i19 + 1;
                    int i21 = i17 - floor;
                    if (floor > i21) {
                        i8 = floor;
                    } else {
                        i8 = i21;
                    }
                    for (int i22 = i8; i22 < i20; i22++) {
                        double[] dArr6 = dArr5[i22];
                        dArr6[i18] = (dArr4[i22 - i21] * d12) + dArr6[i18];
                    }
                }
            }
            i17++;
            i10 = 0;
            i9 = 2;
        }
        int[] iArr = new int[i9];
        iArr[1] = i14;
        iArr[0] = i14;
        double[][] dArr7 = (double[][]) Array.newInstance(Double.TYPE, iArr);
        for (int i23 = floor; i23 < i15; i23++) {
            for (int i24 = 0; i24 < length; i24++) {
                double d13 = dArr5[i23][i24];
                if (d13 != 0.0d) {
                    int i25 = i24 + floor;
                    if (i16 < i25) {
                        i25 = i16;
                    }
                    int i26 = i25 + 1;
                    int i27 = i24 - floor;
                    if (floor > i27) {
                        i7 = floor;
                    } else {
                        i7 = i27;
                    }
                    while (i7 < i26) {
                        double[] dArr8 = dArr7[i23 - floor];
                        int i28 = i7 - floor;
                        dArr8[i28] = (dArr4[i7 - i27] * d13) + dArr8[i28];
                        i7++;
                    }
                }
            }
        }
        int[] iArr2 = this.f5841h;
        double d14 = this.f5844k[i5];
        int i29 = iArr2[iArr2.length - 1];
        double length2 = (iArr2.length - 1) / d14;
        int length3 = dArr7.length;
        int[] iArr3 = new int[length3 * length3];
        for (int i30 = 0; i30 < length3; i30++) {
            for (int i31 = 0; i31 < length3; i31++) {
                double d15 = dArr7[i31][i30];
                int i32 = (i30 * length3) + i31;
                int i33 = (int) (d15 * length2);
                if (d15 != 0.0d) {
                    if (i33 < iArr2.length) {
                        iArr3[i32] = iArr2[i33];
                    } else {
                        iArr3[i32] = i29;
                    }
                } else {
                    iArr3[i32] = 0;
                }
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(length3, length3, Bitmap.Config.ARGB_8888);
        createBitmap.setPixels(iArr3, 0, length3, 0, 0, length3, length3);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return new C0893z(byteArrayOutputStream.toByteArray(), 512, 512);
    }

    public final double[] b(int i3) {
        int i4;
        Double d;
        Object obj;
        c cVar = this;
        int i5 = 22;
        double[] dArr = new double[22];
        double d3 = 0.0d;
        if (cVar.f5845l != 0.0d) {
            for (int i6 = 0; i6 < 22; i6++) {
                dArr[i6] = cVar.f5845l;
            }
            return dArr;
        }
        int i7 = 5;
        while (true) {
            if (i7 >= 11) {
                break;
            }
            List<d> list = cVar.f5838b;
            C0795a c0795a = cVar.f5839c;
            int pow = (int) (Math.pow(2.0d, i7 - 3) * 1280.0d);
            double d4 = c0795a.f5805a;
            double d5 = c0795a.f5807c - d4;
            double d6 = c0795a.d;
            double[] dArr2 = dArr;
            double d7 = c0795a.f5806b;
            double d8 = d6 - d7;
            if (d5 <= d8) {
                d5 = d8;
            }
            double d9 = ((int) ((pow / (i3 * 2)) + 0.5d)) / d5;
            e eVar = new e();
            double d10 = d3;
            for (d dVar : list) {
                C0814a c0814a = dVar.f5846a;
                double d11 = d4;
                int i8 = (int) ((c0814a.f5909b - d7) * d9);
                long j3 = (int) ((c0814a.f5908a - d4) * d9);
                int b3 = i.d.b(eVar.f4916a, eVar.f4918c, j3);
                Object obj2 = e.d;
                e eVar2 = (b3 < 0 || (r0 = eVar.f4917b[b3]) == obj2) ? null : null;
                if (eVar2 == null) {
                    eVar2 = new e();
                    eVar.a(eVar2, j3);
                }
                long j4 = i8;
                int b4 = i.d.b(eVar2.f4916a, eVar2.f4918c, j4);
                if (b4 >= 0 && (obj = eVar2.f4917b[b4]) != obj2) {
                    d = obj;
                } else {
                    d = null;
                }
                Double d12 = d;
                if (d12 == null) {
                    d12 = Double.valueOf(0.0d);
                }
                double doubleValue = d12.doubleValue() + dVar.f5847b;
                eVar2.a(Double.valueOf(doubleValue), j4);
                if (doubleValue > d10) {
                    d10 = doubleValue;
                }
                d4 = d11;
            }
            dArr2[i7] = d10;
            if (i7 == 5) {
                for (int i9 = 0; i9 < i7; i9++) {
                    dArr2[i9] = dArr2[i7];
                }
            }
            i7++;
            cVar = this;
            dArr = dArr2;
            i5 = 22;
            d3 = 0.0d;
        }
        double[] dArr3 = dArr;
        int i10 = i5;
        for (i4 = 11; i4 < i10; i4++) {
            dArr3[i4] = dArr3[10];
        }
        return dArr3;
    }

    public final void c(K k3) {
        this.f5840g = k3;
        double d = this.f5843j;
        k3.getClass();
        HashMap hashMap = new HashMap();
        float[] fArr = (float[]) k3.d;
        int i3 = (fArr[0] > 0.0f ? 1 : (fArr[0] == 0.0f ? 0 : -1));
        int[] iArr = (int[]) k3.f1819c;
        int i4 = k3.f1818b;
        if (i3 != 0) {
            hashMap.put(0, new a(Color.argb(0, Color.red(iArr[0]), Color.green(iArr[0]), Color.blue(iArr[0])), iArr[0], i4 * fArr[0]));
        }
        for (int i5 = 1; i5 < iArr.length; i5++) {
            float f3 = i4;
            int i6 = i5 - 1;
            hashMap.put(Integer.valueOf((int) (fArr[i6] * f3)), new a(iArr[i6], iArr[i5], f3 * (fArr[i5] - fArr[i6])));
        }
        if (fArr[fArr.length - 1] != 1.0f) {
            int length = fArr.length - 1;
            float f4 = i4;
            Integer valueOf = Integer.valueOf((int) (fArr[length] * f4));
            int i7 = iArr[length];
            hashMap.put(valueOf, new a(i7, i7, (1.0f - fArr[length]) * f4));
        }
        int[] iArr2 = new int[i4];
        a aVar = (a) hashMap.get(0);
        int i8 = 0;
        for (int i9 = 0; i9 < i4; i9++) {
            if (hashMap.containsKey(Integer.valueOf(i9))) {
                aVar = (a) hashMap.get(Integer.valueOf(i9));
                i8 = i9;
            }
            float f5 = (i9 - i8) / aVar.f5831c;
            int i10 = aVar.f5830b;
            int alpha = Color.alpha(i10);
            int i11 = aVar.f5829a;
            int alpha2 = (int) (((alpha - Color.alpha(i11)) * f5) + Color.alpha(i11));
            float[] fArr2 = new float[3];
            Color.RGBToHSV(Color.red(i11), Color.green(i11), Color.blue(i11), fArr2);
            float[] fArr3 = new float[3];
            Color.RGBToHSV(Color.red(i10), Color.green(i10), Color.blue(i10), fArr3);
            float f6 = fArr2[0];
            float f7 = fArr3[0];
            if (f6 - f7 > 180.0f) {
                fArr3[0] = f7 + 360.0f;
            } else if (f7 - f6 > 180.0f) {
                fArr2[0] = f6 + 360.0f;
            }
            float[] fArr4 = new float[3];
            for (int i12 = 0; i12 < 3; i12++) {
                float f8 = fArr3[i12];
                float f9 = fArr2[i12];
                fArr4[i12] = ((f8 - f9) * f5) + f9;
            }
            iArr2[i9] = Color.HSVToColor(alpha2, fArr4);
        }
        if (d != 1.0d) {
            for (int i13 = 0; i13 < i4; i13++) {
                int i14 = iArr2[i13];
                iArr2[i13] = Color.argb((int) (Color.alpha(i14) * d), Color.red(i14), Color.green(i14), Color.blue(i14));
            }
        }
        this.f5841h = iArr2;
    }

    public final void d(List list) {
        this.f5838b = list;
        if (!list.isEmpty()) {
            Iterator it = this.f5838b.iterator();
            C0814a c0814a = ((d) it.next()).f5846a;
            double d = c0814a.f5908a;
            double d3 = d;
            double d4 = c0814a.f5909b;
            double d5 = d4;
            while (it.hasNext()) {
                C0814a c0814a2 = ((d) it.next()).f5846a;
                double d6 = c0814a2.f5908a;
                if (d6 < d) {
                    d = d6;
                }
                if (d6 > d3) {
                    d3 = d6;
                }
                double d7 = c0814a2.f5909b;
                if (d7 < d4) {
                    d4 = d7;
                }
                if (d7 > d5) {
                    d5 = d7;
                }
            }
            C0795a c0795a = new C0795a(d, d3, d4, d5);
            this.f5839c = c0795a;
            this.f5837a = new C0827b(c0795a, 0);
            for (d dVar : this.f5838b) {
                C0827b c0827b = this.f5837a;
                c0827b.getClass();
                C0814a a3 = dVar.a();
                if (c0827b.f5936a.a(a3.f5908a, a3.f5909b)) {
                    c0827b.a(a3.f5908a, a3.f5909b, dVar);
                }
            }
            this.f5844k = b(this.d);
            return;
        }
        throw new IllegalArgumentException("No input points.");
    }
}
