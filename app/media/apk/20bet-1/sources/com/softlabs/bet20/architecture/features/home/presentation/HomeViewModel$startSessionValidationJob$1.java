package com.softlabs.bet20.architecture.features.home.presentation;

import com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCase;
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
import kotlinx.coroutines.DelayKt;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$startSessionValidationJob$1", f = "HomeViewModel.kt", i = {0}, l = {428, 307}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240"}, s = {"L$1"})
/* loaded from: classes5.dex */
public final class HomeViewModel$startSessionValidationJob$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onUserInfoLoaded;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$startSessionValidationJob$1(HomeViewModel homeViewModel, Function0<Unit> function0, Continuation<? super HomeViewModel$startSessionValidationJob$1> continuation) {
        super(1, continuation);
        this.this$0 = homeViewModel;
        this.$onUserInfoLoaded = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HomeViewModel$startSessionValidationJob$1(this.this$0, this.$onUserInfoLoaded, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((HomeViewModel$startSessionValidationJob$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HomeViewModel homeViewModel;
        LoadUserInfoUseCase loadUserInfoUseCase;
        Function0<Unit> function0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.Companion;
            Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            homeViewModel = this.this$0;
            Function0<Unit> function02 = this.$onUserInfoLoaded;
            Result.Companion companion2 = Result.Companion;
            loadUserInfoUseCase = homeViewModel.loadUserInfoUseCase;
            Unit unit = Unit.INSTANCE;
            this.L$0 = function02;
            this.L$1 = homeViewModel;
            this.label = 1;
            if (loadUserInfoUseCase.execute(unit, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            function0 = function02;
        } else if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                Result.m7703constructorimpl(Unit.INSTANCE);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            homeViewModel = (HomeViewModel) this.L$1;
            function0 = (Function0) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        homeViewModel.subscribeForBalanceToSocket();
        if (function0 != null) {
            function0.invoke();
        }
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (DelayKt.delay(10000L, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        Result.m7703constructorimpl(Unit.INSTANCE);
        return Unit.INSTANCE;
    }
}
