package com.softlabs.bet20.model.auth;

import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.SentryThread;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Account.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001a\u00100\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\f\"\u0004\b2\u0010\u000e¨\u00063"}, d2 = {"Lcom/softlabs/bet20/model/auth/Account;", "", "()V", "amount", "", "getAmount", "()Ljava/lang/Float;", "setAmount", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "availableBonuses", "getAvailableBonuses", "()F", "setAvailableBonuses", "(F)V", "availableForWithdrawal", "getAvailableForWithdrawal", "setAvailableForWithdrawal", "casinoBonusCount", "", "getCasinoBonusCount", "()I", "setCasinoBonusCount", "(I)V", "casinoBonusSum", "getCasinoBonusSum", "setCasinoBonusSum", "currency", "", "getCurrency", "()Ljava/lang/String;", "setCurrency", "(Ljava/lang/String;)V", "id", "", "getId", "()J", "setId", "(J)V", SentryThread.JsonKeys.MAIN, "", "getMain", "()Z", "setMain", "(Z)V", "sportBonusCount", "getSportBonusCount", "setSportBonusCount", "sportsBonusSum", "getSportsBonusSum", "setSportsBonusSum", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Account {
    public static final int $stable = 8;
    private Float amount;
    @SerializedName("available_bonuses")
    private float availableBonuses;
    private float availableForWithdrawal;
    private int casinoBonusCount;
    private float casinoBonusSum;
    private String currency = "";
    private long id;
    @SerializedName("is_main")
    private boolean main;
    private int sportBonusCount;
    private float sportsBonusSum;

    public final long getId() {
        return this.id;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final void setCurrency(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currency = str;
    }

    public final Float getAmount() {
        return this.amount;
    }

    public final void setAmount(Float f) {
        this.amount = f;
    }

    public final boolean getMain() {
        return this.main;
    }

    public final void setMain(boolean z) {
        this.main = z;
    }

    public final float getAvailableBonuses() {
        return this.availableBonuses;
    }

    public final void setAvailableBonuses(float f) {
        this.availableBonuses = f;
    }

    public final float getCasinoBonusSum() {
        return this.casinoBonusSum;
    }

    public final void setCasinoBonusSum(float f) {
        this.casinoBonusSum = f;
    }

    public final float getSportsBonusSum() {
        return this.sportsBonusSum;
    }

    public final void setSportsBonusSum(float f) {
        this.sportsBonusSum = f;
    }

    public final int getCasinoBonusCount() {
        return this.casinoBonusCount;
    }

    public final void setCasinoBonusCount(int i) {
        this.casinoBonusCount = i;
    }

    public final int getSportBonusCount() {
        return this.sportBonusCount;
    }

    public final void setSportBonusCount(int i) {
        this.sportBonusCount = i;
    }

    public final float getAvailableForWithdrawal() {
        return this.availableForWithdrawal;
    }

    public final void setAvailableForWithdrawal(float f) {
        this.availableForWithdrawal = f;
    }
}
