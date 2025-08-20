package com.softlabs.bet20.architecture.features.userInfo.data.model;

import kotlin.Metadata;
/* compiled from: WithdrawalErrorModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/data/model/WithdrawalErrorModel;", "", "status", "", "code", "", "data", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/DataModel;", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/softlabs/bet20/architecture/features/userInfo/data/model/DataModel;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getData", "()Lcom/softlabs/bet20/architecture/features/userInfo/data/model/DataModel;", "getStatus", "()Ljava/lang/String;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class WithdrawalErrorModel {
    public static final int $stable = 0;
    private final Integer code;
    private final DataModel data;
    private final String status;

    public WithdrawalErrorModel(String str, Integer num, DataModel dataModel) {
        this.status = str;
        this.code = num;
        this.data = dataModel;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final DataModel getData() {
        return this.data;
    }
}
