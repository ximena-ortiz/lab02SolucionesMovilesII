package com.appsflyer.internal;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.browser.trusted.sharing.ShareTarget;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.common.ConnectionResult;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.Device;
import io.sentry.protocol.Mechanism;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class AFc1qSDK {
    private static String AFInAppEventType = null;
    private static int AFLogger$LogLevel = 1;
    private static int afDebugLog;
    private static char[] afInfoLog;
    private static long afRDLog;
    public static String valueOf;
    private static String values;
    private final AFb1cSDK AFInAppEventParameterName;
    private final AFc1pSDK AFKeystoreWrapper;
    private final AFc1cSDK AFLogger;
    private final AppsFlyerProperties afErrorLog;

    static void AFInAppEventType() {
        afInfoLog = new char[]{'A', 38861, 12155, 51026, 24261, 63024, 36460, 9676, 48428, 21878, 60636, 33852, 55659, 20176, 63038, 7782, 34753};
        afRDLog = -3902864565468424277L;
    }

    static {
        AFInAppEventType();
        AFInAppEventType = "https://%smonitorsdk.%s/remote-debug?app_id=";
        valueOf = "https://%sgcdsdk.%s/install_data/v5.0/";
        values = "https://%sonelink.%s/shortlink-sdk/v2";
        int i = AFLogger$LogLevel + 29;
        afDebugLog = i % 128;
        int i2 = i % 2;
    }

    public AFc1qSDK(AFc1pSDK aFc1pSDK, AFb1cSDK aFb1cSDK, AppsFlyerProperties appsFlyerProperties, AFc1cSDK aFc1cSDK) {
        this.AFKeystoreWrapper = aFc1pSDK;
        this.AFInAppEventParameterName = aFb1cSDK;
        this.afErrorLog = appsFlyerProperties;
        this.AFLogger = aFc1cSDK;
    }

    public final AFc1nSDK<String> values(Map<String, Object> map, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("https://%sars.%s/api/v2/android/validate_subscription?app_id=", AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.valueOf().getHostName()));
        sb.append(this.AFInAppEventParameterName.values.AFInAppEventParameterName.getPackageName());
        try {
            AFc1nSDK<String> values2 = values(new AFb1ySDK(sb.toString(), (byte[]) ((Class) AFa1wSDK.AFKeystoreWrapper((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 72, 37 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) ((-1) - Process.getGidForName("")))).getMethod("AFInAppEventParameterName", Map.class, String.class).invoke(null, map, str), ShareTarget.METHOD_POST, Collections.emptyMap(), true), new AFc1jSDK());
            int i = AFLogger$LogLevel + 111;
            afDebugLog = i % 128;
            if ((i % 2 != 0 ? '/' : '@') == '@') {
                return values2;
            }
            throw null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public final AFc1nSDK<String> AFInAppEventParameterName(Map<String, Object> map, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("https://%sviap.%s/api/v1/android/validate_purchase?app_id=", AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.valueOf().getHostName()));
        sb.append(this.AFInAppEventParameterName.values.AFInAppEventParameterName.getPackageName());
        try {
            AFc1nSDK<String> values2 = values(new AFb1ySDK(sb.toString(), (byte[]) ((Class) AFa1wSDK.AFKeystoreWrapper(73 - Color.alpha(0), 37 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (KeyEvent.getMaxKeyCode() >> 16))).getMethod("AFInAppEventParameterName", Map.class, String.class).invoke(null, map, str), ShareTarget.METHOD_POST, Collections.emptyMap(), true), new AFc1jSDK());
            int i = afDebugLog + 75;
            AFLogger$LogLevel = i % 128;
            int i2 = i % 2;
            return values2;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public final AFc1nSDK<String> AFInAppEventParameterName(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(AFInAppEventType, AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.valueOf().getHostName()));
        sb.append(this.AFInAppEventParameterName.values.AFInAppEventParameterName.getPackageName());
        AFc1nSDK<String> values2 = values(new AFb1ySDK(sb.toString(), new JSONObject(map).toString().getBytes(Charset.defaultCharset()), ShareTarget.METHOD_POST, Collections.emptyMap(), false, false), new AFc1jSDK());
        int i = AFLogger$LogLevel + 109;
        afDebugLog = i % 128;
        if ((i % 2 != 0 ? 'S' : '%') != '%') {
            int i2 = 18 / 0;
        }
        return values2;
    }

    public final AFc1nSDK<AFf1vSDK> AFInAppEventType(boolean z, boolean z2, String str, int i) {
        String str2;
        String str3;
        int i2 = afDebugLog + 95;
        AFLogger$LogLevel = i2 % 128;
        int i3 = i2 % 2;
        AFc1cSDK aFc1cSDK = this.AFLogger;
        Intrinsics.checkNotNullParameter(str, "");
        String str4 = (z ? '/' : 'J') != '/' ? AFc1cSDK.AFKeystoreWrapper : AFc1cSDK.valueOf;
        if (z2) {
            int i4 = afDebugLog + 37;
            AFLogger$LogLevel = i4 % 128;
            int i5 = i4 % 2;
            str2 = "stg";
        } else {
            str2 = "";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArr = new Object[4];
        if (AFc1cSDK.AFInAppEventParameterName()) {
            int i6 = AFLogger$LogLevel + 1;
            afDebugLog = i6 % 128;
            if ((i6 % 2 != 0 ? '\t' : '/') == '\t') {
                String str5 = (String) aFc1cSDK.values.getValue();
                throw null;
            }
            str3 = (String) aFc1cSDK.values.getValue();
        } else {
            str3 = "";
        }
        objArr[0] = str3;
        objArr[1] = str2;
        objArr[2] = aFc1cSDK.AFInAppEventType();
        objArr[3] = str;
        String format = String.format(str4, Arrays.copyOf(objArr, 4));
        Intrinsics.checkNotNullExpressionValue(format, "");
        AFb1ySDK aFb1ySDK = new AFb1ySDK(format, ShareTarget.METHOD_GET);
        aFb1ySDK.afDebugLog = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        return values(aFb1ySDK, new AFc1kSDK());
    }

    public final AFc1nSDK<String> AFKeystoreWrapper(AFa1qSDK aFa1qSDK, String str, AFb1bSDK aFb1bSDK) {
        try {
            Object obj = null;
            AFc1nSDK<String> values2 = values(new AFb1ySDK(aFa1qSDK.afInfoLog, (byte[]) ((Class) AFa1wSDK.AFKeystoreWrapper(74 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 36 - TextUtils.indexOf((CharSequence) "", '0'), (char) (ViewConfiguration.getScrollDefaultDelay() >> 16))).getMethod("AFKeystoreWrapper", AFa1qSDK.class, String.class, AFb1bSDK.class).invoke(null, aFa1qSDK, str, aFb1bSDK), ShareTarget.METHOD_POST, Collections.emptyMap(), aFa1qSDK.AFKeystoreWrapper()), new AFc1jSDK());
            int i = afDebugLog + 31;
            AFLogger$LogLevel = i % 128;
            if ((i % 2 == 0 ? 'Q' : ')') != 'Q') {
                return values2;
            }
            super.hashCode();
            throw null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public final AFc1nSDK<Map<String, Object>> AFInAppEventType(String str, String str2) {
        String packageName = this.AFInAppEventParameterName.values.AFInAppEventParameterName.getPackageName();
        AFb1cSDK aFb1cSDK = this.AFInAppEventParameterName;
        AFc1nSDK<Map<String, Object>> values2 = values(AFc1oSDK.AFKeystoreWrapper(packageName, AFa1aSDK.AFInAppEventParameterName(aFb1cSDK.values, aFb1cSDK.AFInAppEventType), str, str2), new AFc1iSDK());
        int i = AFLogger$LogLevel + 117;
        afDebugLog = i % 128;
        int i2 = i % 2;
        return values2;
    }

    public final AFc1nSDK<String> values(AFe1eSDK aFe1eSDK) {
        AFc1nSDK<String> values2 = values(new AFb1ySDK(aFe1eSDK.afInfoLog, aFe1eSDK.valueOf(), ShareTarget.METHOD_POST, Collections.emptyMap(), true), new AFc1jSDK());
        int i = afDebugLog + 63;
        AFLogger$LogLevel = i % 128;
        if (!(i % 2 == 0)) {
            return values2;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    public final AFc1nSDK<String> valueOf(String str, Map<String, String> map, String str2, UUID uuid, String str3) {
        String obj = uuid.toString();
        HashMap hashMap = new HashMap();
        hashMap.put("ttl", "-1");
        hashMap.put(DebugImage.JsonKeys.UUID, obj);
        hashMap.put("data", map);
        hashMap.put(Mechanism.JsonKeys.META, AFKeystoreWrapper());
        if ((str2 != null ? 'U' : (char) 19) != 19) {
            int i = AFLogger$LogLevel + 1;
            afDebugLog = i % 128;
            char c = i % 2 != 0 ? 'V' : (char) 2;
            hashMap.put("brand_domain", str2);
            if (c != 2) {
                throw null;
            }
            int i2 = AFLogger$LogLevel + 111;
            afDebugLog = i2 % 128;
            int i3 = i2 % 2;
        }
        String jSONObject = AFa1rSDK.values(hashMap).toString();
        HashMap hashMap2 = new HashMap();
        Object[] objArr = new Object[1];
        valueOf((char) View.resolveSize(0, 0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 11, Color.blue(0), objArr);
        hashMap2.put(((String) objArr[0]).intern(), values(str3, obj, ShareTarget.METHOD_POST, jSONObject));
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(values, AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.valueOf().getHostName()));
        sb.append("/");
        sb.append(str);
        return AFKeystoreWrapper(new AFb1ySDK(sb.toString(), jSONObject.getBytes(Charset.defaultCharset()), ShareTarget.METHOD_POST, hashMap2, false), (AFc1fSDK) new AFc1jSDK(), true);
    }

    public final AFc1nSDK<Map<String, String>> AFKeystoreWrapper(String str, String str2, UUID uuid, String str3) {
        String obj = uuid.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(values, AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.valueOf().getHostName()));
        sb.append("/");
        sb.append(str);
        sb.append("?id=");
        sb.append(str2);
        String obj2 = sb.toString();
        Map<String, Object> AFKeystoreWrapper = AFKeystoreWrapper();
        String valueOf2 = String.valueOf(AFKeystoreWrapper.get("build_number"));
        HashMap hashMap = new HashMap();
        hashMap.put("Af-UUID", uuid.toString());
        hashMap.put("Af-Meta-Sdk-Ver", valueOf2);
        hashMap.put("Af-Meta-Counter", String.valueOf(AFKeystoreWrapper.get("counter")));
        hashMap.put("Af-Meta-Model", String.valueOf(AFKeystoreWrapper.get(Device.JsonKeys.MODEL)));
        hashMap.put("Af-Meta-Platform", String.valueOf(AFKeystoreWrapper.get("platformextension")));
        hashMap.put("Af-Meta-System-Version", String.valueOf(AFKeystoreWrapper.get("sdk")));
        Object[] objArr = new Object[1];
        valueOf((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), (Process.myTid() >> 22) + 12, ViewConfiguration.getJumpTapTimeout() >> 16, objArr);
        hashMap.put(((String) objArr[0]).intern(), values(str3, obj, ShareTarget.METHOD_GET, obj, str, str2, valueOf2));
        AFc1nSDK<Map<String, String>> values2 = values(new AFb1ySDK(obj2, null, ShareTarget.METHOD_GET, hashMap, false), new AFc1eSDK());
        int i = AFLogger$LogLevel + 5;
        afDebugLog = i % 128;
        int i2 = i % 2;
        return values2;
    }

    public final AFc1nSDK<String> values(String str) {
        AFb1ySDK aFb1ySDK = new AFb1ySDK(str, null, ShareTarget.METHOD_GET, Collections.emptyMap(), false);
        aFb1ySDK.afDebugLog = 10000;
        aFb1ySDK.AFKeystoreWrapper = false;
        AFc1nSDK<String> values2 = values(aFb1ySDK, new AFc1jSDK());
        int i = afDebugLog + 119;
        AFLogger$LogLevel = i % 128;
        if ((i % 2 == 0 ? (char) 22 : '\\') != 22) {
            return values2;
        }
        throw null;
    }

    private <T> AFc1nSDK<T> values(AFb1ySDK aFb1ySDK, AFc1fSDK<T> aFc1fSDK) {
        int i = AFLogger$LogLevel + 29;
        afDebugLog = i % 128;
        int i2 = i % 2;
        AFc1nSDK<T> AFKeystoreWrapper = AFKeystoreWrapper(aFb1ySDK, aFc1fSDK, valueOf());
        int i3 = AFLogger$LogLevel + 107;
        afDebugLog = i3 % 128;
        if (i3 % 2 == 0) {
            return AFKeystoreWrapper;
        }
        int i4 = 22 / 0;
        return AFKeystoreWrapper;
    }

    private Map<String, Object> AFKeystoreWrapper() {
        HashMap hashMap = new HashMap();
        hashMap.put("build_number", "6.12.1");
        hashMap.put("counter", Integer.valueOf(this.AFInAppEventParameterName.AFInAppEventType.AFInAppEventType("appsFlyerCount", 0)));
        hashMap.put(Device.JsonKeys.MODEL, Build.MODEL);
        Object[] objArr = new Object[1];
        valueOf((char) (55561 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 5, (ViewConfiguration.getTouchSlop() >> 8) + 12, objArr);
        hashMap.put(((String) objArr[0]).intern(), Build.BRAND);
        hashMap.put("sdk", Integer.toString(Build.VERSION.SDK_INT));
        AFb1cSDK aFb1cSDK = this.AFInAppEventParameterName;
        hashMap.put("app_version_name", AFa1cSDK.AFInAppEventParameterName(aFb1cSDK.values.AFInAppEventParameterName, aFb1cSDK.values.AFInAppEventParameterName.getPackageName()));
        hashMap.put("app_id", this.AFInAppEventParameterName.values.AFInAppEventParameterName.getPackageName());
        hashMap.put("platformextension", new AFb1xSDK().values());
        int i = afDebugLog + 103;
        AFLogger$LogLevel = i % 128;
        int i2 = i % 2;
        return hashMap;
    }

    private static String values(String str, String str2, String... strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        arrayList.add(1, "v2");
        String values2 = AFb1zSDK.values((String[]) arrayList.toArray(new String[0]));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append("v2");
        String AFKeystoreWrapper = AFb1zSDK.AFKeystoreWrapper(values2, sb.toString());
        int i = AFLogger$LogLevel + 123;
        afDebugLog = i % 128;
        if ((i % 2 != 0 ? 'Z' : '*') == '*') {
            return AFKeystoreWrapper;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        if ((r5.afErrorLog.getBoolean(com.appsflyer.AppsFlyerProperties.HTTP_CACHE, false)) != true) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        r0 = com.appsflyer.internal.AFc1qSDK.afDebugLog + 97;
        com.appsflyer.internal.AFc1qSDK.AFLogger$LogLevel = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
        if ((r0 % 2) == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
        if (r5.afErrorLog.getBoolean(com.appsflyer.AppsFlyerProperties.HTTP_CACHE, true) == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean valueOf() {
        /*
            r5 = this;
            int r0 = com.appsflyer.internal.AFc1qSDK.AFLogger$LogLevel
            int r0 = r0 + 21
            int r1 = r0 % 128
            com.appsflyer.internal.AFc1qSDK.afDebugLog = r1
            int r0 = r0 % 2
            r1 = 73
            if (r0 == 0) goto L10
            r0 = r1
            goto L12
        L10:
            r0 = 29
        L12:
            java.lang.String r2 = "http_cache"
            r3 = 0
            r4 = 1
            if (r0 == r1) goto L21
            com.appsflyer.AppsFlyerProperties r0 = r5.afErrorLog
            boolean r0 = r0.getBoolean(r2, r4)
            if (r0 != 0) goto L3d
            goto L2e
        L21:
            com.appsflyer.AppsFlyerProperties r0 = r5.afErrorLog
            boolean r0 = r0.getBoolean(r2, r3)
            if (r0 != 0) goto L2b
            r0 = r3
            goto L2c
        L2b:
            r0 = r4
        L2c:
            if (r0 == r4) goto L3d
        L2e:
            int r0 = com.appsflyer.internal.AFc1qSDK.afDebugLog
            int r0 = r0 + 97
            int r1 = r0 % 128
            com.appsflyer.internal.AFc1qSDK.AFLogger$LogLevel = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L3b
            return r4
        L3b:
            r0 = 0
            throw r0
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1qSDK.valueOf():boolean");
    }

    private <T> AFc1nSDK<T> AFKeystoreWrapper(AFb1ySDK aFb1ySDK, AFc1fSDK<T> aFc1fSDK, boolean z) {
        aFb1ySDK.valueOf = z;
        AFc1pSDK aFc1pSDK = this.AFKeystoreWrapper;
        AFc1nSDK<T> aFc1nSDK = new AFc1nSDK<>(aFb1ySDK, aFc1pSDK.valueOf, aFc1pSDK.values, aFc1fSDK);
        int i = afDebugLog + 27;
        AFLogger$LogLevel = i % 128;
        if ((i % 2 == 0 ? '\t' : '7') != '\t') {
            return aFc1nSDK;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    private static void valueOf(char c, int i, int i2, Object[] objArr) {
        String str;
        synchronized (AFg1iSDK.valueOf) {
            char[] cArr = new char[i];
            AFg1iSDK.values = 0;
            while (AFg1iSDK.values < i) {
                cArr[AFg1iSDK.values] = (char) ((afInfoLog[AFg1iSDK.values + i2] ^ (AFg1iSDK.values * afRDLog)) ^ c);
                AFg1iSDK.values++;
            }
            str = new String(cArr);
        }
        objArr[0] = str;
    }
}
