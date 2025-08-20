package com.softlabs.network.model.request.auth;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CheckPinCodeRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/model/request/auth/CheckPinCodeRequest;", "", "publicKey", "", "pinCode", "(Ljava/lang/String;Ljava/lang/String;)V", "getPinCode", "()Ljava/lang/String;", "getPublicKey", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CheckPinCodeRequest {
    @SerializedName("pincode")
    private final String pinCode;
    private final String publicKey;

    public static /* synthetic */ CheckPinCodeRequest copy$default(CheckPinCodeRequest checkPinCodeRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkPinCodeRequest.publicKey;
        }
        if ((i & 2) != 0) {
            str2 = checkPinCodeRequest.pinCode;
        }
        return checkPinCodeRequest.copy(str, str2);
    }

    public final String component1() {
        return this.publicKey;
    }

    public final String component2() {
        return this.pinCode;
    }

    public final CheckPinCodeRequest copy(String publicKey, String pinCode) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(pinCode, "pinCode");
        return new CheckPinCodeRequest(publicKey, pinCode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CheckPinCodeRequest) {
            CheckPinCodeRequest checkPinCodeRequest = (CheckPinCodeRequest) obj;
            return Intrinsics.areEqual(this.publicKey, checkPinCodeRequest.publicKey) && Intrinsics.areEqual(this.pinCode, checkPinCodeRequest.pinCode);
        }
        return false;
    }

    public int hashCode() {
        return (this.publicKey.hashCode() * 31) + this.pinCode.hashCode();
    }

    public String toString() {
        String str = this.publicKey;
        String str2 = this.pinCode;
        return "CheckPinCodeRequest(publicKey=" + str + ", pinCode=" + str2 + ")";
    }

    public CheckPinCodeRequest(String publicKey, String pinCode) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(pinCode, "pinCode");
        this.publicKey = publicKey;
        this.pinCode = pinCode;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }

    public final String getPinCode() {
        return this.pinCode;
    }
}
