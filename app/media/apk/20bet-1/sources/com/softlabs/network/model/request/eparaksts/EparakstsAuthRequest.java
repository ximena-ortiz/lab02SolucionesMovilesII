package com.softlabs.network.model.request.eparaksts;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EparakstsAuthRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/network/model/request/eparaksts/EparakstsAuthRequest;", "", "code", "", "state", "sessionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getSessionId", "getState", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EparakstsAuthRequest {
    private final String code;
    private final String sessionId;
    private final String state;

    public EparakstsAuthRequest() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ EparakstsAuthRequest copy$default(EparakstsAuthRequest eparakstsAuthRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eparakstsAuthRequest.code;
        }
        if ((i & 2) != 0) {
            str2 = eparakstsAuthRequest.state;
        }
        if ((i & 4) != 0) {
            str3 = eparakstsAuthRequest.sessionId;
        }
        return eparakstsAuthRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.state;
    }

    public final String component3() {
        return this.sessionId;
    }

    public final EparakstsAuthRequest copy(String str, String str2, String str3) {
        return new EparakstsAuthRequest(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EparakstsAuthRequest) {
            EparakstsAuthRequest eparakstsAuthRequest = (EparakstsAuthRequest) obj;
            return Intrinsics.areEqual(this.code, eparakstsAuthRequest.code) && Intrinsics.areEqual(this.state, eparakstsAuthRequest.state) && Intrinsics.areEqual(this.sessionId, eparakstsAuthRequest.sessionId);
        }
        return false;
    }

    public int hashCode() {
        String str = this.code;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.state;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sessionId;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.code;
        String str2 = this.state;
        String str3 = this.sessionId;
        return "EparakstsAuthRequest(code=" + str + ", state=" + str2 + ", sessionId=" + str3 + ")";
    }

    public EparakstsAuthRequest(String str, String str2, String str3) {
        this.code = str;
        this.state = str2;
        this.sessionId = str3;
    }

    public /* synthetic */ EparakstsAuthRequest(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getState() {
        return this.state;
    }

    public final String getSessionId() {
        return this.sessionId;
    }
}
