package com.softlabs.bet20.architecture.features.preMatch.presentation.view_models;

import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchMode;
import com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchUseCase;
import com.softlabs.core.domain.OperationStatus;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SportExListViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$getCalendarDataOfDisplayMode$1", f = "SportExListViewModel.kt", i = {}, l = {310, 311}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SportExListViewModel$getCalendarDataOfDisplayMode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PreMatchMode $preMatchMode;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SportExListViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportExListViewModel$getCalendarDataOfDisplayMode$1(SportExListViewModel sportExListViewModel, PreMatchMode preMatchMode, Continuation<? super SportExListViewModel$getCalendarDataOfDisplayMode$1> continuation) {
        super(2, continuation);
        this.this$0 = sportExListViewModel;
        this.$preMatchMode = preMatchMode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportExListViewModel$getCalendarDataOfDisplayMode$1 sportExListViewModel$getCalendarDataOfDisplayMode$1 = new SportExListViewModel$getCalendarDataOfDisplayMode$1(this.this$0, this.$preMatchMode, continuation);
        sportExListViewModel$getCalendarDataOfDisplayMode$1.L$0 = obj;
        return sportExListViewModel$getCalendarDataOfDisplayMode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportExListViewModel$getCalendarDataOfDisplayMode$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PreMatchUseCase preMatchUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            preMatchUseCase = this.this$0.sportExUseCase;
            MutableStateFlow<OperationStatus<Unit>> calendarDataStateFlow = preMatchUseCase.getCalendarDataStateFlow();
            this.label = 1;
            obj = FlowKt.stateIn(calendarDataStateFlow, (CoroutineScope) this.L$0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new KotlinNothingValueException();
        } else {
            ResultKt.throwOnFailure(obj);
        }
        final SportExListViewModel sportExListViewModel = this.this$0;
        final PreMatchMode preMatchMode = this.$preMatchMode;
        this.label = 2;
        if (((StateFlow) obj).collect(new FlowCollector<OperationStatus<? extends Unit>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$getCalendarDataOfDisplayMode$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(OperationStatus<? extends Unit> operationStatus, Continuation continuation) {
                return emit2((OperationStatus<Unit>) operationStatus, (Continuation<? super Unit>) continuation);
            }

            /* renamed from: emit  reason: avoid collision after fix types in other method */
            public final Object emit2(OperationStatus<Unit> operationStatus, Continuation<? super Unit> continuation) {
                PreMatchUseCase preMatchUseCase2;
                if (operationStatus instanceof OperationStatus.Success) {
                    preMatchUseCase2 = SportExListViewModel.this.sportExUseCase;
                    SportExListViewModel.updateVisual$default(SportExListViewModel.this, null, preMatchMode, preMatchUseCase2.getCalendarDataOfDisplayMode(preMatchMode), 1, null);
                }
                return Unit.INSTANCE;
            }
        }, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        throw new KotlinNothingValueException();
    }
}
