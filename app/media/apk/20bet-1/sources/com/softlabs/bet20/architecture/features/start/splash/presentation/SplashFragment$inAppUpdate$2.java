package com.softlabs.bet20.architecture.features.start.splash.presentation;

import androidx.fragment.app.FragmentActivity;
import com.google.android.play.core.ktx.AppUpdateResult;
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
/* compiled from: SplashFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/google/android/play/core/ktx/AppUpdateResult;", "appUpdateResult", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.splash.presentation.SplashFragment$inAppUpdate$2", f = "SplashFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SplashFragment$inAppUpdate$2 extends SuspendLambda implements Function2<AppUpdateResult, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SplashFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashFragment$inAppUpdate$2(SplashFragment splashFragment, Continuation<? super SplashFragment$inAppUpdate$2> continuation) {
        super(2, continuation);
        this.this$0 = splashFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SplashFragment$inAppUpdate$2 splashFragment$inAppUpdate$2 = new SplashFragment$inAppUpdate$2(this.this$0, continuation);
        splashFragment$inAppUpdate$2.L$0 = obj;
        return splashFragment$inAppUpdate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AppUpdateResult appUpdateResult, Continuation<? super Unit> continuation) {
        return ((SplashFragment$inAppUpdate$2) create(appUpdateResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean isInstallInProgress;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AppUpdateResult appUpdateResult = (AppUpdateResult) this.L$0;
        if (appUpdateResult instanceof AppUpdateResult.Available) {
            AppUpdateResult.Available available = (AppUpdateResult.Available) appUpdateResult;
            isInstallInProgress = this.this$0.isInstallInProgress(available.getUpdateInfo().installStatus());
            if (!isInstallInProgress) {
                available.startImmediateUpdate(this.this$0, SplashFragment.REQUEST_CODE_UPDATE_IMMEDIATE);
            }
        } else if (!(appUpdateResult instanceof AppUpdateResult.Downloaded) && !(appUpdateResult instanceof AppUpdateResult.InProgress) && Intrinsics.areEqual(appUpdateResult, AppUpdateResult.NotAvailable.INSTANCE)) {
            SplashFragment splashFragment = this.this$0;
            FragmentActivity requireActivity = splashFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            splashFragment.checkOnDeepLinks(requireActivity);
        }
        return Unit.INSTANCE;
    }
}
