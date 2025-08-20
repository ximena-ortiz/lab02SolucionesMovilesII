package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
/* loaded from: classes4.dex */
public final class AFe1rSDK extends AFd1nSDK<Map<String, Object>> {
    private static final List<String> afInfoLog = Arrays.asList("googleplay", "playstore", "googleplaystore");
    private final AFe1lSDK AFLogger$LogLevel;
    private final AFb1fSDK AFVersionDeclaration;
    private Map<String, Object> afErrorLogForExcManagerOnly;
    private final AFc1qSDK afWarnLog;
    private final AFb1cSDK getLevel;
    private String init;

    @Override // com.appsflyer.internal.AFd1nSDK, com.appsflyer.internal.AFd1uSDK
    public final boolean AFInAppEventType() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AppsFlyerRequestListener afDebugLog() {
        return null;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final boolean afRDLog() {
        return false;
    }

    public AFe1rSDK(AFc1zSDK aFc1zSDK) {
        super(AFd1vSDK.GCDSDK, new AFd1vSDK[]{AFd1vSDK.RC_CDN}, aFc1zSDK, "GCD-FETCH");
        this.afWarnLog = aFc1zSDK.AFInAppEventType();
        this.AFVersionDeclaration = aFc1zSDK.AFKeystoreWrapper();
        this.AFLogger$LogLevel = aFc1zSDK.AFLogger();
        this.getLevel = aFc1zSDK.AFInAppEventParameterName();
        this.valueOf.add(AFd1vSDK.CONVERSION);
        this.valueOf.add(AFd1vSDK.LAUNCH);
    }

    @Override // com.appsflyer.internal.AFd1nSDK, com.appsflyer.internal.AFd1uSDK
    public final void valueOf() {
        super.valueOf();
        Map<String, Object> map = this.afErrorLogForExcManagerOnly;
        String str = this.init;
        if (map != null) {
            AFe1pSDK.AFInAppEventType(map);
        } else if (str != null && !str.isEmpty()) {
            AFe1pSDK.AFInAppEventType(str);
        } else {
            AFe1pSDK.AFInAppEventType("Unknown error");
        }
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    public final AFc1nSDK<Map<String, Object>> AFKeystoreWrapper(String str) {
        String str2;
        String values = AFa1dSDK.values(this.AFVersionDeclaration, this.getLevel.AFKeystoreWrapper());
        if (values != null && !values.trim().isEmpty()) {
            if (!afInfoLog.contains(values.toLowerCase(Locale.getDefault()))) {
                str2 = "-".concat(String.valueOf(values));
                AFc1nSDK<Map<String, Object>> AFInAppEventType = this.afWarnLog.AFInAppEventType(str2, str);
                StringBuilder sb = new StringBuilder("[GCD-B01] URL: ");
                sb.append(AFInAppEventType.valueOf.AFInAppEventParameterName);
                AFc1pSDK.AFKeystoreWrapper(sb.toString());
                return AFInAppEventType;
            }
            AFLogger.afWarnLog(String.format("[GCD] AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", values));
        }
        str2 = "";
        AFc1nSDK<Map<String, Object>> AFInAppEventType2 = this.afWarnLog.AFInAppEventType(str2, str);
        StringBuilder sb2 = new StringBuilder("[GCD-B01] URL: ");
        sb2.append(AFInAppEventType2.valueOf.AFInAppEventParameterName);
        AFc1pSDK.AFKeystoreWrapper(sb2.toString());
        return AFInAppEventType2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d A[Catch: all -> 0x0107, Exception -> 0x0109, AFd1wSDK -> 0x0138, TryCatch #3 {AFd1wSDK -> 0x0138, Exception -> 0x0109, blocks: (B:12:0x0025, B:15:0x002f, B:22:0x003f, B:30:0x0052, B:33:0x0069, B:35:0x007d, B:37:0x0098, B:39:0x009e, B:40:0x00a9, B:42:0x00af, B:44:0x00b5, B:45:0x00cb, B:46:0x00dc, B:48:0x00fc, B:49:0x0101), top: B:68:0x0025, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00af A[Catch: all -> 0x0107, Exception -> 0x0109, AFd1wSDK -> 0x0138, TryCatch #3 {AFd1wSDK -> 0x0138, Exception -> 0x0109, blocks: (B:12:0x0025, B:15:0x002f, B:22:0x003f, B:30:0x0052, B:33:0x0069, B:35:0x007d, B:37:0x0098, B:39:0x009e, B:40:0x00a9, B:42:0x00af, B:44:0x00b5, B:45:0x00cb, B:46:0x00dc, B:48:0x00fc, B:49:0x0101), top: B:68:0x0025, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fc A[Catch: all -> 0x0107, Exception -> 0x0109, AFd1wSDK -> 0x0138, TryCatch #3 {AFd1wSDK -> 0x0138, Exception -> 0x0109, blocks: (B:12:0x0025, B:15:0x002f, B:22:0x003f, B:30:0x0052, B:33:0x0069, B:35:0x007d, B:37:0x0098, B:39:0x009e, B:40:0x00a9, B:42:0x00af, B:44:0x00b5, B:45:0x00cb, B:46:0x00dc, B:48:0x00fc, B:49:0x0101), top: B:68:0x0025, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0052 A[SYNTHETIC] */
    @Override // com.appsflyer.internal.AFd1nSDK, com.appsflyer.internal.AFd1uSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.appsflyer.internal.AFd1ySDK values() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1rSDK.values():com.appsflyer.internal.AFd1ySDK");
    }
}
