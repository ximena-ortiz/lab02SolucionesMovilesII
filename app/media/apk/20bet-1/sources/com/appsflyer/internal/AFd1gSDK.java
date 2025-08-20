package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFc1uSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import io.sentry.protocol.App;
import io.sentry.protocol.Device;
import java.text.SimpleDateFormat;
import java.util.Locale;
/* loaded from: classes4.dex */
public final class AFd1gSDK extends AFd1eSDK {
    private static long AppsFlyer2dXConversionCallback = 6533378919008962864L;
    private static int init = 1;
    private static int onInstallConversionFailureNative;
    private final String AFVersionDeclaration;
    private final AFe1tSDK afErrorLogForExcManagerOnly;
    private final AFb1bSDK afWarnLog;
    private final AFb1cSDK getLevel;

    public AFd1gSDK(String str, AFc1zSDK aFc1zSDK) {
        super(new AFe1qSDK(aFc1zSDK.onAppOpenAttributionNative().AFInAppEventParameterName), aFc1zSDK, str);
        this.getLevel = aFc1zSDK.AFInAppEventParameterName();
        this.afWarnLog = aFc1zSDK.onAppOpenAttributionNative();
        this.AFVersionDeclaration = str;
        this.afErrorLogForExcManagerOnly = aFc1zSDK.afRDLog();
    }

