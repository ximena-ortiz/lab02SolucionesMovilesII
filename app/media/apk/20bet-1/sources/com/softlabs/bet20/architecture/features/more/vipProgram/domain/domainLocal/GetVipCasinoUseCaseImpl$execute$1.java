package com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal;

import com.softlabs.bet20.architecture.features.more.vipProgram.data.models.VipCasinoWidgetData;
import com.softlabs.network.model.response.vipWidget.VipWidgetResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetVipCasinoUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal.GetVipCasinoUseCaseImpl", f = "GetVipCasinoUseCaseImpl.kt", i = {}, l = {21}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GetVipCasinoUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetVipCasinoUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetVipCasinoUseCaseImpl$execute$1(GetVipCasinoUseCaseImpl getVipCasinoUseCaseImpl, Continuation<? super GetVipCasinoUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getVipCasinoUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((VipWidgetResponse) null, (Continuation<? super VipCasinoWidgetData>) this);
    }
}
