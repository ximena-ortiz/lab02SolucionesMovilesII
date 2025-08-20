package com.softlabs.socket.domain.model.payload;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CashOutPayload.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J<\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/softlabs/socket/domain/model/payload/CashOutPayload;", "", MyBetsFragment.ARG_BET_ID, "", "amount", "", "errorCode", "", "errorMessage", "", "(JLjava/lang/Float;Ljava/lang/Integer;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBetId", "()J", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(JLjava/lang/Float;Ljava/lang/Integer;Ljava/lang/String;)Lcom/softlabs/socket/domain/model/payload/CashOutPayload;", "equals", "", "other", "hashCode", "toString", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CashOutPayload {
    @SerializedName("amount")
    private final Float amount;
    @SerializedName(MyBetsFragment.ARG_BET_ID)
    private final long betId;
    @SerializedName("errorCode")
    private final Integer errorCode;
    @SerializedName("errorMessage")
    private final String errorMessage;

    public static /* synthetic */ CashOutPayload copy$default(CashOutPayload cashOutPayload, long j, Float f, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = cashOutPayload.betId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            f = cashOutPayload.amount;
        }
        Float f2 = f;
        if ((i & 4) != 0) {
            num = cashOutPayload.errorCode;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            str = cashOutPayload.errorMessage;
        }
        return cashOutPayload.copy(j2, f2, num2, str);
    }

    public final long component1() {
        return this.betId;
    }

    public final Float component2() {
        return this.amount;
    }

    public final Integer component3() {
        return this.errorCode;
    }

    public final String component4() {
        return this.errorMessage;
    }

    public final CashOutPayload copy(long j, Float f, Integer num, String str) {
        return new CashOutPayload(j, f, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CashOutPayload) {
            CashOutPayload cashOutPayload = (CashOutPayload) obj;
            return this.betId == cashOutPayload.betId && Intrinsics.areEqual((Object) this.amount, (Object) cashOutPayload.amount) && Intrinsics.areEqual(this.errorCode, cashOutPayload.errorCode) && Intrinsics.areEqual(this.errorMessage, cashOutPayload.errorMessage);
        }
        return false;
    }

    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.betId) * 31;
        Float f = this.amount;
        int hashCode = (m + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.errorCode;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.errorMessage;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        long j = this.betId;
        Float f = this.amount;
        Integer num = this.errorCode;
        String str = this.errorMessage;
        return "CashOutPayload(betId=" + j + ", amount=" + f + ", errorCode=" + num + ", errorMessage=" + str + ")";
    }

    public CashOutPayload(long j, Float f, Integer num, String str) {
        this.betId = j;
        this.amount = f;
        this.errorCode = num;
        this.errorMessage = str;
    }

    public /* synthetic */ CashOutPayload(long j, Float f, Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, f, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str);
    }

    public final long getBetId() {
        return this.betId;
    }

    public final Float getAmount() {
        return this.amount;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }
}
