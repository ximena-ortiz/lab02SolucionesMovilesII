package com.softlabs.bet20.architecture.features.forecast.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForecastViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$loadForecastHistoryWithDelay$1", f = "ForecastViewModel.kt", i = {0}, l = {129, Opcodes.RETURN}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class ForecastViewModel$loadForecastHistoryWithDelay$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ForecastViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastViewModel$loadForecastHistoryWithDelay$1(ForecastViewModel forecastViewModel, Continuation<? super ForecastViewModel$loadForecastHistoryWithDelay$1> continuation) {
        super(1, continuation);
        this.this$0 = forecastViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ForecastViewModel$loadForecastHistoryWithDelay$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((ForecastViewModel$loadForecastHistoryWithDelay$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L51
            goto L4a
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            java.lang.Object r1 = r5.L$0
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r1 = (com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel) r1
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L51
            goto L36
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r1 = r5.this$0
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L51
            r5.L$0 = r1     // Catch: java.lang.Throwable -> L51
            r5.label = r3     // Catch: java.lang.Throwable -> L51
            r3 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)     // Catch: java.lang.Throwable -> L51
            if (r6 != r0) goto L36
            return r0
        L36:
            com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastHistoryUseCase r6 = com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel.access$getLoadForecastHistoryUseCase$p(r1)     // Catch: java.lang.Throwable -> L51
            com.softlabs.core.domain.UseCase r6 = (com.softlabs.core.domain.UseCase) r6     // Catch: java.lang.Throwable -> L51
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L51
            r3 = 0
            r5.L$0 = r3     // Catch: java.lang.Throwable -> L51
            r5.label = r2     // Catch: java.lang.Throwable -> L51
            java.lang.Object r6 = r6.execute(r1, r5)     // Catch: java.lang.Throwable -> L51
            if (r6 != r0) goto L4a
            return r0
        L4a:
            com.softlabs.core.domain.OperationStatus r6 = (com.softlabs.core.domain.OperationStatus) r6     // Catch: java.lang.Throwable -> L51
            java.lang.Object r6 = kotlin.Result.m7703constructorimpl(r6)     // Catch: java.lang.Throwable -> L51
            goto L5c
        L51:
            r6 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m7703constructorimpl(r6)
        L5c:
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r0 = r5.this$0
            boolean r1 = kotlin.Result.m7710isSuccessimpl(r6)
            if (r1 == 0) goto L6e
            r1 = r6
            com.softlabs.core.domain.OperationStatus r1 = (com.softlabs.core.domain.OperationStatus) r1
            androidx.lifecycle.MutableLiveData r0 = r0.getForecastHistoryLiveData()
            r0.postValue(r1)
        L6e:
            java.lang.Throwable r6 = kotlin.Result.m7706exceptionOrNullimpl(r6)
            if (r6 == 0) goto L79
            timber.log.Timber$Forest r0 = timber.log.Timber.Forest
            r0.e(r6)
        L79:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$loadForecastHistoryWithDelay$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
