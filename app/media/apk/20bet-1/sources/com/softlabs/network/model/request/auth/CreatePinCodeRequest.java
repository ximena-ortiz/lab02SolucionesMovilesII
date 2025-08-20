package com.softlabs.network.model.request.auth;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CreatePinCodeRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/network/model/request/auth/CreatePinCodeRequest;", "", "pinCode", "", "secretPassword", "publicKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPinCode", "()Ljava/lang/String;", "getPublicKey", "getSecretPassword", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CreatePinCodeRequest {
    @SerializedName("pincode")
    private final String pinCode;
    private final String publicKey;
    private final String secretPassword;

    public static /* synthetic */ CreatePinCodeRequest copy$default(CreatePinCodeRequest createPinCodeRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createPinCodeRequest.pinCode;
        }
        if ((i & 2) != 0) {
            str2 = createPinCodeRequest.secretPassword;
        }
        if ((i & 4) != 0) {
            str3 = createPinCodeRequest.publicKey;
        }
        return createPinCodeRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.pinCode;
    }

    public final String component2() {
        return this.secretPassword;
    }

    public final String component3() {
        return this.publicKey;
    }

    public final CreatePinCodeRequest copy(String pinCode, String secretPassword, String publicKey) {
        Intrinsics.checkNotNullParameter(pinCode, "pinCode");
        Intrinsics.checkNotNullParameter(secretPassword, "secretPassword");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        return new CreatePinCodeRequest(pinCode, secretPassword, publicKey);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CreatePinCodeRequest) {
            CreatePinCodeRequest createPinCodeRequest = (CreatePinCodeRequest) obj;
            return Intrinsics.areEqual(this.pinCode, createPinCodeRequest.pinCode) && Intrinsics.areEqual(this.secretPassword, createPinCodeRequest.secretPassword) && Intrinsics.areEqual(this.publicKey, createPinCodeRequest.publicKey);
        }
        return false;
    }

    public int hashCode() {
        return (((this.pinCode.hashCode() * 31) + this.secretPassword.hashCode()) * 31) + this.publicKey.hashCode();
    }

    public String toString() {
        String str = this.pinCode;
        String str2 = this.secretPassword;
        String str3 = this.publicKey;
        return "CreatePinCodeRequest(pinCode=" + str + ", secretPassword=" + str2 + ", publicKey=" + str3 + ")";
    }

    public CreatePinCodeRequest(String pinCode, String secretPassword, String publicKey) {
        Intrinsics.checkNotNullParameter(pinCode, "pinCode");
        Intrinsics.checkNotNullParameter(secretPassword, "secretPassword");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        this.pinCode = pinCode;
        this.secretPassword = secretPassword;
        this.publicKey = publicKey;
    }

    public final String getPinCode() {
        return this.pinCode;
    }

    public final String getSecretPassword() {
        return this.secretPassword;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }
}
