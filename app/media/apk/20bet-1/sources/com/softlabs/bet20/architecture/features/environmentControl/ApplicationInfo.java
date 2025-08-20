package com.softlabs.bet20.architecture.features.environmentControl;

import com.softlabs.bet20.BuildConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ApplicationInfo.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BO\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fj\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/environmentControl/ApplicationInfo;", "", "typeName", "", "appName", "apkName", "amplitudeToken", "resultUrl", "schemeOfApp", "supportChatType", "Lcom/softlabs/bet20/architecture/features/environmentControl/SupportChatType;", "appsFlyerToken", "appsFlyerAppId", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/environmentControl/SupportChatType;Ljava/lang/String;Ljava/lang/String;)V", "getAmplitudeToken", "()Ljava/lang/String;", "getApkName", "getAppName", "getAppsFlyerAppId", "getAppsFlyerToken", "getResultUrl", "getSchemeOfApp", "getSupportChatType", "()Lcom/softlabs/bet20/architecture/features/environmentControl/SupportChatType;", "getTypeName", "STAGING", "PRODUCTION", "UNDEFINED", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ApplicationInfo {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ApplicationInfo[] $VALUES;
    public static final ApplicationInfo PRODUCTION;
    public static final ApplicationInfo STAGING;
    public static final ApplicationInfo UNDEFINED;
    private final String amplitudeToken;
    private final String apkName;
    private final String appName;
    private final String appsFlyerAppId;
    private final String appsFlyerToken;
    private final String resultUrl;
    private final String schemeOfApp;
    private final SupportChatType supportChatType;
    private final String typeName;

    private static final /* synthetic */ ApplicationInfo[] $values() {
        return new ApplicationInfo[]{STAGING, PRODUCTION, UNDEFINED};
    }

    public static EnumEntries<ApplicationInfo> getEntries() {
        return $ENTRIES;
    }

    public static ApplicationInfo valueOf(String str) {
        return (ApplicationInfo) Enum.valueOf(ApplicationInfo.class, str);
    }

    public static ApplicationInfo[] values() {
        return (ApplicationInfo[]) $VALUES.clone();
    }

    private ApplicationInfo(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, SupportChatType supportChatType, String str8, String str9) {
        this.typeName = str2;
        this.appName = str3;
        this.apkName = str4;
        this.amplitudeToken = str5;
        this.resultUrl = str6;
        this.schemeOfApp = str7;
        this.supportChatType = supportChatType;
        this.appsFlyerToken = str8;
        this.appsFlyerAppId = str9;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getApkName() {
        return this.apkName;
    }

    public final String getAmplitudeToken() {
        return this.amplitudeToken;
    }

    public final String getResultUrl() {
        return this.resultUrl;
    }

    public final String getSchemeOfApp() {
        return this.schemeOfApp;
    }

    public final SupportChatType getSupportChatType() {
        return this.supportChatType;
    }

    public final String getAppsFlyerToken() {
        return this.appsFlyerToken;
    }

    public final String getAppsFlyerAppId() {
        return this.appsFlyerAppId;
    }

    static {
        SupportChatType supportChatType;
        SupportChatType supportChatType2;
        supportChatType = ApplicationInfoKt.getSupportChatType();
        STAGING = new ApplicationInfo("STAGING", 0, BuildConfig.TYPE_NAME_STAGING, BuildConfig.APP_NAME, BuildConfig.APK_NAME, BuildConfig.PRIVATE_TOKEN_AMPLITUDE_DEV, BuildConfig.RESULT_URL, BuildConfig.SCHEME_OF_APP, supportChatType, BuildConfig.APPS_FLYER_TOKEN, BuildConfig.APPS_FLYER_APP_ID);
        supportChatType2 = ApplicationInfoKt.getSupportChatType();
        PRODUCTION = new ApplicationInfo("PRODUCTION", 1, "20bet_production", BuildConfig.APP_NAME, BuildConfig.APK_NAME, BuildConfig.PRIVATE_TOKEN_AMPLITUDE_PROD, BuildConfig.RESULT_URL, BuildConfig.SCHEME_OF_APP, supportChatType2, BuildConfig.APPS_FLYER_TOKEN, BuildConfig.APPS_FLYER_APP_ID);
        UNDEFINED = new ApplicationInfo("UNDEFINED", 2, BuildConfig.APP_NAME_TEMP, BuildConfig.APP_NAME_TEMP, BuildConfig.APP_NAME_TEMP, "", "", "", SupportChatType.DEFAULT, "", "");
        ApplicationInfo[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
