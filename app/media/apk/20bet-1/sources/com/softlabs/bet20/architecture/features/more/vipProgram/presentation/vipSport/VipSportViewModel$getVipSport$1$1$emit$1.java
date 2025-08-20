package com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipSport;

import com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipSport.VipSportViewModel$getVipSport$1;
import com.softlabs.network.model.response.vipWidget.VipWidgetResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VipSportViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipSport.VipSportViewModel$getVipSport$1$1", f = "VipSportViewModel.kt", i = {}, l = {34}, m = "emit", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VipSportViewModel$getVipSport$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VipSportViewModel$getVipSport$1.AnonymousClass1 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipSportViewModel$getVipSport$1$1$emit$1(VipSportViewModel$getVipSport$1.AnonymousClass1 anonymousClass1, Continuation<? super VipSportViewModel$getVipSport$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit2((VipWidgetResponse) null, (Continuation<? super Unit>) this);
    }
}
