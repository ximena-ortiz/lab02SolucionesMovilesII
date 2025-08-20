package com.softlabs.bet20.architecture.features.transactionHistory.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TransactionHistoryPresentationModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0010HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jq\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryPresentationModel;", "", "typeText", "", "time", "", "id", "details", "amount", "status", "Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryStatus;", "cancelEnabled", "", "showCancelBtn", "accountBalance", "uiConfig", "Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryUiConfig;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryStatus;ZZLjava/lang/String;Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryUiConfig;)V", "getAccountBalance", "()Ljava/lang/String;", "getAmount", "getCancelEnabled", "()Z", "getDetails", "getId", "getShowCancelBtn", "getStatus", "()Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryStatus;", "getTime", "getTypeText", "()I", "getUiConfig", "()Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryUiConfig;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionHistoryPresentationModel {
    public static final int $stable = 0;
    private final String accountBalance;
    private final String amount;
    private final boolean cancelEnabled;
    private final String details;
    private final String id;
    private final boolean showCancelBtn;
    private final TransactionHistoryStatus status;
    private final String time;
    private final int typeText;
    private final TransactionHistoryUiConfig uiConfig;

    public final int component1() {
        return this.typeText;
    }

    public final TransactionHistoryUiConfig component10() {
        return this.uiConfig;
    }

    public final String component2() {
        return this.time;
    }

    public final String component3() {
        return this.id;
    }

    public final String component4() {
        return this.details;
    }

    public final String component5() {
        return this.amount;
    }

    public final TransactionHistoryStatus component6() {
        return this.status;
    }

    public final boolean component7() {
        return this.cancelEnabled;
    }

    public final boolean component8() {
        return this.showCancelBtn;
    }

    public final String component9() {
        return this.accountBalance;
    }

    public final TransactionHistoryPresentationModel copy(int i, String time, String id, String str, String amount, TransactionHistoryStatus status, boolean z, boolean z2, String str2, TransactionHistoryUiConfig uiConfig) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        return new TransactionHistoryPresentationModel(i, time, id, str, amount, status, z, z2, str2, uiConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TransactionHistoryPresentationModel) {
            TransactionHistoryPresentationModel transactionHistoryPresentationModel = (TransactionHistoryPresentationModel) obj;
            return this.typeText == transactionHistoryPresentationModel.typeText && Intrinsics.areEqual(this.time, transactionHistoryPresentationModel.time) && Intrinsics.areEqual(this.id, transactionHistoryPresentationModel.id) && Intrinsics.areEqual(this.details, transactionHistoryPresentationModel.details) && Intrinsics.areEqual(this.amount, transactionHistoryPresentationModel.amount) && this.status == transactionHistoryPresentationModel.status && this.cancelEnabled == transactionHistoryPresentationModel.cancelEnabled && this.showCancelBtn == transactionHistoryPresentationModel.showCancelBtn && Intrinsics.areEqual(this.accountBalance, transactionHistoryPresentationModel.accountBalance) && Intrinsics.areEqual(this.uiConfig, transactionHistoryPresentationModel.uiConfig);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((this.typeText * 31) + this.time.hashCode()) * 31) + this.id.hashCode()) * 31;
        String str = this.details;
        int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.amount.hashCode()) * 31) + this.status.hashCode()) * 31;
        boolean z = this.cancelEnabled;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode2 + i) * 31;
        boolean z2 = this.showCancelBtn;
        int i3 = (i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        String str2 = this.accountBalance;
        return ((i3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.uiConfig.hashCode();
    }

    public String toString() {
        int i = this.typeText;
        String str = this.time;
        String str2 = this.id;
        String str3 = this.details;
        String str4 = this.amount;
        TransactionHistoryStatus transactionHistoryStatus = this.status;
        boolean z = this.cancelEnabled;
        boolean z2 = this.showCancelBtn;
        String str5 = this.accountBalance;
        TransactionHistoryUiConfig transactionHistoryUiConfig = this.uiConfig;
        return "TransactionHistoryPresentationModel(typeText=" + i + ", time=" + str + ", id=" + str2 + ", details=" + str3 + ", amount=" + str4 + ", status=" + transactionHistoryStatus + ", cancelEnabled=" + z + ", showCancelBtn=" + z2 + ", accountBalance=" + str5 + ", uiConfig=" + transactionHistoryUiConfig + ")";
    }

    public TransactionHistoryPresentationModel(int i, String time, String id, String str, String amount, TransactionHistoryStatus status, boolean z, boolean z2, String str2, TransactionHistoryUiConfig uiConfig) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.typeText = i;
        this.time = time;
        this.id = id;
        this.details = str;
        this.amount = amount;
        this.status = status;
        this.cancelEnabled = z;
        this.showCancelBtn = z2;
        this.accountBalance = str2;
        this.uiConfig = uiConfig;
    }

    public final int getTypeText() {
        return this.typeText;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getId() {
        return this.id;
    }

    public final String getDetails() {
        return this.details;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final TransactionHistoryStatus getStatus() {
        return this.status;
    }

    public final boolean getCancelEnabled() {
        return this.cancelEnabled;
    }

    public final boolean getShowCancelBtn() {
        return this.showCancelBtn;
    }

    public final String getAccountBalance() {
        return this.accountBalance;
    }

    public final TransactionHistoryUiConfig getUiConfig() {
        return this.uiConfig;
    }
}
