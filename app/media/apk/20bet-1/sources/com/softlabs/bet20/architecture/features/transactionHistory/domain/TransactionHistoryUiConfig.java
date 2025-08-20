package com.softlabs.bet20.architecture.features.transactionHistory.domain;

import kotlin.Metadata;
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryUiConfig;", "", "isShowBalance", "", "isShowStatus", "amountColor", "", "arrowImage", "(ZZII)V", "getAmountColor", "()I", "getArrowImage", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionHistoryUiConfig {
    public static final int $stable = 0;
    private final int amountColor;
    private final int arrowImage;
    private final boolean isShowBalance;
    private final boolean isShowStatus;

    public static /* synthetic */ TransactionHistoryUiConfig copy$default(TransactionHistoryUiConfig transactionHistoryUiConfig, boolean z, boolean z2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = transactionHistoryUiConfig.isShowBalance;
        }
        if ((i3 & 2) != 0) {
            z2 = transactionHistoryUiConfig.isShowStatus;
        }
        if ((i3 & 4) != 0) {
            i = transactionHistoryUiConfig.amountColor;
        }
        if ((i3 & 8) != 0) {
            i2 = transactionHistoryUiConfig.arrowImage;
        }
        return transactionHistoryUiConfig.copy(z, z2, i, i2);
    }

    public final boolean component1() {
        return this.isShowBalance;
    }

    public final boolean component2() {
        return this.isShowStatus;
    }

    public final int component3() {
        return this.amountColor;
    }

    public final int component4() {
        return this.arrowImage;
    }

    public final TransactionHistoryUiConfig copy(boolean z, boolean z2, int i, int i2) {
        return new TransactionHistoryUiConfig(z, z2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TransactionHistoryUiConfig) {
            TransactionHistoryUiConfig transactionHistoryUiConfig = (TransactionHistoryUiConfig) obj;
            return this.isShowBalance == transactionHistoryUiConfig.isShowBalance && this.isShowStatus == transactionHistoryUiConfig.isShowStatus && this.amountColor == transactionHistoryUiConfig.amountColor && this.arrowImage == transactionHistoryUiConfig.arrowImage;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z = this.isShowBalance;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.isShowStatus;
        return ((((i + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.amountColor) * 31) + this.arrowImage;
    }

    public String toString() {
        boolean z = this.isShowBalance;
        boolean z2 = this.isShowStatus;
        int i = this.amountColor;
        int i2 = this.arrowImage;
        return "TransactionHistoryUiConfig(isShowBalance=" + z + ", isShowStatus=" + z2 + ", amountColor=" + i + ", arrowImage=" + i2 + ")";
    }

    public TransactionHistoryUiConfig(boolean z, boolean z2, int i, int i2) {
        this.isShowBalance = z;
        this.isShowStatus = z2;
        this.amountColor = i;
        this.arrowImage = i2;
    }

    public final boolean isShowBalance() {
        return this.isShowBalance;
    }

    public final boolean isShowStatus() {
        return this.isShowStatus;
    }

    public final int getAmountColor() {
        return this.amountColor;
    }

    public final int getArrowImage() {
        return this.arrowImage;
    }
}
