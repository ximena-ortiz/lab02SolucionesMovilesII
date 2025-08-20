package com.softlabs.network.model.response.accountVerification;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserDocumentItem.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003JT\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006\""}, d2 = {"Lcom/softlabs/network/model/response/accountVerification/UserDocumentItem;", "", "id", "", "uploadName", "", "status", "rejectReason", "updatedAt", "localeId", "(Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLocaleId", "()Ljava/lang/String;", "getRejectReason", "getStatus", "()I", "getUpdatedAt", "getUploadName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/softlabs/network/model/response/accountVerification/UserDocumentItem;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserDocumentItem {
    private final Integer id;
    private final String localeId;
    private final String rejectReason;
    private final int status;
    private final String updatedAt;
    private final String uploadName;

    public static /* synthetic */ UserDocumentItem copy$default(UserDocumentItem userDocumentItem, Integer num, String str, int i, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = userDocumentItem.id;
        }
        if ((i2 & 2) != 0) {
            str = userDocumentItem.uploadName;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            i = userDocumentItem.status;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str2 = userDocumentItem.rejectReason;
        }
        String str6 = str2;
        if ((i2 & 16) != 0) {
            str3 = userDocumentItem.updatedAt;
        }
        String str7 = str3;
        if ((i2 & 32) != 0) {
            str4 = userDocumentItem.localeId;
        }
        return userDocumentItem.copy(num, str5, i3, str6, str7, str4);
    }

    public final Integer component1() {
        return this.id;
    }

    public final String component2() {
        return this.uploadName;
    }

    public final int component3() {
        return this.status;
    }

    public final String component4() {
        return this.rejectReason;
    }

    public final String component5() {
        return this.updatedAt;
    }

    public final String component6() {
        return this.localeId;
    }

    public final UserDocumentItem copy(Integer num, String str, int i, String str2, String str3, String str4) {
        return new UserDocumentItem(num, str, i, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserDocumentItem) {
            UserDocumentItem userDocumentItem = (UserDocumentItem) obj;
            return Intrinsics.areEqual(this.id, userDocumentItem.id) && Intrinsics.areEqual(this.uploadName, userDocumentItem.uploadName) && this.status == userDocumentItem.status && Intrinsics.areEqual(this.rejectReason, userDocumentItem.rejectReason) && Intrinsics.areEqual(this.updatedAt, userDocumentItem.updatedAt) && Intrinsics.areEqual(this.localeId, userDocumentItem.localeId);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.id;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.uploadName;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.status) * 31;
        String str2 = this.rejectReason;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.updatedAt;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.localeId;
        return hashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        String str = this.uploadName;
        int i = this.status;
        String str2 = this.rejectReason;
        String str3 = this.updatedAt;
        String str4 = this.localeId;
        return "UserDocumentItem(id=" + num + ", uploadName=" + str + ", status=" + i + ", rejectReason=" + str2 + ", updatedAt=" + str3 + ", localeId=" + str4 + ")";
    }

    public UserDocumentItem(Integer num, String str, int i, String str2, String str3, String str4) {
        this.id = num;
        this.uploadName = str;
        this.status = i;
        this.rejectReason = str2;
        this.updatedAt = str3;
        this.localeId = str4;
    }

    public /* synthetic */ UserDocumentItem(Integer num, String str, int i, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, i, str2, str3, (i2 & 32) != 0 ? "" : str4);
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getUploadName() {
        return this.uploadName;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getRejectReason() {
        return this.rejectReason;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getLocaleId() {
        return this.localeId;
    }
}
