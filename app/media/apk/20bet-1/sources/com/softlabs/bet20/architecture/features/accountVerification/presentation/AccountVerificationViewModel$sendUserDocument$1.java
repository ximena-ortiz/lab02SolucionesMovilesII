package com.softlabs.bet20.architecture.features.accountVerification.presentation;

import com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManager;
import com.softlabs.network.model.request.accountVerification.RequestUserFile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AccountVerificationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationViewModel$sendUserDocument$1", f = "AccountVerificationViewModel.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AccountVerificationViewModel$sendUserDocument$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RequestUserFile $userFile;
    int label;
    final /* synthetic */ AccountVerificationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountVerificationViewModel$sendUserDocument$1(AccountVerificationViewModel accountVerificationViewModel, RequestUserFile requestUserFile, Continuation<? super AccountVerificationViewModel$sendUserDocument$1> continuation) {
        super(2, continuation);
        this.this$0 = accountVerificationViewModel;
        this.$userFile = requestUserFile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountVerificationViewModel$sendUserDocument$1(this.this$0, this.$userFile, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountVerificationViewModel$sendUserDocument$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RequestUserFile requestUserFile;
        UserDocumentsManager userDocumentsManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.backupUserFile = this.$userFile;
            this.this$0.isMultiSending = false;
            requestUserFile = this.this$0.backupUserFile;
            if (requestUserFile != null) {
                userDocumentsManager = this.this$0.userDocumentsManager;
                this.label = 1;
                if (userDocumentsManager.sendUserDocument(requestUserFile, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
