package M2;

import L2.l;
import kotlin.jvm.internal.i;
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f1064a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int a(l lVar, int i3) {
        int i4;
        i.e(lVar, "<this>");
        int i5 = i3 + 1;
        int length = lVar.f930e.length;
        int[] iArr = lVar.f931f;
        i.e(iArr, "<this>");
        int i6 = length - 1;
        int i7 = 0;
        while (true) {
            if (i7 <= i6) {
                i4 = (i7 + i6) >>> 1;
                int i8 = iArr[i4];
                if (i8 < i5) {
                    i7 = i4 + 1;
                } else if (i8 <= i5) {
                    break;
                } else {
                    i6 = i4 - 1;
                }
            } else {
                i4 = (-i7) - 1;
                break;
            }
        }
        if (i4 < 0) {
            return ~i4;
        }
        return i4;
    }
}
