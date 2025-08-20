package com.softlabs.network.model.response.smartId;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SmartIdSessionResponse.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/network/model/response/smartId/SmartIdSessionResponse;", "", "code", "", "token", "sessionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getSessionId", "getToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SmartIdSessionResponse {
    private final String code;
    private final String sessionId;
    private final String token;

    public static /* synthetic */ SmartIdSessionResponse copy$default(SmartIdSessionResponse smartIdSessionResponse, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = smartIdSessionResponse.code;
        }
        if ((i & 2) != 0) {
            str2 = smartIdSessionResponse.token;
        }
        if ((i & 4) != 0) {
            str3 = smartIdSessionResponse.sessionId;
        }
        return smartIdSessionResponse.copy(str, str2, str3);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.token;
    }

    public final String component3() {
        return this.sessionId;
    }

    public final SmartIdSessionResponse copy(String code, String token, String sessionId) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new SmartIdSessionResponse(code, token, sessionId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SmartIdSessionResponse) {
            SmartIdSessionResponse smartIdSessionResponse = (SmartIdSessionResponse) obj;
            return Intrinsics.areEqual(this.code, smartIdSessionResponse.code) && Intrinsics.areEqual(this.token, smartIdSessionResponse.token) && Intrinsics.areEqual(this.sessionId, smartIdSessionResponse.sessionId);
        }
        return false;
    }

    public int hashCode() {
        return (((this.code.hashCode() * 31) + this.token.hashCode()) * 31) + this.sessionId.hashCode();
    }

    public String toString() {
        String str = this.code;
        String str2 = this.token;
        String str3 = this.sessionId;
        return "SmartIdSessionResponse(code=" + str + ", token=" + str2 + ", sessionId=" + str3 + ")";
    }

    public SmartIdSessionResponse(String code, String token, String sessionId) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.code = code;
        this.token = token;
        this.sessionId = sessionId;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getSessionId() {
        return this.sessionId;
    }
}
