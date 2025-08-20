package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BettorTournamentJoinErrorModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/model/BettorTournamentJoinErrorModel;", "", "status", "", "code", "", "message", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMessage", "()Ljava/lang/String;", "getStatus", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/model/BettorTournamentJoinErrorModel;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BettorTournamentJoinErrorModel {
    public static final int $stable = 0;
    private final Integer code;
    private final String message;
    private final String status;

    public static /* synthetic */ BettorTournamentJoinErrorModel copy$default(BettorTournamentJoinErrorModel bettorTournamentJoinErrorModel, String str, Integer num, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bettorTournamentJoinErrorModel.status;
        }
        if ((i & 2) != 0) {
            num = bettorTournamentJoinErrorModel.code;
        }
        if ((i & 4) != 0) {
            str2 = bettorTournamentJoinErrorModel.message;
        }
        return bettorTournamentJoinErrorModel.copy(str, num, str2);
    }

    public final String component1() {
        return this.status;
    }

    public final Integer component2() {
        return this.code;
    }

    public final String component3() {
        return this.message;
    }

    public final BettorTournamentJoinErrorModel copy(String str, Integer num, String str2) {
        return new BettorTournamentJoinErrorModel(str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BettorTournamentJoinErrorModel) {
            BettorTournamentJoinErrorModel bettorTournamentJoinErrorModel = (BettorTournamentJoinErrorModel) obj;
            return Intrinsics.areEqual(this.status, bettorTournamentJoinErrorModel.status) && Intrinsics.areEqual(this.code, bettorTournamentJoinErrorModel.code) && Intrinsics.areEqual(this.message, bettorTournamentJoinErrorModel.message);
        }
        return false;
    }

    public int hashCode() {
        String str = this.status;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.code;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.message;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.status;
        Integer num = this.code;
        String str2 = this.message;
        return "BettorTournamentJoinErrorModel(status=" + str + ", code=" + num + ", message=" + str2 + ")";
    }

    public BettorTournamentJoinErrorModel(String str, Integer num, String str2) {
        this.status = str;
        this.code = num;
        this.message = str2;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }
}
