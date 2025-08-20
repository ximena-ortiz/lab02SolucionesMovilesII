package com.softlabs.secure.domain.repository;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import kotlin.Metadata;
/* compiled from: KeyPairRepository.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000f"}, d2 = {"Lcom/softlabs/secure/domain/repository/KeyPairRepository;", "", "generateKeyPair", "Ljava/security/KeyPair;", "randomSeed", "", "signMessage", "message", "privateKey", "Ljava/security/PrivateKey;", "verifySignature", "", "signatureBytes", "publicKey", "Ljava/security/PublicKey;", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface KeyPairRepository {
    KeyPair generateKeyPair(byte[] bArr);

    byte[] signMessage(byte[] bArr, PrivateKey privateKey);

    boolean verifySignature(byte[] bArr, byte[] bArr2, PublicKey publicKey);

    /* compiled from: KeyPairRepository.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ KeyPair generateKeyPair$default(KeyPairRepository keyPairRepository, byte[] bArr, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    bArr = null;
                }
                return keyPairRepository.generateKeyPair(bArr);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateKeyPair");
        }
    }
}
