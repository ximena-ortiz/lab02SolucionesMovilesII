package com.softlabs.secure.domain.usecase;

import com.softlabs.core.domain.UseCase;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.secure.domain.storage.SecureUserDataStorage;
import com.softlabs.secure.utils.EncrypterBiometric;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetSecretByBiometricUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001d\u0010\n\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/secure/domain/usecase/GetSecretByBiometricUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Ljavax/crypto/Cipher;", "", "Lcom/softlabs/secure/domain/storage/SecretPassword;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "secureUserDataStorage", "Lcom/softlabs/secure/domain/storage/SecureUserDataStorage;", "(Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/secure/domain/storage/SecureUserDataStorage;)V", "execute", "input", "(Ljavax/crypto/Cipher;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetSecretByBiometricUseCase implements UseCase<Cipher, String> {
    private final AppPrefs appPrefs;
    private final SecureUserDataStorage secureUserDataStorage;

    public GetSecretByBiometricUseCase(AppPrefs appPrefs, SecureUserDataStorage secureUserDataStorage) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(secureUserDataStorage, "secureUserDataStorage");
        this.appPrefs = appPrefs;
        this.secureUserDataStorage = secureUserDataStorage;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(Cipher cipher, Continuation<? super String> continuation) {
        String str = this.appPrefs.getSecretPasswordBiometric().get();
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            throw new IllegalStateException("Secret password is null or empty");
        }
        String decrypt = EncrypterBiometric.INSTANCE.decrypt(str, cipher);
        this.secureUserDataStorage.saveSecretPassword(decrypt);
        return decrypt;
    }
}
