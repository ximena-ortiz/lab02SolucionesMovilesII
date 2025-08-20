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
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$loadForecastActive$1", f = "ForecastViewModel.kt", i = {}, l = {98, 100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ForecastViewModel$loadForecastActive$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ForecastViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastViewModel$loadForecastActive$1(ForecastViewModel forecastViewModel, Continuation<? super ForecastViewModel$loadForecastActive$1> continuation) {
        super(1, continuation);
        this.this$0 = forecastViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ForecastViewModel$loadForecastActive$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((ForecastViewModel$loadForecastActive$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r0 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L5f
        L14:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1c:
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L3d
            goto L36
        L20:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r5 = r4.this$0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L3d
            com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastActiveUseCase r5 = com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel.access$getLoadForecastActiveUseCase$p(r5)     // Catch: java.lang.Throwable -> L3d
            com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastActiveLoadingState r1 = com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastActiveLoadingState.FROM_FORECAST     // Catch: java.lang.Throwable -> L3d
            r4.label = r3     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r5 = r5.execute(r1, r4)     // Catch: java.lang.Throwable -> L3d
            if (r5 != r0) goto L36
            return r0
        L36:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r5 = kotlin.Result.m7703constructorimpl(r5)     // Catch: java.lang.Throwable -> L3d
            goto L48
        L3d:
            r5 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m7703constructorimpl(r5)
        L48:
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r1 = r4.this$0
            boolean r3 = kotlin.Result.m7710isSuccessimpl(r5)
            if (r3 == 0) goto L60
            r3 = r5
            kotlin.Unit r3 = (kotlin.Unit) r3
            r4.L$0 = r5
            r4.label = r2
            java.lang.Object r1 = com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel.access$collectForecastPresentationModel(r1, r4)
            if (r1 != r0) goto L5e
            return r0
        L5e:
            r0 = r5
        L5f:
            r5 = r0
        L60:
            java.lang.Throwable r5 = kotlin.Result.m7706exceptionOrNullimpl(r5)
            if (r5 == 0) goto L6b
            timber.log.Timber$Forest r0 = timber.log.Timber.Forest
            r0.e(r5)
        L6b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$loadForecastActive$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
