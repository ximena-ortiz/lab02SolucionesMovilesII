package com.softlabs.bet20.architecture.features.profile.presentation;

import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.databinding.FragmentUserProfileBinding;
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
/* compiled from: UserProfileFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/ErrorMessageResourceType;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.profile.presentation.UserProfileFragment$subscribeUI$1", f = "UserProfileFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UserProfileFragment$subscribeUI$1 extends SuspendLambda implements Function2<ErrorMessageResourceType, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserProfileFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserProfileFragment$subscribeUI$1(UserProfileFragment userProfileFragment, Continuation<? super UserProfileFragment$subscribeUI$1> continuation) {
        super(2, continuation);
        this.this$0 = userProfileFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UserProfileFragment$subscribeUI$1 userProfileFragment$subscribeUI$1 = new UserProfileFragment$subscribeUI$1(this.this$0, continuation);
        userProfileFragment$subscribeUI$1.L$0 = obj;
        return userProfileFragment$subscribeUI$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrorMessageResourceType errorMessageResourceType, Continuation<? super Unit> continuation) {
        return ((UserProfileFragment$subscribeUI$1) create(errorMessageResourceType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FragmentUserProfileBinding fragmentUserProfileBinding;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ErrorMessageResourceType errorMessageResourceType = (ErrorMessageResourceType) this.L$0;
            fragmentUserProfileBinding = this.this$0.binding;
            if (fragmentUserProfileBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUserProfileBinding = null;
            }
            fragmentUserProfileBinding.refreshLayout.setRefreshing(false);
            BaseFragment.showErrorBalloonSnack$default(this.this$0, errorMessageResourceType.getText(), (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
