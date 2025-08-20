package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.bet20.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UserDocumentDomain.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001dBK\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/VerificationStatus;", "", "id", "", "removeIconVisibility", "", "trashIconVisibility", "questionIconVisibility", "refreshIconVisibility", "overlayVisibility", "statusColor", "statusText", "(Ljava/lang/String;IIZZZZZII)V", "getId", "()I", "getOverlayVisibility", "()Z", "getQuestionIconVisibility", "getRefreshIconVisibility", "getRemoveIconVisibility", "getStatusColor", "getStatusText", "getTrashIconVisibility", "PENDING", "APPROVED", "REJECTED", "SEEN", "LOADING", "ERROR", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class VerificationStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VerificationStatus[] $VALUES;
    public static final Companion Companion;
    private final int id;
    private final boolean overlayVisibility;
    private final boolean questionIconVisibility;
    private final boolean refreshIconVisibility;
    private final boolean removeIconVisibility;
    private final int statusColor;
    private final int statusText;
    private final boolean trashIconVisibility;
    public static final VerificationStatus PENDING = new VerificationStatus("PENDING", 0, 0, false, false, false, false, false, R.color.yellow, R.string.pending);
    public static final VerificationStatus APPROVED = new VerificationStatus("APPROVED", 1, 1, false, false, false, false, false, R.color.green, R.string.approved);
    public static final VerificationStatus REJECTED = new VerificationStatus("REJECTED", 2, 2, false, false, true, false, false, R.color.salmon, R.string.rejected);
    public static final VerificationStatus SEEN = new VerificationStatus("SEEN", 3, 3, false, false, false, false, false, R.color.yellow, R.string.pending);
    public static final VerificationStatus LOADING = new VerificationStatus("LOADING", 4, 4, true, false, false, false, true, R.color.dtGrayFont20, R.string.downloading);
    public static final VerificationStatus ERROR = new VerificationStatus("ERROR", 5, 5, false, true, false, true, false, R.color.salmon, R.string.uploadFail);

    private static final /* synthetic */ VerificationStatus[] $values() {
        return new VerificationStatus[]{PENDING, APPROVED, REJECTED, SEEN, LOADING, ERROR};
    }

    public static EnumEntries<VerificationStatus> getEntries() {
        return $ENTRIES;
    }

    public static VerificationStatus valueOf(String str) {
        return (VerificationStatus) Enum.valueOf(VerificationStatus.class, str);
    }

    public static VerificationStatus[] values() {
        return (VerificationStatus[]) $VALUES.clone();
    }

    private VerificationStatus(String str, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i3, int i4) {
        this.id = i2;
        this.removeIconVisibility = z;
        this.trashIconVisibility = z2;
        this.questionIconVisibility = z3;
        this.refreshIconVisibility = z4;
        this.overlayVisibility = z5;
        this.statusColor = i3;
        this.statusText = i4;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getRemoveIconVisibility() {
        return this.removeIconVisibility;
    }

    public final boolean getTrashIconVisibility() {
        return this.trashIconVisibility;
    }

    public final boolean getQuestionIconVisibility() {
        return this.questionIconVisibility;
    }

    public final boolean getRefreshIconVisibility() {
        return this.refreshIconVisibility;
    }

    public final boolean getOverlayVisibility() {
        return this.overlayVisibility;
    }

    public final int getStatusColor() {
        return this.statusColor;
    }

    public final int getStatusText() {
        return this.statusText;
    }

    static {
        VerificationStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    /* compiled from: UserDocumentDomain.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/VerificationStatus$Companion;", "", "()V", "fromValue", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/VerificationStatus;", "id", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VerificationStatus fromValue(int i) {
            boolean z = true;
            if (i != VerificationStatus.PENDING.getId() && i != VerificationStatus.SEEN.getId()) {
                z = false;
            }
            return z ? VerificationStatus.PENDING : i == VerificationStatus.APPROVED.getId() ? VerificationStatus.APPROVED : i == VerificationStatus.REJECTED.getId() ? VerificationStatus.REJECTED : VerificationStatus.ERROR;
        }
    }
}
