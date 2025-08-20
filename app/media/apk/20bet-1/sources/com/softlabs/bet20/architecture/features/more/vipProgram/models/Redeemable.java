package com.softlabs.bet20.architecture.features.more.vipProgram.models;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.Metadata;
/* compiled from: ComPointAccounts.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R6\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/models/Redeemable;", "", "()V", "amount", "", "getAmount", "()I", "rates", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "getRates", "()Ljava/util/HashMap;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Redeemable {
    public static final int $stable = 8;
    @SerializedName("amount")
    private final int amount;
    @SerializedName("rates")
    private final HashMap<String, Double> rates;

    public final int getAmount() {
        return this.amount;
    }

    public final HashMap<String, Double> getRates() {
        return this.rates;
    }
}
