package com.softlabs.bet20.architecture.features.smart_id.data;

import com.softlabs.network.api.smartId.SmartIdApi;
import com.softlabs.network.model.request.smartId.SmartIdSessionRequestBody;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.smartId.SmartIdSessionResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SmartIdRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/smartId/SmartIdSessionResponse;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.smart_id.data.SmartIdRepository$getSmartIdSession$2", f = "SmartIdRepository.kt", i = {}, l = {16}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SmartIdRepository$getSmartIdSession$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<SmartIdSessionResponse>>, Object> {
    final /* synthetic */ SmartIdSessionRequestBody $requestBody;
    int label;
    final /* synthetic */ SmartIdRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartIdRepository$getSmartIdSession$2(SmartIdRepository smartIdRepository, SmartIdSessionRequestBody smartIdSessionRequestBody, Continuation<? super SmartIdRepository$getSmartIdSession$2> continuation) {
        super(1, continuation);
        this.this$0 = smartIdRepository;
        this.$requestBody = smartIdSessionRequestBody;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SmartIdRepository$getSmartIdSession$2(this.this$0, this.$requestBody, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<SmartIdSessionResponse>> continuation) {
        return ((SmartIdRepository$getSmartIdSession$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SmartIdApi service;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            service = this.this$0.getService();
            this.label = 1;
            obj = service.getSmartIdSession(this.$requestBody, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
