package com.softlabs.network.model.response.migration;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DocumentType.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/softlabs/network/model/response/migration/DocumentTypesResponse;", "", "other", "", "Lcom/softlabs/network/model/response/migration/DocumentType;", "(Ljava/util/List;)V", "getOther", "()Ljava/util/List;", "component1", "copy", "equals", "", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DocumentTypesResponse {
    private final List<DocumentType> other;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DocumentTypesResponse copy$default(DocumentTypesResponse documentTypesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = documentTypesResponse.other;
        }
        return documentTypesResponse.copy(list);
    }

    public final List<DocumentType> component1() {
        return this.other;
    }

    public final DocumentTypesResponse copy(List<DocumentType> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new DocumentTypesResponse(other);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DocumentTypesResponse) && Intrinsics.areEqual(this.other, ((DocumentTypesResponse) obj).other);
    }

    public int hashCode() {
        return this.other.hashCode();
    }

    public String toString() {
        List<DocumentType> list = this.other;
        return "DocumentTypesResponse(other=" + list + ")";
    }

    public DocumentTypesResponse(List<DocumentType> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.other = other;
    }

    public final List<DocumentType> getOther() {
        return this.other;
    }
}
