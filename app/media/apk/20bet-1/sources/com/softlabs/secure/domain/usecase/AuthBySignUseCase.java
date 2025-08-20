package com.softlabs.secure.domain.usecase;

import com.softlabs.core.domain.UseCase;
import com.softlabs.network.api.auth.AuthRepository;
import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.secure.domain.repository.KeyPairRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AuthBySignUseCase.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u000fB\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/softlabs/secure/domain/usecase/AuthBySignUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Lcom/softlabs/secure/domain/usecase/AuthBySignUseCase$AuthBySignData;", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "getKeyPairByPasswordUseCase", "Lcom/softlabs/secure/domain/usecase/GetKeyPairByPasswordUseCase;", "keyPairRepository", "Lcom/softlabs/secure/domain/repository/KeyPairRepository;", "authRepository", "Lcom/softlabs/network/api/auth/AuthRepository;", "(Lcom/softlabs/secure/domain/usecase/GetKeyPairByPasswordUseCase;Lcom/softlabs/secure/domain/repository/KeyPairRepository;Lcom/softlabs/network/api/auth/AuthRepository;)V", "execute", "input", "(Lcom/softlabs/secure/domain/usecase/AuthBySignUseCase$AuthBySignData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AuthBySignData", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AuthBySignUseCase implements UseCase<AuthBySignData, ApiResult<? extends AuthResponse>> {
    private final AuthRepository authRepository;
    private final GetKeyPairByPasswordUseCase getKeyPairByPasswordUseCase;
    private final KeyPairRepository keyPairRepository;

    public AuthBySignUseCase(GetKeyPairByPasswordUseCase getKeyPairByPasswordUseCase, KeyPairRepository keyPairRepository, AuthRepository authRepository) {
        Intrinsics.checkNotNullParameter(getKeyPairByPasswordUseCase, "getKeyPairByPasswordUseCase");
        Intrinsics.checkNotNullParameter(keyPairRepository, "keyPairRepository");
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        this.getKeyPairByPasswordUseCase = getKeyPairByPasswordUseCase;
        this.keyPairRepository = keyPairRepository;
        this.authRepository = authRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(AuthBySignData authBySignData, Continuation<? super ApiResult<? extends AuthResponse>> continuation) {
        return execute2(authBySignData, (Continuation<? super ApiResult<AuthResponse>>) continuation);
    }

    /* compiled from: AuthBySignUseCase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/softlabs/secure/domain/usecase/AuthBySignUseCase$AuthBySignData;", "", "secretPassword", "", "Lcom/softlabs/secure/domain/storage/SecretPassword;", "confirmationCode", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationCode", "()Ljava/lang/String;", "getSecretPassword", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class AuthBySignData {
        private final String confirmationCode;
        private final String secretPassword;

        public AuthBySignData(String secretPassword, String str) {
            Intrinsics.checkNotNullParameter(secretPassword, "secretPassword");
            this.secretPassword = secretPassword;
            this.confirmationCode = str;
        }

        public /* synthetic */ AuthBySignData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }

        public final String getConfirmationCode() {
            return this.confirmationCode;
        }

        public final String getSecretPassword() {
            return this.secretPassword;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00be A[PHI: r14 
      PHI: (r14v11 java.lang.Object) = (r14v10 java.lang.Object), (r14v1 java.lang.Object) binds: [B:21:0x00bb, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(com.softlabs.secure.domain.usecase.AuthBySignUseCase.AuthBySignData r13, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<com.softlabs.network.model.response.auth.AuthResponse>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.softlabs.secure.domain.usecase.AuthBySignUseCase$execute$1
            if (r0 == 0) goto L14
            r0 = r14
            com.softlabs.secure.domain.usecase.AuthBySignUseCase$execute$1 r0 = (com.softlabs.secure.domain.usecase.AuthBySignUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            com.softlabs.secure.domain.usecase.AuthBySignUseCase$execute$1 r0 = new com.softlabs.secure.domain.usecase.AuthBySignUseCase$execute$1
            r0.<init>(r12, r14)
        L19:
            r4 = r0
            java.lang.Object r14 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L45
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lbe
        L2f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L37:
            java.lang.Object r13 = r4.L$1
            com.softlabs.secure.domain.usecase.AuthBySignUseCase$AuthBySignData r13 = (com.softlabs.secure.domain.usecase.AuthBySignUseCase.AuthBySignData) r13
            java.lang.Object r1 = r4.L$0
            com.softlabs.secure.domain.usecase.AuthBySignUseCase r1 = (com.softlabs.secure.domain.usecase.AuthBySignUseCase) r1
            kotlin.ResultKt.throwOnFailure(r14)
            r9 = r13
            r6 = r1
            goto L5d
        L45:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.String r14 = r13.getSecretPassword()
            com.softlabs.secure.domain.usecase.GetKeyPairByPasswordUseCase r1 = r12.getKeyPairByPasswordUseCase
            r4.L$0 = r12
            r4.L$1 = r13
            r4.label = r3
            java.lang.Object r14 = r1.execute(r14, r4)
            if (r14 != r0) goto L5b
            return r0
        L5b:
            r6 = r12
            r9 = r13
        L5d:
            java.security.KeyPair r14 = (java.security.KeyPair) r14
            java.security.PublicKey r13 = r14.getPublic()
            java.security.PrivateKey r14 = r14.getPrivate()
            long r7 = java.lang.System.currentTimeMillis()
            r1 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r1
            long r7 = r7 / r10
            byte[][] r1 = new byte[r2]
            r5 = 0
            byte[] r7 = com.softlabs.core.utils.LongsKt.toByteArray(r7)
            r1[r5] = r7
            byte[] r13 = r13.getEncoded()
            java.lang.String r5 = "getEncoded(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r5)
            r1[r3] = r13
            byte[] r13 = com.softlabs.core.utils.BytesKt.concatBytes(r1)
            com.softlabs.secure.domain.repository.KeyPairRepository r1 = r6.keyPairRepository
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14)
            byte[] r14 = r1.signMessage(r13, r14)
            com.softlabs.secure.utils.Base64Utils r1 = com.softlabs.secure.utils.Base64Utils.INSTANCE
            java.lang.String r7 = r1.encodeToString(r13)
            com.softlabs.secure.utils.Base64Utils r13 = com.softlabs.secure.utils.Base64Utils.INSTANCE
            java.lang.String r8 = r13.encodeToString(r14)
            r1 = 0
            java.lang.Class<com.softlabs.network.model.error.ApiError> r13 = com.softlabs.network.model.error.ApiError.class
            kotlin.reflect.KClass r13 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r13)
            com.softlabs.secure.domain.usecase.AuthBySignUseCase$execute$2 r14 = new com.softlabs.secure.domain.usecase.AuthBySignUseCase$execute$2
            r10 = 0
            r5 = r14
            r5.<init>(r6, r7, r8, r9, r10)
            r3 = r14
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r5 = 1
            r6 = 0
            r14 = 0
            r4.L$0 = r14
            r4.L$1 = r14
            r4.label = r2
            r2 = r13
            java.lang.Object r14 = com.softlabs.network.utils.UtilsKt.handleRequest$default(r1, r2, r3, r4, r5, r6)
            if (r14 != r0) goto Lbe
            return r0
        Lbe:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.secure.domain.usecase.AuthBySignUseCase.execute2(com.softlabs.secure.domain.usecase.AuthBySignUseCase$AuthBySignData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
