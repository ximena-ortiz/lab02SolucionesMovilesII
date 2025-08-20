package com.softlabs.secure.domain.usecase;

import com.softlabs.core.domain.UseCase;
import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetUserSessionByPinCodeUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\rB\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/secure/domain/usecase/GetUserSessionByPinCodeUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Lcom/softlabs/secure/domain/usecase/GetUserSessionByPinCodeUseCase$GetUserSessionData;", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "authBySignUseCase", "Lcom/softlabs/secure/domain/usecase/AuthBySignUseCase;", "getSecretByPinCodeUseCase", "Lcom/softlabs/secure/domain/usecase/GetSecretByPinCodeUseCase;", "(Lcom/softlabs/secure/domain/usecase/AuthBySignUseCase;Lcom/softlabs/secure/domain/usecase/GetSecretByPinCodeUseCase;)V", "execute", "input", "(Lcom/softlabs/secure/domain/usecase/GetUserSessionByPinCodeUseCase$GetUserSessionData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GetUserSessionData", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetUserSessionByPinCodeUseCase implements UseCase<GetUserSessionData, ApiResult<? extends AuthResponse>> {
    private final AuthBySignUseCase authBySignUseCase;
    private final GetSecretByPinCodeUseCase getSecretByPinCodeUseCase;

    public GetUserSessionByPinCodeUseCase(AuthBySignUseCase authBySignUseCase, GetSecretByPinCodeUseCase getSecretByPinCodeUseCase) {
        Intrinsics.checkNotNullParameter(authBySignUseCase, "authBySignUseCase");
        Intrinsics.checkNotNullParameter(getSecretByPinCodeUseCase, "getSecretByPinCodeUseCase");
        this.authBySignUseCase = authBySignUseCase;
        this.getSecretByPinCodeUseCase = getSecretByPinCodeUseCase;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(GetUserSessionData getUserSessionData, Continuation<? super ApiResult<? extends AuthResponse>> continuation) {
        return execute2(getUserSessionData, (Continuation<? super ApiResult<AuthResponse>>) continuation);
    }

    /* compiled from: GetUserSessionByPinCodeUseCase.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/secure/domain/usecase/GetUserSessionByPinCodeUseCase$GetUserSessionData;", "", "pinCode", "", "(Ljava/lang/String;)V", "getPinCode", "()Ljava/lang/String;", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class GetUserSessionData {
        private final String pinCode;

        public GetUserSessionData(String pinCode) {
            Intrinsics.checkNotNullParameter(pinCode, "pinCode");
            this.pinCode = pinCode;
        }

        public final String getPinCode() {
            return this.pinCode;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067 A[PHI: r7 
      PHI: (r7v7 java.lang.Object) = (r7v6 java.lang.Object), (r7v1 java.lang.Object) binds: [B:21:0x0064, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase.GetUserSessionData r6, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<com.softlabs.network.model.response.auth.AuthResponse>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase$execute$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase$execute$1 r0 = (com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase$execute$1 r0 = new com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase$execute$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L3d
            if (r2 == r3) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L67
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            java.lang.Object r6 = r0.L$0
            com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase r6 = (com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase r7 = r5.getSecretByPinCodeUseCase
            java.lang.String r6 = r6.getPinCode()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = r7.execute(r6, r0)
            if (r7 != r1) goto L51
            return r1
        L51:
            r6 = r5
        L52:
            java.lang.String r7 = (java.lang.String) r7
            com.softlabs.secure.domain.usecase.AuthBySignUseCase r6 = r6.authBySignUseCase
            com.softlabs.secure.domain.usecase.AuthBySignUseCase$AuthBySignData r2 = new com.softlabs.secure.domain.usecase.AuthBySignUseCase$AuthBySignData
            r3 = 0
            r2.<init>(r7, r3, r4, r3)
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = r6.execute2(r2, r0)
            if (r7 != r1) goto L67
            return r1
        L67:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase.execute2(com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase$GetUserSessionData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
