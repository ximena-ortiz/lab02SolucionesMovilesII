package com.softlabs.network.model.response.casino;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoCategory.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J`\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010¨\u0006,"}, d2 = {"Lcom/softlabs/network/model/response/casino/CasinoCategory;", "", "id", "", "name", "", "slug", "devId", "isLive", "", "gameCount", "games", "", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/util/List;)V", "getDevId", "()Ljava/lang/String;", "getGameCount", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getGames", "()Ljava/util/List;", "setGames", "(Ljava/util/List;)V", "getId", "()Z", "getName", "setName", "(Ljava/lang/String;)V", "getSlug", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/util/List;)Lcom/softlabs/network/model/response/casino/CasinoCategory;", "equals", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CasinoCategory {
    @SerializedName("dev_id")
    private final String devId;
    @SerializedName("game_count")
    private final Long gameCount;
    private List<CasinoGame> games;
    private final Long id;
    @SerializedName("is_live")
    private final boolean isLive;
    private String name;
    private final String slug;

    public static /* synthetic */ CasinoCategory copy$default(CasinoCategory casinoCategory, Long l, String str, String str2, String str3, boolean z, Long l2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            l = casinoCategory.id;
        }
        if ((i & 2) != 0) {
            str = casinoCategory.name;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = casinoCategory.slug;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = casinoCategory.devId;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            z = casinoCategory.isLive;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            l2 = casinoCategory.gameCount;
        }
        Long l3 = l2;
        List<CasinoGame> list2 = list;
        if ((i & 64) != 0) {
            list2 = casinoCategory.games;
        }
        return casinoCategory.copy(l, str4, str5, str6, z2, l3, list2);
    }

    public final Long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.slug;
    }

    public final String component4() {
        return this.devId;
    }

    public final boolean component5() {
        return this.isLive;
    }

    public final Long component6() {
        return this.gameCount;
    }

    public final List<CasinoGame> component7() {
        return this.games;
    }

    public final CasinoCategory copy(Long l, String name, String slug, String str, boolean z, Long l2, List<CasinoGame> games) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(slug, "slug");
        Intrinsics.checkNotNullParameter(games, "games");
        return new CasinoCategory(l, name, slug, str, z, l2, games);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CasinoCategory) {
            CasinoCategory casinoCategory = (CasinoCategory) obj;
            return Intrinsics.areEqual(this.id, casinoCategory.id) && Intrinsics.areEqual(this.name, casinoCategory.name) && Intrinsics.areEqual(this.slug, casinoCategory.slug) && Intrinsics.areEqual(this.devId, casinoCategory.devId) && this.isLive == casinoCategory.isLive && Intrinsics.areEqual(this.gameCount, casinoCategory.gameCount) && Intrinsics.areEqual(this.games, casinoCategory.games);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        Long l = this.id;
        int hashCode = (((((l == null ? 0 : l.hashCode()) * 31) + this.name.hashCode()) * 31) + this.slug.hashCode()) * 31;
        String str = this.devId;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.isLive;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode2 + i) * 31;
        Long l2 = this.gameCount;
        return ((i2 + (l2 != null ? l2.hashCode() : 0)) * 31) + this.games.hashCode();
    }

    public String toString() {
        Long l = this.id;
        String str = this.name;
        String str2 = this.slug;
        String str3 = this.devId;
        boolean z = this.isLive;
        Long l2 = this.gameCount;
        List<CasinoGame> list = this.games;
        return "CasinoCategory(id=" + l + ", name=" + str + ", slug=" + str2 + ", devId=" + str3 + ", isLive=" + z + ", gameCount=" + l2 + ", games=" + list + ")";
    }

    public CasinoCategory(Long l, String name, String slug, String str, boolean z, Long l2, List<CasinoGame> games) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(slug, "slug");
        Intrinsics.checkNotNullParameter(games, "games");
        this.id = l;
        this.name = name;
        this.slug = slug;
        this.devId = str;
        this.isLive = z;
        this.gameCount = l2;
        this.games = games;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final String getSlug() {
        return this.slug;
    }

    public final String getDevId() {
        return this.devId;
    }

    public final boolean isLive() {
        return this.isLive;
    }

    public final Long getGameCount() {
        return this.gameCount;
    }

    public /* synthetic */ CasinoCategory(Long l, String str, String str2, String str3, boolean z, Long l2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : l2, (i & 64) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<CasinoGame> getGames() {
        return this.games;
    }

    public final void setGames(List<CasinoGame> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.games = list;
    }
}
