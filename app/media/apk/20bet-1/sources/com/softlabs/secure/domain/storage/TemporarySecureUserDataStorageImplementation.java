package com.softlabs.secure.domain.storage;

import kotlin.Metadata;
/* compiled from: TemporarySecureUserDataStorageImpl.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\b2\u000e\u0010\u0003\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005H\u0016R\u0016\u0010\u0003\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/softlabs/secure/domain/storage/TemporarySecureUserDataStorageImplementation;", "Lcom/softlabs/secure/domain/storage/SecureUserDataStorage;", "()V", "secretPassword", "", "Lcom/softlabs/secure/domain/storage/SecretPassword;", "getSecretPassword", "saveSecretPassword", "", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TemporarySecureUserDataStorageImplementation implements SecureUserDataStorage {
    private String secretPassword;

    @Override // com.softlabs.secure.domain.storage.SecureUserDataStorage
    public void saveSecretPassword(String str) {
        this.secretPassword = str;
    }

    @Override // com.softlabs.secure.domain.storage.SecureUserDataStorage
    public String getSecretPassword() {
        return this.secretPassword;
    }
}
