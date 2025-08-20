package l;

import C1.AbstractActivityC0042e;
import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;
/* renamed from: l.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0613e extends m.h {
    public static void a(Activity activity, String[] strArr, int i3) {
        String[] strArr2;
        HashSet hashSet = new HashSet();
        for (int i4 = 0; i4 < strArr.length; i4++) {
            if (!TextUtils.isEmpty(strArr[i4])) {
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i4], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i4));
                }
            } else {
                throw new IllegalArgumentException(W0.z.h(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
            }
        }
        int size = hashSet.size();
        if (size > 0) {
            strArr2 = new String[strArr.length - size];
        } else {
            strArr2 = strArr;
        }
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i5 = 0;
            for (int i6 = 0; i6 < strArr.length; i6++) {
                if (!hashSet.contains(Integer.valueOf(i6))) {
                    strArr2[i5] = strArr[i6];
                    i5++;
                }
            }
        }
        if (activity instanceof InterfaceC0612d) {
            ((InterfaceC0612d) activity).getClass();
        }
        AbstractC0609a.b(activity, strArr, i3);
    }

    public static boolean b(AbstractActivityC0042e abstractActivityC0042e, String str) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i3 >= 32) {
            return AbstractC0611c.a(abstractActivityC0042e, str);
        }
        if (i3 == 31) {
            return AbstractC0610b.b(abstractActivityC0042e, str);
        }
        return AbstractC0609a.c(abstractActivityC0042e, str);
    }
}
