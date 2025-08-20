package com.softlabs.network.model.request.migration;

import com.softlabs.preferences.data.RegistrationConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MigrationRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/softlabs/network/model/request/migration/MigrationRequest;", "", "email", "", "street", "docTypeId", "", RegistrationConstantsKt.ID_DOCUMENT_NUMBER_FIELD, "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getDocNumber", "()Ljava/lang/String;", "getDocTypeId", "()I", "getEmail", "getStreet", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MigrationRequest {
    private final String docNumber;
    private final int docTypeId;
    private final String email;
    private final String street;

    public static /* synthetic */ MigrationRequest copy$default(MigrationRequest migrationRequest, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = migrationRequest.email;
        }
        if ((i2 & 2) != 0) {
            str2 = migrationRequest.street;
        }
        if ((i2 & 4) != 0) {
            i = migrationRequest.docTypeId;
        }
        if ((i2 & 8) != 0) {
            str3 = migrationRequest.docNumber;
        }
        return migrationRequest.copy(str, str2, i, str3);
    }

    public final String component1() {
        return this.email;
    }

    public final String component2() {
        return this.street;
    }

    public final int component3() {
        return this.docTypeId;
    }

    public final String component4() {
        return this.docNumber;
    }

    public final MigrationRequest copy(String email, String street, int i, String docNumber) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(street, "street");
        Intrinsics.checkNotNullParameter(docNumber, "docNumber");
        return new MigrationRequest(email, street, i, docNumber);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MigrationRequest) {
            MigrationRequest migrationRequest = (MigrationRequest) obj;
            return Intrinsics.areEqual(this.email, migrationRequest.email) && Intrinsics.areEqual(this.street, migrationRequest.street) && this.docTypeId == migrationRequest.docTypeId && Intrinsics.areEqual(this.docNumber, migrationRequest.docNumber);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.email.hashCode() * 31) + this.street.hashCode()) * 31) + this.docTypeId) * 31) + this.docNumber.hashCode();
    }

    public String toString() {
        String str = this.email;
        String str2 = this.street;
        int i = this.docTypeId;
        String str3 = this.docNumber;
        return "MigrationRequest(email=" + str + ", street=" + str2 + ", docTypeId=" + i + ", docNumber=" + str3 + ")";
    }

    public MigrationRequest(String email, String street, int i, String docNumber) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(street, "street");
        Intrinsics.checkNotNullParameter(docNumber, "docNumber");
        this.email = email;
        this.street = street;
        this.docTypeId = i;
        this.docNumber = docNumber;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getStreet() {
        return this.street;
    }

    public final int getDocTypeId() {
        return this.docTypeId;
    }

    public final String getDocNumber() {
        return this.docNumber;
    }
}
