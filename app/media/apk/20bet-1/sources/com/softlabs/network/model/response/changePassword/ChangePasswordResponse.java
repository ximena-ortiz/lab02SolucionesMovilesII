package com.softlabs.network.model.response.changePassword;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ChangePasswordResponse.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/model/response/changePassword/ChangePasswordResponse;", "", "messages", "", "token", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessages", "()Ljava/lang/String;", "getToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ChangePasswordResponse {
    private final String messages;
    private final String token;

    public static /* synthetic */ ChangePasswordResponse copy$default(ChangePasswordResponse changePasswordResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = changePasswordResponse.messages;
        }
        if ((i & 2) != 0) {
            str2 = changePasswordResponse.token;
        }
        return changePasswordResponse.copy(str, str2);
    }

    public final String component1() {
        return this.messages;
    }

    public final String component2() {
        return this.token;
    }

    public final ChangePasswordResponse copy(String messages, String token) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(token, "token");
        return new ChangePasswordResponse(messages, token);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChangePasswordResponse) {
            ChangePasswordResponse changePasswordResponse = (ChangePasswordResponse) obj;
            return Intrinsics.areEqual(this.messages, changePasswordResponse.messages) && Intrinsics.areEqual(this.token, changePasswordResponse.token);
        }
        return false;
    }

    public int hashCode() {
        return (this.messages.hashCode() * 31) + this.token.hashCode();
    }

    public String toString() {
        String str = this.messages;
        String str2 = this.token;
        return "ChangePasswordResponse(messages=" + str + ", token=" + str2 + ")";
    }

    public ChangePasswordResponse(String messages, String token) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(token, "token");
        this.messages = messages;
        this.token = token;
    }

    public final String getMessages() {
        return this.messages;
    }

    public final String getToken() {
        return this.token;
    }
}
