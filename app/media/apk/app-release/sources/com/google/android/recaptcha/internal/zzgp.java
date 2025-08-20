package com.google.android.recaptcha.internal;

import A2.a;
import java.util.Collection;
import k2.AbstractC0603f;
import k2.AbstractC0604g;
import kotlin.jvm.internal.i;
/* loaded from: classes.dex */
public final class zzgp implements zzgx {
    public static final zzgp zza = new zzgp();

    private zzgp() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i3, zzgd zzgdVar, zzue... zzueVarArr) {
        String U2;
        String str;
        if (zzueVarArr.length == 1) {
            int i4 = 0;
            Object zza2 = zzgdVar.zzc().zza(zzueVarArr[0]);
            if (true != (zza2 instanceof Object)) {
                zza2 = null;
            }
            if (zza2 != null) {
                if (zza2 instanceof int[]) {
                    int[] iArr = (int[]) zza2;
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) "[");
                    int length = iArr.length;
                    int i5 = 0;
                    while (i4 < length) {
                        int i6 = iArr[i4];
                        i5++;
                        if (i5 > 1) {
                            sb.append((CharSequence) ",");
                        }
                        sb.append((CharSequence) String.valueOf(i6));
                        i4++;
                    }
                    sb.append((CharSequence) "]");
                    U2 = sb.toString();
                    i.d(U2, "toString(...)");
                } else {
                    if (zza2 instanceof byte[]) {
                        str = new String((byte[]) zza2, a.f47a);
                    } else if (zza2 instanceof long[]) {
                        long[] jArr = (long[]) zza2;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append((CharSequence) "[");
                        int length2 = jArr.length;
                        int i7 = 0;
                        while (i4 < length2) {
                            long j3 = jArr[i4];
                            i7++;
                            if (i7 > 1) {
                                sb2.append((CharSequence) ",");
                            }
                            sb2.append((CharSequence) String.valueOf(j3));
                            i4++;
                        }
                        sb2.append((CharSequence) "]");
                        U2 = sb2.toString();
                        i.d(U2, "toString(...)");
                    } else if (zza2 instanceof short[]) {
                        short[] sArr = (short[]) zza2;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append((CharSequence) "[");
                        int length3 = sArr.length;
                        int i8 = 0;
                        while (i4 < length3) {
                            short s2 = sArr[i4];
                            i8++;
                            if (i8 > 1) {
                                sb3.append((CharSequence) ",");
                            }
                            sb3.append((CharSequence) String.valueOf((int) s2));
                            i4++;
                        }
                        sb3.append((CharSequence) "]");
                        U2 = sb3.toString();
                        i.d(U2, "toString(...)");
                    } else if (zza2 instanceof float[]) {
                        float[] fArr = (float[]) zza2;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append((CharSequence) "[");
                        int length4 = fArr.length;
                        int i9 = 0;
                        while (i4 < length4) {
                            float f3 = fArr[i4];
                            i9++;
                            if (i9 > 1) {
                                sb4.append((CharSequence) ",");
                            }
                            sb4.append((CharSequence) String.valueOf(f3));
                            i4++;
                        }
                        sb4.append((CharSequence) "]");
                        U2 = sb4.toString();
                        i.d(U2, "toString(...)");
                    } else if (zza2 instanceof double[]) {
                        double[] dArr = (double[]) zza2;
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append((CharSequence) "[");
                        int length5 = dArr.length;
                        int i10 = 0;
                        while (i4 < length5) {
                            double d = dArr[i4];
                            i10++;
                            if (i10 > 1) {
                                sb5.append((CharSequence) ",");
                            }
                            sb5.append((CharSequence) String.valueOf(d));
                            i4++;
                        }
                        sb5.append((CharSequence) "]");
                        U2 = sb5.toString();
                        i.d(U2, "toString(...)");
                    } else if (zza2 instanceof char[]) {
                        str = new String((char[]) zza2);
                    } else if (zza2 instanceof Object[]) {
                        U2 = AbstractC0603f.Q((Object[]) zza2);
                    } else if (zza2 instanceof Collection) {
                        U2 = AbstractC0604g.U((Iterable) zza2, ",", "[", "]", null, 56);
                    } else {
                        throw new zzce(4, 5, null);
                    }
                    U2 = str;
                }
                zzgdVar.zzc().zze(i3, U2);
                return;
            }
            throw new zzce(4, 5, null);
        }
        throw new zzce(4, 3, null);
    }
}
