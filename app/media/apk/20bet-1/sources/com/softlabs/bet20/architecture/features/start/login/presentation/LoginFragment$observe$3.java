package com.softlabs.bet20.architecture.features.start.login.presentation;

import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.smart_id.presentation.SmartIdLoaderView;
import com.softlabs.bet20.databinding.FragmentLoginBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoginFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/ErrorMessageResourceType;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.login.presentation.LoginFragment$observe$3", f = "LoginFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LoginFragment$observe$3 extends SuspendLambda implements Function2<ErrorMessageResourceType, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LoginFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginFragment$observe$3(LoginFragment loginFragment, Continuation<? super LoginFragment$observe$3> continuation) {
        super(2, continuation);
        this.this$0 = loginFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoginFragment$observe$3 loginFragment$observe$3 = new LoginFragment$observe$3(this.this$0, continuation);
        loginFragment$observe$3.L$0 = obj;
        return loginFragment$observe$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrorMessageResourceType errorMessageResourceType, Continuation<? super Unit> continuation) {
        return ((LoginFragment$observe$3) create(errorMessageResourceType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FragmentLoginBinding binding;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LoginFragment.updateViewState$default(this.this$0, 1.0f, true, false, false, 12, null);
        binding = this.this$0.getBinding();
        SmartIdLoaderView smartIdLoader = binding.smartIdLoader;
        Intrinsics.checkNotNullExpressionValue(smartIdLoader, "smartIdLoader");
        smartIdLoader.setVisibility(8);
        BaseFragment.showErrorBalloonSnack$default(this.this$0, ((ErrorMessageResourceType) this.L$0).getText(), (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
        return Unit.INSTANCE;
    }
}
