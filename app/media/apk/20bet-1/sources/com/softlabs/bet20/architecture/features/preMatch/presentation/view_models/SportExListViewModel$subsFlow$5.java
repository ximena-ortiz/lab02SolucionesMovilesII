package com.softlabs.bet20.architecture.features.preMatch.presentation.view_models;

import com.softlabs.bet20.architecture.features.eventlist.domain.EventListUseCase;
import com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SportExListViewModel.kt */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"", "it", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$subsFlow$5", f = "SportExListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SportExListViewModel$subsFlow$5 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SportExListViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportExListViewModel$subsFlow$5(SportExListViewModel sportExListViewModel, Continuation<? super SportExListViewModel$subsFlow$5> continuation) {
        super(2, continuation);
        this.this$0 = sportExListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportExListViewModel$subsFlow$5 sportExListViewModel$subsFlow$5 = new SportExListViewModel$subsFlow$5(this.this$0, continuation);
        sportExListViewModel$subsFlow$5.L$0 = obj;
        return sportExListViewModel$subsFlow$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
        return ((SportExListViewModel$subsFlow$5) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EventListUseCase eventListUseCase;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (((Unit) this.L$0) != null) {
            eventListUseCase = this.this$0.getEventListUseCase();
            eventListUseCase.getNavigateToLoginFlow().setValue(null);
            this.this$0.getNavigationLiveData().postValue(SportExListViewModel.Navigation.NavToLoginDialog.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}
