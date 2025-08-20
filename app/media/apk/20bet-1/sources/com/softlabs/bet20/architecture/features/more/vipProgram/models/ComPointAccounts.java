package com.softlabs.bet20.architecture.features.more.vipProgram.models;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.model.auth.Account;
import java.util.List;
import kotlin.Metadata;
/* compiled from: ComPointAccounts.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/models/ComPointAccounts;", "", "()V", "account", "", "Lcom/softlabs/bet20/model/auth/Account;", "getAccount", "()Ljava/util/List;", "casino", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/models/Casino;", "getCasino", "()Lcom/softlabs/bet20/architecture/features/more/vipProgram/models/Casino;", "comPointSportResetAt", "", "getComPointSportResetAt", "()Ljava/lang/String;", "isVipForbidden", "", "()Z", "sport", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/models/Sport;", "getSport", "()Lcom/softlabs/bet20/architecture/features/more/vipProgram/models/Sport;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComPointAccounts {
    public static final int $stable = 8;
    private final List<Account> account;
    @SerializedName("casino")
    private final Casino casino;
    @SerializedName("compPointSportResetAt")
    private final String comPointSportResetAt = "";
    @SerializedName("is_vip_forbidden")
    private final boolean isVipForbidden;
    @SerializedName("sport")
    private final Sport sport;

    public final Sport getSport() {
        return this.sport;
    }

    public final Casino getCasino() {
        return this.casino;
    }

    public final String getComPointSportResetAt() {
        return this.comPointSportResetAt;
    }

    public final boolean isVipForbidden() {
        return this.isVipForbidden;
    }

    public final List<Account> getAccount() {
        return this.account;
    }
}
