package com.softlabs.bet20.architecture.features.smart_id.data;

import androidx.core.app.NotificationCompat;
import com.softlabs.network.api.smartId.SmartIdApi;
import com.softlabs.network.model.error.BaseErrorResponse;
import com.softlabs.network.model.request.smartId.AuthBySmartIdRequestBody;
import com.softlabs.network.model.request.smartId.GetSmartIdDataRequestBody;
import com.softlabs.network.model.request.smartId.SmartIdSessionRequestBody;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.network.model.response.smartId.SmartIdDataResponse;
import com.softlabs.network.model.response.smartId.SmartIdSessionResponse;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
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
/* compiled from: SmartIdRepository.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\f\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u0006\u0010\f\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/smart_id/data/SmartIdRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", NotificationCompat.CATEGORY_SERVICE, "Lcom/softlabs/network/api/smartId/SmartIdApi;", "getService", "()Lcom/softlabs/network/api/smartId/SmartIdApi;", "service$delegate", "Lkotlin/Lazy;", "authBySmartId", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "requestBody", "Lcom/softlabs/network/model/request/smartId/AuthBySmartIdRequestBody;", "(Lcom/softlabs/network/model/request/smartId/AuthBySmartIdRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSmartIdData", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/smartId/SmartIdDataResponse;", "Lcom/softlabs/network/model/request/smartId/GetSmartIdDataRequestBody;", "(Lcom/softlabs/network/model/request/smartId/GetSmartIdDataRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSmartIdSession", "Lcom/softlabs/network/model/response/smartId/SmartIdSessionResponse;", "Lcom/softlabs/network/model/request/smartId/SmartIdSessionRequestBody;", "(Lcom/softlabs/network/model/request/smartId/SmartIdSessionRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SmartIdRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy service$delegate;

    public SmartIdRepository() {
        final SmartIdRepository smartIdRepository = this;
        this.service$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<SmartIdApi>() { // from class: com.softlabs.bet20.architecture.features.smart_id.data.SmartIdRepository$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.softlabs.network.api.smartId.SmartIdApi] */
            @Override // kotlin.jvm.functions.Function0
            public final SmartIdApi invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(SmartIdApi.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SmartIdApi getService() {
        return (SmartIdApi) this.service$delegate.getValue();
    }

    public final Object getSmartIdSession(SmartIdSessionRequestBody smartIdSessionRequestBody, Continuation<? super ApiResult<SmartIdSessionResponse>> continuation) {
        return UtilsKt.handleRequest$default(false, Reflection.getOrCreateKotlinClass(BaseErrorResponse.class), new SmartIdRepository$getSmartIdSession$2(this, smartIdSessionRequestBody, null), continuation, 1, null);
    }

    public final Object getSmartIdData(GetSmartIdDataRequestBody getSmartIdDataRequestBody, Continuation<? super ApiResult<SmartIdDataResponse>> continuation) {
        return UtilsKt.handleRequest$default(false, Reflection.getOrCreateKotlinClass(BaseErrorResponse.class), new SmartIdRepository$getSmartIdData$2(this, getSmartIdDataRequestBody, null), continuation, 1, null);
    }

    public final Object authBySmartId(AuthBySmartIdRequestBody authBySmartIdRequestBody, Continuation<? super BaseApiResponse<AuthResponse>> continuation) {
        return getService().authBySmartId(authBySmartIdRequestBody, continuation);
    }
}
