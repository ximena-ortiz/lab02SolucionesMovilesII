package com.softlabs.bet20.architecture.features.start.pin.data;

import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PinResult.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult;", "", "BiometricSuccess", "Check", "Create", "Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult$BiometricSuccess;", "Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult$Check;", "Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult$Create;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface PinResult {

    /* compiled from: PinResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult$Check;", "Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult;", "pinCode", "", "(Ljava/lang/String;)V", "getPinCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Check implements PinResult {
        public static final int $stable = 0;
        private final String pinCode;

        public static /* synthetic */ Check copy$default(Check check, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = check.pinCode;
            }
            return check.copy(str);
        }

        public final String component1() {
            return this.pinCode;
        }

        public final Check copy(String pinCode) {
            Intrinsics.checkNotNullParameter(pinCode, "pinCode");
            return new Check(pinCode);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Check) && Intrinsics.areEqual(this.pinCode, ((Check) obj).pinCode);
        }

        public int hashCode() {
            return this.pinCode.hashCode();
        }

        public String toString() {
            String str = this.pinCode;
            return "Check(pinCode=" + str + ")";
        }

        public Check(String pinCode) {
            Intrinsics.checkNotNullParameter(pinCode, "pinCode");
            this.pinCode = pinCode;
        }

        public final String getPinCode() {
            return this.pinCode;
        }
    }

    /* compiled from: PinResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult$Create;", "Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult;", "pinCode", "", "(Ljava/lang/String;)V", "getPinCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Create implements PinResult {
        public static final int $stable = 0;
        private final String pinCode;

        public static /* synthetic */ Create copy$default(Create create, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = create.pinCode;
            }
            return create.copy(str);
        }

        public final String component1() {
            return this.pinCode;
        }

        public final Create copy(String pinCode) {
            Intrinsics.checkNotNullParameter(pinCode, "pinCode");
            return new Create(pinCode);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Create) && Intrinsics.areEqual(this.pinCode, ((Create) obj).pinCode);
        }

        public int hashCode() {
            return this.pinCode.hashCode();
        }

        public String toString() {
            String str = this.pinCode;
            return "Create(pinCode=" + str + ")";
        }

        public Create(String pinCode) {
            Intrinsics.checkNotNullParameter(pinCode, "pinCode");
            this.pinCode = pinCode;
        }

        public final String getPinCode() {
            return this.pinCode;
        }
    }

    /* compiled from: PinResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult$BiometricSuccess;", "Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult;", "cipher", "Ljavax/crypto/Cipher;", "(Ljavax/crypto/Cipher;)V", "getCipher", "()Ljavax/crypto/Cipher;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BiometricSuccess implements PinResult {
        public static final int $stable = 8;
        private final Cipher cipher;

        public static /* synthetic */ BiometricSuccess copy$default(BiometricSuccess biometricSuccess, Cipher cipher, int i, Object obj) {
            if ((i & 1) != 0) {
                cipher = biometricSuccess.cipher;
            }
            return biometricSuccess.copy(cipher);
        }

        public final Cipher component1() {
            return this.cipher;
        }

        public final BiometricSuccess copy(Cipher cipher) {
            Intrinsics.checkNotNullParameter(cipher, "cipher");
            return new BiometricSuccess(cipher);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BiometricSuccess) && Intrinsics.areEqual(this.cipher, ((BiometricSuccess) obj).cipher);
        }

        public int hashCode() {
            return this.cipher.hashCode();
        }

        public String toString() {
            Cipher cipher = this.cipher;
            return "BiometricSuccess(cipher=" + cipher + ")";
        }

        public BiometricSuccess(Cipher cipher) {
            Intrinsics.checkNotNullParameter(cipher, "cipher");
            this.cipher = cipher;
        }

        public final Cipher getCipher() {
            return this.cipher;
        }
    }
}
