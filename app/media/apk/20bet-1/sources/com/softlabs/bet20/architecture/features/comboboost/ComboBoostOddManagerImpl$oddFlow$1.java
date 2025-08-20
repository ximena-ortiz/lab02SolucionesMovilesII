package com.softlabs.bet20.architecture.features.comboboost;

import com.softlabs.bet20.architecture.features.comboboost.ComboBoostOddManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* compiled from: ComboBoostOddManager.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/comboboost/ComboBoostOddManager$ComboBoostOdd;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.comboboost.ComboBoostOddManagerImpl$oddFlow$1", f = "ComboBoostOddManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class ComboBoostOddManagerImpl$oddFlow$1 extends SuspendLambda implements Function2<ComboBoostOddManager.ComboBoostOdd, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ComboBoostOddManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboBoostOddManagerImpl$oddFlow$1(ComboBoostOddManagerImpl comboBoostOddManagerImpl, Continuation<? super ComboBoostOddManagerImpl$oddFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = comboBoostOddManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComboBoostOddManagerImpl$oddFlow$1 comboBoostOddManagerImpl$oddFlow$1 = new ComboBoostOddManagerImpl$oddFlow$1(this.this$0, continuation);
        comboBoostOddManagerImpl$oddFlow$1.L$0 = obj;
        return comboBoostOddManagerImpl$oddFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ComboBoostOddManager.ComboBoostOdd comboBoostOdd, Continuation<? super Unit> continuation) {
        return ((ComboBoostOddManagerImpl$oddFlow$1) create(comboBoostOdd, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ComboBoostOddManager.ComboBoostOdd comboBoostOdd = (ComboBoostOddManager.ComboBoostOdd) this.L$0;
            this.this$0.lastShowedOdd = comboBoostOdd != null ? Boxing.boxFloat(comboBoostOdd.getOdd()) : null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
