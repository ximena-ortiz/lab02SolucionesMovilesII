package com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino;

import com.softlabs.bet20.architecture.features.more.vipProgram.data.VipWidgetManager;
import com.softlabs.network.model.response.vipWidget.VipWidgetResponse;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VipCasinoViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$getVipCasinoWidgetData$1", f = "VipCasinoViewModel.kt", i = {}, l = {31, 33}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VipCasinoViewModel$getVipCasinoWidgetData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VipCasinoViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipCasinoViewModel$getVipCasinoWidgetData$1(VipCasinoViewModel vipCasinoViewModel, Continuation<? super VipCasinoViewModel$getVipCasinoWidgetData$1> continuation) {
        super(2, continuation);
        this.this$0 = vipCasinoViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VipCasinoViewModel$getVipCasinoWidgetData$1 vipCasinoViewModel$getVipCasinoWidgetData$1 = new VipCasinoViewModel$getVipCasinoWidgetData$1(this.this$0, continuation);
        vipCasinoViewModel$getVipCasinoWidgetData$1.L$0 = obj;
        return vipCasinoViewModel$getVipCasinoWidgetData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VipCasinoViewModel$getVipCasinoWidgetData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VipWidgetManager vipWidgetManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            vipWidgetManager = this.this$0.vipWidgetManager;
            Flow<VipWidgetResponse> vipCasinoModel = vipWidgetManager.getVipCasinoModel();
            this.label = 1;
            obj = FlowKt.stateIn(vipCasinoModel, (CoroutineScope) this.L$0, this);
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
        this.label = 2;
        if (((StateFlow) obj).collect(new AnonymousClass1(this.this$0), this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipCasinoViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;", "vipCasino", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$getVipCasinoWidgetData$1$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 implements FlowCollector<VipWidgetResponse> {
        final /* synthetic */ VipCasinoViewModel this$0;

        AnonymousClass1(VipCasinoViewModel vipCasinoViewModel) {
            this.this$0 = vipCasinoViewModel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
        /* JADX WARN: Type inference failed for: r6v3, types: [androidx.lifecycle.MutableLiveData] */
        /* renamed from: emit  reason: avoid collision after fix types in other method */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit2(com.softlabs.network.model.response.vipWidget.VipWidgetResponse r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$getVipCasinoWidgetData$1$1$emit$1
                if (r0 == 0) goto L14
                r0 = r7
                com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$getVipCasinoWidgetData$1$1$emit$1 r0 = (com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$getVipCasinoWidgetData$1$1$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r7 = r0.label
                int r7 = r7 - r2
                r0.label = r7
                goto L19
            L14:
                com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$getVipCasinoWidgetData$1$1$emit$1 r0 = new com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$getVipCasinoWidgetData$1$1$emit$1
                r0.<init>(r5, r7)
            L19:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L36
                if (r2 != r3) goto L2e
                java.lang.Object r6 = r0.L$0
                androidx.lifecycle.MutableLiveData r6 = (androidx.lifecycle.MutableLiveData) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L53
            L2e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L36:
                kotlin.ResultKt.throwOnFailure(r7)
                com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel r7 = r5.this$0
                androidx.lifecycle.MutableLiveData r7 = r7.getVipCasinoLiveData()
                com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel r2 = r5.this$0
                com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal.GetVipCasinoUseCase r2 = com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel.access$getGetVipCasinoUseCase$p(r2)
                r0.L$0 = r7
                r0.label = r3
                java.lang.Object r6 = r2.execute(r6, r0)
                if (r6 != r1) goto L50
                return r1
            L50:
                r4 = r7
                r7 = r6
                r6 = r4
            L53:
                r6.postValue(r7)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel$getVipCasinoWidgetData$1.AnonymousClass1.emit2(com.softlabs.network.model.response.vipWidget.VipWidgetResponse, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(VipWidgetResponse vipWidgetResponse, Continuation continuation) {
            return emit2(vipWidgetResponse, (Continuation<? super Unit>) continuation);
        }
    }
}
