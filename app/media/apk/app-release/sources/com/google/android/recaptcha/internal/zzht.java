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
public final class zzht implements zzgx {
    public static final zzht zza = new zzht();

    private zzht() {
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
        boolean z3 = obj instanceof Byte;
        if (z3 && (obj2 instanceof Byte)) {
            return Byte.valueOf((byte) (((Number) obj).byteValue() ^ ((Number) obj2).byteValue()));
        }
        boolean z4 = obj instanceof Short;
        if (z4 && (obj2 instanceof Short)) {
            return Short.valueOf((short) (((Number) obj).shortValue() ^ ((Number) obj2).shortValue()));
        }
        boolean z5 = obj instanceof Integer;
        if (z5 && (obj2 instanceof Integer)) {
            return Integer.valueOf(((Number) obj).intValue() ^ ((Number) obj2).intValue());
        }
        boolean z6 = obj instanceof Long;
        if (z6 && (obj2 instanceof Long)) {
            return Long.valueOf(((Number) obj2).longValue() ^ ((Number) obj).longValue());
        }
        int i3 = 0;
        if (obj instanceof String) {
            if (obj2 instanceof Byte) {
                byte[] bytes = ((String) obj).getBytes(a.f47a);
                int length = bytes.length;
                ArrayList arrayList = new ArrayList(length);
                while (i3 < length) {
                    arrayList.add(Byte.valueOf((byte) (bytes[i3] ^ ((Number) obj2).byteValue())));
                    i3++;
                }
                return AbstractC0604g.W(arrayList);
            } else if (obj2 instanceof Integer) {
                char[] charArray = ((String) obj).toCharArray();
                int length2 = charArray.length;
                ArrayList arrayList2 = new ArrayList(length2);
                while (i3 < length2) {
                    arrayList2.add(Integer.valueOf(charArray[i3] ^ ((Number) obj2).intValue()));
                    i3++;
                }
                return AbstractC0604g.Y(arrayList2);
            }
        }
        if (z3 && (obj2 instanceof byte[])) {
            byte[] bArr = (byte[]) obj2;
            ArrayList arrayList3 = new ArrayList(bArr.length);
            for (byte b3 : bArr) {
                arrayList3.add(Byte.valueOf((byte) (b3 ^ ((Number) obj).byteValue())));
            }
            return arrayList3.toArray(new Byte[0]);
        } else if (z4 && (obj2 instanceof short[])) {
            short[] sArr = (short[]) obj2;
            ArrayList arrayList4 = new ArrayList(sArr.length);
            for (short s2 : sArr) {
                arrayList4.add(Short.valueOf((short) (s2 ^ ((Number) obj).shortValue())));
            }
            return arrayList4.toArray(new Short[0]);
        } else if (z5 && (obj2 instanceof int[])) {
            int[] iArr = (int[]) obj2;
            ArrayList arrayList5 = new ArrayList(iArr.length);
            for (int i4 : iArr) {
                arrayList5.add(Integer.valueOf(i4 ^ ((Number) obj).intValue()));
            }
            return arrayList5.toArray(new Integer[0]);
        } else if (z6 && (obj2 instanceof long[])) {
            long[] jArr = (long[]) obj2;
            ArrayList arrayList6 = new ArrayList(jArr.length);
            for (long j3 : jArr) {
                arrayList6.add(Long.valueOf(j3 ^ ((Number) obj).longValue()));
            }
            return arrayList6.toArray(new Long[0]);
        } else {
            boolean z7 = obj instanceof byte[];
            if (z7 && (obj2 instanceof Byte)) {
                byte[] bArr2 = (byte[]) obj;
                ArrayList arrayList7 = new ArrayList(bArr2.length);
                for (byte b4 : bArr2) {
                    arrayList7.add(Byte.valueOf((byte) (b4 ^ ((Number) obj2).byteValue())));
                }
                return arrayList7.toArray(new Byte[0]);
            }
            boolean z8 = obj instanceof short[];
            if (z8 && (obj2 instanceof Short)) {
                short[] sArr2 = (short[]) obj;
                ArrayList arrayList8 = new ArrayList(sArr2.length);
                for (short s3 : sArr2) {
                    arrayList8.add(Short.valueOf((short) (s3 ^ ((Number) obj2).shortValue())));
                }
                return arrayList8.toArray(new Short[0]);
            }
            boolean z9 = obj instanceof int[];
            if (z9 && (obj2 instanceof Integer)) {
                int[] iArr2 = (int[]) obj;
                ArrayList arrayList9 = new ArrayList(iArr2.length);
                for (int i5 : iArr2) {
                    arrayList9.add(Integer.valueOf(i5 ^ ((Number) obj2).intValue()));
                }
                return arrayList9.toArray(new Integer[0]);
            }
            boolean z10 = obj instanceof long[];
            if (z10 && (obj2 instanceof Long)) {
                long[] jArr2 = (long[]) obj;
                ArrayList arrayList10 = new ArrayList(jArr2.length);
                for (long j4 : jArr2) {
                    arrayList10.add(Long.valueOf(j4 ^ ((Number) obj2).longValue()));
                }
                return arrayList10.toArray(new Long[0]);
            } else if (z7 && (obj2 instanceof byte[])) {
                byte[] bArr3 = (byte[]) obj;
                int length3 = bArr3.length;
                byte[] bArr4 = (byte[]) obj2;
                zzgw.zza(this, length3, bArr4.length);
                f C3 = AbstractC0832d.C(0, length3);
                ArrayList arrayList11 = new ArrayList(AbstractC0606i.S(C3));
                Iterator it = C3.iterator();
                while (((e) it).f5960c) {
                    int a3 = ((e) it).a();
                    arrayList11.add(Byte.valueOf((byte) (bArr4[a3] ^ bArr3[a3])));
                }
                return arrayList11.toArray(new Byte[0]);
            } else if (z8 && (obj2 instanceof short[])) {
                short[] sArr3 = (short[]) obj;
                int length4 = sArr3.length;
                short[] sArr4 = (short[]) obj2;
                zzgw.zza(this, length4, sArr4.length);
                f C4 = AbstractC0832d.C(0, length4);
                ArrayList arrayList12 = new ArrayList(AbstractC0606i.S(C4));
                Iterator it2 = C4.iterator();
                while (((e) it2).f5960c) {
                    int a4 = ((e) it2).a();
                    arrayList12.add(Short.valueOf((short) (sArr4[a4] ^ sArr3[a4])));
                }
                return arrayList12.toArray(new Short[0]);
            } else if (z9 && (obj2 instanceof int[])) {
                int[] iArr3 = (int[]) obj;
                int length5 = iArr3.length;
                int[] iArr4 = (int[]) obj2;
                zzgw.zza(this, length5, iArr4.length);
                f C5 = AbstractC0832d.C(0, length5);
                ArrayList arrayList13 = new ArrayList(AbstractC0606i.S(C5));
                Iterator it3 = C5.iterator();
                while (((e) it3).f5960c) {
                    int a5 = ((e) it3).a();
                    arrayList13.add(Integer.valueOf(iArr4[a5] ^ iArr3[a5]));
                }
                return arrayList13.toArray(new Integer[0]);
            } else if (z10 && (obj2 instanceof long[])) {
                long[] jArr3 = (long[]) obj;
                int length6 = jArr3.length;
                long[] jArr4 = (long[]) obj2;
                zzgw.zza(this, length6, jArr4.length);
                f C6 = AbstractC0832d.C(0, length6);
                ArrayList arrayList14 = new ArrayList(AbstractC0606i.S(C6));
                Iterator it4 = C6.iterator();
                while (((e) it4).f5960c) {
                    int a6 = ((e) it4).a();
                    arrayList14.add(Long.valueOf(jArr3[a6] ^ jArr4[a6]));
                }
                return arrayList14.toArray(new Long[0]);
            } else {
                throw new zzce(4, 5, null);
            }
        }
    }
}
