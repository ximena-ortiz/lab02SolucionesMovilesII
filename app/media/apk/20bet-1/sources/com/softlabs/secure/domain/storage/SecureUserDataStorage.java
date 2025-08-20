package com.softlabs.secure.domain.storage;

import kotlin.Metadata;
/* compiled from: SecureUserDataStorage.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0007H&¨\u0006\b"}, d2 = {"Lcom/softlabs/secure/domain/storage/SecureUserDataStorage;", "", "getSecretPassword", "", "saveSecretPassword", "", "secretPassword", "Lcom/softlabs/secure/domain/storage/SecretPassword;", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface SecureUserDataStorage {
    String getSecretPassword();

    void saveSecretPassword(String str);
}
