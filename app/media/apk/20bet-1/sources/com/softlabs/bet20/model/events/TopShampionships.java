package com.softlabs.bet20.model.events;

import com.google.gson.annotations.SerializedName;
import com.softlabs.network.model.response.preMatch.League;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TopShampionships.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/model/events/TopShampionships;", "", "()V", "leagues", "", "Lcom/softlabs/network/model/response/preMatch/League;", "getLeagues", "()Ljava/util/List;", "setLeagues", "(Ljava/util/List;)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TopShampionships {
    public static final int $stable = 8;
    @SerializedName("leagues")
    private List<League> leagues = new ArrayList();

    public final List<League> getLeagues() {
        return this.leagues;
    }

    public final void setLeagues(List<League> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.leagues = list;
    }
}
