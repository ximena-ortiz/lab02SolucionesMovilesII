package com.softlabs.network.api.auth;

import com.softlabs.network.api.login.AuthApi;
import com.softlabs.network.api.login.UnauthorizedAuthApi;
import com.softlabs.network.model.request.auth.AuthBySignatureRequest;
import com.softlabs.network.model.request.auth.CreatePinCodeRequest;
import com.softlabs.network.model.request.auth.LogoutRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.auth.AuthResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AuthRepository.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006Jo\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J#\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ/\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\"J+\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Lcom/softlabs/network/api/auth/AuthRepositoryImpl;", "Lcom/softlabs/network/api/auth/AuthRepository;", "authApi", "Lcom/softlabs/network/api/login/AuthApi;", "unauthorizedAuthApi", "Lcom/softlabs/network/api/login/UnauthorizedAuthApi;", "(Lcom/softlabs/network/api/login/AuthApi;Lcom/softlabs/network/api/login/UnauthorizedAuthApi;)V", "auth", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "password", "", "email", "firebaseToken", "gpsAdId", "phone", "confirmationCode", "prefix", "type", "", "referer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authBySign", "requestData", "Lcom/softlabs/network/model/request/auth/AuthBySignatureRequest;", "(Lcom/softlabs/network/model/request/auth/AuthBySignatureRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkPinCode", "Lcom/softlabs/network/model/response/auth/CheckPinCodeResponse;", "publicKey", "pinCode", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPinCode", "", "secretPassword", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logOut", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AuthRepositoryImpl implements AuthRepository {
    private final AuthApi authApi;
    private final UnauthorizedAuthApi unauthorizedAuthApi;

    public AuthRepositoryImpl(AuthApi authApi, UnauthorizedAuthApi unauthorizedAuthApi) {
        Intrinsics.checkNotNullParameter(authApi, "authApi");
        Intrinsics.checkNotNullParameter(unauthorizedAuthApi, "unauthorizedAuthApi");
        this.authApi = authApi;
        this.unauthorizedAuthApi = unauthorizedAuthApi;
    }

    @Override // com.softlabs.network.api.auth.AuthRepository
    public Object auth(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, Continuation<? super BaseApiResponse<AuthResponse>> continuation) {
        return this.unauthorizedAuthApi.auth(str, str2, str3, str4, str5, str6, str7, num, str8, continuation);
    }

    @Override // com.softlabs.network.api.auth.AuthRepository
    public Object authBySign(AuthBySignatureRequest authBySignatureRequest, Continuation<? super BaseApiResponse<AuthResponse>> continuation) {
        return this.unauthorizedAuthApi.authBySignature(authBySignatureRequest, continuation);
    }

    @Override // com.softlabs.network.api.auth.AuthRepository
    public Object createPinCode(String str, String str2, String str3, Continuation<? super BaseApiResponse<Object>> continuation) {
        return this.authApi.createPinCode(new CreatePinCodeRequest(str, str2, str3), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.softlabs.network.api.auth.AuthRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object checkPinCode(java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.auth.CheckPinCodeResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.softlabs.network.api.auth.AuthRepositoryImpl$checkPinCode$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.network.api.auth.AuthRepositoryImpl$checkPinCode$1 r0 = (com.softlabs.network.api.auth.AuthRepositoryImpl$checkPinCode$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.network.api.auth.AuthRepositoryImpl$checkPinCode$1 r0 = new com.softlabs.network.api.auth.AuthRepositoryImpl$checkPinCode$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L45
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.network.api.login.UnauthorizedAuthApi r7 = r4.unauthorizedAuthApi
            com.softlabs.network.model.request.auth.CheckPinCodeRequest r2 = new com.softlabs.network.model.request.auth.CheckPinCodeRequest
            r2.<init>(r5, r6)
            r0.label = r3
            java.lang.Object r7 = r7.checkPinCode(r2, r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            com.softlabs.network.model.response.BaseApiResponse r7 = (com.softlabs.network.model.response.BaseApiResponse) r7
            java.lang.Object r5 = r7.getData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.network.api.auth.AuthRepositoryImpl.checkPinCode(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.softlabs.network.api.auth.AuthRepository
    public Object logOut(String str, String str2, Continuation<? super BaseApiResponse<Unit>> continuation) {
        return this.authApi.logout(new LogoutRequest(str, str2), continuation);
    }
}
