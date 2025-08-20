package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.net.MalformedURLException;
import java.net.URL;
/* loaded from: classes4.dex */
public final class AFd1fSDK extends AFd1nSDK<String> {
    private final AFe1eSDK afInfoLog;

    @Override // com.appsflyer.internal.AFd1nSDK
    protected final boolean afRDLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    protected final AFc1nSDK<String> AFKeystoreWrapper(String str) {
        String encodeToString = Base64.encodeToString(this.afInfoLog.valueOf(), 2);
        AFLogger.afInfoLog("cached data: ".concat(String.valueOf(encodeToString)));
        ((AFd1nSDK) this).afDebugLog.valueOf(this.afInfoLog.afInfoLog, encodeToString);
        return ((AFd1nSDK) this).afErrorLog.values(this.afInfoLog);
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    protected final AppsFlyerRequestListener afDebugLog() {
        return this.afInfoLog.AFInAppEventType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AFd1fSDK(com.appsflyer.internal.AFe1eSDK r8, com.appsflyer.internal.AFc1zSDK r9) {
        /*
            r7 = this;
            com.appsflyer.internal.AFd1vSDK r0 = r8.afWarnLog
            if (r0 == 0) goto L7
            com.appsflyer.internal.AFd1vSDK r0 = r8.afWarnLog
            goto L9
        L7:
            com.appsflyer.internal.AFd1vSDK r0 = com.appsflyer.internal.AFd1vSDK.CACHED_EVENT
        L9:
            r2 = r0
            r0 = 1
            com.appsflyer.internal.AFd1vSDK[] r3 = new com.appsflyer.internal.AFd1vSDK[r0]
            r0 = 0
            com.appsflyer.internal.AFd1vSDK r1 = com.appsflyer.internal.AFd1vSDK.RC_CDN
            r3[r0] = r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r8.valueOf
            r0.append(r1)
            java.lang.String r1 = "-"
            r0.append(r1)
            java.lang.String r1 = valueOf(r8)
            r0.append(r1)
            java.lang.String r5 = r0.toString()
            java.lang.String r6 = r8.valueOf
            r1 = r7
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r7.afInfoLog = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1fSDK.<init>(com.appsflyer.internal.AFe1eSDK, com.appsflyer.internal.AFc1zSDK):void");
    }

    private static String valueOf(AFe1eSDK aFe1eSDK) {
        try {
            return new URL(aFe1eSDK.afInfoLog).getHost();
        } catch (MalformedURLException unused) {
            return "";
        }
    }
}
