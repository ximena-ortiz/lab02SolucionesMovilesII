package com.softlabs.bet20.architecture.features.transactionHistory.domain;

import com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
/* compiled from: CombineTransactionLists.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¨\u0006\u0004"}, d2 = {"combineTransactionLists", "Lcom/softlabs/network/model/response/transactionHistory/TransactionHistoryDataModel;", "newModel", "oldModel", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CombineTransactionListsKt {
    public static final TransactionHistoryDataModel combineTransactionLists(TransactionHistoryDataModel transactionHistoryDataModel, TransactionHistoryDataModel transactionHistoryDataModel2) {
        List<TransactionHistoryDataModel.TransactionHistoryPaymentDataModel> emptyList;
        List<TransactionHistoryDataModel.TransactionHistoryPaymentDataModel> emptyList2;
        if (transactionHistoryDataModel2 == null || (emptyList = transactionHistoryDataModel2.getPayments()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        if (transactionHistoryDataModel == null || (emptyList2 = transactionHistoryDataModel.getPayments()) == null) {
            emptyList2 = CollectionsKt.emptyList();
        }
        List plus = CollectionsKt.plus((Collection) emptyList, (Iterable) emptyList2);
        if (transactionHistoryDataModel != null) {
            return TransactionHistoryDataModel.copy$default(transactionHistoryDataModel, null, null, 0, plus, 7, null);
        }
        return null;
    }
}
