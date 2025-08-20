package com.softlabs.userinfo.di;

import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.domain.promoBlockers.SavePromoBlockersUseCase;
import com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCase;
import com.softlabs.network.api.userinfo.UserInfoApi;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.preferences.domain.Serializer;
import com.softlabs.userinfo.domain.common.data.CountriesRemoteRepository;
import com.softlabs.userinfo.domain.common.data.CountriesRemoteRepositoryImpl;
import com.softlabs.userinfo.domain.common.data.IpDataRemoteRepository;
import com.softlabs.userinfo.domain.common.data.IpDataRemoteRepositoryImpl;
import com.softlabs.userinfo.domain.common.data.UserInfoRemoteRepository;
import com.softlabs.userinfo.domain.common.data.UserInfoRemoteRepositoryImpl;
import com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCase;
import com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCaseImpl;
import com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCase;
import com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.disableStatusCode.UserDisableStatusCodeManager;
import com.softlabs.userinfo.domain.user.domain.disableStatusCode.UserDisableStatusCodeManagerImpl;
import com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCase;
import com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userAvailableForWithdrawal.UserAvailableForWithdrawalAmountManager;
import com.softlabs.userinfo.domain.user.domain.userAvailableForWithdrawal.UserAvailableForWithdrawalAmountManagerImpl;
import com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManager;
import com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManagerImpl;
import com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance.GetUserBalanceWithBonusBalanceUseCase;
import com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance.GetUserBalanceWithBonusBalanceUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance.SaveUserBalanceWithBonusBalanceUseCase;
import com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance.SaveUserBalanceWithBonusBalanceUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance.UserBalanceWithBonusBalanceManager;
import com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance.UserBalanceWithBonusBalanceManagerImpl;
import com.softlabs.userinfo.domain.user.domain.userBonusAmounts.UserBonusAmountsManager;
import com.softlabs.userinfo.domain.user.domain.userBonusAmounts.UserBonusAmountsManagerImpl;
import com.softlabs.userinfo.domain.user.domain.userComPointsData.UserComPointsDataManager;
import com.softlabs.userinfo.domain.user.domain.userComPointsData.UserComPointsDataManagerImpl;
import com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager;
import com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManagerImpl;
import com.softlabs.userinfo.domain.user.domain.userCountryData.GetUserCountryDataUseCase;
import com.softlabs.userinfo.domain.user.domain.userCountryData.GetUserCountryDataUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userCountryData.SaveUserCountryDataUseCase;
import com.softlabs.userinfo.domain.user.domain.userCountryData.SaveUserCountryDataUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userCountryData.UserCountryDataManager;
import com.softlabs.userinfo.domain.user.domain.userCountryData.UserCountryDataManagerImpl;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.GetUserCurrencyCodeUseCase;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.GetUserCurrencyCodeUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.SaveUserCurrencyCodeUseCase;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.SaveUserCurrencyCodeUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManagerImpl;
import com.softlabs.userinfo.domain.user.domain.userHasPassword.GetUserHasPasswordUseCase;
import com.softlabs.userinfo.domain.user.domain.userHasPassword.GetUserHasPasswordUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userHasPassword.SaveUserHasPasswordUseCase;
import com.softlabs.userinfo.domain.user.domain.userHasPassword.SaveUserHasPasswordUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userHasPassword.UserHasPasswordManager;
import com.softlabs.userinfo.domain.user.domain.userHasPassword.UserHasPasswordManagerImpl;
import com.softlabs.userinfo.domain.user.domain.userId.GetUserIdUseCase;
import com.softlabs.userinfo.domain.user.domain.userId.GetUserIdUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userId.SaveUserIdUseCase;
import com.softlabs.userinfo.domain.user.domain.userId.SaveUserIdUseCaseImpl;
import com.softlabs.userinfo.domain.user.domain.userId.UserIdManager;
import com.softlabs.userinfo.domain.user.domain.userId.UserIdManagerImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
/* compiled from: UserInfoModule.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"userInfoModule", "Lorg/koin/core/module/Module;", "getUserInfoModule", "()Lorg/koin/core/module/Module;", "userInfo_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserInfoModuleKt {
    private static final Module userInfoModule = ModuleDSLKt.module$default(false, new Function1<Module, Unit>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Module module) {
            invoke2(module);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(Module module) {
            Intrinsics.checkNotNullParameter(module, "$this$module");
            SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LoadUserInfoUseCase.class), null, new Function2<Scope, ParametersHolder, LoadUserInfoUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.1
                @Override // kotlin.jvm.functions.Function2
                public final LoadUserInfoUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new LoadUserInfoUseCaseImpl((UserInfoRemoteRepository) single.get(Reflection.getOrCreateKotlinClass(UserInfoRemoteRepository.class), null, null), (LoadCountriesUseCase) single.get(Reflection.getOrCreateKotlinClass(LoadCountriesUseCase.class), null, null), (UserAvailableForWithdrawalAmountManager) single.get(Reflection.getOrCreateKotlinClass(UserAvailableForWithdrawalAmountManager.class), null, null), (UserBalanceAmountManager) single.get(Reflection.getOrCreateKotlinClass(UserBalanceAmountManager.class), null, null), (UserBonusAmountsManager) single.get(Reflection.getOrCreateKotlinClass(UserBonusAmountsManager.class), null, null), (UserComPointsDataManager) single.get(Reflection.getOrCreateKotlinClass(UserComPointsDataManager.class), null, null), (UserContactDataManager) single.get(Reflection.getOrCreateKotlinClass(UserContactDataManager.class), null, null), (UserDisableStatusCodeManager) single.get(Reflection.getOrCreateKotlinClass(UserDisableStatusCodeManager.class), null, null), (UserIdManager) single.get(Reflection.getOrCreateKotlinClass(UserIdManager.class), null, null), (UserBalanceWithBonusBalanceManager) single.get(Reflection.getOrCreateKotlinClass(UserBalanceWithBonusBalanceManager.class), null, null), (UserCurrencyCodeManager) single.get(Reflection.getOrCreateKotlinClass(UserCurrencyCodeManager.class), null, null), (UserCountryDataManager) single.get(Reflection.getOrCreateKotlinClass(UserCountryDataManager.class), null, null), (UserHasPasswordManager) single.get(Reflection.getOrCreateKotlinClass(UserHasPasswordManager.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
            module.indexPrimaryType(singleInstanceFactory2);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory);
            }
            new KoinDefinition(module, singleInstanceFactory2);
            SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LoadCountriesUseCase.class), null, new Function2<Scope, ParametersHolder, LoadCountriesUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.2
                @Override // kotlin.jvm.functions.Function2
                public final LoadCountriesUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new LoadCountriesUseCaseImpl((CountriesRemoteRepository) single.get(Reflection.getOrCreateKotlinClass(CountriesRemoteRepository.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
            module.indexPrimaryType(singleInstanceFactory4);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory3);
            }
            new KoinDefinition(module, singleInstanceFactory4);
            SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserDisableStatusCodeManager.class), null, new Function2<Scope, ParametersHolder, UserDisableStatusCodeManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.3
                @Override // kotlin.jvm.functions.Function2
                public final UserDisableStatusCodeManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserDisableStatusCodeManagerImpl();
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
            module.indexPrimaryType(singleInstanceFactory6);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory5);
            }
            new KoinDefinition(module, singleInstanceFactory6);
            SingleInstanceFactory<?> singleInstanceFactory7 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserAvailableForWithdrawalAmountManager.class), null, new Function2<Scope, ParametersHolder, UserAvailableForWithdrawalAmountManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.4
                @Override // kotlin.jvm.functions.Function2
                public final UserAvailableForWithdrawalAmountManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserAvailableForWithdrawalAmountManagerImpl();
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory8 = singleInstanceFactory7;
            module.indexPrimaryType(singleInstanceFactory8);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory7);
            }
            new KoinDefinition(module, singleInstanceFactory8);
            SingleInstanceFactory<?> singleInstanceFactory9 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserBalanceAmountManager.class), null, new Function2<Scope, ParametersHolder, UserBalanceAmountManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.5
                @Override // kotlin.jvm.functions.Function2
                public final UserBalanceAmountManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserBalanceAmountManagerImpl();
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory10 = singleInstanceFactory9;
            module.indexPrimaryType(singleInstanceFactory10);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory9);
            }
            new KoinDefinition(module, singleInstanceFactory10);
            SingleInstanceFactory<?> singleInstanceFactory11 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserBonusAmountsManager.class), null, new Function2<Scope, ParametersHolder, UserBonusAmountsManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.6
                @Override // kotlin.jvm.functions.Function2
                public final UserBonusAmountsManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserBonusAmountsManagerImpl();
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory12 = singleInstanceFactory11;
            module.indexPrimaryType(singleInstanceFactory12);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory11);
            }
            new KoinDefinition(module, singleInstanceFactory12);
            SingleInstanceFactory<?> singleInstanceFactory13 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserComPointsDataManager.class), null, new Function2<Scope, ParametersHolder, UserComPointsDataManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.7
                @Override // kotlin.jvm.functions.Function2
                public final UserComPointsDataManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserComPointsDataManagerImpl();
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory14 = singleInstanceFactory13;
            module.indexPrimaryType(singleInstanceFactory14);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory13);
            }
            new KoinDefinition(module, singleInstanceFactory14);
            SingleInstanceFactory<?> singleInstanceFactory15 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserContactDataManager.class), null, new Function2<Scope, ParametersHolder, UserContactDataManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.8
                @Override // kotlin.jvm.functions.Function2
                public final UserContactDataManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserContactDataManagerImpl();
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory16 = singleInstanceFactory15;
            module.indexPrimaryType(singleInstanceFactory16);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory15);
            }
            new KoinDefinition(module, singleInstanceFactory16);
            SingleInstanceFactory<?> singleInstanceFactory17 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SaveUserBalanceWithBonusBalanceUseCase.class), null, new Function2<Scope, ParametersHolder, SaveUserBalanceWithBonusBalanceUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.9
                @Override // kotlin.jvm.functions.Function2
                public final SaveUserBalanceWithBonusBalanceUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SaveUserBalanceWithBonusBalanceUseCaseImpl((AppPrefs) single.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory18 = singleInstanceFactory17;
            module.indexPrimaryType(singleInstanceFactory18);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory17);
            }
            new KoinDefinition(module, singleInstanceFactory18);
            SingleInstanceFactory<?> singleInstanceFactory19 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetUserBalanceWithBonusBalanceUseCase.class), null, new Function2<Scope, ParametersHolder, GetUserBalanceWithBonusBalanceUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.10
                @Override // kotlin.jvm.functions.Function2
                public final GetUserBalanceWithBonusBalanceUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetUserBalanceWithBonusBalanceUseCaseImpl((AppPrefs) single.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory20 = singleInstanceFactory19;
            module.indexPrimaryType(singleInstanceFactory20);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory19);
            }
            new KoinDefinition(module, singleInstanceFactory20);
            SingleInstanceFactory<?> singleInstanceFactory21 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserBalanceWithBonusBalanceManager.class), null, new Function2<Scope, ParametersHolder, UserBalanceWithBonusBalanceManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.11
                @Override // kotlin.jvm.functions.Function2
                public final UserBalanceWithBonusBalanceManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserBalanceWithBonusBalanceManagerImpl((SaveUserBalanceWithBonusBalanceUseCase) single.get(Reflection.getOrCreateKotlinClass(SaveUserBalanceWithBonusBalanceUseCase.class), null, null), (GetUserBalanceWithBonusBalanceUseCase) single.get(Reflection.getOrCreateKotlinClass(GetUserBalanceWithBonusBalanceUseCase.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory22 = singleInstanceFactory21;
            module.indexPrimaryType(singleInstanceFactory22);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory21);
            }
            new KoinDefinition(module, singleInstanceFactory22);
            SingleInstanceFactory<?> singleInstanceFactory23 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SaveUserHasPasswordUseCase.class), null, new Function2<Scope, ParametersHolder, SaveUserHasPasswordUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.12
                @Override // kotlin.jvm.functions.Function2
                public final SaveUserHasPasswordUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SaveUserHasPasswordUseCaseImpl((AppPrefs) single.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory24 = singleInstanceFactory23;
            module.indexPrimaryType(singleInstanceFactory24);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory23);
            }
            new KoinDefinition(module, singleInstanceFactory24);
            SingleInstanceFactory<?> singleInstanceFactory25 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetUserHasPasswordUseCase.class), null, new Function2<Scope, ParametersHolder, GetUserHasPasswordUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.13
                @Override // kotlin.jvm.functions.Function2
                public final GetUserHasPasswordUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetUserHasPasswordUseCaseImpl((AppPrefs) single.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory26 = singleInstanceFactory25;
            module.indexPrimaryType(singleInstanceFactory26);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory25);
            }
            new KoinDefinition(module, singleInstanceFactory26);
            SingleInstanceFactory<?> singleInstanceFactory27 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserHasPasswordManager.class), null, new Function2<Scope, ParametersHolder, UserHasPasswordManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.14
                @Override // kotlin.jvm.functions.Function2
                public final UserHasPasswordManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserHasPasswordManagerImpl((GetUserHasPasswordUseCase) single.get(Reflection.getOrCreateKotlinClass(GetUserHasPasswordUseCase.class), null, null), (SaveUserHasPasswordUseCase) single.get(Reflection.getOrCreateKotlinClass(SaveUserHasPasswordUseCase.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory28 = singleInstanceFactory27;
            module.indexPrimaryType(singleInstanceFactory28);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory27);
            }
            new KoinDefinition(module, singleInstanceFactory28);
            SingleInstanceFactory<?> singleInstanceFactory29 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SaveUserCountryDataUseCase.class), null, new Function2<Scope, ParametersHolder, SaveUserCountryDataUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.15
                @Override // kotlin.jvm.functions.Function2
                public final SaveUserCountryDataUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SaveUserCountryDataUseCaseImpl((AppPrefs) single.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null), (Serializer) single.get(Reflection.getOrCreateKotlinClass(Serializer.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory30 = singleInstanceFactory29;
            module.indexPrimaryType(singleInstanceFactory30);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory29);
            }
            new KoinDefinition(module, singleInstanceFactory30);
            SingleInstanceFactory<?> singleInstanceFactory31 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetUserCountryDataUseCase.class), null, new Function2<Scope, ParametersHolder, GetUserCountryDataUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.16
                @Override // kotlin.jvm.functions.Function2
                public final GetUserCountryDataUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetUserCountryDataUseCaseImpl((AppPrefs) single.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null), (Serializer) single.get(Reflection.getOrCreateKotlinClass(Serializer.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory32 = singleInstanceFactory31;
            module.indexPrimaryType(singleInstanceFactory32);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory31);
            }
            new KoinDefinition(module, singleInstanceFactory32);
            SingleInstanceFactory<?> singleInstanceFactory33 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserCountryDataManager.class), null, new Function2<Scope, ParametersHolder, UserCountryDataManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.17
                @Override // kotlin.jvm.functions.Function2
                public final UserCountryDataManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserCountryDataManagerImpl((SaveUserCountryDataUseCase) single.get(Reflection.getOrCreateKotlinClass(SaveUserCountryDataUseCase.class), null, null), (GetUserCountryDataUseCase) single.get(Reflection.getOrCreateKotlinClass(GetUserCountryDataUseCase.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory34 = singleInstanceFactory33;
            module.indexPrimaryType(singleInstanceFactory34);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory33);
            }
            new KoinDefinition(module, singleInstanceFactory34);
            SingleInstanceFactory<?> singleInstanceFactory35 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SaveUserCurrencyCodeUseCase.class), null, new Function2<Scope, ParametersHolder, SaveUserCurrencyCodeUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.18
                @Override // kotlin.jvm.functions.Function2
                public final SaveUserCurrencyCodeUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SaveUserCurrencyCodeUseCaseImpl((AppPrefs) single.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory36 = singleInstanceFactory35;
            module.indexPrimaryType(singleInstanceFactory36);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory35);
            }
            new KoinDefinition(module, singleInstanceFactory36);
            SingleInstanceFactory<?> singleInstanceFactory37 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetUserCurrencyCodeUseCase.class), null, new Function2<Scope, ParametersHolder, GetUserCurrencyCodeUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.19
                @Override // kotlin.jvm.functions.Function2
                public final GetUserCurrencyCodeUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetUserCurrencyCodeUseCaseImpl((AppPrefs) single.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory38 = singleInstanceFactory37;
            module.indexPrimaryType(singleInstanceFactory38);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory37);
            }
            new KoinDefinition(module, singleInstanceFactory38);
            SingleInstanceFactory<?> singleInstanceFactory39 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserCurrencyCodeManager.class), null, new Function2<Scope, ParametersHolder, UserCurrencyCodeManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.20
                @Override // kotlin.jvm.functions.Function2
                public final UserCurrencyCodeManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserCurrencyCodeManagerImpl((SaveUserCurrencyCodeUseCase) single.get(Reflection.getOrCreateKotlinClass(SaveUserCurrencyCodeUseCase.class), null, null), (GetUserCurrencyCodeUseCase) single.get(Reflection.getOrCreateKotlinClass(GetUserCurrencyCodeUseCase.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory40 = singleInstanceFactory39;
            module.indexPrimaryType(singleInstanceFactory40);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory39);
            }
            new KoinDefinition(module, singleInstanceFactory40);
            SingleInstanceFactory<?> singleInstanceFactory41 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SaveUserIdUseCase.class), null, new Function2<Scope, ParametersHolder, SaveUserIdUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.21
                @Override // kotlin.jvm.functions.Function2
                public final SaveUserIdUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SaveUserIdUseCaseImpl((AppPrefs) single.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory42 = singleInstanceFactory41;
            module.indexPrimaryType(singleInstanceFactory42);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory41);
            }
            new KoinDefinition(module, singleInstanceFactory42);
            SingleInstanceFactory<?> singleInstanceFactory43 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetUserIdUseCase.class), null, new Function2<Scope, ParametersHolder, GetUserIdUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.22
                @Override // kotlin.jvm.functions.Function2
                public final GetUserIdUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetUserIdUseCaseImpl((AppPrefs) single.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory44 = singleInstanceFactory43;
            module.indexPrimaryType(singleInstanceFactory44);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory43);
            }
            new KoinDefinition(module, singleInstanceFactory44);
            SingleInstanceFactory<?> singleInstanceFactory45 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserIdManager.class), null, new Function2<Scope, ParametersHolder, UserIdManager>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.23
                @Override // kotlin.jvm.functions.Function2
                public final UserIdManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserIdManagerImpl((SaveUserIdUseCase) single.get(Reflection.getOrCreateKotlinClass(SaveUserIdUseCase.class), null, null), (GetUserIdUseCase) single.get(Reflection.getOrCreateKotlinClass(GetUserIdUseCase.class), null, null), (AppDispatchers) single.get(Reflection.getOrCreateKotlinClass(AppDispatchers.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory46 = singleInstanceFactory45;
            module.indexPrimaryType(singleInstanceFactory46);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory45);
            }
            new KoinDefinition(module, singleInstanceFactory46);
            FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CountriesRemoteRepository.class), null, new Function2<Scope, ParametersHolder, CountriesRemoteRepository>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.24
                @Override // kotlin.jvm.functions.Function2
                public final CountriesRemoteRepository invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new CountriesRemoteRepositoryImpl((UserInfoApi) factory.get(Reflection.getOrCreateKotlinClass(UserInfoApi.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory);
            new KoinDefinition(module, factoryInstanceFactory);
            FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserInfoRemoteRepository.class), null, new Function2<Scope, ParametersHolder, UserInfoRemoteRepository>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.25
                @Override // kotlin.jvm.functions.Function2
                public final UserInfoRemoteRepository invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserInfoRemoteRepositoryImpl((UserInfoApi) factory.get(Reflection.getOrCreateKotlinClass(UserInfoApi.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory2);
            new KoinDefinition(module, factoryInstanceFactory2);
            FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IpDataRemoteRepository.class), null, new Function2<Scope, ParametersHolder, IpDataRemoteRepository>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.26
                @Override // kotlin.jvm.functions.Function2
                public final IpDataRemoteRepository invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new IpDataRemoteRepositoryImpl((UserInfoApi) factory.get(Reflection.getOrCreateKotlinClass(UserInfoApi.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory3);
            new KoinDefinition(module, factoryInstanceFactory3);
            FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LoadIpDataUseCase.class), null, new Function2<Scope, ParametersHolder, LoadIpDataUseCase>() { // from class: com.softlabs.userinfo.di.UserInfoModuleKt$userInfoModule$1.27
                @Override // kotlin.jvm.functions.Function2
                public final LoadIpDataUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new LoadIpDataUseCaseImpl((SavePromoBlockersUseCase) factory.get(Reflection.getOrCreateKotlinClass(SavePromoBlockersUseCase.class), null, null), (SaveRegistrationIpDataUseCase) factory.get(Reflection.getOrCreateKotlinClass(SaveRegistrationIpDataUseCase.class), null, null), (IpDataRemoteRepository) factory.get(Reflection.getOrCreateKotlinClass(IpDataRemoteRepository.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory4);
            new KoinDefinition(module, factoryInstanceFactory4);
        }
    }, 1, null);

    public static final Module getUserInfoModule() {
        return userInfoModule;
    }
}