    @Override // com.appsflyer.internal.AFd1nSDK, com.appsflyer.internal.AFd1uSDK
    public final void valueOf() {
        super.valueOf();
        ResponseNetwork responseNetwork = ((AFd1nSDK) this).AFLogger;
        if ((responseNetwork != null ? 'R' : (char) 14) != 'R') {
            return;
        }
        int i = init + 45;
        onInstallConversionFailureNative = i % 128;
        int i2 = i % 2;
        if (!responseNetwork.isSuccessful()) {
            return;
        }
        int i3 = onInstallConversionFailureNative + 121;
        init = i3 % 128;
        boolean z = i3 % 2 == 0;
        AFLogger$LogLevel();
        if (!z) {
            return;
        }
        int i4 = 99 / 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.appsflyer.internal.AFd1eSDK
    public final void values(AFa1qSDK aFa1qSDK) {
        int i = onInstallConversionFailureNative + 27;
        init = i % 128;
        if (i % 2 == 0) {
            super.values(aFa1qSDK);
            Context context = this.afWarnLog.AFInAppEventParameterName;
            AFa1dSDK.valueOf();
            Object obj = null;
            super.hashCode();
            throw null;
        }
        super.values(aFa1qSDK);
        Context context2 = this.afWarnLog.AFInAppEventParameterName;
        AFa1dSDK valueOf = AFa1dSDK.valueOf();
        if (context2 == null) {
            throw new IllegalStateException("Context is not provided, can't send register request");
        }
        if (valueOf.AFKeystoreWrapper()) {
            AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
            throw new IllegalStateException("CustomerUserId not set, register is not sent");
        }
        PackageManager packageManager = context2.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
            aFa1qSDK.AFInAppEventParameterName("app_version_code", Integer.toString(packageInfo.versionCode));
            aFa1qSDK.AFInAppEventParameterName("app_version_name", packageInfo.versionName);
            aFa1qSDK.AFInAppEventParameterName(App.JsonKeys.APP_NAME, packageManager.getApplicationLabel(packageInfo.applicationInfo).toString());
            aFa1qSDK.AFInAppEventParameterName("installDate", AFa1dSDK.values(new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US), packageInfo.firstInstallTime));
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting application version info.", th);
        }
        this.afErrorLogForExcManagerOnly.valueOf(aFa1qSDK.AFInAppEventType());
        String values = AFa1dSDK.values();
        if (!(values == null)) {
            aFa1qSDK.AFInAppEventParameterName("appUserId", values);
        }
        try {
            aFa1qSDK.AFInAppEventParameterName(Device.JsonKeys.MODEL, Build.MODEL);
            Object[] objArr = new Object[1];
            AFInAppEventType("祪龊叕刣礈雈䇔䧝巎", ViewConfiguration.getKeyRepeatTimeout() >> 16, objArr);
            aFa1qSDK.AFInAppEventParameterName(((String) objArr[0]).intern(), Build.BRAND);
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Exception while collecting device brand and model.", th2);
        }
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i2 = onInstallConversionFailureNative + 39;
            init = i2 % 128;
            int i3 = i2 % 2;
            aFa1qSDK.AFInAppEventParameterName(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            int i4 = init + 119;
            onInstallConversionFailureNative = i4 % 128;
            int i5 = i4 % 2;
        }
        AFc1uSDK.AFa1wSDK values2 = AFa1bSDK.values(context2.getContentResolver());
        if (values2 != null) {
            int i6 = init + 91;
            onInstallConversionFailureNative = i6 % 128;
            if (i6 % 2 == 0) {
                aFa1qSDK.AFInAppEventParameterName("amazon_aid", values2.AFInAppEventParameterName);
                aFa1qSDK.AFInAppEventParameterName("amazon_aid_limit", String.valueOf(values2.AFInAppEventType));
            } else {
                aFa1qSDK.AFInAppEventParameterName("amazon_aid", values2.AFInAppEventParameterName);
                aFa1qSDK.AFInAppEventParameterName("amazon_aid_limit", String.valueOf(values2.AFInAppEventType));
                int i7 = 80 / 0;
            }
        }
        String string = AppsFlyerProperties.getInstance().getString("advertiserId");
        if (string != null) {
            aFa1qSDK.AFInAppEventParameterName("advertiserId", string);
        }
        aFa1qSDK.AFInAppEventParameterName("devkey", ((AFd1nSDK) this).afRDLog.AFInAppEventType);
        aFa1qSDK.AFInAppEventParameterName("uid", AFa1aSDK.AFInAppEventParameterName(this.afWarnLog, this.AFLogger$LogLevel));
        aFa1qSDK.AFInAppEventParameterName("af_gcm_token", this.AFVersionDeclaration);
        aFa1qSDK.AFInAppEventParameterName("launch_counter", Integer.toString(this.AFLogger$LogLevel.AFInAppEventType("appsFlyerCount", 0)));
        aFa1qSDK.AFInAppEventParameterName("sdk", Integer.toString(Build.VERSION.SDK_INT));
        String AFKeystoreWrapper = this.getLevel.AFKeystoreWrapper();
        if (AFKeystoreWrapper != null) {
            aFa1qSDK.AFInAppEventParameterName(AppsFlyerProperties.CHANNEL, AFKeystoreWrapper);
        }
    }

    @Override // com.appsflyer.internal.AFd1eSDK, com.appsflyer.internal.AFd1nSDK
    protected final boolean afRDLog() {
        int i = onInstallConversionFailureNative + 61;
        int i2 = i % 128;
        init = i2;
        int i3 = i % 2;
        int i4 = i2 + 111;
        onInstallConversionFailureNative = i4 % 128;
        if ((i4 % 2 != 0 ? '?' : (char) 24) != 24) {
            int i5 = 67 / 0;
        }
        return false;
    }

    private void AFLogger$LogLevel() {
        int i = init + 115;
        onInstallConversionFailureNative = i % 128;
        int i2 = i % 2;
        this.AFLogger$LogLevel.valueOf("sentRegisterRequestToAF", true);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        int i3 = init + 11;
        onInstallConversionFailureNative = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r8 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void AFInAppEventType(java.lang.String r8, int r9, java.lang.Object[] r10) {
        /*
            if (r8 == 0) goto L6
            char[] r8 = r8.toCharArray()
        L6:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.appsflyer.internal.AFg1nSDK.AFInAppEventParameterName
            monitor-enter(r0)
            long r1 = com.appsflyer.internal.AFd1gSDK.AppsFlyer2dXConversionCallback     // Catch: java.lang.Throwable -> L49
            char[] r8 = com.appsflyer.internal.AFg1nSDK.valueOf(r1, r8, r9)     // Catch: java.lang.Throwable -> L49
            r9 = 4
            com.appsflyer.internal.AFg1nSDK.AFKeystoreWrapper = r9     // Catch: java.lang.Throwable -> L49
        L14:
            int r1 = com.appsflyer.internal.AFg1nSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L49
            int r2 = r8.length     // Catch: java.lang.Throwable -> L49
            if (r1 >= r2) goto L3d
            int r1 = com.appsflyer.internal.AFg1nSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L49
            int r1 = r1 - r9
            com.appsflyer.internal.AFg1nSDK.AFInAppEventType = r1     // Catch: java.lang.Throwable -> L49
            int r1 = com.appsflyer.internal.AFg1nSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L49
            int r2 = com.appsflyer.internal.AFg1nSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L49
            char r2 = r8[r2]     // Catch: java.lang.Throwable -> L49
            int r3 = com.appsflyer.internal.AFg1nSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L49
            int r3 = r3 % r9
            char r3 = r8[r3]     // Catch: java.lang.Throwable -> L49
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L49
            int r4 = com.appsflyer.internal.AFg1nSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L49
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L49
            long r6 = com.appsflyer.internal.AFd1gSDK.AppsFlyer2dXConversionCallback     // Catch: java.lang.Throwable -> L49
            long r4 = r4 * r6
            long r2 = r2 ^ r4
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L49
            char r2 = (char) r2     // Catch: java.lang.Throwable -> L49
            r8[r1] = r2     // Catch: java.lang.Throwable -> L49
            int r1 = com.appsflyer.internal.AFg1nSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L49
            int r1 = r1 + 1
            com.appsflyer.internal.AFg1nSDK.AFKeystoreWrapper = r1     // Catch: java.lang.Throwable -> L49
            goto L14
        L3d:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L49
            int r2 = r8.length     // Catch: java.lang.Throwable -> L49
            int r2 = r2 - r9
            r1.<init>(r8, r9, r2)     // Catch: java.lang.Throwable -> L49
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L49
            r8 = 0
            r10[r8] = r1
            return
        L49:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1gSDK.AFInAppEventType(java.lang.String, int, java.lang.Object[]):void");
    }
}
