package com.softlabs.secure.domain.usecase;

import com.softlabs.network.api.auth.AuthRepository;
import com.softlabs.network.model.request.auth.AuthBySignatureRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.secure.domain.usecase.AuthBySignUseCase;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthBySignUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.secure.domain.usecase.AuthBySignUseCase$execute$2", f = "AuthBySignUseCase.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AuthBySignUseCase$execute$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<AuthResponse>>, Object> {
    final /* synthetic */ AuthBySignUseCase.AuthBySignData $input;
    final /* synthetic */ String $message;
    final /* synthetic */ String $signature;
    int label;
    final /* synthetic */ AuthBySignUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthBySignUseCase$execute$2(AuthBySignUseCase authBySignUseCase, String str, String str2, AuthBySignUseCase.AuthBySignData authBySignData, Continuation<? super AuthBySignUseCase$execute$2> continuation) {
        super(1, continuation);
        this.this$0 = authBySignUseCase;
        this.$message = str;
        this.$signature = str2;
        this.$input = authBySignData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AuthBySignUseCase$execute$2(this.this$0, this.$message, this.$signature, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<AuthResponse>> continuation) {
        return ((AuthBySignUseCase$execute$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthRepository authRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            authRepository = this.this$0.authRepository;
            this.label = 1;
            obj = authRepository.authBySign(new AuthBySignatureRequest(this.$message, this.$signature, this.$input.getConfirmationCode()), this);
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
