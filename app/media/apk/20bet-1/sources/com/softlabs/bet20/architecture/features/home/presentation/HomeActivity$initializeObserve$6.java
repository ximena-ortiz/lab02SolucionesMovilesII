package com.softlabs.bet20.architecture.features.home.presentation;

import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity;
import com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/ErrorMessageResourceType;", "message", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$6", f = "HomeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HomeActivity$initializeObserve$6 extends SuspendLambda implements Function2<ErrorMessageResourceType, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$initializeObserve$6(HomeActivity homeActivity, Continuation<? super HomeActivity$initializeObserve$6> continuation) {
        super(2, continuation);
        this.this$0 = homeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeActivity$initializeObserve$6 homeActivity$initializeObserve$6 = new HomeActivity$initializeObserve$6(this.this$0, continuation);
        homeActivity$initializeObserve$6.L$0 = obj;
        return homeActivity$initializeObserve$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrorMessageResourceType errorMessageResourceType, Continuation<? super Unit> continuation) {
        return ((HomeActivity$initializeObserve$6) create(errorMessageResourceType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HomeViewModel homeModel;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ErrorMessageResourceType errorMessageResourceType = (ErrorMessageResourceType) this.L$0;
        if (errorMessageResourceType.equals("32")) {
            homeModel = this.this$0.getHomeModel();
            final HomeActivity homeActivity = this.this$0;
            homeModel.logOut(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$6.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    BaseActivity.openActivity$default(HomeActivity.this, StartActivity.class, null, null, 6, null);
                    HomeActivity.this.finishAffinity();
                }
            });
        } else if (Intrinsics.areEqual(errorMessageResourceType.getText(), LoadUserInfoUseCaseKt.USER_MUST_COMPLETE_MIGRATION)) {
            NavigationUtil.navigateToRegistrationComplete$default(this.this$0.getNavigationUtil(), false, true, 1, null);
        } else {
            this.this$0.showErrorBalloonSnack(new BalloonSnack.MessageResourceType.Message(errorMessageResourceType.getText()), BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.ERROR);
        }
        return Unit.INSTANCE;
    }
}
