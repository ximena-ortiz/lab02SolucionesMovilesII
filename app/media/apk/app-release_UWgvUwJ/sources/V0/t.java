package v0;

import com.google.android.gms.common.internal.F;
import java.util.Comparator;
/* loaded from: classes.dex */
public final class t implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C0806b c0806b = (C0806b) obj;
        C0806b c0806b2 = (C0806b) obj2;
        F.h(c0806b);
        F.h(c0806b2);
        int i3 = c0806b.f5854a;
        int i4 = c0806b2.f5854a;
        if (i3 != i4) {
            if (i3 < i4) {
                return -1;
            }
            return 1;
        }
        int i5 = c0806b.f5855b;
        int i6 = c0806b2.f5855b;
        if (i5 == i6) {
            return 0;
        }
        if (i5 < i6) {
            return -1;
        }
        return 1;
    }
}
