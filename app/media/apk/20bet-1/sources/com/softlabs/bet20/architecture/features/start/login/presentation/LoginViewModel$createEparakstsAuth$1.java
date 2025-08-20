package com.softlabs.bet20.architecture.features.start.login.presentation;

import com.softlabs.bet20.architecture.features.start.eparaksts.domain.SendEparakstsAuthUseCase;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.network.model.request.eparaksts.EparakstsAuthRequest;
import com.softlabs.network.model.response.auth.AuthResponse;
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
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoginViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.login.presentation.LoginViewModel$createEparakstsAuth$1", f = "LoginViewModel.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LoginViewModel$createEparakstsAuth$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ EparakstsAuthRequest $eparakstsAuthRequest;
    final /* synthetic */ Function1<OperationStatus<AuthResponse>, Unit> $onStatusUpdate;
    Object L$0;
    int label;
    final /* synthetic */ LoginViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LoginViewModel$createEparakstsAuth$1(EparakstsAuthRequest eparakstsAuthRequest, Function1<? super OperationStatus<AuthResponse>, Unit> function1, LoginViewModel loginViewModel, Continuation<? super LoginViewModel$createEparakstsAuth$1> continuation) {
        super(2, continuation);
        this.$eparakstsAuthRequest = eparakstsAuthRequest;
        this.$onStatusUpdate = function1;
        this.this$0 = loginViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$createEparakstsAuth$1(this.$eparakstsAuthRequest, this.$onStatusUpdate, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginViewModel$createEparakstsAuth$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SendEparakstsAuthUseCase sendEparakstsAuthUseCase;
        Function1<OperationStatus<AuthResponse>, Unit> function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$eparakstsAuthRequest.getCode() != null && this.$eparakstsAuthRequest.getState() != null) {
                Function1<OperationStatus<AuthResponse>, Unit> function12 = this.$onStatusUpdate;
                sendEparakstsAuthUseCase = this.this$0.sendEparakstsAuthUseCase;
                this.L$0 = function12;
                this.label = 1;
                Object execute = sendEparakstsAuthUseCase.execute(this.$eparakstsAuthRequest, this);
                if (execute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function1 = function12;
                obj = execute;
            }
            return Unit.INSTANCE;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            function1 = (Function1) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        function1.invoke(obj);
        return Unit.INSTANCE;
    }
}
