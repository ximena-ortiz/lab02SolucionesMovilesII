package com.softlabs.secure.domain.usecase;

import com.softlabs.core.domain.UseCase;
import com.softlabs.secure.utils.EncrypterStringAES;
import com.softlabs.secure.utils.SecretGenerator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EncryptDataUseCase.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\u0019\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/secure/domain/usecase/EncryptDataUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Lcom/softlabs/secure/domain/usecase/EncryptDataUseCase$EncryptDataRequest;", "", "()V", "encryptWithRandomSalt", "value", "password", "execute", "input", "(Lcom/softlabs/secure/domain/usecase/EncryptDataUseCase$EncryptDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "EncryptDataRequest", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EncryptDataUseCase implements UseCase<EncryptDataRequest, String> {

    /* compiled from: EncryptDataUseCase.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/softlabs/secure/domain/usecase/EncryptDataUseCase$EncryptDataRequest;", "", "data", "", "password", "(Ljava/lang/String;Ljava/lang/String;)V", "getData", "()Ljava/lang/String;", "getPassword", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class EncryptDataRequest {
        private final String data;
        private final String password;

        public EncryptDataRequest(String data, String password) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(password, "password");
            this.data = data;
            this.password = password;
        }

        public final String getData() {
            return this.data;
        }

        public final String getPassword() {
            return this.password;
        }
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(EncryptDataRequest encryptDataRequest, Continuation<? super String> continuation) {
        return encryptWithRandomSalt(encryptDataRequest.getData(), encryptDataRequest.getPassword());
    }

    private final String encryptWithRandomSalt(String str, String str2) {
        return EncrypterStringAES.INSTANCE.encrypt(str, str2, SecretGenerator.INSTANCE.generateRandomSeed());
    }
}
