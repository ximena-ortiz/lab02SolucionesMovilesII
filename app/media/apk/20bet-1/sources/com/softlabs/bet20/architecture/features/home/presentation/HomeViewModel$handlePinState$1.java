package com.softlabs.bet20.architecture.features.home.presentation;

import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyCreatePinUseCase;
import com.softlabs.network.domain.provider.UserTokenManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$handlePinState$1", f = "HomeViewModel.kt", i = {0}, l = {399}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class HomeViewModel$handlePinState$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onFinished;
    Object L$0;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$handlePinState$1(HomeViewModel homeViewModel, Function0<Unit> function0, Continuation<? super HomeViewModel$handlePinState$1> continuation) {
        super(1, continuation);
        this.this$0 = homeViewModel;
        this.$onFinished = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HomeViewModel$handlePinState$1(this.this$0, this.$onFinished, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((HomeViewModel$handlePinState$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserAlreadyCreatePinUseCase userAlreadyCreatePinUseCase;
        HomeViewModel homeViewModel;
        UserTokenManager userTokenManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HomeViewModel homeViewModel2 = this.this$0;
                Result.Companion companion = Result.Companion;
                userAlreadyCreatePinUseCase = homeViewModel2.userAlreadyCreatePinUseCase;
                Unit unit = Unit.INSTANCE;
                this.L$0 = homeViewModel2;
                this.label = 1;
                Object execute = userAlreadyCreatePinUseCase.execute(unit, (Continuation<? super Boolean>) this);
                if (execute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                homeViewModel = homeViewModel2;
                obj = execute;
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                homeViewModel = (HomeViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                userTokenManager = homeViewModel.userTokenManager;
                userTokenManager.clearToken();
            }
            Result.m7703constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        this.$onFinished.invoke();
        return Unit.INSTANCE;
    }
}
