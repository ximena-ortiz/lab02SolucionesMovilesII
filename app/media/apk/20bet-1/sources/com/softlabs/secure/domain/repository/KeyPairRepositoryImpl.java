package com.softlabs.secure.domain.repository;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.ECGenParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: KeyPairRepositoryImpl.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0011"}, d2 = {"Lcom/softlabs/secure/domain/repository/KeyPairRepositoryImpl;", "Lcom/softlabs/secure/domain/repository/KeyPairRepository;", "()V", "generateKeyPair", "Ljava/security/KeyPair;", "randomSeed", "", "signMessage", "message", "privateKey", "Ljava/security/PrivateKey;", "verifySignature", "", "signatureBytes", "publicKey", "Ljava/security/PublicKey;", "Companion", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class KeyPairRepositoryImpl implements KeyPairRepository {
    public static final Companion Companion = new Companion(null);
    private static final String SIGNATURE_ALGORITHM = "SHA256withECDSA";

    @Override // com.softlabs.secure.domain.repository.KeyPairRepository
    public KeyPair generateKeyPair(byte[] bArr) {
        SecureRandom secureRandom;
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        Intrinsics.checkNotNullExpressionValue(keyPairGenerator, "getInstance(...)");
        ECGenParameterSpec eCGenParameterSpec = new ECGenParameterSpec("secp256r1");
        if (bArr != null) {
            secureRandom = SecureRandom.getInstance("SHA1PRNG");
            secureRandom.setSeed(bArr);
        } else {
            secureRandom = new SecureRandom();
        }
        keyPairGenerator.initialize(eCGenParameterSpec, secureRandom);
        KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
        Intrinsics.checkNotNullExpressionValue(generateKeyPair, "generateKeyPair(...)");
        return generateKeyPair;
    }

    @Override // com.softlabs.secure.domain.repository.KeyPairRepository
    public byte[] signMessage(byte[] message, PrivateKey privateKey) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM);
        Intrinsics.checkNotNullExpressionValue(signature, "getInstance(...)");
        signature.initSign(privateKey);
        signature.update(message);
        byte[] sign = signature.sign();
        Intrinsics.checkNotNullExpressionValue(sign, "sign(...)");
        return sign;
    }

    @Override // com.softlabs.secure.domain.repository.KeyPairRepository
    public boolean verifySignature(byte[] message, byte[] signatureBytes, PublicKey publicKey) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(signatureBytes, "signatureBytes");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM);
        signature.initVerify(publicKey);
        signature.update(message);
        try {
            return signature.verify(signatureBytes);
        } catch (Exception unused) {
            return false;
        }
    }

    /* compiled from: KeyPairRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/softlabs/secure/domain/repository/KeyPairRepositoryImpl$Companion;", "", "()V", "SIGNATURE_ALGORITHM", "", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
