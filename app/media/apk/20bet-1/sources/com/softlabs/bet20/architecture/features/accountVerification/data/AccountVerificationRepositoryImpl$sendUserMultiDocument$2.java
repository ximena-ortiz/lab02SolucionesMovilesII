package com.softlabs.bet20.architecture.features.accountVerification.data;

import com.softlabs.network.api.accountVerification.AccountVerificationApi;
import com.softlabs.network.model.request.accountVerification.RequestUserFiles;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.accountVerification.UserDocuments;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* compiled from: AccountVerificationRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/accountVerification/UserDocuments;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.accountVerification.data.AccountVerificationRepositoryImpl$sendUserMultiDocument$2", f = "AccountVerificationRepository.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class AccountVerificationRepositoryImpl$sendUserMultiDocument$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<UserDocuments>>, Object> {
    final /* synthetic */ RequestUserFiles $userFiles;
    int label;
    final /* synthetic */ AccountVerificationRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountVerificationRepositoryImpl$sendUserMultiDocument$2(AccountVerificationRepositoryImpl accountVerificationRepositoryImpl, RequestUserFiles requestUserFiles, Continuation<? super AccountVerificationRepositoryImpl$sendUserMultiDocument$2> continuation) {
        super(1, continuation);
        this.this$0 = accountVerificationRepositoryImpl;
        this.$userFiles = requestUserFiles;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AccountVerificationRepositoryImpl$sendUserMultiDocument$2(this.this$0, this.$userFiles, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<UserDocuments>> continuation) {
        return ((AccountVerificationRepositoryImpl$sendUserMultiDocument$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AccountVerificationApi accountVerificationApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            accountVerificationApi = this.this$0.api;
            this.label = 1;
            obj = accountVerificationApi.sendUserMultiDocument(this.$userFiles, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
