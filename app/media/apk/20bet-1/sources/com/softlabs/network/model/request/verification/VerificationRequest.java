package com.softlabs.network.model.request.verification;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: VerificationRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/softlabs/network/model/request/verification/VerificationRequest;", "", "email", "", "phone", "password", "confirmationCode", "type", "", "prefix", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getConfirmationCode", "()Ljava/lang/String;", "getEmail", "getPassword", "getPhone", "getPrefix", "getType", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VerificationRequest {
    private final String confirmationCode;
    private final String email;
    private final String password;
    private final String phone;
    private final String prefix;
    private final int type;

    public static /* synthetic */ VerificationRequest copy$default(VerificationRequest verificationRequest, String str, String str2, String str3, String str4, int i, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = verificationRequest.email;
        }
        if ((i2 & 2) != 0) {
            str2 = verificationRequest.phone;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = verificationRequest.password;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            str4 = verificationRequest.confirmationCode;
        }
        String str8 = str4;
        if ((i2 & 16) != 0) {
            i = verificationRequest.type;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            str5 = verificationRequest.prefix;
        }
        return verificationRequest.copy(str, str6, str7, str8, i3, str5);
    }

    public final String component1() {
        return this.email;
    }

    public final String component2() {
        return this.phone;
    }

    public final String component3() {
        return this.password;
    }

    public final String component4() {
        return this.confirmationCode;
    }

    public final int component5() {
        return this.type;
    }

    public final String component6() {
        return this.prefix;
    }

    public final VerificationRequest copy(String str, String str2, String str3, String str4, int i, String str5) {
        return new VerificationRequest(str, str2, str3, str4, i, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VerificationRequest) {
            VerificationRequest verificationRequest = (VerificationRequest) obj;
            return Intrinsics.areEqual(this.email, verificationRequest.email) && Intrinsics.areEqual(this.phone, verificationRequest.phone) && Intrinsics.areEqual(this.password, verificationRequest.password) && Intrinsics.areEqual(this.confirmationCode, verificationRequest.confirmationCode) && this.type == verificationRequest.type && Intrinsics.areEqual(this.prefix, verificationRequest.prefix);
        }
        return false;
    }

    public int hashCode() {
        String str = this.email;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phone;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.password;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.confirmationCode;
        int hashCode4 = (((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.type) * 31;
        String str5 = this.prefix;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        String str = this.email;
        String str2 = this.phone;
        String str3 = this.password;
        String str4 = this.confirmationCode;
        int i = this.type;
        String str5 = this.prefix;
        return "VerificationRequest(email=" + str + ", phone=" + str2 + ", password=" + str3 + ", confirmationCode=" + str4 + ", type=" + i + ", prefix=" + str5 + ")";
    }

    public VerificationRequest(String str, String str2, String str3, String str4, int i, String str5) {
        this.email = str;
        this.phone = str2;
        this.password = str3;
        this.confirmationCode = str4;
        this.type = i;
        this.prefix = str5;
    }

    public /* synthetic */ VerificationRequest(String str, String str2, String str3, String str4, int i, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, i, (i2 & 32) != 0 ? null : str5);
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getConfirmationCode() {
        return this.confirmationCode;
    }

    public final int getType() {
        return this.type;
    }

    public final String getPrefix() {
        return this.prefix;
    }
}
