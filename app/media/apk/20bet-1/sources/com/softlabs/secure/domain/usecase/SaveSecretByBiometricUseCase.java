package com.softlabs.secure.domain.usecase;

import com.softlabs.core.domain.UseCase;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.secure.domain.storage.SecureUserDataStorage;
import com.softlabs.secure.utils.EncrypterBiometric;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SaveSecretByBiometricUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001b\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/secure/domain/usecase/SaveSecretByBiometricUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Ljavax/crypto/Cipher;", "", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "secureUserDataStorage", "Lcom/softlabs/secure/domain/storage/SecureUserDataStorage;", "(Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/secure/domain/storage/SecureUserDataStorage;)V", "execute", "input", "(Ljavax/crypto/Cipher;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SaveSecretByBiometricUseCase implements UseCase<Cipher, Unit> {
    private final AppPrefs appPrefs;
    private final SecureUserDataStorage secureUserDataStorage;

    public SaveSecretByBiometricUseCase(AppPrefs appPrefs, SecureUserDataStorage secureUserDataStorage) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(secureUserDataStorage, "secureUserDataStorage");
        this.appPrefs = appPrefs;
        this.secureUserDataStorage = secureUserDataStorage;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(Cipher cipher, Continuation<? super Unit> continuation) {
        String secretPassword = this.secureUserDataStorage.getSecretPassword();
        String str = secretPassword;
        if (str == null || str.length() == 0) {
            throw new IllegalStateException("Secret password is null or empty");
        }
        if (cipher != null) {
            secretPassword = EncrypterBiometric.INSTANCE.encrypt(secretPassword, cipher);
        }
        this.appPrefs.getSecretPasswordBiometric().set(secretPassword);
        return Unit.INSTANCE;
    }
}
