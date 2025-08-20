package com.appsflyer.internal;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amplitude.api.DeviceInfo;
import kotlin.text.Typography;
/* loaded from: classes4.dex */
public final class AFd1bSDK {
    private static int AFInAppEventParameterName = 0;
    private static long AFInAppEventType = 0;
    private static int valueOf = 1;
    private static char[] values;

    static {
        AFKeystoreWrapper();
        KeyEvent.getDeadChar(0, 0);
        TextUtils.indexOf("", "", 0, 0);
        ViewConfiguration.getJumpTapTimeout();
        int i = valueOf + 55;
        AFInAppEventParameterName = i % 128;
        if ((i % 2 != 0 ? (char) 11 : Typography.quote) != 11) {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    static void AFKeystoreWrapper() {
        values = new char[]{57174, 64449, 38524, 45715, 19722, 27040, 1240, 57202, 64494, 38419, 45748, 19745, 26691, 1274, 57107, 64398, 38439, 45396, 19919, 26725, 1179, 57151, 64427, 38604, 45433, 19946, 26631, 1228, 57303, 64077, 38626, 45341, 19891, 26660, 862, 57332, 64111, 38647, 45370, 19539, 26827, 783, 57238, 64121, 38566, 45535, 19572, 26856, 770, 57270, 64040, 38215, 45566, 19473, 26765, 805, 56922, 64187, 38241, 45469, 19509, 26797, 965, 56845};
        AFInAppEventType = -6336437974626589545L;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.appsflyer.internal.AFf1rSDK AFKeystoreWrapper(com.appsflyer.internal.AFf1vSDK r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            r5 = this;
            int r0 = com.appsflyer.internal.AFd1bSDK.valueOf
            int r1 = r0 + 87
            int r2 = r1 % 128
            com.appsflyer.internal.AFd1bSDK.AFInAppEventParameterName = r2
            int r1 = r1 % 2
            r1 = 0
            if (r6 == 0) goto L37
            int r2 = r0 + 53
            int r3 = r2 % 128
            com.appsflyer.internal.AFd1bSDK.AFInAppEventParameterName = r3
            int r2 = r2 % 2
            r2 = 1
            if (r8 == 0) goto L1a
            r3 = r1
            goto L1b
        L1a:
            r3 = r2
        L1b:
            if (r3 == r2) goto L37
            int r3 = r0 + 111
            int r4 = r3 % 128
            com.appsflyer.internal.AFd1bSDK.AFInAppEventParameterName = r4
            int r3 = r3 % 2
            if (r9 == 0) goto L37
            int r0 = r4 + 61
            int r3 = r0 % 128
            com.appsflyer.internal.AFd1bSDK.valueOf = r3
            int r0 = r0 % 2
            int r4 = r4 + r2
            int r0 = r4 % 128
            com.appsflyer.internal.AFd1bSDK.valueOf = r0
            int r4 = r4 % 2
            goto L40
        L37:
            int r0 = r0 + 23
            int r2 = r0 % 128
            com.appsflyer.internal.AFd1bSDK.AFInAppEventParameterName = r2
            int r0 = r0 % 2
            r2 = r1
        L40:
            if (r2 != 0) goto L4a
            com.appsflyer.internal.AFf1rSDK r6 = new com.appsflyer.internal.AFf1rSDK
            com.appsflyer.internal.AFf1sSDK r7 = com.appsflyer.internal.AFf1sSDK.INTERNAL_ERROR
            r6.<init>(r1, r7)
            return r6
        L4a:
            com.appsflyer.internal.AFf1rSDK r6 = AFInAppEventType(r6, r7, r8, r9)
            int r7 = com.appsflyer.internal.AFd1bSDK.AFInAppEventParameterName
            int r7 = r7 + 95
            int r8 = r7 % 128
            com.appsflyer.internal.AFd1bSDK.valueOf = r8
            int r7 = r7 % 2
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1bSDK.AFKeystoreWrapper(com.appsflyer.internal.AFf1vSDK, java.lang.String, java.lang.String, java.lang.String):com.appsflyer.internal.AFf1rSDK");
    }

    private static AFf1rSDK AFInAppEventType(AFf1vSDK aFf1vSDK, String str, String str2, String str3) {
        String str4;
        if (str == null) {
            return new AFf1rSDK(aFf1vSDK.valueOf == AFf1xSDK.DEFAULT, AFf1sSDK.NA);
        }
        Object[] objArr = new Object[1];
        values(65 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), ExpandableListView.getPackedPositionType(0L), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 57189), objArr);
        String intern = ((String) objArr[0]).intern();
        if (aFf1vSDK.valueOf == AFf1xSDK.CUSTOM) {
            str4 = new StringBuilder(str2).reverse().toString();
        } else {
            str4 = "";
            str3 = intern;
        }
        boolean equals = AFKeystoreWrapper(new StringBuilder(str3).reverse().toString(), aFf1vSDK.AFInAppEventParameterName, DeviceInfo.OS_NAME, "v1", str4).equals(str);
        return new AFf1rSDK(equals, equals ? AFf1sSDK.SUCCESS : AFf1sSDK.FAILURE);
    }

    private static String AFKeystoreWrapper(String str, String str2, String str3, String str4, String str5) {
        String AFKeystoreWrapper = AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.values(str2, str3, str4, str5, ""), str);
        if (AFKeystoreWrapper.length() < 12) {
            int i = valueOf + 33;
            int i2 = i % 128;
            AFInAppEventParameterName = i2;
            int i3 = i % 2;
            int i4 = i2 + 101;
            valueOf = i4 % 128;
            if (!(i4 % 2 == 0)) {
                return AFKeystoreWrapper;
            }
            throw null;
        }
        return AFKeystoreWrapper.substring(0, 12);
    }

    private static void values(int i, int i2, char c, Object[] objArr) {
        String str;
        synchronized (AFg1iSDK.valueOf) {
            char[] cArr = new char[i];
            AFg1iSDK.values = 0;
            while (AFg1iSDK.values < i) {
                cArr[AFg1iSDK.values] = (char) ((values[AFg1iSDK.values + i2] ^ (AFg1iSDK.values * AFInAppEventType)) ^ c);
                AFg1iSDK.values++;
            }
            str = new String(cArr);
        }
        objArr[0] = str;
    }
}
