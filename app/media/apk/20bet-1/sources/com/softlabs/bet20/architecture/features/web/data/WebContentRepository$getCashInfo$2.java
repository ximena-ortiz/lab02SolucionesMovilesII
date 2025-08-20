package com.softlabs.bet20.architecture.features.web.data;

import com.softlabs.bet20.architecture.features.web.domain.CashType;
import com.softlabs.network.api.userinfo.PaySessionApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.userInfo.CashInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WebContentRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/userInfo/CashInfo;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.web.data.WebContentRepository$getCashInfo$2", f = "WebContentRepository.kt", i = {}, l = {14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WebContentRepository$getCashInfo$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<CashInfo>>, Object> {
    final /* synthetic */ CashType $paymentType;
    int label;
    final /* synthetic */ WebContentRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebContentRepository$getCashInfo$2(WebContentRepository webContentRepository, CashType cashType, Continuation<? super WebContentRepository$getCashInfo$2> continuation) {
        super(1, continuation);
        this.this$0 = webContentRepository;
        this.$paymentType = cashType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebContentRepository$getCashInfo$2(this.this$0, this.$paymentType, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<CashInfo>> continuation) {
        return ((WebContentRepository$getCashInfo$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaySessionApi paySessionApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            paySessionApi = this.this$0.paySessionApi;
            this.label = 1;
            obj = paySessionApi.getCashInfo(this.$paymentType.getNameType(), this);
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
