package com.softlabs.bet20.architecture.features.accountVerification.domain.model;

import com.softlabs.network.model.request.accountVerification.RequestUserFiles;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SendDocumentData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/model/SendDocumentsData;", "", "userFiles", "Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;", "localeId", "", "(Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;Ljava/lang/String;)V", "getLocaleId", "()Ljava/lang/String;", "getUserFiles", "()Lcom/softlabs/network/model/request/accountVerification/RequestUserFiles;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SendDocumentsData {
    public static final int $stable = 8;
    private final String localeId;
    private final RequestUserFiles userFiles;

    public static /* synthetic */ SendDocumentsData copy$default(SendDocumentsData sendDocumentsData, RequestUserFiles requestUserFiles, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            requestUserFiles = sendDocumentsData.userFiles;
        }
        if ((i & 2) != 0) {
            str = sendDocumentsData.localeId;
        }
        return sendDocumentsData.copy(requestUserFiles, str);
    }

    public final RequestUserFiles component1() {
        return this.userFiles;
    }

    public final String component2() {
        return this.localeId;
    }

    public final SendDocumentsData copy(RequestUserFiles userFiles, String localeId) {
        Intrinsics.checkNotNullParameter(userFiles, "userFiles");
        Intrinsics.checkNotNullParameter(localeId, "localeId");
        return new SendDocumentsData(userFiles, localeId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SendDocumentsData) {
            SendDocumentsData sendDocumentsData = (SendDocumentsData) obj;
            return Intrinsics.areEqual(this.userFiles, sendDocumentsData.userFiles) && Intrinsics.areEqual(this.localeId, sendDocumentsData.localeId);
        }
        return false;
    }

    public int hashCode() {
        return (this.userFiles.hashCode() * 31) + this.localeId.hashCode();
    }

    public String toString() {
        RequestUserFiles requestUserFiles = this.userFiles;
        String str = this.localeId;
        return "SendDocumentsData(userFiles=" + requestUserFiles + ", localeId=" + str + ")";
    }

    public SendDocumentsData(RequestUserFiles userFiles, String localeId) {
        Intrinsics.checkNotNullParameter(userFiles, "userFiles");
        Intrinsics.checkNotNullParameter(localeId, "localeId");
        this.userFiles = userFiles;
        this.localeId = localeId;
    }

    public final RequestUserFiles getUserFiles() {
        return this.userFiles;
    }

    public final String getLocaleId() {
        return this.localeId;
    }
}
