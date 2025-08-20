package com.softlabs.network.model.response.userInfo;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CashInfo.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/softlabs/network/model/response/userInfo/CashInfo;", "", "accountId", "", "environment", "merchantId", "", "pgwMerchantId", "sessionId", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getAccountId", "()Ljava/lang/String;", "getEnvironment", "getMerchantId", "()J", "getPgwMerchantId", "getSessionId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CashInfo {
    @SerializedName("account_id")
    private final String accountId;
    private final String environment;
    @SerializedName("merchant_id")
    private final long merchantId;
    @SerializedName("pgw_merchant_id")
    private final String pgwMerchantId;
    @SerializedName("session_id")
    private final String sessionId;

    public static /* synthetic */ CashInfo copy$default(CashInfo cashInfo, String str, String str2, long j, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cashInfo.accountId;
        }
        if ((i & 2) != 0) {
            str2 = cashInfo.environment;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            j = cashInfo.merchantId;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            str3 = cashInfo.pgwMerchantId;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = cashInfo.sessionId;
        }
        return cashInfo.copy(str, str5, j2, str6, str4);
    }

    public final String component1() {
        return this.accountId;
    }

    public final String component2() {
        return this.environment;
    }

    public final long component3() {
        return this.merchantId;
    }

    public final String component4() {
        return this.pgwMerchantId;
    }

    public final String component5() {
        return this.sessionId;
    }

    public final CashInfo copy(String accountId, String environment, long j, String pgwMerchantId, String sessionId) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(pgwMerchantId, "pgwMerchantId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new CashInfo(accountId, environment, j, pgwMerchantId, sessionId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CashInfo) {
            CashInfo cashInfo = (CashInfo) obj;
            return Intrinsics.areEqual(this.accountId, cashInfo.accountId) && Intrinsics.areEqual(this.environment, cashInfo.environment) && this.merchantId == cashInfo.merchantId && Intrinsics.areEqual(this.pgwMerchantId, cashInfo.pgwMerchantId) && Intrinsics.areEqual(this.sessionId, cashInfo.sessionId);
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.accountId.hashCode() * 31) + this.environment.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.merchantId)) * 31) + this.pgwMerchantId.hashCode()) * 31) + this.sessionId.hashCode();
    }

    public String toString() {
        String str = this.accountId;
        String str2 = this.environment;
        long j = this.merchantId;
        String str3 = this.pgwMerchantId;
        String str4 = this.sessionId;
        return "CashInfo(accountId=" + str + ", environment=" + str2 + ", merchantId=" + j + ", pgwMerchantId=" + str3 + ", sessionId=" + str4 + ")";
    }

    public CashInfo(String accountId, String environment, long j, String pgwMerchantId, String sessionId) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(pgwMerchantId, "pgwMerchantId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.accountId = accountId;
        this.environment = environment;
        this.merchantId = j;
        this.pgwMerchantId = pgwMerchantId;
        this.sessionId = sessionId;
    }

    public final String getAccountId() {
        return this.accountId;
    }

    public final String getEnvironment() {
        return this.environment;
    }

    public final long getMerchantId() {
        return this.merchantId;
    }

    public final String getPgwMerchantId() {
        return this.pgwMerchantId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }
}
