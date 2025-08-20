package com.softlabs.bet20.architecture.features.more.comPointsExchange.data;

import com.softlabs.network.api.userinfo.ExchangeApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.exchange.ExchangeResponseModel;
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
/* compiled from: ExchangeRepository.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J7\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/data/ExchangeRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", "exchangeApi", "Lcom/softlabs/network/api/userinfo/ExchangeApi;", "getExchangeApi", "()Lcom/softlabs/network/api/userinfo/ExchangeApi;", "exchangeApi$delegate", "Lkotlin/Lazy;", "exchange", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/exchange/ExchangeResponseModel;", "data", "userId", "", "type", "", "amount", "", "(Lcom/softlabs/network/model/response/exchange/ExchangeResponseModel;JLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ExchangeRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy exchangeApi$delegate;

    public ExchangeRepository() {
        final ExchangeRepository exchangeRepository = this;
        this.exchangeApi$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ExchangeApi>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.data.ExchangeRepository$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.network.api.userinfo.ExchangeApi, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ExchangeApi invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ExchangeApi.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final ExchangeApi getExchangeApi() {
        return (ExchangeApi) this.exchangeApi$delegate.getValue();
    }

    public final Object exchange(ExchangeResponseModel exchangeResponseModel, long j, String str, int i, Continuation<? super BaseApiResponse<ExchangeResponseModel>> continuation) {
        return getExchangeApi().exchange(exchangeResponseModel, j, str, i, continuation);
    }
}
