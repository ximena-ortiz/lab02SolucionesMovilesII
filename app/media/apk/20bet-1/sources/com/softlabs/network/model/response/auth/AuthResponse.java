package com.softlabs.network.model.response.auth;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AuthResponse.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/softlabs/network/model/response/auth/AuthResponse;", "", "()V", "apiErrorCode", "", "getApiErrorCode", "()I", "atoken", "", "getAtoken", "()Ljava/lang/String;", "setAtoken", "(Ljava/lang/String;)V", GlobalKt.ARG_VERIFICATION_AUTH_TYPE, "getVerificationAuthType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "wrongAttempts", "getWrongAttempts", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AuthResponse {
    @SerializedName("apiErrorCode")
    private final int apiErrorCode;
    @SerializedName("token")
    private String atoken = "";
    @SerializedName("authType")
    private final Integer verificationAuthType;
    @SerializedName("wrongAttempts")
    private final int wrongAttempts;

    public final String getAtoken() {
        return this.atoken;
    }

    public final void setAtoken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.atoken = str;
    }

    public final int getApiErrorCode() {
        return this.apiErrorCode;
    }

    public final Integer getVerificationAuthType() {
        return this.verificationAuthType;
    }

    public final int getWrongAttempts() {
        return this.wrongAttempts;
    }
}
