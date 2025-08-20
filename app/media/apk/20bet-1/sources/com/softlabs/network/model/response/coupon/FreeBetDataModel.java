package com.softlabs.network.model.response.coupon;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import io.sentry.protocol.SentryThread;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FreeBetDataModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u00011BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0010HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003Jm\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\bHÖ\u0001J\t\u00100\u001a\u00020\rHÖ\u0001R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015¨\u00062"}, d2 = {"Lcom/softlabs/network/model/response/coupon/FreeBetDataModel;", "", "id", "", "userBonusId", "userForecastId", "accountId", "type", "", "stage", "issuedAmount", "", "createdAt", "", "expiresAt", "account", "Lcom/softlabs/network/model/response/coupon/FreeBetDataModel$Account;", "(JJJJIIFLjava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/coupon/FreeBetDataModel$Account;)V", "getAccount", "()Lcom/softlabs/network/model/response/coupon/FreeBetDataModel$Account;", "getAccountId", "()J", "getCreatedAt", "()Ljava/lang/String;", "getExpiresAt", "getId", "getIssuedAmount", "()F", "getStage", "()I", "getType", "getUserBonusId", "getUserForecastId", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "Account", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FreeBetDataModel {
    private final Account account;
    private final long accountId;
    private final String createdAt;
    private final String expiresAt;
    private final long id;
    private final float issuedAmount;
    private final int stage;
    private final int type;
    private final long userBonusId;
    private final long userForecastId;

    public final long component1() {
        return this.id;
    }

    public final Account component10() {
        return this.account;
    }

    public final long component2() {
        return this.userBonusId;
    }

    public final long component3() {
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

    public final FreeBetDataModel copy(long j, long j2, long j3, long j4, int i, int i2, float f, String createdAt, String expiresAt, Account account) {
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        Intrinsics.checkNotNullParameter(account, "account");
        return new FreeBetDataModel(j, j2, j3, j4, i, i2, f, createdAt, expiresAt, account);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FreeBetDataModel) {
            FreeBetDataModel freeBetDataModel = (FreeBetDataModel) obj;
            return this.id == freeBetDataModel.id && this.userBonusId == freeBetDataModel.userBonusId && this.userForecastId == freeBetDataModel.userForecastId && this.accountId == freeBetDataModel.accountId && this.type == freeBetDataModel.type && this.stage == freeBetDataModel.stage && Float.compare(this.issuedAmount, freeBetDataModel.issuedAmount) == 0 && Intrinsics.areEqual(this.createdAt, freeBetDataModel.createdAt) && Intrinsics.areEqual(this.expiresAt, freeBetDataModel.expiresAt) && Intrinsics.areEqual(this.account, freeBetDataModel.account);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.userBonusId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.userForecastId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.accountId)) * 31) + this.type) * 31) + this.stage) * 31) + Float.floatToIntBits(this.issuedAmount)) * 31) + this.createdAt.hashCode()) * 31) + this.expiresAt.hashCode()) * 31) + this.account.hashCode();
    }

    public String toString() {
        long j = this.id;
        long j2 = this.userBonusId;
        long j3 = this.userForecastId;
        long j4 = this.accountId;
        int i = this.type;
        int i2 = this.stage;
        float f = this.issuedAmount;
        String str = this.createdAt;
        String str2 = this.expiresAt;
        Account account = this.account;
        return "FreeBetDataModel(id=" + j + ", userBonusId=" + j2 + ", userForecastId=" + j3 + ", accountId=" + j4 + ", type=" + i + ", stage=" + i2 + ", issuedAmount=" + f + ", createdAt=" + str + ", expiresAt=" + str2 + ", account=" + account + ")";
    }

    public FreeBetDataModel(long j, long j2, long j3, long j4, int i, int i2, float f, String createdAt, String expiresAt, Account account) {
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        Intrinsics.checkNotNullParameter(account, "account");
        this.id = j;
        this.userBonusId = j2;
        this.userForecastId = j3;
        this.accountId = j4;
        this.type = i;
        this.stage = i2;
        this.issuedAmount = f;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.account = account;
    }

    public final long getId() {
        return this.id;
    }

    public final long getUserBonusId() {
        return this.userBonusId;
    }

    public final long getUserForecastId() {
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

    /* compiled from: FreeBetDataModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003Jc\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u000eHÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012¨\u0006-"}, d2 = {"Lcom/softlabs/network/model/response/coupon/FreeBetDataModel$Account;", "", "id", "", "currency", "", "amount", "", SentryThread.JsonKeys.MAIN, "", "availableBonuses", "casinoBonusSum", "sportsBonusSum", "casinoBonusCount", "", "sportBonusCount", "(JLjava/lang/String;FZFFFII)V", "getAmount", "()F", "getAvailableBonuses", "getCasinoBonusCount", "()I", "getCasinoBonusSum", "getCurrency", "()Ljava/lang/String;", "getId", "()J", "getMain", "()Z", "getSportBonusCount", "getSportsBonusSum", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Account {
        private final float amount;
        @SerializedName("available_bonuses")
        private final float availableBonuses;
        private final int casinoBonusCount;
        private final float casinoBonusSum;
        private final String currency;
        private final long id;
        @SerializedName("is_main")
        private final boolean main;
        private final int sportBonusCount;
        private final float sportsBonusSum;

        public final long component1() {
            return this.id;
        }

        public final String component2() {
            return this.currency;
        }

        public final float component3() {
            return this.amount;
        }

        public final boolean component4() {
            return this.main;
        }

        public final float component5() {
            return this.availableBonuses;
        }

        public final float component6() {
            return this.casinoBonusSum;
        }

        public final float component7() {
            return this.sportsBonusSum;
        }

        public final int component8() {
            return this.casinoBonusCount;
        }

        public final int component9() {
            return this.sportBonusCount;
        }

        public final Account copy(long j, String currency, float f, boolean z, float f2, float f3, float f4, int i, int i2) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new Account(j, currency, f, z, f2, f3, f4, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Account) {
                Account account = (Account) obj;
                return this.id == account.id && Intrinsics.areEqual(this.currency, account.currency) && Float.compare(this.amount, account.amount) == 0 && this.main == account.main && Float.compare(this.availableBonuses, account.availableBonuses) == 0 && Float.compare(this.casinoBonusSum, account.casinoBonusSum) == 0 && Float.compare(this.sportsBonusSum, account.sportsBonusSum) == 0 && this.casinoBonusCount == account.casinoBonusCount && this.sportBonusCount == account.sportBonusCount;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int m = ((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.currency.hashCode()) * 31) + Float.floatToIntBits(this.amount)) * 31;
            boolean z = this.main;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return ((((((((((m + i) * 31) + Float.floatToIntBits(this.availableBonuses)) * 31) + Float.floatToIntBits(this.casinoBonusSum)) * 31) + Float.floatToIntBits(this.sportsBonusSum)) * 31) + this.casinoBonusCount) * 31) + this.sportBonusCount;
        }

        public String toString() {
            long j = this.id;
            String str = this.currency;
            float f = this.amount;
            boolean z = this.main;
            float f2 = this.availableBonuses;
            float f3 = this.casinoBonusSum;
            float f4 = this.sportsBonusSum;
            int i = this.casinoBonusCount;
            int i2 = this.sportBonusCount;
            return "Account(id=" + j + ", currency=" + str + ", amount=" + f + ", main=" + z + ", availableBonuses=" + f2 + ", casinoBonusSum=" + f3 + ", sportsBonusSum=" + f4 + ", casinoBonusCount=" + i + ", sportBonusCount=" + i2 + ")";
        }

        public Account(long j, String currency, float f, boolean z, float f2, float f3, float f4, int i, int i2) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.id = j;
            this.currency = currency;
            this.amount = f;
            this.main = z;
            this.availableBonuses = f2;
            this.casinoBonusSum = f3;
            this.sportsBonusSum = f4;
            this.casinoBonusCount = i;
            this.sportBonusCount = i2;
        }

        public final long getId() {
            return this.id;
        }

        public final String getCurrency() {
            return this.currency;
        }

        public final float getAmount() {
            return this.amount;
        }

        public final boolean getMain() {
            return this.main;
        }

        public final float getAvailableBonuses() {
            return this.availableBonuses;
        }

        public final float getCasinoBonusSum() {
            return this.casinoBonusSum;
        }

        public final float getSportsBonusSum() {
            return this.sportsBonusSum;
        }

        public final int getCasinoBonusCount() {
            return this.casinoBonusCount;
        }

        public final int getSportBonusCount() {
            return this.sportBonusCount;
        }
    }
}
