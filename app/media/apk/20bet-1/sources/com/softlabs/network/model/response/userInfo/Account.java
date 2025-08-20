package com.softlabs.network.model.response.userInfo;

import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.SentryThread;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Account.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J`\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u000bHÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u0006-"}, d2 = {"Lcom/softlabs/network/model/response/userInfo/Account;", "", SentryThread.JsonKeys.MAIN, "", "currency", "", "amount", "", "casinoBonusSum", "sportsBonusSum", "casinoBonusCount", "", "sportBonusCount", "availableForWithdrawal", "(ZLjava/lang/String;Ljava/lang/Float;FFIIF)V", "getAmount", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getAvailableForWithdrawal", "()F", "getCasinoBonusCount", "()I", "getCasinoBonusSum", "getCurrency", "()Ljava/lang/String;", "getMain", "()Z", "setMain", "(Z)V", "getSportBonusCount", "getSportsBonusSum", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ZLjava/lang/String;Ljava/lang/Float;FFIIF)Lcom/softlabs/network/model/response/userInfo/Account;", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Account {
    private final Float amount;
    private final float availableForWithdrawal;
    private final int casinoBonusCount;
    private final float casinoBonusSum;
    private final String currency;
    @SerializedName("is_main")
    private boolean main;
    private final int sportBonusCount;
    private final float sportsBonusSum;

    public Account() {
        this(false, null, null, 0.0f, 0.0f, 0, 0, 0.0f, 255, null);
    }

    public final boolean component1() {
        return this.main;
    }

    public final String component2() {
        return this.currency;
    }

    public final Float component3() {
        return this.amount;
    }

    public final float component4() {
        return this.casinoBonusSum;
    }

    public final float component5() {
        return this.sportsBonusSum;
    }

    public final int component6() {
        return this.casinoBonusCount;
    }

    public final int component7() {
        return this.sportBonusCount;
    }

    public final float component8() {
        return this.availableForWithdrawal;
    }

    public final Account copy(boolean z, String currency, Float f, float f2, float f3, int i, int i2, float f4) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new Account(z, currency, f, f2, f3, i, i2, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Account) {
            Account account = (Account) obj;
            return this.main == account.main && Intrinsics.areEqual(this.currency, account.currency) && Intrinsics.areEqual((Object) this.amount, (Object) account.amount) && Float.compare(this.casinoBonusSum, account.casinoBonusSum) == 0 && Float.compare(this.sportsBonusSum, account.sportsBonusSum) == 0 && this.casinoBonusCount == account.casinoBonusCount && this.sportBonusCount == account.sportBonusCount && Float.compare(this.availableForWithdrawal, account.availableForWithdrawal) == 0;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    public int hashCode() {
        boolean z = this.main;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int hashCode = ((r0 * 31) + this.currency.hashCode()) * 31;
        Float f = this.amount;
        return ((((((((((hashCode + (f == null ? 0 : f.hashCode())) * 31) + Float.floatToIntBits(this.casinoBonusSum)) * 31) + Float.floatToIntBits(this.sportsBonusSum)) * 31) + this.casinoBonusCount) * 31) + this.sportBonusCount) * 31) + Float.floatToIntBits(this.availableForWithdrawal);
    }

    public String toString() {
        boolean z = this.main;
        String str = this.currency;
        Float f = this.amount;
        float f2 = this.casinoBonusSum;
        float f3 = this.sportsBonusSum;
        int i = this.casinoBonusCount;
        int i2 = this.sportBonusCount;
        float f4 = this.availableForWithdrawal;
        return "Account(main=" + z + ", currency=" + str + ", amount=" + f + ", casinoBonusSum=" + f2 + ", sportsBonusSum=" + f3 + ", casinoBonusCount=" + i + ", sportBonusCount=" + i2 + ", availableForWithdrawal=" + f4 + ")";
    }

    public Account(boolean z, String currency, Float f, float f2, float f3, int i, int i2, float f4) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.main = z;
        this.currency = currency;
        this.amount = f;
        this.casinoBonusSum = f2;
        this.sportsBonusSum = f3;
        this.casinoBonusCount = i;
        this.sportBonusCount = i2;
        this.availableForWithdrawal = f4;
    }

    public /* synthetic */ Account(boolean z, String str, Float f, float f2, float f3, int i, int i2, float f4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? null : f, (i3 & 8) != 0 ? 0.0f : f2, (i3 & 16) != 0 ? 0.0f : f3, (i3 & 32) != 0 ? 0 : i, (i3 & 64) == 0 ? i2 : 0, (i3 & 128) == 0 ? f4 : 0.0f);
    }

    public final boolean getMain() {
        return this.main;
    }

    public final void setMain(boolean z) {
        this.main = z;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final Float getAmount() {
        return this.amount;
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

    public final float getAvailableForWithdrawal() {
        return this.availableForWithdrawal;
    }
}
