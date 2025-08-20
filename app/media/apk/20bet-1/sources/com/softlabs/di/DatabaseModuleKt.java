package com.softlabs.di;

import android.content.Context;
import com.softlabs.data.StoriesLocalRepository;
import com.softlabs.data.UserConfigurationLocalRepository;
import com.softlabs.data.UserConfigurationLocalRepositoryImpl;
import com.softlabs.data.UserPromoBlockersLocalRepository;
import com.softlabs.data.UserRegistrationIpDataLocalRepository;
import com.softlabs.database.AppDataBaseProvider;
import com.softlabs.database.AppDataBaseProviderImpl;
import com.softlabs.domain.promoBlockers.GetPromoBlockersUseCase;
import com.softlabs.domain.promoBlockers.GetPromoBlockersUseCaseImpl;
import com.softlabs.domain.promoBlockers.PromoBlockersManager;
import com.softlabs.domain.promoBlockers.PromoBlockersManagerImpl;
import com.softlabs.domain.promoBlockers.SavePromoBlockersUseCase;
import com.softlabs.domain.promoBlockers.SavePromoBlockersUseCaseImpl;
import com.softlabs.domain.registrationIpData.GetRegistrationIpDataUseCase;
import com.softlabs.domain.registrationIpData.RegistrationIpDataManager;
import com.softlabs.domain.registrationIpData.RegistrationIpDataManagerImpl;
import com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCase;
import com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCaseImpl;
import com.softlabs.domain.stories.GetStoriesUseCase;
import com.softlabs.domain.stories.SaveStoriesUseCase;
import com.softlabs.domain.stories.StoriesManager;
import com.softlabs.domain.stories.StoriesManagerImpl;
import com.softlabs.domain.userConfiguration.DeleteUserConfigurationUseCase;
import com.softlabs.domain.userConfiguration.DeleteUserConfigurationUseCaseImpl;
import com.softlabs.domain.userConfiguration.GetUserConfigurationUseCase;
import com.softlabs.domain.userConfiguration.GetUserConfigurationUseCaseImpl;
import com.softlabs.domain.userConfiguration.SaveUserConfigurationUseCase;
import com.softlabs.domain.userConfiguration.SaveUserConfigurationUseCaseImpl;
import com.softlabs.domain.userConfiguration.UserConfigurationFromEntityMapper;
import com.softlabs.domain.userConfiguration.UserConfigurationManager;
import com.softlabs.domain.userConfiguration.UserConfigurationManagerImpl;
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
/* compiled from: DatabaseModule.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"databaseModule", "Lorg/koin/core/module/Module;", "getDatabaseModule", "()Lorg/koin/core/module/Module;", "database_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DatabaseModuleKt {
    private static final Module databaseModule = ModuleDSLKt.module$default(false, new Function1<Module, Unit>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Module module) {
            invoke2(module);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(Module module) {
            Intrinsics.checkNotNullParameter(module, "$this$module");
            SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AppDataBaseProvider.class), null, new Function2<Scope, ParametersHolder, AppDataBaseProvider>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.1
                @Override // kotlin.jvm.functions.Function2
                public final AppDataBaseProvider invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new AppDataBaseProviderImpl((Context) single.get(Reflection.getOrCreateKotlinClass(Context.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
            module.indexPrimaryType(singleInstanceFactory2);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory);
            }
            new KoinDefinition(module, singleInstanceFactory2);
            SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserPromoBlockersLocalRepository.class), null, new Function2<Scope, ParametersHolder, UserPromoBlockersLocalRepository>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.2
                @Override // kotlin.jvm.functions.Function2
                public final UserPromoBlockersLocalRepository invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserPromoBlockersLocalRepository((AppDataBaseProvider) single.get(Reflection.getOrCreateKotlinClass(AppDataBaseProvider.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
            module.indexPrimaryType(singleInstanceFactory4);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory3);
            }
            new KoinDefinition(module, singleInstanceFactory4);
            SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserRegistrationIpDataLocalRepository.class), null, new Function2<Scope, ParametersHolder, UserRegistrationIpDataLocalRepository>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.3
                @Override // kotlin.jvm.functions.Function2
                public final UserRegistrationIpDataLocalRepository invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserRegistrationIpDataLocalRepository((AppDataBaseProvider) single.get(Reflection.getOrCreateKotlinClass(AppDataBaseProvider.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
            module.indexPrimaryType(singleInstanceFactory6);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory5);
            }
            new KoinDefinition(module, singleInstanceFactory6);
            SingleInstanceFactory<?> singleInstanceFactory7 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(StoriesLocalRepository.class), null, new Function2<Scope, ParametersHolder, StoriesLocalRepository>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.4
                @Override // kotlin.jvm.functions.Function2
                public final StoriesLocalRepository invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new StoriesLocalRepository((AppDataBaseProvider) single.get(Reflection.getOrCreateKotlinClass(AppDataBaseProvider.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory8 = singleInstanceFactory7;
            module.indexPrimaryType(singleInstanceFactory8);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory7);
            }
            new KoinDefinition(module, singleInstanceFactory8);
            SingleInstanceFactory<?> singleInstanceFactory9 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetPromoBlockersUseCase.class), null, new Function2<Scope, ParametersHolder, GetPromoBlockersUseCase>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.5
                @Override // kotlin.jvm.functions.Function2
                public final GetPromoBlockersUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetPromoBlockersUseCaseImpl((UserPromoBlockersLocalRepository) single.get(Reflection.getOrCreateKotlinClass(UserPromoBlockersLocalRepository.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory10 = singleInstanceFactory9;
            module.indexPrimaryType(singleInstanceFactory10);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory9);
            }
            new KoinDefinition(module, singleInstanceFactory10);
            SingleInstanceFactory<?> singleInstanceFactory11 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SavePromoBlockersUseCase.class), null, new Function2<Scope, ParametersHolder, SavePromoBlockersUseCase>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.6
                @Override // kotlin.jvm.functions.Function2
                public final SavePromoBlockersUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SavePromoBlockersUseCaseImpl((UserPromoBlockersLocalRepository) single.get(Reflection.getOrCreateKotlinClass(UserPromoBlockersLocalRepository.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory12 = singleInstanceFactory11;
            module.indexPrimaryType(singleInstanceFactory12);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory11);
            }
            new KoinDefinition(module, singleInstanceFactory12);
            SingleInstanceFactory<?> singleInstanceFactory13 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetRegistrationIpDataUseCase.class), null, new Function2<Scope, ParametersHolder, GetRegistrationIpDataUseCase>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.7
                @Override // kotlin.jvm.functions.Function2
                public final GetRegistrationIpDataUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetRegistrationIpDataUseCase((UserRegistrationIpDataLocalRepository) single.get(Reflection.getOrCreateKotlinClass(UserRegistrationIpDataLocalRepository.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory14 = singleInstanceFactory13;
            module.indexPrimaryType(singleInstanceFactory14);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory13);
            }
            new KoinDefinition(module, singleInstanceFactory14);
            SingleInstanceFactory<?> singleInstanceFactory15 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SaveRegistrationIpDataUseCase.class), null, new Function2<Scope, ParametersHolder, SaveRegistrationIpDataUseCase>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.8
                @Override // kotlin.jvm.functions.Function2
                public final SaveRegistrationIpDataUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SaveRegistrationIpDataUseCaseImpl((UserRegistrationIpDataLocalRepository) single.get(Reflection.getOrCreateKotlinClass(UserRegistrationIpDataLocalRepository.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory16 = singleInstanceFactory15;
            module.indexPrimaryType(singleInstanceFactory16);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory15);
            }
            new KoinDefinition(module, singleInstanceFactory16);
            SingleInstanceFactory<?> singleInstanceFactory17 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SaveStoriesUseCase.class), null, new Function2<Scope, ParametersHolder, SaveStoriesUseCase>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.9
                @Override // kotlin.jvm.functions.Function2
                public final SaveStoriesUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SaveStoriesUseCase((StoriesLocalRepository) single.get(Reflection.getOrCreateKotlinClass(StoriesLocalRepository.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory18 = singleInstanceFactory17;
            module.indexPrimaryType(singleInstanceFactory18);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory17);
            }
            new KoinDefinition(module, singleInstanceFactory18);
            SingleInstanceFactory<?> singleInstanceFactory19 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetStoriesUseCase.class), null, new Function2<Scope, ParametersHolder, GetStoriesUseCase>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.10
                @Override // kotlin.jvm.functions.Function2
                public final GetStoriesUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetStoriesUseCase((StoriesLocalRepository) single.get(Reflection.getOrCreateKotlinClass(StoriesLocalRepository.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory20 = singleInstanceFactory19;
            module.indexPrimaryType(singleInstanceFactory20);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory19);
            }
            new KoinDefinition(module, singleInstanceFactory20);
            SingleInstanceFactory<?> singleInstanceFactory21 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PromoBlockersManager.class), null, new Function2<Scope, ParametersHolder, PromoBlockersManager>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.11
                @Override // kotlin.jvm.functions.Function2
                public final PromoBlockersManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new PromoBlockersManagerImpl((SavePromoBlockersUseCase) single.get(Reflection.getOrCreateKotlinClass(SavePromoBlockersUseCase.class), null, null), (GetPromoBlockersUseCase) single.get(Reflection.getOrCreateKotlinClass(GetPromoBlockersUseCase.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory22 = singleInstanceFactory21;
            module.indexPrimaryType(singleInstanceFactory22);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory21);
            }
            new KoinDefinition(module, singleInstanceFactory22);
            SingleInstanceFactory<?> singleInstanceFactory23 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RegistrationIpDataManager.class), null, new Function2<Scope, ParametersHolder, RegistrationIpDataManager>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.12
                @Override // kotlin.jvm.functions.Function2
                public final RegistrationIpDataManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new RegistrationIpDataManagerImpl((SaveRegistrationIpDataUseCase) single.get(Reflection.getOrCreateKotlinClass(SaveRegistrationIpDataUseCase.class), null, null), (GetRegistrationIpDataUseCase) single.get(Reflection.getOrCreateKotlinClass(GetRegistrationIpDataUseCase.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory24 = singleInstanceFactory23;
            module.indexPrimaryType(singleInstanceFactory24);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory23);
            }
            new KoinDefinition(module, singleInstanceFactory24);
            SingleInstanceFactory<?> singleInstanceFactory25 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(StoriesManager.class), null, new Function2<Scope, ParametersHolder, StoriesManager>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.13
                @Override // kotlin.jvm.functions.Function2
                public final StoriesManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new StoriesManagerImpl((SaveStoriesUseCase) single.get(Reflection.getOrCreateKotlinClass(SaveStoriesUseCase.class), null, null), (GetStoriesUseCase) single.get(Reflection.getOrCreateKotlinClass(GetStoriesUseCase.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory26 = singleInstanceFactory25;
            module.indexPrimaryType(singleInstanceFactory26);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory25);
            }
            new KoinDefinition(module, singleInstanceFactory26);
            SingleInstanceFactory<?> singleInstanceFactory27 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserConfigurationLocalRepository.class), null, new Function2<Scope, ParametersHolder, UserConfigurationLocalRepository>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.14
                @Override // kotlin.jvm.functions.Function2
                public final UserConfigurationLocalRepository invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserConfigurationLocalRepositoryImpl((AppDataBaseProvider) single.get(Reflection.getOrCreateKotlinClass(AppDataBaseProvider.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory28 = singleInstanceFactory27;
            module.indexPrimaryType(singleInstanceFactory28);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory27);
            }
            new KoinDefinition(module, singleInstanceFactory28);
            SingleInstanceFactory<?> singleInstanceFactory29 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetUserConfigurationUseCase.class), null, new Function2<Scope, ParametersHolder, GetUserConfigurationUseCase>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.15
                @Override // kotlin.jvm.functions.Function2
                public final GetUserConfigurationUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetUserConfigurationUseCaseImpl((UserConfigurationLocalRepository) single.get(Reflection.getOrCreateKotlinClass(UserConfigurationLocalRepository.class), null, null), (UserConfigurationFromEntityMapper) single.get(Reflection.getOrCreateKotlinClass(UserConfigurationFromEntityMapper.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory30 = singleInstanceFactory29;
            module.indexPrimaryType(singleInstanceFactory30);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory29);
            }
            new KoinDefinition(module, singleInstanceFactory30);
            SingleInstanceFactory<?> singleInstanceFactory31 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SaveUserConfigurationUseCase.class), null, new Function2<Scope, ParametersHolder, SaveUserConfigurationUseCase>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.16
                @Override // kotlin.jvm.functions.Function2
                public final SaveUserConfigurationUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SaveUserConfigurationUseCaseImpl((UserConfigurationLocalRepository) single.get(Reflection.getOrCreateKotlinClass(UserConfigurationLocalRepository.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory32 = singleInstanceFactory31;
            module.indexPrimaryType(singleInstanceFactory32);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory31);
            }
            new KoinDefinition(module, singleInstanceFactory32);
            SingleInstanceFactory<?> singleInstanceFactory33 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserConfigurationManager.class), null, new Function2<Scope, ParametersHolder, UserConfigurationManager>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.17
                @Override // kotlin.jvm.functions.Function2
                public final UserConfigurationManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserConfigurationManagerImpl((GetUserConfigurationUseCase) single.get(Reflection.getOrCreateKotlinClass(GetUserConfigurationUseCase.class), null, null), (SaveUserConfigurationUseCase) single.get(Reflection.getOrCreateKotlinClass(SaveUserConfigurationUseCase.class), null, null), (DeleteUserConfigurationUseCase) single.get(Reflection.getOrCreateKotlinClass(DeleteUserConfigurationUseCase.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory34 = singleInstanceFactory33;
            module.indexPrimaryType(singleInstanceFactory34);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory33);
            }
            new KoinDefinition(module, singleInstanceFactory34);
            SingleInstanceFactory<?> singleInstanceFactory35 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DeleteUserConfigurationUseCase.class), null, new Function2<Scope, ParametersHolder, DeleteUserConfigurationUseCase>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.18
                @Override // kotlin.jvm.functions.Function2
                public final DeleteUserConfigurationUseCase invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new DeleteUserConfigurationUseCaseImpl((UserConfigurationLocalRepository) single.get(Reflection.getOrCreateKotlinClass(UserConfigurationLocalRepository.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory36 = singleInstanceFactory35;
            module.indexPrimaryType(singleInstanceFactory36);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory35);
            }
            new KoinDefinition(module, singleInstanceFactory36);
            FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserConfigurationFromEntityMapper.class), null, new Function2<Scope, ParametersHolder, UserConfigurationFromEntityMapper>() { // from class: com.softlabs.di.DatabaseModuleKt$databaseModule$1.19
                @Override // kotlin.jvm.functions.Function2
                public final UserConfigurationFromEntityMapper invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new UserConfigurationFromEntityMapper();
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory);
            new KoinDefinition(module, factoryInstanceFactory);
        }
    }, 1, null);

    public static final Module getDatabaseModule() {
        return databaseModule;
    }
}
