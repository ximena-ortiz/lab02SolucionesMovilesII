package com.softlabs.network.model.response.transactionHistory;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TransactionHistoryDataModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/softlabs/network/model/response/transactionHistory/TransactionHistoryDataModel;", "", "page", "", "limit", "total", "", "payments", "", "Lcom/softlabs/network/model/response/transactionHistory/TransactionHistoryDataModel$TransactionHistoryPaymentDataModel;", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getLimit", "()Ljava/lang/String;", "getPage", "getPayments", "()Ljava/util/List;", "getTotal", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "TransactionHistoryPaymentDataModel", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionHistoryDataModel {
    private final String limit;
    private final String page;
    private final List<TransactionHistoryPaymentDataModel> payments;
    private final int total;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransactionHistoryDataModel copy$default(TransactionHistoryDataModel transactionHistoryDataModel, String str, String str2, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = transactionHistoryDataModel.page;
        }
        if ((i2 & 2) != 0) {
            str2 = transactionHistoryDataModel.limit;
        }
        if ((i2 & 4) != 0) {
            i = transactionHistoryDataModel.total;
        }
        if ((i2 & 8) != 0) {
            list = transactionHistoryDataModel.payments;
        }
        return transactionHistoryDataModel.copy(str, str2, i, list);
    }

    public final String component1() {
        return this.page;
    }

    public final String component2() {
        return this.limit;
    }

    public final int component3() {
        return this.total;
    }

    public final List<TransactionHistoryPaymentDataModel> component4() {
        return this.payments;
    }

    public final TransactionHistoryDataModel copy(String page, String limit, int i, List<TransactionHistoryPaymentDataModel> payments) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(limit, "limit");
        Intrinsics.checkNotNullParameter(payments, "payments");
        return new TransactionHistoryDataModel(page, limit, i, payments);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TransactionHistoryDataModel) {
            TransactionHistoryDataModel transactionHistoryDataModel = (TransactionHistoryDataModel) obj;
            return Intrinsics.areEqual(this.page, transactionHistoryDataModel.page) && Intrinsics.areEqual(this.limit, transactionHistoryDataModel.limit) && this.total == transactionHistoryDataModel.total && Intrinsics.areEqual(this.payments, transactionHistoryDataModel.payments);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.page.hashCode() * 31) + this.limit.hashCode()) * 31) + this.total) * 31) + this.payments.hashCode();
    }

    public String toString() {
        String str = this.page;
        String str2 = this.limit;
        int i = this.total;
        List<TransactionHistoryPaymentDataModel> list = this.payments;
        return "TransactionHistoryDataModel(page=" + str + ", limit=" + str2 + ", total=" + i + ", payments=" + list + ")";
    }

    public TransactionHistoryDataModel(String page, String limit, int i, List<TransactionHistoryPaymentDataModel> payments) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(limit, "limit");
        Intrinsics.checkNotNullParameter(payments, "payments");
        this.page = page;
        this.limit = limit;
        this.total = i;
        this.payments = payments;
    }

    public final String getPage() {
        return this.page;
    }

    public final String getLimit() {
        return this.limit;
    }

    public final int getTotal() {
        return this.total;
    }

    public final List<TransactionHistoryPaymentDataModel> getPayments() {
        return this.payments;
    }

    /* compiled from: TransactionHistoryDataModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0002\u0010\u0019J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0017HÆ\u0003J\t\u0010<\u001a\u00020\u0017HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003JÝ\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0017HÆ\u0001J\u0013\u0010E\u001a\u00020\u00172\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020HHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u0018\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010#R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010#R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001b¨\u0006J"}, d2 = {"Lcom/softlabs/network/model/response/transactionHistory/TransactionHistoryDataModel$TransactionHistoryPaymentDataModel;", "", "id", "", "accountId", "amount", "amountInBaseCurrency", "amountUsd", "balance", "currency", "direction", "method", "paymentIqMaskedAccount", "paymentIqPsp", "paymentIqTypeId", "paymentIqTypeName", "providerTransferId", "status", FirebaseAnalytics.Param.TERM, "time", "type", "userId", "isHideCancelWithdrawalButton", "", "isCancellable", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getAccountId", "()Ljava/lang/String;", "getAmount", "getAmountInBaseCurrency", "getAmountUsd", "getBalance", "getCurrency", "getDirection", "getId", "()Z", "getMethod", "getPaymentIqMaskedAccount", "getPaymentIqPsp", "getPaymentIqTypeId", "getPaymentIqTypeName", "getProviderTransferId", "getStatus", "getTerm", "getTime", "getType", "getUserId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class TransactionHistoryPaymentDataModel {
        @SerializedName("account_id")
        private final String accountId;
        private final String amount;
        private final String amountInBaseCurrency;
        @SerializedName("amount_usd")
        private final String amountUsd;
        private final String balance;
        private final String currency;
        private final String direction;
        private final String id;
        private final boolean isCancellable;
        private final boolean isHideCancelWithdrawalButton;
        private final String method;
        @SerializedName("paymentiqMaskedAccount")
        private final String paymentIqMaskedAccount;
        @SerializedName("paymentiqPsp")
        private final String paymentIqPsp;
        @SerializedName("paymentiqTypeId")
        private final String paymentIqTypeId;
        @SerializedName("paymentiqTypeName")
        private final String paymentIqTypeName;
        private final String providerTransferId;
        private final String status;
        private final String term;
        private final String time;
        private final String type;
        @SerializedName("user_id")
        private final String userId;

        public final String component1() {
            return this.id;
        }

        public final String component10() {
            return this.paymentIqMaskedAccount;
        }

        public final String component11() {
            return this.paymentIqPsp;
        }

        public final String component12() {
            return this.paymentIqTypeId;
        }

        public final String component13() {
            return this.paymentIqTypeName;
        }

        public final String component14() {
            return this.providerTransferId;
        }

        public final String component15() {
            return this.status;
        }

        public final String component16() {
            return this.term;
        }

        public final String component17() {
            return this.time;
        }

        public final String component18() {
            return this.type;
        }

        public final String component19() {
            return this.userId;
        }

        public final String component2() {
            return this.accountId;
        }

        public final boolean component20() {
            return this.isHideCancelWithdrawalButton;
        }

        public final boolean component21() {
            return this.isCancellable;
        }

        public final String component3() {
            return this.amount;
        }

        public final String component4() {
            return this.amountInBaseCurrency;
        }

        public final String component5() {
            return this.amountUsd;
        }

        public final String component6() {
            return this.balance;
        }

        public final String component7() {
            return this.currency;
        }

        public final String component8() {
            return this.direction;
        }

        public final String component9() {
            return this.method;
        }

        public final TransactionHistoryPaymentDataModel copy(String id, String accountId, String amount, String amountInBaseCurrency, String amountUsd, String str, String currency, String direction, String method, String paymentIqMaskedAccount, String paymentIqPsp, String paymentIqTypeId, String paymentIqTypeName, String providerTransferId, String status, String term, String time, String type, String userId, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(accountId, "accountId");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(amountInBaseCurrency, "amountInBaseCurrency");
            Intrinsics.checkNotNullParameter(amountUsd, "amountUsd");
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(direction, "direction");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(paymentIqMaskedAccount, "paymentIqMaskedAccount");
            Intrinsics.checkNotNullParameter(paymentIqPsp, "paymentIqPsp");
            Intrinsics.checkNotNullParameter(paymentIqTypeId, "paymentIqTypeId");
            Intrinsics.checkNotNullParameter(paymentIqTypeName, "paymentIqTypeName");
            Intrinsics.checkNotNullParameter(providerTransferId, "providerTransferId");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(term, "term");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(userId, "userId");
            return new TransactionHistoryPaymentDataModel(id, accountId, amount, amountInBaseCurrency, amountUsd, str, currency, direction, method, paymentIqMaskedAccount, paymentIqPsp, paymentIqTypeId, paymentIqTypeName, providerTransferId, status, term, time, type, userId, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TransactionHistoryPaymentDataModel) {
                TransactionHistoryPaymentDataModel transactionHistoryPaymentDataModel = (TransactionHistoryPaymentDataModel) obj;
                return Intrinsics.areEqual(this.id, transactionHistoryPaymentDataModel.id) && Intrinsics.areEqual(this.accountId, transactionHistoryPaymentDataModel.accountId) && Intrinsics.areEqual(this.amount, transactionHistoryPaymentDataModel.amount) && Intrinsics.areEqual(this.amountInBaseCurrency, transactionHistoryPaymentDataModel.amountInBaseCurrency) && Intrinsics.areEqual(this.amountUsd, transactionHistoryPaymentDataModel.amountUsd) && Intrinsics.areEqual(this.balance, transactionHistoryPaymentDataModel.balance) && Intrinsics.areEqual(this.currency, transactionHistoryPaymentDataModel.currency) && Intrinsics.areEqual(this.direction, transactionHistoryPaymentDataModel.direction) && Intrinsics.areEqual(this.method, transactionHistoryPaymentDataModel.method) && Intrinsics.areEqual(this.paymentIqMaskedAccount, transactionHistoryPaymentDataModel.paymentIqMaskedAccount) && Intrinsics.areEqual(this.paymentIqPsp, transactionHistoryPaymentDataModel.paymentIqPsp) && Intrinsics.areEqual(this.paymentIqTypeId, transactionHistoryPaymentDataModel.paymentIqTypeId) && Intrinsics.areEqual(this.paymentIqTypeName, transactionHistoryPaymentDataModel.paymentIqTypeName) && Intrinsics.areEqual(this.providerTransferId, transactionHistoryPaymentDataModel.providerTransferId) && Intrinsics.areEqual(this.status, transactionHistoryPaymentDataModel.status) && Intrinsics.areEqual(this.term, transactionHistoryPaymentDataModel.term) && Intrinsics.areEqual(this.time, transactionHistoryPaymentDataModel.time) && Intrinsics.areEqual(this.type, transactionHistoryPaymentDataModel.type) && Intrinsics.areEqual(this.userId, transactionHistoryPaymentDataModel.userId) && this.isHideCancelWithdrawalButton == transactionHistoryPaymentDataModel.isHideCancelWithdrawalButton && this.isCancellable == transactionHistoryPaymentDataModel.isCancellable;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = ((((((((this.id.hashCode() * 31) + this.accountId.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.amountInBaseCurrency.hashCode()) * 31) + this.amountUsd.hashCode()) * 31;
            String str = this.balance;
            int hashCode2 = (((((((((((((((((((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.currency.hashCode()) * 31) + this.direction.hashCode()) * 31) + this.method.hashCode()) * 31) + this.paymentIqMaskedAccount.hashCode()) * 31) + this.paymentIqPsp.hashCode()) * 31) + this.paymentIqTypeId.hashCode()) * 31) + this.paymentIqTypeName.hashCode()) * 31) + this.providerTransferId.hashCode()) * 31) + this.status.hashCode()) * 31) + this.term.hashCode()) * 31) + this.time.hashCode()) * 31) + this.type.hashCode()) * 31) + this.userId.hashCode()) * 31;
            boolean z = this.isHideCancelWithdrawalButton;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (hashCode2 + i) * 31;
            boolean z2 = this.isCancellable;
            return i2 + (z2 ? 1 : z2 ? 1 : 0);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.accountId;
            String str3 = this.amount;
            String str4 = this.amountInBaseCurrency;
            String str5 = this.amountUsd;
            String str6 = this.balance;
            String str7 = this.currency;
            String str8 = this.direction;
            String str9 = this.method;
            String str10 = this.paymentIqMaskedAccount;
            String str11 = this.paymentIqPsp;
            String str12 = this.paymentIqTypeId;
            String str13 = this.paymentIqTypeName;
            String str14 = this.providerTransferId;
            String str15 = this.status;
            String str16 = this.term;
            String str17 = this.time;
            String str18 = this.type;
            String str19 = this.userId;
            boolean z = this.isHideCancelWithdrawalButton;
            boolean z2 = this.isCancellable;
            return "TransactionHistoryPaymentDataModel(id=" + str + ", accountId=" + str2 + ", amount=" + str3 + ", amountInBaseCurrency=" + str4 + ", amountUsd=" + str5 + ", balance=" + str6 + ", currency=" + str7 + ", direction=" + str8 + ", method=" + str9 + ", paymentIqMaskedAccount=" + str10 + ", paymentIqPsp=" + str11 + ", paymentIqTypeId=" + str12 + ", paymentIqTypeName=" + str13 + ", providerTransferId=" + str14 + ", status=" + str15 + ", term=" + str16 + ", time=" + str17 + ", type=" + str18 + ", userId=" + str19 + ", isHideCancelWithdrawalButton=" + z + ", isCancellable=" + z2 + ")";
        }

        public TransactionHistoryPaymentDataModel(String id, String accountId, String amount, String amountInBaseCurrency, String amountUsd, String str, String currency, String direction, String method, String paymentIqMaskedAccount, String paymentIqPsp, String paymentIqTypeId, String paymentIqTypeName, String providerTransferId, String status, String term, String time, String type, String userId, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(accountId, "accountId");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(amountInBaseCurrency, "amountInBaseCurrency");
            Intrinsics.checkNotNullParameter(amountUsd, "amountUsd");
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(direction, "direction");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(paymentIqMaskedAccount, "paymentIqMaskedAccount");
            Intrinsics.checkNotNullParameter(paymentIqPsp, "paymentIqPsp");
            Intrinsics.checkNotNullParameter(paymentIqTypeId, "paymentIqTypeId");
            Intrinsics.checkNotNullParameter(paymentIqTypeName, "paymentIqTypeName");
            Intrinsics.checkNotNullParameter(providerTransferId, "providerTransferId");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(term, "term");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(userId, "userId");
            this.id = id;
            this.accountId = accountId;
            this.amount = amount;
            this.amountInBaseCurrency = amountInBaseCurrency;
            this.amountUsd = amountUsd;
            this.balance = str;
            this.currency = currency;
            this.direction = direction;
            this.method = method;
            this.paymentIqMaskedAccount = paymentIqMaskedAccount;
            this.paymentIqPsp = paymentIqPsp;
            this.paymentIqTypeId = paymentIqTypeId;
            this.paymentIqTypeName = paymentIqTypeName;
            this.providerTransferId = providerTransferId;
            this.status = status;
            this.term = term;
            this.time = time;
            this.type = type;
            this.userId = userId;
            this.isHideCancelWithdrawalButton = z;
            this.isCancellable = z2;
        }

        public final String getId() {
            return this.id;
        }

        public final String getAccountId() {
            return this.accountId;
        }

        public final String getAmount() {
            return this.amount;
        }

        public final String getAmountInBaseCurrency() {
            return this.amountInBaseCurrency;
        }

        public final String getAmountUsd() {
            return this.amountUsd;
        }

        public final String getBalance() {
            return this.balance;
        }

        public final String getCurrency() {
            return this.currency;
        }

        public final String getDirection() {
            return this.direction;
        }

        public final String getMethod() {
            return this.method;
        }

        public final String getPaymentIqMaskedAccount() {
            return this.paymentIqMaskedAccount;
        }

        public final String getPaymentIqPsp() {
            return this.paymentIqPsp;
        }

        public final String getPaymentIqTypeId() {
            return this.paymentIqTypeId;
        }

        public final String getPaymentIqTypeName() {
            return this.paymentIqTypeName;
        }

        public final String getProviderTransferId() {
            return this.providerTransferId;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getTerm() {
            return this.term;
        }

        public final String getTime() {
            return this.time;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUserId() {
            return this.userId;
        }

        public final boolean isHideCancelWithdrawalButton() {
            return this.isHideCancelWithdrawalButton;
        }

        public final boolean isCancellable() {
            return this.isCancellable;
        }
    }
}
