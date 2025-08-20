package com.softlabs.network.model.response.casino;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.DebugMeta;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoGamesResponse.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012&\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u0001`\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J)\u0010\u001a\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u0001`\rHÆ\u0003JW\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2(\b\u0002\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u0001`\rHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R1\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u0001`\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/softlabs/network/model/response/casino/CasinoGamesResponse;", "", "pagination", "Lcom/softlabs/network/model/response/casino/CasinoPagination;", "games", "", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "gameSuspended", "", DebugMeta.JsonKeys.IMAGES, "Ljava/util/HashMap;", "", "Lcom/softlabs/network/model/response/casino/CasinoGameImages;", "Lkotlin/collections/HashMap;", "(Lcom/softlabs/network/model/response/casino/CasinoPagination;Ljava/util/List;ZLjava/util/HashMap;)V", "getGameSuspended", "()Z", "getGames", "()Ljava/util/List;", "getImages", "()Ljava/util/HashMap;", "getPagination", "()Lcom/softlabs/network/model/response/casino/CasinoPagination;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CasinoGamesResponse {
    private final boolean gameSuspended;
    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private final List<CasinoGame> games;
    private final HashMap<String, CasinoGameImages> images;
    private final CasinoPagination pagination;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CasinoGamesResponse copy$default(CasinoGamesResponse casinoGamesResponse, CasinoPagination casinoPagination, List list, boolean z, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            casinoPagination = casinoGamesResponse.pagination;
        }
        if ((i & 2) != 0) {
            list = casinoGamesResponse.games;
        }
        if ((i & 4) != 0) {
            z = casinoGamesResponse.gameSuspended;
        }
        if ((i & 8) != 0) {
            hashMap = casinoGamesResponse.images;
        }
        return casinoGamesResponse.copy(casinoPagination, list, z, hashMap);
    }

    public final CasinoPagination component1() {
        return this.pagination;
    }

    public final List<CasinoGame> component2() {
        return this.games;
    }

    public final boolean component3() {
        return this.gameSuspended;
    }

    public final HashMap<String, CasinoGameImages> component4() {
        return this.images;
    }

    public final CasinoGamesResponse copy(CasinoPagination pagination, List<CasinoGame> games, boolean z, HashMap<String, CasinoGameImages> hashMap) {
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(games, "games");
        return new CasinoGamesResponse(pagination, games, z, hashMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CasinoGamesResponse) {
            CasinoGamesResponse casinoGamesResponse = (CasinoGamesResponse) obj;
            return Intrinsics.areEqual(this.pagination, casinoGamesResponse.pagination) && Intrinsics.areEqual(this.games, casinoGamesResponse.games) && this.gameSuspended == casinoGamesResponse.gameSuspended && Intrinsics.areEqual(this.images, casinoGamesResponse.images);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.pagination.hashCode() * 31) + this.games.hashCode()) * 31;
        boolean z = this.gameSuspended;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        HashMap<String, CasinoGameImages> hashMap = this.images;
        return i2 + (hashMap == null ? 0 : hashMap.hashCode());
    }

    public String toString() {
        CasinoPagination casinoPagination = this.pagination;
        List<CasinoGame> list = this.games;
        boolean z = this.gameSuspended;
        HashMap<String, CasinoGameImages> hashMap = this.images;
        return "CasinoGamesResponse(pagination=" + casinoPagination + ", games=" + list + ", gameSuspended=" + z + ", images=" + hashMap + ")";
    }

    public CasinoGamesResponse(CasinoPagination pagination, List<CasinoGame> games, boolean z, HashMap<String, CasinoGameImages> hashMap) {
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(games, "games");
        this.pagination = pagination;
        this.games = games;
        this.gameSuspended = z;
        this.images = hashMap;
    }

    public final CasinoPagination getPagination() {
        return this.pagination;
    }

    public final List<CasinoGame> getGames() {
        return this.games;
    }

    public final boolean getGameSuspended() {
        return this.gameSuspended;
    }

    public final HashMap<String, CasinoGameImages> getImages() {
        return this.images;
    }
}
