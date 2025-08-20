package io.flutter.view;

import W0.z;
import android.graphics.Rect;
import android.opengl.Matrix;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import y.V;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: C  reason: collision with root package name */
    public int f5162C;

    /* renamed from: D  reason: collision with root package name */
    public int f5163D;

    /* renamed from: E  reason: collision with root package name */
    public int f5164E;

    /* renamed from: F  reason: collision with root package name */
    public int f5165F;

    /* renamed from: G  reason: collision with root package name */
    public float f5166G;

    /* renamed from: H  reason: collision with root package name */
    public String f5167H;

    /* renamed from: I  reason: collision with root package name */
    public String f5168I;

    /* renamed from: J  reason: collision with root package name */
    public float f5169J;

    /* renamed from: K  reason: collision with root package name */
    public float f5170K;

    /* renamed from: L  reason: collision with root package name */
    public float f5171L;
    public float M;

    /* renamed from: N  reason: collision with root package name */
    public float[] f5172N;

    /* renamed from: O  reason: collision with root package name */
    public g f5173O;

    /* renamed from: R  reason: collision with root package name */
    public ArrayList f5176R;
    public e S;

    /* renamed from: T  reason: collision with root package name */
    public e f5177T;

    /* renamed from: V  reason: collision with root package name */
    public float[] f5179V;

    /* renamed from: X  reason: collision with root package name */
    public float[] f5181X;

    /* renamed from: Y  reason: collision with root package name */
    public Rect f5182Y;

    /* renamed from: a  reason: collision with root package name */
    public final j f5183a;

    /* renamed from: c  reason: collision with root package name */
    public int f5185c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public int f5186e;

    /* renamed from: f  reason: collision with root package name */
    public int f5187f;

    /* renamed from: g  reason: collision with root package name */
    public int f5188g;

    /* renamed from: h  reason: collision with root package name */
    public int f5189h;

    /* renamed from: i  reason: collision with root package name */
    public int f5190i;

    /* renamed from: j  reason: collision with root package name */
    public int f5191j;

    /* renamed from: k  reason: collision with root package name */
    public int f5192k;

    /* renamed from: l  reason: collision with root package name */
    public float f5193l;

    /* renamed from: m  reason: collision with root package name */
    public float f5194m;

    /* renamed from: n  reason: collision with root package name */
    public float f5195n;

    /* renamed from: o  reason: collision with root package name */
    public String f5196o;

    /* renamed from: p  reason: collision with root package name */
    public String f5197p;

    /* renamed from: q  reason: collision with root package name */
    public ArrayList f5198q;

    /* renamed from: r  reason: collision with root package name */
    public String f5199r;

    /* renamed from: s  reason: collision with root package name */
    public ArrayList f5200s;

    /* renamed from: t  reason: collision with root package name */
    public String f5201t;
    public ArrayList u;

    /* renamed from: v  reason: collision with root package name */
    public String f5202v;

    /* renamed from: w  reason: collision with root package name */
    public ArrayList f5203w;

    /* renamed from: x  reason: collision with root package name */
    public String f5204x;

    /* renamed from: y  reason: collision with root package name */
    public ArrayList f5205y;

    /* renamed from: z  reason: collision with root package name */
    public String f5206z;

    /* renamed from: b  reason: collision with root package name */
    public int f5184b = -1;

    /* renamed from: A  reason: collision with root package name */
    public int f5160A = -1;

    /* renamed from: B  reason: collision with root package name */
    public boolean f5161B = false;

    /* renamed from: P  reason: collision with root package name */
    public final ArrayList f5174P = new ArrayList();

    /* renamed from: Q  reason: collision with root package name */
    public final ArrayList f5175Q = new ArrayList();

    /* renamed from: U  reason: collision with root package name */
    public boolean f5178U = true;

    /* renamed from: W  reason: collision with root package name */
    public boolean f5180W = true;

    public g(j jVar) {
        this.f5183a = jVar;
    }

    public static boolean a(g gVar, d dVar) {
        if ((gVar.d & dVar.f5155a) != 0) {
            return true;
        }
        return false;
    }

    public static CharSequence b(g gVar) {
        CharSequence[] charSequenceArr = {e(gVar.f5199r, gVar.f5200s), e(gVar.f5197p, gVar.f5198q), e(gVar.f5204x, gVar.f5205y)};
        CharSequence charSequence = null;
        for (int i3 = 0; i3 < 3; i3++) {
            CharSequence charSequence2 = charSequenceArr[i3];
            if (charSequence2 != null && charSequence2.length() > 0) {
                if (charSequence != null && charSequence.length() != 0) {
                    charSequence = TextUtils.concat(charSequence, ", ", charSequence2);
                } else {
                    charSequence = charSequence2;
                }
            }
        }
        return charSequence;
    }

    public static boolean c(g gVar, d dVar) {
        if ((gVar.f5163D & dVar.f5155a) != 0) {
            return true;
        }
        return false;
    }

    public static SpannableString e(String str, ArrayList arrayList) {
        if (str == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString(str);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i iVar = (i) it.next();
                int g3 = V.g(iVar.f5209c);
                if (g3 != 0) {
                    if (g3 == 1) {
                        spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((f) iVar).d)), iVar.f5207a, iVar.f5208b, 0);
                    }
                } else {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), iVar.f5207a, iVar.f5208b, 0);
                }
            }
        }
        return spannableString;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [io.flutter.view.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [io.flutter.view.i, java.lang.Object, io.flutter.view.f] */
    public static ArrayList g(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i3 = byteBuffer.getInt();
        if (i3 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = byteBuffer.getInt();
            int i6 = byteBuffer.getInt();
            int i7 = V.h(2)[byteBuffer.getInt()];
            int g3 = V.g(i7);
            if (g3 != 0) {
                if (g3 == 1) {
                    ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                    ?? obj = new Object();
                    obj.f5207a = i5;
                    obj.f5208b = i6;
                    obj.f5209c = i7;
                    obj.d = Charset.forName("UTF-8").decode(byteBuffer2).toString();
                    arrayList.add(obj);
                }
            } else {
                byteBuffer.getInt();
                ?? obj2 = new Object();
                obj2.f5207a = i5;
                obj2.f5208b = i6;
                obj2.f5209c = i7;
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static void k(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f3 = fArr[3];
        fArr[0] = fArr[0] / f3;
        fArr[1] = fArr[1] / f3;
        fArr[2] = fArr[2] / f3;
        fArr[3] = 0.0f;
    }

    public final void d(ArrayList arrayList) {
        if (h(12)) {
            arrayList.add(this);
        }
        Iterator it = this.f5174P.iterator();
        while (it.hasNext()) {
            ((g) it.next()).d(arrayList);
        }
    }

    public final String f() {
        String str;
        if (h(13) && (str = this.f5197p) != null && !str.isEmpty()) {
            return this.f5197p;
        }
        Iterator it = this.f5174P.iterator();
        while (it.hasNext()) {
            String f3 = ((g) it.next()).f();
            if (f3 != null && !f3.isEmpty()) {
                return f3;
            }
        }
        return null;
    }

    public final boolean h(int i3) {
        if ((z.b(i3) & this.f5185c) != 0) {
            return true;
        }
        return false;
    }

    public final g i(float[] fArr, boolean z3) {
        float f3 = fArr[3];
        boolean z4 = false;
        float f4 = fArr[0] / f3;
        float f5 = fArr[1] / f3;
        if (f4 < this.f5169J || f4 >= this.f5171L || f5 < this.f5170K || f5 >= this.M) {
            return null;
        }
        float[] fArr2 = new float[4];
        Iterator it = this.f5175Q.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (!gVar.h(14)) {
                if (gVar.f5178U) {
                    gVar.f5178U = false;
                    if (gVar.f5179V == null) {
                        gVar.f5179V = new float[16];
                    }
                    if (!Matrix.invertM(gVar.f5179V, 0, gVar.f5172N, 0)) {
                        Arrays.fill(gVar.f5179V, 0.0f);
                    }
                }
                Matrix.multiplyMV(fArr2, 0, gVar.f5179V, 0, fArr, 0);
                g i3 = gVar.i(fArr2, z3);
                if (i3 != null) {
                    return i3;
                }
            }
        }
        if (z3 && this.f5190i != -1) {
            z4 = true;
        }
        if (!j() && !z4) {
            return null;
        }
        return this;
    }

    public final boolean j() {
        String str;
        String str2;
        String str3;
        if (h(12)) {
            return false;
        }
        if (h(22)) {
            return true;
        }
        int i3 = this.d;
        int i4 = j.f5210z;
        if ((i3 & (-61)) == 0 && (this.f5185c & 10682871) == 0 && (((str = this.f5197p) == null || str.isEmpty()) && (((str2 = this.f5199r) == null || str2.isEmpty()) && ((str3 = this.f5204x) == null || str3.isEmpty())))) {
            return false;
        }
        return true;
    }

    public final void l(float[] fArr, HashSet hashSet, boolean z3) {
        hashSet.add(this);
        if (this.f5180W) {
            z3 = true;
        }
        if (z3) {
            if (this.f5181X == null) {
                this.f5181X = new float[16];
            }
            if (this.f5172N == null) {
                this.f5172N = new float[16];
            }
            Matrix.multiplyMM(this.f5181X, 0, fArr, 0, this.f5172N, 0);
            float[] fArr2 = {this.f5169J, this.f5170K, 0.0f, 1.0f};
            float[] fArr3 = new float[4];
            float[] fArr4 = new float[4];
            float[] fArr5 = new float[4];
            float[] fArr6 = new float[4];
            k(fArr3, this.f5181X, fArr2);
            fArr2[0] = this.f5171L;
            fArr2[1] = this.f5170K;
            k(fArr4, this.f5181X, fArr2);
            fArr2[0] = this.f5171L;
            fArr2[1] = this.M;
            k(fArr5, this.f5181X, fArr2);
            fArr2[0] = this.f5169J;
            fArr2[1] = this.M;
            k(fArr6, this.f5181X, fArr2);
            if (this.f5182Y == null) {
                this.f5182Y = new Rect();
            }
            this.f5182Y.set(Math.round(Math.min(fArr3[0], Math.min(fArr4[0], Math.min(fArr5[0], fArr6[0])))), Math.round(Math.min(fArr3[1], Math.min(fArr4[1], Math.min(fArr5[1], fArr6[1])))), Math.round(Math.max(fArr3[0], Math.max(fArr4[0], Math.max(fArr5[0], fArr6[0])))), Math.round(Math.max(fArr3[1], Math.max(fArr4[1], Math.max(fArr5[1], fArr6[1])))));
            this.f5180W = false;
        }
        Iterator it = this.f5174P.iterator();
        int i3 = -1;
        while (it.hasNext()) {
            g gVar = (g) it.next();
            gVar.f5160A = i3;
            i3 = gVar.f5184b;
            gVar.l(this.f5181X, hashSet, z3);
        }
    }
}
