package com.appsflyer.internal;

import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import com.appsflyer.AFLogger;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.text.Typography;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class AFb1zSDK {
    private static int AFInAppEventParameterName = 0;
    private static char AFInAppEventType = 21153;
    private static char AFKeystoreWrapper = 1632;
    private static int afInfoLog = 1;
    private static char valueOf = 18203;
    private static char values = 10764;

    public static String values(String str) {
        String str2;
        int i = afInfoLog + 119;
        AFInAppEventParameterName = i % 128;
        int i2 = i % 2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.reset();
            messageDigest.update(str.getBytes(Charset.defaultCharset()));
            str2 = values(messageDigest.digest());
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Error turning ");
            sb.append(str.substring(0, 6));
            sb.append(".. to SHA1");
            AFLogger.afErrorLog(sb.toString(), e);
            str2 = null;
        }
        int i3 = afInfoLog + 89;
        AFInAppEventParameterName = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        return str2;
    }

    public static String AFKeystoreWrapper(String str) {
        int i = AFInAppEventParameterName + 1;
        afInfoLog = i % 128;
        int i2 = i % 2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(str.getBytes(Charset.defaultCharset()));
            String values2 = values(messageDigest.digest());
            int i3 = afInfoLog + 9;
            AFInAppEventParameterName = i3 % 128;
            int i4 = i3 % 2;
            return values2;
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Error turning ");
            sb.append(str.substring(0, 6));
            sb.append(".. to MD5");
            AFLogger.afErrorLog(sb.toString(), e);
            return null;
        }
    }

    public static String AFInAppEventParameterName(String str) {
        int i = afInfoLog + 49;
        AFInAppEventParameterName = i % 128;
        String str2 = null;
        try {
            if (i % 2 == 0) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(str.getBytes(Charset.defaultCharset()));
                String AFInAppEventParameterName2 = AFInAppEventParameterName(messageDigest.digest());
                int i2 = afInfoLog + 25;
                AFInAppEventParameterName = i2 % 128;
                int i3 = i2 % 2;
                return AFInAppEventParameterName2;
            }
            MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
            messageDigest2.update(str.getBytes(Charset.defaultCharset()));
            String AFInAppEventParameterName3 = AFInAppEventParameterName(messageDigest2.digest());
            try {
                super.hashCode();
                throw null;
            } catch (Exception e) {
                str2 = AFInAppEventParameterName3;
                e = e;
                StringBuilder sb = new StringBuilder("Error turning ");
                sb.append(str.substring(0, 6));
                sb.append(".. to SHA-256");
                AFLogger.afErrorLog(sb.toString(), e);
                return str2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static String AFInAppEventParameterName(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if ((i < length ? '5' : '7') == '7') {
                return sb.toString();
            }
            int i2 = AFInAppEventParameterName + 121;
            afInfoLog = i2 % 128;
            int i3 = i2 % 2;
            sb.append(Integer.toString((bArr[i] & 255) + 256, 16).substring(1));
            i++;
            int i4 = AFInAppEventParameterName + 15;
            afInfoLog = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static String values(byte[] bArr) {
        Formatter formatter = new Formatter();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if ((i < length ? (char) 31 : Typography.greater) != 31) {
                break;
            }
            int i2 = AFInAppEventParameterName + 45;
            afInfoLog = i2 % 128;
            if (i2 % 2 == 0) {
                Object[] objArr = new Object[1];
                objArr[1] = Byte.valueOf(bArr[i]);
                formatter.format("%02x", objArr);
                i += 85;
            } else {
                formatter.format("%02x", Byte.valueOf(bArr[i]));
                i++;
            }
            int i3 = AFInAppEventParameterName + 77;
            afInfoLog = i3 % 128;
            int i4 = i3 % 2;
        }
        String obj = formatter.toString();
        formatter.close();
        int i5 = AFInAppEventParameterName + 9;
        afInfoLog = i5 % 128;
        if (!(i5 % 2 == 0)) {
            return obj;
        }
        int i6 = 47 / 0;
        return obj;
    }

    public static String AFKeystoreWrapper(String str, String str2) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str2.getBytes(Charset.defaultCharset()), "HmacSHA256"));
            String lowerCase = AFInAppEventParameterName(mac.doFinal(str.getBytes(Charset.defaultCharset()))).toLowerCase(Locale.getDefault());
            int i = afInfoLog + 65;
            AFInAppEventParameterName = i % 128;
            if (i % 2 != 0) {
                Object obj = null;
                super.hashCode();
                throw null;
            }
            return lowerCase;
        } catch (InvalidKeyException | NoSuchAlgorithmException e) {
            AFLogger.afErrorLog(e.getMessage(), e, true);
            return e.getMessage();
        }
    }

    public static boolean valueOf(Map<String, Object> map, String[] strArr, AFb1cSDK aFb1cSDK) throws IllegalStateException {
        int i = AFInAppEventParameterName + 123;
        afInfoLog = i % 128;
        Object obj = null;
        if ((i % 2 == 0 ? '3' : (char) 11) == 11) {
            if (!(map != null) || map.isEmpty()) {
                return false;
            }
            int length = strArr.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = AFInAppEventParameterName + 67;
                afInfoLog = i3 % 128;
                if (i3 % 2 != 0) {
                    if (!map.containsKey(strArr[i2])) {
                        return false;
                    }
                    i2++;
                    int i4 = afInfoLog + 83;
                    AFInAppEventParameterName = i4 % 128;
                    int i5 = i4 % 2;
                } else {
                    map.containsKey(strArr[i2]);
                    super.hashCode();
                    throw null;
                }
            }
            String str = (String) map.remove("sig");
            if (!(str != null)) {
                return false;
            }
            String AFInAppEventParameterName2 = AFb1cSDK.AFInAppEventParameterName();
            StringBuilder sb = new StringBuilder();
            sb.append(new JSONObject(map));
            sb.append(AFInAppEventParameterName2);
            return AFKeystoreWrapper(sb.toString(), AFa1aSDK.AFInAppEventParameterName(aFb1cSDK.values, aFb1cSDK.AFInAppEventType)).equals(str);
        }
        super.hashCode();
        throw null;
    }

    public static String values(Map<String, Object> map) {
        Object[] objArr = new Object[1];
        valueOf("椆阘郁㎂㿑嬺샀蠆됰푗蝦\ude1f", View.getDefaultSize(0, 0) + 12, objArr);
        String str = (String) map.get(((String) objArr[0]).intern());
        StringBuilder sb = new StringBuilder();
        sb.append(((String) map.get("appsflyerKey")).substring(0, 7));
        sb.append(((String) map.get("uid")).substring(0, 7));
        sb.append(str.substring(str.length() - 7));
        String values2 = values(sb.toString());
        int i = AFInAppEventParameterName + 115;
        afInfoLog = i % 128;
        int i2 = i % 2;
        return values2;
    }

    public static String AFKeystoreWrapper(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append((String) map.get("appsflyerKey"));
        Object[] objArr = new Object[1];
        valueOf("椆阘郁㎂㿑嬺샀蠆됰푗蝦\ude1f", 12 - (Process.myTid() >> 22), objArr);
        sb.append(map.get(((String) objArr[0]).intern()));
        String obj = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(obj);
        sb2.append(map.get("uid"));
        String obj2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(obj2);
        sb3.append(map.get("installDate"));
        String obj3 = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(obj3);
        sb4.append(map.get("counter"));
        String obj4 = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        sb5.append(obj4);
        sb5.append(map.get("iaecounter"));
        String values2 = values(AFKeystoreWrapper(sb5.toString()));
        int i = AFInAppEventParameterName + 19;
        afInfoLog = i % 128;
        int i2 = i % 2;
        return values2;
    }

    public static String values(String... strArr) {
        int i = afInfoLog + 111;
        AFInAppEventParameterName = i % 128;
        if ((i % 2 != 0 ? (char) 3 : 'F') != 3) {
            return TextUtils.join("\u2063", strArr);
        }
        TextUtils.join("\u2063", strArr);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r13 = r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void valueOf(java.lang.String r13, int r14, java.lang.Object[] r15) {
        /*
            if (r13 == 0) goto L6
            char[] r13 = r13.toCharArray()
        L6:
            char[] r13 = (char[]) r13
            java.lang.Object r0 = com.appsflyer.internal.AFg1kSDK.AFKeystoreWrapper
            monitor-enter(r0)
            int r1 = r13.length     // Catch: java.lang.Throwable -> L7a
            char[] r1 = new char[r1]     // Catch: java.lang.Throwable -> L7a
            r2 = 0
            com.appsflyer.internal.AFg1kSDK.AFInAppEventType = r2     // Catch: java.lang.Throwable -> L7a
            r3 = 2
            char[] r4 = new char[r3]     // Catch: java.lang.Throwable -> L7a
        L14:
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            int r6 = r13.length     // Catch: java.lang.Throwable -> L7a
            if (r5 >= r6) goto L71
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            char r5 = r13[r5]     // Catch: java.lang.Throwable -> L7a
            r4[r2] = r5     // Catch: java.lang.Throwable -> L7a
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            r6 = 1
            int r5 = r5 + r6
            char r5 = r13[r5]     // Catch: java.lang.Throwable -> L7a
            r4[r6] = r5     // Catch: java.lang.Throwable -> L7a
            r5 = 58224(0xe370, float:8.1589E-41)
            r7 = r2
        L2b:
            r8 = 16
            if (r7 >= r8) goto L5e
            char r8 = r4[r6]     // Catch: java.lang.Throwable -> L7a
            char r9 = r4[r2]     // Catch: java.lang.Throwable -> L7a
            int r10 = r9 + r5
            int r11 = r9 << 4
            char r12 = com.appsflyer.internal.AFb1zSDK.values     // Catch: java.lang.Throwable -> L7a
            int r11 = r11 + r12
            r10 = r10 ^ r11
            int r11 = r9 >>> 5
            char r12 = com.appsflyer.internal.AFb1zSDK.valueOf     // Catch: java.lang.Throwable -> L7a
            int r11 = r11 + r12
            r10 = r10 ^ r11
            int r8 = r8 - r10
            char r8 = (char) r8     // Catch: java.lang.Throwable -> L7a
            r4[r6] = r8     // Catch: java.lang.Throwable -> L7a
            int r10 = r8 + r5
            int r11 = r8 << 4
            char r12 = com.appsflyer.internal.AFb1zSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            int r11 = r11 + r12
            r10 = r10 ^ r11
            int r8 = r8 >>> 5
            char r11 = com.appsflyer.internal.AFb1zSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L7a
            int r8 = r8 + r11
            r8 = r8 ^ r10
            int r9 = r9 - r8
            char r8 = (char) r9     // Catch: java.lang.Throwable -> L7a
            r4[r2] = r8     // Catch: java.lang.Throwable -> L7a
            r8 = 40503(0x9e37, float:5.6757E-41)
            int r5 = r5 - r8
            int r7 = r7 + 1
            goto L2b
        L5e:
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            char r7 = r4[r2]     // Catch: java.lang.Throwable -> L7a
            r1[r5] = r7     // Catch: java.lang.Throwable -> L7a
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            int r5 = r5 + r6
            char r6 = r4[r6]     // Catch: java.lang.Throwable -> L7a
            r1[r5] = r6     // Catch: java.lang.Throwable -> L7a
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            int r5 = r5 + r3
            com.appsflyer.internal.AFg1kSDK.AFInAppEventType = r5     // Catch: java.lang.Throwable -> L7a
            goto L14
        L71:
            java.lang.String r13 = new java.lang.String     // Catch: java.lang.Throwable -> L7a
            r13.<init>(r1, r2, r14)     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7a
            r15[r2] = r13
            return
        L7a:
            r13 = move-exception
            monitor-exit(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1zSDK.valueOf(java.lang.String, int, java.lang.Object[]):void");
    }
}
