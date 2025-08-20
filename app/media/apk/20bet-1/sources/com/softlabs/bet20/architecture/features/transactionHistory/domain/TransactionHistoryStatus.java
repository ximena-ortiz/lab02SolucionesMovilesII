package com.softlabs.bet20.architecture.features.transactionHistory.domain;

import com.softlabs.bet20.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TransactionHistoryPresentationModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryStatus;", "", "statusText", "", "statusColor", "(Ljava/lang/String;III)V", "getStatusColor", "()I", "getStatusText", "PENDING", "SUCCESS", "CANCELED", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionHistoryStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransactionHistoryStatus[] $VALUES;
    private final int statusColor;
    private final int statusText;
    public static final TransactionHistoryStatus PENDING = new TransactionHistoryStatus("PENDING", 0, R.string.pending, R.color.yellow);
    public static final TransactionHistoryStatus SUCCESS = new TransactionHistoryStatus("SUCCESS", 1, R.string.success, R.color.green);
    public static final TransactionHistoryStatus CANCELED = new TransactionHistoryStatus("CANCELED", 2, R.string.canceled, R.color.salmon);

    private static final /* synthetic */ TransactionHistoryStatus[] $values() {
        return new TransactionHistoryStatus[]{PENDING, SUCCESS, CANCELED};
    }

    public static EnumEntries<TransactionHistoryStatus> getEntries() {
        return $ENTRIES;
    }

    public static TransactionHistoryStatus valueOf(String str) {
        return (TransactionHistoryStatus) Enum.valueOf(TransactionHistoryStatus.class, str);
    }

    public static TransactionHistoryStatus[] values() {
        return (TransactionHistoryStatus[]) $VALUES.clone();
    }

    private TransactionHistoryStatus(String str, int i, int i2, int i3) {
        this.statusText = i2;
        this.statusColor = i3;
    }

    public final int getStatusText() {
        return this.statusText;
    }

    public final int getStatusColor() {
        return this.statusColor;
    }

    static {
        TransactionHistoryStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
