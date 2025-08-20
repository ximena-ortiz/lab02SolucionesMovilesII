package com.softlabs.secure.domain.usecase;

import com.softlabs.core.domain.UseCase;
import com.softlabs.network.api.auth.AuthRepository;
import com.softlabs.secure.domain.repository.KeyPairRepository;
import com.softlabs.secure.domain.storage.SecureUserDataStorage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SavePinCodeDataUseCase.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0019\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/softlabs/secure/domain/usecase/SavePinCodeDataUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Lcom/softlabs/secure/domain/usecase/SavePinCodeDataUseCase$SaveUserSessionData;", "", "keyPairRepository", "Lcom/softlabs/secure/domain/repository/KeyPairRepository;", "authRepository", "Lcom/softlabs/network/api/auth/AuthRepository;", "saveKeyPairByPasswordUseCase", "Lcom/softlabs/secure/domain/usecase/SaveKeyPairByPasswordUseCase;", "secureUserDataStorage", "Lcom/softlabs/secure/domain/storage/SecureUserDataStorage;", "(Lcom/softlabs/secure/domain/repository/KeyPairRepository;Lcom/softlabs/network/api/auth/AuthRepository;Lcom/softlabs/secure/domain/usecase/SaveKeyPairByPasswordUseCase;Lcom/softlabs/secure/domain/storage/SecureUserDataStorage;)V", "execute", "input", "(Lcom/softlabs/secure/domain/usecase/SavePinCodeDataUseCase$SaveUserSessionData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SaveUserSessionData", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SavePinCodeDataUseCase implements UseCase<SaveUserSessionData, Unit> {
    private final AuthRepository authRepository;
    private final KeyPairRepository keyPairRepository;
    private final SaveKeyPairByPasswordUseCase saveKeyPairByPasswordUseCase;
    private final SecureUserDataStorage secureUserDataStorage;

    public SavePinCodeDataUseCase(KeyPairRepository keyPairRepository, AuthRepository authRepository, SaveKeyPairByPasswordUseCase saveKeyPairByPasswordUseCase, SecureUserDataStorage secureUserDataStorage) {
        Intrinsics.checkNotNullParameter(keyPairRepository, "keyPairRepository");
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        Intrinsics.checkNotNullParameter(saveKeyPairByPasswordUseCase, "saveKeyPairByPasswordUseCase");
        Intrinsics.checkNotNullParameter(secureUserDataStorage, "secureUserDataStorage");
        this.keyPairRepository = keyPairRepository;
        this.authRepository = authRepository;
        this.saveKeyPairByPasswordUseCase = saveKeyPairByPasswordUseCase;
        this.secureUserDataStorage = secureUserDataStorage;
    }

    /* compiled from: SavePinCodeDataUseCase.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/secure/domain/usecase/SavePinCodeDataUseCase$SaveUserSessionData;", "", "pinCode", "", "(Ljava/lang/String;)V", "getPinCode", "()Ljava/lang/String;", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class SaveUserSessionData {
        private final String pinCode;

        public SaveUserSessionData(String pinCode) {
            Intrinsics.checkNotNullParameter(pinCode, "pinCode");
            this.pinCode = pinCode;
        }

        public final String getPinCode() {
            return this.pinCode;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef A[RETURN] */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.secure.domain.usecase.SavePinCodeDataUseCase.SaveUserSessionData r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.secure.domain.usecase.SavePinCodeDataUseCase.execute(com.softlabs.secure.domain.usecase.SavePinCodeDataUseCase$SaveUserSessionData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
