package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFd1tSDK;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class AFb1uSDK {
    public static Intent AFInAppEventType;
    public Map<String, String> AFInAppEventParameterName;
    private final AFc1zSDK AFLogger;
    public String[] afInfoLog;
    public long afRDLog;
    public DeepLinkListener valueOf;
    public String values;
    public List<List<String>> AFKeystoreWrapper = new ArrayList();
    public final List<String> afDebugLog = new ArrayList();

    public AFb1uSDK(AFc1zSDK aFc1zSDK) {
        this.AFLogger = aFc1zSDK;
    }

    public final void valueOf(Map<String, Object> map, Intent intent, Context context) {
        AFc1xSDK aFc1xSDK = (AFc1xSDK) this.AFLogger;
        if (context != null) {
            AFb1bSDK aFb1bSDK = aFc1xSDK.AFInAppEventParameterName;
            if (context != null) {
                aFb1bSDK.AFInAppEventParameterName = context.getApplicationContext();
            }
        }
        if (!values(intent, context, map) && this.valueOf != null && this.AFLogger.AFInAppEventParameterName().AFInAppEventType.AFInAppEventType("appsFlyerCount", 0) == 0 && !this.AFLogger.AFKeystoreWrapper().AFKeystoreWrapper("ddl_sent")) {
            AFb1sSDK aFb1sSDK = new AFb1sSDK(this.AFLogger);
            AFd1tSDK level = this.AFLogger.getLevel();
            level.AFKeystoreWrapper.execute(new AFd1tSDK.AnonymousClass5(new AFd1jSDK(aFb1sSDK)));
        }
        this.AFLogger.AFKeystoreWrapper().valueOf("ddl_sent", true);
    }

    public final void AFInAppEventType(Context context, Map<String, Object> map, Uri uri) {
        AFd1lSDK aFd1lSDK = new AFd1lSDK(context, map, uri, this.afDebugLog);
        AFa1dSDK.valueOf().AFInAppEventType(context);
        AFd1tSDK level = this.AFLogger.getLevel();
        level.AFKeystoreWrapper.execute(new AFd1tSDK.AnonymousClass5(aFd1lSDK));
        AFInAppEventType = null;
    }

    private Uri AFInAppEventType(Object obj, Iterator<String> it) {
        while (obj != JSONObject.NULL) {
            if (!it.hasNext()) {
                Uri parse = Uri.parse(obj.toString());
                if (parse == null || parse.getScheme() == null || parse.getHost() == null) {
                    return null;
                }
                return parse;
            }
            try {
                obj = new JSONObject(obj.toString()).get(it.next());
            } catch (JSONException e) {
                AFLogger.afErrorLogForExcManagerOnly("recursiveSearch error", e);
                return null;
            }
        }
        return null;
    }

    public final void AFInAppEventType(String str, DeepLinkResult.Error error) {
        if (this.valueOf != null) {
            AFLogger.afDebugLog("[DDL] Error occurred: ".concat(String.valueOf(str)));
            AFInAppEventParameterName(new DeepLinkResult(null, error));
            return;
        }
        AFInAppEventType(str);
    }

    public final void AFInAppEventParameterName(Map<String, String> map) {
        DeepLinkResult deepLinkResult;
        if (this.valueOf != null) {
            try {
                try {
                    DeepLink AFInAppEventParameterName = DeepLink.AFInAppEventParameterName(map);
                    AFInAppEventParameterName.valueOf.put("is_deferred", false);
                    deepLinkResult = new DeepLinkResult(AFInAppEventParameterName, null);
                } catch (JSONException e) {
                    AFLogger.afErrorLog("[DDL] Error occurred", e, true);
                    deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
                }
                AFInAppEventParameterName(deepLinkResult);
                return;
            } catch (Throwable th) {
                AFInAppEventParameterName(new DeepLinkResult(null, null));
                throw th;
            }
        }
        AFInAppEventType(map);
    }

    public final void AFInAppEventParameterName(DeepLinkResult deepLinkResult) {
        if (this.valueOf != null) {
            StringBuilder sb = new StringBuilder("[DDL] Calling onDeepLinking with:\n");
            sb.append(deepLinkResult.toString());
            AFLogger.afDebugLog(sb.toString());
            try {
                this.valueOf.onDeepLinking(deepLinkResult);
                return;
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
                return;
            }
        }
        AFLogger.afDebugLog("[DDL] skipping, no callback registered");
    }

    private static void AFInAppEventType(Map<String, String> map) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFa1dSDK.valueOf().AFInAppEventType;
        if (appsFlyerConversionListener != null) {
            try {
                StringBuilder sb = new StringBuilder("Calling onAppOpenAttribution with:\n");
                sb.append(map.toString());
                AFLogger.afDebugLog(sb.toString());
                appsFlyerConversionListener.onAppOpenAttribution(map);
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
            }
        }
    }

    private static void AFInAppEventType(String str) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFa1dSDK.valueOf().AFInAppEventType;
        if (appsFlyerConversionListener != null) {
            try {
                AFLogger.afDebugLog("Calling onAppOpenAttributionFailure with: ".concat(String.valueOf(str)));
                appsFlyerConversionListener.onAttributionFailure(str);
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0074 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean values(android.content.Intent r9, android.content.Context r10, java.util.Map<java.lang.String, java.lang.Object> r11) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1uSDK.values(android.content.Intent, android.content.Context, java.util.Map):boolean");
    }
}
