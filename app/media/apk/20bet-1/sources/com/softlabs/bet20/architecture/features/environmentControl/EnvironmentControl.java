package com.softlabs.bet20.architecture.features.environmentControl;

import com.google.firebase.ktx.Firebase;
import com.google.firebase.remoteconfig.ktx.RemoteConfigKt;
import com.softlabs.bet20.BuildConfig;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.network.RetrofitProvider;
import com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: EnvironmentControl.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/softlabs/bet20/architecture/features/environmentControl/EnvironmentControl;", "", "()V", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EnvironmentControl {
    public static final int $stable = 0;
    public static final Companion Companion;
    public static final String PLATFORM_NETREFER_DOMAIN = "PLATFORM_NETREFER_DOMAIN";
    public static final String PLATFORM_SERVER_DOMAIN = "PLATFORM_SERVER_DOMAIN";
    private static String appsFlyerUrl;
    private static boolean available;
    private static String cashHostUrl;
    private static ApplicationInfo currentEnvironment;
    private static String mainUrl;
    private static String platformUrl;
    private static String remoteUrl;
    private static final Lazy<RetrofitProvider> retrofitProvider$delegate;
    private static final Lazy<SettingsUseCase> settingsUseCase$delegate;
    private static String socketUrl;

    /* compiled from: EnvironmentControl.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u00101\u001a\u00020\fJ\u0010\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u0004H\u0002J\u0010\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u0015H\u0002J\u0018\u00106\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004H\u0002J\b\u00109\u001a\u00020\u0015H\u0002J\u000e\u0010:\u001a\u00020;2\u0006\u00105\u001a\u00020\u0015J\u0006\u0010<\u001a\u00020;J\f\u0010=\u001a\u00020\f*\u00020\u0015H\u0002J\f\u0010>\u001a\u00020\f*\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR\u001a\u0010\u001d\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR\u001a\u0010 \u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b+\u0010,R\u001a\u0010.\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\b\"\u0004\b0\u0010\n¨\u0006?"}, d2 = {"Lcom/softlabs/bet20/architecture/features/environmentControl/EnvironmentControl$Companion;", "Lorg/koin/core/component/KoinComponent;", "()V", EnvironmentControl.PLATFORM_NETREFER_DOMAIN, "", EnvironmentControl.PLATFORM_SERVER_DOMAIN, "appsFlyerUrl", "getAppsFlyerUrl", "()Ljava/lang/String;", "setAppsFlyerUrl", "(Ljava/lang/String;)V", "available", "", "getAvailable", "()Z", "setAvailable", "(Z)V", "cashHostUrl", "getCashHostUrl", "setCashHostUrl", "currentEnvironment", "Lcom/softlabs/bet20/architecture/features/environmentControl/ApplicationInfo;", "getCurrentEnvironment", "()Lcom/softlabs/bet20/architecture/features/environmentControl/ApplicationInfo;", "setCurrentEnvironment", "(Lcom/softlabs/bet20/architecture/features/environmentControl/ApplicationInfo;)V", "mainUrl", "getMainUrl", "setMainUrl", "platformUrl", "getPlatformUrl", "setPlatformUrl", "remoteUrl", "getRemoteUrl", "setRemoteUrl", "retrofitProvider", "Lcom/softlabs/bet20/architecture/core/network/RetrofitProvider;", "getRetrofitProvider", "()Lcom/softlabs/bet20/architecture/core/network/RetrofitProvider;", "retrofitProvider$delegate", "Lkotlin/Lazy;", "settingsUseCase", "Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;", "getSettingsUseCase", "()Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;", "settingsUseCase$delegate", "socketUrl", "getSocketUrl", "setSocketUrl", "allowVersionUpdate", "getAppInfoByTypeName", "typeName", "getTypeNameByEnvironmentType", "environment", "insertUrl", "urlDev", "urlProd", "receiveSavedEnvironment", "saveEnvironment", "", "updateUrls", "isAvailable", "isStaging", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion implements KoinComponent {

        /* compiled from: EnvironmentControl.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ApplicationInfo.values().length];
                try {
                    iArr[ApplicationInfo.STAGING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ApplicationInfo.PRODUCTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ApplicationInfo.UNDEFINED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // org.koin.core.component.KoinComponent
        public Koin getKoin() {
            return KoinComponent.DefaultImpls.getKoin(this);
        }

        private final RetrofitProvider getRetrofitProvider() {
            return (RetrofitProvider) EnvironmentControl.retrofitProvider$delegate.getValue();
        }

        private final SettingsUseCase getSettingsUseCase() {
            return (SettingsUseCase) EnvironmentControl.settingsUseCase$delegate.getValue();
        }

        public final ApplicationInfo getCurrentEnvironment() {
            return EnvironmentControl.currentEnvironment;
        }

        public final void setCurrentEnvironment(ApplicationInfo applicationInfo) {
            Intrinsics.checkNotNullParameter(applicationInfo, "<set-?>");
            EnvironmentControl.currentEnvironment = applicationInfo;
        }

        public final boolean getAvailable() {
            return EnvironmentControl.available;
        }

        public final void setAvailable(boolean z) {
            EnvironmentControl.available = z;
        }

        public final String getRemoteUrl() {
            return EnvironmentControl.remoteUrl;
        }

        public final void setRemoteUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            EnvironmentControl.remoteUrl = str;
        }

        public final String getMainUrl() {
            return EnvironmentControl.mainUrl;
        }

        public final void setMainUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            EnvironmentControl.mainUrl = str;
        }

        public final String getPlatformUrl() {
            return EnvironmentControl.platformUrl;
        }

        public final void setPlatformUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            EnvironmentControl.platformUrl = str;
        }

        public final String getSocketUrl() {
            return EnvironmentControl.socketUrl;
        }

        public final void setSocketUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            EnvironmentControl.socketUrl = str;
        }

        public final String getCashHostUrl() {
            return EnvironmentControl.cashHostUrl;
        }

        public final void setCashHostUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            EnvironmentControl.cashHostUrl = str;
        }

        public final String getAppsFlyerUrl() {
            return EnvironmentControl.appsFlyerUrl;
        }

        public final void setAppsFlyerUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            EnvironmentControl.appsFlyerUrl = str;
        }

        public final boolean allowVersionUpdate() {
            return !getAvailable();
        }

        public final void updateUrls() {
            String str;
            setCurrentEnvironment(receiveSavedEnvironment());
            String string = RemoteConfigKt.getRemoteConfig(Firebase.INSTANCE).getString(EnvironmentControl.PLATFORM_SERVER_DOMAIN);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            setRemoteUrl(string);
            setMainUrl(insertUrl(BuildConfig.MAIN_URL_DEV, BuildConfig.MAIN_URL_PROD));
            setPlatformUrl(insertUrl(BuildConfig.PLATFORM_URL_DEV, BuildConfig.PLATFORM_URL_PROD));
            setSocketUrl(insertUrl(BuildConfig.SOCKET_URL_DEV, BuildConfig.SOCKET_URL_PROD));
            setCashHostUrl(insertUrl(BuildConfig.CASH_URL_HOST_DEV, BuildConfig.CASH_URL_HOST_PROD));
            String string2 = RemoteConfigKt.getRemoteConfig(Firebase.INSTANCE).getString(EnvironmentControl.PLATFORM_NETREFER_DOMAIN);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (string2.length() > 0) {
                str = GlobalKt.PROTOCOL + RemoteConfigKt.getRemoteConfig(Firebase.INSTANCE).getString(EnvironmentControl.PLATFORM_NETREFER_DOMAIN) + "/";
            } else {
                str = "https://promo.20bet.partners/";
            }
            setAppsFlyerUrl(str);
            getRetrofitProvider().start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String insertUrl(String str, String str2) {
            int i = WhenMappings.$EnumSwitchMapping$0[getCurrentEnvironment().ordinal()];
            if (i == 1) {
                return !Intrinsics.areEqual(getRemoteUrl(), "") ? StringsKt.replace$default(str, BuildConfig.DOMEN_REPLACEMENT, getRemoteUrl(), false, 4, (Object) null) : str;
            } else if (i == 2) {
                return !Intrinsics.areEqual(getRemoteUrl(), "") ? StringsKt.replace$default(str2, BuildConfig.DOMEN_REPLACEMENT, getRemoteUrl(), false, 4, (Object) null) : str2;
            } else if (i == 3) {
                return "";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }

        public final void saveEnvironment(ApplicationInfo environment) {
            Intrinsics.checkNotNullParameter(environment, "environment");
            getSettingsUseCase().saveEnvironment(getTypeNameByEnvironmentType(environment));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ApplicationInfo receiveSavedEnvironment() {
            if (isStaging(getAppInfoByTypeName("20bet_production"))) {
                String environment = getSettingsUseCase().getEnvironment();
                return getAppInfoByTypeName(environment.length() == 0 ? "20bet_production" : environment);
            }
            return getAppInfoByTypeName("20bet_production");
        }

        private final ApplicationInfo getAppInfoByTypeName(String str) {
            ApplicationInfo applicationInfo;
            ApplicationInfo[] values = ApplicationInfo.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    applicationInfo = null;
                    break;
                }
                applicationInfo = values[i];
                if (Intrinsics.areEqual(applicationInfo.getTypeName(), str)) {
                    break;
                }
                i++;
            }
            return applicationInfo == null ? ApplicationInfo.UNDEFINED : applicationInfo;
        }

        private final String getTypeNameByEnvironmentType(ApplicationInfo applicationInfo) {
            ApplicationInfo applicationInfo2;
            ApplicationInfo[] values = ApplicationInfo.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    applicationInfo2 = null;
                    break;
                }
                applicationInfo2 = values[i];
                if (applicationInfo2 == applicationInfo) {
                    break;
                }
                i++;
            }
            if (applicationInfo2 == null) {
                applicationInfo2 = ApplicationInfo.UNDEFINED;
            }
            return applicationInfo2.getTypeName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isAvailable(ApplicationInfo applicationInfo) {
            if (applicationInfo != ApplicationInfo.STAGING) {
                ApplicationInfo applicationInfo2 = ApplicationInfo.PRODUCTION;
                return false;
            }
            return false;
        }

        private final boolean isStaging(ApplicationInfo applicationInfo) {
            return applicationInfo == ApplicationInfo.STAGING;
        }
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        final Companion companion2 = companion;
        retrofitProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<RetrofitProvider>() { // from class: com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.core.network.RetrofitProvider, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final RetrofitProvider invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(RetrofitProvider.class), qualifier, function0);
            }
        });
        final Companion companion3 = companion;
        settingsUseCase$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<SettingsUseCase>() { // from class: com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase] */
            @Override // kotlin.jvm.functions.Function0
            public final SettingsUseCase invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(SettingsUseCase.class), qualifier, function0);
            }
        });
        ApplicationInfo receiveSavedEnvironment = companion.receiveSavedEnvironment();
        currentEnvironment = receiveSavedEnvironment;
        available = companion.isAvailable(receiveSavedEnvironment);
        String string = RemoteConfigKt.getRemoteConfig(Firebase.INSTANCE).getString(PLATFORM_SERVER_DOMAIN);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        remoteUrl = string;
        mainUrl = companion.insertUrl(BuildConfig.MAIN_URL_DEV, BuildConfig.MAIN_URL_PROD);
        platformUrl = companion.insertUrl(BuildConfig.PLATFORM_URL_DEV, BuildConfig.PLATFORM_URL_PROD);
        socketUrl = companion.insertUrl(BuildConfig.SOCKET_URL_DEV, BuildConfig.SOCKET_URL_PROD);
        cashHostUrl = companion.insertUrl(BuildConfig.CASH_URL_HOST_DEV, BuildConfig.CASH_URL_HOST_PROD);
        appsFlyerUrl = "https://promo.20bet.partners/";
    }
}
