package com.softlabs.bet20.architecture.features.events.presentation;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListInterface;
import com.softlabs.network.model.response.events.EventStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.events.presentation.EventsViewModel$getEventList$1", f = "EventsViewModel.kt", i = {}, l = {Opcodes.F2I}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EventsViewModel$getEventList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long[] $leagueIds;
    final /* synthetic */ EventStatus $mode;
    final /* synthetic */ long $sportId;
    final /* synthetic */ String $strDateFrom;
    final /* synthetic */ String $strDateTo;
    int label;
    final /* synthetic */ EventsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventsViewModel$getEventList$1(EventsViewModel eventsViewModel, EventStatus eventStatus, long j, long[] jArr, String str, String str2, Continuation<? super EventsViewModel$getEventList$1> continuation) {
        super(2, continuation);
        this.this$0 = eventsViewModel;
        this.$mode = eventStatus;
        this.$sportId = j;
        this.$leagueIds = jArr;
        this.$strDateFrom = str;
        this.$strDateTo = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventsViewModel$getEventList$1(this.this$0, this.$mode, this.$sportId, this.$leagueIds, this.$strDateFrom, this.$strDateTo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EventsViewModel$getEventList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (EventListInterface.DefaultImpls.getEventList$default(this.this$0.getEventListUseCase(), null, this.$mode, Boxing.boxLong(this.$sportId), null, this.$leagueIds, false, false, this.$strDateFrom, this.$strDateTo, this, 73, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
