package com.softlabs.network.model.request.accountVerification;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RequestUserFile.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/network/model/request/accountVerification/RequestUserFile;", "", "file", "Lcom/softlabs/network/model/request/accountVerification/UserFile;", "(Lcom/softlabs/network/model/request/accountVerification/UserFile;)V", "getFile", "()Lcom/softlabs/network/model/request/accountVerification/UserFile;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RequestUserFile {
    private final UserFile file;

    public static /* synthetic */ RequestUserFile copy$default(RequestUserFile requestUserFile, UserFile userFile, int i, Object obj) {
        if ((i & 1) != 0) {
            userFile = requestUserFile.file;
        }
        return requestUserFile.copy(userFile);
    }

    public final UserFile component1() {
        return this.file;
    }

    public final RequestUserFile copy(UserFile file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new RequestUserFile(file);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RequestUserFile) && Intrinsics.areEqual(this.file, ((RequestUserFile) obj).file);
    }

    public int hashCode() {
        return this.file.hashCode();
    }

    public String toString() {
        UserFile userFile = this.file;
        return "RequestUserFile(file=" + userFile + ")";
    }

    public RequestUserFile(UserFile file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
    }

    public final UserFile getFile() {
        return this.file;
    }
}
