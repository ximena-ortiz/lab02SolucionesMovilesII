package com.softlabs.network.model.request.auth;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LogoutRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/model/request/auth/LogoutRequest;", "", "firebaseToken", "", "publicKey", "(Ljava/lang/String;Ljava/lang/String;)V", "getFirebaseToken", "()Ljava/lang/String;", "getPublicKey", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LogoutRequest {
    @SerializedName("firebaseToken")
    private final String firebaseToken;
    @SerializedName("publicKey")
    private final String publicKey;

    public static /* synthetic */ LogoutRequest copy$default(LogoutRequest logoutRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = logoutRequest.firebaseToken;
        }
        if ((i & 2) != 0) {
            str2 = logoutRequest.publicKey;
        }
        return logoutRequest.copy(str, str2);
    }

    public final String component1() {
        return this.firebaseToken;
    }

    public final String component2() {
        return this.publicKey;
    }

    public final LogoutRequest copy(String str, String str2) {
        return new LogoutRequest(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LogoutRequest) {
            LogoutRequest logoutRequest = (LogoutRequest) obj;
            return Intrinsics.areEqual(this.firebaseToken, logoutRequest.firebaseToken) && Intrinsics.areEqual(this.publicKey, logoutRequest.publicKey);
        }
        return false;
    }

    public int hashCode() {
        String str = this.firebaseToken;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.publicKey;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.firebaseToken;
        String str2 = this.publicKey;
        return "LogoutRequest(firebaseToken=" + str + ", publicKey=" + str2 + ")";
    }

    public LogoutRequest(String str, String str2) {
        this.firebaseToken = str;
        this.publicKey = str2;
    }

    public final String getFirebaseToken() {
        return this.firebaseToken;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }
}
