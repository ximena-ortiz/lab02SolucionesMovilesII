package com.softlabs.bet20.architecture.features.eventlist.data;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData;
import com.softlabs.socket.domain.model.payload.OddsChangePayload;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventsRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl$subscribeForOddsChange$1", f = "EventsRepositoryImpl.kt", i = {}, l = {Opcodes.ARRAYLENGTH, Opcodes.ARRAYLENGTH}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EventsRepositoryImpl$subscribeForOddsChange$1 extends SuspendLambda implements Function2<OddsChangePayload, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<EventListDomainData.Outcome, Boolean, Unit> $outcomeClick;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EventsRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EventsRepositoryImpl$subscribeForOddsChange$1(EventsRepositoryImpl eventsRepositoryImpl, Function2<? super EventListDomainData.Outcome, ? super Boolean, Unit> function2, Continuation<? super EventsRepositoryImpl$subscribeForOddsChange$1> continuation) {
        super(2, continuation);
        this.this$0 = eventsRepositoryImpl;
        this.$outcomeClick = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EventsRepositoryImpl$subscribeForOddsChange$1 eventsRepositoryImpl$subscribeForOddsChange$1 = new EventsRepositoryImpl$subscribeForOddsChange$1(this.this$0, this.$outcomeClick, continuation);
        eventsRepositoryImpl$subscribeForOddsChange$1.L$0 = obj;
        return eventsRepositoryImpl$subscribeForOddsChange$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OddsChangePayload oddsChangePayload, Continuation<? super Unit> continuation) {
        return ((EventsRepositoryImpl$subscribeForOddsChange$1) create(oddsChangePayload, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ca A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            r32 = this;
            r0 = r32
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L29
            if (r2 == r4) goto L1d
            if (r2 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r33)
            goto Lcb
        L15:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L1d:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.MutableStateFlow r2 = (kotlinx.coroutines.flow.MutableStateFlow) r2
            kotlin.ResultKt.throwOnFailure(r33)
            r7 = r2
            r2 = r33
            goto Lbf
        L29:
            kotlin.ResultKt.throwOnFailure(r33)
            java.lang.Object r2 = r0.L$0
            com.softlabs.socket.domain.model.payload.OddsChangePayload r2 = (com.softlabs.socket.domain.model.payload.OddsChangePayload) r2
            com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl r5 = r0.this$0
            long r6 = r2.getEventId()
            int r8 = r2.getEventType()
            com.softlabs.bet20.architecture.features.eventlist.data.EventData$Event r5 = com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl.access$getEventById(r5, r6, r8)
            if (r5 == 0) goto Lcb
            java.util.List r5 = r2.getOdds()
            com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl r6 = r0.this$0
            com.softlabs.bet20.architecture.features.eventlist.data.EventData r7 = com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl.access$getEventListData$p(r6)
            if (r7 == 0) goto Lcb
            com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl r6 = r0.this$0
            kotlin.jvm.functions.Function2<com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$Outcome, java.lang.Boolean, kotlin.Unit> r14 = r0.$outcomeClick
            com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRelations r15 = r7.getRelations()
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 16383(0x3fff, float:2.2957E-41)
            r31 = 0
            com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRelations r13 = com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRelations.copy$default(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            java.util.HashMap r8 = r13.getOdds()
            java.util.Map r8 = (java.util.Map) r8
            long r9 = r2.getEventId()
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            java.util.List r5 = com.softlabs.bet20.architecture.features.fullEvent.domain.MapToDomainKt.toFullEventMarketList(r5)
            java.util.Collection r5 = (java.util.Collection) r5
            r9.<init>(r5)
            r8.put(r2, r9)
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            long r15 = java.lang.System.currentTimeMillis()
            r2 = 31
            r5 = r14
            r14 = r15
            r16 = r2
            com.softlabs.bet20.architecture.features.eventlist.data.EventData r2 = com.softlabs.bet20.architecture.features.eventlist.data.EventData.copy$default(r7, r8, r9, r10, r11, r12, r13, r14, r16, r17)
            com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl.access$setEventListData$p(r6, r2)
            boolean r7 = com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl.access$isLoadingRunning$p(r6)
            if (r7 != 0) goto Lcb
            kotlinx.coroutines.flow.MutableStateFlow r7 = com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl.access$get_updateEventFlow$p(r6)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r2 = r6.process(r2, r5, r0)
            if (r2 != r1) goto Lbf
            return r1
        Lbf:
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r2 = r7.emit(r2, r0)
            if (r2 != r1) goto Lcb
            return r1
        Lcb:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl$subscribeForOddsChange$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
