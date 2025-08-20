package com.softlabs.network.model.request.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AuthBySignatureRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/network/model/request/auth/AuthBySignatureRequest;", "", "message", "", "signature", "confirmationCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationCode", "()Ljava/lang/String;", "getMessage", "getSignature", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AuthBySignatureRequest {
    private final String confirmationCode;
    private final String message;
    private final String signature;

    public static /* synthetic */ AuthBySignatureRequest copy$default(AuthBySignatureRequest authBySignatureRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authBySignatureRequest.message;
        }
        if ((i & 2) != 0) {
            str2 = authBySignatureRequest.signature;
        }
        if ((i & 4) != 0) {
            str3 = authBySignatureRequest.confirmationCode;
        }
        return authBySignatureRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.message;
    }

    public final String component2() {
        return this.signature;
    }

    public final String component3() {
        return this.confirmationCode;
    }

    public final AuthBySignatureRequest copy(String message, String signature, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(signature, "signature");
        return new AuthBySignatureRequest(message, signature, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuthBySignatureRequest) {
            AuthBySignatureRequest authBySignatureRequest = (AuthBySignatureRequest) obj;
            return Intrinsics.areEqual(this.message, authBySignatureRequest.message) && Intrinsics.areEqual(this.signature, authBySignatureRequest.signature) && Intrinsics.areEqual(this.confirmationCode, authBySignatureRequest.confirmationCode);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.message.hashCode() * 31) + this.signature.hashCode()) * 31;
        String str = this.confirmationCode;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.message;
        String str2 = this.signature;
        String str3 = this.confirmationCode;
        return "AuthBySignatureRequest(message=" + str + ", signature=" + str2 + ", confirmationCode=" + str3 + ")";
    }

    public AuthBySignatureRequest(String message, String signature, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.message = message;
        this.signature = signature;
        this.confirmationCode = str;
    }

    public /* synthetic */ AuthBySignatureRequest(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getConfirmationCode() {
        return this.confirmationCode;
    }
}
