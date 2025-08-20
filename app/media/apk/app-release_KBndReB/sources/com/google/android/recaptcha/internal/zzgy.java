package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.List;
import k2.AbstractC0603f;
import k2.AbstractC0606i;
import k2.o;
import kotlin.jvm.internal.i;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public final class zzgy implements zzgx {
    public static final zzgy zza = new zzgy();

    private zzgy() {
    }

    private static final List zzc(Object obj) {
        boolean z3 = obj instanceof byte[];
        o oVar = o.f5324a;
        int i3 = 0;
        if (z3) {
            byte[] bArr = (byte[]) obj;
            i.e(bArr, "<this>");
            int length = bArr.length;
            if (length != 0) {
                if (length != 1) {
                    ArrayList arrayList = new ArrayList(bArr.length);
                    int length2 = bArr.length;
                    while (i3 < length2) {
                        arrayList.add(Byte.valueOf(bArr[i3]));
                        i3++;
                    }
                    return arrayList;
                }
                return AbstractC0644a.D(Byte.valueOf(bArr[0]));
            }
            return oVar;
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            i.e(sArr, "<this>");
            int length3 = sArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    ArrayList arrayList2 = new ArrayList(sArr.length);
                    int length4 = sArr.length;
                    while (i3 < length4) {
                        arrayList2.add(Short.valueOf(sArr[i3]));
                        i3++;
                    }
                    return arrayList2;
                }
                return AbstractC0644a.D(Short.valueOf(sArr[0]));
            }
            return oVar;
        } else if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            i.e(iArr, "<this>");
            int length5 = iArr.length;
            if (length5 != 0) {
                if (length5 != 1) {
                    ArrayList arrayList3 = new ArrayList(iArr.length);
                    int length6 = iArr.length;
                    while (i3 < length6) {
                        arrayList3.add(Integer.valueOf(iArr[i3]));
                        i3++;
                    }
                    return arrayList3;
                }
                return AbstractC0644a.D(Integer.valueOf(iArr[0]));
            }
            return oVar;
        } else if (obj instanceof long[]) {
            return AbstractC0603f.R((long[]) obj);
        } else {
            if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                i.e(fArr, "<this>");
                int length7 = fArr.length;
                if (length7 != 0) {
                    if (length7 != 1) {
                        ArrayList arrayList4 = new ArrayList(fArr.length);
                        int length8 = fArr.length;
                        while (i3 < length8) {
                            arrayList4.add(Float.valueOf(fArr[i3]));
                            i3++;
                        }
                        return arrayList4;
                    }
                    return AbstractC0644a.D(Float.valueOf(fArr[0]));
                }
                return oVar;
            } else if (!(obj instanceof double[])) {
                return null;
            } else {
                double[] dArr = (double[]) obj;
                i.e(dArr, "<this>");
                int length9 = dArr.length;
                if (length9 != 0) {
                    if (length9 != 1) {
                        ArrayList arrayList5 = new ArrayList(dArr.length);
                        int length10 = dArr.length;
                        while (i3 < length10) {
                            arrayList5.add(Double.valueOf(dArr[i3]));
                            i3++;
                        }
                        return arrayList5;
                    }
                    return AbstractC0644a.D(Double.valueOf(dArr[0]));
                }
                return oVar;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i3, zzgd zzgdVar, zzue... zzueVarArr) {
        if (zzueVarArr.length == 2) {
            Object zza2 = zzgdVar.zzc().zza(zzueVarArr[0]);
            if (true != (zza2 instanceof Object)) {
                zza2 = null;
            }
            if (zza2 != null) {
                Object zza3 = zzgdVar.zzc().zza(zzueVarArr[1]);
                if (true != (zza3 instanceof Object)) {
                    zza3 = null;
                }
                if (zza3 != null) {
                    zzgdVar.zzc().zze(i3, zzb(zza2, zza3));
                    return;
                }
                throw new zzce(4, 5, null);
            }
            throw new zzce(4, 5, null);
        }
        throw new zzce(4, 3, null);
    }

    public final Object zzb(Object obj, Object obj2) {
        List zzc = zzc(obj);
        List zzc2 = zzc(obj2);
        if (obj instanceof Number) {
            if (obj2 instanceof Number) {
                return Double.valueOf(Math.pow(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            if (zzc2 != null) {
                List<Number> list = zzc2;
                ArrayList arrayList = new ArrayList(AbstractC0606i.S(list));
                for (Number number : list) {
                    arrayList.add(Double.valueOf(Math.pow(number.doubleValue(), ((Number) obj).doubleValue())));
                }
                return arrayList.toArray(new Double[0]);
            }
        }
        if (zzc != null && (obj2 instanceof Number)) {
            List<Number> list2 = zzc;
            ArrayList arrayList2 = new ArrayList(AbstractC0606i.S(list2));
            for (Number number2 : list2) {
                arrayList2.add(Double.valueOf(Math.pow(number2.doubleValue(), ((Number) obj2).doubleValue())));
            }
            return arrayList2.toArray(new Double[0]);
        } else if (zzc != null && zzc2 != null) {
            zzgw.zza(this, zzc.size(), zzc2.size());
            int size = zzc.size();
            Double[] dArr = new Double[size];
            for (int i3 = 0; i3 < size; i3++) {
                dArr[i3] = Double.valueOf(Math.pow(((Number) zzc.get(i3)).doubleValue(), ((Number) zzc2.get(i3)).doubleValue()));
            }
            return dArr;
        } else {
            throw new zzce(4, 5, null);
        }
    }
}
