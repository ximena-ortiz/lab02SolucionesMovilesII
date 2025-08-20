package com.softlabs.bet20.architecture.features.fullEvent.domain;

import com.softlabs.socket.domain.model.payload.EventChangedPayload;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventUseCase.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/EventChangedPayload;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.domain.FullEventUseCase$subscribeOnEvents$4", f = "FullEventUseCase.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class FullEventUseCase$subscribeOnEvents$4 extends SuspendLambda implements Function2<EventChangedPayload, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FullEventUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventUseCase$subscribeOnEvents$4(FullEventUseCase fullEventUseCase, Continuation<? super FullEventUseCase$subscribeOnEvents$4> continuation) {
        super(2, continuation);
        this.this$0 = fullEventUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullEventUseCase$subscribeOnEvents$4 fullEventUseCase$subscribeOnEvents$4 = new FullEventUseCase$subscribeOnEvents$4(this.this$0, continuation);
        fullEventUseCase$subscribeOnEvents$4.L$0 = obj;
        return fullEventUseCase$subscribeOnEvents$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EventChangedPayload eventChangedPayload, Continuation<? super Unit> continuation) {
        return ((FullEventUseCase$subscribeOnEvents$4) create(eventChangedPayload, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FullEventDomainModel value;
        GeneralFieldsForEvent generalFields;
        GeneralFieldsForEvent generalFields2;
        GeneralFieldsForEvent generalFields3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EventChangedPayload eventChangedPayload = (EventChangedPayload) this.L$0;
            FullEventDomainModel value2 = this.this$0.getEventFlow().getValue();
            boolean z = false;
            if (value2 != null && (generalFields3 = value2.getGeneralFields()) != null && generalFields3.getEventId() == eventChangedPayload.getEventId()) {
                z = true;
            }
            if (!z) {
                Integer eventType = eventChangedPayload.getEventType();
                FullEventDomainModel value3 = this.this$0.getEventFlow().getValue();
                if (!Intrinsics.areEqual(eventType, (value3 == null || (generalFields2 = value3.getGeneralFields()) == null) ? null : Boxing.boxInt(generalFields2.getEventType())) && (value = this.this$0.getEventFlow().getValue()) != null && (generalFields = value.getGeneralFields()) != null) {
                    long eventId = generalFields.getEventId();
                    FullEventUseCase fullEventUseCase = this.this$0;
                    this.label = 1;
                    if (fullEventUseCase.getEventList(eventId, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
