package com.softlabs.bet20.architecture.features.start.login.presentation;

import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.dialogs.DefaultErrorDialog;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.smart_id.presentation.SmartIdLoaderView;
import com.softlabs.bet20.architecture.features.start.login.data.CatchAuthErrorsResponse;
import com.softlabs.bet20.databinding.FragmentLoginBinding;
import com.softlabs.core.extensions.NumberKt;
import com.softlabs.preferences.AppPrefs;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/login/data/CatchAuthErrorsResponse;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.login.presentation.LoginFragment$observe$6", f = "LoginFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LoginFragment$observe$6 extends SuspendLambda implements Function2<CatchAuthErrorsResponse, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LoginFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginFragment$observe$6(LoginFragment loginFragment, Continuation<? super LoginFragment$observe$6> continuation) {
        super(2, continuation);
        this.this$0 = loginFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoginFragment$observe$6 loginFragment$observe$6 = new LoginFragment$observe$6(this.this$0, continuation);
        loginFragment$observe$6.L$0 = obj;
        return loginFragment$observe$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CatchAuthErrorsResponse catchAuthErrorsResponse, Continuation<? super Unit> continuation) {
        return ((LoginFragment$observe$6) create(catchAuthErrorsResponse, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FragmentLoginBinding binding;
        AppPrefs appPrefs;
        NavigationUtil navigationUtil;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CatchAuthErrorsResponse catchAuthErrorsResponse = (CatchAuthErrorsResponse) this.L$0;
        LoginFragment.updateViewState$default(this.this$0, 1.0f, true, false, false, 12, null);
        binding = this.this$0.getBinding();
        SmartIdLoaderView smartIdLoader = binding.smartIdLoader;
        Intrinsics.checkNotNullExpressionValue(smartIdLoader, "smartIdLoader");
        smartIdLoader.setVisibility(8);
        int id = catchAuthErrorsResponse.getId();
        if (id == -2) {
            BaseFragment.openBanDialog$default(this.this$0, -2, false, 2, null);
        } else if (id == 23) {
            int wrongAttempts = catchAuthErrorsResponse.getWrongAttempts();
            if (wrongAttempts == 1) {
                BaseFragment.showErrorBalloonSnack$default(this.this$0, (int) R.string.invalidLoginOrPass, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
            } else if (wrongAttempts == 2) {
                BaseFragment.showErrorBalloonSnack$default(this.this$0, (int) R.string.oneAttemptLeft, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
            } else {
                LoginFragment loginFragment = this.this$0;
                appPrefs = loginFragment.getAppPrefs();
                loginFragment.showPenalty(appPrefs.getAuthType().get().intValue());
            }
        } else if (id == 34) {
            navigationUtil = this.this$0.getNavigationUtil();
            navigationUtil.navigateToVerification(true, NumberKt.orZero(catchAuthErrorsResponse.getVerificationAuthType()));
        } else {
            new DefaultErrorDialog().show(this.this$0.getChildFragmentManager(), "DefaultErrorDialog");
        }
        return Unit.INSTANCE;
    }
}
