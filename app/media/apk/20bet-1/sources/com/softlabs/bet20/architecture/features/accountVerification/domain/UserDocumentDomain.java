package com.softlabs.bet20.architecture.features.accountVerification.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserDocumentDomain.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jp\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018¨\u0006."}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserDocumentDomain;", "", "id", "", "uploadName", "", "status", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/VerificationStatus;", "updatedAt", "showLoading", "", "rejectReason", "localAddedDocument", "loadingProgress", "localeId", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/accountVerification/domain/VerificationStatus;Ljava/lang/String;ZLjava/lang/String;ZILjava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLoadingProgress", "()I", "getLocalAddedDocument", "()Z", "getLocaleId", "()Ljava/lang/String;", "getRejectReason", "getShowLoading", "getStatus", "()Lcom/softlabs/bet20/architecture/features/accountVerification/domain/VerificationStatus;", "getUpdatedAt", "getUploadName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/accountVerification/domain/VerificationStatus;Ljava/lang/String;ZLjava/lang/String;ZILjava/lang/String;)Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserDocumentDomain;", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserDocumentDomain {
    public static final int $stable = 0;
    private final Integer id;
    private final int loadingProgress;
    private final boolean localAddedDocument;
    private final String localeId;
    private final String rejectReason;
    private final boolean showLoading;
    private final VerificationStatus status;
    private final String updatedAt;
    private final String uploadName;

    public final Integer component1() {
        return this.id;
    }

    public final String component2() {
        return this.uploadName;
    }

    public final VerificationStatus component3() {
        return this.status;
    }

    public final String component4() {
        return this.updatedAt;
    }

    public final boolean component5() {
        return this.showLoading;
    }

    public final String component6() {
        return this.rejectReason;
    }

    public final boolean component7() {
        return this.localAddedDocument;
    }

    public final int component8() {
        return this.loadingProgress;
    }

    public final String component9() {
        return this.localeId;
    }

    public final UserDocumentDomain copy(Integer num, String uploadName, VerificationStatus status, String str, boolean z, String str2, boolean z2, int i, String str3) {
        Intrinsics.checkNotNullParameter(uploadName, "uploadName");
        Intrinsics.checkNotNullParameter(status, "status");
        return new UserDocumentDomain(num, uploadName, status, str, z, str2, z2, i, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserDocumentDomain) {
            UserDocumentDomain userDocumentDomain = (UserDocumentDomain) obj;
            return Intrinsics.areEqual(this.id, userDocumentDomain.id) && Intrinsics.areEqual(this.uploadName, userDocumentDomain.uploadName) && this.status == userDocumentDomain.status && Intrinsics.areEqual(this.updatedAt, userDocumentDomain.updatedAt) && this.showLoading == userDocumentDomain.showLoading && Intrinsics.areEqual(this.rejectReason, userDocumentDomain.rejectReason) && this.localAddedDocument == userDocumentDomain.localAddedDocument && this.loadingProgress == userDocumentDomain.loadingProgress && Intrinsics.areEqual(this.localeId, userDocumentDomain.localeId);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Integer num = this.id;
        int hashCode = (((((num == null ? 0 : num.hashCode()) * 31) + this.uploadName.hashCode()) * 31) + this.status.hashCode()) * 31;
        String str = this.updatedAt;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.showLoading;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode2 + i) * 31;
        String str2 = this.rejectReason;
        int hashCode3 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z2 = this.localAddedDocument;
        int i3 = (((hashCode3 + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.loadingProgress) * 31;
        String str3 = this.localeId;
        return i3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        String str = this.uploadName;
        VerificationStatus verificationStatus = this.status;
        String str2 = this.updatedAt;
        boolean z = this.showLoading;
        String str3 = this.rejectReason;
        boolean z2 = this.localAddedDocument;
        int i = this.loadingProgress;
        String str4 = this.localeId;
        return "UserDocumentDomain(id=" + num + ", uploadName=" + str + ", status=" + verificationStatus + ", updatedAt=" + str2 + ", showLoading=" + z + ", rejectReason=" + str3 + ", localAddedDocument=" + z2 + ", loadingProgress=" + i + ", localeId=" + str4 + ")";
    }

    public UserDocumentDomain(Integer num, String uploadName, VerificationStatus status, String str, boolean z, String str2, boolean z2, int i, String str3) {
        Intrinsics.checkNotNullParameter(uploadName, "uploadName");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = num;
        this.uploadName = uploadName;
        this.status = status;
        this.updatedAt = str;
        this.showLoading = z;
        this.rejectReason = str2;
        this.localAddedDocument = z2;
        this.loadingProgress = i;
        this.localeId = str3;
    }

    public /* synthetic */ UserDocumentDomain(Integer num, String str, VerificationStatus verificationStatus, String str2, boolean z, String str3, boolean z2, int i, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, verificationStatus, str2, z, str3, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? "" : str4);
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getUploadName() {
        return this.uploadName;
    }

    public final VerificationStatus getStatus() {
        return this.status;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final boolean getShowLoading() {
        return this.showLoading;
    }

    public final String getRejectReason() {
        return this.rejectReason;
    }

    public final boolean getLocalAddedDocument() {
        return this.localAddedDocument;
    }

    public final int getLoadingProgress() {
        return this.loadingProgress;
    }

    public final String getLocaleId() {
        return this.localeId;
    }
}
