package com.softlabs.secure.utils;

import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import java.security.Key;
import java.security.KeyStore;
import java.security.UnrecoverableKeyException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import timber.log.Timber;
/* compiled from: EncrypterBiometric.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ$\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011J\b\u0010\u0018\u001a\u00020\u000fH\u0002J\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001a\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u001f\u001a\u00020 J\u0012\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020 H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/softlabs/secure/utils/EncrypterBiometric;", "", "()V", "ALGORITHM_IV_SIZE", "", "ENCRYPTION_ALGORITHM", "", "ENCRYPTION_BLOCK_MODE", "ENCRYPTION_KEY", "ENCRYPTION_PADDING", "KEYSTORE", "KEY_LENGTH", "decrypt", "data", "cipher", "Ljavax/crypto/Cipher;", "decryptAES", "", "dataBytes", "encrypt", "encryptAES", "Lkotlin/Pair;", "extractIvFromCipherText", "byteArray", "getCipher", "getInitializedCipherForDecryption", "initializationVector", "onBiometricChangedError", "Lkotlin/Function0;", "", "getInitializedCipherForEncryption", "forceCreateKey", "", "getOrCreateSecretKey", "Ljavax/crypto/SecretKey;", "forceCreate", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EncrypterBiometric {
    private static final int ALGORITHM_IV_SIZE = 12;
    private static final String ENCRYPTION_ALGORITHM = "AES";
    private static final String ENCRYPTION_BLOCK_MODE = "GCM";
    private static final String ENCRYPTION_KEY = "bio_encryption_key";
    private static final String ENCRYPTION_PADDING = "NoPadding";
    public static final EncrypterBiometric INSTANCE = new EncrypterBiometric();
    private static final String KEYSTORE = "AndroidKeyStore";
    private static final int KEY_LENGTH = 256;

    private EncrypterBiometric() {
    }

    public final String encrypt(String data, Cipher cipher) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        Pair<byte[], byte[]> encryptAES = encryptAES(bytes, cipher);
        return Base64Utils.INSTANCE.encodeToString(ArraysKt.plus(encryptAES.getSecond(), encryptAES.getFirst()));
    }

    public final String decrypt(String data, Cipher cipher) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        byte[] decodeFromString = Base64Utils.INSTANCE.decodeFromString(data);
        return new String(decryptAES(ArraysKt.copyOfRange(decodeFromString, 12, decodeFromString.length), cipher), Charsets.UTF_8);
    }

    public final byte[] extractIvFromCipherText(byte[] byteArray) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        if (byteArray.length < 12) {
            throw new Exception("Too small iv size");
        }
        return ArraysKt.copyOfRange(byteArray, 0, 12);
    }

    private final Pair<byte[], byte[]> encryptAES(byte[] bArr, Cipher cipher) {
        return new Pair<>(cipher.doFinal(bArr), cipher.getIV());
    }

    private final byte[] decryptAES(byte[] bArr, Cipher cipher) {
        byte[] doFinal = cipher.doFinal(bArr);
        Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
        return doFinal;
    }

    public static /* synthetic */ Cipher getInitializedCipherForEncryption$default(EncrypterBiometric encrypterBiometric, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return encrypterBiometric.getInitializedCipherForEncryption(z);
    }

    public final Cipher getInitializedCipherForEncryption(boolean z) {
        Cipher cipher = getCipher();
        try {
            cipher.init(1, getOrCreateSecretKey(z));
            return cipher;
        } catch (KeyPermanentlyInvalidatedException e) {
            Timber.Forest.e(e);
            if (z) {
                return null;
            }
            return getInitializedCipherForEncryption(true);
        } catch (IllegalStateException e2) {
            Timber.Forest.e(e2);
            return null;
        } catch (Exception e3) {
            Timber.Forest.e(e3);
            return null;
        }
    }

    public final Cipher getInitializedCipherForDecryption(byte[] initializationVector, Function0<Unit> onBiometricChangedError) {
        Intrinsics.checkNotNullParameter(initializationVector, "initializationVector");
        Intrinsics.checkNotNullParameter(onBiometricChangedError, "onBiometricChangedError");
        Cipher cipher = getCipher();
        try {
            cipher.init(2, getOrCreateSecretKey$default(this, false, 1, null), new GCMParameterSpec(128, initializationVector));
            return cipher;
        } catch (KeyPermanentlyInvalidatedException e) {
            onBiometricChangedError.invoke();
            Timber.Forest.e(e);
            return null;
        } catch (IllegalStateException e2) {
            Timber.Forest.e(e2);
            return null;
        } catch (Exception e3) {
            Timber.Forest.e(e3);
            return null;
        }
    }

    private final Cipher getCipher() {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(...)");
        return cipher;
    }

    static /* synthetic */ SecretKey getOrCreateSecretKey$default(EncrypterBiometric encrypterBiometric, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return encrypterBiometric.getOrCreateSecretKey(z);
    }

    private final SecretKey getOrCreateSecretKey(boolean z) {
        if (!z) {
            KeyStore keyStore = KeyStore.getInstance(KEYSTORE);
            keyStore.load(null);
            try {
                Key key = keyStore.getKey(ENCRYPTION_KEY, null);
                SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
                if (secretKey != null) {
                    return secretKey;
                }
            } catch (UnrecoverableKeyException e) {
                Timber.Forest.e(e);
            }
        }
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(ENCRYPTION_KEY, 3);
        builder.setBlockModes("GCM");
        builder.setEncryptionPaddings(ENCRYPTION_PADDING);
        builder.setKeySize(256);
        builder.setUserAuthenticationRequired(true);
        KeyGenParameterSpec build = builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        KeyGenerator keyGenerator = KeyGenerator.getInstance(ENCRYPTION_ALGORITHM, KEYSTORE);
        keyGenerator.init(build);
        SecretKey generateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNullExpressionValue(generateKey, "generateKey(...)");
        return generateKey;
    }
}
