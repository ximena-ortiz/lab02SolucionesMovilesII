package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AFKeystoreWrapper;
import com.appsflyer.AFLogger;
import com.appsflyer.AFVersionDeclaration;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFa1uSDK;
import com.appsflyer.internal.AFb1iSDK;
import com.appsflyer.internal.AFc1uSDK;
import com.appsflyer.internal.AFd1iSDK;
import com.appsflyer.internal.AFd1tSDK;
import com.appsflyer.internal.AFf1jSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.firebase.messaging.Constants;
import io.sentry.Session;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.ViewHierarchyNode;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.Charset;
import java.security.KeyStoreException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.signature.SignatureVisitor;
/* loaded from: classes4.dex */
public final class AFa1dSDK extends AppsFlyerLib {
    static AppsFlyerInAppPurchaseValidatorListener AFInAppEventParameterName = null;
    public static final String AFKeystoreWrapper;
    private static AFa1dSDK afErrorLog = null;
    private static String afRDLog = null;
    private static int onAttributionFailure = 0;
    private static int onConversionDataFail = 1;
    private static char[] onResponse;
    static final String valueOf;
    public static final String values;
    private String AFLogger$LogLevel;
    public AFa1bSDK afDebugLog;
    private Map<Long, String> afErrorLogForExcManagerOnly;
    String afInfoLog;
    private boolean init;
    private final AFc1xSDK onAppOpenAttribution;
    private SharedPreferences onAttributionFailureNative;
    private Map<String, Object> onConversionDataSuccess;
    private boolean onInstallConversionDataLoadedNative;
    private Application onInstallConversionFailureNative;
    private AFb1hSDK onResponseErrorNative;
    private String onResponseNative;
    public volatile AppsFlyerConversionListener AFInAppEventType = null;
    private long AFLogger = -1;
    private long afWarnLog = -1;
    private long getLevel = TimeUnit.SECONDS.toMillis(5);
    private boolean AFVersionDeclaration = false;
    private final AFb1xSDK onAppOpenAttributionNative = new AFb1xSDK();
    private boolean AppsFlyer2dXConversionCallback = false;
    private boolean onDeepLinkingNative = false;
    private final Executor onDeepLinking = Executors.newSingleThreadExecutor();

    static void AFInAppEventType() {
        onResponse = new char[]{148, 296, 287, 284, 291, 285, 280, 279, 286, 291, 288, 286, 24, 137, 269, 263, 270, 269, 141, 293, 299, 290, 287, 272, 268, 292, 294, 287, 289, 295, 300, 301, 282, 'k'};
    }

