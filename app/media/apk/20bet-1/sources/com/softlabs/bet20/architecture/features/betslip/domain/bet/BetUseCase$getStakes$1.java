package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase;
import com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance.UserBalanceWithBonusBalanceManager;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BetUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$getStakes$1", f = "BetUseCase.kt", i = {0, 1, 1, 1, 1, 1}, l = {444, 473}, m = "invokeSuspend", n = {"$this$launch", "walletStakes", "bonusStakes", "riskFreeStakes", "fastStakes", "taxes"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes5.dex */
public final class BetUseCase$getStakes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ BetUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetUseCase$getStakes$1(BetUseCase betUseCase, Continuation<? super BetUseCase$getStakes$1> continuation) {
        super(2, continuation);
        this.this$0 = betUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BetUseCase$getStakes$1 betUseCase$getStakes$1 = new BetUseCase$getStakes$1(this.this$0, continuation);
        betUseCase$getStakes$1.L$0 = obj;
        return betUseCase$getStakes$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BetUseCase$getStakes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List, T] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List, T] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List, T] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        UserBalanceWithBonusBalanceManager userBalanceWithBonusBalanceManager;
        Object balanceWithBonusBalance;
        List listOf;
        Deferred async$default;
        Deferred async$default2;
        Deferred async$default3;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            userBalanceWithBonusBalanceManager = this.this$0.userBalanceWithBonusBalanceManager;
            this.L$0 = coroutineScope;
            this.label = 1;
            balanceWithBonusBalance = userBalanceWithBonusBalanceManager.getBalanceWithBonusBalance(this);
            if (balanceWithBonusBalance == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i == 2) {
                objectRef4 = (Ref.ObjectRef) this.L$4;
                objectRef3 = (Ref.ObjectRef) this.L$3;
                objectRef2 = (Ref.ObjectRef) this.L$2;
                objectRef = (Ref.ObjectRef) this.L$1;
                listOf = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.this$0.getConfigTaxes().setValue(objectRef4.element);
                this.this$0.getFreeBetFlow().setValue(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listOf, (Iterable) objectRef2.element), (Iterable) objectRef.element), (Iterable) objectRef3.element));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            balanceWithBonusBalance = obj;
        }
        listOf = CollectionsKt.listOf(new BetUseCase.Stakes.WalletStake(((Number) balanceWithBonusBalance).floatValue()));
        Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
        objectRef5.element = CollectionsKt.emptyList();
        Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
        objectRef6.element = CollectionsKt.emptyList();
        Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
        objectRef7.element = CollectionsKt.emptyList();
        Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
        async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new BetUseCase$getStakes$1$freeBetJob$1(this.this$0, objectRef8, objectRef7, null), 3, null);
        async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new BetUseCase$getStakes$1$freeBetJob$2(this.this$0, objectRef5, null), 3, null);
        async$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new BetUseCase$getStakes$1$freeBetJob$3(objectRef6, this.this$0, null), 3, null);
        Deferred[] deferredArr = {async$default, async$default2, async$default3};
        this.L$0 = listOf;
        this.L$1 = objectRef5;
        this.L$2 = objectRef6;
        this.L$3 = objectRef7;
        this.L$4 = objectRef8;
        this.label = 2;
        if (AwaitKt.awaitAll(CollectionsKt.listOf((Object[]) deferredArr), this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        objectRef = objectRef5;
        objectRef2 = objectRef6;
        objectRef3 = objectRef7;
        objectRef4 = objectRef8;
        this.this$0.getConfigTaxes().setValue(objectRef4.element);
        this.this$0.getFreeBetFlow().setValue(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listOf, (Iterable) objectRef2.element), (Iterable) objectRef.element), (Iterable) objectRef3.element));
        return Unit.INSTANCE;
    }
}
