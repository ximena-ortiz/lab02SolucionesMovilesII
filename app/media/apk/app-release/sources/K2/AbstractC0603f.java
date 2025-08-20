package k2;

import a.AbstractC0221a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n0.AbstractC0644a;
/* renamed from: k2.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0603f extends AbstractC0221a {
    public static boolean M(Object[] objArr, Object obj) {
        int i3;
        kotlin.jvm.internal.i.e(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length;
            i3 = 0;
            while (i3 < length) {
                if (objArr[i3] == null) {
                    break;
                }
                i3++;
            }
            i3 = -1;
        } else {
            int length2 = objArr.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (obj.equals(objArr[i4])) {
                    i3 = i4;
                    break;
                }
            }
            i3 = -1;
        }
        if (i3 < 0) {
            return false;
        }
        return true;
    }

    public static void N(byte[] bArr, int i3, byte[] destination, int i4, int i5) {
        kotlin.jvm.internal.i.e(bArr, "<this>");
        kotlin.jvm.internal.i.e(destination, "destination");
        System.arraycopy(bArr, i4, destination, i3, i5 - i4);
    }

    public static final void O(Object[] objArr, int i3, Object[] destination, int i4, int i5) {
        kotlin.jvm.internal.i.e(objArr, "<this>");
        kotlin.jvm.internal.i.e(destination, "destination");
        System.arraycopy(objArr, i4, destination, i3, i5 - i4);
    }

    public static final void P(Object[] objArr, int i3, int i4) {
        kotlin.jvm.internal.i.e(objArr, "<this>");
        Arrays.fill(objArr, i3, i4, (Object) null);
    }

    public static String Q(Object[] objArr) {
        kotlin.jvm.internal.i.e(objArr, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int i3 = 0;
        for (Object obj : objArr) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) ",");
            }
            AbstractC0221a.a(sb, obj, null);
        }
        sb.append((CharSequence) "]");
        String sb2 = sb.toString();
        kotlin.jvm.internal.i.d(sb2, "toString(...)");
        return sb2;
    }

    public static List R(long[] jArr) {
        kotlin.jvm.internal.i.e(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            if (length != 1) {
                ArrayList arrayList = new ArrayList(jArr.length);
                for (long j3 : jArr) {
                    arrayList.add(Long.valueOf(j3));
                }
                return arrayList;
            }
            return AbstractC0644a.D(Long.valueOf(jArr[0]));
        }
        return o.f5324a;
    }

    public static List S(Object[] objArr) {
        kotlin.jvm.internal.i.e(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            if (length != 1) {
                return new ArrayList(new C0601d(objArr, false));
            }
            return AbstractC0644a.D(objArr[0]);
        }
        return o.f5324a;
    }
}
