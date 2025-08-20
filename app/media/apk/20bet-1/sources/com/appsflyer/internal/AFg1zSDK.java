package com.appsflyer.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\u0018\u0000 \u00012\u00020\u0011:\u0001\u0001B\u001b\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\t\u001a\u00020\f*\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\t\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/appsflyer/internal/AFg1zSDK;", "AFa1vSDK", "Lcom/appsflyer/internal/AFg1wSDK;", "values", "Lcom/appsflyer/internal/AFg1wSDK;", "AFKeystoreWrapper", "Lcom/appsflyer/internal/AFc1zSDK;", "AFInAppEventParameterName", "Lcom/appsflyer/internal/AFc1zSDK;", "valueOf", "", "p0", "", "(Ljava/lang/String;Z)Ljava/lang/String;", "p1", "<init>", "(Lcom/appsflyer/internal/AFc1zSDK;Lcom/appsflyer/internal/AFg1wSDK;)V", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AFg1zSDK {
    public static final String AFInAppEventType;
    public static final String AFKeystoreWrapper;
    public static final String AFLogger;
    public static String AFLogger$LogLevel;
    public static String AFVersionDeclaration;
    public static final AFa1vSDK AFa1vSDK = new AFa1vSDK(null);
    public static final String afDebugLog;
    public static String afErrorLog;
    private static final String afErrorLogForExcManagerOnly;
    public static String afInfoLog;
    public static final String afRDLog;
    public static String afWarnLog;
    public static String getLevel;
    public static final String valueOf;
    public final AFc1zSDK AFInAppEventParameterName;
    public final AFg1wSDK values;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AFg1zSDK(AFc1zSDK aFc1zSDK) {
        this(aFc1zSDK, null, 2, null);
        Intrinsics.checkNotNullParameter(aFc1zSDK, "");
    }

    private AFg1zSDK(AFc1zSDK aFc1zSDK, AFg1wSDK aFg1wSDK) {
        Intrinsics.checkNotNullParameter(aFc1zSDK, "");
        Intrinsics.checkNotNullParameter(aFg1wSDK, "");
        this.AFInAppEventParameterName = aFc1zSDK;
        this.values = aFg1wSDK;
    }

    public /* synthetic */ AFg1zSDK(AFc1zSDK aFc1zSDK, AFf1aSDK aFf1aSDK, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFc1zSDK, (i & 2) != 0 ? new AFf1aSDK() : aFf1aSDK);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\b\u0086\u0003\u0018\u00002\u00020\u0014B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0006\u001a\u00020\u00018\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0003R\u0014\u0010\b\u001a\u00020\u00018\u0006X\u0087D¢\u0006\u0006\n\u0004\b\b\u0010\u0003R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0003R\u0014\u0010\f\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0003R\u0014\u0010\t\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0003R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0003R\u0014\u0010\u0010\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0003R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0003R\u0014\u0010\r\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0003R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0003"}, d2 = {"Lcom/appsflyer/internal/AFg1zSDK$AFa1vSDK;", "", "afErrorLogForExcManagerOnly", "Ljava/lang/String;", "values", "AFInAppEventType", "AFInAppEventParameterName", "afWarnLog", "AFKeystoreWrapper", "afInfoLog", "valueOf", "AFLogger", "afRDLog", "AFLogger$LogLevel", "getLevel", "afDebugLog", "afErrorLog", "AFVersionDeclaration", "<init>", "()V", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class AFa1vSDK {
        public /* synthetic */ AFa1vSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AFa1vSDK() {
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(AFa1dSDK.AFKeystoreWrapper);
        sb.append("/androidevent?app_id=");
        String obj = sb.toString();
        afErrorLogForExcManagerOnly = obj;
        StringBuilder sb2 = new StringBuilder("https://%sattr.%s/api/v");
        sb2.append(obj);
        valueOf = sb2.toString();
        AFKeystoreWrapper = "https://%sadrevenue.%s/api/v2/generic/v6.12.1/android?app_id=";
        AFInAppEventType = "https://%sadrevenue.%s/api/v2/log/AdImpression/v6.12.1/android?app_id=";
        StringBuilder sb3 = new StringBuilder("https://%sconversions.%s/api/v");
        sb3.append(obj);
        AFLogger = sb3.toString();
        StringBuilder sb4 = new StringBuilder("https://%slaunches.%s/api/v");
        sb4.append(obj);
        afDebugLog = sb4.toString();
        StringBuilder sb5 = new StringBuilder("https://%sinapps.%s/api/v");
        sb5.append(obj);
        afRDLog = sb5.toString();
    }

    public static String valueOf(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(!z ? "&buildnumber=6.12.1" : "");
        return sb.toString();
    }
}
