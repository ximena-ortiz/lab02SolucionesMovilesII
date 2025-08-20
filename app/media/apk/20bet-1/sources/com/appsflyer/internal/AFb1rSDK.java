package com.appsflyer.internal;

import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.amplitude.api.Constants;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFd1tSDK;
import io.sentry.protocol.Device;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.text.Typography;
import org.json.JSONObject;
import org.objectweb.asm.signature.SignatureVisitor;
/* loaded from: classes4.dex */
public final class AFb1rSDK implements AFb1wSDK {
    private static int afErrorLog = 1;
    private static char[] afInfoLog = {'h', 214, 212, 214, Typography.times};
    private static int afRDLog;
    private List<String> AFInAppEventType = new ArrayList();
    private boolean AFInAppEventParameterName = true;
    private final Map<String, Object> values = new HashMap();
    private String AFLogger = "-1";
    private boolean afDebugLog = true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
    private int valueOf = 0;
    private boolean AFKeystoreWrapper = false;

    @Override // com.appsflyer.internal.AFb1wSDK
    public final synchronized void AFInAppEventType(String str) {
        int i = afErrorLog + 109;
        int i2 = i % 128;
        afRDLog = i2;
        if ((i % 2 != 0 ? (char) 24 : '9') != 24) {
            this.AFLogger = str;
        } else {
            this.AFLogger = str;
            int i3 = 77 / 0;
        }
        int i4 = i2 + 113;
        afErrorLog = i4 % 128;
        if ((i4 % 2 == 0 ? 'U' : '_') != '_') {
            Object obj = null;
            super.hashCode();
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final synchronized void AFKeystoreWrapper() {
        this.AFKeystoreWrapper = true;
        AFInAppEventParameterName("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        int i = afErrorLog + 87;
        afRDLog = i % 128;
        if (!(i % 2 != 0)) {
            return;
        }
        int i2 = 25 / 0;
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final synchronized void valueOf() {
        AFInAppEventParameterName("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        this.AFKeystoreWrapper = false;
        this.AFInAppEventParameterName = false;
        int i = afErrorLog + 39;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? '.' : 'N') != 'N') {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final synchronized void AFInAppEventType() {
        int i = afRDLog + 3;
        afErrorLog = i % 128;
        if (i % 2 != 0) {
            this.values.clear();
            this.AFInAppEventType.clear();
            this.valueOf = 0;
        } else {
            this.values.clear();
            this.AFInAppEventType.clear();
            this.valueOf = 1;
        }
        int i2 = afErrorLog + 123;
        afRDLog = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final void AFInAppEventType(String str, PackageManager packageManager, AFc1zSDK aFc1zSDK) {
        try {
            AFd1dSDK aFd1dSDK = new AFd1dSDK(AFInAppEventParameterName(str, packageManager, aFc1zSDK), aFc1zSDK);
            AFd1tSDK level = aFc1zSDK.getLevel();
            level.AFKeystoreWrapper.execute(new AFd1tSDK.AnonymousClass5(aFd1dSDK));
            int i = afErrorLog + 57;
            afRDLog = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            super.hashCode();
            throw null;
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th);
        }
    }

    private Map<String, Object> AFInAppEventParameterName(String str, PackageManager packageManager, AFc1zSDK aFc1zSDK) {
        int i = afRDLog + 75;
        afErrorLog = i % 128;
        int i2 = i % 2;
        AFInAppEventType(str, packageManager, aFc1zSDK.AFVersionDeclaration());
        Map<String, Object> afRDLog2 = afRDLog();
        int i3 = afRDLog + 65;
        afErrorLog = i3 % 128;
        if ((i3 % 2 == 0 ? ',' : (char) 0) == 0) {
            return afRDLog2;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    private boolean afInfoLog() {
        int i = afRDLog;
        int i2 = i + 27;
        afErrorLog = i2 % 128;
        if (i2 % 2 != 0) {
            if ((this.afDebugLog ? '2' : (char) 30) != '2') {
                return false;
            }
            int i3 = i + 37;
            afErrorLog = i3 % 128;
            if (i3 % 2 != 0) {
                if (!this.AFInAppEventParameterName) {
                    int i4 = i + 101;
                    afErrorLog = i4 % 128;
                    int i5 = i4 % 2;
                    if (!this.AFKeystoreWrapper) {
                        return false;
                    }
                }
                int i6 = i + 117;
                afErrorLog = i6 % 128;
                if (i6 % 2 != 0) {
                    return true;
                }
                throw null;
            }
            throw null;
        }
        throw null;
    }

    private synchronized void AFKeystoreWrapper(String str, String str2, String str3) {
        int i = afRDLog + 107;
        afErrorLog = i % 128;
        int i2 = i % 2;
        try {
            Map<String, Object> map = this.values;
            Object[] objArr = new Object[1];
            AFInAppEventParameterName("\u0001\u0000\u0001\u0001\u0000", true, new int[]{0, 5, 109, 0}, objArr);
            map.put(((String) objArr[0]).intern(), Build.BRAND);
            this.values.put(Device.JsonKeys.MODEL, Build.MODEL);
            this.values.put("platform", Constants.PLATFORM);
            this.values.put("platform_version", Build.VERSION.RELEASE);
            if (str != null) {
                if (!(str.length() <= 0)) {
                    this.values.put("advertiserId", str);
                }
            }
            if ((str2 != null ? '2' : '?') != '?' && str2.length() > 0) {
                int i3 = afErrorLog + 113;
                afRDLog = i3 % 128;
                if (i3 % 2 != 0) {
                    this.values.put("imei", str2);
                    throw null;
                }
                this.values.put("imei", str2);
            }
            if ((str3 != null) && str3.length() > 0) {
                this.values.put("android_id", str3);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        if (r6 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007a, code lost:
        if ((r7.length() > 0 ? true : true) != true) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[Catch: all -> 0x00bc, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:23:0x0052, B:38:0x0083, B:45:0x0098, B:19:0x0035, B:21:0x0046), top: B:57:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a4 A[Catch: all -> 0x00ba, TRY_ENTER, TryCatch #0 {all -> 0x00ba, blocks: (B:9:0x0014, B:29:0x0065, B:37:0x007c, B:32:0x006f, B:43:0x0092, B:47:0x00a4, B:48:0x00b0, B:17:0x002f, B:20:0x003f, B:15:0x0026), top: B:56:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0 A[Catch: all -> 0x00ba, TRY_LEAVE, TryCatch #0 {all -> 0x00ba, blocks: (B:9:0x0014, B:29:0x0065, B:37:0x007c, B:32:0x006f, B:43:0x0092, B:47:0x00a4, B:48:0x00b0, B:17:0x002f, B:20:0x003f, B:15:0x0026), top: B:56:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void valueOf(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 191
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.valueOf(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
        if (r7.length() > 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void values(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L2f
            int r2 = com.appsflyer.internal.AFb1rSDK.afRDLog     // Catch: java.lang.Throwable -> L2d
            int r2 = r2 + 5
            int r3 = r2 % 128
            com.appsflyer.internal.AFb1rSDK.afErrorLog = r3     // Catch: java.lang.Throwable -> L2d
            int r2 = r2 % 2
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L8e
            if (r2 <= 0) goto L17
            r2 = r1
            goto L18
        L17:
            r2 = r0
        L18:
            if (r2 == r1) goto L1b
            goto L2f
        L1b:
            int r2 = com.appsflyer.internal.AFb1rSDK.afRDLog     // Catch: java.lang.Throwable -> L2d
            int r2 = r2 + 65
            int r3 = r2 % 128
            com.appsflyer.internal.AFb1rSDK.afErrorLog = r3     // Catch: java.lang.Throwable -> L2d
            int r2 = r2 % 2
            java.util.Map<java.lang.String, java.lang.Object> r2 = r4.values     // Catch: java.lang.Throwable -> L8e
            java.lang.String r3 = "app_id"
            r2.put(r3, r5)     // Catch: java.lang.Throwable -> L8e
            goto L2f
        L2d:
            r5 = move-exception
            goto L78
        L2f:
            if (r6 == 0) goto L43
            int r5 = r6.length()     // Catch: java.lang.Throwable -> L8e
            if (r5 <= 0) goto L39
            r5 = r1
            goto L3a
        L39:
            r5 = r0
        L3a:
            if (r5 == 0) goto L43
            java.util.Map<java.lang.String, java.lang.Object> r5 = r4.values     // Catch: java.lang.Throwable -> L8e
            java.lang.String r2 = "app_version"
            r5.put(r2, r6)     // Catch: java.lang.Throwable -> L8e
        L43:
            if (r7 == 0) goto L47
            r5 = r1
            goto L48
        L47:
            r5 = r0
        L48:
            if (r5 == 0) goto L7a
            int r5 = com.appsflyer.internal.AFb1rSDK.afErrorLog     // Catch: java.lang.Throwable -> L2d
            int r5 = r5 + 33
            int r6 = r5 % 128
            com.appsflyer.internal.AFb1rSDK.afRDLog = r6     // Catch: java.lang.Throwable -> L2d
            int r5 = r5 % 2
            if (r5 == 0) goto L60
            int r5 = r7.length()     // Catch: java.lang.Throwable -> L8e
            r6 = 57
            int r6 = r6 / r0
            if (r5 <= 0) goto L7a
            goto L66
        L60:
            int r5 = r7.length()     // Catch: java.lang.Throwable -> L8e
            if (r5 <= 0) goto L7a
        L66:
            int r5 = com.appsflyer.internal.AFb1rSDK.afRDLog     // Catch: java.lang.Throwable -> L2d
            int r5 = r5 + 53
            int r6 = r5 % 128
            com.appsflyer.internal.AFb1rSDK.afErrorLog = r6     // Catch: java.lang.Throwable -> L2d
            int r5 = r5 % 2
            java.util.Map<java.lang.String, java.lang.Object> r5 = r4.values     // Catch: java.lang.Throwable -> L8e
            java.lang.String r6 = "channel"
            r5.put(r6, r7)     // Catch: java.lang.Throwable -> L8e
            goto L7a
        L78:
            monitor-exit(r4)
            throw r5
        L7a:
            if (r8 == 0) goto L90
            int r5 = r8.length()     // Catch: java.lang.Throwable -> L8e
            if (r5 <= 0) goto L83
            goto L84
        L83:
            r0 = r1
        L84:
            if (r0 == r1) goto L90
            java.util.Map<java.lang.String, java.lang.Object> r5 = r4.values     // Catch: java.lang.Throwable -> L8e
            java.lang.String r6 = "preInstall"
            r5.put(r6, r8)     // Catch: java.lang.Throwable -> L8e
            goto L90
        L8e:
            monitor-exit(r4)
            return
        L90:
            monitor-exit(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.values(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final void AFInAppEventType(String str, String... strArr) {
        int i = afErrorLog + 11;
        afRDLog = i % 128;
        boolean z = i % 2 == 0;
        AFInAppEventParameterName("public_api_call", str, strArr);
        if (!z) {
            Object obj = null;
            super.hashCode();
            throw null;
        }
        int i2 = afErrorLog + 103;
        afRDLog = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
        if (r0 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        r3 = r6.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
        r3 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
        if ((r0 == null ? 26 : '\'') != '\'') goto L24;
     */
    @Override // com.appsflyer.internal.AFb1wSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AFInAppEventParameterName(java.lang.Throwable r6) {
        /*
            r5 = this;
            int r0 = com.appsflyer.internal.AFb1rSDK.afRDLog
            int r0 = r0 + 115
            int r1 = r0 % 128
            com.appsflyer.internal.AFb1rSDK.afErrorLog = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L27
            java.lang.Throwable r0 = r6.getCause()
            java.lang.Class r2 = r6.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r3 = 96
            int r3 = r3 / r1
            r3 = 39
            if (r0 != 0) goto L23
            r4 = 26
            goto L24
        L23:
            r4 = r3
        L24:
            if (r4 == r3) goto L3a
            goto L35
        L27:
            java.lang.Throwable r0 = r6.getCause()
            java.lang.Class r2 = r6.getClass()
            java.lang.String r2 = r2.getSimpleName()
            if (r0 != 0) goto L3a
        L35:
            java.lang.String r3 = r6.getMessage()
            goto L3e
        L3a:
            java.lang.String r3 = r0.getMessage()
        L3e:
            r4 = 1
            if (r0 != 0) goto L42
            r1 = r4
        L42:
            if (r1 == r4) goto L49
            java.lang.StackTraceElement[] r6 = r0.getStackTrace()
            goto L61
        L49:
            int r0 = com.appsflyer.internal.AFb1rSDK.afErrorLog
            int r0 = r0 + 125
            int r1 = r0 % 128
            com.appsflyer.internal.AFb1rSDK.afRDLog = r1
            int r0 = r0 % 2
            r1 = 70
            if (r0 == 0) goto L59
            r0 = r1
            goto L5b
        L59:
            r0 = 12
        L5b:
            if (r0 == r1) goto L75
            java.lang.StackTraceElement[] r6 = r6.getStackTrace()
        L61:
            java.lang.String[] r6 = AFKeystoreWrapper(r3, r6)
            java.lang.String r0 = "exception"
            r5.AFInAppEventParameterName(r0, r2, r6)
            int r6 = com.appsflyer.internal.AFb1rSDK.afRDLog
            int r6 = r6 + 27
            int r0 = r6 % 128
            com.appsflyer.internal.AFb1rSDK.afErrorLog = r0
            int r6 = r6 % 2
            return
        L75:
            r6.getStackTrace()
            r6 = 0
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.AFInAppEventParameterName(java.lang.Throwable):void");
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final void valueOf(String str, String str2) {
        int i = afRDLog + 77;
        afErrorLog = i % 128;
        if (!(i % 2 != 0)) {
            String[] strArr = new String[0];
            strArr[0] = str2;
            AFInAppEventParameterName("server_request", str, strArr);
        } else {
            AFInAppEventParameterName("server_request", str, str2);
        }
        int i2 = afErrorLog + 115;
        afRDLog = i2 % 128;
        if ((i2 % 2 != 0 ? ',' : (char) 18) == ',') {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final void values(String str, int i, String str2) {
        int i2 = afRDLog + 81;
        afErrorLog = i2 % 128;
        if (!(i2 % 2 != 0)) {
            String[] strArr = new String[5];
            strArr[1] = String.valueOf(i);
            strArr[0] = str2;
            AFInAppEventParameterName("server_response", str, strArr);
        } else {
            AFInAppEventParameterName("server_response", str, String.valueOf(i), str2);
        }
        int i3 = afRDLog + 69;
        afErrorLog = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final void AFInAppEventType(String str, String str2) {
        int i = afErrorLog + 23;
        afRDLog = i % 128;
        if ((i % 2 != 0 ? '\f' : 'D') == 'D') {
            AFInAppEventParameterName((String) null, str, str2);
            return;
        }
        String[] strArr = new String[0];
        strArr[0] = str2;
        AFInAppEventParameterName((String) null, str, strArr);
    }

    private synchronized void AFInAppEventParameterName(String str, String str2, String... strArr) {
        String obj;
        if ((afInfoLog() ? '\b' : 'N') == '\b') {
            int i = afRDLog + 25;
            afErrorLog = i % 128;
            int i2 = i % 2;
            if (this.valueOf < 98304) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    String join = TextUtils.join(", ", strArr);
                    if (str != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(currentTimeMillis);
                        sb.append(" ");
                        sb.append(Thread.currentThread().getId());
                        sb.append(" _/AppsFlyer_6.12.1 [");
                        sb.append(str);
                        sb.append("] ");
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(join);
                        obj = sb.toString();
                        int i3 = afRDLog + 5;
                        afErrorLog = i3 % 128;
                        int i4 = i3 % 2;
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(currentTimeMillis);
                        sb2.append(" ");
                        sb2.append(Thread.currentThread().getId());
                        sb2.append(" ");
                        sb2.append(str2);
                        sb2.append("/AppsFlyer_6.12.1 ");
                        sb2.append(join);
                        obj = sb2.toString();
                    }
                    this.AFInAppEventType.add(obj);
                    this.valueOf += obj.length() << 1;
                } catch (Throwable unused) {
                }
            }
        }
    }

    private synchronized Map<String, Object> afRDLog() {
        int i = afErrorLog + 117;
        afRDLog = i % 128;
        int i2 = i % 2;
        this.values.put("data", this.AFInAppEventType);
        afDebugLog();
        Map<String, Object> map = this.values;
        int i3 = afErrorLog + 55;
        afRDLog = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 51 / 0;
            return map;
        }
        return map;
    }

    private synchronized void AFInAppEventType(String str, PackageManager packageManager, AFe1xSDK aFe1xSDK) {
        int i = afRDLog + 105;
        afErrorLog = i % 128;
        if ((i % 2 == 0 ? (char) 5 : '7') == 5) {
            AppsFlyerProperties.getInstance().getString("remote_debug_static_data");
            this.values.clear();
            throw null;
        }
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        String string = appsFlyerProperties.getString("remote_debug_static_data");
        this.values.clear();
        if (string != null) {
            try {
                this.values.putAll(AFa1rSDK.values(new JSONObject(string)));
            } catch (Throwable unused) {
            }
        } else {
            AFa1dSDK valueOf = AFa1dSDK.valueOf();
            AFKeystoreWrapper(appsFlyerProperties.getString("advertiserId"), aFe1xSDK.valueOf, valueOf.afInfoLog);
            StringBuilder sb = new StringBuilder("6.12.1.");
            sb.append(AFa1dSDK.valueOf);
            valueOf(sb.toString(), valueOf.AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventType, appsFlyerProperties.getString("KSAppsFlyerId"), appsFlyerProperties.getString("uid"));
            try {
                values(str, String.valueOf(packageManager.getPackageInfo(str, 0).versionCode), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
                int i2 = afRDLog + 47;
                afErrorLog = i2 % 128;
                int i3 = i2 % 2;
            } catch (Throwable unused2) {
            }
            appsFlyerProperties.set("remote_debug_static_data", new JSONObject(this.values).toString());
            int i4 = afRDLog + 97;
            afErrorLog = i4 % 128;
            if (i4 % 2 == 0) {
            }
        }
        this.values.put("launch_counter", this.AFLogger);
    }

    private static String[] AFKeystoreWrapper(String str, StackTraceElement[] stackTraceElementArr) {
        if (!(stackTraceElementArr == null)) {
            String[] strArr = new String[stackTraceElementArr.length + 1];
            strArr[0] = str;
            int i = afRDLog + 75;
            afErrorLog = i % 128;
            int i2 = i % 2;
            int i3 = 1;
            while (true) {
                if (i3 >= stackTraceElementArr.length) {
                    return strArr;
                }
                int i4 = afRDLog + 119;
                afErrorLog = i4 % 128;
                int i5 = i4 % 2;
                strArr[i3] = stackTraceElementArr[i3].toString();
                i3++;
            }
        } else {
            int i6 = afRDLog + 35;
            afErrorLog = i6 % 128;
            if (i6 % 2 == 0) {
                String[] strArr2 = new String[0];
                strArr2[1] = str;
                return strArr2;
            }
            return new String[]{str};
        }
    }

    private synchronized void afDebugLog() {
        this.AFInAppEventType = new ArrayList();
        this.valueOf = 0;
        int i = afErrorLog + 65;
        afRDLog = i % 128;
        int i2 = i % 2;
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final synchronized void AFInAppEventParameterName() {
        int i = afRDLog + 29;
        afErrorLog = i % 128;
        if (!(i % 2 == 0)) {
            this.AFInAppEventParameterName = false;
        } else {
            this.AFInAppEventParameterName = false;
        }
        afDebugLog();
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final void values() {
        int i = afRDLog + 93;
        afErrorLog = i % 128;
        this.afDebugLog = (i % 2 == 0 ? SignatureVisitor.INSTANCEOF : (char) 11) != 11;
    }

    @Override // com.appsflyer.internal.AFb1wSDK
    public final boolean afErrorLog() {
        boolean z;
        int i = afRDLog;
        int i2 = i + 39;
        afErrorLog = i2 % 128;
        if (i2 % 2 != 0) {
            z = this.AFKeystoreWrapper;
        } else {
            z = this.AFKeystoreWrapper;
            int i3 = 15 / 0;
        }
        int i4 = i + 59;
        afErrorLog = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r12 = r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void AFInAppEventParameterName(java.lang.String r12, boolean r13, int[] r14, java.lang.Object[] r15) {
        /*
            if (r12 == 0) goto L8
            java.lang.String r0 = "ISO-8859-1"
            byte[] r12 = r12.getBytes(r0)
        L8:
            byte[] r12 = (byte[]) r12
            java.lang.Object r0 = com.appsflyer.internal.AFg1mSDK.AFInAppEventType
            monitor-enter(r0)
            r1 = 0
            r2 = r14[r1]     // Catch: java.lang.Throwable -> La2
            r3 = 1
            r4 = r14[r3]     // Catch: java.lang.Throwable -> La2
            r5 = 2
            r6 = r14[r5]     // Catch: java.lang.Throwable -> La2
            r7 = 3
            r7 = r14[r7]     // Catch: java.lang.Throwable -> La2
            char[] r8 = com.appsflyer.internal.AFb1rSDK.afInfoLog     // Catch: java.lang.Throwable -> La2
            char[] r9 = new char[r4]     // Catch: java.lang.Throwable -> La2
            java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch: java.lang.Throwable -> La2
            if (r12 == 0) goto L54
            char[] r2 = new char[r4]     // Catch: java.lang.Throwable -> La2
            com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper = r1     // Catch: java.lang.Throwable -> La2
            r8 = r1
        L27:
            int r10 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            if (r10 >= r4) goto L53
            int r10 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            r10 = r12[r10]     // Catch: java.lang.Throwable -> La2
            if (r10 != r3) goto L3e
            int r10 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            int r11 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            char r11 = r9[r11]     // Catch: java.lang.Throwable -> La2
            int r11 = r11 << r3
            int r11 = r11 + r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch: java.lang.Throwable -> La2
            r2[r10] = r8     // Catch: java.lang.Throwable -> La2
            goto L49
        L3e:
            int r10 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            int r11 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            char r11 = r9[r11]     // Catch: java.lang.Throwable -> La2
            int r11 = r11 << r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch: java.lang.Throwable -> La2
            r2[r10] = r8     // Catch: java.lang.Throwable -> La2
        L49:
            int r8 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            char r8 = r2[r8]     // Catch: java.lang.Throwable -> La2
            int r10 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            int r10 = r10 + r3
            com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper = r10     // Catch: java.lang.Throwable -> La2
            goto L27
        L53:
            r9 = r2
        L54:
            if (r7 <= 0) goto L63
            char[] r12 = new char[r4]     // Catch: java.lang.Throwable -> La2
            java.lang.System.arraycopy(r9, r1, r12, r1, r4)     // Catch: java.lang.Throwable -> La2
            int r2 = r4 - r7
            java.lang.System.arraycopy(r12, r1, r9, r2, r7)     // Catch: java.lang.Throwable -> La2
            java.lang.System.arraycopy(r12, r7, r9, r1, r2)     // Catch: java.lang.Throwable -> La2
        L63:
            if (r13 == 0) goto L7f
            char[] r12 = new char[r4]     // Catch: java.lang.Throwable -> La2
            com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper = r1     // Catch: java.lang.Throwable -> La2
        L69:
            int r13 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            if (r13 >= r4) goto L7e
            int r13 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            int r2 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            int r2 = r4 - r2
            int r2 = r2 - r3
            char r2 = r9[r2]     // Catch: java.lang.Throwable -> La2
            r12[r13] = r2     // Catch: java.lang.Throwable -> La2
            int r13 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            int r13 = r13 + r3
            com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper = r13     // Catch: java.lang.Throwable -> La2
            goto L69
        L7e:
            r9 = r12
        L7f:
            if (r6 <= 0) goto L99
            com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper = r1     // Catch: java.lang.Throwable -> La2
        L83:
            int r12 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            if (r12 >= r4) goto L99
            int r12 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            int r13 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            char r13 = r9[r13]     // Catch: java.lang.Throwable -> La2
            r2 = r14[r5]     // Catch: java.lang.Throwable -> La2
            int r13 = r13 - r2
            char r13 = (char) r13     // Catch: java.lang.Throwable -> La2
            r9[r12] = r13     // Catch: java.lang.Throwable -> La2
            int r12 = com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> La2
            int r12 = r12 + r3
            com.appsflyer.internal.AFg1mSDK.AFKeystoreWrapper = r12     // Catch: java.lang.Throwable -> La2
            goto L83
        L99:
            java.lang.String r12 = new java.lang.String     // Catch: java.lang.Throwable -> La2
            r12.<init>(r9)     // Catch: java.lang.Throwable -> La2
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La2
            r15[r1] = r12
            return
        La2:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1rSDK.AFInAppEventParameterName(java.lang.String, boolean, int[], java.lang.Object[]):void");
    }
}
