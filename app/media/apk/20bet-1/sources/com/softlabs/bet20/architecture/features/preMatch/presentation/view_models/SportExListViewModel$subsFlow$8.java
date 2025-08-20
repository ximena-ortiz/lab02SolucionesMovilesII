package com.softlabs.bet20.architecture.features.preMatch.presentation.view_models;

import com.softlabs.bet20.architecture.features.preMatch.data.models.SportsDiscipline;
import java.util.List;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u008a@"}, d2 = {"", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportsDiscipline;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$subsFlow$8", f = "SportExListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SportExListViewModel$subsFlow$8 extends SuspendLambda implements Function2<List<? extends SportsDiscipline>, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SportExListViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportExListViewModel$subsFlow$8(SportExListViewModel sportExListViewModel, Continuation<? super SportExListViewModel$subsFlow$8> continuation) {
        super(2, continuation);
        this.this$0 = sportExListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportExListViewModel$subsFlow$8 sportExListViewModel$subsFlow$8 = new SportExListViewModel$subsFlow$8(this.this$0, continuation);
        sportExListViewModel$subsFlow$8.L$0 = obj;
        return sportExListViewModel$subsFlow$8;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends SportsDiscipline> list, Continuation<? super Unit> continuation) {
        return invoke2((List<SportsDiscipline>) list, continuation);
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final Object invoke2(List<SportsDiscipline> list, Continuation<? super Unit> continuation) {
        return ((SportExListViewModel$subsFlow$8) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getDataOutrightsLiveData().postValue((List) this.L$0);
        return Unit.INSTANCE;
    }
}
