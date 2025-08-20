package com.appsflyer.internal;

import android.os.Build;
import android.view.View;
import com.appsflyer.AFLogger;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.internal.AFc1uSDK;
import io.sentry.protocol.Device;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Typography;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class AFc1wSDK implements AFc1vSDK {
    private static char AFLogger$LogLevel = 18427;
    private static int AFVersionDeclaration = 1;
    private static char afErrorLog = 3476;
    private static int afErrorLogForExcManagerOnly = 0;
    private static char afWarnLog = 13891;
    private static char getLevel = 44979;
    private AFc1zSDK AFInAppEventParameterName;
    private final Lazy AFInAppEventType;
    private final Lazy AFKeystoreWrapper;
    private final Lazy AFLogger;
    private final String afDebugLog;
    private final Lazy afInfoLog;
    private final Lazy afRDLog;
    private final Lazy valueOf;
    private final Lazy values;

    public AFc1wSDK(AFc1zSDK aFc1zSDK) {
        Intrinsics.checkNotNullParameter(aFc1zSDK, "");
        this.AFInAppEventParameterName = aFc1zSDK;
        this.valueOf = LazyKt.lazy(new Function0<AFc1tSDK>() { // from class: com.appsflyer.internal.AFc1wSDK.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: AFKeystoreWrapper */
            public final AFc1tSDK invoke() {
                AFc1tSDK afDebugLog = AFc1wSDK.AFKeystoreWrapper(AFc1wSDK.this).afDebugLog();
                Intrinsics.checkNotNullExpressionValue(afDebugLog, "");
                return afDebugLog;
            }
        });
        this.values = LazyKt.lazy(new Function0<AFb1cSDK>() { // from class: com.appsflyer.internal.AFc1wSDK.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: valueOf */
            public final AFb1cSDK invoke() {
                AFb1cSDK AFInAppEventParameterName = AFc1wSDK.AFKeystoreWrapper(AFc1wSDK.this).AFInAppEventParameterName();
                Intrinsics.checkNotNullExpressionValue(AFInAppEventParameterName, "");
                return AFInAppEventParameterName;
            }
        });
        this.AFKeystoreWrapper = LazyKt.lazy(new Function0<AFb1fSDK>() { // from class: com.appsflyer.internal.AFc1wSDK.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: valueOf */
            public final AFb1fSDK invoke() {
                AFb1fSDK AFKeystoreWrapper = AFc1wSDK.AFKeystoreWrapper(AFc1wSDK.this).AFKeystoreWrapper();
                Intrinsics.checkNotNullExpressionValue(AFKeystoreWrapper, "");
                return AFKeystoreWrapper;
            }
        });
        this.AFInAppEventType = LazyKt.lazy(new Function0<AFe1xSDK>() { // from class: com.appsflyer.internal.AFc1wSDK.10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: AFInAppEventParameterName */
            public final AFe1xSDK invoke() {
                AFe1xSDK AFVersionDeclaration2 = AFc1wSDK.AFKeystoreWrapper(AFc1wSDK.this).AFVersionDeclaration();
                Intrinsics.checkNotNullExpressionValue(AFVersionDeclaration2, "");
                return AFVersionDeclaration2;
            }
        });
        this.afRDLog = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.appsflyer.internal.AFc1wSDK.5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: valueOf */
            public final ExecutorService invoke() {
                ExecutorService valueOf = AFc1wSDK.AFKeystoreWrapper(AFc1wSDK.this).valueOf();
                Intrinsics.checkNotNullExpressionValue(valueOf, "");
                return valueOf;
            }
        });
        this.afDebugLog = "6.12.1";
        this.AFLogger = LazyKt.lazy(new Function0<AFa1cSDK>() { // from class: com.appsflyer.internal.AFc1wSDK.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: AFInAppEventType */
            public final AFa1cSDK invoke() {
                AFb1bSDK onAppOpenAttributionNative = AFc1wSDK.AFKeystoreWrapper(AFc1wSDK.this).onAppOpenAttributionNative();
                Intrinsics.checkNotNullExpressionValue(onAppOpenAttributionNative, "");
                return new AFa1cSDK(onAppOpenAttributionNative);
            }
        });
        this.afInfoLog = LazyKt.lazy(new Function0<CreateOneLinkHttpTask>() { // from class: com.appsflyer.internal.AFc1wSDK.6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: values */
            public final CreateOneLinkHttpTask invoke() {
                return new CreateOneLinkHttpTask(AFc1wSDK.this.valueOf());
            }
        });
    }

    public static final /* synthetic */ AFc1zSDK AFKeystoreWrapper(AFc1wSDK aFc1wSDK) {
        int i = AFVersionDeclaration + 79;
        int i2 = i % 128;
        afErrorLogForExcManagerOnly = i2;
        char c = i % 2 != 0 ? '2' : (char) 7;
        AFc1zSDK aFc1zSDK = aFc1wSDK.AFInAppEventParameterName;
        if (c != 7) {
            int i3 = 29 / 0;
        }
        int i4 = i2 + 113;
        AFVersionDeclaration = i4 % 128;
        int i5 = i4 % 2;
        return aFc1zSDK;
    }

    private final AFc1tSDK AFInAppEventParameterName() {
        int i = AFVersionDeclaration + 93;
        afErrorLogForExcManagerOnly = i % 128;
        int i2 = i % 2;
        AFc1tSDK aFc1tSDK = (AFc1tSDK) this.valueOf.getValue();
        int i3 = AFVersionDeclaration + 91;
        afErrorLogForExcManagerOnly = i3 % 128;
        int i4 = i3 % 2;
        return aFc1tSDK;
    }

    private final AFb1cSDK afErrorLog() {
        int i = AFVersionDeclaration + 103;
        afErrorLogForExcManagerOnly = i % 128;
        int i2 = i % 2;
        AFb1cSDK aFb1cSDK = (AFb1cSDK) this.values.getValue();
        int i3 = AFVersionDeclaration + 91;
        afErrorLogForExcManagerOnly = i3 % 128;
        if ((i3 % 2 != 0 ? '\n' : 'R') != 'R') {
            int i4 = 2 / 0;
        }
        return aFb1cSDK;
    }

    private final AFb1fSDK AFLogger() {
        int i = afErrorLogForExcManagerOnly + 79;
        AFVersionDeclaration = i % 128;
        if ((i % 2 == 0 ? (char) 28 : (char) 21) != 28) {
            return (AFb1fSDK) this.AFKeystoreWrapper.getValue();
        }
        int i2 = 76 / 0;
        return (AFb1fSDK) this.AFKeystoreWrapper.getValue();
    }

    private final AFe1xSDK afInfoLog() {
        int i = AFVersionDeclaration + 73;
        afErrorLogForExcManagerOnly = i % 128;
        if ((i % 2 != 0 ? ']' : 'F') != ']') {
            return (AFe1xSDK) this.AFInAppEventType.getValue();
        }
        int i2 = 96 / 0;
        return (AFe1xSDK) this.AFInAppEventType.getValue();
    }

    private final ExecutorService afRDLog() {
        int i = AFVersionDeclaration + 39;
        afErrorLogForExcManagerOnly = i % 128;
        if ((i % 2 != 0 ? 'P' : '%') == 'P') {
            ExecutorService executorService = (ExecutorService) this.afRDLog.getValue();
            Object obj = null;
            super.hashCode();
            throw null;
        }
        ExecutorService executorService2 = (ExecutorService) this.afRDLog.getValue();
        int i2 = afErrorLogForExcManagerOnly + 101;
        AFVersionDeclaration = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return executorService2;
        }
        int i3 = 28 / 0;
        return executorService2;
    }

    private String afDebugLog() {
        int i = afErrorLogForExcManagerOnly + 17;
        int i2 = i % 128;
        AFVersionDeclaration = i2;
        int i3 = i % 2;
        String str = this.afDebugLog;
        int i4 = i2 + 65;
        afErrorLogForExcManagerOnly = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AFc1ySDK valueOf() {
        int i = AFVersionDeclaration + 103;
        afErrorLogForExcManagerOnly = i % 128;
        if ((i % 2 != 0 ? 'b' : 'P') != 'P') {
            AFc1ySDK aFc1ySDK = (AFc1ySDK) this.AFLogger.getValue();
            Object obj = null;
            super.hashCode();
            throw null;
        }
        AFc1ySDK aFc1ySDK2 = (AFc1ySDK) this.AFLogger.getValue();
        int i2 = afErrorLogForExcManagerOnly + 73;
        AFVersionDeclaration = i2 % 128;
        int i3 = i2 % 2;
        return aFc1ySDK2;
    }

    private AFc1uSDK AFLogger$LogLevel() {
        int i = afErrorLogForExcManagerOnly + 49;
        AFVersionDeclaration = i % 128;
        if ((i % 2 == 0 ? '<' : 'K') != '<') {
            return (AFc1uSDK) this.afInfoLog.getValue();
        }
        int i2 = 30 / 0;
        return (AFc1uSDK) this.afInfoLog.getValue();
    }

    @Override // com.appsflyer.internal.AFc1vSDK
    public final void values(final Throwable th, final String str) {
        int i = AFVersionDeclaration + 7;
        afErrorLogForExcManagerOnly = i % 128;
        if ((i % 2 != 0 ? '9' : (char) 30) != '9') {
            Intrinsics.checkNotNullParameter(th, "");
            Intrinsics.checkNotNullParameter(str, "");
            afRDLog().execute(new Runnable() { // from class: com.appsflyer.internal.AFc1wSDK$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AFc1wSDK.valueOf(AFc1wSDK.this, th, str);
                }
            });
            return;
        }
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        afRDLog().execute(new Runnable() { // from class: com.appsflyer.internal.AFc1wSDK$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AFc1wSDK.valueOf(AFc1wSDK.this, th, str);
            }
        });
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void valueOf(com.appsflyer.internal.AFc1wSDK r5, java.lang.Throwable r6, java.lang.String r7) {
        /*
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.appsflyer.internal.AFe1pSDK r0 = r5.afErrorLogForExcManagerOnly()
            r1 = 95
            if (r0 == 0) goto L15
            r2 = r1
            goto L16
        L15:
            r2 = 6
        L16:
            r3 = 1
            r4 = 0
            if (r2 == r1) goto L1c
        L1a:
            r0 = r4
            goto L46
        L1c:
            int r1 = com.appsflyer.internal.AFc1wSDK.afErrorLogForExcManagerOnly
            int r1 = r1 + 97
            int r2 = r1 % 128
            com.appsflyer.internal.AFc1wSDK.AFVersionDeclaration = r2
            int r1 = r1 % 2
            boolean r0 = r5.valueOf(r0)
            if (r0 != r3) goto L3b
            int r0 = com.appsflyer.internal.AFc1wSDK.AFVersionDeclaration
            int r0 = r0 + 29
            int r1 = r0 % 128
            com.appsflyer.internal.AFc1wSDK.afErrorLogForExcManagerOnly = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L39
            goto L1a
        L39:
            r0 = r3
            goto L46
        L3b:
            int r0 = com.appsflyer.internal.AFc1wSDK.afErrorLogForExcManagerOnly
            int r0 = r0 + 101
            int r1 = r0 % 128
            com.appsflyer.internal.AFc1wSDK.AFVersionDeclaration = r1
            int r0 = r0 % 2
            goto L1a
        L46:
            if (r0 == 0) goto L49
            goto L4a
        L49:
            r4 = r3
        L4a:
            if (r4 == r3) goto L53
            com.appsflyer.internal.AFc1ySDK r5 = r5.valueOf()
            r5.AFKeystoreWrapper(r6, r7)
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1wSDK.valueOf(com.appsflyer.internal.AFc1wSDK, java.lang.Throwable, java.lang.String):void");
    }

    @Override // com.appsflyer.internal.AFc1vSDK
    public final void AFInAppEventType() {
        int i = afErrorLogForExcManagerOnly + 67;
        AFVersionDeclaration = i % 128;
        if (!(i % 2 == 0)) {
            afRDLog().execute(new Runnable() { // from class: com.appsflyer.internal.AFc1wSDK$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AFc1wSDK.valueOf(AFc1wSDK.this);
                }
            });
            return;
        }
        afRDLog().execute(new Runnable() { // from class: com.appsflyer.internal.AFc1wSDK$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AFc1wSDK.valueOf(AFc1wSDK.this);
            }
        });
        int i2 = 37 / 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void valueOf(AFc1wSDK aFc1wSDK) {
        int i = afErrorLogForExcManagerOnly + 57;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(aFc1wSDK, "");
        aFc1wSDK.getLevel();
        int i3 = AFVersionDeclaration + 55;
        afErrorLogForExcManagerOnly = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        int i4 = 55 / 0;
    }

    @Override // com.appsflyer.internal.AFc1vSDK
    public final void AFKeystoreWrapper() {
        int i = AFVersionDeclaration + 5;
        afErrorLogForExcManagerOnly = i % 128;
        int i2 = i % 2;
        afRDLog().execute(new Runnable() { // from class: com.appsflyer.internal.AFc1wSDK$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AFc1wSDK.AFInAppEventParameterName(AFc1wSDK.this);
            }
        });
        int i3 = AFVersionDeclaration + 29;
        afErrorLogForExcManagerOnly = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        int i4 = 14 / 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFInAppEventParameterName(AFc1wSDK aFc1wSDK) {
        int i = AFVersionDeclaration + 71;
        afErrorLogForExcManagerOnly = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(aFc1wSDK, "");
        aFc1wSDK.afWarnLog();
        int i3 = afErrorLogForExcManagerOnly + 89;
        AFVersionDeclaration = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // com.appsflyer.internal.AFc1vSDK
    public final void values() {
        int i = afErrorLogForExcManagerOnly + 1;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
        afRDLog().execute(new Runnable() { // from class: com.appsflyer.internal.AFc1wSDK$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AFc1wSDK.values(AFc1wSDK.this);
            }
        });
        int i3 = afErrorLogForExcManagerOnly + 31;
        AFVersionDeclaration = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void values(AFc1wSDK aFc1wSDK) {
        int i = afErrorLogForExcManagerOnly + 3;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
        Intrinsics.checkNotNullParameter(aFc1wSDK, "");
        aFc1wSDK.AFVersionDeclaration();
        int i3 = afErrorLogForExcManagerOnly + 15;
        AFVersionDeclaration = i3 % 128;
        if ((i3 % 2 == 0 ? 'c' : 'M') != 'M') {
            throw null;
        }
    }

    private final synchronized void getLevel() {
        String str;
        AFe1pSDK afErrorLogForExcManagerOnly2 = afErrorLogForExcManagerOnly();
        long j = afErrorLogForExcManagerOnly2 != null ? afErrorLogForExcManagerOnly2.valueOf : -1L;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        try {
            AFe1pSDK afErrorLogForExcManagerOnly3 = afErrorLogForExcManagerOnly();
            if (afErrorLogForExcManagerOnly3 != null) {
                str = afErrorLogForExcManagerOnly3.AFInAppEventType;
            } else {
                int i = afErrorLogForExcManagerOnly + 95;
                AFVersionDeclaration = i % 128;
                int i2 = i % 2;
                str = null;
            }
            if (str == null) {
                str = "";
            }
        } catch (NullPointerException unused) {
            str = "NOT_DETECTED";
        }
        if (j >= currentTimeMillis) {
            if ((AFc1uSDK.AFa1wSDK.valueOf(str) != -1 ? '_' : 'b') == '_') {
                int i3 = AFVersionDeclaration + 13;
                afErrorLogForExcManagerOnly = i3 % 128;
                int i4 = i3 % 2;
                if (AFc1uSDK.AFa1wSDK.valueOf(str) <= AFc1uSDK.AFa1wSDK.valueOf(afDebugLog())) {
                    valueOf().AFInAppEventParameterName(afDebugLog());
                    return;
                }
            }
            AFLogger().AFInAppEventType("af_send_exc_to_server_window");
            valueOf().AFKeystoreWrapper();
            return;
        }
        int i5 = AFVersionDeclaration + 71;
        afErrorLogForExcManagerOnly = i5 % 128;
        if (i5 % 2 == 0) {
            Intrinsics.checkNotNullParameter("TTL is already passed", "");
            AFLogger.afRDLog("[Exception Manager]: ".concat("TTL is already passed"));
            AFLogger().AFInAppEventType("af_send_exc_to_server_window");
            valueOf().AFKeystoreWrapper();
            return;
        }
        Intrinsics.checkNotNullParameter("TTL is already passed", "");
        AFLogger.afRDLog("[Exception Manager]: ".concat("TTL is already passed"));
        AFLogger().AFInAppEventType("af_send_exc_to_server_window");
        valueOf().AFKeystoreWrapper();
        int i6 = 83 / 0;
    }

    private final void afWarnLog() {
        String str;
        int i = AFVersionDeclaration + 35;
        afErrorLogForExcManagerOnly = i % 128;
        if ((i % 2 != 0 ? 'Y' : '\r') == 'Y') {
            afErrorLogForExcManagerOnly();
            throw null;
        }
        AFe1pSDK afErrorLogForExcManagerOnly2 = afErrorLogForExcManagerOnly();
        if (afErrorLogForExcManagerOnly2 != null) {
            if ((AFInAppEventType(afErrorLogForExcManagerOnly2) ? (char) 26 : '4') != '4') {
                int i2 = AFVersionDeclaration + 7;
                afErrorLogForExcManagerOnly = i2 % 128;
                if (i2 % 2 != 0) {
                    str = afInfoLog().AFInAppEventType;
                    int i3 = 46 / 0;
                    if (str == null) {
                        return;
                    }
                } else {
                    str = afInfoLog().AFInAppEventType;
                    if (str == null) {
                        return;
                    }
                }
                String jSONObject = new JSONObject(AFInAppEventType(AFInAppEventParameterName(afErrorLogForExcManagerOnly2), valueOf().values())).toString();
                Intrinsics.checkNotNullExpressionValue(jSONObject, "");
                Intrinsics.checkNotNullExpressionValue(str, "");
                AFInAppEventType(jSONObject, str);
                return;
            }
            Intrinsics.checkNotNullParameter("skipping", "");
            AFLogger.afRDLog("[Exception Manager]: ".concat("skipping"));
            int i4 = afErrorLogForExcManagerOnly + 115;
            AFVersionDeclaration = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final synchronized void AFVersionDeclaration() {
        AFe1pSDK afErrorLogForExcManagerOnly2 = afErrorLogForExcManagerOnly();
        if (afErrorLogForExcManagerOnly2 != null) {
            if ((afErrorLogForExcManagerOnly2.AFKeystoreWrapper == -1 ? '^' : Typography.dollar) == '^') {
                int i = afErrorLogForExcManagerOnly + 41;
                AFVersionDeclaration = i % 128;
                int i2 = i % 2;
                AFLogger().AFInAppEventType("af_send_exc_to_server_window");
                return;
            }
            if (AFLogger().values("af_send_exc_to_server_window", -1L) == -1) {
                int i3 = afErrorLogForExcManagerOnly2.values;
                int i4 = afErrorLogForExcManagerOnly2.AFKeystoreWrapper;
                AFb1fSDK AFLogger = AFLogger();
                AFLogger.AFInAppEventType("af_send_exc_to_server_window", System.currentTimeMillis() + TimeUnit.DAYS.toMillis(i4));
                AFLogger.valueOf("af_send_exc_min", i3);
                int i5 = afErrorLogForExcManagerOnly + 61;
                AFVersionDeclaration = i5 % 128;
                int i6 = i5 % 2;
            }
        }
    }

    private final Map<String, String> AFInAppEventParameterName(AFe1pSDK aFe1pSDK) {
        Object[] objArr = new Object[1];
        AFInAppEventParameterName("섇\uf6fd굱꿜盧骑", 5 - View.MeasureSpec.getMode(0), objArr);
        AFb1cSDK afErrorLog2 = afErrorLog();
        Map<String, String> mapOf = MapsKt.mapOf(TuplesKt.to(((String) objArr[0]).intern(), Build.BRAND), TuplesKt.to(Device.JsonKeys.MODEL, Build.MODEL), TuplesKt.to("app_id", afErrorLog().values.AFInAppEventParameterName.getPackageName()), TuplesKt.to("p_ex", new AFb1xSDK().values()), TuplesKt.to("api", String.valueOf(Build.VERSION.SDK_INT)), TuplesKt.to("sdk", afDebugLog()), TuplesKt.to("uid", AFa1aSDK.AFInAppEventParameterName(afErrorLog2.values, afErrorLog2.AFInAppEventType)), TuplesKt.to("exc_config", aFe1pSDK.values()));
        int i = afErrorLogForExcManagerOnly + 115;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
        return mapOf;
    }

    private static Map<String, Object> AFInAppEventType(Map<String, ? extends Object> map, List<AFb1aSDK> list) {
        Map<String, Object> mapOf;
        int i = AFVersionDeclaration + 19;
        afErrorLogForExcManagerOnly = i % 128;
        if (i % 2 == 0) {
            mapOf = MapsKt.mapOf(TuplesKt.to("deviceInfo", map), TuplesKt.to("excs", AFc1uSDK.AFa1wSDK.valueOf(list)));
        } else {
            Pair[] pairArr = new Pair[5];
            pairArr[1] = TuplesKt.to("deviceInfo", map);
            pairArr[0] = TuplesKt.to("excs", AFc1uSDK.AFa1wSDK.valueOf(list));
            mapOf = MapsKt.mapOf(pairArr);
        }
        int i2 = AFVersionDeclaration + 21;
        afErrorLogForExcManagerOnly = i2 % 128;
        if ((i2 % 2 != 0 ? 'B' : 'Y') != 'Y') {
            int i3 = 74 / 0;
        }
        return mapOf;
    }

    private final boolean AFInAppEventType(AFe1pSDK aFe1pSDK) {
        long currentTimeMillis = System.currentTimeMillis();
        long values = AFLogger().values("af_send_exc_to_server_window", -1L);
        if (aFe1pSDK.valueOf < currentTimeMillis / 1000) {
            return false;
        }
        if (values != -1) {
            int i = AFVersionDeclaration + 53;
            afErrorLogForExcManagerOnly = i % 128;
            int i2 = i % 2;
            if (values >= currentTimeMillis) {
                int AFInAppEventType = AFLogger().AFInAppEventType("af_send_exc_min", -1);
                if (AFInAppEventType != -1) {
                    int i3 = AFVersionDeclaration + 121;
                    afErrorLogForExcManagerOnly = i3 % 128;
                    int i4 = i3 % 2;
                    if ((valueOf().AFInAppEventType() < AFInAppEventType ? '\f' : (char) 28) == 28) {
                        String str = aFe1pSDK.AFInAppEventType;
                        Intrinsics.checkNotNullExpressionValue(str, "");
                        if (AFc1uSDK.AFa1wSDK.valueOf(str) == AFc1uSDK.AFa1wSDK.valueOf(afDebugLog())) {
                            int i5 = afErrorLogForExcManagerOnly + 35;
                            AFVersionDeclaration = i5 % 128;
                            int i6 = i5 % 2;
                            return true;
                        }
                    }
                }
                return false;
            }
        }
        int i7 = afErrorLogForExcManagerOnly + 59;
        AFVersionDeclaration = i7 % 128;
        if (!(i7 % 2 == 0)) {
            return false;
        }
        Object obj = null;
        super.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
        if ((r13.valueOf >= r0 / 1000 ? 'K' : 5) != 'K') goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
        if ((r13.valueOf >= (1000 ^ r0) ? 25 : '$') != '$') goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
        r2 = com.appsflyer.internal.AFc1wSDK.afErrorLogForExcManagerOnly + 103;
        r3 = r2 % 128;
        com.appsflyer.internal.AFc1wSDK.AFVersionDeclaration = r3;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        if (r8 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
        if (r8 >= r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
        r0 = 'S';
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
        r0 = '\b';
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
        if (r0 == 'S') goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
        r13 = r13.AFInAppEventType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
        if (com.appsflyer.internal.AFc1uSDK.AFa1wSDK.valueOf(r13) != com.appsflyer.internal.AFc1uSDK.AFa1wSDK.valueOf(afDebugLog())) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
        if (r13 == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
        r3 = r3 + 101;
        com.appsflyer.internal.AFc1wSDK.afErrorLogForExcManagerOnly = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean valueOf(com.appsflyer.internal.AFe1pSDK r13) {
        /*
            r12 = this;
            int r0 = com.appsflyer.internal.AFc1wSDK.afErrorLogForExcManagerOnly
            int r0 = r0 + 79
            int r1 = r0 % 128
            com.appsflyer.internal.AFc1wSDK.AFVersionDeclaration = r1
            int r0 = r0 % 2
            r1 = 93
            if (r0 != 0) goto L10
            r0 = r1
            goto L12
        L10:
            r0 = 74
        L12:
            r2 = 1000(0x3e8, double:4.94E-321)
            java.lang.String r4 = "af_send_exc_to_server_window"
            r5 = 0
            r6 = -1
            if (r0 == r1) goto L37
            long r0 = java.lang.System.currentTimeMillis()
            com.appsflyer.internal.AFb1fSDK r8 = r12.AFLogger()
            long r8 = r8.values(r4, r6)
            long r10 = r13.valueOf
            long r2 = r0 / r2
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r3 = 75
            if (r2 < 0) goto L33
            r2 = r3
            goto L34
        L33:
            r2 = 5
        L34:
            if (r2 == r3) goto L52
            goto L91
        L37:
            long r0 = java.lang.System.currentTimeMillis()
            com.appsflyer.internal.AFb1fSDK r8 = r12.AFLogger()
            long r8 = r8.values(r4, r6)
            long r10 = r13.valueOf
            long r2 = r2 ^ r0
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r3 = 36
            if (r2 < 0) goto L4f
            r2 = 25
            goto L50
        L4f:
            r2 = r3
        L50:
            if (r2 == r3) goto L91
        L52:
            int r2 = com.appsflyer.internal.AFc1wSDK.afErrorLogForExcManagerOnly
            int r2 = r2 + 103
            int r3 = r2 % 128
            com.appsflyer.internal.AFc1wSDK.AFVersionDeclaration = r3
            int r2 = r2 % 2
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 == 0) goto L89
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r1 = 83
            if (r0 >= 0) goto L68
            r0 = r1
            goto L6a
        L68:
            r0 = 8
        L6a:
            if (r0 == r1) goto L89
            java.lang.String r13 = r13.AFInAppEventType
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r0)
            int r13 = com.appsflyer.internal.AFc1uSDK.AFa1wSDK.valueOf(r13)
            java.lang.String r0 = r12.afDebugLog()
            int r0 = com.appsflyer.internal.AFc1uSDK.AFa1wSDK.valueOf(r0)
            r1 = 1
            if (r13 != r0) goto L84
            r13 = r5
            goto L85
        L84:
            r13 = r1
        L85:
            if (r13 == 0) goto L88
            goto L91
        L88:
            return r1
        L89:
            int r3 = r3 + 101
            int r13 = r3 % 128
            com.appsflyer.internal.AFc1wSDK.afErrorLogForExcManagerOnly = r13
            int r3 = r3 % 2
        L91:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1wSDK.valueOf(com.appsflyer.internal.AFe1pSDK):boolean");
    }

    private final AFe1pSDK afErrorLogForExcManagerOnly() {
        AFe1mSDK aFe1mSDK;
        int i = afErrorLogForExcManagerOnly + 95;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            AFf1vSDK valueOf = AFInAppEventParameterName().valueOf();
            if ((valueOf != null ? (char) 26 : '\'') == '\'' || (aFe1mSDK = valueOf.AFInAppEventType) == null) {
                return null;
            }
            int i2 = AFVersionDeclaration + 59;
            afErrorLogForExcManagerOnly = i2 % 128;
            int i3 = i2 % 2;
            AFe1pSDK aFe1pSDK = aFe1mSDK.values;
            if (i3 != 0) {
                int i4 = 83 / 0;
            }
            return aFe1pSDK;
        }
        AFInAppEventParameterName().valueOf();
        throw null;
    }

    private final void AFInAppEventType(String str, String str2) {
        int i = AFVersionDeclaration + 37;
        afErrorLogForExcManagerOnly = i % 128;
        int i2 = i % 2;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        AFLogger$LogLevel().valueOf(bytes, MapsKt.mapOf(TuplesKt.to("Authorization", AFb1zSDK.AFKeystoreWrapper(str, str2))), 2000);
        int i3 = afErrorLogForExcManagerOnly + 85;
        AFVersionDeclaration = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r13 = r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void AFInAppEventParameterName(java.lang.String r13, int r14, java.lang.Object[] r15) {
        /*
            if (r13 == 0) goto L6
            char[] r13 = r13.toCharArray()
        L6:
            char[] r13 = (char[]) r13
            java.lang.Object r0 = com.appsflyer.internal.AFg1kSDK.AFKeystoreWrapper
            monitor-enter(r0)
            int r1 = r13.length     // Catch: java.lang.Throwable -> L7a
            char[] r1 = new char[r1]     // Catch: java.lang.Throwable -> L7a
            r2 = 0
            com.appsflyer.internal.AFg1kSDK.AFInAppEventType = r2     // Catch: java.lang.Throwable -> L7a
            r3 = 2
            char[] r4 = new char[r3]     // Catch: java.lang.Throwable -> L7a
        L14:
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            int r6 = r13.length     // Catch: java.lang.Throwable -> L7a
            if (r5 >= r6) goto L71
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            char r5 = r13[r5]     // Catch: java.lang.Throwable -> L7a
            r4[r2] = r5     // Catch: java.lang.Throwable -> L7a
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            r6 = 1
            int r5 = r5 + r6
            char r5 = r13[r5]     // Catch: java.lang.Throwable -> L7a
            r4[r6] = r5     // Catch: java.lang.Throwable -> L7a
            r5 = 58224(0xe370, float:8.1589E-41)
            r7 = r2
        L2b:
            r8 = 16
            if (r7 >= r8) goto L5e
            char r8 = r4[r6]     // Catch: java.lang.Throwable -> L7a
            char r9 = r4[r2]     // Catch: java.lang.Throwable -> L7a
            int r10 = r9 + r5
            int r11 = r9 << 4
            char r12 = com.appsflyer.internal.AFc1wSDK.getLevel     // Catch: java.lang.Throwable -> L7a
            int r11 = r11 + r12
            r10 = r10 ^ r11
            int r11 = r9 >>> 5
            char r12 = com.appsflyer.internal.AFc1wSDK.afWarnLog     // Catch: java.lang.Throwable -> L7a
            int r11 = r11 + r12
            r10 = r10 ^ r11
            int r8 = r8 - r10
            char r8 = (char) r8     // Catch: java.lang.Throwable -> L7a
            r4[r6] = r8     // Catch: java.lang.Throwable -> L7a
            int r10 = r8 + r5
            int r11 = r8 << 4
            char r12 = com.appsflyer.internal.AFc1wSDK.afErrorLog     // Catch: java.lang.Throwable -> L7a
            int r11 = r11 + r12
            r10 = r10 ^ r11
            int r8 = r8 >>> 5
            char r11 = com.appsflyer.internal.AFc1wSDK.AFLogger$LogLevel     // Catch: java.lang.Throwable -> L7a
            int r8 = r8 + r11
            r8 = r8 ^ r10
            int r9 = r9 - r8
            char r8 = (char) r9     // Catch: java.lang.Throwable -> L7a
            r4[r2] = r8     // Catch: java.lang.Throwable -> L7a
            r8 = 40503(0x9e37, float:5.6757E-41)
            int r5 = r5 - r8
            int r7 = r7 + 1
            goto L2b
        L5e:
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            char r7 = r4[r2]     // Catch: java.lang.Throwable -> L7a
            r1[r5] = r7     // Catch: java.lang.Throwable -> L7a
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            int r5 = r5 + r6
            char r6 = r4[r6]     // Catch: java.lang.Throwable -> L7a
            r1[r5] = r6     // Catch: java.lang.Throwable -> L7a
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            int r5 = r5 + r3
            com.appsflyer.internal.AFg1kSDK.AFInAppEventType = r5     // Catch: java.lang.Throwable -> L7a
            goto L14
        L71:
            java.lang.String r13 = new java.lang.String     // Catch: java.lang.Throwable -> L7a
            r13.<init>(r1, r2, r14)     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7a
            r15[r2] = r13
            return
        L7a:
            r13 = move-exception
            monitor-exit(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1wSDK.AFInAppEventParameterName(java.lang.String, int, java.lang.Object[]):void");
    }
}
