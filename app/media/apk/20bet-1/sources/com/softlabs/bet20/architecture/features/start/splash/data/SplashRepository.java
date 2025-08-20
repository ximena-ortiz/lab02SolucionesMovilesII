package com.softlabs.bet20.architecture.features.start.splash.data;

import androidx.core.app.NotificationCompat;
import com.softlabs.bet20.architecture.core.network.BaseResponse;
import com.softlabs.bet20.model.UpdateAppResponse;
import io.sentry.protocol.SentryThread;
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
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
import retrofit2.Response;
/* compiled from: SplashRepository.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0015R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/splash/data/SplashRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", "retrofitMainUrl", "Lcom/softlabs/bet20/architecture/features/start/splash/data/SplashService;", "getRetrofitMainUrl", "()Lcom/softlabs/bet20/architecture/features/start/splash/data/SplashService;", "retrofitMainUrl$delegate", "Lkotlin/Lazy;", NotificationCompat.CATEGORY_SERVICE, "getService", "service$delegate", "confirmToken", "Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", "", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVersionUpdate", "Lretrofit2/Response;", "Lcom/softlabs/bet20/model/UpdateAppResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SplashRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy retrofitMainUrl$delegate;
    private final Lazy service$delegate;

    public SplashRepository() {
        final SplashRepository splashRepository = this;
        final StringQualifier named = QualifierKt.named("default");
        this.service$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<SplashService>() { // from class: com.softlabs.bet20.architecture.features.start.splash.data.SplashRepository$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.softlabs.bet20.architecture.features.start.splash.data.SplashService] */
            @Override // kotlin.jvm.functions.Function0
            public final SplashService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = named;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(SplashService.class), qualifier, function0);
            }
        });
        final StringQualifier named2 = QualifierKt.named(SentryThread.JsonKeys.MAIN);
        this.retrofitMainUrl$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<SplashService>() { // from class: com.softlabs.bet20.architecture.features.start.splash.data.SplashRepository$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.softlabs.bet20.architecture.features.start.splash.data.SplashService] */
            @Override // kotlin.jvm.functions.Function0
            public final SplashService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = named2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(SplashService.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final SplashService getService() {
        return (SplashService) this.service$delegate.getValue();
    }

    private final SplashService getRetrofitMainUrl() {
        return (SplashService) this.retrofitMainUrl$delegate.getValue();
    }

    public final Object confirmToken(String str, Continuation<? super BaseResponse<Object>> continuation) {
        return getService().confirmToken(str, continuation);
    }

    public final Object getVersionUpdate(Continuation<? super Response<UpdateAppResponse>> continuation) {
        return getRetrofitMainUrl().getVersionUpdate(continuation);
    }
}
