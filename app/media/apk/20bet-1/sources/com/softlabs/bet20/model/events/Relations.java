package com.softlabs.bet20.model.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.network.model.response.AttributesPayload;
import com.softlabs.network.model.response.events.Competitor;
import com.softlabs.network.model.response.events.Player;
import com.softlabs.network.model.response.market.Market;
import com.softlabs.network.model.response.preMatch.League;
import com.softlabs.network.model.response.preMatch.SportCategory;
import com.softlabs.network.model.response.sport_status.SportStatus;
import com.softlabs.network.model.response.videoIntegration.Broadcast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Relations.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\t\u00101\u001a\u000202HÖ\u0001J\u0019\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000202HÖ\u0001R:\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012RT\u0010\u001b\u001a8\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0018\u00010\u0004j \u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000bR$\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R:\u0010%\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\t\"\u0004\b(\u0010\u000bR$\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010\u0012R&\u0010-\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u0010\u0012¨\u00068"}, d2 = {"Lcom/softlabs/bet20/model/events/Relations;", "Landroid/os/Parcelable;", "()V", "attributes", "Ljava/util/HashMap;", "", "Lcom/softlabs/network/model/response/AttributesPayload;", "Lkotlin/collections/HashMap;", "getAttributes", "()Ljava/util/HashMap;", "setAttributes", "(Ljava/util/HashMap;)V", "broadcasts", "", "Lcom/softlabs/network/model/response/videoIntegration/Broadcast;", "getBroadcasts", "()Ljava/util/List;", "setBroadcasts", "(Ljava/util/List;)V", "competitors", "Lcom/softlabs/network/model/response/events/Competitor;", "getCompetitors", "setCompetitors", "leagues", "Lcom/softlabs/network/model/response/preMatch/League;", "getLeagues", "setLeagues", FullLeagueRepositoryKt.RELATION_ODDS, "Ljava/util/ArrayList;", "Lcom/softlabs/network/model/response/market/Market;", "Lkotlin/collections/ArrayList;", "getOdds", "setOdds", "players", "Lcom/softlabs/network/model/response/events/Player;", "getPlayers", "setPlayers", "result", "Lcom/softlabs/network/model/response/sport_status/SportStatus;", "getResult", "setResult", "sportCategories", "Lcom/softlabs/network/model/response/preMatch/SportCategory;", "getSportCategories", "setSportCategories", "withMarketsCount", "Lcom/softlabs/bet20/model/events/MarketsCount;", "getWithMarketsCount", "setWithMarketsCount", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Relations implements Parcelable {
    @SerializedName("broadcasts")
    private List<Broadcast> broadcasts;
    @SerializedName("withMarketsCount")
    private List<MarketsCount> withMarketsCount;
    public static final Parcelable.Creator<Relations> CREATOR = new Creator();
    public static final int $stable = 8;
    @SerializedName("league")
    private List<League> leagues = CollectionsKt.emptyList();
    @SerializedName(FullLeagueRepositoryKt.RELATION_ODDS)
    private HashMap<Long, ArrayList<Market>> odds = new HashMap<>();
    @SerializedName("result")
    private HashMap<Long, SportStatus> result = new HashMap<>();
    @SerializedName("competitors")
    private List<Competitor> competitors = CollectionsKt.emptyList();
    @SerializedName("players")
    private List<Player> players = CollectionsKt.emptyList();
    @SerializedName("sportCategories")
    private List<SportCategory> sportCategories = CollectionsKt.emptyList();
    @SerializedName("attributes")
    private HashMap<Long, AttributesPayload> attributes = new HashMap<>();

    /* compiled from: Relations.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Creator implements Parcelable.Creator<Relations> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Relations createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new Relations();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Relations[] newArray(int i) {
            return new Relations[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(1);
    }

    public final List<League> getLeagues() {
        return this.leagues;
    }

    public final void setLeagues(List<League> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.leagues = list;
    }

    public final HashMap<Long, ArrayList<Market>> getOdds() {
        return this.odds;
    }

    public final void setOdds(HashMap<Long, ArrayList<Market>> hashMap) {
        this.odds = hashMap;
    }

    public final HashMap<Long, SportStatus> getResult() {
        return this.result;
    }

    public final void setResult(HashMap<Long, SportStatus> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.result = hashMap;
    }

    public final List<Competitor> getCompetitors() {
        return this.competitors;
    }

    public final void setCompetitors(List<Competitor> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.competitors = list;
    }

    public final List<Player> getPlayers() {
        return this.players;
    }

    public final void setPlayers(List<Player> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.players = list;
    }

    public final List<SportCategory> getSportCategories() {
        return this.sportCategories;
    }

    public final void setSportCategories(List<SportCategory> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sportCategories = list;
    }

    public final List<MarketsCount> getWithMarketsCount() {
        return this.withMarketsCount;
    }

    public final void setWithMarketsCount(List<MarketsCount> list) {
        this.withMarketsCount = list;
    }

    public final HashMap<Long, AttributesPayload> getAttributes() {
        return this.attributes;
    }

    public final void setAttributes(HashMap<Long, AttributesPayload> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.attributes = hashMap;
    }

    public final List<Broadcast> getBroadcasts() {
        return this.broadcasts;
    }

    public final void setBroadcasts(List<Broadcast> list) {
        this.broadcasts = list;
    }
}
