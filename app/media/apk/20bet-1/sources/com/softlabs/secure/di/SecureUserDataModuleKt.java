package com.softlabs.secure.di;

import com.softlabs.network.api.auth.AuthRepository;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.secure.domain.repository.KeyPairRepository;
import com.softlabs.secure.domain.repository.KeyPairRepositoryImpl;
import com.softlabs.secure.domain.storage.SecureUserDataStorage;
import com.softlabs.secure.domain.storage.TemporarySecureUserDataStorageImplementation;
import com.softlabs.secure.domain.usecase.AuthBySignUseCase;
import com.softlabs.secure.domain.usecase.ChangePinCodeDataUseCase;
import com.softlabs.secure.domain.usecase.DecryptDataUseCase;
import com.softlabs.secure.domain.usecase.EncryptDataUseCase;
import com.softlabs.secure.domain.usecase.GetKeyPairByPasswordUseCase;
import com.softlabs.secure.domain.usecase.GetSecretByBiometricUseCase;
import com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase;
import com.softlabs.secure.domain.usecase.GetSecretIVUseCase;
import com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase;
import com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase;
import com.softlabs.secure.domain.usecase.SavePinCodeDataUseCase;
import com.softlabs.secure.domain.usecase.SaveSecretByBiometricUseCase;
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
/* compiled from: SecureUserDataModule.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"secureUserDataModule", "Lorg/koin/core/module/Module;", "getSecureUserDataModule", "()Lorg/koin/core/module/Module;", "secure-user_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SecureUserDataModuleKt {
    private static final Module secureUserDataModule = ModuleDSLKt.module$default(false, new Function1<Module, Unit>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Module module) {
            invoke2(module);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(Module module) {
            Intrinsics.checkNotNullParameter(module, "$this$module");
            SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SecureUserDataStorage.class), null, new Function2<Scope, ParametersHolder, SecureUserDataStorage>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.1
                @Override // kotlin.jvm.functions.Function2
                public final SecureUserDataStorage invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new TemporarySecureUserDataStorageImplementation();
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
            module.indexPrimaryType(singleInstanceFactory2);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory);
            }
            new KoinDefinition(module, singleInstanceFactory2);
            SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(KeyPairRepository.class), null, new Function2<Scope, ParametersHolder, KeyPairRepository>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.2
                @Override // kotlin.jvm.functions.Function2
                public final KeyPairRepository invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new KeyPairRepositoryImpl();
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
            module.indexPrimaryType(singleInstanceFactory4);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory3);
            }
            new KoinDefinition(module, singleInstanceFactory4);
            FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(EncryptDataUseCase.class), null, new Function2<Scope, ParametersHolder, EncryptDataUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.3
                @Override // kotlin.jvm.functions.Function2
                public final EncryptDataUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new EncryptDataUseCase();
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory);
            new KoinDefinition(module, factoryInstanceFactory);
            FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DecryptDataUseCase.class), null, new Function2<Scope, ParametersHolder, DecryptDataUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.4
                @Override // kotlin.jvm.functions.Function2
                public final DecryptDataUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new DecryptDataUseCase();
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory2);
            new KoinDefinition(module, factoryInstanceFactory2);
            FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SaveKeyPairByPasswordUseCase.class), null, new Function2<Scope, ParametersHolder, SaveKeyPairByPasswordUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.5
                @Override // kotlin.jvm.functions.Function2
                public final SaveKeyPairByPasswordUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SaveKeyPairByPasswordUseCase((AppPrefs) factory.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null), (EncryptDataUseCase) factory.get(Reflection.getOrCreateKotlinClass(EncryptDataUseCase.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory3);
            new KoinDefinition(module, factoryInstanceFactory3);
            FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SavePinCodeDataUseCase.class), null, new Function2<Scope, ParametersHolder, SavePinCodeDataUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.6
                @Override // kotlin.jvm.functions.Function2
                public final SavePinCodeDataUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SavePinCodeDataUseCase((KeyPairRepository) factory.get(Reflection.getOrCreateKotlinClass(KeyPairRepository.class), null, null), (AuthRepository) factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null), (SaveKeyPairByPasswordUseCase) factory.get(Reflection.getOrCreateKotlinClass(SaveKeyPairByPasswordUseCase.class), null, null), (SecureUserDataStorage) factory.get(Reflection.getOrCreateKotlinClass(SecureUserDataStorage.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory4);
            new KoinDefinition(module, factoryInstanceFactory4);
            FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ChangePinCodeDataUseCase.class), null, new Function2<Scope, ParametersHolder, ChangePinCodeDataUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.7
                @Override // kotlin.jvm.functions.Function2
                public final ChangePinCodeDataUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new ChangePinCodeDataUseCase((SecureUserDataStorage) factory.get(Reflection.getOrCreateKotlinClass(SecureUserDataStorage.class), null, null), (GetKeyPairByPasswordUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetKeyPairByPasswordUseCase.class), null, null), (AuthRepository) factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null), (SaveKeyPairByPasswordUseCase) factory.get(Reflection.getOrCreateKotlinClass(SaveKeyPairByPasswordUseCase.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory5);
            new KoinDefinition(module, factoryInstanceFactory5);
            FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetKeyPairByPasswordUseCase.class), null, new Function2<Scope, ParametersHolder, GetKeyPairByPasswordUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.8
                @Override // kotlin.jvm.functions.Function2
                public final GetKeyPairByPasswordUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetKeyPairByPasswordUseCase((AppPrefs) factory.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null), (DecryptDataUseCase) factory.get(Reflection.getOrCreateKotlinClass(DecryptDataUseCase.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory6);
            new KoinDefinition(module, factoryInstanceFactory6);
            FactoryInstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AuthBySignUseCase.class), null, new Function2<Scope, ParametersHolder, AuthBySignUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.9
                @Override // kotlin.jvm.functions.Function2
                public final AuthBySignUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new AuthBySignUseCase((GetKeyPairByPasswordUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetKeyPairByPasswordUseCase.class), null, null), (KeyPairRepository) factory.get(Reflection.getOrCreateKotlinClass(KeyPairRepository.class), null, null), (AuthRepository) factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory7);
            new KoinDefinition(module, factoryInstanceFactory7);
            FactoryInstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetUserSessionByPinCodeUseCase.class), null, new Function2<Scope, ParametersHolder, GetUserSessionByPinCodeUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.10
                @Override // kotlin.jvm.functions.Function2
                public final GetUserSessionByPinCodeUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetUserSessionByPinCodeUseCase((AuthBySignUseCase) factory.get(Reflection.getOrCreateKotlinClass(AuthBySignUseCase.class), null, null), (GetSecretByPinCodeUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetSecretByPinCodeUseCase.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory8);
            new KoinDefinition(module, factoryInstanceFactory8);
            FactoryInstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetSecretByPinCodeUseCase.class), null, new Function2<Scope, ParametersHolder, GetSecretByPinCodeUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.11
                @Override // kotlin.jvm.functions.Function2
                public final GetSecretByPinCodeUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetSecretByPinCodeUseCase((AppPrefs) factory.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null), (AuthRepository) factory.get(Reflection.getOrCreateKotlinClass(AuthRepository.class), null, null), (SecureUserDataStorage) factory.get(Reflection.getOrCreateKotlinClass(SecureUserDataStorage.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory9);
            new KoinDefinition(module, factoryInstanceFactory9);
            FactoryInstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SaveSecretByBiometricUseCase.class), null, new Function2<Scope, ParametersHolder, SaveSecretByBiometricUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.12
                @Override // kotlin.jvm.functions.Function2
                public final SaveSecretByBiometricUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SaveSecretByBiometricUseCase((AppPrefs) factory.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null), (SecureUserDataStorage) factory.get(Reflection.getOrCreateKotlinClass(SecureUserDataStorage.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory10);
            new KoinDefinition(module, factoryInstanceFactory10);
            FactoryInstanceFactory factoryInstanceFactory11 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetSecretByBiometricUseCase.class), null, new Function2<Scope, ParametersHolder, GetSecretByBiometricUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.13
                @Override // kotlin.jvm.functions.Function2
                public final GetSecretByBiometricUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetSecretByBiometricUseCase((AppPrefs) factory.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null), (SecureUserDataStorage) factory.get(Reflection.getOrCreateKotlinClass(SecureUserDataStorage.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory11);
            new KoinDefinition(module, factoryInstanceFactory11);
            FactoryInstanceFactory factoryInstanceFactory12 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetSecretIVUseCase.class), null, new Function2<Scope, ParametersHolder, GetSecretIVUseCase>() { // from class: com.softlabs.secure.di.SecureUserDataModuleKt$secureUserDataModule$1.14
                @Override // kotlin.jvm.functions.Function2
                public final GetSecretIVUseCase invoke(Scope factory, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(factory, "$this$factory");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new GetSecretIVUseCase((AppPrefs) factory.get(Reflection.getOrCreateKotlinClass(AppPrefs.class), null, null));
                }
            }, Kind.Factory, CollectionsKt.emptyList()));
            module.indexPrimaryType(factoryInstanceFactory12);
            new KoinDefinition(module, factoryInstanceFactory12);
        }
    }, 1, null);

    public static final Module getSecureUserDataModule() {
        return secureUserDataModule;
    }
}
