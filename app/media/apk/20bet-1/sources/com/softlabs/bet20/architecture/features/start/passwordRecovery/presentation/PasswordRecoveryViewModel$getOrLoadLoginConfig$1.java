package com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PasswordRecoveryViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel$getOrLoadLoginConfig$1", f = "PasswordRecoveryViewModel.kt", i = {0}, l = {82, 83, 85}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class PasswordRecoveryViewModel$getOrLoadLoginConfig$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PasswordRecoveryViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryViewModel$getOrLoadLoginConfig$1(PasswordRecoveryViewModel passwordRecoveryViewModel, Continuation<? super PasswordRecoveryViewModel$getOrLoadLoginConfig$1> continuation) {
        super(2, continuation);
        this.this$0 = passwordRecoveryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PasswordRecoveryViewModel$getOrLoadLoginConfig$1 passwordRecoveryViewModel$getOrLoadLoginConfig$1 = new PasswordRecoveryViewModel$getOrLoadLoginConfig$1(this.this$0, continuation);
        passwordRecoveryViewModel$getOrLoadLoginConfig$1.L$0 = obj;
        return passwordRecoveryViewModel$getOrLoadLoginConfig$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PasswordRecoveryViewModel$getOrLoadLoginConfig$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L29
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 == r2) goto L19
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L19:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6d
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L56
        L21:
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L45
        L29:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            r1 = r7
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel r7 = r6.this$0
            com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManager r7 = com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel.access$getLoginConfigurationManager$p(r7)
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.L$0 = r1
            r6.label = r4
            java.lang.Object r7 = r7.tryToLoadLoginConfiguration(r5)
            if (r7 != r0) goto L45
            return r0
        L45:
            kotlinx.coroutines.flow.Flow r7 = (kotlinx.coroutines.flow.Flow) r7
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5 = 0
            r6.L$0 = r5
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.stateIn(r7, r1, r4)
            if (r7 != r0) goto L56
            return r0
        L56:
            kotlinx.coroutines.flow.StateFlow r7 = (kotlinx.coroutines.flow.StateFlow) r7
            com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel$getOrLoadLoginConfig$1$1 r1 = new com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel$getOrLoadLoginConfig$1$1
            com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel r3 = r6.this$0
            r1.<init>()
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.label = r2
            java.lang.Object r7 = r7.collect(r1, r3)
            if (r7 != r0) goto L6d
            return r0
        L6d:
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel$getOrLoadLoginConfig$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
