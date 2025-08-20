package com.softlabs.bet20.architecture.features.home.presentation;

import com.softlabs.bet20.architecture.features.home.domain.BackgroundTimeManager;
import com.softlabs.bet20.architecture.features.home.domain.domainLocal.BackgroundTimeState;
import com.softlabs.core.dispatchers.AppDispatchers;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$getBackgroundTimeState$1", f = "HomeViewModel.kt", i = {}, l = {410, 412}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HomeViewModel$getBackgroundTimeState$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<BackgroundTimeState, Unit> $onTimeStatus;
    Object L$0;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HomeViewModel$getBackgroundTimeState$1(HomeViewModel homeViewModel, Function1<? super BackgroundTimeState, Unit> function1, Continuation<? super HomeViewModel$getBackgroundTimeState$1> continuation) {
        super(1, continuation);
        this.this$0 = homeViewModel;
        this.$onTimeStatus = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HomeViewModel$getBackgroundTimeState$1(this.this$0, this.$onTimeStatus, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((HomeViewModel$getBackgroundTimeState$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        AppDispatchers appDispatchers;
        BackgroundTimeManager backgroundTimeManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.Companion;
            m7703constructorimpl = Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HomeViewModel homeViewModel = this.this$0;
            Result.Companion companion2 = Result.Companion;
            backgroundTimeManager = homeViewModel.backgroundTimeManager;
            this.label = 1;
            obj = backgroundTimeManager.getBackgroundTimeState(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        m7703constructorimpl = Result.m7703constructorimpl((BackgroundTimeState) obj);
        HomeViewModel homeViewModel2 = this.this$0;
        Function1<BackgroundTimeState, Unit> function1 = this.$onTimeStatus;
        if (Result.m7710isSuccessimpl(m7703constructorimpl)) {
            appDispatchers = homeViewModel2.dispatchers;
            this.L$0 = m7703constructorimpl;
            this.label = 2;
            if (BuildersKt.withContext(appDispatchers.getMain(), new HomeViewModel$getBackgroundTimeState$1$2$1(function1, (BackgroundTimeState) m7703constructorimpl, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
