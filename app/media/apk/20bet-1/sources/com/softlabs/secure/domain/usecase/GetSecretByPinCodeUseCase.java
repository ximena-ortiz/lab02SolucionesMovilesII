package com.softlabs.secure.domain.usecase;

import com.softlabs.core.domain.UseCase;
import com.softlabs.core.domain.enums.CheckPinCodeState;
import com.softlabs.network.api.auth.AuthRepository;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.secure.domain.storage.SecureUserDataStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetSecretByPinCodeUseCase.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001:\u0002\u0016\u0017B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001d\u0010\u0013\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/softlabs/secure/domain/usecase/GetSecretByPinCodeUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "Lcom/softlabs/secure/domain/storage/SecretPassword;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "authRepository", "Lcom/softlabs/network/api/auth/AuthRepository;", "secureUserDataStorage", "Lcom/softlabs/secure/domain/storage/SecureUserDataStorage;", "(Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/network/api/auth/AuthRepository;Lcom/softlabs/secure/domain/storage/SecureUserDataStorage;)V", "codeNotFoundException", "Lcom/softlabs/secure/domain/usecase/GetSecretByPinCodeUseCase$GetUserSessionException;", "getCodeNotFoundException", "()Lcom/softlabs/secure/domain/usecase/GetSecretByPinCodeUseCase$GetUserSessionException;", "codeRemovedException", "getCodeRemovedException", "userSessionNotFoundException", "getUserSessionNotFoundException", "execute", "input", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GetUserSessionException", "IncorrectPinCodeException", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetSecretByPinCodeUseCase implements UseCase<String, String> {
    private final AppPrefs appPrefs;
    private final AuthRepository authRepository;
    private final SecureUserDataStorage secureUserDataStorage;

    /* compiled from: GetSecretByPinCodeUseCase.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckPinCodeState.values().length];
            try {
                iArr[CheckPinCodeState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckPinCodeState.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckPinCodeState.PIN_CODE_INCORRECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CheckPinCodeState.PIN_CODE_DELETED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CheckPinCodeState.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GetSecretByPinCodeUseCase(AppPrefs appPrefs, AuthRepository authRepository, SecureUserDataStorage secureUserDataStorage) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        Intrinsics.checkNotNullParameter(secureUserDataStorage, "secureUserDataStorage");
        this.appPrefs = appPrefs;
        this.authRepository = authRepository;
        this.secureUserDataStorage = secureUserDataStorage;
    }

    /* compiled from: GetSecretByPinCodeUseCase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/secure/domain/usecase/GetSecretByPinCodeUseCase$GetUserSessionException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class GetUserSessionException extends Exception {
        private final String message;

        public GetUserSessionException(String str) {
            super(str);
            this.message = str;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    /* compiled from: GetSecretByPinCodeUseCase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/secure/domain/usecase/GetSecretByPinCodeUseCase$IncorrectPinCodeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "attemptNumber", "", "(I)V", "getAttemptNumber", "()I", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class IncorrectPinCodeException extends Exception {
        private final int attemptNumber;

        public IncorrectPinCodeException(int i) {
            this.attemptNumber = i;
        }

        public final int getAttemptNumber() {
            return this.attemptNumber;
        }
    }

    private final GetUserSessionException getUserSessionNotFoundException() {
        return new GetUserSessionException("User session not found");
    }

    private final GetUserSessionException getCodeNotFoundException() {
        return new GetUserSessionException("Secret code not found");
    }

    private final GetUserSessionException getCodeRemovedException() {
        return new GetUserSessionException("Code removed error");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c3  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(java.lang.String r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$execute$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$execute$1 r0 = (com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$execute$1 r0 = new com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$execute$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            java.lang.Object r6 = r0.L$0
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase r6 = (com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L65
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.preferences.AppPrefs r7 = r5.appPrefs
            com.fredporciuncula.flow.preferences.Preference r7 = r7.getPublicKey()
            java.lang.Object r7 = r7.get()
            java.lang.String r7 = (java.lang.String) r7
            r2 = r7
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto L54
            int r2 = r2.length()
            if (r2 != 0) goto L52
            goto L54
        L52:
            r2 = r3
            goto L55
        L54:
            r2 = r4
        L55:
            if (r2 != 0) goto Lc8
            com.softlabs.network.api.auth.AuthRepository r2 = r5.authRepository
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r7 = r2.checkPinCode(r7, r6, r0)
            if (r7 != r1) goto L64
            return r1
        L64:
            r6 = r5
        L65:
            com.softlabs.network.model.response.auth.CheckPinCodeResponse r7 = (com.softlabs.network.model.response.auth.CheckPinCodeResponse) r7
            if (r7 == 0) goto Lc3
            com.softlabs.core.domain.enums.CheckPinCodeState r0 = r7.getState()
            int[] r1 = com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r4) goto La6
            r1 = 2
            if (r0 == r1) goto La1
            r1 = 3
            if (r0 == r1) goto L93
            r7 = 4
            if (r0 == r7) goto L8e
            r7 = 5
            if (r0 == r7) goto L89
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L89:
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$GetUserSessionException r6 = r6.getUserSessionNotFoundException()
            throw r6
        L8e:
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$GetUserSessionException r6 = r6.getCodeRemovedException()
            throw r6
        L93:
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$IncorrectPinCodeException r6 = new com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$IncorrectPinCodeException
            java.lang.Integer r7 = r7.getAttemptsNumber()
            int r7 = com.softlabs.core.extensions.NumberKt.orZero(r7)
            r6.<init>(r7)
            throw r6
        La1:
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$GetUserSessionException r6 = r6.getCodeNotFoundException()
            throw r6
        La6:
            java.lang.String r7 = r7.getSecretPassword()
            r0 = r7
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto Lb5
            int r0 = r0.length()
            if (r0 != 0) goto Lb6
        Lb5:
            r3 = r4
        Lb6:
            if (r3 != 0) goto Lbe
            com.softlabs.secure.domain.storage.SecureUserDataStorage r6 = r6.secureUserDataStorage
            r6.saveSecretPassword(r7)
            return r7
        Lbe:
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$GetUserSessionException r6 = r6.getCodeNotFoundException()
            throw r6
        Lc3:
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$GetUserSessionException r6 = r6.getUserSessionNotFoundException()
            throw r6
        Lc8:
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase$GetUserSessionException r6 = r5.getUserSessionNotFoundException()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase.execute(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
