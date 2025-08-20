package com.softlabs.bet20.architecture.features.forecast.presentation;

import com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastHistoryUseCase;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.objectweb.asm.Opcodes;
import timber.log.Timber;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForecastViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$loadForecastHistory$1", f = "ForecastViewModel.kt", i = {}, l = {Opcodes.RETURN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ForecastViewModel$loadForecastHistory$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ForecastViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastViewModel$loadForecastHistory$1(ForecastViewModel forecastViewModel, Continuation<? super ForecastViewModel$loadForecastHistory$1> continuation) {
        super(1, continuation);
        this.this$0 = forecastViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ForecastViewModel$loadForecastHistory$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((ForecastViewModel$loadForecastHistory$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        LoadForecastHistoryUseCase loadForecastHistoryUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ForecastViewModel forecastViewModel = this.this$0;
                Result.Companion companion = Result.Companion;
                loadForecastHistoryUseCase = forecastViewModel.loadForecastHistoryUseCase;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                obj = loadForecastHistoryUseCase.execute(unit, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            m7703constructorimpl = Result.m7703constructorimpl((OperationStatus) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m7703constructorimpl = Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        ForecastViewModel forecastViewModel2 = this.this$0;
        if (Result.m7710isSuccessimpl(m7703constructorimpl)) {
            forecastViewModel2.getForecastHistoryLiveData().postValue((OperationStatus) m7703constructorimpl);
        }
        Throwable m7706exceptionOrNullimpl = Result.m7706exceptionOrNullimpl(m7703constructorimpl);
        if (m7706exceptionOrNullimpl != null) {
            Timber.Forest.e(m7706exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }
}
