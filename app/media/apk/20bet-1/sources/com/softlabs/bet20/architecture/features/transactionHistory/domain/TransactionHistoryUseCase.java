package com.softlabs.bet20.architecture.features.transactionHistory.domain;

import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.transactionHistory.data.TransactionHistoryRepository;
import com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TransactionHistoryUseCase.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJ+\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\n2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0011H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryUseCase;", "", "transactionHistoryRepository", "Lcom/softlabs/bet20/architecture/features/transactionHistory/data/TransactionHistoryRepository;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "(Lcom/softlabs/bet20/architecture/features/transactionHistory/data/TransactionHistoryRepository;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;)V", "previousTransactions", "Lcom/softlabs/network/model/response/transactionHistory/TransactionHistoryDataModel;", "cancelTransaction", "", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionHistory", "page", "type", "", "(ILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionHistoryUseCase {
    public static final int $stable = 8;
    private final AppLanguageManager appLanguageManager;
    private TransactionHistoryDataModel previousTransactions;
    private final TransactionHistoryRepository transactionHistoryRepository;

    public TransactionHistoryUseCase(TransactionHistoryRepository transactionHistoryRepository, AppLanguageManager appLanguageManager) {
        Intrinsics.checkNotNullParameter(transactionHistoryRepository, "transactionHistoryRepository");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        this.transactionHistoryRepository = transactionHistoryRepository;
        this.appLanguageManager = appLanguageManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getTransactionHistory(int r10, java.util.List<java.lang.String> r11, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase$getTransactionHistory$1
            if (r0 == 0) goto L14
            r0 = r12
            com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase$getTransactionHistory$1 r0 = (com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase$getTransactionHistory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase$getTransactionHistory$1 r0 = new com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase$getTransactionHistory$1
            r0.<init>(r9, r12)
        L19:
            r7 = r0
            java.lang.Object r12 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r8 = 1
            if (r1 == 0) goto L39
            if (r1 != r8) goto L31
            int r10 = r7.I$0
            java.lang.Object r11 = r7.L$0
            com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase r11 = (com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L82
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            kotlin.ResultKt.throwOnFailure(r12)
            java.util.Calendar r12 = java.util.Calendar.getInstance()
            com.softlabs.bet20.architecture.core.view.utils.DateUtil$Companion r1 = com.softlabs.bet20.architecture.core.view.utils.DateUtil.Companion
            java.util.Date r2 = r12.getTime()
            java.lang.String r3 = "getTime(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager r4 = r9.appLanguageManager
            com.softlabs.core.data.models.ApplicationLanguageData r4 = r4.getDefaultAppLanguage()
            java.lang.String r4 = r1.dateToString(r2, r4)
            r1 = 5
            r2 = -90
            r12.add(r1, r2)
            com.softlabs.bet20.architecture.core.view.utils.DateUtil$Companion r1 = com.softlabs.bet20.architecture.core.view.utils.DateUtil.Companion
            java.util.Date r12 = r12.getTime()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r3)
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager r2 = r9.appLanguageManager
            com.softlabs.core.data.models.ApplicationLanguageData r2 = r2.getDefaultAppLanguage()
            java.lang.String r3 = r1.dateToString(r12, r2)
            r5 = 10
            com.softlabs.bet20.architecture.features.transactionHistory.data.TransactionHistoryRepository r1 = r9.transactionHistoryRepository
            r7.L$0 = r9
            r7.I$0 = r10
            r7.label = r8
            r2 = r10
            r6 = r11
            java.lang.Object r12 = r1.getTransactionHistory(r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L81
            return r0
        L81:
            r11 = r9
        L82:
            com.softlabs.network.retrofit.ApiResult r12 = (com.softlabs.network.retrofit.ApiResult) r12
            boolean r0 = r12 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r0 == 0) goto Lb0
            com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel r0 = r11.previousTransactions
            if (r0 == 0) goto L9f
            if (r10 == r8) goto L9f
            com.softlabs.network.retrofit.ApiResult$Success r12 = (com.softlabs.network.retrofit.ApiResult.Success) r12
            java.lang.Object r10 = r12.getValue()
            com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel r10 = (com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel) r10
            com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel r12 = r11.previousTransactions
            com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel r10 = com.softlabs.bet20.architecture.features.transactionHistory.domain.CombineTransactionListsKt.combineTransactionLists(r10, r12)
            r11.previousTransactions = r10
            goto Laf
        L9f:
            com.softlabs.network.retrofit.ApiResult$Success r12 = (com.softlabs.network.retrofit.ApiResult.Success) r12
            java.lang.Object r10 = r12.getValue()
            com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel r10 = (com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel) r10
            r11.previousTransactions = r10
            java.lang.Object r10 = r12.getValue()
            com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel r10 = (com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel) r10
        Laf:
            return r10
        Lb0:
            boolean r10 = r12 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r10 == 0) goto Lc9
            com.softlabs.network.retrofit.ApiResult$Error r12 = (com.softlabs.network.retrofit.ApiResult.Error) r12
            com.softlabs.network.retrofit.ApiResult$Error$Type r10 = r12.getType()
            com.softlabs.network.retrofit.ApiResult$Error$Type r11 = com.softlabs.network.retrofit.ApiResult.Error.Type.CANCELLED
            if (r10 != r11) goto Lbf
            goto Lc9
        Lbf:
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = r12.getMessage()
            r10.<init>(r11)
            throw r10
        Lc9:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase.getTransactionHistory(int, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object cancelTransaction(String str, Continuation<? super Integer> continuation) {
        return this.transactionHistoryRepository.cancelTransaction(str, continuation);
    }
}
