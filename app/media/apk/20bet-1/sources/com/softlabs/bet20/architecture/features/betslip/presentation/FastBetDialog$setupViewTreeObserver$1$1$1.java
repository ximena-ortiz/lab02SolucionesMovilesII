package com.softlabs.bet20.architecture.features.betslip.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FastBetDialog.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.presentation.FastBetDialog$setupViewTreeObserver$1$1$1", f = "FastBetDialog.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FastBetDialog$setupViewTreeObserver$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FastBetDialog this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastBetDialog$setupViewTreeObserver$1$1$1(FastBetDialog fastBetDialog, Continuation<? super FastBetDialog$setupViewTreeObserver$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = fastBetDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FastBetDialog$setupViewTreeObserver$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FastBetDialog$setupViewTreeObserver$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
        r6 = r5.this$0.swipeImageTouchListener;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L28
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r5.label = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r6)
            if (r6 != r0) goto L28
            return r0
        L28:
            com.softlabs.bet20.architecture.features.betslip.presentation.FastBetDialog r6 = r5.this$0
            com.softlabs.bet20.databinding.ViewFastBetBinding r6 = com.softlabs.bet20.architecture.features.betslip.presentation.FastBetDialog.access$getBinding(r6)
            com.google.android.material.textfield.TextInputEditText r6 = r6.amountEditText
            boolean r6 = r6.isFocused()
            if (r6 != 0) goto L42
            com.softlabs.bet20.architecture.features.betslip.presentation.FastBetDialog r6 = r5.this$0
            com.softlabs.bet20.architecture.features.betslip.presentation.utils.SwipeDialogTouchListener r6 = com.softlabs.bet20.architecture.features.betslip.presentation.FastBetDialog.access$getSwipeImageTouchListener$p(r6)
            if (r6 != 0) goto L3f
            goto L42
        L3f:
            r6.setAllowAnimations(r2)
        L42:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.presentation.FastBetDialog$setupViewTreeObserver$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
