package com.softlabs.bet20.architecture.features.start.passwordRecovery.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SendResetLinkRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/SendResetLinkRequest;", "", "email", "", "phone", "type", "", "prefix", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPhone", "getPrefix", "getType", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SendResetLinkRequest {
    public static final int $stable = 0;
    private final String email;
    private final String phone;
    private final String prefix;
    private final int type;

    public static /* synthetic */ SendResetLinkRequest copy$default(SendResetLinkRequest sendResetLinkRequest, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sendResetLinkRequest.email;
        }
        if ((i2 & 2) != 0) {
            str2 = sendResetLinkRequest.phone;
        }
        if ((i2 & 4) != 0) {
            i = sendResetLinkRequest.type;
        }
        if ((i2 & 8) != 0) {
            str3 = sendResetLinkRequest.prefix;
        }
        return sendResetLinkRequest.copy(str, str2, i, str3);
    }

    public final String component1() {
        return this.email;
    }

    public final String component2() {
        return this.phone;
    }

    public final int component3() {
        return this.type;
    }

    public final String component4() {
        return this.prefix;
    }

    public final SendResetLinkRequest copy(String str, String str2, int i, String str3) {
        return new SendResetLinkRequest(str, str2, i, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SendResetLinkRequest) {
            SendResetLinkRequest sendResetLinkRequest = (SendResetLinkRequest) obj;
            return Intrinsics.areEqual(this.email, sendResetLinkRequest.email) && Intrinsics.areEqual(this.phone, sendResetLinkRequest.phone) && this.type == sendResetLinkRequest.type && Intrinsics.areEqual(this.prefix, sendResetLinkRequest.prefix);
        }
        return false;
    }

    public int hashCode() {
        String str = this.email;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phone;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type) * 31;
        String str3 = this.prefix;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.email;
        String str2 = this.phone;
        int i = this.type;
        String str3 = this.prefix;
        return "SendResetLinkRequest(email=" + str + ", phone=" + str2 + ", type=" + i + ", prefix=" + str3 + ")";
    }

    public SendResetLinkRequest(String str, String str2, int i, String str3) {
        this.email = str;
        this.phone = str2;
        this.type = i;
        this.prefix = str3;
    }

    public /* synthetic */ SendResetLinkRequest(String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, i, (i2 & 8) != 0 ? null : str3);
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final int getType() {
        return this.type;
    }

    public final String getPrefix() {
        return this.prefix;
    }
}
