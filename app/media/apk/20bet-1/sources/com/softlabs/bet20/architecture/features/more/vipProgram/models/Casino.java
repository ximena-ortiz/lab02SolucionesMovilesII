package com.softlabs.bet20.architecture.features.more.vipProgram.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
/* compiled from: ComPointAccounts.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/models/Casino;", "", "()V", "redeemable", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/models/Redeemable;", "getRedeemable", "()Lcom/softlabs/bet20/architecture/features/more/vipProgram/models/Redeemable;", "status", "", "getStatus", "()I", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Casino {
    public static final int $stable = 8;
    @SerializedName("redeemable")
    private final Redeemable redeemable;
    @SerializedName("status")
    private final int status;

    public final int getStatus() {
        return this.status;
    }

    public final Redeemable getRedeemable() {
        return this.redeemable;
    }
}
