package com.softlabs.bet20.architecture.features.start.login.data;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CatchAuthErrorsResponse.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ8\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/login/data/CatchAuthErrorsResponse;", "", "id", "", "wrongAttempts", "requireCredentialSave", "", GlobalKt.ARG_VERIFICATION_AUTH_TYPE, "(IIZLjava/lang/Integer;)V", "getId", "()I", "getRequireCredentialSave", "()Z", "getVerificationAuthType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWrongAttempts", "component1", "component2", "component3", "component4", "copy", "(IIZLjava/lang/Integer;)Lcom/softlabs/bet20/architecture/features/start/login/data/CatchAuthErrorsResponse;", "equals", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CatchAuthErrorsResponse {
    public static final int $stable = 0;
    private final int id;
    private final boolean requireCredentialSave;
    private final Integer verificationAuthType;
    private final int wrongAttempts;

    public static /* synthetic */ CatchAuthErrorsResponse copy$default(CatchAuthErrorsResponse catchAuthErrorsResponse, int i, int i2, boolean z, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = catchAuthErrorsResponse.id;
        }
        if ((i3 & 2) != 0) {
            i2 = catchAuthErrorsResponse.wrongAttempts;
        }
        if ((i3 & 4) != 0) {
            z = catchAuthErrorsResponse.requireCredentialSave;
        }
        if ((i3 & 8) != 0) {
            num = catchAuthErrorsResponse.verificationAuthType;
        }
        return catchAuthErrorsResponse.copy(i, i2, z, num);
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.wrongAttempts;
    }

    public final boolean component3() {
        return this.requireCredentialSave;
    }

    public final Integer component4() {
        return this.verificationAuthType;
    }

    public final CatchAuthErrorsResponse copy(int i, int i2, boolean z, Integer num) {
        return new CatchAuthErrorsResponse(i, i2, z, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CatchAuthErrorsResponse) {
            CatchAuthErrorsResponse catchAuthErrorsResponse = (CatchAuthErrorsResponse) obj;
            return this.id == catchAuthErrorsResponse.id && this.wrongAttempts == catchAuthErrorsResponse.wrongAttempts && this.requireCredentialSave == catchAuthErrorsResponse.requireCredentialSave && Intrinsics.areEqual(this.verificationAuthType, catchAuthErrorsResponse.verificationAuthType);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = ((this.id * 31) + this.wrongAttempts) * 31;
        boolean z = this.requireCredentialSave;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        Integer num = this.verificationAuthType;
        return i3 + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        int i = this.id;
        int i2 = this.wrongAttempts;
        boolean z = this.requireCredentialSave;
        Integer num = this.verificationAuthType;
        return "CatchAuthErrorsResponse(id=" + i + ", wrongAttempts=" + i2 + ", requireCredentialSave=" + z + ", verificationAuthType=" + num + ")";
    }

    public CatchAuthErrorsResponse(int i, int i2, boolean z, Integer num) {
        this.id = i;
        this.wrongAttempts = i2;
        this.requireCredentialSave = z;
        this.verificationAuthType = num;
    }

    public /* synthetic */ CatchAuthErrorsResponse(int i, int i2, boolean z, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? null : num);
    }

    public final int getId() {
        return this.id;
    }

    public final int getWrongAttempts() {
        return this.wrongAttempts;
    }

    public final boolean getRequireCredentialSave() {
        return this.requireCredentialSave;
    }

    public final Integer getVerificationAuthType() {
        return this.verificationAuthType;
    }
}
