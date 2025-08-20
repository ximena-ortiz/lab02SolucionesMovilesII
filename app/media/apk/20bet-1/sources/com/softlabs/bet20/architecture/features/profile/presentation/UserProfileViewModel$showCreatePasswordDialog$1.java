package com.softlabs.bet20.architecture.features.profile.presentation;

import com.softlabs.bet20.architecture.features.userInfo.presentation.ShowPasswordDialogState;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.userinfo.domain.user.domain.userHasPassword.UserHasPasswordManager;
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
/* compiled from: UserProfileViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.profile.presentation.UserProfileViewModel$showCreatePasswordDialog$1", f = "UserProfileViewModel.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UserProfileViewModel$showCreatePasswordDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<ShowPasswordDialogState, Unit> $onStatusUpdate;
    int label;
    final /* synthetic */ UserProfileViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserProfileViewModel$showCreatePasswordDialog$1(UserProfileViewModel userProfileViewModel, Function1<? super ShowPasswordDialogState, Unit> function1, Continuation<? super UserProfileViewModel$showCreatePasswordDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = userProfileViewModel;
        this.$onStatusUpdate = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserProfileViewModel$showCreatePasswordDialog$1(this.this$0, this.$onStatusUpdate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserProfileViewModel$showCreatePasswordDialog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserHasPasswordManager userHasPasswordManager;
        AppPrefs appPrefs;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userHasPasswordManager = this.this$0.userHasPasswordManager;
            this.label = 1;
            obj = userHasPasswordManager.getUserHasPassword(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            appPrefs = this.this$0.appPrefs;
            if (!appPrefs.getCreatePasswordAlreadyBeenShown().get().booleanValue()) {
                this.$onStatusUpdate.invoke(ShowPasswordDialogState.ShowDialog.INSTANCE);
                return Unit.INSTANCE;
            }
        }
        this.$onStatusUpdate.invoke(ShowPasswordDialogState.SkipDialog.INSTANCE);
        return Unit.INSTANCE;
    }
}
