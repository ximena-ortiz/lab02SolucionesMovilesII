package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.AFb1eSDK;
import io.sentry.protocol.Mechanism;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.text.StringsKt;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class AFd1eSDK extends AFd1nSDK<String> {
    private static final AFd1vSDK[] onInstallConversionFailureNative = {AFd1vSDK.DLSDK, AFd1vSDK.ONELINK, AFd1vSDK.MONITORSDK, AFd1vSDK.REGISTER};
    protected final AFb1fSDK AFLogger$LogLevel;
    private final AFc1tSDK AFVersionDeclaration;
    private final AFb1cSDK afErrorLogForExcManagerOnly;
    public final AFa1qSDK afInfoLog;
    private final AFc1cSDK afWarnLog;
    private final AFb1bSDK getLevel;

    @Override // com.appsflyer.internal.AFd1nSDK
    protected boolean afRDLog() {
        return true;
    }

    public AFd1eSDK(AFa1qSDK aFa1qSDK, AFc1zSDK aFc1zSDK) {
        this(aFa1qSDK, aFc1zSDK, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFd1eSDK(AFa1qSDK aFa1qSDK, AFc1zSDK aFc1zSDK, String str) {
        super(aFa1qSDK.AFInAppEventParameterName(), new AFd1vSDK[]{AFd1vSDK.RC_CDN}, aFc1zSDK, str);
        this.afInfoLog = aFa1qSDK;
        this.afWarnLog = aFc1zSDK.onInstallConversionDataLoadedNative();
        this.AFLogger$LogLevel = aFc1zSDK.AFKeystoreWrapper();
        this.AFVersionDeclaration = aFc1zSDK.afDebugLog();
        this.getLevel = aFc1zSDK.onAppOpenAttributionNative();
        this.afErrorLogForExcManagerOnly = aFc1zSDK.AFInAppEventParameterName();
        for (AFd1vSDK aFd1vSDK : onInstallConversionFailureNative) {
            if (this.values == aFd1vSDK) {
                return;
            }
        }
        int i = this.afInfoLog.afErrorLog;
        AFd1vSDK aFd1vSDK2 = this.values;
        if (i <= 0) {
            if (aFd1vSDK2 != AFd1vSDK.CONVERSION) {
                this.AFInAppEventType.add(AFd1vSDK.CONVERSION);
                return;
            }
            return;
        }
        this.valueOf.add(AFd1vSDK.CONVERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e3  */
    @Override // com.appsflyer.internal.AFd1nSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final com.appsflyer.internal.AFc1nSDK<java.lang.String> AFKeystoreWrapper(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1eSDK.AFKeystoreWrapper(java.lang.String):com.appsflyer.internal.AFc1nSDK");
    }

    @Override // com.appsflyer.internal.AFd1nSDK
    protected final AppsFlyerRequestListener afDebugLog() {
        return this.afInfoLog.AFInAppEventType;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void values(AFa1qSDK aFa1qSDK) {
        AFc1aSDK aFc1aSDK;
        boolean z = true;
        if (aFa1qSDK.afInfoLog()) {
            aFa1qSDK.AFInAppEventType(new AFb1eSDK.AFa1xSDK(aFa1qSDK.AFInAppEventType(), ((AFd1nSDK) this).afRDLog.AFKeystoreWrapper.AFInAppEventParameterName));
            try {
                aFa1qSDK.AFInAppEventType((Map) ((Class) AFb1pSDK.values((char) (56427 - Color.green(0)), (ViewConfiguration.getTouchSlop() >> 8) + 37, 87 - (ViewConfiguration.getMaximumFlingVelocity() >> 16))).getDeclaredConstructor(Map.class, Context.class).newInstance(aFa1qSDK.AFInAppEventType(), ((AFd1nSDK) this).afRDLog.AFKeystoreWrapper.AFInAppEventParameterName));
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (aFa1qSDK.afErrorLog()) {
            aFa1qSDK.AFInAppEventType(((AFd1nSDK) this).afRDLog.AFKeystoreWrapper());
        }
        Set<AFd1vSDK> set = this.AFInAppEventType;
        boolean z2 = set.contains(AFd1vSDK.LAUNCH) || set.contains(AFd1vSDK.CONVERSION);
        if (AFLogger() && z2) {
            aFa1qSDK.valueOf(this.AFLogger$LogLevel.AFInAppEventType("appsFlyerCount", 0));
        }
        try {
            if (aFa1qSDK.AFInAppEventType().containsKey("appsflyerKey") && aFa1qSDK.afInfoLog()) {
                new AFb1zSDK();
                aFa1qSDK.AFInAppEventParameterName("af_v", AFb1zSDK.values(aFa1qSDK.AFInAppEventType()));
                new AFb1zSDK();
                aFa1qSDK.AFInAppEventParameterName("af_v2", AFb1zSDK.AFKeystoreWrapper(aFa1qSDK.AFInAppEventType()));
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLog("QUEUE: failed to update the event, is missing DevKey? Error: ".concat(String.valueOf(th2)), th2);
        }
        if (aFa1qSDK.afRDLog()) {
            Map<String, Object> AFInAppEventParameterName = AFInAppEventParameterName(aFa1qSDK);
            AFc1cSDK aFc1cSDK = this.afWarnLog;
            String AFInAppEventType = aFc1cSDK.AFInAppEventType();
            String valueOf = aFc1cSDK.valueOf();
            if (AFc1cSDK.AFInAppEventParameterName()) {
                aFc1aSDK = AFc1aSDK.DEFAULT;
            } else {
                aFc1aSDK = AFc1aSDK.API;
            }
            AFc1bSDK aFc1bSDK = new AFc1bSDK(AFInAppEventType, valueOf, aFc1aSDK);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", aFc1bSDK.AFKeystoreWrapper);
            if (aFc1bSDK.valueOf != AFc1aSDK.DEFAULT) {
                jSONObject.put("method", aFc1bSDK.valueOf.AFInAppEventParameterName);
            }
            String str = aFc1bSDK.AFInAppEventType;
            if (str != null && !StringsKt.isBlank(str)) {
                z = false;
            }
            if (!z) {
                jSONObject.put("prefix", aFc1bSDK.AFInAppEventType);
            }
            AFInAppEventParameterName.put("host", jSONObject);
        }
        if (this.afErrorLogForExcManagerOnly.AFInAppEventType("AF_PREINSTALL_DISABLED")) {
            AFInAppEventParameterName(aFa1qSDK).put("preinstall_disabled", Boolean.TRUE);
        }
    }

    private static Map<String, Object> AFInAppEventParameterName(AFa1qSDK aFa1qSDK) {
        Map<String, Object> map = (Map) aFa1qSDK.AFInAppEventType().get(Mechanism.JsonKeys.META);
        if (map == null) {
            HashMap hashMap = new HashMap();
            aFa1qSDK.AFInAppEventType().put(Mechanism.JsonKeys.META, hashMap);
            return hashMap;
        }
        return map;
    }
}
