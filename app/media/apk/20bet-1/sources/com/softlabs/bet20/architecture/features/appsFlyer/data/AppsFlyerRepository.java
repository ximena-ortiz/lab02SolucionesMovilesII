package com.softlabs.bet20.architecture.features.appsFlyer.data;

import androidx.core.app.NotificationCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: AppsFlyerRepository.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J)\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/appsFlyer/data/AppsFlyerRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", NotificationCompat.CATEGORY_SERVICE, "Lcom/softlabs/bet20/architecture/features/appsFlyer/data/AppsFlyerService;", "getService", "()Lcom/softlabs/bet20/architecture/features/appsFlyer/data/AppsFlyerService;", "service$delegate", "Lkotlin/Lazy;", "getLocationBtag", "", "pid", "", "bid", "lPid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppsFlyerRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy service$delegate;

    public AppsFlyerRepository() {
        final AppsFlyerRepository appsFlyerRepository = this;
        this.service$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<AppsFlyerService>() { // from class: com.softlabs.bet20.architecture.features.appsFlyer.data.AppsFlyerRepository$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.features.appsFlyer.data.AppsFlyerService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AppsFlyerService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(AppsFlyerService.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final AppsFlyerService getService() {
        return (AppsFlyerService) this.service$delegate.getValue();
    }

    public final Object getLocationBtag(String str, String str2, String str3, Continuation<Object> continuation) {
        return getService().getLocationOfBtag(str, str2, str3, continuation);
    }
}
