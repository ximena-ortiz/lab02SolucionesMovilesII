package com.google.android.recaptcha.internal;

import A2.a;
import java.util.ArrayList;
import java.util.Iterator;
import k2.AbstractC0604g;
import k2.AbstractC0606i;
import x0.AbstractC0832d;
import x2.e;
import x2.f;
/* loaded from: classes.dex */
public final class zzhh implements zzgx {
    public static final zzhh zza = new zzhh();

    private zzhh() {
    }

    private final Object zzb(Object obj, Object obj2) {
        boolean z3 = obj instanceof Byte;
        if (z3 && (obj2 instanceof Byte)) {
            return Integer.valueOf(((Number) obj).intValue() % ((Number) obj2).intValue());
        }
        boolean z4 = obj instanceof Short;
        if (z4 && (obj2 instanceof Short)) {
            return Integer.valueOf(((Number) obj).intValue() % ((Number) obj2).intValue());
        }
        boolean z5 = obj instanceof Integer;
        if (z5 && (obj2 instanceof Integer)) {
            return Integer.valueOf(((Number) obj).intValue() % ((Number) obj2).intValue());
        }
        boolean z6 = obj instanceof Long;
        if (z6 && (obj2 instanceof Long)) {
            return Long.valueOf(((Number) obj).longValue() % ((Number) obj2).longValue());
        }
        boolean z7 = obj instanceof Float;
        if (z7 && (obj2 instanceof Float)) {
            return Float.valueOf(((Number) obj).floatValue() % ((Number) obj2).floatValue());
        }
        boolean z8 = obj instanceof Double;
        if (z8 && (obj2 instanceof Double)) {
            return Double.valueOf(((Number) obj).doubleValue() % ((Number) obj2).doubleValue());
        }
        int i3 = 0;
        if (obj instanceof String) {
            if (obj2 instanceof Byte) {
                byte[] bytes = ((String) obj).getBytes(a.f47a);
                int length = bytes.length;
                ArrayList arrayList = new ArrayList(length);
                while (i3 < length) {
                    arrayList.add(Byte.valueOf((byte) (bytes[i3] % ((Number) obj2).intValue())));
                    i3++;
                }
                return new String(AbstractC0604g.W(arrayList), a.f47a);
            } else if (obj2 instanceof Integer) {
                char[] charArray = ((String) obj).toCharArray();
                int length2 = charArray.length;
                ArrayList arrayList2 = new ArrayList(length2);
                while (i3 < length2) {
                    arrayList2.add(Integer.valueOf(charArray[i3] % ((Number) obj2).intValue()));
                    i3++;
                }
                return AbstractC0604g.Y(arrayList2);
            }
        }
        if (z3 && (obj2 instanceof byte[])) {
            byte[] bArr = (byte[]) obj2;
            ArrayList arrayList3 = new ArrayList(bArr.length);
            for (byte b3 : bArr) {
                arrayList3.add(Integer.valueOf(b3 % ((Number) obj).intValue()));
            }
            return arrayList3.toArray(new Integer[0]);
        } else if (z4 && (obj2 instanceof short[])) {
            short[] sArr = (short[]) obj2;
            ArrayList arrayList4 = new ArrayList(sArr.length);
            for (short s2 : sArr) {
                arrayList4.add(Integer.valueOf(s2 % ((Number) obj).intValue()));
            }
            return arrayList4.toArray(new Integer[0]);
        } else if (z5 && (obj2 instanceof int[])) {
            int[] iArr = (int[]) obj2;
            ArrayList arrayList5 = new ArrayList(iArr.length);
            for (int i4 : iArr) {
                arrayList5.add(Integer.valueOf(i4 % ((Number) obj).intValue()));
            }
            return arrayList5.toArray(new Integer[0]);
        } else if (z6 && (obj2 instanceof long[])) {
            long[] jArr = (long[]) obj2;
            ArrayList arrayList6 = new ArrayList(jArr.length);
            for (long j3 : jArr) {
                arrayList6.add(Long.valueOf(j3 % ((Number) obj).longValue()));
            }
            return arrayList6.toArray(new Long[0]);
        } else if (z7 && (obj2 instanceof float[])) {
            float[] fArr = (float[]) obj2;
            ArrayList arrayList7 = new ArrayList(fArr.length);
            for (float f3 : fArr) {
                arrayList7.add(Float.valueOf(f3 % ((Number) obj).floatValue()));
            }
            return arrayList7.toArray(new Float[0]);
        } else if (z8 && (obj2 instanceof double[])) {
            double[] dArr = (double[]) obj2;
            ArrayList arrayList8 = new ArrayList(dArr.length);
            for (double d : dArr) {
                arrayList8.add(Double.valueOf(d % ((Number) obj).doubleValue()));
            }
            return arrayList8.toArray(new Double[0]);
        } else {
            boolean z9 = obj instanceof byte[];
            if (z9 && (obj2 instanceof Byte)) {
                byte[] bArr2 = (byte[]) obj;
                ArrayList arrayList9 = new ArrayList(bArr2.length);
                for (byte b4 : bArr2) {
                    arrayList9.add(Integer.valueOf(b4 % ((Number) obj2).intValue()));
                }
                return arrayList9.toArray(new Integer[0]);
            }
            boolean z10 = obj instanceof short[];
            if (z10 && (obj2 instanceof Short)) {
                short[] sArr2 = (short[]) obj;
                ArrayList arrayList10 = new ArrayList(sArr2.length);
                for (short s3 : sArr2) {
                    arrayList10.add(Integer.valueOf(s3 % ((Number) obj2).intValue()));
                }
                return arrayList10.toArray(new Integer[0]);
            }
            boolean z11 = obj instanceof int[];
            if (z11 && (obj2 instanceof Integer)) {
                int[] iArr2 = (int[]) obj;
                int length3 = iArr2.length;
                ArrayList arrayList11 = new ArrayList(length3);
                while (i3 < length3) {
                    arrayList11.add(Integer.valueOf(iArr2[i3] % ((Number) obj2).intValue()));
                    i3++;
                }
                return AbstractC0604g.Y(arrayList11);
            }
            boolean z12 = obj instanceof long[];
            if (z12 && (obj2 instanceof Long)) {
                long[] jArr2 = (long[]) obj;
                ArrayList arrayList12 = new ArrayList(jArr2.length);
                for (long j4 : jArr2) {
                    arrayList12.add(Long.valueOf(j4 % ((Number) obj2).longValue()));
                }
                return arrayList12.toArray(new Long[0]);
            }
            boolean z13 = obj instanceof float[];
            if (z13 && (obj2 instanceof Float)) {
                float[] fArr2 = (float[]) obj;
                ArrayList arrayList13 = new ArrayList(fArr2.length);
                for (float f4 : fArr2) {
                    arrayList13.add(Float.valueOf(f4 % ((Number) obj2).floatValue()));
                }
                return arrayList13.toArray(new Float[0]);
            }
            boolean z14 = obj instanceof double[];
            if (z14 && (obj2 instanceof Double)) {
                double[] dArr2 = (double[]) obj;
                ArrayList arrayList14 = new ArrayList(dArr2.length);
                for (double d3 : dArr2) {
                    arrayList14.add(Double.valueOf(d3 % ((Number) obj2).doubleValue()));
                }
                return arrayList14.toArray(new Double[0]);
            } else if (z9 && (obj2 instanceof byte[])) {
                byte[] bArr3 = (byte[]) obj;
                int length4 = bArr3.length;
                byte[] bArr4 = (byte[]) obj2;
                zzgw.zza(this, length4, bArr4.length);
                f C3 = AbstractC0832d.C(0, length4);
                ArrayList arrayList15 = new ArrayList(AbstractC0606i.S(C3));
                Iterator it = C3.iterator();
                while (((e) it).f5960c) {
                    int a3 = ((e) it).a();
                    arrayList15.add(Integer.valueOf(bArr3[a3] % bArr4[a3]));
                }
                return arrayList15.toArray(new Integer[0]);
            } else if (z10 && (obj2 instanceof short[])) {
                short[] sArr3 = (short[]) obj;
                int length5 = sArr3.length;
                short[] sArr4 = (short[]) obj2;
                zzgw.zza(this, length5, sArr4.length);
                f C4 = AbstractC0832d.C(0, length5);
                ArrayList arrayList16 = new ArrayList(AbstractC0606i.S(C4));
                Iterator it2 = C4.iterator();
                while (((e) it2).f5960c) {
                    int a4 = ((e) it2).a();
                    arrayList16.add(Integer.valueOf(sArr3[a4] % sArr4[a4]));
                }
                return arrayList16.toArray(new Integer[0]);
            } else if (z11 && (obj2 instanceof int[])) {
                int[] iArr3 = (int[]) obj;
                int length6 = iArr3.length;
                int[] iArr4 = (int[]) obj2;
                zzgw.zza(this, length6, iArr4.length);
                f C5 = AbstractC0832d.C(0, length6);
                ArrayList arrayList17 = new ArrayList(AbstractC0606i.S(C5));
                Iterator it3 = C5.iterator();
                while (((e) it3).f5960c) {
                    int a5 = ((e) it3).a();
                    arrayList17.add(Integer.valueOf(iArr3[a5] % iArr4[a5]));
                }
                return arrayList17.toArray(new Integer[0]);
            } else if (z12 && (obj2 instanceof long[])) {
                long[] jArr3 = (long[]) obj;
                int length7 = jArr3.length;
                long[] jArr4 = (long[]) obj2;
                zzgw.zza(this, length7, jArr4.length);
                f C6 = AbstractC0832d.C(0, length7);
                ArrayList arrayList18 = new ArrayList(AbstractC0606i.S(C6));
                Iterator it4 = C6.iterator();
                while (((e) it4).f5960c) {
                    int a6 = ((e) it4).a();
                    arrayList18.add(Long.valueOf(jArr3[a6] % jArr4[a6]));
                }
                return arrayList18.toArray(new Long[0]);
            } else if (z13 && (obj2 instanceof float[])) {
                float[] fArr3 = (float[]) obj;
                int length8 = fArr3.length;
                float[] fArr4 = (float[]) obj2;
                zzgw.zza(this, length8, fArr4.length);
                f C7 = AbstractC0832d.C(0, length8);
                ArrayList arrayList19 = new ArrayList(AbstractC0606i.S(C7));
                Iterator it5 = C7.iterator();
                while (((e) it5).f5960c) {
                    int a7 = ((e) it5).a();
                    arrayList19.add(Float.valueOf(fArr3[a7] % fArr4[a7]));
                }
                return arrayList19.toArray(new Float[0]);
            } else if (z14 && (obj2 instanceof double[])) {
                double[] dArr3 = (double[]) obj;
                int length9 = dArr3.length;
                double[] dArr4 = (double[]) obj2;
                zzgw.zza(this, length9, dArr4.length);
                f C8 = AbstractC0832d.C(0, length9);
                ArrayList arrayList20 = new ArrayList(AbstractC0606i.S(C8));
                Iterator it6 = C8.iterator();
                while (((e) it6).f5960c) {
                    int a8 = ((e) it6).a();
                    arrayList20.add(Double.valueOf(dArr3[a8] % dArr4[a8]));
                }
                return arrayList20.toArray(new Double[0]);
            } else {
                throw new zzce(4, 5, null);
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
                    try {
                        zzgdVar.zzc().zze(i3, zzb(zza2, zza3));
                        return;
                    } catch (ArithmeticException e3) {
                        throw new zzce(4, 6, e3);
                    }
                }
                throw new zzce(4, 5, null);
            }
            throw new zzce(4, 5, null);
        }
        throw new zzce(4, 3, null);
    }
}
