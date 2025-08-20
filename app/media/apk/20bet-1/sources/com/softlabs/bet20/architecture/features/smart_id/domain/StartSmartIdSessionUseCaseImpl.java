package com.softlabs.bet20.architecture.features.smart_id.domain;

import com.softlabs.bet20.architecture.features.smart_id.data.SmartIdRepository;
import com.softlabs.network.model.request.smartId.SmartIdSessionRequestBody;
import com.softlabs.network.model.response.smartId.SmartIdSessionResponse;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: StartSmartIdSessionUseCase.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/smart_id/domain/StartSmartIdSessionUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/smart_id/domain/StartSmartIdSessionUseCase;", "smartIdRepository", "Lcom/softlabs/bet20/architecture/features/smart_id/data/SmartIdRepository;", "(Lcom/softlabs/bet20/architecture/features/smart_id/data/SmartIdRepository;)V", "errorMessageFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getErrorMessageFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "execute", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/smartId/SmartIdSessionResponse;", "input", "Lcom/softlabs/network/model/request/smartId/SmartIdSessionRequestBody;", "(Lcom/softlabs/network/model/request/smartId/SmartIdSessionRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StartSmartIdSessionUseCaseImpl implements StartSmartIdSessionUseCase {
    public static final int $stable = 8;
    private final MutableStateFlow<String> errorMessageFlow;
    private final SmartIdRepository smartIdRepository;

    public StartSmartIdSessionUseCaseImpl(SmartIdRepository smartIdRepository) {
        Intrinsics.checkNotNullParameter(smartIdRepository, "smartIdRepository");
        this.smartIdRepository = smartIdRepository;
        this.errorMessageFlow = StateFlowKt.MutableStateFlow(null);
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(SmartIdSessionRequestBody smartIdSessionRequestBody, Continuation<? super ApiResult<? extends SmartIdSessionResponse>> continuation) {
        return execute2(smartIdSessionRequestBody, (Continuation<? super ApiResult<SmartIdSessionResponse>>) continuation);
    }

    public final MutableStateFlow<String> getErrorMessageFlow() {
        return this.errorMessageFlow;
    }

    /* renamed from: execute  reason: avoid collision after fix types in other method */
    public Object execute2(SmartIdSessionRequestBody smartIdSessionRequestBody, Continuation<? super ApiResult<SmartIdSessionResponse>> continuation) {
        return this.smartIdRepository.getSmartIdSession(smartIdSessionRequestBody, continuation);
    }
}
