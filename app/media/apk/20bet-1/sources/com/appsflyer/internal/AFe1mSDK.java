package com.appsflyer.internal;

import android.content.Context;
import android.os.Build;
import com.appsflyer.AFLogger;
/* loaded from: classes4.dex */
public final class AFe1mSDK {
    public final AFf1ySDK AFInAppEventParameterName;
    public final AFe1pSDK values;

    public AFe1mSDK() {
    }

    public static boolean AFInAppEventParameterName(Context context) {
        boolean isInstantApp;
        if (Build.VERSION.SDK_INT >= 26) {
            isInstantApp = context.getPackageManager().isInstantApp();
            return isInstantApp;
        }
        try {
            context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
            return true;
        } catch (ClassNotFoundException e) {
            AFLogger.afErrorLogForExcManagerOnly("InstantAppsRuntime not found", e, true);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AFe1mSDK(org.json.JSONObject r13) {
        /*
            r12 = this;
            r12.<init>()
            java.lang.String r0 = "exc_mngr"
            boolean r1 = r13.has(r0)
            java.lang.String r2 = "v1"
            java.lang.String r3 = "data"
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L4b
            org.json.JSONArray r0 = r13.getJSONArray(r0)     // Catch: java.lang.Throwable -> L4b
            org.json.JSONObject r0 = r0.optJSONObject(r4)     // Catch: java.lang.Throwable -> L4b
            org.json.JSONObject r0 = r0.optJSONObject(r3)     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r0 = java.util.Objects.requireNonNull(r0)     // Catch: java.lang.Throwable -> L4b
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Throwable -> L4b
            org.json.JSONObject r0 = r0.optJSONObject(r2)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "sdk_ver"
            java.lang.String r7 = r0.getString(r1)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "min"
            r6 = -1
            int r8 = r0.optInt(r1, r6)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "expire"
            int r9 = r0.optInt(r1, r6)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "ttl"
            r10 = -1
            long r10 = r0.optLong(r1, r10)     // Catch: java.lang.Throwable -> L4b
            com.appsflyer.internal.AFe1pSDK r0 = new com.appsflyer.internal.AFe1pSDK     // Catch: java.lang.Throwable -> L4b
            r6 = r0
            r6.<init>(r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L4b
            goto L4c
        L4b:
            r0 = r5
        L4c:
            java.lang.String r1 = "meta_data"
            boolean r6 = r13.has(r1)
            if (r6 == 0) goto L78
            org.json.JSONArray r13 = r13.getJSONArray(r1)     // Catch: java.lang.Throwable -> L78
            org.json.JSONObject r13 = r13.optJSONObject(r4)     // Catch: java.lang.Throwable -> L78
            org.json.JSONObject r13 = r13.optJSONObject(r3)     // Catch: java.lang.Throwable -> L78
            java.lang.Object r13 = java.util.Objects.requireNonNull(r13)     // Catch: java.lang.Throwable -> L78
            org.json.JSONObject r13 = (org.json.JSONObject) r13     // Catch: java.lang.Throwable -> L78
            org.json.JSONObject r13 = r13.optJSONObject(r2)     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = "send_rate"
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r1 = r13.optDouble(r1, r2)     // Catch: java.lang.Throwable -> L78
            com.appsflyer.internal.AFf1ySDK r13 = new com.appsflyer.internal.AFf1ySDK     // Catch: java.lang.Throwable -> L78
            r13.<init>(r1)     // Catch: java.lang.Throwable -> L78
            r5 = r13
        L78:
            r12.values = r0
            r12.AFInAppEventParameterName = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1mSDK.<init>(org.json.JSONObject):void");
    }

    public final int hashCode() {
        AFe1pSDK aFe1pSDK = this.values;
        if (aFe1pSDK != null) {
            return aFe1pSDK.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        AFf1ySDK aFf1ySDK;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AFe1mSDK aFe1mSDK = (AFe1mSDK) obj;
            AFe1pSDK aFe1pSDK = this.values;
            if (aFe1pSDK != null && aFe1pSDK.equals(aFe1mSDK.values) && (aFf1ySDK = this.AFInAppEventParameterName) != null && aFf1ySDK.equals(aFe1mSDK.AFInAppEventParameterName)) {
                return true;
            }
        }
        return false;
    }
}
