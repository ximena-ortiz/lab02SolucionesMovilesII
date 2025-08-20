package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase;
import com.softlabs.network.model.response.configurations.ConfigTax;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: BetUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$getStakes$1$freeBetJob$1", f = "BetUseCase.kt", i = {}, l = {452, 461}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class BetUseCase$getStakes$1$freeBetJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<List<BetUseCase.Stakes>> $fastStakes;
    final /* synthetic */ Ref.ObjectRef<ConfigTax> $taxes;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BetUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetUseCase$getStakes$1$freeBetJob$1(BetUseCase betUseCase, Ref.ObjectRef<ConfigTax> objectRef, Ref.ObjectRef<List<BetUseCase.Stakes>> objectRef2, Continuation<? super BetUseCase$getStakes$1$freeBetJob$1> continuation) {
        super(2, continuation);
        this.this$0 = betUseCase;
        this.$taxes = objectRef;
        this.$fastStakes = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BetUseCase$getStakes$1$freeBetJob$1(this.this$0, this.$taxes, this.$fastStakes, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BetUseCase$getStakes$1$freeBetJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, com.softlabs.network.model.response.configurations.ConfigTax] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L26
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r0 = r10.L$1
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r1 = r10.L$0
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L7d
        L1a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L22:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L3b
        L26:
            kotlin.ResultKt.throwOnFailure(r11)
            com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase r11 = r10.this$0
            com.softlabs.domain.userConfiguration.UserConfigurationManager r11 = com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase.access$getUserConfigurationManager$p(r11)
            r1 = r10
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r10.label = r3
            java.lang.Object r11 = r11.getUserConfiguration(r1)
            if (r11 != r0) goto L3b
            return r0
        L3b:
            com.softlabs.database.entities.userConfiguration.UserConfigurationEntity r11 = (com.softlabs.database.entities.userConfiguration.UserConfigurationEntity) r11
            kotlin.jvm.internal.Ref$ObjectRef<com.softlabs.network.model.response.configurations.ConfigTax> r1 = r10.$taxes
            com.softlabs.network.model.response.configurations.ConfigTax r9 = new com.softlabs.network.model.response.configurations.ConfigTax
            boolean r4 = r11.isTaxEnabled()
            int r3 = r11.getStrategyTypeTax()
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            float r6 = r11.getWinTaxPercent()
            float r7 = r11.getExciseTaxPercent()
            float r8 = r11.getMinOddWhenTaxApplied()
            r3 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            r1.element = r9
            kotlin.jvm.internal.Ref$ObjectRef<java.util.List<com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$Stakes>> r1 = r10.$fastStakes
            java.util.HashMap r11 = r11.getFastAmounts()
            com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase r3 = r10.this$0
            com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager r3 = com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase.access$getUserCurrencyCodeManager$p(r3)
            r4 = r10
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r10.L$0 = r1
            r10.L$1 = r11
            r10.label = r2
            java.lang.Object r2 = r3.getUserCurrencyCode(r4)
            if (r2 != r0) goto L7b
            return r0
        L7b:
            r0 = r11
            r11 = r2
        L7d:
            java.lang.Object r11 = r0.get(r11)
            java.util.List r11 = (java.util.List) r11
            if (r11 == 0) goto Lb5
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r11, r2)
            r0.<init>(r2)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r11 = r11.iterator()
        L98:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto Lb2
            java.lang.Object r2 = r11.next()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$Stakes$Stake r3 = new com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$Stakes$Stake
            float r2 = (float) r2
            r3.<init>(r2)
            r0.add(r3)
            goto L98
        Lb2:
            java.util.List r0 = (java.util.List) r0
            goto Lb9
        Lb5:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        Lb9:
            r1.element = r0
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$getStakes$1$freeBetJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
