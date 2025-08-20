package com.softlabs.network.model.response.coupon;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.userInfo.Account;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FreeBetDomainModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003Jx\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\bHÖ\u0001J\t\u00103\u001a\u00020\rHÖ\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\"\u0010 ¨\u00064"}, d2 = {"Lcom/softlabs/network/model/response/coupon/FreeBetDomainModel;", "", "id", "", "userBonusId", "userForecastId", "accountId", "type", "", "stage", "issuedAmount", "", "createdAt", "", "expiresAt", "account", "Lcom/softlabs/network/model/response/userInfo/Account;", "(JLjava/lang/Long;Ljava/lang/Long;JIIFLjava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/userInfo/Account;)V", "getAccount", "()Lcom/softlabs/network/model/response/userInfo/Account;", "getAccountId", "()J", "getCreatedAt", "()Ljava/lang/String;", "getExpiresAt", "getId", "getIssuedAmount", "()F", "getStage", "()I", "getType", "getUserBonusId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUserForecastId", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/Long;Ljava/lang/Long;JIIFLjava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/userInfo/Account;)Lcom/softlabs/network/model/response/coupon/FreeBetDomainModel;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FreeBetDomainModel {
    private final Account account;
    private final long accountId;
    private final String createdAt;
    private final String expiresAt;
    private final long id;
    private final float issuedAmount;
    private final int stage;
    private final int type;
    private final Long userBonusId;
    private final Long userForecastId;

    public FreeBetDomainModel() {
        this(0L, null, null, 0L, 0, 0, 0.0f, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public final long component1() {
        return this.id;
    }

    public final Account component10() {
        return this.account;
    }

    public final Long component2() {
        return this.userBonusId;
    }

    public final Long component3() {
        return this.userForecastId;
    }

    public final long component4() {
        return this.accountId;
    }

    public final int component5() {
        return this.type;
    }

    public final int component6() {
        return this.stage;
    }

    public final float component7() {
        return this.issuedAmount;
    }

    public final String component8() {
        return this.createdAt;
    }

    public final String component9() {
        return this.expiresAt;
    }

    public final FreeBetDomainModel copy(long j, Long l, Long l2, long j2, int i, int i2, float f, String createdAt, String expiresAt, Account account) {
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        return new FreeBetDomainModel(j, l, l2, j2, i, i2, f, createdAt, expiresAt, account);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FreeBetDomainModel) {
            FreeBetDomainModel freeBetDomainModel = (FreeBetDomainModel) obj;
            return this.id == freeBetDomainModel.id && Intrinsics.areEqual(this.userBonusId, freeBetDomainModel.userBonusId) && Intrinsics.areEqual(this.userForecastId, freeBetDomainModel.userForecastId) && this.accountId == freeBetDomainModel.accountId && this.type == freeBetDomainModel.type && this.stage == freeBetDomainModel.stage && Float.compare(this.issuedAmount, freeBetDomainModel.issuedAmount) == 0 && Intrinsics.areEqual(this.createdAt, freeBetDomainModel.createdAt) && Intrinsics.areEqual(this.expiresAt, freeBetDomainModel.expiresAt) && Intrinsics.areEqual(this.account, freeBetDomainModel.account);
        }
        return false;
    }

    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31;
        Long l = this.userBonusId;
        int hashCode = (m + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.userForecastId;
        int hashCode2 = (((((((((((((hashCode + (l2 == null ? 0 : l2.hashCode())) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.accountId)) * 31) + this.type) * 31) + this.stage) * 31) + Float.floatToIntBits(this.issuedAmount)) * 31) + this.createdAt.hashCode()) * 31) + this.expiresAt.hashCode()) * 31;
        Account account = this.account;
        return hashCode2 + (account != null ? account.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        Long l = this.userBonusId;
        Long l2 = this.userForecastId;
        long j2 = this.accountId;
        int i = this.type;
        int i2 = this.stage;
        float f = this.issuedAmount;
        String str = this.createdAt;
        String str2 = this.expiresAt;
        Account account = this.account;
        return "FreeBetDomainModel(id=" + j + ", userBonusId=" + l + ", userForecastId=" + l2 + ", accountId=" + j2 + ", type=" + i + ", stage=" + i2 + ", issuedAmount=" + f + ", createdAt=" + str + ", expiresAt=" + str2 + ", account=" + account + ")";
    }

    public FreeBetDomainModel(long j, Long l, Long l2, long j2, int i, int i2, float f, String createdAt, String expiresAt, Account account) {
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        this.id = j;
        this.userBonusId = l;
        this.userForecastId = l2;
        this.accountId = j2;
        this.type = i;
        this.stage = i2;
        this.issuedAmount = f;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.account = account;
    }

    public /* synthetic */ FreeBetDomainModel(long j, Long l, Long l2, long j2, int i, int i2, float f, String str, String str2, Account account, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? null : l, (i3 & 4) != 0 ? null : l2, (i3 & 8) == 0 ? j2 : 0L, (i3 & 16) != 0 ? 0 : i, (i3 & 32) == 0 ? i2 : 0, (i3 & 64) != 0 ? 0.0f : f, (i3 & 128) != 0 ? "" : str, (i3 & 256) == 0 ? str2 : "", (i3 & 512) == 0 ? account : null);
    }

    public final long getId() {
        return this.id;
    }

    public final Long getUserBonusId() {
        return this.userBonusId;
    }

    public final Long getUserForecastId() {
        return this.userForecastId;
    }

    public final long getAccountId() {
        return this.accountId;
    }

    public final int getType() {
        return this.type;
    }

    public final int getStage() {
        return this.stage;
    }

    public final float getIssuedAmount() {
        return this.issuedAmount;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getExpiresAt() {
        return this.expiresAt;
    }

    public final Account getAccount() {
        return this.account;
    }
}
