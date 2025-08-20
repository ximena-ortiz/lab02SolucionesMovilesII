package com.appsflyer.internal;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFe1wSDK;
import com.google.firebase.messaging.Constants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class AFe1xSDK {
    Map<String, Object> AFInAppEventParameterName;
    public volatile String AFInAppEventType;
    public final AFb1bSDK AFKeystoreWrapper;
    private final AFe1wSDK afRDLog;
    public volatile String valueOf;
    private boolean afInfoLog = false;
    public volatile boolean values = false;

    public AFe1xSDK(AFb1bSDK aFb1bSDK, AFe1wSDK aFe1wSDK) {
        this.AFKeystoreWrapper = aFb1bSDK;
        this.afRDLog = aFe1wSDK;
    }

    public final boolean values() {
        return this.values;
    }

    public final String AFInAppEventType(AFb1fSDK aFb1fSDK) {
        String str;
        boolean z = AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI, false);
        String valueOf = aFb1fSDK.valueOf("imeiCached", (String) null);
        if (!z || !AFb1vSDK.AFInAppEventParameterName(this.valueOf)) {
            if (this.valueOf != null) {
                str = this.valueOf;
            }
            str = null;
        } else {
            Context context = this.AFKeystoreWrapper.AFInAppEventParameterName;
            if (context != null && AFInAppEventParameterName(context)) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    str = (String) telephonyManager.getClass().getMethod("getDeviceId", new Class[0]).invoke(telephonyManager, new Object[0]);
                } catch (InvocationTargetException e) {
                    if (valueOf != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(String.valueOf(valueOf)));
                    } else {
                        valueOf = null;
                    }
                    StringBuilder sb = new StringBuilder("WARNING: Can't collect IMEI because of missing permissions: ");
                    sb.append(e.getMessage());
                    AFLogger.afErrorLog(sb.toString(), e);
                } catch (Exception e2) {
                    if (valueOf != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(String.valueOf(valueOf)));
                    } else {
                        valueOf = null;
                    }
                    StringBuilder sb2 = new StringBuilder("WARNING: Can't collect IMEI: other reason: ");
                    sb2.append(e2.getMessage());
                    AFLogger.afErrorLog(sb2.toString(), e2);
                }
                if (str == null) {
                    if (valueOf != null) {
                        AFLogger.afDebugLog("use cached IMEI: ".concat(String.valueOf(valueOf)));
                    } else {
                        valueOf = null;
                    }
                    str = valueOf;
                }
            }
            str = null;
        }
        if (!AFb1vSDK.AFInAppEventParameterName(str)) {
            aFb1fSDK.values("imeiCached", str);
            return str;
        }
        AFLogger.afInfoLog("IMEI was not collected.");
        return null;
    }

    public final Map<String, Object> AFKeystoreWrapper() {
        HashMap hashMap = new HashMap();
        if (valueOf()) {
            hashMap.put("lvl", this.AFInAppEventParameterName);
        } else if (this.afInfoLog) {
            HashMap hashMap2 = new HashMap();
            this.AFInAppEventParameterName = hashMap2;
            hashMap2.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "operation timed out.");
            hashMap.put("lvl", this.AFInAppEventParameterName);
        }
        return hashMap;
    }

    private boolean valueOf() {
        Map<String, Object> map = this.AFInAppEventParameterName;
        return (map == null || map.isEmpty()) ? false : true;
    }

    public final boolean AFInAppEventType() {
        return this.afInfoLog && !valueOf();
    }

    public final boolean AFInAppEventParameterName() {
        try {
            Class.forName("com.appsflyer.lvl.AppsFlyerLVL");
            final long currentTimeMillis = System.currentTimeMillis();
            final AFe1wSDK aFe1wSDK = this.afRDLog;
            Context context = this.AFKeystoreWrapper.AFInAppEventParameterName;
            final AFe1wSDK.AFa1zSDK aFa1zSDK = new AFe1wSDK.AFa1zSDK() { // from class: com.appsflyer.internal.AFe1xSDK.4
                @Override // com.appsflyer.internal.AFe1wSDK.AFa1zSDK
                public final void AFInAppEventType(String str, String str2) {
                    AFe1xSDK.this.AFInAppEventParameterName = new ConcurrentHashMap();
                    AFe1xSDK.this.AFInAppEventParameterName.put("signedData", str);
                    AFe1xSDK.this.AFInAppEventParameterName.put("signature", str2);
                    AFe1xSDK.this.AFInAppEventParameterName.put("ttr", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
                }

                @Override // com.appsflyer.internal.AFe1wSDK.AFa1zSDK
                public final void valueOf(String str, Exception exc) {
                    AFe1xSDK.this.AFInAppEventParameterName = new ConcurrentHashMap();
                    String message = exc.getMessage();
                    if (message == null) {
                        message = "unknown";
                    }
                    AFe1xSDK.this.AFInAppEventParameterName.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, message);
                    AFLogger.afErrorLog(str, exc, true, true, false);
                }
            };
            try {
                try {
                    Class<?> cls = Class.forName("com.appsflyer.lvl.AppsFlyerLVL");
                    Class<?> cls2 = Class.forName("com.appsflyer.lvl.AppsFlyerLVL$resultListener");
                    cls.getMethod("checkLicense", Long.TYPE, Context.class, cls2).invoke(null, Long.valueOf(currentTimeMillis), context, Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: com.appsflyer.internal.AFe1wSDK.3
                        @Override // java.lang.reflect.InvocationHandler
                        public final Object invoke(Object obj, Method method, Object[] objArr) {
                            if (method.getName().equals("onLvlResult")) {
                                Object obj2 = objArr[0];
                                String str = obj2 != null ? (String) obj2 : null;
                                Object obj3 = objArr[1];
                                String str2 = obj3 != null ? (String) obj3 : null;
                                AFa1zSDK aFa1zSDK2 = aFa1zSDK;
                                if (aFa1zSDK2 == null) {
                                    AFLogger.afDebugLog("onLvlResult invocation succeeded, but listener is null");
                                } else if (str != null && str2 != null) {
                                    aFa1zSDK2.AFInAppEventType(str, str2);
                                } else if (str2 == null) {
                                    aFa1zSDK2.valueOf("onLvlResult with error", new Exception("AFLVL Invalid signature"));
                                } else {
                                    aFa1zSDK2.valueOf("onLvlResult with error", new Exception("AFLVL Invalid signedData"));
                                }
                            } else if (method.getName().equals("onLvlFailure")) {
                                AFa1zSDK aFa1zSDK3 = aFa1zSDK;
                                if (aFa1zSDK3 != null) {
                                    Object obj4 = objArr[0];
                                    if (obj4 != null) {
                                        aFa1zSDK3.valueOf("onLvlFailure with exception", (Exception) obj4);
                                    } else {
                                        aFa1zSDK3.valueOf("onLvlFailure", new Exception("unknown"));
                                    }
                                } else {
                                    AFLogger.afDebugLog("onLvlFailure: listener is null");
                                }
                            } else {
                                AFa1zSDK aFa1zSDK4 = aFa1zSDK;
                                if (aFa1zSDK4 != null) {
                                    aFa1zSDK4.valueOf("lvlInvocation failed", new Exception("com.appsflyer.lvl.AppsFlyerLVL$resultListener invocation failed"));
                                }
                            }
                            return null;
                        }
                    }));
                } catch (IllegalAccessException e) {
                    aFa1zSDK.valueOf(e.getClass().getSimpleName(), e);
                } catch (InvocationTargetException e2) {
                    aFa1zSDK.valueOf(e2.getClass().getSimpleName(), e2);
                }
            } catch (ClassNotFoundException e3) {
                aFa1zSDK.valueOf(e3.getClass().getSimpleName(), e3);
            } catch (NoSuchMethodException e4) {
                aFa1zSDK.valueOf(e4.getClass().getSimpleName(), e4);
            }
            this.afInfoLog = true;
        } catch (ClassNotFoundException unused) {
            this.afInfoLog = false;
        }
        return this.afInfoLog;
    }

    private static boolean AFInAppEventParameterName(Context context) {
        if (!(AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false) || AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false))) {
            AFa1dSDK.valueOf();
            if (AFa1dSDK.AFKeystoreWrapper(context)) {
                return false;
            }
        }
        return true;
    }
}
