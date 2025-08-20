package com.softlabs.network.model.response.accountVerification;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserUnwatchedDocument.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/network/model/response/accountVerification/UserUnwatchedDocument;", "", "changedDocumentCount", "Lcom/softlabs/network/model/response/accountVerification/ChangedDocumentCount;", "(Lcom/softlabs/network/model/response/accountVerification/ChangedDocumentCount;)V", "getChangedDocumentCount", "()Lcom/softlabs/network/model/response/accountVerification/ChangedDocumentCount;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserUnwatchedDocument {
    @SerializedName("item")
    private final ChangedDocumentCount changedDocumentCount;

    public static /* synthetic */ UserUnwatchedDocument copy$default(UserUnwatchedDocument userUnwatchedDocument, ChangedDocumentCount changedDocumentCount, int i, Object obj) {
        if ((i & 1) != 0) {
            changedDocumentCount = userUnwatchedDocument.changedDocumentCount;
        }
        return userUnwatchedDocument.copy(changedDocumentCount);
    }

    public final ChangedDocumentCount component1() {
        return this.changedDocumentCount;
    }

    public final UserUnwatchedDocument copy(ChangedDocumentCount changedDocumentCount) {
        Intrinsics.checkNotNullParameter(changedDocumentCount, "changedDocumentCount");
        return new UserUnwatchedDocument(changedDocumentCount);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserUnwatchedDocument) && Intrinsics.areEqual(this.changedDocumentCount, ((UserUnwatchedDocument) obj).changedDocumentCount);
    }

    public int hashCode() {
        return this.changedDocumentCount.hashCode();
    }

    public String toString() {
        ChangedDocumentCount changedDocumentCount = this.changedDocumentCount;
        return "UserUnwatchedDocument(changedDocumentCount=" + changedDocumentCount + ")";
    }

    public UserUnwatchedDocument(ChangedDocumentCount changedDocumentCount) {
        Intrinsics.checkNotNullParameter(changedDocumentCount, "changedDocumentCount");
        this.changedDocumentCount = changedDocumentCount;
    }

    public final ChangedDocumentCount getChangedDocumentCount() {
        return this.changedDocumentCount;
    }
}
