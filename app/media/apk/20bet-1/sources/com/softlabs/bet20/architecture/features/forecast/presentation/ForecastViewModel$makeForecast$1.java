package com.softlabs.bet20.architecture.features.forecast.presentation;

import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForecastViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$makeForecast$1", f = "ForecastViewModel.kt", i = {}, l = {Opcodes.D2I, Opcodes.I2C, Opcodes.LCMP}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ForecastViewModel$makeForecast$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ ForecastPresentationModel $forecastPresentationModel;
    final /* synthetic */ Function1<OperationStatus<Unit>, Unit> $onStatusUpdate;
    Object L$0;
    int label;
    final /* synthetic */ ForecastViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ForecastViewModel$makeForecast$1(ForecastViewModel forecastViewModel, Function1<? super OperationStatus<Unit>, Unit> function1, ForecastPresentationModel forecastPresentationModel, Continuation<? super ForecastViewModel$makeForecast$1> continuation) {
        super(1, continuation);
        this.this$0 = forecastViewModel;
        this.$onStatusUpdate = function1;
        this.$forecastPresentationModel = forecastPresentationModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ForecastViewModel$makeForecast$1(this.this$0, this.$onStatusUpdate, this.$forecastPresentationModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((ForecastViewModel$makeForecast$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ForecastViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$makeForecast$1$1", f = "ForecastViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$makeForecast$1$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<OperationStatus<Unit>, Unit> $onStatusUpdate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super OperationStatus<Unit>, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onStatusUpdate = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$onStatusUpdate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$onStatusUpdate.invoke(OperationStatus.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L27
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L9d
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L21:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L25
            goto L62
        L25:
            r8 = move-exception
            goto L69
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4f
        L2b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r8 = r7.this$0
            com.softlabs.core.dispatchers.AppDispatchers r8 = com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel.access$getDispatchers$p(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = r8.getMain()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$makeForecast$1$1 r1 = new com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$makeForecast$1$1
            kotlin.jvm.functions.Function1<com.softlabs.core.domain.OperationStatus<kotlin.Unit>, kotlin.Unit> r6 = r7.$onStatusUpdate
            r1.<init>(r6, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.label = r5
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r6)
            if (r8 != r0) goto L4f
            return r0
        L4f:
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r8 = r7.this$0
            com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel r1 = r7.$forecastPresentationModel
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L25
            com.softlabs.bet20.architecture.features.forecast.domain.MakeForecastUseCase r8 = com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel.access$getMakeForecastUseCase$p(r8)     // Catch: java.lang.Throwable -> L25
            r7.label = r4     // Catch: java.lang.Throwable -> L25
            java.lang.Object r8 = r8.execute(r1, r7)     // Catch: java.lang.Throwable -> L25
            if (r8 != r0) goto L62
            return r0
        L62:
            com.softlabs.core.domain.OperationStatus r8 = (com.softlabs.core.domain.OperationStatus) r8     // Catch: java.lang.Throwable -> L25
            java.lang.Object r8 = kotlin.Result.m7703constructorimpl(r8)     // Catch: java.lang.Throwable -> L25
            goto L73
        L69:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m7703constructorimpl(r8)
        L73:
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r1 = r7.this$0
            kotlin.jvm.functions.Function1<com.softlabs.core.domain.OperationStatus<kotlin.Unit>, kotlin.Unit> r4 = r7.$onStatusUpdate
            boolean r5 = kotlin.Result.m7710isSuccessimpl(r8)
            if (r5 == 0) goto L9e
            r5 = r8
            com.softlabs.core.domain.OperationStatus r5 = (com.softlabs.core.domain.OperationStatus) r5
            com.softlabs.core.dispatchers.AppDispatchers r1 = com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel.access$getDispatchers$p(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = r1.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$makeForecast$1$3$1 r6 = new com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$makeForecast$1$3$1
            r6.<init>(r4, r5, r2)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r6, r7)
            if (r1 != r0) goto L9c
            return r0
        L9c:
            r0 = r8
        L9d:
            r8 = r0
        L9e:
            java.lang.Throwable r8 = kotlin.Result.m7706exceptionOrNullimpl(r8)
            if (r8 == 0) goto La9
            timber.log.Timber$Forest r0 = timber.log.Timber.Forest
            r0.e(r8)
        La9:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$makeForecast$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
