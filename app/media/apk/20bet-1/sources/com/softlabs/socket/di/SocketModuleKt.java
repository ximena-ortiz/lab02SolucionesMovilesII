package com.softlabs.socket.di;

import com.google.gson.Gson;
import com.softlabs.core.domain.model.BaseUrlType;
import com.softlabs.core.domain.provider.BaseUrlProvider;
import com.softlabs.socket.SoftLabSocket;
import com.softlabs.socket.SoftLabSocketSocketImpl;
import com.softlabs.socket.logger.SocketLogger;
import com.softlabs.socket.logger.SocketLoggerImpl;
import com.softlabs.socket.manager.SocketManager;
import com.softlabs.socket.manager.SocketManagerImpl;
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
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
/* compiled from: SocketModule.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"socketModule", "Lorg/koin/core/module/Module;", "getSocketModule", "()Lorg/koin/core/module/Module;", "socket_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SocketModuleKt {
    private static final Module socketModule = ModuleDSLKt.module$default(false, new Function1<Module, Unit>() { // from class: com.softlabs.socket.di.SocketModuleKt$socketModule$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Module module) {
            invoke2(module);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(Module module) {
            Intrinsics.checkNotNullParameter(module, "$this$module");
            SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SocketLogger.class), null, new Function2<Scope, ParametersHolder, SocketLogger>() { // from class: com.softlabs.socket.di.SocketModuleKt$socketModule$1.1
                @Override // kotlin.jvm.functions.Function2
                public final SocketLogger invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SocketLoggerImpl();
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
            module.indexPrimaryType(singleInstanceFactory2);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory);
            }
            new KoinDefinition(module, singleInstanceFactory2);
            SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SoftLabSocket.class), null, new Function2<Scope, ParametersHolder, SoftLabSocket>() { // from class: com.softlabs.socket.di.SocketModuleKt$socketModule$1.2
                @Override // kotlin.jvm.functions.Function2
                public final SoftLabSocket invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SoftLabSocketSocketImpl((Gson) single.get(Reflection.getOrCreateKotlinClass(Gson.class), null, null), (SocketLogger) single.get(Reflection.getOrCreateKotlinClass(SocketLogger.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
            module.indexPrimaryType(singleInstanceFactory4);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory3);
            }
            new KoinDefinition(module, singleInstanceFactory4);
            SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SocketManager.class), null, new Function2<Scope, ParametersHolder, SocketManager>() { // from class: com.softlabs.socket.di.SocketModuleKt$socketModule$1.3
                @Override // kotlin.jvm.functions.Function2
                public final SocketManager invoke(Scope single, ParametersHolder it) {
                    Intrinsics.checkNotNullParameter(single, "$this$single");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new SocketManagerImpl((BaseUrlProvider) single.get(Reflection.getOrCreateKotlinClass(BaseUrlProvider.class), QualifierKt.named(BaseUrlType.Socket), null), (SoftLabSocket) single.get(Reflection.getOrCreateKotlinClass(SoftLabSocket.class), null, null));
                }
            }, Kind.Singleton, CollectionsKt.emptyList()));
            SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
            module.indexPrimaryType(singleInstanceFactory6);
            if (module.get_createdAtStart()) {
                module.prepareForCreationAtStart(singleInstanceFactory5);
            }
            new KoinDefinition(module, singleInstanceFactory6);
        }
    }, 1, null);

    public static final Module getSocketModule() {
        return socketModule;
    }
}
