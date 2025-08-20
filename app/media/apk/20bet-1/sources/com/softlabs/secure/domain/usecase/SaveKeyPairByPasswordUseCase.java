package com.softlabs.secure.domain.usecase;

import com.softlabs.core.domain.UseCase;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.secure.domain.usecase.EncryptDataUseCase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SaveKeyPairByPasswordUseCase.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0019\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ!\u0010\f\u001a\u00020\r*\u00020\r2\n\u0010\u000e\u001a\u00060\rj\u0002`\u000fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/secure/domain/usecase/SaveKeyPairByPasswordUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Lcom/softlabs/secure/domain/usecase/SaveKeyPairByPasswordUseCase$SaveUserSecretData;", "", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "encryptedDataUseCase", "Lcom/softlabs/secure/domain/usecase/EncryptDataUseCase;", "(Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/secure/domain/usecase/EncryptDataUseCase;)V", "execute", "input", "(Lcom/softlabs/secure/domain/usecase/SaveKeyPairByPasswordUseCase$SaveUserSecretData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "encrypt", "", "secretPassword", "Lcom/softlabs/secure/domain/storage/SecretPassword;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SaveUserSecretData", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SaveKeyPairByPasswordUseCase implements UseCase<SaveUserSecretData, Unit> {
    private final AppPrefs appPrefs;
    private final EncryptDataUseCase encryptedDataUseCase;

    public SaveKeyPairByPasswordUseCase(AppPrefs appPrefs, EncryptDataUseCase encryptedDataUseCase) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(encryptedDataUseCase, "encryptedDataUseCase");
        this.appPrefs = appPrefs;
        this.encryptedDataUseCase = encryptedDataUseCase;
    }

    /* compiled from: SaveKeyPairByPasswordUseCase.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/softlabs/secure/domain/usecase/SaveKeyPairByPasswordUseCase$SaveUserSecretData;", "", "secretPassword", "", "Lcom/softlabs/secure/domain/storage/SecretPassword;", "privateKey", "", "publicKey", "(Ljava/lang/String;[B[B)V", "getPrivateKey", "()[B", "getPublicKey", "getSecretPassword", "()Ljava/lang/String;", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class SaveUserSecretData {
        private final byte[] privateKey;
        private final byte[] publicKey;
        private final String secretPassword;

        public SaveUserSecretData(String secretPassword, byte[] privateKey, byte[] publicKey) {
            Intrinsics.checkNotNullParameter(secretPassword, "secretPassword");
            Intrinsics.checkNotNullParameter(privateKey, "privateKey");
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            this.secretPassword = secretPassword;
            this.privateKey = privateKey;
            this.publicKey = publicKey;
        }

        public final String getSecretPassword() {
            return this.secretPassword;
        }

        public final byte[] getPrivateKey() {
            return this.privateKey;
        }

        public final byte[] getPublicKey() {
            return this.publicKey;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase.SaveUserSecretData r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase$execute$1
            if (r0 == 0) goto L14
            r0 = r8
            com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase$execute$1 r0 = (com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase$execute$1 r0 = new com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase$execute$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r0 = r0.L$0
            com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase r0 = (com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            com.softlabs.secure.utils.Base64Utils r8 = com.softlabs.secure.utils.Base64Utils.INSTANCE
            byte[] r2 = r7.getPublicKey()
            java.lang.String r8 = r8.encodeToString(r2)
            com.softlabs.secure.utils.Base64Utils r2 = com.softlabs.secure.utils.Base64Utils.INSTANCE
            byte[] r4 = r7.getPrivateKey()
            java.lang.String r2 = r2.encodeToString(r4)
            java.lang.String r7 = r7.getSecretPassword()
            r0.L$0 = r6
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r7 = r6.encrypt(r2, r7, r0)
            if (r7 != r1) goto L62
            return r1
        L62:
            r0 = r6
            r5 = r8
            r8 = r7
            r7 = r5
        L66:
            java.lang.String r8 = (java.lang.String) r8
            com.softlabs.preferences.AppPrefs r1 = r0.appPrefs
            com.fredporciuncula.flow.preferences.Preference r1 = r1.getPublicKey()
            r1.set(r7)
            com.softlabs.preferences.AppPrefs r7 = r0.appPrefs
            com.fredporciuncula.flow.preferences.Preference r7 = r7.getPrivateKey()
            r7.set(r8)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase.execute(com.softlabs.secure.domain.usecase.SaveKeyPairByPasswordUseCase$SaveUserSecretData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object encrypt(String str, String str2, Continuation<? super String> continuation) {
        return this.encryptedDataUseCase.execute(new EncryptDataUseCase.EncryptDataRequest(str, str2), continuation);
    }
}
