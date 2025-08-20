package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
/* loaded from: classes4.dex */
public final class AFb1vSDK {
    private final Map<String, Object> AFInAppEventParameterName;
    private final String AFInAppEventType;
    private final PackageManager valueOf;

    public AFb1vSDK() {
    }

    public static boolean AFInAppEventParameterName(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean valueOf(String str) {
        return str == null || str.trim().length() == 0;
    }

    public AFb1vSDK(AFb1bSDK aFb1bSDK, AFb1cSDK aFb1cSDK) {
        Intrinsics.checkNotNullParameter(aFb1bSDK, "");
        Intrinsics.checkNotNullParameter(aFb1cSDK, "");
        this.AFInAppEventParameterName = new LinkedHashMap();
        Context context = aFb1bSDK.AFInAppEventParameterName;
        this.valueOf = context != null ? context.getPackageManager() : null;
        String packageName = aFb1cSDK.values.AFInAppEventParameterName.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        this.AFInAppEventType = packageName;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        r2 = r3.getInstallSourceInfo(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> AFInAppEventType() {
        /*
            r5 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.AFInAppEventParameterName
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L71
            android.content.pm.PackageManager r0 = r5.valueOf     // Catch: java.lang.Exception -> L1c
            if (r0 == 0) goto L24
            java.lang.String r1 = r5.AFInAppEventType     // Catch: java.lang.Exception -> L1c
            java.lang.String r0 = r0.getInstallerPackageName(r1)     // Catch: java.lang.Exception -> L1c
            if (r0 == 0) goto L24
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.AFInAppEventParameterName     // Catch: java.lang.Exception -> L1c
            java.lang.String r2 = "installer_package"
            r1.put(r2, r0)     // Catch: java.lang.Exception -> L1c
            goto L24
        L1c:
            r0 = move-exception
            java.lang.String r1 = "Exception while getting the app's installer package. "
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            com.appsflyer.AFLogger.afErrorLog(r1, r0)
        L24:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L71
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.AFInAppEventParameterName
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r2 = r5.AFInAppEventType
            android.content.pm.PackageManager r3 = r5.valueOf
            if (r3 == 0) goto L6c
            android.content.pm.InstallSourceInfo r2 = androidx.tracing.Trace$$ExternalSyntheticApiModelOutline0.m(r3, r2)
            if (r2 == 0) goto L6c
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r3 = androidx.tracing.Trace$$ExternalSyntheticApiModelOutline0.m(r2)
            if (r3 == 0) goto L56
            java.lang.String r4 = "initiating_package"
            r1.put(r4, r3)
        L56:
            java.lang.String r3 = androidx.tracing.Trace$$ExternalSyntheticApiModelOutline0.m$1(r2)
            if (r3 == 0) goto L61
            java.lang.String r4 = "installing_package"
            r1.put(r4, r3)
        L61:
            java.lang.String r2 = androidx.tracing.Trace$$ExternalSyntheticApiModelOutline0.m$2(r2)
            if (r2 == 0) goto L6c
            java.lang.String r3 = "originating_package"
            r1.put(r3, r2)
        L6c:
            java.lang.String r2 = "install_source_info"
            r0.put(r2, r1)
        L71:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.AFInAppEventParameterName
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1vSDK.AFInAppEventType():java.util.Map");
    }
}