    static /* synthetic */ Map AFInAppEventType(AFa1dSDK aFa1dSDK) {
        int i = onConversionDataFail + 33;
        onAttributionFailure = i % 128;
        char c = i % 2 != 0 ? 'U' : 'Q';
        Map<String, Object> map = aFa1dSDK.onConversionDataSuccess;
        if (c != 'U') {
            return map;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    static /* synthetic */ boolean AFInAppEventType(AFa1dSDK aFa1dSDK, boolean z) {
        int i = onAttributionFailure + 23;
        int i2 = i % 128;
        onConversionDataFail = i2;
        int i3 = i % 2;
        aFa1dSDK.AppsFlyer2dXConversionCallback = z;
        int i4 = i2 + 15;
        onAttributionFailure = i4 % 128;
        if (!(i4 % 2 != 0)) {
            return z;
        }
        throw null;
    }

    static /* synthetic */ void valueOf(AFa1dSDK aFa1dSDK) {
        int i = onAttributionFailure + 125;
        onConversionDataFail = i % 128;
        char c = i % 2 == 0 ? (char) 0 : (char) 21;
        aFa1dSDK.afErrorLogForExcManagerOnly();
        if (c == 0) {
            Object obj = null;
            super.hashCode();
            throw null;
        }
        int i2 = onAttributionFailure + 103;
        onConversionDataFail = i2 % 128;
        int i3 = i2 % 2;
    }

    static /* synthetic */ long values(AFa1dSDK aFa1dSDK, long j) {
        int i = onAttributionFailure;
        int i2 = i + 25;
        onConversionDataFail = i2 % 128;
        int i3 = i2 % 2;
        aFa1dSDK.afWarnLog = j;
        int i4 = i + 31;
        onConversionDataFail = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    static /* synthetic */ Application values(AFa1dSDK aFa1dSDK) {
        int i = onAttributionFailure + 45;
        onConversionDataFail = i % 128;
        char c = i % 2 == 0 ? 'B' : '+';
        Application application = aFa1dSDK.onInstallConversionFailureNative;
        if (c == '+') {
            return application;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    static /* synthetic */ void values(AFa1dSDK aFa1dSDK, AFa1qSDK aFa1qSDK) {
        int i = onAttributionFailure + 109;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        aFa1dSDK.valueOf(aFa1qSDK);
        int i3 = onAttributionFailure + 1;
        onConversionDataFail = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 91 / 0;
        }
    }

    static {
        AFInAppEventType();
        valueOf = "253";
        Object[] objArr = new Object[1];
        AFInAppEventParameterName("\u0001", false, new int[]{33, 1, Opcodes.RET, 1}, objArr);
        String substring = "6.12.1".substring(0, "6.12.1".lastIndexOf(((String) objArr[0]).intern()));
        AFKeystoreWrapper = substring;
        afRDLog = "https://%sstats.%s/stats";
        StringBuilder sb = new StringBuilder();
        sb.append(substring);
        sb.append("/androidevent?buildnumber=6.12.1&app_id=");
        values = sb.toString();
        AFInAppEventParameterName = null;
        afErrorLog = new AFa1dSDK();
        int i = onConversionDataFail + 105;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
    }

    public final AFc1zSDK AFInAppEventParameterName() {
        int i = onAttributionFailure + 65;
        int i2 = i % 128;
        onConversionDataFail = i2;
        int i3 = i % 2;
        AFc1xSDK aFc1xSDK = this.onAppOpenAttribution;
        int i4 = i2 + 121;
        onAttributionFailure = i4 % 128;
        int i5 = i4 % 2;
        return aFc1xSDK;
    }

    public AFa1dSDK() {
        AFVersionDeclaration.init();
        this.onAppOpenAttribution = new AFc1xSDK();
        AFd1tSDK level = AFInAppEventParameterName().getLevel();
        level.values.add(new AFa1xSDK(this, (byte) 0));
    }

    public static AFa1dSDK valueOf() {
        int i = onAttributionFailure + 27;
        int i2 = i % 128;
        onConversionDataFail = i2;
        int i3 = i % 2;
        AFa1dSDK aFa1dSDK = afErrorLog;
        int i4 = i2 + 113;
        onAttributionFailure = i4 % 128;
        if ((i4 % 2 != 0 ? '(' : 'W') != '(') {
            return aFa1dSDK;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void performOnAppAttribution(Context context, URI uri) {
        int i = onConversionDataFail + 11;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? '5' : 'U') != 'U') {
            throw null;
        }
        if ((uri != null ? '1' : '\t') != '1' || uri.toString().isEmpty()) {
            AFb1uSDK init = AFInAppEventParameterName().init();
            StringBuilder sb = new StringBuilder("Link is \"");
            sb.append(uri);
            sb.append("\"");
            init.AFInAppEventType(sb.toString(), DeepLinkResult.Error.NETWORK);
            int i2 = onAttributionFailure + 61;
            onConversionDataFail = i2 % 128;
            int i3 = i2 % 2;
        } else if (context == null) {
            AFb1uSDK init2 = AFInAppEventParameterName().init();
            StringBuilder sb2 = new StringBuilder("Context is \"");
            sb2.append(context);
            sb2.append("\"");
            init2.AFInAppEventType(sb2.toString(), DeepLinkResult.Error.NETWORK);
        } else {
            AFInAppEventParameterName().init().AFInAppEventType(context, new HashMap(), Uri.parse(uri.toString()));
            int i4 = onConversionDataFail + 23;
            onAttributionFailure = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilter(String... strArr) {
        int i = onConversionDataFail + 55;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        setSharingFilterForPartners(strArr);
        int i3 = onConversionDataFail + 47;
        onAttributionFailure = i3 % 128;
        if ((i3 % 2 != 0 ? '(' : '5') != '5') {
            int i4 = 30 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilterForAllPartners() {
        int i = onConversionDataFail + 41;
        onAttributionFailure = i % 128;
        if (!(i % 2 != 0)) {
            setSharingFilterForPartners("all");
        } else {
            String[] strArr = new String[0];
            strArr[0] = "all";
            setSharingFilterForPartners(strArr);
        }
        int i2 = onConversionDataFail + 51;
        onAttributionFailure = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setSharingFilterForPartners(String... strArr) {
        this.afDebugLog = new AFa1bSDK(strArr);
        int i = onAttributionFailure + 65;
        onConversionDataFail = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void appendParametersToDeepLinkingURL(String str, Map<String, String> map) {
        int i = onAttributionFailure + 51;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        AFb1uSDK init = AFInAppEventParameterName().init();
        init.values = str;
        init.AFInAppEventParameterName = map;
        int i3 = onConversionDataFail + 79;
        onAttributionFailure = i3 % 128;
        if ((i3 % 2 != 0 ? '\'' : (char) 26) != '\'') {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener) {
        int i = onAttributionFailure + 69;
        onConversionDataFail = i % 128;
        if (!(i % 2 == 0)) {
            subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3L));
        } else {
            subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3L));
            int i2 = 46 / 0;
        }
        int i3 = onAttributionFailure + 51;
        onConversionDataFail = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void performOnDeepLinking(final Intent intent, Context context) {
        if (!(intent != null)) {
            int i = onAttributionFailure + 35;
            onConversionDataFail = i % 128;
            if (i % 2 != 0) {
                AFInAppEventParameterName().init().AFInAppEventType("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
            } else {
                AFInAppEventParameterName().init().AFInAppEventType("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
                throw null;
            }
        } else if (context == null) {
            int i2 = onAttributionFailure + 125;
            onConversionDataFail = i2 % 128;
            if ((i2 % 2 == 0 ? ';' : (char) 1) == 1) {
                AFInAppEventParameterName().init().AFInAppEventType("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
                return;
            }
            AFInAppEventParameterName().init().AFInAppEventType("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
            int i3 = 29 / 0;
        } else {
            final Context applicationContext = context.getApplicationContext();
            AFInAppEventType(applicationContext);
            AFInAppEventParameterName().valueOf().execute(new Runnable() { // from class: com.appsflyer.internal.AFa1dSDK$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    AFa1dSDK.this.AFInAppEventParameterName(applicationContext, intent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void AFInAppEventParameterName(android.content.Context r9, android.content.Intent r10) {
        /*
            r8 = this;
            r8.AFInAppEventType(r9)
            com.appsflyer.internal.AFc1zSDK r0 = r8.AFInAppEventParameterName()
            com.appsflyer.internal.AFb1uSDK r0 = r0.init()
            com.appsflyer.internal.AFc1zSDK r1 = r8.AFInAppEventParameterName()
            com.appsflyer.internal.AFb1fSDK r1 = r1.AFKeystoreWrapper()
            r2 = 0
            r3 = 1
            r4 = 0
            if (r10 == 0) goto L45
            int r5 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail
            int r5 = r5 + 25
            int r6 = r5 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r6
            int r5 = r5 % 2
            java.lang.String r6 = "android.intent.action.VIEW"
            if (r5 != 0) goto L3a
            java.lang.String r5 = r10.getAction()
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L32
            r5 = r2
            goto L33
        L32:
            r5 = r3
        L33:
            if (r5 == r3) goto L45
            android.net.Uri r5 = r10.getData()
            goto L46
        L3a:
            java.lang.String r9 = r10.getAction()
            r6.equals(r9)
            super.hashCode()
            throw r4
        L45:
            r5 = r4
        L46:
            r6 = 58
            if (r5 == 0) goto L4d
            r7 = 33
            goto L4e
        L4d:
            r7 = r6
        L4e:
            if (r7 == r6) goto L73
            int r6 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r6 = r6 + 15
            int r7 = r6 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r7
            int r6 = r6 % 2
            java.lang.String r5 = r5.toString()
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L73
            int r5 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r5 = r5 + 49
            int r6 = r5 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r6
            int r5 = r5 % 2
            if (r5 != 0) goto L71
            goto L73
        L71:
            r5 = r3
            goto L74
        L73:
            r5 = r2
        L74:
            java.lang.String r6 = "ddl_sent"
            boolean r1 = r1.AFKeystoreWrapper(r6)
            r6 = 53
            if (r1 == 0) goto L81
            r1 = 78
            goto L82
        L81:
            r1 = r6
        L82:
            if (r1 == r6) goto La8
            int r1 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail
            int r1 = r1 + 81
            int r6 = r1 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r6
            int r1 = r1 % 2
            if (r5 != 0) goto La8
            int r6 = r6 + 69
            int r9 = r6 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r9
            int r6 = r6 % 2
            if (r6 != 0) goto L9b
            goto L9c
        L9b:
            r2 = r3
        L9c:
            java.lang.String r9 = "No direct deep link"
            r0.AFInAppEventType(r9, r4)
            if (r2 != r3) goto La4
            return
        La4:
            super.hashCode()
            throw r4
        La8:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.valueOf(r1, r10, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.AFInAppEventParameterName(android.content.Context, android.content.Intent):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void addPushNotificationDeepLinkPath(String... strArr) {
        int i = onConversionDataFail + 91;
        onAttributionFailure = i % 128;
        if (i % 2 == 0) {
            List<String> asList = Arrays.asList(strArr);
            List<List<String>> list = AFInAppEventParameterName().init().AFKeystoreWrapper;
            if (!(list.contains(asList))) {
                list.add(asList);
            }
            int i2 = onConversionDataFail + 59;
            onAttributionFailure = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        AFInAppEventParameterName().init().AFKeystoreWrapper.contains(Arrays.asList(strArr));
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableAdvertisingIdentifiers(boolean z) {
        int i = onAttributionFailure + 3;
        onConversionDataFail = i % 128;
        if (i % 2 != 0) {
            AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z)));
            AFa1bSDK.valueOf = Boolean.valueOf(!z);
            AppsFlyerProperties.getInstance().remove("advertiserIdEnabled");
            AppsFlyerProperties.getInstance().remove("advertiserId");
            int i2 = onConversionDataFail + 15;
            onAttributionFailure = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z)));
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableNetworkData(boolean z) {
        int i = onAttributionFailure + 113;
        onConversionDataFail = i % 128;
        if (!(i % 2 == 0)) {
            AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z)));
            AFKeystoreWrapper(AppsFlyerProperties.DISABLE_NETWORK_DATA, z);
            return;
        }
        AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z)));
        AFKeystoreWrapper(AppsFlyerProperties.DISABLE_NETWORK_DATA, z);
        throw null;
    }

    public final void valueOf(Context context, Intent intent) {
        if (intent.getStringExtra("appsflyer_preinstall") != null) {
            int i = onConversionDataFail + 19;
            onAttributionFailure = i % 128;
            int i2 = i % 2;
            AFInAppEventParameterName(intent.getStringExtra("appsflyer_preinstall"));
        }
        AFLogger.afInfoLog("****** onReceive called *******");
        AppsFlyerProperties.getInstance();
        String stringExtra = intent.getStringExtra("referrer");
        AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(stringExtra)));
        if ((stringExtra != null ? 'H' : Typography.amp) == 'H') {
            valueOf(context).values("referrer", stringExtra);
            AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
            appsFlyerProperties.set("AF_REFERRER", stringExtra);
            appsFlyerProperties.AFInAppEventParameterName = stringExtra;
            if (AppsFlyerProperties.getInstance().AFInAppEventType()) {
                int i3 = onConversionDataFail + 23;
                onAttributionFailure = i3 % 128;
                int i4 = i3 % 2;
                AFLogger.afInfoLog("onReceive: isLaunchCalled");
                AFInAppEventType(context, AFe1nSDK.onReceive);
                values(context, stringExtra);
                int i5 = onConversionDataFail + 19;
                onAttributionFailure = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        int i7 = onConversionDataFail + 111;
        onAttributionFailure = i7 % 128;
        int i8 = i7 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0060, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void valueOf(org.json.JSONObject r15) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.valueOf(org.json.JSONObject):void");
    }

    public final void AFInAppEventParameterName(Context context, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        int i = onConversionDataFail + 7;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
        try {
            long currentTimeMillis = System.currentTimeMillis();
            String valueOf2 = valueOf(context).valueOf("extraReferrers", (String) null);
            if (valueOf2 == null) {
                jSONObject = new JSONObject();
                jSONArray2 = new JSONArray();
            } else {
                JSONObject jSONObject2 = new JSONObject(valueOf2);
                if (jSONObject2.has(str)) {
                    jSONArray = new JSONArray((String) jSONObject2.get(str));
                    int i3 = onAttributionFailure + 17;
                    onConversionDataFail = i3 % 128;
                    int i4 = i3 % 2;
                } else {
                    jSONArray = new JSONArray();
                }
                jSONArray2 = jSONArray;
                jSONObject = jSONObject2;
            }
            if (jSONArray2.length() < 5) {
                int i5 = onConversionDataFail + 63;
                onAttributionFailure = i5 % 128;
                int i6 = i5 % 2;
                jSONArray2.put(currentTimeMillis);
            }
            if (((long) jSONObject.length()) >= 4) {
                valueOf(jSONObject);
            }
            jSONObject.put(str, jSONArray2.toString());
            valueOf(context).values("extraReferrers", jSONObject.toString());
        } catch (JSONException e) {
            AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e);
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("Couldn't save referrer - ");
            sb.append(str);
            sb.append(": ");
            AFLogger.afErrorLog(sb.toString(), th);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void stop(boolean z, Context context) {
        AFInAppEventType(context);
        final AFc1zSDK AFInAppEventParameterName2 = AFInAppEventParameterName();
        AFInAppEventParameterName2.AFVersionDeclaration().values = z;
        AFInAppEventParameterName2.valueOf().submit(new Runnable() { // from class: com.appsflyer.internal.AFa1dSDK$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AFa1dSDK.AFInAppEventParameterName(AFc1zSDK.this);
            }
        });
        if ((z ? 'M' : 'C') != 'C') {
            int i = onConversionDataFail + 17;
            onAttributionFailure = i % 128;
            int i2 = i % 2;
            AFInAppEventParameterName2.AFKeystoreWrapper().valueOf("is_stop_tracking_used", true);
            int i3 = onConversionDataFail + 65;
            onAttributionFailure = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = onConversionDataFail + 57;
        onAttributionFailure = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void AFInAppEventParameterName(AFc1zSDK aFc1zSDK) {
        int i = onConversionDataFail + 31;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        aFc1zSDK.AppsFlyer2dXConversionCallback().valueOf();
        int i3 = onAttributionFailure + 69;
        onConversionDataFail = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getSdkVersion() {
        AFc1zSDK AFInAppEventParameterName2;
        int i = onConversionDataFail + 119;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? '3' : '@') != '3') {
            AFInAppEventParameterName2 = AFInAppEventParameterName();
            AFInAppEventParameterName2.afErrorLogForExcManagerOnly().AFInAppEventType("getSdkVersion", new String[0]);
        } else {
            AFInAppEventParameterName2 = AFInAppEventParameterName();
            AFInAppEventParameterName2.afErrorLogForExcManagerOnly().AFInAppEventType("getSdkVersion", new String[1]);
        }
        AFInAppEventParameterName2.AFInAppEventParameterName();
        String AFInAppEventParameterName3 = AFb1cSDK.AFInAppEventParameterName();
        int i2 = onAttributionFailure + 39;
        onConversionDataFail = i2 % 128;
        if (i2 % 2 != 0) {
            return AFInAppEventParameterName3;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void onPause(Context context) {
        int i = onAttributionFailure + 69;
        onConversionDataFail = i % 128;
        Object obj = null;
        if (i % 2 == 0) {
            AFInAppEventParameterName().onDeepLinkingNative().valueOf(context);
            super.hashCode();
            throw null;
        }
        AFInAppEventParameterName().onDeepLinkingNative().valueOf(context);
        int i2 = onAttributionFailure + 119;
        onConversionDataFail = i2 % 128;
        if ((i2 % 2 == 0 ? '[' : ':') == '[') {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void updateServerUninstallToken(Context context, String str) {
        AFInAppEventType(context);
        AFe1sSDK aFe1sSDK = new AFe1sSDK(context);
        if (str == null || str.trim().isEmpty()) {
            AFLogger.afWarnLog("[register] Firebase Token is either empty or null and was not registered.");
            return;
        }
        AFLogger.afInfoLog("[register] Firebase Refreshed Token = ".concat(String.valueOf(str)));
        AFb1oSDK AFKeystoreWrapper2 = aFe1sSDK.AFKeystoreWrapper();
        if (AFKeystoreWrapper2 == null || !str.equals(AFKeystoreWrapper2.AFKeystoreWrapper)) {
            long currentTimeMillis = System.currentTimeMillis();
            boolean z = AFKeystoreWrapper2 == null || currentTimeMillis - AFKeystoreWrapper2.values > TimeUnit.SECONDS.toMillis(2L);
            AFb1oSDK aFb1oSDK = new AFb1oSDK(str, currentTimeMillis, !z);
            aFe1sSDK.values.values("afUninstallToken", aFb1oSDK.AFKeystoreWrapper);
            aFe1sSDK.values.AFInAppEventType("afUninstallToken_received_time", aFb1oSDK.values);
            aFe1sSDK.values.valueOf("afUninstallToken_queued", aFb1oSDK.valueOf());
            if (z) {
                AFe1sSDK.AFKeystoreWrapper(str);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        if ((r4 ? false : true) != true) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
        if (r4 != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
        r0 = r0 + 101;
        com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r0 % 128;
        r0 = r0 % 2;
        r4 = com.appsflyer.AFLogger.LogLevel.DEBUG;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        if (r0 != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        r4 = null;
        super.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
        r4 = com.appsflyer.AFLogger.LogLevel.NONE;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setDebugLog(boolean r4) {
        /*
            r3 = this;
            int r0 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail
            int r1 = r0 + 115
            int r2 = r1 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r2
            int r1 = r1 % 2
            r2 = 85
            if (r1 == 0) goto L11
            r1 = 65
            goto L12
        L11:
            r1 = r2
        L12:
            if (r1 == r2) goto L20
            r1 = 25
            r2 = 0
            int r1 = r1 / r2
            r1 = 1
            if (r4 == 0) goto L1c
            goto L1d
        L1c:
            r2 = r1
        L1d:
            if (r2 == r1) goto L34
            goto L22
        L20:
            if (r4 == 0) goto L34
        L22:
            int r0 = r0 + 101
            int r4 = r0 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r4
            int r0 = r0 % 2
            com.appsflyer.AFLogger$LogLevel r4 = com.appsflyer.AFLogger.LogLevel.DEBUG
            if (r0 != 0) goto L2f
            goto L36
        L2f:
            r4 = 0
            super.hashCode()
            throw r4
        L34:
            com.appsflyer.AFLogger$LogLevel r4 = com.appsflyer.AFLogger.LogLevel.NONE
        L36:
            r3.setLogLevel(r4)
            int r4 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r4 = r4 + 75
            int r0 = r4 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r0
            int r4 = r4 % 2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.setDebugLog(boolean):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOaidData(String str) {
        int i = onConversionDataFail + 15;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? (char) 25 : Typography.greater) != 25) {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setOaidData", str);
        } else {
            AFb1wSDK afErrorLogForExcManagerOnly = AFInAppEventParameterName().afErrorLogForExcManagerOnly();
            String[] strArr = new String[1];
            strArr[1] = str;
            afErrorLogForExcManagerOnly.AFInAppEventType("setOaidData", strArr);
        }
        AFa1bSDK.AFInAppEventParameterName = str;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAndroidIdData(String str) {
        int i = onConversionDataFail + 69;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setAndroidIdData", str);
        this.afInfoLog = str;
        int i3 = onConversionDataFail + 123;
        onAttributionFailure = i3 % 128;
        if ((i3 % 2 != 0 ? '@' : '^') != '@') {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    private static void AFKeystoreWrapper(String str, String str2) {
        int i = onConversionDataFail + 105;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AppsFlyerProperties.getInstance().set(str, str2);
        int i3 = onAttributionFailure + 105;
        onConversionDataFail = i3 % 128;
        if ((i3 % 2 == 0 ? 'D' : (char) 4) != 'D') {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    private static void AFKeystoreWrapper(String str, boolean z) {
        int i = onConversionDataFail + 23;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? 'M' : (char) 19) != 'M') {
            AppsFlyerProperties.getInstance().set(str, z);
        } else {
            AppsFlyerProperties.getInstance().set(str, z);
            int i2 = 54 / 0;
        }
        int i3 = onAttributionFailure + 71;
        onConversionDataFail = i3 % 128;
        if ((i3 % 2 == 0 ? 'U' : (char) 20) != 20) {
            int i4 = 70 / 0;
        }
    }

    private static String valueOf(String str) {
        int i = onConversionDataFail + 55;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        String string = AppsFlyerProperties.getInstance().getString(str);
        int i3 = onAttributionFailure + 69;
        onConversionDataFail = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        int i4 = 40 / 0;
        return string;
    }

    private static boolean AFInAppEventParameterName(String str, boolean z) {
        int i = onConversionDataFail + 105;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? (char) 24 : '8') == '8') {
            return AppsFlyerProperties.getInstance().getBoolean(str, z);
        }
        AppsFlyerProperties.getInstance().getBoolean(str, z);
        Object obj = null;
        super.hashCode();
        throw null;
    }

    public final boolean AFKeystoreWrapper() {
        int i = onAttributionFailure + 107;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        if ((AFInAppEventParameterName(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false) ? 'V' : ';') == 'V') {
            if ((values() == null ? '\"' : (char) 16) == '\"') {
                int i3 = onAttributionFailure + 69;
                int i4 = i3 % 128;
                onConversionDataFail = i4;
                int i5 = i3 % 2;
                int i6 = i4 + 15;
                onAttributionFailure = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
        }
        int i8 = onAttributionFailure + 79;
        onConversionDataFail = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void waitForCustomerUserId(boolean z) {
        String concat;
        boolean z2;
        int i = onAttributionFailure + 125;
        onConversionDataFail = i % 128;
        if ((i % 2 == 0 ? '\\' : '8') != '\\') {
            concat = "initAfterCustomerUserID: ".concat(String.valueOf(z));
            z2 = true;
        } else {
            concat = "initAfterCustomerUserID: ".concat(String.valueOf(z));
            z2 = false;
        }
        AFLogger.afInfoLog(concat, z2);
        AFKeystoreWrapper(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, z);
        int i2 = onAttributionFailure + 23;
        onConversionDataFail = i2 % 128;
        if ((i2 % 2 == 0 ? 'K' : '.') == 'K') {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerIdAndLogSession(String str, Context context) {
        String str2;
        int i = onAttributionFailure + 13;
        onConversionDataFail = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        if ((context != null ? (char) 11 : 'N') != 11) {
            return;
        }
        if (AFKeystoreWrapper()) {
            setCustomerUserId(str);
            StringBuilder sb = new StringBuilder("CustomerUserId set: ");
            sb.append(str);
            sb.append(" - Initializing AppsFlyer Tacking");
            AFLogger.afInfoLog(sb.toString(), true);
            String referrer = AppsFlyerProperties.getInstance().getReferrer(AFInAppEventParameterName().AFKeystoreWrapper());
            AFInAppEventType(context, AFe1nSDK.setCustomerIdAndLogSession);
            String str3 = AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventType;
            if (referrer == null) {
                int i2 = onConversionDataFail + 29;
                onAttributionFailure = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 80 / 0;
                }
                str2 = "";
            } else {
                str2 = referrer;
            }
            if (!(context instanceof Activity ? false : true)) {
                ((Activity) context).getIntent();
            }
            AFKeystoreWrapper(context, null, null, str2, null);
            return;
        }
        setCustomerUserId(str);
        AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(String.valueOf(str)), true);
        int i4 = onAttributionFailure + 31;
        onConversionDataFail = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getOutOfStore(Context context) {
        int i = onConversionDataFail + 75;
        onAttributionFailure = i % 128;
        Object obj = null;
        if (!(i % 2 != 0)) {
            String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
            if ((string != null ? (char) 31 : (char) 11) != 31) {
                String AFKeystoreWrapper2 = AFKeystoreWrapper(context, "AF_STORE");
                if ((AFKeystoreWrapper2 != null ? 'D' : 'c') != 'c') {
                    int i2 = onAttributionFailure + 77;
                    onConversionDataFail = i2 % 128;
                    int i3 = i2 % 2;
                    return AFKeystoreWrapper2;
                }
                AFLogger.afInfoLog("No out-of-store value set");
                return null;
            }
            return string;
        }
        AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOutOfStore(String str) {
        int i = onConversionDataFail + 23;
        onAttributionFailure = i % 128;
        Object obj = null;
        if (i % 2 != 0) {
            throw null;
        }
        if (!(str != null)) {
            AFLogger.AFInAppEventType("Cannot set setOutOfStore with null");
            int i2 = onAttributionFailure + 97;
            onConversionDataFail = i2 % 128;
            if ((i2 % 2 == 0 ? '\"' : 'b') != '\"') {
                return;
            }
            super.hashCode();
            throw null;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.AF_STORE_FROM_API, lowerCase);
        AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(lowerCase)), true);
        int i3 = onAttributionFailure + 115;
        onConversionDataFail = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 4 : 'V') != 4) {
            return;
        }
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppInviteOneLink(String str) {
        int i = onConversionDataFail + 113;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setAppInviteOneLink", str);
        AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(str)));
        if ((str != null ? (char) 6 : '!') != 6 || !str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID))) {
            AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_DOMAIN);
            AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_VERSION);
            AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_SCHEME);
        }
        AFKeystoreWrapper(AppsFlyerProperties.ONELINK_ID, str);
        int i3 = onConversionDataFail + 97;
        onAttributionFailure = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return;
        }
        int i4 = 87 / 0;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAdditionalData(Map<String, Object> map) {
        int i = onConversionDataFail + 43;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        if (map != null) {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setAdditionalData", map.toString());
            AppsFlyerProperties.getInstance().setCustomData(new JSONObject(map).toString());
            int i3 = onAttributionFailure + 5;
            onConversionDataFail = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = onConversionDataFail + 55;
        onAttributionFailure = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendPushNotificationData(android.app.Activity r17) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.sendPushNotificationData(android.app.Activity):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(String... strArr) {
        int i = onConversionDataFail + 61;
        onAttributionFailure = i % 128;
        if (i % 2 == 0) {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setUserEmails", strArr);
            setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
            int i2 = onConversionDataFail + 91;
            onAttributionFailure = i2 % 128;
            if ((i2 % 2 != 0 ? ' ' : (char) 28) != 28) {
                throw null;
            }
            return;
        }
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setUserEmails", strArr);
        setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType emailsCryptType, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length + 1);
        arrayList.add(emailsCryptType.toString());
        arrayList.addAll(Arrays.asList(strArr));
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setUserEmails", (String[]) arrayList.toArray(new String[strArr.length + 1]));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EMAIL_CRYPT_TYPE, emailsCryptType.getValue());
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int length = strArr.length;
        int i = onConversionDataFail + 47;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        String str = null;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                String str2 = strArr[i3];
                if (AnonymousClass2.AFInAppEventParameterName[emailsCryptType.ordinal()] != 2) {
                    arrayList2.add(AFb1zSDK.AFInAppEventParameterName(str2));
                    str = "sha256_el_arr";
                } else {
                    arrayList2.add(str2);
                    int i4 = onConversionDataFail + 21;
                    onAttributionFailure = i4 % 128;
                    int i5 = i4 % 2;
                    str = "plain_el_arr";
                }
                i3++;
            } else {
                hashMap.put(str, arrayList2);
                AppsFlyerProperties.getInstance().setUserEmails(new JSONObject(hashMap).toString());
                return;
            }
        }
    }

    /* renamed from: com.appsflyer.internal.AFa1dSDK$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] AFInAppEventParameterName;

        static {
            int[] iArr = new int[AppsFlyerProperties.EmailsCryptType.values().length];
            AFInAppEventParameterName = iArr;
            try {
                iArr[AppsFlyerProperties.EmailsCryptType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AFInAppEventParameterName[AppsFlyerProperties.EmailsCryptType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectAndroidID(boolean z) {
        int i = onAttributionFailure + 19;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setCollectAndroidID", String.valueOf(z));
        AFKeystoreWrapper(AppsFlyerProperties.COLLECT_ANDROID_ID, Boolean.toString(z));
        AFKeystoreWrapper(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, Boolean.toString(z));
        int i3 = onConversionDataFail + 121;
        onAttributionFailure = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectIMEI(boolean z) {
        int i = onAttributionFailure + 83;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setCollectIMEI", String.valueOf(z));
        AFKeystoreWrapper(AppsFlyerProperties.COLLECT_IMEI, Boolean.toString(z));
        AFKeystoreWrapper(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, Boolean.toString(z));
        int i3 = onAttributionFailure + 81;
        onConversionDataFail = i3 % 128;
        if (!(i3 % 2 != 0)) {
            int i4 = 9 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setCollectOaid(boolean z) {
        int i = onAttributionFailure + 23;
        onConversionDataFail = i % 128;
        if ((i % 2 == 0 ? (char) 16 : '7') != '7') {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setCollectOaid", String.valueOf(z));
        } else {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setCollectOaid", String.valueOf(z));
        }
        AFKeystoreWrapper(AppsFlyerProperties.COLLECT_OAID, Boolean.toString(z));
        int i2 = onAttributionFailure + 101;
        onConversionDataFail = i2 % 128;
        if ((i2 % 2 == 0 ? 'R' : 'O') == 'O') {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final AppsFlyerLib init(String str, AppsFlyerConversionListener appsFlyerConversionListener, Context context) {
        String str2;
        if (!this.init) {
            this.init = true;
            AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventType = str;
            AFc1pSDK.AFInAppEventParameterName(str);
            if (!(context == null)) {
                this.onInstallConversionFailureNative = (Application) context.getApplicationContext();
                AFInAppEventType(context);
                AFInAppEventParameterName().AFLogger().valueOf = System.currentTimeMillis();
                AFInAppEventParameterName().onResponseErrorNative().AFInAppEventType();
                AFInAppEventParameterName().afDebugLog().valueOf(new AFd1cSDK() { // from class: com.appsflyer.internal.AFa1dSDK$$ExternalSyntheticLambda1
                    @Override // com.appsflyer.internal.AFd1cSDK
                    public final void onRemoteConfigUpdateFinished(AFe1zSDK aFe1zSDK) {
                        AFa1dSDK.this.AFInAppEventParameterName(aFe1zSDK);
                    }
                });
                afDebugLog();
                this.onAppOpenAttribution.AFVersionDeclaration().AFInAppEventParameterName();
            } else {
                AFLogger.afWarnLog("context is null, Google Install Referrer will be not initialized");
            }
            AFb1wSDK afErrorLogForExcManagerOnly = AFInAppEventParameterName().afErrorLogForExcManagerOnly();
            String[] strArr = new String[2];
            strArr[0] = str;
            if ((appsFlyerConversionListener == null ? ',' : ')') != ')') {
                str2 = "null";
            } else {
                int i = onConversionDataFail + 105;
                onAttributionFailure = i % 128;
                int i2 = i % 2;
                str2 = "conversionDataListener";
            }
            strArr[1] = str2;
            afErrorLogForExcManagerOnly.AFInAppEventType(Session.JsonKeys.INIT, strArr);
            AFLogger.AFInAppEventParameterName(String.format("Initializing AppsFlyer SDK: (v%s.%s)", "6.12.1", valueOf));
            this.AFInAppEventType = appsFlyerConversionListener;
            return this;
        }
        int i3 = onConversionDataFail + 15;
        onAttributionFailure = i3 % 128;
        int i4 = i3 % 2;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void AFInAppEventParameterName(AFe1zSDK aFe1zSDK) {
        int i = onConversionDataFail + 115;
        onAttributionFailure = i % 128;
        Object obj = null;
        if ((i % 2 != 0 ? (char) 24 : '.') != 24) {
            if (!(aFe1zSDK != AFe1zSDK.SUCCESS)) {
                int i2 = onAttributionFailure + 9;
                onConversionDataFail = i2 % 128;
                if (i2 % 2 != 0) {
                    AFInAppEventParameterName().onResponseErrorNative().values();
                    return;
                }
                AFInAppEventParameterName().onResponseErrorNative().values();
                super.hashCode();
                throw null;
            }
            return;
        }
        AFe1zSDK aFe1zSDK2 = AFe1zSDK.SUCCESS;
        throw null;
    }

    private void afDebugLog() {
        AFf1kSDK AFLogger$LogLevel = AFInAppEventParameterName().AFLogger$LogLevel();
        AFf1pSDK afRDLog2 = afRDLog();
        Runnable AFInAppEventType = AFInAppEventType(afRDLog2);
        AFLogger$LogLevel.values(afRDLog2);
        AFLogger$LogLevel.values(new AFf1cSDK(AFInAppEventType));
        AFLogger$LogLevel.values(new AFf1gSDK(AFInAppEventType, AFInAppEventParameterName()));
        AFLogger$LogLevel.values(new AFf1hSDK(AFInAppEventType, AFInAppEventParameterName()));
        if ((!afErrorLog() ? (char) 21 : 'N') == 21) {
            AFLogger$LogLevel.AFInAppEventParameterName(this.onInstallConversionFailureNative, AFInAppEventType, AFInAppEventParameterName());
        }
        AFf1jSDK[] AFInAppEventType2 = AFLogger$LogLevel.AFInAppEventType();
        int length = AFInAppEventType2.length;
        int i = onAttributionFailure + 75;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        int i3 = 0;
        while (true) {
            if (!(i3 < length)) {
                return;
            }
            int i4 = onAttributionFailure + 65;
            onConversionDataFail = i4 % 128;
            int i5 = i4 % 2;
            AFInAppEventType2[i3].AFKeystoreWrapper(this.onInstallConversionFailureNative);
            i3++;
        }
    }

    private AFf1pSDK afRDLog() {
        AFf1pSDK aFf1pSDK = new AFf1pSDK(new Runnable() { // from class: com.appsflyer.internal.AFa1dSDK$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AFa1dSDK.this.getLevel();
            }
        }, AFInAppEventParameterName().valueOf());
        int i = onConversionDataFail + 31;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? '\f' : ')') != ')') {
            int i2 = 30 / 0;
        }
        return aFf1pSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getLevel() {
        ScheduledExecutorService values2;
        Runnable runnable;
        int i = onConversionDataFail + 101;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? (char) 22 : (char) 20) != 22) {
            values2 = AFInAppEventParameterName().values();
            runnable = new Runnable() { // from class: com.appsflyer.internal.AFa1dSDK$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AFa1dSDK.this.AFVersionDeclaration();
                }
            };
        } else {
            values2 = AFInAppEventParameterName().values();
            runnable = new Runnable() { // from class: com.appsflyer.internal.AFa1dSDK$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AFa1dSDK.this.AFVersionDeclaration();
                }
            };
        }
        AFInAppEventType(values2, runnable, 0L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void AFVersionDeclaration() {
        try {
            AFe1hSDK aFe1hSDK = new AFe1hSDK();
            if ((AFInAppEventParameterName(aFe1hSDK, valueOf(this.onInstallConversionFailureNative)) ? '\\' : SignatureVisitor.INSTANCEOF) != '\\') {
                return;
            }
            int i = onConversionDataFail + 123;
            onAttributionFailure = i % 128;
            int i2 = i % 2;
            valueOf(aFe1hSDK);
            int i3 = onAttributionFailure + 83;
            onConversionDataFail = i3 % 128;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
        }
    }

    private Runnable AFInAppEventType(final AFf1pSDK aFf1pSDK) {
        int i = onConversionDataFail + 75;
        onAttributionFailure = i % 128;
        if (!(i % 2 == 0)) {
            new Runnable() { // from class: com.appsflyer.internal.AFa1dSDK$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AFa1dSDK.this.AFKeystoreWrapper(aFf1pSDK);
                }
            };
            throw null;
        }
        Runnable runnable = new Runnable() { // from class: com.appsflyer.internal.AFa1dSDK$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AFa1dSDK.this.AFKeystoreWrapper(aFf1pSDK);
            }
        };
        int i2 = onAttributionFailure + 49;
        onConversionDataFail = i2 % 128;
        if ((i2 % 2 == 0 ? 'V' : (char) 30) != 'V') {
            return runnable;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void AFKeystoreWrapper(AFf1pSDK aFf1pSDK) {
        AFb1fSDK valueOf2 = valueOf(this.onInstallConversionFailureNative);
        boolean z = false;
        int AFInAppEventType = AFInAppEventParameterName().AFInAppEventParameterName().AFInAppEventType.AFInAppEventType("appsFlyerCount", 0);
        boolean AFKeystoreWrapper2 = valueOf2.AFKeystoreWrapper(AppsFlyerProperties.NEW_REFERRER_SENT);
        if ((aFf1pSDK.afRDLog == AFf1jSDK.AFa1vSDK.NOT_STARTED ? 'L' : (char) 31) != 31) {
            int i = onConversionDataFail + 15;
            onAttributionFailure = i % 128;
            int i2 = i % 2;
            z = true;
        }
        if (AFInAppEventType == 1) {
            int i3 = onConversionDataFail + 91;
            onAttributionFailure = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (z || AFKeystoreWrapper2) {
                valueOf(new AFe1hSDK());
                int i4 = onAttributionFailure + 11;
                onConversionDataFail = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    private boolean afErrorLog() {
        int i = onAttributionFailure + 89;
        onConversionDataFail = i % 128;
        if ((i % 2 == 0 ? 'N' : (char) 24) != 24) {
            int i2 = 59 / 0;
            return AFInAppEventParameterName().AFInAppEventParameterName().AFInAppEventType("AF_PREINSTALL_DISABLED");
        }
        return AFInAppEventParameterName().AFInAppEventParameterName().AFInAppEventType("AF_PREINSTALL_DISABLED");
    }

    private void AFInAppEventParameterName(Context context) {
        this.onConversionDataSuccess = new HashMap();
        final long currentTimeMillis = System.currentTimeMillis();
        final AFa1uSDK.AFa1xSDK aFa1xSDK = new AFa1uSDK.AFa1xSDK() { // from class: com.appsflyer.internal.AFa1dSDK.4
            @Override // com.appsflyer.internal.AFa1uSDK.AFa1xSDK
            public final void AFInAppEventType(String str, String str2, String str3) {
                if (str != null) {
                    AFLogger.afInfoLog("Facebook Deferred AppLink data received: ".concat(String.valueOf(str)));
                    AFa1dSDK.AFInAppEventType(AFa1dSDK.this).put("link", str);
                    if (str2 != null) {
                        AFa1dSDK.AFInAppEventType(AFa1dSDK.this).put("target_url", str2);
                    }
                    if (str3 != null) {
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("promo_code", str3);
                        hashMap.put("deeplink_context", hashMap2);
                        AFa1dSDK.AFInAppEventType(AFa1dSDK.this).put("extras", hashMap);
                    }
                } else {
                    AFa1dSDK.AFInAppEventType(AFa1dSDK.this).put("link", "");
                }
                AFa1dSDK.AFInAppEventType(AFa1dSDK.this).put("ttr", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
            }

            @Override // com.appsflyer.internal.AFa1uSDK.AFa1xSDK
            public final void AFInAppEventParameterName(String str) {
                AFa1dSDK.AFInAppEventType(AFa1dSDK.this).put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str);
            }
        };
        try {
            Object obj = null;
            Class.forName("com.facebook.FacebookSdk").getMethod("sdkInitialize", Context.class).invoke(null, context);
            final Class<?> cls = Class.forName("com.facebook.applinks.AppLinkData");
            Class<?> cls2 = Class.forName("com.facebook.applinks.AppLinkData$CompletionHandler");
            Method method = cls.getMethod("fetchDeferredAppLinkData", Context.class, String.class, cls2);
            Object newProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: com.appsflyer.internal.AFa1uSDK.1
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj2, Method method2, Object[] objArr) throws Throwable {
                    String str;
                    String str2;
                    String str3;
                    Bundle bundle;
                    if (method2.getName().equals("onDeferredAppLinkDataFetched")) {
                        Object obj3 = objArr[0];
                        if (obj3 != null) {
                            Bundle bundle2 = (Bundle) Bundle.class.cast(cls.getMethod("getArgumentBundle", new Class[0]).invoke(cls.cast(obj3), new Object[0]));
                            if (bundle2 != null) {
                                str2 = bundle2.getString("com.facebook.platform.APPLINK_NATIVE_URL");
                                str3 = bundle2.getString("target_url");
                                Bundle bundle3 = bundle2.getBundle("extras");
                                str = (bundle3 == null || (bundle = bundle3.getBundle("deeplink_context")) == null) ? null : bundle.getString("promo_code");
                            } else {
                                str = null;
                                str2 = null;
                                str3 = null;
                            }
                            AFa1xSDK aFa1xSDK2 = aFa1xSDK;
                            if (aFa1xSDK2 != null) {
                                aFa1xSDK2.AFInAppEventType(str2, str3, str);
                            }
                        } else {
                            AFa1xSDK aFa1xSDK3 = aFa1xSDK;
                            if (aFa1xSDK3 != null) {
                                aFa1xSDK3.AFInAppEventType(null, null, null);
                            }
                        }
                        return null;
                    }
                    AFa1xSDK aFa1xSDK4 = aFa1xSDK;
                    if (aFa1xSDK4 != null) {
                        aFa1xSDK4.AFInAppEventParameterName("onDeferredAppLinkDataFetched invocation failed");
                    }
                    return null;
                }
            });
            String string = context.getString(context.getResources().getIdentifier("facebook_app_id", TypedValues.Custom.S_STRING, context.getPackageName()));
            if (!TextUtils.isEmpty(string)) {
                method.invoke(null, context, string, newProxyInstance);
                int i = onAttributionFailure + 21;
                onConversionDataFail = i % 128;
                if ((i % 2 == 0 ? (char) 2 : (char) 3) != 2) {
                    return;
                }
                super.hashCode();
                throw null;
            }
            int i2 = onConversionDataFail + 55;
            onAttributionFailure = i2 % 128;
            if ((i2 % 2 != 0 ? 'A' : 'W') == 'W') {
                aFa1xSDK.AFInAppEventParameterName("Facebook app id not defined in resources");
                return;
            }
            aFa1xSDK.AFInAppEventParameterName("Facebook app id not defined in resources");
            super.hashCode();
            throw null;
        } catch (ClassNotFoundException e) {
            AFLogger.afErrorLogForExcManagerOnly("FB class missing error", e);
            aFa1xSDK.AFInAppEventParameterName(e.toString());
        } catch (IllegalAccessException e2) {
            AFLogger.afErrorLogForExcManagerOnly("FB illegal access", e2);
            aFa1xSDK.AFInAppEventParameterName(e2.toString());
        } catch (NoSuchMethodException e3) {
            AFLogger.afErrorLogForExcManagerOnly("FB method missing error", e3);
            aFa1xSDK.AFInAppEventParameterName(e3.toString());
        } catch (InvocationTargetException e4) {
            AFLogger.afErrorLogForExcManagerOnly("FB invocation error", e4);
            aFa1xSDK.AFInAppEventParameterName(e4.toString());
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableFacebookDeferredApplinks(boolean z) {
        int i = onConversionDataFail + 113;
        int i2 = i % 128;
        onAttributionFailure = i2;
        int i3 = i % 2;
        this.onDeepLinkingNative = z;
        int i4 = i2 + 47;
        onConversionDataFail = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context) {
        int i = onConversionDataFail + 107;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        start(context, null);
        int i3 = onAttributionFailure + 55;
        onConversionDataFail = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str) {
        int i = onConversionDataFail + 37;
        onAttributionFailure = i % 128;
        boolean z = i % 2 != 0;
        start(context, str, null);
        if (z) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str, final AppsFlyerRequestListener appsFlyerRequestListener) {
        if (AFInAppEventParameterName().onDeepLinkingNative().AFKeystoreWrapper()) {
            return;
        }
        if (!this.init) {
            int i = onConversionDataFail + 17;
            onAttributionFailure = i % 128;
            int i2 = i % 2;
            AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! The API call 'start()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
            if (str == null) {
                if (appsFlyerRequestListener != null) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                    return;
                }
                return;
            }
        }
        AFInAppEventType(context);
        final AFe1lSDK AFLogger = AFInAppEventParameterName().AFLogger();
        AFLogger.values(AFa1rSDK.AFKeystoreWrapper(context));
        this.onInstallConversionFailureNative = (Application) context.getApplicationContext();
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType(TtmlNode.START, str);
        String str2 = valueOf;
        AFLogger.afInfoLog(String.format("Starting AppsFlyer: (v%s.%s)", "6.12.1", str2));
        StringBuilder sb = new StringBuilder("Build Number: ");
        sb.append(str2);
        AFLogger.afInfoLog(sb.toString());
        AppsFlyerProperties.getInstance().loadProperties(AFInAppEventParameterName().AFKeystoreWrapper());
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventType)) {
                AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
                if ((appsFlyerRequestListener != null ? '`' : '5') != '`') {
                    return;
                }
                appsFlyerRequestListener.onError(41, "No dev key");
                return;
            }
        } else {
            int i3 = onAttributionFailure + 87;
            onConversionDataFail = i3 % 128;
            if (i3 % 2 == 0) {
                AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventType = str;
                AFc1pSDK.AFInAppEventParameterName(str);
                int i4 = 66 / 0;
            } else {
                AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventType = str;
                AFc1pSDK.AFInAppEventParameterName(str);
            }
        }
        AFInAppEventParameterName().afDebugLog().valueOf(null);
        afErrorLogForExcManagerOnly();
        afInfoLog(this.onInstallConversionFailureNative.getBaseContext());
        if ((this.onDeepLinkingNative ? '(' : (char) 14) != 14) {
            int i5 = onAttributionFailure + 77;
            onConversionDataFail = i5 % 128;
            int i6 = i5 % 2;
            AFInAppEventParameterName(this.onInstallConversionFailureNative.getApplicationContext());
        }
        this.onAppOpenAttribution.onDeepLinkingNative().AFInAppEventParameterName(context, new AFb1iSDK.AFa1wSDK() { // from class: com.appsflyer.internal.AFa1dSDK.5
            @Override // com.appsflyer.internal.AFb1iSDK.AFa1wSDK
            public final void values(Activity activity) {
                AFLogger.AFInAppEventParameterName();
                AFa1dSDK.this.AFInAppEventParameterName().afDebugLog().valueOf(null);
                AFa1dSDK.valueOf(AFa1dSDK.this);
                AFa1dSDK aFa1dSDK = AFa1dSDK.this;
                int AFInAppEventType = aFa1dSDK.AFInAppEventType(aFa1dSDK.valueOf((Context) activity), false);
                AFLogger.afInfoLog("onBecameForeground");
                if (AFInAppEventType < 2) {
                    AFa1dSDK.this.AFInAppEventParameterName().afWarnLog().AFInAppEventType();
                }
                AFe1bSDK aFe1bSDK = new AFe1bSDK();
                if (activity != null) {
                    AFa1dSDK.this.AFInAppEventParameterName().init().valueOf(aFe1bSDK.AFInAppEventType(), activity.getIntent(), activity.getApplication());
                }
                AFa1dSDK aFa1dSDK2 = AFa1dSDK.this;
                aFe1bSDK.AFInAppEventType = appsFlyerRequestListener;
                aFa1dSDK2.values(aFe1bSDK, activity);
            }

            @Override // com.appsflyer.internal.AFb1iSDK.AFa1wSDK
            public final void AFKeystoreWrapper(Context context2) {
                AFLogger.afInfoLog("onBecameBackground");
                AFe1lSDK aFe1lSDK = AFLogger;
                long currentTimeMillis = System.currentTimeMillis();
                if (aFe1lSDK.afDebugLog != 0) {
                    long j = currentTimeMillis - aFe1lSDK.afDebugLog;
                    if (j > 0 && j < 1000) {
                        j = 1000;
                    }
                    aFe1lSDK.afErrorLogForExcManagerOnly = TimeUnit.MILLISECONDS.toSeconds(j);
                    aFe1lSDK.AFKeystoreWrapper.AFInAppEventType("prev_session_dur", aFe1lSDK.afErrorLogForExcManagerOnly);
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
                AFLogger.afInfoLog("callStatsBackground background call");
                AFa1dSDK.this.AFInAppEventType(new WeakReference<>(context2));
                AFa1dSDK.this.AFInAppEventParameterName().onResponseErrorNative().AFKeystoreWrapper();
                AFb1wSDK afErrorLogForExcManagerOnly = AFa1dSDK.this.AFInAppEventParameterName().afErrorLogForExcManagerOnly();
                if (afErrorLogForExcManagerOnly.afErrorLog()) {
                    afErrorLogForExcManagerOnly.valueOf();
                    if (context2 != null && !AppsFlyerLib.getInstance().isStopped()) {
                        afErrorLogForExcManagerOnly.AFInAppEventType(context2.getPackageName(), context2.getPackageManager(), AFa1dSDK.this.AFInAppEventParameterName());
                    }
                    afErrorLogForExcManagerOnly.AFInAppEventType();
                } else {
                    AFLogger.afDebugLog("RD status is OFF");
                }
                AFa1dSDK.this.AFInAppEventParameterName().afWarnLog().values();
            }
        });
    }

    private static void afInfoLog(Context context) {
        int i = onAttributionFailure + 15;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        try {
            if (!((context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.flags & 32768) == 0)) {
                int i3 = onConversionDataFail + 33;
                onAttributionFailure = i3 % 128;
                if (i3 % 2 != 0) {
                    context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName());
                    Object obj = null;
                    super.hashCode();
                    throw null;
                }
                if (context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName()) != 0) {
                    int i4 = onAttributionFailure + 65;
                    onConversionDataFail = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    AFLogger.afInfoLog("appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);
                    return;
                }
                AFLogger.AFInAppEventType("'allowBackup' is set to true; appsflyer_backup_rules.xml not detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <full-backup-content> rules");
            }
            int i5 = onAttributionFailure + 57;
            onConversionDataFail = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 27 / 0;
            }
        } catch (Exception e) {
            AFLogger.afErrorLogForExcManagerOnly("checkBackupRules Exception", e);
            AFLogger.afRDLog("checkBackupRules Exception: ".concat(String.valueOf(e)));
        }
    }

    private void afDebugLog(Context context) {
        int i;
        if (AFa1cSDK.valueOf()) {
            AFLogger.afRDLog("OPPO device found");
            i = 23;
        } else {
            i = 18;
        }
        if (Build.VERSION.SDK_INT >= i && !AFInAppEventParameterName(AppsFlyerProperties.DISABLE_KEYSTORE, true)) {
            StringBuilder sb = new StringBuilder("OS SDK is=");
            sb.append(Build.VERSION.SDK_INT);
            sb.append("; use KeyStore");
            AFLogger.afRDLog(sb.toString());
            AFKeystoreWrapper aFKeystoreWrapper = new AFKeystoreWrapper(context);
            if (!aFKeystoreWrapper.valueOf()) {
                aFKeystoreWrapper.AFKeystoreWrapper = AFa1aSDK.AFInAppEventParameterName(AFInAppEventParameterName().onAppOpenAttributionNative(), AFInAppEventParameterName().AFKeystoreWrapper());
                aFKeystoreWrapper.AFInAppEventType = 0;
                aFKeystoreWrapper.valueOf(aFKeystoreWrapper.AFInAppEventParameterName());
            } else {
                String AFInAppEventParameterName2 = aFKeystoreWrapper.AFInAppEventParameterName();
                synchronized (aFKeystoreWrapper.AFInAppEventParameterName) {
                    aFKeystoreWrapper.AFInAppEventType++;
                    AFLogger.afInfoLog("Deleting key with alias: ".concat(String.valueOf(AFInAppEventParameterName2)));
                    try {
                        synchronized (aFKeystoreWrapper.AFInAppEventParameterName) {
                            aFKeystoreWrapper.values.deleteEntry(AFInAppEventParameterName2);
                        }
                    } catch (KeyStoreException e) {
                        StringBuilder sb2 = new StringBuilder("Exception ");
                        sb2.append(e.getMessage());
                        sb2.append(" occurred");
                        AFLogger.afErrorLog(sb2.toString(), e);
                    }
                }
                aFKeystoreWrapper.valueOf(aFKeystoreWrapper.AFInAppEventParameterName());
            }
            AFKeystoreWrapper("KSAppsFlyerId", aFKeystoreWrapper.AFKeystoreWrapper());
            AFKeystoreWrapper("KSAppsFlyerRICounter", String.valueOf(aFKeystoreWrapper.AFInAppEventType()));
            return;
        }
        StringBuilder sb3 = new StringBuilder("OS SDK is=");
        sb3.append(Build.VERSION.SDK_INT);
        sb3.append("; no KeyStore usage");
        AFLogger.afRDLog(sb3.toString());
    }

    public static String values() {
        int i = onConversionDataFail + 93;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        String valueOf2 = valueOf(AppsFlyerProperties.APP_USER_ID);
        int i3 = onConversionDataFail + 103;
        onAttributionFailure = i3 % 128;
        if (!(i3 % 2 == 0)) {
            int i4 = 33 / 0;
        }
        return valueOf2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerUserId(String str) {
        int i = onAttributionFailure + 99;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setCustomerUserId", str);
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(str)));
        AFKeystoreWrapper(AppsFlyerProperties.APP_USER_ID, str);
        AFKeystoreWrapper(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false);
        int i3 = onConversionDataFail + 63;
        onAttributionFailure = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPhoneNumber(String str) {
        int i = onAttributionFailure + 81;
        onConversionDataFail = i % 128;
        boolean z = i % 2 != 0;
        Object obj = null;
        this.onResponseNative = AFb1zSDK.AFInAppEventParameterName(str);
        if (!z) {
            super.hashCode();
            throw null;
        }
        int i2 = onConversionDataFail + 101;
        onAttributionFailure = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static String AFLogger() {
        int i = onAttributionFailure + 79;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        String valueOf2 = valueOf(AppsFlyerProperties.APP_ID);
        int i3 = onConversionDataFail + 101;
        onAttributionFailure = i3 % 128;
        if ((i3 % 2 != 0 ? '5' : 'Y') != '5') {
            return valueOf2;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppId(String str) {
        int i = onAttributionFailure + 77;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setAppId", str);
        AFKeystoreWrapper(AppsFlyerProperties.APP_ID, str);
        int i3 = onAttributionFailure + 19;
        onConversionDataFail = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setExtension(String str) {
        int i = onConversionDataFail + 45;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setExtension", str);
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EXTENSION, str);
        int i3 = onConversionDataFail + 53;
        onAttributionFailure = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setIsUpdate(boolean z) {
        int i = onConversionDataFail + 7;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setIsUpdate", String.valueOf(z));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z);
        int i3 = onConversionDataFail + 11;
        onAttributionFailure = i3 % 128;
        if (!(i3 % 2 == 0)) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCurrencyCode(String str) {
        int i = onAttributionFailure + 97;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setCurrencyCode", str);
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.CURRENCY_CODE, str);
        int i3 = onConversionDataFail + 77;
        onAttributionFailure = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logLocation(Context context, double d, double d2) {
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("logLocation", String.valueOf(d), String.valueOf(d2));
        HashMap hashMap = new HashMap();
        hashMap.put(AFInAppEventParameterName.LONGITUDE, Double.toString(d2));
        hashMap.put(AFInAppEventParameterName.LATITUDE, Double.toString(d));
        valueOf(context, AFInAppEventType.LOCATION_COORDINATES, hashMap);
        int i = onAttributionFailure + 79;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
    }

    final void AFInAppEventType(WeakReference<Context> weakReference) {
        if (weakReference.get() == null) {
            return;
        }
        AFLogger.afInfoLog("app went to background");
        AFb1fSDK valueOf2 = valueOf(weakReference.get());
        AppsFlyerProperties.getInstance().saveProperties(valueOf2);
        long j = AFInAppEventParameterName().AFLogger().afErrorLogForExcManagerOnly;
        HashMap hashMap = new HashMap();
        String str = AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventType;
        Object obj = null;
        if (str == null ? true : true) {
            int i = onConversionDataFail + 11;
            onAttributionFailure = i % 128;
            char c = i % 2 != 0 ? (char) 5 : (char) 30;
            AFLogger.afWarnLog("[callStats] AppsFlyer's SDK cannot send any event without providing DevKey.");
            if (c == 30) {
                return;
            }
            super.hashCode();
            throw null;
        }
        String valueOf3 = valueOf("KSAppsFlyerId");
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            hashMap.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
        }
        AFc1uSDK.AFa1wSDK values2 = AFa1bSDK.values(weakReference.get().getContentResolver());
        if (values2 != null) {
            hashMap.put("amazon_aid", values2.AFInAppEventParameterName);
            hashMap.put("amazon_aid_limit", String.valueOf(values2.AFInAppEventType));
        }
        String string = AppsFlyerProperties.getInstance().getString("advertiserId");
        if (string != null) {
            int i2 = onConversionDataFail + 39;
            onAttributionFailure = i2 % 128;
            int i3 = i2 % 2;
            hashMap.put("advertiserId", string);
        }
        hashMap.put("app_id", weakReference.get().getPackageName());
        hashMap.put("devkey", str);
        hashMap.put("uid", AFa1aSDK.AFInAppEventParameterName(AFInAppEventParameterName().onAppOpenAttributionNative(), AFInAppEventParameterName().AFKeystoreWrapper()));
        hashMap.put("time_in_app", String.valueOf(j));
        hashMap.put("statType", "user_closed_app");
        hashMap.put("platform", com.amplitude.api.Constants.PLATFORM);
        hashMap.put("launch_counter", Integer.toString(AFInAppEventType(valueOf2, false)));
        hashMap.put(AppsFlyerProperties.CHANNEL, AFInAppEventParameterName().AFInAppEventParameterName().AFKeystoreWrapper());
        if (valueOf3 != null) {
            int i4 = onConversionDataFail + 15;
            onAttributionFailure = i4 % 128;
            if ((i4 % 2 != 0 ? 'E' : (char) 16) == 'E') {
                super.hashCode();
                throw null;
            }
        } else {
            int i5 = onAttributionFailure + 61;
            onConversionDataFail = i5 % 128;
            int i6 = i5 % 2;
            valueOf3 = "";
        }
        hashMap.put("originalAppsflyerId", valueOf3);
        if (this.AppsFlyer2dXConversionCallback) {
            AFf1wSDK aFf1wSDK = new AFf1wSDK();
            aFf1wSDK.afWarnLog = isStopped();
            AFd1eSDK aFd1eSDK = new AFd1eSDK((AFf1wSDK) aFf1wSDK.valueOf(AFInAppEventParameterName().AFInAppEventParameterName().AFInAppEventType.AFInAppEventType("appsFlyerCount", 0)).AFInAppEventType(hashMap).valueOf(String.format(afRDLog, AppsFlyerLib.getInstance().getHostPrefix(), valueOf().getHostName())), AFInAppEventParameterName());
            AFd1tSDK level = AFInAppEventParameterName().getLevel();
            level.AFKeystoreWrapper.execute(new AFd1tSDK.AnonymousClass5(aFd1eSDK));
            return;
        }
        AFLogger.afDebugLog("Stats call is disabled, ignore ...");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logSession(Context context) {
        int i = onAttributionFailure + 73;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("logSession", new String[0]);
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().values();
        AFInAppEventType(context, AFe1nSDK.logSession);
        Object obj = null;
        valueOf(context, (String) null, (Map<String, Object>) null);
        int i3 = onAttributionFailure + 111;
        onConversionDataFail = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return;
        }
        super.hashCode();
        throw null;
    }

    private void AFInAppEventType(Context context, AFe1nSDK aFe1nSDK) {
        int i = onConversionDataFail + 117;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFInAppEventType(context);
        AFe1lSDK AFLogger = AFInAppEventParameterName().AFLogger();
        AFe1oSDK AFKeystoreWrapper2 = AFa1rSDK.AFKeystoreWrapper(context);
        if (!(!AFLogger.values())) {
            AFLogger.values.put("api_name", aFe1nSDK.toString());
            AFLogger.values(AFKeystoreWrapper2);
            int i3 = onConversionDataFail + 3;
            onAttributionFailure = i3 % 128;
            int i4 = i3 % 2;
        }
        AFLogger.AFInAppEventParameterName();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendAdRevenue(Context context, Map<String, Object> map) {
        int AFInAppEventParameterName2 = AFInAppEventParameterName(valueOf(context));
        HashMap hashMap = new HashMap();
        hashMap.put("ad_network", map);
        hashMap.put("adrevenue_counter", Integer.valueOf(AFInAppEventParameterName2));
        AFInAppEventType(context, hashMap, new AFe1gSDK());
        int i = onAttributionFailure + 25;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendAdImpression(Context context, Map<String, Object> map) {
        int AFKeystoreWrapper2 = AFKeystoreWrapper(valueOf(context));
        HashMap hashMap = new HashMap();
        hashMap.put("ad_network", map);
        hashMap.put("adimpression_counter", Integer.valueOf(AFKeystoreWrapper2));
        AFInAppEventType(context, hashMap, new AFe1jSDK());
        int i = onAttributionFailure + 117;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
    }

    private void AFInAppEventType(Context context, Map<String, Object> map, AFa1qSDK aFa1qSDK) {
        Activity activity;
        int i = onConversionDataFail + 19;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFInAppEventType(context);
        aFa1qSDK.AFInAppEventType(map);
        if (!(!(context instanceof Activity))) {
            int i3 = onConversionDataFail;
            int i4 = i3 + 83;
            onAttributionFailure = i4 % 128;
            int i5 = i4 % 2;
            activity = (Activity) context;
            int i6 = i3 + 107;
            onAttributionFailure = i6 % 128;
            int i7 = i6 % 2;
        } else {
            activity = null;
        }
        values(aFa1qSDK, activity);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map) {
        int i = onConversionDataFail + 73;
        onAttributionFailure = i % 128;
        boolean z = i % 2 != 0;
        logEvent(context, str, map, null);
        if (z) {
            throw null;
        }
        int i2 = onAttributionFailure + 81;
        onConversionDataFail = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private void valueOf(Context context, String str, Map<String, Object> map) {
        Activity activity;
        AFe1aSDK aFe1aSDK = new AFe1aSDK();
        aFe1aSDK.afDebugLog = str;
        aFe1aSDK.AFKeystoreWrapper = map;
        if ((context instanceof Activity ? 'K' : (char) 24) != 'K') {
            int i = onConversionDataFail + 25;
            onAttributionFailure = i % 128;
            int i2 = i % 2;
            activity = null;
        } else {
            int i3 = onConversionDataFail + 29;
            onAttributionFailure = i3 % 128;
            int i4 = i3 % 2;
            activity = (Activity) context;
        }
        values(aFe1aSDK, activity);
    }

    final void values(AFa1qSDK aFa1qSDK, Activity activity) {
        int i = onAttributionFailure + 23;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        AFInAppEventType(aFa1qSDK, activity);
        if (!(AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventType != null)) {
            AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
            AppsFlyerRequestListener appsFlyerRequestListener = aFa1qSDK.AFInAppEventType;
            if (appsFlyerRequestListener != null) {
                int i3 = onAttributionFailure + 99;
                onConversionDataFail = i3 % 128;
                int i4 = i3 % 2;
                appsFlyerRequestListener.onError(41, "No dev key");
                return;
            }
            return;
        }
        String referrer = AppsFlyerProperties.getInstance().getReferrer(AFInAppEventParameterName().AFKeystoreWrapper());
        if (referrer == null) {
            referrer = "";
        }
        aFa1qSDK.AFLogger = referrer;
        AFInAppEventType(aFa1qSDK);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void anonymizeUser(boolean z) {
        int i = onConversionDataFail + 1;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? 'V' : (char) 16) != 16) {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("anonymizeUser", String.valueOf(z));
        } else {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("anonymizeUser", String.valueOf(z));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z);
        int i2 = onConversionDataFail + 11;
        onAttributionFailure = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerConversionListener(Context context, AppsFlyerConversionListener appsFlyerConversionListener) {
        int i = onAttributionFailure + 111;
        onConversionDataFail = i % 128;
        if (!(i % 2 == 0)) {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("registerConversionListener", new String[0]);
        } else {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("registerConversionListener", new String[0]);
        }
        AFInAppEventParameterName(appsFlyerConversionListener);
        int i2 = onConversionDataFail + 73;
        onAttributionFailure = i2 % 128;
        int i3 = i2 % 2;
    }

    private void AFInAppEventParameterName(AppsFlyerConversionListener appsFlyerConversionListener) {
        int i = onConversionDataFail + 97;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? '4' : (char) 30) == '4') {
            throw null;
        }
        if (appsFlyerConversionListener == null) {
            return;
        }
        this.AFInAppEventType = appsFlyerConversionListener;
        int i2 = onConversionDataFail + 21;
        onAttributionFailure = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void unregisterConversionListener() {
        int i = onConversionDataFail + 63;
        onAttributionFailure = i % 128;
        if (i % 2 != 0) {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("unregisterConversionListener", new String[0]);
        } else {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("unregisterConversionListener", new String[0]);
        }
        this.AFInAppEventType = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
        if ((r8 == null) != true) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        if (r8 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
        com.appsflyer.AFLogger.afDebugLog("registerValidatorListener null listener");
        r7 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure + 51;
        com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        com.appsflyer.internal.AFa1dSDK.AFInAppEventParameterName = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
        return;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void registerValidatorListener(android.content.Context r7, com.appsflyer.AppsFlyerInAppPurchaseValidatorListener r8) {
        /*
            r6 = this;
            int r7 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail
            int r7 = r7 + 81
            int r0 = r7 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r0
            int r7 = r7 % 2
            r0 = 65
            r1 = 51
            if (r7 == 0) goto L12
            r7 = r0
            goto L13
        L12:
            r7 = r1
        L13:
            java.lang.String r2 = "registerValidatorListener called"
            java.lang.String r3 = "registerValidatorListener"
            r4 = 1
            if (r7 == r0) goto L31
            com.appsflyer.internal.AFc1zSDK r7 = r6.AFInAppEventParameterName()
            com.appsflyer.internal.AFb1wSDK r7 = r7.afErrorLogForExcManagerOnly()
            r0 = 0
            java.lang.String[] r5 = new java.lang.String[r0]
            r7.AFInAppEventType(r3, r5)
            com.appsflyer.AFLogger.afDebugLog(r2)
            if (r8 != 0) goto L2e
            r0 = r4
        L2e:
            if (r0 == r4) goto L43
            goto L52
        L31:
            com.appsflyer.internal.AFc1zSDK r7 = r6.AFInAppEventParameterName()
            com.appsflyer.internal.AFb1wSDK r7 = r7.afErrorLogForExcManagerOnly()
            java.lang.String[] r0 = new java.lang.String[r4]
            r7.AFInAppEventType(r3, r0)
            com.appsflyer.AFLogger.afDebugLog(r2)
            if (r8 != 0) goto L52
        L43:
            java.lang.String r7 = "registerValidatorListener null listener"
            com.appsflyer.AFLogger.afDebugLog(r7)
            int r7 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r7 = r7 + r1
            int r8 = r7 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r8
            int r7 = r7 % 2
            return
        L52:
            com.appsflyer.internal.AFa1dSDK.AFInAppEventParameterName = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.registerValidatorListener(android.content.Context, com.appsflyer.AppsFlyerInAppPurchaseValidatorListener):void");
    }

    public static String values(SimpleDateFormat simpleDateFormat, long j) {
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String format = simpleDateFormat.format(new Date(j));
        int i = onConversionDataFail + 59;
        onAttributionFailure = i % 128;
        if (!(i % 2 != 0)) {
            return format;
        }
        throw null;
    }

    private void AFKeystoreWrapper(Context context, String str, Map<String, Object> map, String str2, String str3) {
        AFa1qSDK aFe1bSDK;
        int i;
        int i2 = onAttributionFailure + 45;
        onConversionDataFail = i2 % 128;
        int i3 = i2 % 2;
        if (!(str != null) || str.trim().isEmpty()) {
            aFe1bSDK = new AFe1bSDK();
            i = onAttributionFailure + 115;
        } else {
            aFe1bSDK = new AFe1aSDK();
            i = onAttributionFailure + 125;
        }
        onConversionDataFail = i % 128;
        int i4 = i % 2;
        AFInAppEventType(context);
        aFe1bSDK.afDebugLog = str;
        aFe1bSDK.AFKeystoreWrapper = map;
        aFe1bSDK.AFLogger = str2;
        aFe1bSDK.values = str3;
        AFInAppEventType(aFe1bSDK);
        int i5 = onConversionDataFail + 105;
        onAttributionFailure = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private boolean afInfoLog() {
        int i = onAttributionFailure + 125;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        if (this.AFLogger > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.AFLogger;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS Z", Locale.US);
            String values2 = values(simpleDateFormat, this.AFLogger);
            String values3 = values(simpleDateFormat, this.afWarnLog);
            if (currentTimeMillis < this.getLevel) {
                if (!isStopped()) {
                    AFLogger.afInfoLog(String.format(Locale.US, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms", values2, values3, Long.valueOf(currentTimeMillis), Long.valueOf(this.getLevel)));
                    return true;
                }
            }
            if (!isStopped()) {
                AFLogger.afInfoLog(String.format(Locale.US, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nSending launch (+%s ms)", values2, values3, Long.valueOf(currentTimeMillis)));
            }
        } else {
            if ((!isStopped() ? '!' : 'D') == '!') {
                int i3 = onAttributionFailure + 37;
                onConversionDataFail = i3 % 128;
                int i4 = i3 % 2;
                AFLogger.afInfoLog("Sending first launch for this session!");
            }
        }
        int i5 = onAttributionFailure + 81;
        onConversionDataFail = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 8 / 0;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        if ((r8.length() > 5) != false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
        if (AFInAppEventParameterName(r0, valueOf(r7)) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
        AFInAppEventType(AFInAppEventParameterName().values(), new com.appsflyer.internal.AFa1dSDK.AFa1vSDK(r6, r0, (byte) 0), 5, java.util.concurrent.TimeUnit.MILLISECONDS);
        r7 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure + 27;
        com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
        if (r8.length() > 4) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void values(android.content.Context r7, java.lang.String r8) {
        /*
            r6 = this;
            com.appsflyer.internal.AFe1iSDK r0 = new com.appsflyer.internal.AFe1iSDK
            r0.<init>()
            com.appsflyer.internal.AFc1zSDK r1 = r6.AFInAppEventParameterName()
            com.appsflyer.internal.AFb1cSDK r1 = r1.AFInAppEventParameterName()
            com.appsflyer.internal.AFb1fSDK r1 = r1.AFInAppEventType
            java.lang.String r2 = "appsFlyerCount"
            r3 = 0
            int r1 = r1.AFInAppEventType(r2, r3)
            com.appsflyer.internal.AFa1qSDK r0 = r0.valueOf(r1)
            r0.AFLogger = r8
            r1 = 1
            if (r8 == 0) goto L67
            int r2 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail
            int r2 = r2 + 121
            int r4 = r2 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r4
            int r2 = r2 % 2
            if (r2 == 0) goto L33
            int r8 = r8.length()
            r2 = 4
            if (r8 <= r2) goto L67
            goto L3f
        L33:
            int r8 = r8.length()
            r2 = 5
            if (r8 <= r2) goto L3c
            r8 = r1
            goto L3d
        L3c:
            r8 = r3
        L3d:
            if (r8 == 0) goto L67
        L3f:
            com.appsflyer.internal.AFb1fSDK r7 = r6.valueOf(r7)
            boolean r7 = r6.AFInAppEventParameterName(r0, r7)
            if (r7 == 0) goto L67
            com.appsflyer.internal.AFc1zSDK r7 = r6.AFInAppEventParameterName()
            java.util.concurrent.ScheduledExecutorService r7 = r7.values()
            com.appsflyer.internal.AFa1dSDK$AFa1vSDK r8 = new com.appsflyer.internal.AFa1dSDK$AFa1vSDK
            r8.<init>(r6, r0, r3)
            r4 = 5
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            AFInAppEventType(r7, r8, r4, r0)
            int r7 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r7 = r7 + 27
            int r8 = r7 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r8
            int r7 = r7 % 2
        L67:
            int r7 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail
            int r7 = r7 + 11
            int r8 = r7 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r8
            int r7 = r7 % 2
            if (r7 == 0) goto L74
            goto L75
        L74:
            r3 = r1
        L75:
            if (r3 != r1) goto L78
            return
        L78:
            r7 = 0
            super.hashCode()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.values(android.content.Context, java.lang.String):void");
    }

    private void valueOf(AFa1qSDK aFa1qSDK) {
        String str;
        long j;
        Context context = AFInAppEventParameterName().onAppOpenAttributionNative().AFInAppEventParameterName;
        if (context == null) {
            AFLogger.afDebugLog("sendWithEvent - got null context. skipping event/launch.");
            return;
        }
        AFb1fSDK valueOf2 = valueOf(context);
        AppsFlyerProperties.getInstance().saveProperties(valueOf2);
        if (!AFInAppEventParameterName().AFVersionDeclaration().values()) {
            StringBuilder sb = new StringBuilder("sendWithEvent from activity: ");
            sb.append(context.getClass().getName());
            AFLogger.afInfoLog(sb.toString());
            int i = onAttributionFailure + 61;
            onConversionDataFail = i % 128;
            int i2 = i % 2;
        }
        boolean values2 = aFa1qSDK.values();
        Map<String, ?> values3 = values(aFa1qSDK);
        String str2 = (String) values3.get("appsflyerKey");
        if (str2 != null) {
            int i3 = onConversionDataFail + 101;
            onAttributionFailure = i3 % 128;
            if (i3 % 2 != 0) {
                str2.length();
                super.hashCode();
                throw null;
            } else if (str2.length() != 0) {
                if ((isStopped() ? (char) 27 : ')') != 27) {
                    AFLogger.afInfoLog("AppsFlyerLib.sendWithEvent");
                }
                int AFInAppEventType = AFInAppEventType(valueOf2, false);
                AFg1zSDK aFg1zSDK = new AFg1zSDK(this.onAppOpenAttribution);
                Intrinsics.checkNotNullParameter(aFa1qSDK, "");
                boolean values4 = aFa1qSDK.values();
                boolean z = aFa1qSDK instanceof AFe1gSDK;
                boolean z2 = aFa1qSDK instanceof AFe1jSDK;
                boolean z3 = aFa1qSDK instanceof AFe1iSDK;
                boolean z4 = true;
                if ((aFa1qSDK instanceof AFe1hSDK) || z3) {
                    str = AFg1zSDK.afErrorLog;
                    if (str == null) {
                        int i4 = onConversionDataFail + 77;
                        onAttributionFailure = i4 % 128;
                        if (!(i4 % 2 == 0)) {
                            aFg1zSDK.values.AFInAppEventParameterName(AFg1zSDK.valueOf);
                            super.hashCode();
                            throw null;
                        }
                        str = aFg1zSDK.values.AFInAppEventParameterName(AFg1zSDK.valueOf);
                    }
                } else {
                    if (!(z2)) {
                        if ((z ? 'L' : '`') != '`') {
                            int i5 = onAttributionFailure + 11;
                            onConversionDataFail = i5 % 128;
                            int i6 = i5 % 2;
                            str = AFg1zSDK.afInfoLog;
                            if (str == null) {
                                str = aFg1zSDK.values.AFInAppEventParameterName(AFg1zSDK.AFKeystoreWrapper);
                            }
                        } else if (!values4) {
                            str = AFg1zSDK.getLevel;
                            if (str == null) {
                                str = aFg1zSDK.values.AFInAppEventParameterName(AFg1zSDK.afRDLog);
                            }
                        } else if (AFInAppEventType < 2) {
                            int i7 = onAttributionFailure + 51;
                            onConversionDataFail = i7 % 128;
                            int i8 = i7 % 2;
                            str = AFg1zSDK.AFLogger$LogLevel;
                            if (str == null) {
                                str = aFg1zSDK.values.AFInAppEventParameterName(AFg1zSDK.AFLogger);
                            }
                            int i9 = onConversionDataFail + 67;
                            onAttributionFailure = i9 % 128;
                            int i10 = i9 % 2;
                        } else {
                            str = AFg1zSDK.AFVersionDeclaration;
                            if (str == null) {
                                str = aFg1zSDK.values.AFInAppEventParameterName(AFg1zSDK.afDebugLog);
                            }
                        }
                    } else {
                        str = AFg1zSDK.afWarnLog;
                        if (str == null) {
                            int i11 = onAttributionFailure + 81;
                            onConversionDataFail = i11 % 128;
                            if (i11 % 2 == 0) {
                                aFg1zSDK.values.AFInAppEventParameterName(AFg1zSDK.AFInAppEventType);
                                throw null;
                            }
                            str = aFg1zSDK.values.AFInAppEventParameterName(AFg1zSDK.AFInAppEventType);
                        }
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(aFg1zSDK.AFInAppEventParameterName.AFInAppEventParameterName().values.AFInAppEventParameterName.getPackageName());
                String valueOf3 = AFg1zSDK.valueOf(sb2.toString(), z);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(valueOf3);
                String AFKeystoreWrapper2 = aFg1zSDK.AFInAppEventParameterName.AFInAppEventParameterName().AFKeystoreWrapper();
                r9 = AFKeystoreWrapper2 != null ? "&channel=".concat(String.valueOf(AFKeystoreWrapper2)) : null;
                sb3.append((r9 != null ? '4' : 'C') == '4' ? r9 : "");
                String obj = sb3.toString();
                valueOf(values3);
                AFa1ySDK aFa1ySDK = new AFa1ySDK(this, aFa1qSDK.valueOf(obj).AFInAppEventType(values3).valueOf(AFInAppEventType), (byte) 0);
                if (values2) {
                    AFf1jSDK[] AFLogger$LogLevel = AFLogger$LogLevel();
                    int length = AFLogger$LogLevel.length;
                    int i12 = 0;
                    boolean z5 = false;
                    while (true) {
                        if (!(i12 < length)) {
                            break;
                        }
                        AFf1jSDK aFf1jSDK = AFLogger$LogLevel[i12];
                        if (aFf1jSDK.afRDLog == AFf1jSDK.AFa1vSDK.STARTED) {
                            StringBuilder sb4 = new StringBuilder("Failed to get ");
                            sb4.append(aFf1jSDK.AFInAppEventParameterName);
                            sb4.append(" referrer, wait ...");
                            AFLogger.afDebugLog(sb4.toString());
                            z5 = true;
                        }
                        i12++;
                    }
                    if (!(this.onDeepLinkingNative ? false : true)) {
                        int i13 = onConversionDataFail + 107;
                        onAttributionFailure = i13 % 128;
                        int i14 = i13 % 2;
                        if (!afWarnLog()) {
                            AFLogger.afDebugLog("fetching Facebook deferred AppLink data, wait ...");
                            z5 = true;
                        }
                    }
                    if ((AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventType() ? ':' : 'P') != ':') {
                        z4 = z5;
                    }
                } else {
                    z4 = false;
                }
                ScheduledExecutorService values5 = AFInAppEventParameterName().values();
                if (z4) {
                    j = 500;
                } else {
                    int i15 = onAttributionFailure + 65;
                    onConversionDataFail = i15 % 128;
                    int i16 = i15 % 2;
                    j = 0;
                }
                AFInAppEventType(values5, aFa1ySDK, j, TimeUnit.MILLISECONDS);
                return;
            }
        }
        AFLogger.afDebugLog("Not sending data yet, waiting for dev key");
        AppsFlyerRequestListener appsFlyerRequestListener = aFa1qSDK.AFInAppEventType;
        if (appsFlyerRequestListener != null) {
            appsFlyerRequestListener.onError(41, "No dev key");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean AFInAppEventParameterName(com.appsflyer.internal.AFa1qSDK r6, com.appsflyer.internal.AFb1fSDK r7) {
        /*
            r5 = this;
            int r0 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail
            int r0 = r0 + 49
            int r1 = r0 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r1
            int r0 = r0 % 2
            r0 = 0
            int r1 = r5.AFInAppEventType(r7, r0)
            r2 = 17
            r3 = 1
            if (r1 != r3) goto L16
            r4 = r2
            goto L18
        L16:
            r4 = 34
        L18:
            if (r4 == r2) goto L1b
            goto L2e
        L1b:
            int r2 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r2 = r2 + 109
            int r4 = r2 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r4
            int r2 = r2 % 2
            boolean r6 = r6 instanceof com.appsflyer.internal.AFe1hSDK
            if (r6 != 0) goto L2b
            r6 = r3
            goto L2c
        L2b:
            r6 = r0
        L2c:
            if (r6 == r3) goto L30
        L2e:
            r6 = r0
            goto L39
        L30:
            int r4 = r4 + 89
            int r6 = r4 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r6
            int r4 = r4 % 2
            r6 = r3
        L39:
            java.lang.String r2 = "newGPReferrerSent"
            boolean r7 = r7.AFKeystoreWrapper(r2)
            if (r7 != 0) goto L43
            r7 = r0
            goto L44
        L43:
            r7 = r3
        L44:
            if (r7 == 0) goto L47
            goto L51
        L47:
            r7 = 36
            if (r1 != r3) goto L4d
            r1 = r7
            goto L4f
        L4d:
            r1 = 56
        L4f:
            if (r1 == r7) goto L53
        L51:
            r7 = r0
            goto L54
        L53:
            r7 = r3
        L54:
            if (r7 != 0) goto L5a
            if (r6 == 0) goto L59
            goto L5a
        L59:
            return r0
        L5a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.AFInAppEventParameterName(com.appsflyer.internal.AFa1qSDK, com.appsflyer.internal.AFb1fSDK):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
        if (r5.remove("android_id") != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0070, code lost:
        if ((r5.remove("android_id") != null ? '#' : '&') != '&') goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
        com.appsflyer.AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void valueOf(java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            r4 = this;
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r1 = "collectAndroidIdForceByUser"
            r2 = 0
            boolean r0 = r0.getBoolean(r1, r2)
            r1 = 1
            if (r0 != 0) goto L25
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r3 = "collectIMEIForceByUser"
            boolean r0 = r0.getBoolean(r3, r2)
            r3 = 82
            if (r0 == 0) goto L1f
            r0 = 13
            goto L20
        L1f:
            r0 = r3
        L20:
            if (r0 == r3) goto L23
            goto L25
        L23:
            r0 = r2
            goto L26
        L25:
            r0 = r1
        L26:
            if (r0 != 0) goto La7
            int r0 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail
            int r0 = r0 + 53
            int r3 = r0 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r3
            int r0 = r0 % 2
            java.lang.String r0 = "advertiserId"
            java.lang.Object r0 = r5.get(r0)
            if (r0 == 0) goto La7
            java.lang.String r0 = r4.afInfoLog     // Catch: java.lang.Exception -> La1
            boolean r0 = com.appsflyer.internal.AFb1vSDK.AFInAppEventParameterName(r0)     // Catch: java.lang.Exception -> La1
            r3 = 68
            if (r0 == 0) goto L47
            r0 = 85
            goto L48
        L47:
            r0 = r3
        L48:
            if (r0 == r3) goto L78
            int r0 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r0 = r0 + 51
            int r3 = r0 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r3
            int r0 = r0 % 2
            java.lang.String r3 = "android_id"
            if (r0 != 0) goto L64
            java.lang.Object r0 = r5.remove(r3)     // Catch: java.lang.Exception -> La1
            r3 = 17
            int r3 = r3 / r2
            if (r0 == 0) goto L78
            goto L72
        L62:
            r5 = move-exception
            throw r5
        L64:
            java.lang.Object r0 = r5.remove(r3)     // Catch: java.lang.Exception -> La1
            r3 = 38
            if (r0 == 0) goto L6f
            r0 = 35
            goto L70
        L6f:
            r0 = r3
        L70:
            if (r0 == r3) goto L78
        L72:
            java.lang.String r0 = "validateGaidAndIMEI :: removing: android_id"
            com.appsflyer.AFLogger.afInfoLog(r0)     // Catch: java.lang.Exception -> La1
        L78:
            com.appsflyer.internal.AFc1zSDK r0 = r4.AFInAppEventParameterName()     // Catch: java.lang.Exception -> La1
            com.appsflyer.internal.AFe1xSDK r0 = r0.AFVersionDeclaration()     // Catch: java.lang.Exception -> La1
            java.lang.String r0 = r0.valueOf     // Catch: java.lang.Exception -> La1
            boolean r0 = com.appsflyer.internal.AFb1vSDK.AFInAppEventParameterName(r0)     // Catch: java.lang.Exception -> La1
            if (r0 == 0) goto L89
            r2 = r1
        L89:
            if (r2 == 0) goto La0
            java.lang.String r0 = "imei"
            java.lang.Object r5 = r5.remove(r0)     // Catch: java.lang.Exception -> La1
            if (r5 == 0) goto L95
            r5 = r1
            goto L97
        L95:
            r5 = 28
        L97:
            if (r5 == r1) goto L9a
            goto La0
        L9a:
            java.lang.String r5 = "validateGaidAndIMEI :: removing: imei"
            com.appsflyer.AFLogger.afInfoLog(r5)     // Catch: java.lang.Exception -> La1
        La0:
            return
        La1:
            r5 = move-exception
            java.lang.String r0 = "failed to remove IMEI or AndroidID key from params; "
            com.appsflyer.AFLogger.afErrorLog(r0, r5)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.valueOf(java.util.Map):void");
    }

    private boolean afWarnLog() {
        int i = onConversionDataFail;
        int i2 = i + 113;
        onAttributionFailure = i2 % 128;
        int i3 = i2 % 2;
        Map<String, Object> map = this.onConversionDataSuccess;
        if ((map != null ? (char) 25 : '1') != 25) {
            return false;
        }
        int i4 = i + 87;
        onAttributionFailure = i4 % 128;
        int i5 = i4 % 2;
        if ((!map.isEmpty() ? '?' : (char) 17) != 17) {
            int i6 = onConversionDataFail + 11;
            onAttributionFailure = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0411 A[Catch: all -> 0x0758, TryCatch #13 {all -> 0x0758, blocks: (B:15:0x00b4, B:17:0x00ba, B:21:0x00c7, B:23:0x00d7, B:24:0x00e2, B:26:0x00fe, B:27:0x0103, B:29:0x010b, B:30:0x0110, B:32:0x0116, B:34:0x011e, B:39:0x012b, B:41:0x01a8, B:43:0x01ae, B:45:0x01b4, B:46:0x01cb, B:48:0x01d8, B:50:0x01df, B:51:0x01e7, B:53:0x01ed, B:54:0x01f4, B:56:0x020c, B:57:0x0211, B:60:0x0219, B:61:0x021c, B:63:0x0222, B:64:0x0225, B:66:0x0237, B:68:0x023d, B:69:0x0240, B:71:0x0248, B:72:0x0251, B:74:0x0255, B:77:0x025f, B:78:0x0264, B:80:0x026c, B:82:0x0280, B:85:0x0290, B:87:0x0296, B:88:0x02a0, B:90:0x02a8, B:91:0x02ad, B:93:0x02c0, B:95:0x02c6, B:96:0x02c9, B:98:0x02df, B:102:0x02e9, B:103:0x02ee, B:105:0x02f4, B:106:0x0301, B:108:0x0307, B:109:0x0314, B:111:0x031a, B:114:0x032b, B:116:0x0331, B:122:0x034c, B:124:0x0352, B:125:0x0357, B:127:0x0360, B:132:0x037c, B:133:0x0388, B:135:0x038e, B:136:0x0397, B:138:0x039f, B:140:0x03a6, B:141:0x03bc, B:142:0x03c1, B:144:0x03c9, B:145:0x03ce, B:160:0x0411, B:158:0x0405, B:161:0x0416, B:162:0x041b, B:164:0x0431, B:169:0x044f, B:173:0x045f, B:174:0x0464, B:178:0x0474, B:179:0x0479, B:183:0x0489, B:184:0x048e, B:185:0x049d, B:226:0x0598, B:228:0x05b5, B:230:0x05bf, B:232:0x05c3, B:234:0x05cb, B:235:0x05d1, B:236:0x05e7, B:238:0x05fb, B:240:0x0604, B:245:0x0630, B:247:0x0636, B:251:0x0644, B:252:0x064b, B:254:0x0655, B:255:0x0667, B:259:0x0688, B:263:0x0698, B:264:0x069c, B:267:0x06a5, B:269:0x06e0, B:270:0x06ed, B:272:0x0741, B:274:0x0745, B:244:0x0616, B:225:0x0592, B:189:0x04b8, B:168:0x043a, B:128:0x0367, B:130:0x0370, B:117:0x0337, B:119:0x0343, B:121:0x0349, B:275:0x074c, B:81:0x027d, B:38:0x0126, B:22:0x00d2, B:147:0x03e4, B:148:0x03e8), top: B:305:0x00b4, inners: #1, #2, #4, #5, #7, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0431 A[Catch: Exception -> 0x0438, all -> 0x0758, TRY_LEAVE, TryCatch #1 {Exception -> 0x0438, blocks: (B:162:0x041b, B:164:0x0431), top: B:283:0x041b, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04d4 A[Catch: all -> 0x058b, TryCatch #3 {all -> 0x058b, blocks: (B:190:0x04bd, B:193:0x04d0, B:195:0x04d4, B:196:0x04dd), top: B:287:0x04bd }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05b5 A[Catch: all -> 0x0758, TryCatch #13 {all -> 0x0758, blocks: (B:15:0x00b4, B:17:0x00ba, B:21:0x00c7, B:23:0x00d7, B:24:0x00e2, B:26:0x00fe, B:27:0x0103, B:29:0x010b, B:30:0x0110, B:32:0x0116, B:34:0x011e, B:39:0x012b, B:41:0x01a8, B:43:0x01ae, B:45:0x01b4, B:46:0x01cb, B:48:0x01d8, B:50:0x01df, B:51:0x01e7, B:53:0x01ed, B:54:0x01f4, B:56:0x020c, B:57:0x0211, B:60:0x0219, B:61:0x021c, B:63:0x0222, B:64:0x0225, B:66:0x0237, B:68:0x023d, B:69:0x0240, B:71:0x0248, B:72:0x0251, B:74:0x0255, B:77:0x025f, B:78:0x0264, B:80:0x026c, B:82:0x0280, B:85:0x0290, B:87:0x0296, B:88:0x02a0, B:90:0x02a8, B:91:0x02ad, B:93:0x02c0, B:95:0x02c6, B:96:0x02c9, B:98:0x02df, B:102:0x02e9, B:103:0x02ee, B:105:0x02f4, B:106:0x0301, B:108:0x0307, B:109:0x0314, B:111:0x031a, B:114:0x032b, B:116:0x0331, B:122:0x034c, B:124:0x0352, B:125:0x0357, B:127:0x0360, B:132:0x037c, B:133:0x0388, B:135:0x038e, B:136:0x0397, B:138:0x039f, B:140:0x03a6, B:141:0x03bc, B:142:0x03c1, B:144:0x03c9, B:145:0x03ce, B:160:0x0411, B:158:0x0405, B:161:0x0416, B:162:0x041b, B:164:0x0431, B:169:0x044f, B:173:0x045f, B:174:0x0464, B:178:0x0474, B:179:0x0479, B:183:0x0489, B:184:0x048e, B:185:0x049d, B:226:0x0598, B:228:0x05b5, B:230:0x05bf, B:232:0x05c3, B:234:0x05cb, B:235:0x05d1, B:236:0x05e7, B:238:0x05fb, B:240:0x0604, B:245:0x0630, B:247:0x0636, B:251:0x0644, B:252:0x064b, B:254:0x0655, B:255:0x0667, B:259:0x0688, B:263:0x0698, B:264:0x069c, B:267:0x06a5, B:269:0x06e0, B:270:0x06ed, B:272:0x0741, B:274:0x0745, B:244:0x0616, B:225:0x0592, B:189:0x04b8, B:168:0x043a, B:128:0x0367, B:130:0x0370, B:117:0x0337, B:119:0x0343, B:121:0x0349, B:275:0x074c, B:81:0x027d, B:38:0x0126, B:22:0x00d2, B:147:0x03e4, B:148:0x03e8), top: B:305:0x00b4, inners: #1, #2, #4, #5, #7, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05bf A[Catch: all -> 0x0758, TryCatch #13 {all -> 0x0758, blocks: (B:15:0x00b4, B:17:0x00ba, B:21:0x00c7, B:23:0x00d7, B:24:0x00e2, B:26:0x00fe, B:27:0x0103, B:29:0x010b, B:30:0x0110, B:32:0x0116, B:34:0x011e, B:39:0x012b, B:41:0x01a8, B:43:0x01ae, B:45:0x01b4, B:46:0x01cb, B:48:0x01d8, B:50:0x01df, B:51:0x01e7, B:53:0x01ed, B:54:0x01f4, B:56:0x020c, B:57:0x0211, B:60:0x0219, B:61:0x021c, B:63:0x0222, B:64:0x0225, B:66:0x0237, B:68:0x023d, B:69:0x0240, B:71:0x0248, B:72:0x0251, B:74:0x0255, B:77:0x025f, B:78:0x0264, B:80:0x026c, B:82:0x0280, B:85:0x0290, B:87:0x0296, B:88:0x02a0, B:90:0x02a8, B:91:0x02ad, B:93:0x02c0, B:95:0x02c6, B:96:0x02c9, B:98:0x02df, B:102:0x02e9, B:103:0x02ee, B:105:0x02f4, B:106:0x0301, B:108:0x0307, B:109:0x0314, B:111:0x031a, B:114:0x032b, B:116:0x0331, B:122:0x034c, B:124:0x0352, B:125:0x0357, B:127:0x0360, B:132:0x037c, B:133:0x0388, B:135:0x038e, B:136:0x0397, B:138:0x039f, B:140:0x03a6, B:141:0x03bc, B:142:0x03c1, B:144:0x03c9, B:145:0x03ce, B:160:0x0411, B:158:0x0405, B:161:0x0416, B:162:0x041b, B:164:0x0431, B:169:0x044f, B:173:0x045f, B:174:0x0464, B:178:0x0474, B:179:0x0479, B:183:0x0489, B:184:0x048e, B:185:0x049d, B:226:0x0598, B:228:0x05b5, B:230:0x05bf, B:232:0x05c3, B:234:0x05cb, B:235:0x05d1, B:236:0x05e7, B:238:0x05fb, B:240:0x0604, B:245:0x0630, B:247:0x0636, B:251:0x0644, B:252:0x064b, B:254:0x0655, B:255:0x0667, B:259:0x0688, B:263:0x0698, B:264:0x069c, B:267:0x06a5, B:269:0x06e0, B:270:0x06ed, B:272:0x0741, B:274:0x0745, B:244:0x0616, B:225:0x0592, B:189:0x04b8, B:168:0x043a, B:128:0x0367, B:130:0x0370, B:117:0x0337, B:119:0x0343, B:121:0x0349, B:275:0x074c, B:81:0x027d, B:38:0x0126, B:22:0x00d2, B:147:0x03e4, B:148:0x03e8), top: B:305:0x00b4, inners: #1, #2, #4, #5, #7, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0636 A[Catch: all -> 0x0758, TryCatch #13 {all -> 0x0758, blocks: (B:15:0x00b4, B:17:0x00ba, B:21:0x00c7, B:23:0x00d7, B:24:0x00e2, B:26:0x00fe, B:27:0x0103, B:29:0x010b, B:30:0x0110, B:32:0x0116, B:34:0x011e, B:39:0x012b, B:41:0x01a8, B:43:0x01ae, B:45:0x01b4, B:46:0x01cb, B:48:0x01d8, B:50:0x01df, B:51:0x01e7, B:53:0x01ed, B:54:0x01f4, B:56:0x020c, B:57:0x0211, B:60:0x0219, B:61:0x021c, B:63:0x0222, B:64:0x0225, B:66:0x0237, B:68:0x023d, B:69:0x0240, B:71:0x0248, B:72:0x0251, B:74:0x0255, B:77:0x025f, B:78:0x0264, B:80:0x026c, B:82:0x0280, B:85:0x0290, B:87:0x0296, B:88:0x02a0, B:90:0x02a8, B:91:0x02ad, B:93:0x02c0, B:95:0x02c6, B:96:0x02c9, B:98:0x02df, B:102:0x02e9, B:103:0x02ee, B:105:0x02f4, B:106:0x0301, B:108:0x0307, B:109:0x0314, B:111:0x031a, B:114:0x032b, B:116:0x0331, B:122:0x034c, B:124:0x0352, B:125:0x0357, B:127:0x0360, B:132:0x037c, B:133:0x0388, B:135:0x038e, B:136:0x0397, B:138:0x039f, B:140:0x03a6, B:141:0x03bc, B:142:0x03c1, B:144:0x03c9, B:145:0x03ce, B:160:0x0411, B:158:0x0405, B:161:0x0416, B:162:0x041b, B:164:0x0431, B:169:0x044f, B:173:0x045f, B:174:0x0464, B:178:0x0474, B:179:0x0479, B:183:0x0489, B:184:0x048e, B:185:0x049d, B:226:0x0598, B:228:0x05b5, B:230:0x05bf, B:232:0x05c3, B:234:0x05cb, B:235:0x05d1, B:236:0x05e7, B:238:0x05fb, B:240:0x0604, B:245:0x0630, B:247:0x0636, B:251:0x0644, B:252:0x064b, B:254:0x0655, B:255:0x0667, B:259:0x0688, B:263:0x0698, B:264:0x069c, B:267:0x06a5, B:269:0x06e0, B:270:0x06ed, B:272:0x0741, B:274:0x0745, B:244:0x0616, B:225:0x0592, B:189:0x04b8, B:168:0x043a, B:128:0x0367, B:130:0x0370, B:117:0x0337, B:119:0x0343, B:121:0x0349, B:275:0x074c, B:81:0x027d, B:38:0x0126, B:22:0x00d2, B:147:0x03e4, B:148:0x03e8), top: B:305:0x00b4, inners: #1, #2, #4, #5, #7, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0655 A[Catch: all -> 0x0758, TryCatch #13 {all -> 0x0758, blocks: (B:15:0x00b4, B:17:0x00ba, B:21:0x00c7, B:23:0x00d7, B:24:0x00e2, B:26:0x00fe, B:27:0x0103, B:29:0x010b, B:30:0x0110, B:32:0x0116, B:34:0x011e, B:39:0x012b, B:41:0x01a8, B:43:0x01ae, B:45:0x01b4, B:46:0x01cb, B:48:0x01d8, B:50:0x01df, B:51:0x01e7, B:53:0x01ed, B:54:0x01f4, B:56:0x020c, B:57:0x0211, B:60:0x0219, B:61:0x021c, B:63:0x0222, B:64:0x0225, B:66:0x0237, B:68:0x023d, B:69:0x0240, B:71:0x0248, B:72:0x0251, B:74:0x0255, B:77:0x025f, B:78:0x0264, B:80:0x026c, B:82:0x0280, B:85:0x0290, B:87:0x0296, B:88:0x02a0, B:90:0x02a8, B:91:0x02ad, B:93:0x02c0, B:95:0x02c6, B:96:0x02c9, B:98:0x02df, B:102:0x02e9, B:103:0x02ee, B:105:0x02f4, B:106:0x0301, B:108:0x0307, B:109:0x0314, B:111:0x031a, B:114:0x032b, B:116:0x0331, B:122:0x034c, B:124:0x0352, B:125:0x0357, B:127:0x0360, B:132:0x037c, B:133:0x0388, B:135:0x038e, B:136:0x0397, B:138:0x039f, B:140:0x03a6, B:141:0x03bc, B:142:0x03c1, B:144:0x03c9, B:145:0x03ce, B:160:0x0411, B:158:0x0405, B:161:0x0416, B:162:0x041b, B:164:0x0431, B:169:0x044f, B:173:0x045f, B:174:0x0464, B:178:0x0474, B:179:0x0479, B:183:0x0489, B:184:0x048e, B:185:0x049d, B:226:0x0598, B:228:0x05b5, B:230:0x05bf, B:232:0x05c3, B:234:0x05cb, B:235:0x05d1, B:236:0x05e7, B:238:0x05fb, B:240:0x0604, B:245:0x0630, B:247:0x0636, B:251:0x0644, B:252:0x064b, B:254:0x0655, B:255:0x0667, B:259:0x0688, B:263:0x0698, B:264:0x069c, B:267:0x06a5, B:269:0x06e0, B:270:0x06ed, B:272:0x0741, B:274:0x0745, B:244:0x0616, B:225:0x0592, B:189:0x04b8, B:168:0x043a, B:128:0x0367, B:130:0x0370, B:117:0x0337, B:119:0x0343, B:121:0x0349, B:275:0x074c, B:81:0x027d, B:38:0x0126, B:22:0x00d2, B:147:0x03e4, B:148:0x03e8), top: B:305:0x00b4, inners: #1, #2, #4, #5, #7, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x06e0 A[Catch: all -> 0x0758, TryCatch #13 {all -> 0x0758, blocks: (B:15:0x00b4, B:17:0x00ba, B:21:0x00c7, B:23:0x00d7, B:24:0x00e2, B:26:0x00fe, B:27:0x0103, B:29:0x010b, B:30:0x0110, B:32:0x0116, B:34:0x011e, B:39:0x012b, B:41:0x01a8, B:43:0x01ae, B:45:0x01b4, B:46:0x01cb, B:48:0x01d8, B:50:0x01df, B:51:0x01e7, B:53:0x01ed, B:54:0x01f4, B:56:0x020c, B:57:0x0211, B:60:0x0219, B:61:0x021c, B:63:0x0222, B:64:0x0225, B:66:0x0237, B:68:0x023d, B:69:0x0240, B:71:0x0248, B:72:0x0251, B:74:0x0255, B:77:0x025f, B:78:0x0264, B:80:0x026c, B:82:0x0280, B:85:0x0290, B:87:0x0296, B:88:0x02a0, B:90:0x02a8, B:91:0x02ad, B:93:0x02c0, B:95:0x02c6, B:96:0x02c9, B:98:0x02df, B:102:0x02e9, B:103:0x02ee, B:105:0x02f4, B:106:0x0301, B:108:0x0307, B:109:0x0314, B:111:0x031a, B:114:0x032b, B:116:0x0331, B:122:0x034c, B:124:0x0352, B:125:0x0357, B:127:0x0360, B:132:0x037c, B:133:0x0388, B:135:0x038e, B:136:0x0397, B:138:0x039f, B:140:0x03a6, B:141:0x03bc, B:142:0x03c1, B:144:0x03c9, B:145:0x03ce, B:160:0x0411, B:158:0x0405, B:161:0x0416, B:162:0x041b, B:164:0x0431, B:169:0x044f, B:173:0x045f, B:174:0x0464, B:178:0x0474, B:179:0x0479, B:183:0x0489, B:184:0x048e, B:185:0x049d, B:226:0x0598, B:228:0x05b5, B:230:0x05bf, B:232:0x05c3, B:234:0x05cb, B:235:0x05d1, B:236:0x05e7, B:238:0x05fb, B:240:0x0604, B:245:0x0630, B:247:0x0636, B:251:0x0644, B:252:0x064b, B:254:0x0655, B:255:0x0667, B:259:0x0688, B:263:0x0698, B:264:0x069c, B:267:0x06a5, B:269:0x06e0, B:270:0x06ed, B:272:0x0741, B:274:0x0745, B:244:0x0616, B:225:0x0592, B:189:0x04b8, B:168:0x043a, B:128:0x0367, B:130:0x0370, B:117:0x0337, B:119:0x0343, B:121:0x0349, B:275:0x074c, B:81:0x027d, B:38:0x0126, B:22:0x00d2, B:147:0x03e4, B:148:0x03e8), top: B:305:0x00b4, inners: #1, #2, #4, #5, #7, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0741 A[Catch: all -> 0x0758, TryCatch #13 {all -> 0x0758, blocks: (B:15:0x00b4, B:17:0x00ba, B:21:0x00c7, B:23:0x00d7, B:24:0x00e2, B:26:0x00fe, B:27:0x0103, B:29:0x010b, B:30:0x0110, B:32:0x0116, B:34:0x011e, B:39:0x012b, B:41:0x01a8, B:43:0x01ae, B:45:0x01b4, B:46:0x01cb, B:48:0x01d8, B:50:0x01df, B:51:0x01e7, B:53:0x01ed, B:54:0x01f4, B:56:0x020c, B:57:0x0211, B:60:0x0219, B:61:0x021c, B:63:0x0222, B:64:0x0225, B:66:0x0237, B:68:0x023d, B:69:0x0240, B:71:0x0248, B:72:0x0251, B:74:0x0255, B:77:0x025f, B:78:0x0264, B:80:0x026c, B:82:0x0280, B:85:0x0290, B:87:0x0296, B:88:0x02a0, B:90:0x02a8, B:91:0x02ad, B:93:0x02c0, B:95:0x02c6, B:96:0x02c9, B:98:0x02df, B:102:0x02e9, B:103:0x02ee, B:105:0x02f4, B:106:0x0301, B:108:0x0307, B:109:0x0314, B:111:0x031a, B:114:0x032b, B:116:0x0331, B:122:0x034c, B:124:0x0352, B:125:0x0357, B:127:0x0360, B:132:0x037c, B:133:0x0388, B:135:0x038e, B:136:0x0397, B:138:0x039f, B:140:0x03a6, B:141:0x03bc, B:142:0x03c1, B:144:0x03c9, B:145:0x03ce, B:160:0x0411, B:158:0x0405, B:161:0x0416, B:162:0x041b, B:164:0x0431, B:169:0x044f, B:173:0x045f, B:174:0x0464, B:178:0x0474, B:179:0x0479, B:183:0x0489, B:184:0x048e, B:185:0x049d, B:226:0x0598, B:228:0x05b5, B:230:0x05bf, B:232:0x05c3, B:234:0x05cb, B:235:0x05d1, B:236:0x05e7, B:238:0x05fb, B:240:0x0604, B:245:0x0630, B:247:0x0636, B:251:0x0644, B:252:0x064b, B:254:0x0655, B:255:0x0667, B:259:0x0688, B:263:0x0698, B:264:0x069c, B:267:0x06a5, B:269:0x06e0, B:270:0x06ed, B:272:0x0741, B:274:0x0745, B:244:0x0616, B:225:0x0592, B:189:0x04b8, B:168:0x043a, B:128:0x0367, B:130:0x0370, B:117:0x0337, B:119:0x0343, B:121:0x0349, B:275:0x074c, B:81:0x027d, B:38:0x0126, B:22:0x00d2, B:147:0x03e4, B:148:0x03e8), top: B:305:0x00b4, inners: #1, #2, #4, #5, #7, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0604 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> values(com.appsflyer.internal.AFa1qSDK r28) {
        /*
            Method dump skipped, instructions count: 1891
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.values(com.appsflyer.internal.AFa1qSDK):java.util.Map");
    }

    public static Map<String, Object> AFInAppEventParameterName(Map<String, Object> map) {
        int i = onAttributionFailure + 65;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        if ((map.containsKey(Mechanism.JsonKeys.META) ? '^' : '`') != '^') {
            HashMap hashMap = new HashMap();
            map.put(Mechanism.JsonKeys.META, hashMap);
            return hashMap;
        }
        int i3 = onAttributionFailure + 63;
        onConversionDataFail = i3 % 128;
        int i4 = i3 % 2;
        return (Map) map.get(Mechanism.JsonKeys.META);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String valueOf(android.app.Activity r7) {
        /*
            int r0 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r0 = r0 + 13
            int r1 = r0 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r1
            int r0 = r0 % 2
            r0 = 0
            r2 = 0
            if (r7 == 0) goto L76
            int r1 = r1 + 83
            int r3 = r1 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r3
            int r1 = r1 % 2
            android.content.Intent r1 = r7.getIntent()
            r3 = 94
            if (r1 == 0) goto L21
            r4 = 91
            goto L22
        L21:
            r4 = r3
        L22:
            if (r4 == r3) goto L76
            android.os.Bundle r3 = r1.getExtras()     // Catch: java.lang.Throwable -> L6e
            if (r3 == 0) goto L76
            int r4 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail
            int r4 = r4 + 63
            int r5 = r4 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r5
            int r4 = r4 % 2
            if (r4 == 0) goto L38
            r4 = r0
            goto L39
        L38:
            r4 = 1
        L39:
            java.lang.String r5 = "af"
            if (r4 == 0) goto L65
            java.lang.String r2 = r3.getString(r5)     // Catch: java.lang.Throwable -> L6e
            if (r2 == 0) goto L76
            int r4 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r4 = r4 + 11
            int r6 = r4 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r6
            int r4 = r4 % 2
            java.lang.String r4 = "Push Notification received af payload = "
            java.lang.String r6 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r4 = r4.concat(r6)     // Catch: java.lang.Throwable -> L6e
            com.appsflyer.AFLogger.afInfoLog(r4)     // Catch: java.lang.Throwable -> L6e
            r3.remove(r5)     // Catch: java.lang.Throwable -> L6e
            android.content.Intent r1 = r1.putExtras(r3)     // Catch: java.lang.Throwable -> L6e
            r7.setIntent(r1)     // Catch: java.lang.Throwable -> L6e
            goto L76
        L65:
            java.lang.String r7 = r3.getString(r5)     // Catch: java.lang.Throwable -> L6e
            throw r2     // Catch: java.lang.Throwable -> L6a
        L6a:
            r1 = move-exception
            r2 = r7
            r7 = r1
            goto L6f
        L6e:
            r7 = move-exception
        L6f:
            java.lang.String r1 = r7.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r1, r7)
        L76:
            int r7 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r7 = r7 + 53
            int r1 = r7 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r1
            int r7 = r7 % 2
            r1 = 84
            if (r7 != 0) goto L86
            r7 = r1
            goto L88
        L86:
            r7 = 25
        L88:
            if (r7 == r1) goto L8b
            return r2
        L8b:
            r7 = 61
            int r7 = r7 / r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.valueOf(android.app.Activity):java.lang.String");
    }

    private int AFInAppEventParameterName(AFb1fSDK aFb1fSDK) {
        int i = onConversionDataFail + 27;
        onAttributionFailure = i % 128;
        if (i % 2 != 0) {
        }
        return valueOf(aFb1fSDK, "appsFlyerAdRevenueCount", true);
    }

    private int AFKeystoreWrapper(AFb1fSDK aFb1fSDK) {
        int i = onAttributionFailure + 15;
        onConversionDataFail = i % 128;
        return i % 2 == 0 ? valueOf(aFb1fSDK, "appsFlyerAdImpressionCount", false) : valueOf(aFb1fSDK, "appsFlyerAdImpressionCount", true);
    }

    public final void values(Context context, Map<String, Object> map, Uri uri) {
        int i = onConversionDataFail + 45;
        onAttributionFailure = i % 128;
        Object obj = null;
        if ((i % 2 != 0 ? (char) 25 : '%') != '%') {
            AFInAppEventType(context);
            map.containsKey("af_deeplink");
            throw null;
        }
        AFInAppEventType(context);
        if ((!map.containsKey("af_deeplink") ? Typography.dollar : 'D') != 'D') {
            String AFKeystoreWrapper2 = AFKeystoreWrapper(uri.toString());
            AFb1uSDK init = AFInAppEventParameterName().init();
            if (init.values != null) {
                int i2 = onConversionDataFail + 29;
                onAttributionFailure = i2 % 128;
                int i3 = i2 % 2;
                if (init.AFInAppEventParameterName != null) {
                    int i4 = onAttributionFailure + 63;
                    onConversionDataFail = i4 % 128;
                    if (i4 % 2 == 0) {
                        AFKeystoreWrapper2.contains(init.values);
                        super.hashCode();
                        throw null;
                    }
                    if (!(AFKeystoreWrapper2.contains(init.values) ? false : true)) {
                        Uri.Builder buildUpon = Uri.parse(AFKeystoreWrapper2).buildUpon();
                        Uri.Builder buildUpon2 = Uri.EMPTY.buildUpon();
                        for (Map.Entry<String, String> entry : init.AFInAppEventParameterName.entrySet()) {
                            int i5 = onAttributionFailure + 31;
                            onConversionDataFail = i5 % 128;
                            int i6 = i5 % 2;
                            buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                            buildUpon2.appendQueryParameter(entry.getKey(), entry.getValue());
                        }
                        AFKeystoreWrapper2 = buildUpon.build().toString();
                        map.put("appended_query_params", buildUpon2.build().getEncodedQuery());
                    }
                }
            }
            map.put("af_deeplink", AFKeystoreWrapper2);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("link", uri.toString());
        AFd1iSDK aFd1iSDK = new AFd1iSDK(AFInAppEventParameterName(), UUID.randomUUID(), uri);
        if ((aFd1iSDK.getLevel() ? '[' : 'K') == '[') {
            map.put("isBrandedDomain", Boolean.TRUE);
        }
        AFa1cSDK.values(context, hashMap, uri);
        if (!aFd1iSDK.AFLogger$LogLevel()) {
            AFInAppEventParameterName().init().AFInAppEventParameterName(hashMap);
            return;
        }
        aFd1iSDK.afInfoLog = values(hashMap);
        AFd1tSDK level = AFInAppEventParameterName().getLevel();
        level.AFKeystoreWrapper.execute(new AFd1tSDK.AnonymousClass5(aFd1iSDK));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
        if ((r10.contains("access_token")) != true) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
        if (r10.contains("access_token") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004d, code lost:
        r0 = values(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
        if (r0.length() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
        r3 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0063, code lost:
        if (r0.contains("&") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0065, code lost:
        r3 = new java.util.ArrayList(java.util.Arrays.asList(r0.split("&")));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0073, code lost:
        r3.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
        r6 = new java.lang.StringBuilder();
        r3 = r3.iterator();
        r7 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure + 17;
        com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008d, code lost:
        if (r3.hasNext() == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0091, code lost:
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
        if (r7 == true) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009c, code lost:
        return r10.replace(r0, r6.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
        r7 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure + 109;
        com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r7 % 128;
        r7 = r7 % 2;
        r7 = (java.lang.String) r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b1, code lost:
        if (r7.contains("access_token") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b3, code lost:
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b5, code lost:
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b6, code lost:
        if (r8 == true) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bc, code lost:
        if (r6.length() == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00be, code lost:
        r6.append("&");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c8, code lost:
        if (r7.startsWith("?") != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ca, code lost:
        r6.append("?");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cd, code lost:
        r6.append(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d1, code lost:
        r7 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail + 111;
        com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00db, code lost:
        if ((r7 % 2) == 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00dd, code lost:
        r3.remove();
        r7 = 89 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e4, code lost:
        r3.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String AFKeystoreWrapper(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.AFKeystoreWrapper(java.lang.String):java.lang.String");
    }

    private static String values(String str) {
        int i = onAttributionFailure + 105;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        int indexOf = str.indexOf(63);
        if (indexOf == -1) {
            int i3 = onConversionDataFail;
            int i4 = i3 + 95;
            onAttributionFailure = i4 % 128;
            if ((i4 % 2 != 0 ? 'M' : '-') != '-') {
                int i5 = 16 / 0;
            }
            int i6 = i3 + 97;
            onAttributionFailure = i6 % 128;
            int i7 = i6 % 2;
            return "";
        }
        return str.substring(indexOf);
    }

    private AFd1iSDK.AFa1xSDK values(final Map<String, String> map) {
        AFd1iSDK.AFa1xSDK aFa1xSDK = new AFd1iSDK.AFa1xSDK() { // from class: com.appsflyer.internal.AFa1dSDK.3
            @Override // com.appsflyer.internal.AFd1iSDK.AFa1xSDK
            public final void AFKeystoreWrapper(String str) {
                AFa1dSDK.this.AFInAppEventParameterName().init().AFInAppEventType(str, DeepLinkResult.Error.NETWORK);
            }

            @Override // com.appsflyer.internal.AFd1iSDK.AFa1xSDK
            public final void AFKeystoreWrapper(Map<String, String> map2) {
                for (String str : map2.keySet()) {
                    map.put(str, map2.get(str));
                }
                AFa1dSDK.this.AFInAppEventParameterName().init().AFInAppEventParameterName(map);
            }
        };
        int i = onAttributionFailure + 89;
        onConversionDataFail = i % 128;
        if (i % 2 != 0) {
            return aFa1xSDK;
        }
        int i2 = 87 / 0;
        return aFa1xSDK;
    }

    public static boolean AFKeystoreWrapper(Context context) {
        int i = onConversionDataFail + 71;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        try {
        } catch (Throwable th) {
            AFLogger.afErrorLog("WARNING:  Google play services is unavailable. ", th);
        }
        if ((GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0 ? (char) 25 : 'X') != 25) {
            int i3 = onConversionDataFail + 25;
            onAttributionFailure = i3 % 128;
            int i4 = i3 % 2;
            try {
                context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
                return true;
            } catch (PackageManager.NameNotFoundException e) {
                AFLogger.afErrorLog("WARNING:  Google Play Services is unavailable. ", e);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
        if ((r5 != null) != true) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001d, code lost:
        r1 = r1 + 5;
        com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        AFInAppEventType(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
        return AFInAppEventParameterName().AFInAppEventParameterName().valueOf(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
        if ((r5 == null) != true) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String AFKeystoreWrapper(android.content.Context r5, java.lang.String r6) {
        /*
            r4 = this;
            int r0 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r0 = r0 + 83
            int r1 = r0 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r1
            int r0 = r0 % 2
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L17
            r0 = 74
            int r0 = r0 / r2
            if (r5 != 0) goto L14
            r2 = r3
        L14:
            if (r2 == r3) goto L1d
            goto L27
        L17:
            if (r5 != 0) goto L1a
            goto L1b
        L1a:
            r2 = r3
        L1b:
            if (r2 == r3) goto L27
        L1d:
            int r1 = r1 + 5
            int r5 = r1 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r5
            int r1 = r1 % 2
            r5 = 0
            return r5
        L27:
            r4.AFInAppEventType(r5)
            com.appsflyer.internal.AFc1zSDK r5 = r4.AFInAppEventParameterName()
            com.appsflyer.internal.AFb1cSDK r5 = r5.AFInAppEventParameterName()
            java.lang.String r5 = r5.valueOf(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.AFKeystoreWrapper(android.content.Context, java.lang.String):java.lang.String");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPreinstallAttribution(String str, String str2, String str3) {
        AFLogger.afDebugLog("setPreinstallAttribution API called");
        JSONObject jSONObject = new JSONObject();
        try {
            if (str != null) {
                int i = onConversionDataFail + 37;
                onAttributionFailure = i % 128;
                if (i % 2 == 0) {
                    jSONObject.put("pid", str);
                } else {
                    jSONObject.put("pid", str);
                    int i2 = 49 / 0;
                }
            }
            if (str2 != null) {
                int i3 = onAttributionFailure + 1;
                onConversionDataFail = i3 % 128;
                if ((i3 % 2 == 0 ? 'W' : Typography.dollar) != 'W') {
                    jSONObject.put("c", str2);
                } else {
                    jSONObject.put("c", str2);
                    int i4 = 65 / 0;
                }
            }
            if (str3 != null) {
                jSONObject.put("af_siteid", str3);
            }
        } catch (JSONException e) {
            AFLogger.afErrorLog(e.getMessage(), e);
        }
        if (jSONObject.has("pid")) {
            int i5 = onConversionDataFail + 95;
            onAttributionFailure = i5 % 128;
            if (i5 % 2 == 0) {
                AFKeystoreWrapper("preInstallName", jSONObject.toString());
                return;
            } else {
                AFKeystoreWrapper("preInstallName", jSONObject.toString());
                throw null;
            }
        }
        AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
    }

    private static void AFInAppEventParameterName(String str) {
        try {
            if (!(!new JSONObject(str).has("pid"))) {
                int i = onAttributionFailure + 121;
                onConversionDataFail = i % 128;
                int i2 = i % 2;
                AFKeystoreWrapper("preInstallName", str);
                return;
            }
            AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
            int i3 = onConversionDataFail + 39;
            onAttributionFailure = i3 % 128;
            int i4 = i3 % 2;
        } catch (JSONException e) {
            AFLogger.afErrorLog("Error parsing JSON for preinstall", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
        if ((r4.getPackageManager().getApplicationInfo(r4.getPackageName(), 0).flags & 1) != 0) goto L9;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isPreInstalledApp(android.content.Context r4) {
        /*
            r3 = this;
            int r0 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r0 = r0 + 37
            int r1 = r0 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r1
            int r0 = r0 % 2
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L10
            r0 = r1
            goto L11
        L10:
            r0 = r2
        L11:
            if (r0 == 0) goto L25
            android.content.pm.PackageManager r0 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            java.lang.String r4 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            android.content.pm.ApplicationInfo r4 = r0.getApplicationInfo(r4, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            int r4 = r4.flags     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            r4 = r4 | r1
            if (r4 == 0) goto L37
            goto L36
        L25:
            android.content.pm.PackageManager r0 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            java.lang.String r4 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            android.content.pm.ApplicationInfo r4 = r0.getApplicationInfo(r4, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            int r4 = r4.flags     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L42
            r4 = r4 & r1
            if (r4 == 0) goto L37
        L36:
            return r1
        L37:
            int r4 = com.appsflyer.internal.AFa1dSDK.onConversionDataFail
            int r4 = r4 + 121
            int r0 = r4 % 128
            com.appsflyer.internal.AFa1dSDK.onAttributionFailure = r0
            int r4 = r4 % 2
            goto L48
        L42:
            r4 = move-exception
            java.lang.String r0 = "Could not check if app is pre installed"
            com.appsflyer.AFLogger.afErrorLog(r0, r4)
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.isPreInstalledApp(android.content.Context):boolean");
    }

    public static String values(AFb1fSDK aFb1fSDK, String str) {
        int i = onConversionDataFail + 45;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        String valueOf2 = aFb1fSDK.valueOf("CACHED_CHANNEL", (String) null);
        if ((valueOf2 != null ? '\n' : (char) 30) == 30) {
            aFb1fSDK.values("CACHED_CHANNEL", str);
            return str;
        }
        int i3 = onAttributionFailure + 113;
        onConversionDataFail = i3 % 128;
        if (i3 % 2 != 0) {
            return valueOf2;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAttributionId(Context context) {
        try {
            String AFInAppEventParameterName2 = new AFa1eSDK(context, AFInAppEventParameterName()).AFInAppEventParameterName();
            int i = onConversionDataFail + 113;
            onAttributionFailure = i % 128;
            if ((i % 2 != 0 ? 'V' : '1') != 'V') {
                return AFInAppEventParameterName2;
            }
            throw null;
        } catch (Throwable th) {
            AFLogger.afErrorLog("Could not collect facebook attribution id. ", th);
            return null;
        }
    }

    public static synchronized SharedPreferences values(Context context) {
        SharedPreferences sharedPreferences;
        StrictMode.ThreadPolicy allowThreadDiskReads;
        synchronized (AFa1dSDK.class) {
            int i = onAttributionFailure + 31;
            onConversionDataFail = i % 128;
            int i2 = i % 2;
            if ((valueOf().onAttributionFailureNative == null ? 'c' : (char) 31) != 31) {
                int i3 = onConversionDataFail + 37;
                onAttributionFailure = i3 % 128;
                if ((i3 % 2 != 0 ? SignatureVisitor.EXTENDS : (char) 4) != 4) {
                    allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    valueOf().onAttributionFailureNative = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                } else {
                    allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    valueOf().onAttributionFailureNative = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                }
                StrictMode.setThreadPolicy(allowThreadDiskReads);
            }
            sharedPreferences = valueOf().onAttributionFailureNative;
        }
        return sharedPreferences;
    }

    public final AFb1fSDK valueOf(Context context) {
        int i = onConversionDataFail + 61;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFInAppEventType(context);
        AFb1fSDK AFKeystoreWrapper2 = AFInAppEventParameterName().AFKeystoreWrapper();
        int i3 = onConversionDataFail + 1;
        onAttributionFailure = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return AFKeystoreWrapper2;
        }
        throw null;
    }

    public final int AFInAppEventType(AFb1fSDK aFb1fSDK, boolean z) {
        int i = onAttributionFailure + 75;
        onConversionDataFail = i % 128;
        if (!(i % 2 != 0)) {
            valueOf(aFb1fSDK, "appsFlyerCount", z);
            Object obj = null;
            super.hashCode();
            throw null;
        }
        int valueOf2 = valueOf(aFb1fSDK, "appsFlyerCount", z);
        int i2 = onAttributionFailure + 41;
        onConversionDataFail = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return valueOf2;
        }
        int i3 = 71 / 0;
        return valueOf2;
    }

    private int values(AFb1fSDK aFb1fSDK, boolean z) {
        int i = onAttributionFailure + 123;
        onConversionDataFail = i % 128;
        char c = i % 2 == 0 ? (char) 6 : 'Q';
        int valueOf2 = valueOf(aFb1fSDK, "appsFlyerInAppEventCount", z);
        if (c == 6) {
            int i2 = 9 / 0;
        }
        return valueOf2;
    }

    private int valueOf(AFb1fSDK aFb1fSDK, String str, boolean z) {
        int i = onAttributionFailure + 21;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        int AFInAppEventType = aFb1fSDK.AFInAppEventType(str, 0);
        if (z) {
            int i3 = onAttributionFailure + 89;
            onConversionDataFail = i3 % 128;
            int i4 = i3 % 2;
            AFInAppEventType++;
            aFb1fSDK.valueOf(str, AFInAppEventType);
        }
        if ((AFInAppEventParameterName().afErrorLogForExcManagerOnly().afErrorLog() ? '*' : 'Z') != 'Z') {
            int i5 = onConversionDataFail + 83;
            onAttributionFailure = i5 % 128;
            if (i5 % 2 != 0) {
                AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType(String.valueOf(AFInAppEventType));
                int i6 = 92 / 0;
            } else {
                AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType(String.valueOf(AFInAppEventType));
            }
        }
        return AFInAppEventType;
    }

    private long afErrorLog(Context context) {
        AFb1fSDK valueOf2 = valueOf(context);
        long values2 = valueOf2.values("AppsFlyerTimePassedSincePrevLaunch", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        valueOf2.AFInAppEventType("AppsFlyerTimePassedSincePrevLaunch", currentTimeMillis);
        Object obj = null;
        if (values2 <= 0) {
            int i = onConversionDataFail + 5;
            onAttributionFailure = i % 128;
            if (i % 2 == 0) {
                return -1L;
            }
            super.hashCode();
            throw null;
        }
        long j = currentTimeMillis - values2;
        int i2 = onAttributionFailure;
        int i3 = i2 + 53;
        onConversionDataFail = i3 % 128;
        long j2 = i3 % 2 == 0 ? 1000 ^ j : j / 1000;
        int i4 = i2 + 11;
        onConversionDataFail = i4 % 128;
        if ((i4 % 2 == 0 ? (char) 14 : 'T') != 14) {
            return j2;
        }
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAppsFlyerUID(Context context) {
        int i = onConversionDataFail + 35;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("getAppsFlyerUID", new String[0]);
        if (!(context != null)) {
            int i3 = onAttributionFailure + 47;
            onConversionDataFail = i3 % 128;
            if (i3 % 2 != 0) {
                return null;
            }
            throw null;
        }
        AFInAppEventType(context);
        AFb1cSDK AFInAppEventParameterName2 = AFInAppEventParameterName().AFInAppEventParameterName();
        String AFInAppEventParameterName3 = AFa1aSDK.AFInAppEventParameterName(AFInAppEventParameterName2.values, AFInAppEventParameterName2.AFInAppEventType);
        int i4 = onConversionDataFail + 69;
        onAttributionFailure = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return AFInAppEventParameterName3;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(Context context, String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        AFb1wSDK afErrorLogForExcManagerOnly = AFInAppEventParameterName().afErrorLogForExcManagerOnly();
        String[] strArr = new String[6];
        strArr[0] = str;
        strArr[1] = str2;
        strArr[2] = str3;
        strArr[3] = str4;
        strArr[4] = str5;
        strArr[5] = map == null ? "" : map.toString();
        afErrorLogForExcManagerOnly.AFInAppEventType("validateAndTrackInAppPurchase", strArr);
        if (!isStopped()) {
            StringBuilder sb = new StringBuilder("Validate in app called with parameters: ");
            sb.append(str3);
            sb.append(" ");
            sb.append(str4);
            sb.append(" ");
            sb.append(str5);
            AFLogger.afInfoLog(sb.toString());
        }
        if (str == null || str4 == null || str2 == null || str5 == null || str3 == null) {
            AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = AFInAppEventParameterName;
            if (appsFlyerInAppPurchaseValidatorListener != null) {
                appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
                return;
            }
            return;
        }
        new Thread(new AFa1kSDK(context.getApplicationContext(), AFInAppEventParameterName().AFVersionDeclaration().AFInAppEventType, str, str2, str3, str4, str5, map, context instanceof Activity ? ((Activity) context).getIntent() : null)).start();
    }

    private static void AFInAppEventType(ScheduledExecutorService scheduledExecutorService, Runnable runnable, long j, TimeUnit timeUnit) {
        int i = onConversionDataFail + 107;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        try {
            scheduledExecutorService.schedule(runnable, j, timeUnit);
            int i3 = onConversionDataFail + 109;
            onAttributionFailure = i3 % 128;
            int i4 = i3 % 2;
        } catch (RejectedExecutionException e) {
            AFLogger.afErrorLog("scheduleJob failed with RejectedExecutionException Exception", e);
        } catch (Throwable th) {
            AFLogger.afErrorLog("scheduleJob failed with Exception", th);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final boolean isStopped() {
        int i = onConversionDataFail + 79;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? 'K' : 'R') != 'R') {
            AFInAppEventParameterName().AFVersionDeclaration().values();
            Object obj = null;
            super.hashCode();
            throw null;
        }
        boolean values2 = AFInAppEventParameterName().AFVersionDeclaration().values();
        int i2 = onAttributionFailure + 89;
        onConversionDataFail = i2 % 128;
        int i3 = i2 % 2;
        return values2;
    }

    @Deprecated
    public static String AFInAppEventType(HttpURLConnection httpURLConnection) {
        String obj;
        InputStreamReader inputStreamReader;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                InputStream errorStream = httpURLConnection.getErrorStream();
                boolean z = false;
                if (!(errorStream != null)) {
                    errorStream = httpURLConnection.getInputStream();
                }
                inputStreamReader = new InputStreamReader(errorStream, Charset.defaultCharset());
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (!(readLine != null ? true : true)) {
                                break;
                            }
                            int i = onAttributionFailure + 41;
                            onConversionDataFail = i % 128;
                            int i2 = i % 2;
                            sb.append((z ? 'V' : ' ') != ' ' ? '\n' : "");
                            sb.append(readLine);
                            z = true;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            try {
                                StringBuilder sb2 = new StringBuilder("Could not read connection response from: ");
                                sb2.append(httpURLConnection.getURL().toString());
                                AFLogger.afErrorLog(sb2.toString(), th);
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                int i3 = onAttributionFailure + 69;
                                onConversionDataFail = i3 % 128;
                                int i4 = i3 % 2;
                                obj = sb.toString();
                                new JSONObject(obj);
                                return obj;
                            } catch (Throwable th2) {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th3) {
                                        AFLogger.afErrorLogForExcManagerOnly("readServerResponse error", th3);
                                        throw th2;
                                    }
                                }
                                if (inputStreamReader != null) {
                                    int i5 = onConversionDataFail + 117;
                                    onAttributionFailure = i5 % 128;
                                    int i6 = i5 % 2;
                                    inputStreamReader.close();
                                }
                                throw th2;
                            }
                        }
                    }
                    bufferedReader2.close();
                    inputStreamReader.close();
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                inputStreamReader = null;
            }
        } catch (Throwable th6) {
            AFLogger.afErrorLogForExcManagerOnly("readServerResponse error", th6);
        }
        obj = sb.toString();
        try {
            new JSONObject(obj);
            return obj;
        } catch (JSONException e) {
            AFLogger.afErrorLogForExcManagerOnly("error while parsing readServerResponse", e);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("string_response", obj);
                return jSONObject.toString();
            } catch (JSONException e2) {
                AFLogger.afErrorLogForExcManagerOnly("RESPONSE_NOT_JSON error", e2);
                return new JSONObject().toString();
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setHost(String str, String str2) {
        String str3;
        if (AFb1vSDK.valueOf(str2)) {
            AFLogger.afWarnLog("hostname was empty or null - call for setHost is skipped");
            return;
        }
        int i = onConversionDataFail;
        int i2 = i + 49;
        int i3 = i2 % 128;
        onAttributionFailure = i3;
        int i4 = i2 % 2;
        if (!(str == null)) {
            int i5 = i + 27;
            onAttributionFailure = i5 % 128;
            int i6 = i5 % 2;
            str3 = str.trim();
        } else {
            int i7 = i3 + 109;
            onConversionDataFail = i7 % 128;
            int i8 = i7 % 2;
            str3 = "";
        }
        AFc1cSDK.AFInAppEventType(new AFc1dSDK(str3, str2.trim()));
        int i9 = onConversionDataFail + 33;
        onAttributionFailure = i9 % 128;
        int i10 = i9 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostName() {
        int i = onConversionDataFail + 59;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        String AFInAppEventType = AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventType();
        int i3 = onAttributionFailure + 115;
        onConversionDataFail = i3 % 128;
        if (!(i3 % 2 != 0)) {
            int i4 = 37 / 0;
        }
        return AFInAppEventType;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostPrefix() {
        int i = onAttributionFailure + 83;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        String valueOf2 = AFInAppEventParameterName().onInstallConversionDataLoadedNative().valueOf();
        int i3 = onConversionDataFail + 89;
        onAttributionFailure = i3 % 128;
        int i4 = i3 % 2;
        return valueOf2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setMinTimeBetweenSessions(int i) {
        int i2 = onConversionDataFail + 91;
        onAttributionFailure = i2 % 128;
        int i3 = i2 % 2;
        this.getLevel = TimeUnit.SECONDS.toMillis(i);
        int i4 = onConversionDataFail + 79;
        onAttributionFailure = i4 % 128;
        if ((i4 % 2 != 0 ? (char) 4 : (char) 29) != 4) {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    private AFf1jSDK[] AFLogger$LogLevel() {
        int i = onConversionDataFail + 75;
        onAttributionFailure = i % 128;
        if (!(i % 2 != 0)) {
            return AFInAppEventParameterName().AFLogger$LogLevel().AFInAppEventType();
        }
        int i2 = 5 / 0;
        return AFInAppEventParameterName().AFLogger$LogLevel().AFInAppEventType();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class AFa1vSDK implements Runnable {
        private final AFa1qSDK AFInAppEventParameterName;

        /* synthetic */ AFa1vSDK(AFa1dSDK aFa1dSDK, AFa1qSDK aFa1qSDK, byte b) {
            this(aFa1qSDK);
        }

        private AFa1vSDK(AFa1qSDK aFa1qSDK) {
            this.AFInAppEventParameterName = aFa1qSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFa1dSDK.values(AFa1dSDK.this, this.AFInAppEventParameterName);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class AFa1ySDK implements Runnable {
        private final AFa1qSDK valueOf;

        /* synthetic */ AFa1ySDK(AFa1dSDK aFa1dSDK, AFa1qSDK aFa1qSDK, byte b) {
            this(aFa1qSDK);
        }

        private AFa1ySDK(AFa1qSDK aFa1qSDK) {
            this.valueOf = aFa1qSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFd1hSDK aFd1hSDK;
            if (this.valueOf.values()) {
                AFd1hSDK aFd1hSDK2 = new AFd1hSDK(this.valueOf, AFa1dSDK.this.AFInAppEventParameterName());
                aFd1hSDK2.getLevel = AFa1dSDK.AFInAppEventType(AFa1dSDK.this);
                aFd1hSDK = aFd1hSDK2;
            } else {
                aFd1hSDK = new AFd1eSDK(this.valueOf, AFa1dSDK.this.AFInAppEventParameterName());
            }
            AFd1tSDK level = AFa1dSDK.this.AFInAppEventParameterName().getLevel();
            level.AFKeystoreWrapper.execute(new AFd1tSDK.AnonymousClass5(aFd1hSDK));
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPluginInfo(PluginInfo pluginInfo) {
        int i = onConversionDataFail + 9;
        onAttributionFailure = i % 128;
        if (i % 2 == 0) {
            Objects.requireNonNull(pluginInfo);
            AFInAppEventParameterName().onInstallConversionFailureNative().values(pluginInfo);
            int i2 = onAttributionFailure + 109;
            onConversionDataFail = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            return;
        }
        Objects.requireNonNull(pluginInfo);
        AFInAppEventParameterName().onInstallConversionFailureNative().values(pluginInfo);
        throw null;
    }

    /* loaded from: classes4.dex */
    class AFa1xSDK implements AFd1zSDK {
        @Override // com.appsflyer.internal.AFd1zSDK
        public final void AFKeystoreWrapper(AFd1uSDK<?> aFd1uSDK) {
        }

        private AFa1xSDK() {
        }

        /* synthetic */ AFa1xSDK(AFa1dSDK aFa1dSDK, byte b) {
            this();
        }

        @Override // com.appsflyer.internal.AFd1zSDK
        public final void AFInAppEventType(AFd1uSDK<?> aFd1uSDK) {
            if (aFd1uSDK instanceof AFd1hSDK) {
                AFa1dSDK.this.AFInAppEventParameterName().AFLogger().AFKeystoreWrapper(((AFd1eSDK) aFd1uSDK).afInfoLog.afErrorLog);
            }
        }

        @Override // com.appsflyer.internal.AFd1zSDK
        public final void AFInAppEventType(AFd1uSDK<?> aFd1uSDK, AFd1ySDK aFd1ySDK) {
            JSONObject AFInAppEventParameterName;
            AFb1oSDK AFKeystoreWrapper;
            if (aFd1uSDK instanceof AFd1eSDK) {
                AFd1eSDK aFd1eSDK = (AFd1eSDK) aFd1uSDK;
                boolean z = aFd1uSDK instanceof AFd1hSDK;
                if (z && valueOf()) {
                    AFd1hSDK aFd1hSDK = (AFd1hSDK) aFd1uSDK;
                    boolean z2 = true;
                    if (aFd1hSDK.AFKeystoreWrapper != AFd1ySDK.SUCCESS && aFd1hSDK.AFInAppEventParameterName != 1) {
                        z2 = false;
                    }
                    if (z2) {
                        AFe1kSDK aFe1kSDK = new AFe1kSDK(aFd1hSDK, AFa1dSDK.this.AFInAppEventParameterName().AFKeystoreWrapper());
                        AFd1tSDK level = AFa1dSDK.this.AFInAppEventParameterName().getLevel();
                        level.AFKeystoreWrapper.execute(new AFd1tSDK.AnonymousClass5(aFe1kSDK));
                    }
                }
                if (aFd1ySDK == AFd1ySDK.SUCCESS) {
                    AFa1dSDK aFa1dSDK = AFa1dSDK.this;
                    aFa1dSDK.valueOf(AFa1dSDK.values(aFa1dSDK)).values("sentSuccessfully", "true");
                    if (!(aFd1uSDK instanceof AFd1gSDK) && (AFKeystoreWrapper = new AFe1sSDK(AFa1dSDK.values(AFa1dSDK.this)).AFKeystoreWrapper()) != null && AFKeystoreWrapper.valueOf()) {
                        String str = AFKeystoreWrapper.AFKeystoreWrapper;
                        AFLogger.afDebugLog("Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                        AFe1sSDK.AFKeystoreWrapper(str);
                    }
                    ResponseNetwork responseNetwork = ((AFd1nSDK) aFd1eSDK).AFLogger;
                    if (responseNetwork != null && (AFInAppEventParameterName = AFb1tSDK.AFInAppEventParameterName((String) responseNetwork.getBody())) != null) {
                        AFa1dSDK.AFInAppEventType(AFa1dSDK.this, AFInAppEventParameterName.optBoolean("send_background", false));
                    }
                    if (z) {
                        AFa1dSDK.values(AFa1dSDK.this, System.currentTimeMillis());
                    }
                }
            } else if (!(aFd1uSDK instanceof AFe1kSDK) || aFd1ySDK == AFd1ySDK.SUCCESS) {
            } else {
                AFe1rSDK aFe1rSDK = new AFe1rSDK(AFa1dSDK.this.AFInAppEventParameterName());
                AFd1tSDK level2 = AFa1dSDK.this.AFInAppEventParameterName().getLevel();
                level2.AFKeystoreWrapper.execute(new AFd1tSDK.AnonymousClass5(aFe1rSDK));
            }
        }

        private boolean valueOf() {
            return AFa1dSDK.this.AFInAppEventType != null;
        }
    }

    public final void AFInAppEventType(Context context) {
        int i = onConversionDataFail + 25;
        onAttributionFailure = i % 128;
        if (!(i % 2 != 0)) {
            AFc1xSDK aFc1xSDK = this.onAppOpenAttribution;
            if ((context != null ? (char) 28 : (char) 18) == 28) {
                AFb1bSDK aFb1bSDK = aFc1xSDK.AFInAppEventParameterName;
                if (context != null) {
                    aFb1bSDK.AFInAppEventParameterName = context.getApplicationContext();
                    int i2 = onConversionDataFail + 91;
                    onAttributionFailure = i2 % 128;
                    int i3 = i2 % 2;
                }
            }
            int i4 = onAttributionFailure + 73;
            onConversionDataFail = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 15 / 0;
                return;
            }
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        int i = onConversionDataFail + 69;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFInAppEventType(context);
        PurchaseHandler afInfoLog = AFInAppEventParameterName().afInfoLog();
        if (afInfoLog.AFInAppEventParameterName(map, purchaseValidationCallback, "subscriptions")) {
            AFd1pSDK aFd1pSDK = new AFd1pSDK(map, purchaseValidationCallback, afInfoLog.valueOf);
            AFd1tSDK aFd1tSDK = afInfoLog.AFInAppEventParameterName;
            aFd1tSDK.AFKeystoreWrapper.execute(new AFd1tSDK.AnonymousClass5(aFd1pSDK));
        }
        int i3 = onAttributionFailure + 5;
        onConversionDataFail = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
        if (r4.AFInAppEventParameterName(r5, r6, r0) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        r0 = new com.appsflyer.internal.AFd1kSDK(r5, r6, r4.valueOf);
        r4 = r4.AFInAppEventParameterName;
        r4.AFKeystoreWrapper.execute(new com.appsflyer.internal.AFd1tSDK.AnonymousClass5(r4, r0));
        r4 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure + 3;
        com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
        if (r4.AFInAppEventParameterName(r5, r6, "purchases") != false) goto L17;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendInAppPurchaseData(android.content.Context r4, java.util.Map<java.lang.String, java.lang.Object> r5, com.appsflyer.PurchaseHandler.PurchaseValidationCallback r6) {
        /*
            r3 = this;
            int r0 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r0 = r0 + 117
            int r1 = r0 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r1
            int r0 = r0 % 2
            r1 = 27
            if (r0 != 0) goto L10
            r0 = r1
            goto L12
        L10:
            r0 = 10
        L12:
            java.lang.String r2 = "purchases"
            if (r0 == r1) goto L2c
            r3.AFInAppEventType(r4)
            com.appsflyer.internal.AFc1zSDK r4 = r3.AFInAppEventParameterName()
            com.appsflyer.PurchaseHandler r4 = r4.afInfoLog()
            java.lang.String[] r0 = new java.lang.String[]{r2}
            boolean r0 = r4.AFInAppEventParameterName(r5, r6, r0)
            if (r0 == 0) goto L60
            goto L43
        L2c:
            r3.AFInAppEventType(r4)
            com.appsflyer.internal.AFc1zSDK r4 = r3.AFInAppEventParameterName()
            com.appsflyer.PurchaseHandler r4 = r4.afInfoLog()
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 1
            r0[r1] = r2
            boolean r0 = r4.AFInAppEventParameterName(r5, r6, r0)
            if (r0 == 0) goto L60
        L43:
            com.appsflyer.internal.AFd1kSDK r0 = new com.appsflyer.internal.AFd1kSDK
            com.appsflyer.internal.AFc1zSDK r1 = r4.valueOf
            r0.<init>(r5, r6, r1)
            com.appsflyer.internal.AFd1tSDK r4 = r4.AFInAppEventParameterName
            java.util.concurrent.Executor r5 = r4.AFKeystoreWrapper
            com.appsflyer.internal.AFd1tSDK$5 r6 = new com.appsflyer.internal.AFd1tSDK$5
            r6.<init>(r0)
            r5.execute(r6)
            int r4 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r4 = r4 + 3
            int r5 = r4 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r5
            int r4 = r4 % 2
        L60:
            int r4 = com.appsflyer.internal.AFa1dSDK.onAttributionFailure
            int r4 = r4 + 33
            int r5 = r4 % 128
            com.appsflyer.internal.AFa1dSDK.onConversionDataFail = r5
            int r4 = r4 % 2
            r5 = 54
            if (r4 != 0) goto L70
            r4 = r5
            goto L72
        L70:
            r4 = 8
        L72:
            if (r4 == r5) goto L75
            return
        L75:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.sendInAppPurchaseData(android.content.Context, java.util.Map, com.appsflyer.PurchaseHandler$PurchaseValidationCallback):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener, long j) {
        int i = onAttributionFailure + 77;
        onConversionDataFail = i % 128;
        if ((i % 2 == 0 ? '6' : '_') != '6') {
            AFInAppEventParameterName().init().valueOf = deepLinkListener;
            AFInAppEventParameterName().init().afRDLog = j;
            int i2 = onConversionDataFail + 125;
            onAttributionFailure = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        AFInAppEventParameterName().init().valueOf = deepLinkListener;
        AFInAppEventParameterName().init().afRDLog = j;
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPartnerData(String str, Map<String, Object> map) {
        String concat;
        int i = onConversionDataFail + 73;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        if (this.onResponseErrorNative == null) {
            this.onResponseErrorNative = new AFb1hSDK();
        }
        AFb1hSDK aFb1hSDK = this.onResponseErrorNative;
        if (str != null) {
            if ((str.isEmpty() ? '2' : 'G') == 'G') {
                if (!(map == null)) {
                    if (map.isEmpty() ? false : true) {
                        StringBuilder sb = new StringBuilder("Setting partner data for ");
                        sb.append(str);
                        sb.append(": ");
                        sb.append(map);
                        AFLogger.afDebugLog(sb.toString());
                        int length = new JSONObject(map).toString().length();
                        if (length > 1000) {
                            AFLogger.afWarnLog("Partner data 1000 characters limit exceeded");
                            HashMap hashMap = new HashMap();
                            hashMap.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "limit exceeded: ".concat(String.valueOf(length)));
                            aFb1hSDK.AFInAppEventType.put(str, hashMap);
                            return;
                        }
                        aFb1hSDK.AFInAppEventParameterName.put(str, map);
                        aFb1hSDK.AFInAppEventType.remove(str);
                        int i3 = onConversionDataFail + 121;
                        onAttributionFailure = i3 % 128;
                        if (i3 % 2 != 0) {
                            throw null;
                        }
                        return;
                    }
                }
                if (aFb1hSDK.AFInAppEventParameterName.remove(str) != null) {
                    concat = "Cleared partner data for ".concat(String.valueOf(str));
                } else {
                    int i4 = onAttributionFailure + 97;
                    onConversionDataFail = i4 % 128;
                    int i5 = i4 % 2;
                    concat = "Partner data is missing or `null`";
                }
                AFLogger.afWarnLog(concat);
                return;
            }
        }
        AFLogger.afWarnLog("Partner ID is missing or `null`");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setImeiData(String str) {
        int i = onConversionDataFail + 119;
        onAttributionFailure = i % 128;
        if ((i % 2 != 0 ? SignatureVisitor.EXTENDS : 'S') != 'S') {
            AFb1wSDK afErrorLogForExcManagerOnly = AFInAppEventParameterName().afErrorLogForExcManagerOnly();
            String[] strArr = new String[1];
            strArr[1] = str;
            afErrorLogForExcManagerOnly.AFInAppEventType("setImeiData", strArr);
        } else {
            AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("setImeiData", str);
        }
        AFInAppEventParameterName().AFVersionDeclaration().valueOf = str;
        int i2 = onAttributionFailure + 81;
        onConversionDataFail = i2 % 128;
        if (!(i2 % 2 != 0)) {
            int i3 = 50 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setResolveDeepLinkURLs(String... strArr) {
        int i = onAttributionFailure + 71;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        AFLogger.afDebugLog(String.format("setResolveDeepLinkURLs %s", Arrays.toString(strArr)));
        AFb1uSDK init = AFInAppEventParameterName().init();
        init.afDebugLog.clear();
        init.afDebugLog.addAll(Arrays.asList(strArr));
        int i3 = onConversionDataFail + 79;
        onAttributionFailure = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOneLinkCustomDomain(String... strArr) {
        String format;
        int i = onAttributionFailure + 111;
        onConversionDataFail = i % 128;
        if (!(i % 2 != 0)) {
            Object[] objArr = new Object[0];
            objArr[1] = Arrays.toString(strArr);
            format = String.format("setOneLinkCustomDomain %s", objArr);
        } else {
            format = String.format("setOneLinkCustomDomain %s", Arrays.toString(strArr));
        }
        AFLogger.afDebugLog(format);
        AFInAppEventParameterName().init().afInfoLog = strArr;
        int i2 = onAttributionFailure + 65;
        onConversionDataFail = i2 % 128;
        if ((i2 % 2 == 0 ? (char) 14 : ':') != 14) {
            return;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map, AppsFlyerRequestListener appsFlyerRequestListener) {
        HashMap hashMap = map == null ? null : new HashMap(map);
        AFInAppEventType(context);
        AFe1aSDK aFe1aSDK = new AFe1aSDK();
        aFe1aSDK.afDebugLog = str;
        aFe1aSDK.AFInAppEventType = appsFlyerRequestListener;
        if (hashMap != null && hashMap.containsKey(AFInAppEventParameterName.TOUCH_OBJ)) {
            HashMap hashMap2 = new HashMap();
            Object obj = hashMap.get(AFInAppEventParameterName.TOUCH_OBJ);
            if (obj instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) obj;
                HashMap hashMap3 = new HashMap();
                hashMap3.put(ViewHierarchyNode.JsonKeys.X, Float.valueOf(motionEvent.getX()));
                hashMap3.put(ViewHierarchyNode.JsonKeys.Y, Float.valueOf(motionEvent.getY()));
                hashMap2.put("loc", hashMap3);
                hashMap2.put("pf", Float.valueOf(motionEvent.getPressure()));
                hashMap2.put("rad", Float.valueOf(motionEvent.getTouchMajor() / 2.0f));
            } else {
                hashMap2.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Parsing failed due to invalid input in 'af_touch_obj'.");
                AFLogger.AFInAppEventType("Parsing failed due to invalid input in 'af_touch_obj'.");
            }
            Map<String, ?> singletonMap = Collections.singletonMap("tch_data", hashMap2);
            hashMap.remove(AFInAppEventParameterName.TOUCH_OBJ);
            aFe1aSDK.AFInAppEventType(singletonMap);
        }
        aFe1aSDK.AFKeystoreWrapper = hashMap;
        AFb1wSDK afErrorLogForExcManagerOnly = AFInAppEventParameterName().afErrorLogForExcManagerOnly();
        String[] strArr = new String[2];
        strArr[0] = str;
        strArr[1] = new JSONObject(aFe1aSDK.AFKeystoreWrapper == null ? new HashMap() : aFe1aSDK.AFKeystoreWrapper).toString();
        afErrorLogForExcManagerOnly.AFInAppEventType("logEvent", strArr);
        if (str == null) {
            AFInAppEventType(context, AFe1nSDK.logEvent);
        }
        values(aFe1aSDK, context instanceof Activity ? (Activity) context : null);
    }

    private void AFInAppEventType(AFa1qSDK aFa1qSDK, Activity activity) {
        int i = onConversionDataFail + 75;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        AFf1tSDK onResponseNative = AFInAppEventParameterName().onResponseNative();
        aFa1qSDK.values = onResponseNative.AFInAppEventType(activity);
        aFa1qSDK.afRDLog = onResponseNative.valueOf(activity);
        int i3 = onConversionDataFail + 35;
        onAttributionFailure = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 18 / 0;
        }
    }

    private void AFInAppEventType(AFa1qSDK aFa1qSDK) {
        boolean z;
        if ((aFa1qSDK.afDebugLog == null ? '2' : '6') != '6') {
            int i = onAttributionFailure + 97;
            onConversionDataFail = i % 128;
            int i2 = i % 2;
            z = true;
        } else {
            z = false;
        }
        if (AFKeystoreWrapper()) {
            int i3 = onConversionDataFail + 71;
            onAttributionFailure = i3 % 128;
            int i4 = i3 % 2;
            AFLogger.afInfoLog("CustomerUserId not set, reporting is disabled", true);
            return;
        }
        if ((z ? '8' : (char) 16) == '8') {
            int i5 = onConversionDataFail + 125;
            onAttributionFailure = i5 % 128;
            int i6 = i5 % 2;
            if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.LAUNCH_PROTECT_ENABLED, true)) {
                if ((afInfoLog() ? (char) 21 : '0') != '0') {
                    int i7 = onConversionDataFail + 77;
                    onAttributionFailure = i7 % 128;
                    int i8 = i7 % 2;
                    AppsFlyerRequestListener appsFlyerRequestListener = aFa1qSDK.AFInAppEventType;
                    if (appsFlyerRequestListener != null) {
                        appsFlyerRequestListener.onError(10, "Event timeout. Check 'minTimeBetweenSessions' param");
                        return;
                    }
                    return;
                }
            } else {
                AFLogger.afInfoLog("Allowing multiple launches within a 5 second time window.");
            }
            this.AFLogger = System.currentTimeMillis();
        }
        AFInAppEventType(AFInAppEventParameterName().values(), new AFa1vSDK(this, aFa1qSDK, (byte) 0), 0L, TimeUnit.MILLISECONDS);
    }

    private void afErrorLogForExcManagerOnly() {
        int i = onAttributionFailure + 61;
        onConversionDataFail = i % 128;
        int i2 = i % 2;
        if (AFd1mSDK.afRDLog()) {
            return;
        }
        AFc1zSDK AFInAppEventParameterName2 = AFInAppEventParameterName();
        AFd1tSDK level = AFInAppEventParameterName2.getLevel();
        level.AFKeystoreWrapper.execute(new AFd1tSDK.AnonymousClass5(new AFd1mSDK(AFInAppEventParameterName2)));
        int i3 = onConversionDataFail + 105;
        onAttributionFailure = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setLogLevel(AFLogger.LogLevel logLevel) {
        int i = onConversionDataFail + 87;
        onAttributionFailure = i % 128;
        int i2 = i % 2;
        boolean z = false;
        if (!(logLevel.getLevel() <= AFLogger.LogLevel.NONE.getLevel())) {
            int i3 = onConversionDataFail + 89;
            onAttributionFailure = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        }
        AFInAppEventParameterName().afErrorLogForExcManagerOnly().AFInAppEventType("log", String.valueOf(z));
        AppsFlyerProperties.getInstance().set("logLevel", logLevel.getLevel());
        int i5 = onAttributionFailure + 9;
        onConversionDataFail = i5 % 128;
        int i6 = i5 % 2;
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
            char[] r8 = com.appsflyer.internal.AFa1dSDK.onResponse     // Catch: java.lang.Throwable -> La2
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
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1dSDK.AFInAppEventParameterName(java.lang.String, boolean, int[], java.lang.Object[]):void");
    }
}
