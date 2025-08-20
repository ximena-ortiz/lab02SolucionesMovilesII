package com.softlabs.network.di;

import android.content.Context;
import com.google.gson.Gson;
import com.softlabs.core.domain.model.BaseUrlType;
import com.softlabs.core.domain.model.OkHttpClientType;
import com.softlabs.core.domain.provider.BaseUrlProvider;
import com.softlabs.network.ApiErrorMapper;
import com.softlabs.network.api.accountVerification.AccountVerificationApi;
import com.softlabs.network.api.auth.AuthRepository;
import com.softlabs.network.api.auth.AuthRepositoryImpl;
import com.softlabs.network.api.bet_duration.BetDurationApi;
import com.softlabs.network.api.bet_limits.BetLimitsApi;
import com.softlabs.network.api.bettorTournaments.BettorsTournamentApi;
import com.softlabs.network.api.casino.CasinoApi;
import com.softlabs.network.api.changePassword.ChangePasswordApi;
import com.softlabs.network.api.configuration.ConfigurationApi;
import com.softlabs.network.api.coupon.CouponApi;
import com.softlabs.network.api.currencies.CurrenciesApi;
import com.softlabs.network.api.eparaksts.EparakstsApi;
import com.softlabs.network.api.forecast.ForecastApi;
import com.softlabs.network.api.full_league.FullLeagueApi;
import com.softlabs.network.api.language.LanguageApi;
import com.softlabs.network.api.latrobet_session_id.LatrobetSessionIdApi;
import com.softlabs.network.api.login.AuthApi;
import com.softlabs.network.api.login.UnauthorizedAuthApi;
import com.softlabs.network.api.loginConfiguration.LoginConfigurationApi;
import com.softlabs.network.api.market.MarketApi;
import com.softlabs.network.api.migration.MigrationApi;
import com.softlabs.network.api.myBets.MyBetsApi;
import com.softlabs.network.api.promotion.PromotionApi;
import com.softlabs.network.api.registration.RegistrationApi;
import com.softlabs.network.api.smartId.SmartIdApi;
import com.softlabs.network.api.sport_menu.SportMenuApi;
import com.softlabs.network.api.stories.StoriesApi;
import com.softlabs.network.api.transactionHistory.TransactionHistoryApi;
import com.softlabs.network.api.user_settings.UserSettingsApi;
import com.softlabs.network.api.userinfo.ExchangeApi;
import com.softlabs.network.api.userinfo.PaySessionApi;
import com.softlabs.network.api.userinfo.UserInfoApi;
import com.softlabs.network.api.verification.VerificationApi;
import com.softlabs.network.api.vipWidget.VipWidgetApi;
import com.softlabs.network.domain.provider.AppsFlyerAppIdProvider;
import com.softlabs.network.domain.provider.AppsFlyerGaidManager;
import com.softlabs.network.domain.provider.AppsFlyerIdProvider;
import com.softlabs.network.domain.provider.DeviceIdProvider;
import com.softlabs.network.domain.provider.UserAgentProvider;
import com.softlabs.network.domain.provider.UserTokenManager;
import com.softlabs.network.retrofit.RetrofitClientKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.OkHttpClient;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import retrofit2.Retrofit;
/* compiled from: NetworkModule.kt */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\n0\n2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\f0\f2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\r\u001a\n \u0006*\u0004\u0018\u00010\u000e0\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u000f\u001a\n \u0006*\u0004\u0018\u00010\u00100\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u0011\u001a\n \u0006*\u0004\u0018\u00010\u00120\u00122\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u0013\u001a\n \u0006*\u0004\u0018\u00010\u00140\u00142\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u0015\u001a\n \u0006*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u0017\u001a\n \u0006*\u0004\u0018\u00010\u00180\u00182\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u0019\u001a\n \u0006*\u0004\u0018\u00010\u001a0\u001a2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u001b\u001a\n \u0006*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u001d\u001a\n \u0006*\u0004\u0018\u00010\u001e0\u001e2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u001f\u001a\n \u0006*\u0004\u0018\u00010 0 2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010!\u001a\n \u0006*\u0004\u0018\u00010\"0\"2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010#\u001a\n \u0006*\u0004\u0018\u00010$0$2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010%\u001a\n \u0006*\u0004\u0018\u00010&0&2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010'\u001a\n \u0006*\u0004\u0018\u00010(0(2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010)\u001a\n \u0006*\u0004\u0018\u00010*0*2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010+\u001a\n \u0006*\u0004\u0018\u00010,0,2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010-\u001a\n \u0006*\u0004\u0018\u00010.0.2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010/\u001a\n \u0006*\u0004\u0018\u000100002\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u00101\u001a\n \u0006*\u0004\u0018\u000102022\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u00103\u001a\n \u0006*\u0004\u0018\u000104042\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u00105\u001a\n \u0006*\u0004\u0018\u000106062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u00107\u001a\n \u0006*\u0004\u0018\u000108082\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u00109\u001a\n \u0006*\u0004\u0018\u00010:0:2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010;\u001a\n \u0006*\u0004\u0018\u00010<0<2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010=\u001a\n \u0006*\u0004\u0018\u00010>0>2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010?\u001a\n \u0006*\u0004\u0018\u00010@0@2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010A\u001a\n \u0006*\u0004\u0018\u00010B0B2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010C\u001a\n \u0006*\u0004\u0018\u00010D0D2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010E\u001a\n \u0006*\u0004\u0018\u00010F0F2\u0006\u0010\u0007\u001a\u00020\bH\u0002\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006G"}, d2 = {"networkModule", "Lorg/koin/core/module/Module;", "getNetworkModule", "()Lorg/koin/core/module/Module;", "createAccountVerificationApi", "Lcom/softlabs/network/api/accountVerification/AccountVerificationApi;", "kotlin.jvm.PlatformType", "retrofit", "Lretrofit2/Retrofit;", "createAuthApi", "Lcom/softlabs/network/api/login/AuthApi;", "createBetDurationApi", "Lcom/softlabs/network/api/bet_duration/BetDurationApi;", "createBetLimitsApi", "Lcom/softlabs/network/api/bet_limits/BetLimitsApi;", "createBettorTournamentApi", "Lcom/softlabs/network/api/bettorTournaments/BettorsTournamentApi;", "createCasinoApi", "Lcom/softlabs/network/api/casino/CasinoApi;", "createChangePasswordApi", "Lcom/softlabs/network/api/changePassword/ChangePasswordApi;", "createConfigurationApi", "Lcom/softlabs/network/api/configuration/ConfigurationApi;", "createCouponApi", "Lcom/softlabs/network/api/coupon/CouponApi;", "createCurrenciesApi", "Lcom/softlabs/network/api/currencies/CurrenciesApi;", "createEparakstsApi", "Lcom/softlabs/network/api/eparaksts/EparakstsApi;", "createExchangeApi", "Lcom/softlabs/network/api/userinfo/ExchangeApi;", "createForecastApi", "Lcom/softlabs/network/api/forecast/ForecastApi;", "createFullLeagueApi", "Lcom/softlabs/network/api/full_league/FullLeagueApi;", "createLanguageApi", "Lcom/softlabs/network/api/language/LanguageApi;", "createLatrobetSessionIdApi", "Lcom/softlabs/network/api/latrobet_session_id/LatrobetSessionIdApi;", "createLoginConfigurationApi", "Lcom/softlabs/network/api/loginConfiguration/LoginConfigurationApi;", "createMarketApi", "Lcom/softlabs/network/api/market/MarketApi;", "createMigrationApi", "Lcom/softlabs/network/api/migration/MigrationApi;", "createMyBetsApi", "Lcom/softlabs/network/api/myBets/MyBetsApi;", "createPaySessionApi", "Lcom/softlabs/network/api/userinfo/PaySessionApi;", "createPromotionApi", "Lcom/softlabs/network/api/promotion/PromotionApi;", "createRegistrationApi", "Lcom/softlabs/network/api/registration/RegistrationApi;", "createSmartIdApi", "Lcom/softlabs/network/api/smartId/SmartIdApi;", "createSportMenuApi", "Lcom/softlabs/network/api/sport_menu/SportMenuApi;", "createStoriesApi", "Lcom/softlabs/network/api/stories/StoriesApi;", "createTransactionHistoryApi", "Lcom/softlabs/network/api/transactionHistory/TransactionHistoryApi;", "createUnauthorizedAuthApi", "Lcom/softlabs/network/api/login/UnauthorizedAuthApi;", "createUserInfoApi", "Lcom/softlabs/network/api/userinfo/UserInfoApi;", "createUserSettingsApi", "Lcom/softlabs/network/api/user_settings/UserSettingsApi;", "createVerificationApi", "Lcom/softlabs/network/api/verification/VerificationApi;", "createVipWidgetApi", "Lcom/softlabs/network/api/vipWidget/VipWidgetApi;", "network_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class NetworkModuleKt {
    private static final Module networkModule = ModuleDSLKt.module$default(false, new Function1<Module, Unit>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Module module) {
            invoke2(module);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(Module module) {
            Intrinsics.checkNotNullParameter(module, "$this$module");
            SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(Gson.class), null, new Function2<Scope, ParametersHolder, Gson>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.1
                @Override // kotlin.jvm.functions.Function2
                public final Gson invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return RetrofitClientKt.createGson();
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
            module.indexPrimaryType(singleInstanceFactory2);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory);
            }
            new KoinDefinition(module, singleInstanceFactory2);
            SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ApiErrorMapper.class), null, new Function2<Scope, ParametersHolder, ApiErrorMapper>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.2
                @Override // kotlin.jvm.functions.Function2
                public final ApiErrorMapper invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new ApiErrorMapper((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
            module.indexPrimaryType(singleInstanceFactory4);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory3);
            }
            new KoinDefinition(module, singleInstanceFactory4);
            FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), new Function2<Scope, ParametersHolder, OkHttpClient>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.3
                @Override // kotlin.jvm.functions.Function2
                public final OkHttpClient invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return RetrofitClientKt.createOkHttpClient$default((Context) factory.get(Reflection.getOrCreateKotlinClass(Context.class), null, null), (UserTokenManager) factory.get(Reflection.getOrCreateKotlinClass(UserTokenManager.class), null, null), (DeviceIdProvider) factory.get(Reflection.getOrCreateKotlinClass(DeviceIdProvider.class), null, null), (UserAgentProvider) factory.get(Reflection.getOrCreateKotlinClass(UserAgentProvider.class), null, null), (AppsFlyerGaidManager) factory.get(Reflection.getOrCreateKotlinClass(AppsFlyerGaidManager.class), null, null), (AppsFlyerAppIdProvider) factory.get(Reflection.getOrCreateKotlinClass(AppsFlyerAppIdProvider.class), null, null), (AppsFlyerIdProvider) factory.get(Reflection.getOrCreateKotlinClass(AppsFlyerIdProvider.class), null, null), true, null, 256, null);
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory);
            new KoinDefinition(module, factoryInstanceFactory);
            FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Unauthorized), new Function2<Scope, ParametersHolder, OkHttpClient>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.4
                @Override // kotlin.jvm.functions.Function2
                public final OkHttpClient invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return RetrofitClientKt.createOkHttpClient$default((Context) factory.get(Reflection.getOrCreateKotlinClass(Context.class), null, null), (UserTokenManager) factory.get(Reflection.getOrCreateKotlinClass(UserTokenManager.class), null, null), (DeviceIdProvider) factory.get(Reflection.getOrCreateKotlinClass(DeviceIdProvider.class), null, null), (UserAgentProvider) factory.get(Reflection.getOrCreateKotlinClass(UserAgentProvider.class), null, null), (AppsFlyerGaidManager) factory.get(Reflection.getOrCreateKotlinClass(AppsFlyerGaidManager.class), null, null), (AppsFlyerAppIdProvider) factory.get(Reflection.getOrCreateKotlinClass(AppsFlyerAppIdProvider.class), null, null), (AppsFlyerIdProvider) factory.get(Reflection.getOrCreateKotlinClass(AppsFlyerIdProvider.class), null, null), false, null, 256, null);
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory2);
            new KoinDefinition(module, factoryInstanceFactory2);
            SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AuthApi.class), null, new Function2<Scope, ParametersHolder, AuthApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.5
                @Override // kotlin.jvm.functions.Function2
                public final AuthApi invoke(Scope single, ParametersHolder it) {
                    AuthApi createAuthApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createAuthApi = NetworkModuleKt.createAuthApi(createRetrofitApi$default);
                    return createAuthApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
            module.indexPrimaryType(singleInstanceFactory6);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory5);
            }
            new KoinDefinition(module, singleInstanceFactory6);
            SingleInstanceFactory<?> singleInstanceFactory7 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UnauthorizedAuthApi.class), null, new Function2<Scope, ParametersHolder, UnauthorizedAuthApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.6
                @Override // kotlin.jvm.functions.Function2
                public final UnauthorizedAuthApi invoke(Scope single, ParametersHolder it) {
                    UnauthorizedAuthApi createUnauthorizedAuthApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Unauthorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createUnauthorizedAuthApi = NetworkModuleKt.createUnauthorizedAuthApi(createRetrofitApi$default);
                    return createUnauthorizedAuthApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory8 = singleInstanceFactory7;
            module.indexPrimaryType(singleInstanceFactory8);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory7);
            }
            new KoinDefinition(module, singleInstanceFactory8);
            FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserSettingsApi.class), null, new Function2<Scope, ParametersHolder, UserSettingsApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.7
                @Override // kotlin.jvm.functions.Function2
                public final UserSettingsApi invoke(Scope factory, ParametersHolder it) {
                    UserSettingsApi createUserSettingsApi;
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) factory.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) factory.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) factory.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createUserSettingsApi = NetworkModuleKt.createUserSettingsApi(createRetrofitApi$default);
                    return createUserSettingsApi;
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory3);
            new KoinDefinition(module, factoryInstanceFactory3);
            FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RegistrationApi.class), null, new Function2<Scope, ParametersHolder, RegistrationApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.8
                @Override // kotlin.jvm.functions.Function2
                public final RegistrationApi invoke(Scope factory, ParametersHolder it) {
                    RegistrationApi createRegistrationApi;
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi = RetrofitClientKt.createRetrofitApi((Gson) factory.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) factory.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) factory.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), 60L);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi, "createRetrofitApi(...)");
                    createRegistrationApi = NetworkModuleKt.createRegistrationApi(createRetrofitApi);
                    return createRegistrationApi;
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory4);
            new KoinDefinition(module, factoryInstanceFactory4);
            FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserInfoApi.class), null, new Function2<Scope, ParametersHolder, UserInfoApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.9
                @Override // kotlin.jvm.functions.Function2
                public final UserInfoApi invoke(Scope factory, ParametersHolder it) {
                    UserInfoApi createUserInfoApi;
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) factory.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) factory.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) factory.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createUserInfoApi = NetworkModuleKt.createUserInfoApi(createRetrofitApi$default);
                    return createUserInfoApi;
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory5);
            new KoinDefinition(module, factoryInstanceFactory5);
            SingleInstanceFactory<?> singleInstanceFactory9 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BettorsTournamentApi.class), null, new Function2<Scope, ParametersHolder, BettorsTournamentApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.10
                @Override // kotlin.jvm.functions.Function2
                public final BettorsTournamentApi invoke(Scope single, ParametersHolder it) {
                    BettorsTournamentApi createBettorTournamentApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createBettorTournamentApi = NetworkModuleKt.createBettorTournamentApi(createRetrofitApi$default);
                    return createBettorTournamentApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory10 = singleInstanceFactory9;
            module.indexPrimaryType(singleInstanceFactory10);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory9);
            }
            new KoinDefinition(module, singleInstanceFactory10);
            SingleInstanceFactory<?> singleInstanceFactory11 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VipWidgetApi.class), null, new Function2<Scope, ParametersHolder, VipWidgetApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.11
                @Override // kotlin.jvm.functions.Function2
                public final VipWidgetApi invoke(Scope single, ParametersHolder it) {
                    VipWidgetApi createVipWidgetApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createVipWidgetApi = NetworkModuleKt.createVipWidgetApi(createRetrofitApi$default);
                    return createVipWidgetApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory12 = singleInstanceFactory11;
            module.indexPrimaryType(singleInstanceFactory12);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory11);
            }
            new KoinDefinition(module, singleInstanceFactory12);
            SingleInstanceFactory<?> singleInstanceFactory13 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CasinoApi.class), null, new Function2<Scope, ParametersHolder, CasinoApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.12
                @Override // kotlin.jvm.functions.Function2
                public final CasinoApi invoke(Scope single, ParametersHolder it) {
                    CasinoApi createCasinoApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createCasinoApi = NetworkModuleKt.createCasinoApi(createRetrofitApi$default);
                    return createCasinoApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory14 = singleInstanceFactory13;
            module.indexPrimaryType(singleInstanceFactory14);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory13);
            }
            new KoinDefinition(module, singleInstanceFactory14);
            FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LanguageApi.class), null, new Function2<Scope, ParametersHolder, LanguageApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.13
                @Override // kotlin.jvm.functions.Function2
                public final LanguageApi invoke(Scope factory, ParametersHolder it) {
                    LanguageApi createLanguageApi;
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) factory.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) factory.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) factory.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Main), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createLanguageApi = NetworkModuleKt.createLanguageApi(createRetrofitApi$default);
                    return createLanguageApi;
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory6);
            new KoinDefinition(module, factoryInstanceFactory6);
            SingleInstanceFactory<?> singleInstanceFactory15 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SmartIdApi.class), null, new Function2<Scope, ParametersHolder, SmartIdApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.14
                @Override // kotlin.jvm.functions.Function2
                public final SmartIdApi invoke(Scope single, ParametersHolder it) {
                    SmartIdApi createSmartIdApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi = RetrofitClientKt.createRetrofitApi((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), 60L);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi, "createRetrofitApi(...)");
                    createSmartIdApi = NetworkModuleKt.createSmartIdApi(createRetrofitApi);
                    return createSmartIdApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory16 = singleInstanceFactory15;
            module.indexPrimaryType(singleInstanceFactory16);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory15);
            }
            new KoinDefinition(module, singleInstanceFactory16);
            SingleInstanceFactory<?> singleInstanceFactory17 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ChangePasswordApi.class), null, new Function2<Scope, ParametersHolder, ChangePasswordApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.15
                @Override // kotlin.jvm.functions.Function2
                public final ChangePasswordApi invoke(Scope single, ParametersHolder it) {
                    ChangePasswordApi createChangePasswordApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createChangePasswordApi = NetworkModuleKt.createChangePasswordApi(createRetrofitApi$default);
                    return createChangePasswordApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory18 = singleInstanceFactory17;
            module.indexPrimaryType(singleInstanceFactory18);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory17);
            }
            new KoinDefinition(module, singleInstanceFactory18);
            SingleInstanceFactory<?> singleInstanceFactory19 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CurrenciesApi.class), null, new Function2<Scope, ParametersHolder, CurrenciesApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.16
                @Override // kotlin.jvm.functions.Function2
                public final CurrenciesApi invoke(Scope single, ParametersHolder it) {
                    CurrenciesApi createCurrenciesApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createCurrenciesApi = NetworkModuleKt.createCurrenciesApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createCurrenciesApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory20 = singleInstanceFactory19;
            module.indexPrimaryType(singleInstanceFactory20);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory19);
            }
            new KoinDefinition(module, singleInstanceFactory20);
            SingleInstanceFactory<?> singleInstanceFactory21 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(EparakstsApi.class), null, new Function2<Scope, ParametersHolder, EparakstsApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.17
                @Override // kotlin.jvm.functions.Function2
                public final EparakstsApi invoke(Scope single, ParametersHolder it) {
                    EparakstsApi createEparakstsApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createEparakstsApi = NetworkModuleKt.createEparakstsApi(createRetrofitApi$default);
                    return createEparakstsApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory22 = singleInstanceFactory21;
            module.indexPrimaryType(singleInstanceFactory22);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory21);
            }
            new KoinDefinition(module, singleInstanceFactory22);
            SingleInstanceFactory<?> singleInstanceFactory23 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LoginConfigurationApi.class), null, new Function2<Scope, ParametersHolder, LoginConfigurationApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.18
                @Override // kotlin.jvm.functions.Function2
                public final LoginConfigurationApi invoke(Scope single, ParametersHolder it) {
                    LoginConfigurationApi createLoginConfigurationApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createLoginConfigurationApi = NetworkModuleKt.createLoginConfigurationApi(createRetrofitApi$default);
                    return createLoginConfigurationApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory24 = singleInstanceFactory23;
            module.indexPrimaryType(singleInstanceFactory24);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory23);
            }
            new KoinDefinition(module, singleInstanceFactory24);
            SingleInstanceFactory<?> singleInstanceFactory25 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VerificationApi.class), null, new Function2<Scope, ParametersHolder, VerificationApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.19
                @Override // kotlin.jvm.functions.Function2
                public final VerificationApi invoke(Scope single, ParametersHolder it) {
                    VerificationApi createVerificationApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createVerificationApi = NetworkModuleKt.createVerificationApi(createRetrofitApi$default);
                    return createVerificationApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory26 = singleInstanceFactory25;
            module.indexPrimaryType(singleInstanceFactory26);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory25);
            }
            new KoinDefinition(module, singleInstanceFactory26);
            SingleInstanceFactory<?> singleInstanceFactory27 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PaySessionApi.class), null, new Function2<Scope, ParametersHolder, PaySessionApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.20
                @Override // kotlin.jvm.functions.Function2
                public final PaySessionApi invoke(Scope single, ParametersHolder it) {
                    PaySessionApi createPaySessionApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createPaySessionApi = NetworkModuleKt.createPaySessionApi(createRetrofitApi$default);
                    return createPaySessionApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory28 = singleInstanceFactory27;
            module.indexPrimaryType(singleInstanceFactory28);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory27);
            }
            new KoinDefinition(module, singleInstanceFactory28);
            SingleInstanceFactory<?> singleInstanceFactory29 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PromotionApi.class), null, new Function2<Scope, ParametersHolder, PromotionApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.21
                @Override // kotlin.jvm.functions.Function2
                public final PromotionApi invoke(Scope single, ParametersHolder it) {
                    PromotionApi createPromotionApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Main), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createPromotionApi = NetworkModuleKt.createPromotionApi(createRetrofitApi$default);
                    return createPromotionApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory30 = singleInstanceFactory29;
            module.indexPrimaryType(singleInstanceFactory30);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory29);
            }
            new KoinDefinition(module, singleInstanceFactory30);
            SingleInstanceFactory<?> singleInstanceFactory31 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ExchangeApi.class), null, new Function2<Scope, ParametersHolder, ExchangeApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.22
                @Override // kotlin.jvm.functions.Function2
                public final ExchangeApi invoke(Scope single, ParametersHolder it) {
                    ExchangeApi createExchangeApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createExchangeApi = NetworkModuleKt.createExchangeApi(createRetrofitApi$default);
                    return createExchangeApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory32 = singleInstanceFactory31;
            module.indexPrimaryType(singleInstanceFactory32);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory31);
            }
            new KoinDefinition(module, singleInstanceFactory32);
            SingleInstanceFactory<?> singleInstanceFactory33 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), new Function2<Scope, ParametersHolder, Retrofit>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.23
                @Override // kotlin.jvm.functions.Function2
                public final Retrofit invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory34 = singleInstanceFactory33;
            module.indexPrimaryType(singleInstanceFactory34);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory33);
            }
            new KoinDefinition(module, singleInstanceFactory34);
            SingleInstanceFactory<?> singleInstanceFactory35 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Main), new Function2<Scope, ParametersHolder, Retrofit>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.24
                @Override // kotlin.jvm.functions.Function2
                public final Retrofit invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Main), null), null, 8, null);
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory36 = singleInstanceFactory35;
            module.indexPrimaryType(singleInstanceFactory36);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory35);
            }
            new KoinDefinition(module, singleInstanceFactory36);
            SingleInstanceFactory<?> singleInstanceFactory37 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MyBetsApi.class), null, new Function2<Scope, ParametersHolder, MyBetsApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.25
                @Override // kotlin.jvm.functions.Function2
                public final MyBetsApi invoke(Scope single, ParametersHolder it) {
                    MyBetsApi createMyBetsApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createMyBetsApi = NetworkModuleKt.createMyBetsApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createMyBetsApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory38 = singleInstanceFactory37;
            module.indexPrimaryType(singleInstanceFactory38);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory37);
            }
            new KoinDefinition(module, singleInstanceFactory38);
            SingleInstanceFactory<?> singleInstanceFactory39 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MarketApi.class), null, new Function2<Scope, ParametersHolder, MarketApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.26
                @Override // kotlin.jvm.functions.Function2
                public final MarketApi invoke(Scope single, ParametersHolder it) {
                    MarketApi createMarketApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createMarketApi = NetworkModuleKt.createMarketApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createMarketApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory40 = singleInstanceFactory39;
            module.indexPrimaryType(singleInstanceFactory40);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory39);
            }
            new KoinDefinition(module, singleInstanceFactory40);
            SingleInstanceFactory<?> singleInstanceFactory41 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TransactionHistoryApi.class), null, new Function2<Scope, ParametersHolder, TransactionHistoryApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.27
                @Override // kotlin.jvm.functions.Function2
                public final TransactionHistoryApi invoke(Scope single, ParametersHolder it) {
                    TransactionHistoryApi createTransactionHistoryApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createTransactionHistoryApi = NetworkModuleKt.createTransactionHistoryApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createTransactionHistoryApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory42 = singleInstanceFactory41;
            module.indexPrimaryType(singleInstanceFactory42);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory41);
            }
            new KoinDefinition(module, singleInstanceFactory42);
            SingleInstanceFactory<?> singleInstanceFactory43 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AuthRepository.class), null, new Function2<Scope, ParametersHolder, AuthRepository>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.28
                @Override // kotlin.jvm.functions.Function2
                public final AuthRepository invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new AuthRepositoryImpl((AuthApi) single.get(Reflection.getOrCreateKotlinClass(AuthApi.class), null, null), (UnauthorizedAuthApi) single.get(Reflection.getOrCreateKotlinClass(UnauthorizedAuthApi.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory44 = singleInstanceFactory43;
            module.indexPrimaryType(singleInstanceFactory44);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory43);
            }
            new KoinDefinition(module, singleInstanceFactory44);
            SingleInstanceFactory<?> singleInstanceFactory45 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ForecastApi.class), null, new Function2<Scope, ParametersHolder, ForecastApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.29
                @Override // kotlin.jvm.functions.Function2
                public final ForecastApi invoke(Scope single, ParametersHolder it) {
                    ForecastApi createForecastApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createForecastApi = NetworkModuleKt.createForecastApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createForecastApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory46 = singleInstanceFactory45;
            module.indexPrimaryType(singleInstanceFactory46);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory45);
            }
            new KoinDefinition(module, singleInstanceFactory46);
            SingleInstanceFactory<?> singleInstanceFactory47 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BetLimitsApi.class), null, new Function2<Scope, ParametersHolder, BetLimitsApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.30
                @Override // kotlin.jvm.functions.Function2
                public final BetLimitsApi invoke(Scope single, ParametersHolder it) {
                    BetLimitsApi createBetLimitsApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi$default = RetrofitClientKt.createRetrofitApi$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi$default, "createRetrofitApi$default(...)");
                    createBetLimitsApi = NetworkModuleKt.createBetLimitsApi(createRetrofitApi$default);
                    return createBetLimitsApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory48 = singleInstanceFactory47;
            module.indexPrimaryType(singleInstanceFactory48);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory47);
            }
            new KoinDefinition(module, singleInstanceFactory48);
            SingleInstanceFactory<?> singleInstanceFactory49 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FullLeagueApi.class), null, new Function2<Scope, ParametersHolder, FullLeagueApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.31
                @Override // kotlin.jvm.functions.Function2
                public final FullLeagueApi invoke(Scope single, ParametersHolder it) {
                    FullLeagueApi createFullLeagueApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createFullLeagueApi = NetworkModuleKt.createFullLeagueApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createFullLeagueApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory50 = singleInstanceFactory49;
            module.indexPrimaryType(singleInstanceFactory50);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory49);
            }
            new KoinDefinition(module, singleInstanceFactory50);
            SingleInstanceFactory<?> singleInstanceFactory51 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ConfigurationApi.class), null, new Function2<Scope, ParametersHolder, ConfigurationApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.32
                @Override // kotlin.jvm.functions.Function2
                public final ConfigurationApi invoke(Scope single, ParametersHolder it) {
                    ConfigurationApi createConfigurationApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createConfigurationApi = NetworkModuleKt.createConfigurationApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createConfigurationApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory52 = singleInstanceFactory51;
            module.indexPrimaryType(singleInstanceFactory52);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory51);
            }
            new KoinDefinition(module, singleInstanceFactory52);
            SingleInstanceFactory<?> singleInstanceFactory53 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BetDurationApi.class), null, new Function2<Scope, ParametersHolder, BetDurationApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.33
                @Override // kotlin.jvm.functions.Function2
                public final BetDurationApi invoke(Scope single, ParametersHolder it) {
                    BetDurationApi createBetDurationApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createBetDurationApi = NetworkModuleKt.createBetDurationApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createBetDurationApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory54 = singleInstanceFactory53;
            module.indexPrimaryType(singleInstanceFactory54);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory53);
            }
            new KoinDefinition(module, singleInstanceFactory54);
            SingleInstanceFactory<?> singleInstanceFactory55 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SportMenuApi.class), null, new Function2<Scope, ParametersHolder, SportMenuApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.34
                @Override // kotlin.jvm.functions.Function2
                public final SportMenuApi invoke(Scope single, ParametersHolder it) {
                    SportMenuApi createSportMenuApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createSportMenuApi = NetworkModuleKt.createSportMenuApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createSportMenuApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory56 = singleInstanceFactory55;
            module.indexPrimaryType(singleInstanceFactory56);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory55);
            }
            new KoinDefinition(module, singleInstanceFactory56);
            SingleInstanceFactory<?> singleInstanceFactory57 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(StoriesApi.class), null, new Function2<Scope, ParametersHolder, StoriesApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.35
                @Override // kotlin.jvm.functions.Function2
                public final StoriesApi invoke(Scope single, ParametersHolder it) {
                    StoriesApi createStoriesApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createStoriesApi = NetworkModuleKt.createStoriesApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createStoriesApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory58 = singleInstanceFactory57;
            module.indexPrimaryType(singleInstanceFactory58);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory57);
            }
            new KoinDefinition(module, singleInstanceFactory58);
            SingleInstanceFactory<?> singleInstanceFactory59 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CouponApi.class), null, new Function2<Scope, ParametersHolder, CouponApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.36
                @Override // kotlin.jvm.functions.Function2
                public final CouponApi invoke(Scope single, ParametersHolder it) {
                    CouponApi createCouponApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createCouponApi = NetworkModuleKt.createCouponApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createCouponApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory60 = singleInstanceFactory59;
            module.indexPrimaryType(singleInstanceFactory60);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory59);
            }
            new KoinDefinition(module, singleInstanceFactory60);
            SingleInstanceFactory<?> singleInstanceFactory61 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AccountVerificationApi.class), null, new Function2<Scope, ParametersHolder, AccountVerificationApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.37
                @Override // kotlin.jvm.functions.Function2
                public final AccountVerificationApi invoke(Scope single, ParametersHolder it) {
                    AccountVerificationApi createAccountVerificationApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    createAccountVerificationApi = NetworkModuleKt.createAccountVerificationApi((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifierKt.named(BaseUrlType.Platform), null));
                    return createAccountVerificationApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory62 = singleInstanceFactory61;
            module.indexPrimaryType(singleInstanceFactory62);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory61);
            }
            new KoinDefinition(module, singleInstanceFactory62);
            SingleInstanceFactory<?> singleInstanceFactory63 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LatrobetSessionIdApi.class), null, new Function2<Scope, ParametersHolder, LatrobetSessionIdApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.38
                @Override // kotlin.jvm.functions.Function2
                public final LatrobetSessionIdApi invoke(Scope single, ParametersHolder it) {
                    LatrobetSessionIdApi createLatrobetSessionIdApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitSb$default = RetrofitClientKt.createRetrofitSb$default((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), null, 8, null);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitSb$default, "createRetrofitSb$default(...)");
                    createLatrobetSessionIdApi = NetworkModuleKt.createLatrobetSessionIdApi(createRetrofitSb$default);
                    return createLatrobetSessionIdApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory64 = singleInstanceFactory63;
            module.indexPrimaryType(singleInstanceFactory64);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory63);
            }
            new KoinDefinition(module, singleInstanceFactory64);
            SingleInstanceFactory<?> singleInstanceFactory65 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MigrationApi.class), null, new Function2<Scope, ParametersHolder, MigrationApi>() { // from class: com.softlabs.network.di.NetworkModuleKt$networkModule$1.39
                @Override // kotlin.jvm.functions.Function2
                public final MigrationApi invoke(Scope single, ParametersHolder it) {
                    MigrationApi createMigrationApi;
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    Retrofit createRetrofitApi = RetrofitClientKt.createRetrofitApi((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (OkHttpClient) single.get(Reflection.getOrCreateKotlinClass(OkHttpClient.class), QualifierKt.named(OkHttpClientType.Authorized), null), (BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Platform), null), 30L);
                    Intrinsics.checkNotNullExpressionValue(createRetrofitApi, "createRetrofitApi(...)");
                    createMigrationApi = NetworkModuleKt.createMigrationApi(createRetrofitApi);
                    return createMigrationApi;
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory66 = singleInstanceFactory65;
            module.indexPrimaryType(singleInstanceFactory66);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory65);
            }
            new KoinDefinition(module, singleInstanceFactory66);
        }
    }, 1, null);

    public static final Module getNetworkModule() {
        return networkModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthApi createAuthApi(Retrofit retrofit) {
        return (AuthApi) retrofit.create(AuthApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UnauthorizedAuthApi createUnauthorizedAuthApi(Retrofit retrofit) {
        return (UnauthorizedAuthApi) retrofit.create(UnauthorizedAuthApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserSettingsApi createUserSettingsApi(Retrofit retrofit) {
        return (UserSettingsApi) retrofit.create(UserSettingsApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RegistrationApi createRegistrationApi(Retrofit retrofit) {
        return (RegistrationApi) retrofit.create(RegistrationApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserInfoApi createUserInfoApi(Retrofit retrofit) {
        return (UserInfoApi) retrofit.create(UserInfoApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MyBetsApi createMyBetsApi(Retrofit retrofit) {
        return (MyBetsApi) retrofit.create(MyBetsApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MarketApi createMarketApi(Retrofit retrofit) {
        return (MarketApi) retrofit.create(MarketApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BettorsTournamentApi createBettorTournamentApi(Retrofit retrofit) {
        return (BettorsTournamentApi) retrofit.create(BettorsTournamentApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VipWidgetApi createVipWidgetApi(Retrofit retrofit) {
        return (VipWidgetApi) retrofit.create(VipWidgetApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CasinoApi createCasinoApi(Retrofit retrofit) {
        return (CasinoApi) retrofit.create(CasinoApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LanguageApi createLanguageApi(Retrofit retrofit) {
        return (LanguageApi) retrofit.create(LanguageApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmartIdApi createSmartIdApi(Retrofit retrofit) {
        return (SmartIdApi) retrofit.create(SmartIdApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CurrenciesApi createCurrenciesApi(Retrofit retrofit) {
        return (CurrenciesApi) retrofit.create(CurrenciesApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChangePasswordApi createChangePasswordApi(Retrofit retrofit) {
        return (ChangePasswordApi) retrofit.create(ChangePasswordApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TransactionHistoryApi createTransactionHistoryApi(Retrofit retrofit) {
        return (TransactionHistoryApi) retrofit.create(TransactionHistoryApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ForecastApi createForecastApi(Retrofit retrofit) {
        return (ForecastApi) retrofit.create(ForecastApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginConfigurationApi createLoginConfigurationApi(Retrofit retrofit) {
        return (LoginConfigurationApi) retrofit.create(LoginConfigurationApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BetDurationApi createBetDurationApi(Retrofit retrofit) {
        return (BetDurationApi) retrofit.create(BetDurationApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BetLimitsApi createBetLimitsApi(Retrofit retrofit) {
        return (BetLimitsApi) retrofit.create(BetLimitsApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VerificationApi createVerificationApi(Retrofit retrofit) {
        return (VerificationApi) retrofit.create(VerificationApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaySessionApi createPaySessionApi(Retrofit retrofit) {
        return (PaySessionApi) retrofit.create(PaySessionApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PromotionApi createPromotionApi(Retrofit retrofit) {
        return (PromotionApi) retrofit.create(PromotionApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExchangeApi createExchangeApi(Retrofit retrofit) {
        return (ExchangeApi) retrofit.create(ExchangeApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EparakstsApi createEparakstsApi(Retrofit retrofit) {
        return (EparakstsApi) retrofit.create(EparakstsApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FullLeagueApi createFullLeagueApi(Retrofit retrofit) {
        return (FullLeagueApi) retrofit.create(FullLeagueApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigurationApi createConfigurationApi(Retrofit retrofit) {
        return (ConfigurationApi) retrofit.create(ConfigurationApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SportMenuApi createSportMenuApi(Retrofit retrofit) {
        return (SportMenuApi) retrofit.create(SportMenuApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StoriesApi createStoriesApi(Retrofit retrofit) {
        return (StoriesApi) retrofit.create(StoriesApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CouponApi createCouponApi(Retrofit retrofit) {
        return (CouponApi) retrofit.create(CouponApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LatrobetSessionIdApi createLatrobetSessionIdApi(Retrofit retrofit) {
        return (LatrobetSessionIdApi) retrofit.create(LatrobetSessionIdApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccountVerificationApi createAccountVerificationApi(Retrofit retrofit) {
        return (AccountVerificationApi) retrofit.create(AccountVerificationApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MigrationApi createMigrationApi(Retrofit retrofit) {
        return (MigrationApi) retrofit.create(MigrationApi.class);
    }
}
