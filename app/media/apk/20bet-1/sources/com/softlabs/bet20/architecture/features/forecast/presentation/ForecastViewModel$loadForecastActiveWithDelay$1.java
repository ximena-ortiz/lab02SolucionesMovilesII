package com.softlabs.bet20.architecture.features.forecast.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForecastViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$loadForecastActiveWithDelay$1", f = "ForecastViewModel.kt", i = {0}, l = {108, 109, 111}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class ForecastViewModel$loadForecastActiveWithDelay$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ForecastViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastViewModel$loadForecastActiveWithDelay$1(ForecastViewModel forecastViewModel, Continuation<? super ForecastViewModel$loadForecastActiveWithDelay$1> continuation) {
        super(1, continuation);
        this.this$0 = forecastViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ForecastViewModel$loadForecastActiveWithDelay$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((ForecastViewModel$loadForecastActiveWithDelay$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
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
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r0 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7a
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L58
            goto L51
        L23:
            java.lang.Object r1 = r6.L$0
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r1 = (com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel) r1
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L58
            goto L3f
        L2b:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r1 = r6.this$0
            kotlin.Result$Companion r7 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L58
            r6.L$0 = r1     // Catch: java.lang.Throwable -> L58
            r6.label = r4     // Catch: java.lang.Throwable -> L58
            r4 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r6)     // Catch: java.lang.Throwable -> L58
            if (r7 != r0) goto L3f
            return r0
        L3f:
            com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastActiveUseCase r7 = com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel.access$getLoadForecastActiveUseCase$p(r1)     // Catch: java.lang.Throwable -> L58
            com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastActiveLoadingState r1 = com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastActiveLoadingState.FROM_FORECAST     // Catch: java.lang.Throwable -> L58
            r4 = 0
            r6.L$0 = r4     // Catch: java.lang.Throwable -> L58
            r6.label = r3     // Catch: java.lang.Throwable -> L58
            java.lang.Object r7 = r7.execute(r1, r6)     // Catch: java.lang.Throwable -> L58
            if (r7 != r0) goto L51
            return r0
        L51:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L58
            java.lang.Object r7 = kotlin.Result.m7703constructorimpl(r7)     // Catch: java.lang.Throwable -> L58
            goto L63
        L58:
            r7 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m7703constructorimpl(r7)
        L63:
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r1 = r6.this$0
            boolean r3 = kotlin.Result.m7710isSuccessimpl(r7)
            if (r3 == 0) goto L7b
            r3 = r7
            kotlin.Unit r3 = (kotlin.Unit) r3
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r1 = com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel.access$collectForecastPresentationModel(r1, r6)
            if (r1 != r0) goto L79
            return r0
        L79:
            r0 = r7
        L7a:
            r7 = r0
        L7b:
            java.lang.Throwable r7 = kotlin.Result.m7706exceptionOrNullimpl(r7)
            if (r7 == 0) goto L86
            timber.log.Timber$Forest r0 = timber.log.Timber.Forest
            r0.e(r7)
        L86:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$loadForecastActiveWithDelay$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
