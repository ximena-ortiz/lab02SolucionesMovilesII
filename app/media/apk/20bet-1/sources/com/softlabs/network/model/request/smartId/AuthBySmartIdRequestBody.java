package com.softlabs.network.model.request.smartId;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AuthBySmartIdRequestBody.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/softlabs/network/model/request/smartId/AuthBySmartIdRequestBody;", "", "idToken", "", "sessionId", "confirmationCode", "documentNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationCode", "()Ljava/lang/String;", "getDocumentNumber", "getIdToken", "getSessionId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AuthBySmartIdRequestBody {
    private final String confirmationCode;
    private final String documentNumber;
    private final String idToken;
    private final String sessionId;

    public static /* synthetic */ AuthBySmartIdRequestBody copy$default(AuthBySmartIdRequestBody authBySmartIdRequestBody, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authBySmartIdRequestBody.idToken;
        }
        if ((i & 2) != 0) {
            str2 = authBySmartIdRequestBody.sessionId;
        }
        if ((i & 4) != 0) {
            str3 = authBySmartIdRequestBody.confirmationCode;
        }
        if ((i & 8) != 0) {
            str4 = authBySmartIdRequestBody.documentNumber;
        }
        return authBySmartIdRequestBody.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.idToken;
    }

    public final String component2() {
        return this.sessionId;
    }

    public final String component3() {
        return this.confirmationCode;
    }

    public final String component4() {
        return this.documentNumber;
    }

    public final AuthBySmartIdRequestBody copy(String idToken, String sessionId, String str, String str2) {
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new AuthBySmartIdRequestBody(idToken, sessionId, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuthBySmartIdRequestBody) {
            AuthBySmartIdRequestBody authBySmartIdRequestBody = (AuthBySmartIdRequestBody) obj;
            return Intrinsics.areEqual(this.idToken, authBySmartIdRequestBody.idToken) && Intrinsics.areEqual(this.sessionId, authBySmartIdRequestBody.sessionId) && Intrinsics.areEqual(this.confirmationCode, authBySmartIdRequestBody.confirmationCode) && Intrinsics.areEqual(this.documentNumber, authBySmartIdRequestBody.documentNumber);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.idToken.hashCode() * 31) + this.sessionId.hashCode()) * 31;
        String str = this.confirmationCode;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.documentNumber;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.idToken;
        String str2 = this.sessionId;
        String str3 = this.confirmationCode;
        String str4 = this.documentNumber;
        return "AuthBySmartIdRequestBody(idToken=" + str + ", sessionId=" + str2 + ", confirmationCode=" + str3 + ", documentNumber=" + str4 + ")";
    }

    public AuthBySmartIdRequestBody(String idToken, String sessionId, String str, String str2) {
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.idToken = idToken;
        this.sessionId = sessionId;
        this.confirmationCode = str;
        this.documentNumber = str2;
    }

    public /* synthetic */ AuthBySmartIdRequestBody(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getConfirmationCode() {
        return this.confirmationCode;
    }

    public final String getDocumentNumber() {
        return this.documentNumber;
    }
}
