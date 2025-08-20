package com.softlabs.bet20.architecture.features.casino.data.models;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.model.response.casino.CasinoGame;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GamesPaginatedData.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014Jd\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0007HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\r\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006*"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/data/models/GamesPaginatedData;", "", "categoryId", "", "devId", "", "page", "", "previousGames", "", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "providerId", GlobalKt.ARG_TITLE, "isLive", "(Ljava/lang/Long;Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getCategoryId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDevId", "()Ljava/lang/String;", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPage", "()I", "getPreviousGames", "()Ljava/util/List;", "getProviderId", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lcom/softlabs/bet20/architecture/features/casino/data/models/GamesPaginatedData;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GamesPaginatedData {
    public static final int $stable = 8;
    private final Long categoryId;
    private final String devId;
    private final Integer isLive;
    private final int page;
    private final List<CasinoGame> previousGames;
    private final Integer providerId;
    private final String title;

    public static /* synthetic */ GamesPaginatedData copy$default(GamesPaginatedData gamesPaginatedData, Long l, String str, int i, List list, Integer num, String str2, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l = gamesPaginatedData.categoryId;
        }
        if ((i2 & 2) != 0) {
            str = gamesPaginatedData.devId;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            i = gamesPaginatedData.page;
        }
        int i3 = i;
        List<CasinoGame> list2 = list;
        if ((i2 & 8) != 0) {
            list2 = gamesPaginatedData.previousGames;
        }
        List list3 = list2;
        if ((i2 & 16) != 0) {
            num = gamesPaginatedData.providerId;
        }
        Integer num3 = num;
        if ((i2 & 32) != 0) {
            str2 = gamesPaginatedData.title;
        }
        String str4 = str2;
        if ((i2 & 64) != 0) {
            num2 = gamesPaginatedData.isLive;
        }
        return gamesPaginatedData.copy(l, str3, i3, list3, num3, str4, num2);
    }

    public final Long component1() {
        return this.categoryId;
    }

    public final String component2() {
        return this.devId;
    }

    public final int component3() {
        return this.page;
    }

    public final List<CasinoGame> component4() {
        return this.previousGames;
    }

    public final Integer component5() {
        return this.providerId;
    }

    public final String component6() {
        return this.title;
    }

    public final Integer component7() {
        return this.isLive;
    }

    public final GamesPaginatedData copy(Long l, String str, int i, List<CasinoGame> previousGames, Integer num, String str2, Integer num2) {
        Intrinsics.checkNotNullParameter(previousGames, "previousGames");
        return new GamesPaginatedData(l, str, i, previousGames, num, str2, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GamesPaginatedData) {
            GamesPaginatedData gamesPaginatedData = (GamesPaginatedData) obj;
            return Intrinsics.areEqual(this.categoryId, gamesPaginatedData.categoryId) && Intrinsics.areEqual(this.devId, gamesPaginatedData.devId) && this.page == gamesPaginatedData.page && Intrinsics.areEqual(this.previousGames, gamesPaginatedData.previousGames) && Intrinsics.areEqual(this.providerId, gamesPaginatedData.providerId) && Intrinsics.areEqual(this.title, gamesPaginatedData.title) && Intrinsics.areEqual(this.isLive, gamesPaginatedData.isLive);
        }
        return false;
    }

    public int hashCode() {
        Long l = this.categoryId;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.devId;
        int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.page) * 31) + this.previousGames.hashCode()) * 31;
        Integer num = this.providerId;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.title;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.isLive;
        return hashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        Long l = this.categoryId;
        String str = this.devId;
        int i = this.page;
        List<CasinoGame> list = this.previousGames;
        Integer num = this.providerId;
        String str2 = this.title;
        Integer num2 = this.isLive;
        return "GamesPaginatedData(categoryId=" + l + ", devId=" + str + ", page=" + i + ", previousGames=" + list + ", providerId=" + num + ", title=" + str2 + ", isLive=" + num2 + ")";
    }

    public GamesPaginatedData(Long l, String str, int i, List<CasinoGame> previousGames, Integer num, String str2, Integer num2) {
        Intrinsics.checkNotNullParameter(previousGames, "previousGames");
        this.categoryId = l;
        this.devId = str;
        this.page = i;
        this.previousGames = previousGames;
        this.providerId = num;
        this.title = str2;
        this.isLive = num2;
    }

    public /* synthetic */ GamesPaginatedData(Long l, String str, int i, List list, Integer num, String str2, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l, (i2 & 2) != 0 ? null : str, i, list, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : num2);
    }

    public final Long getCategoryId() {
        return this.categoryId;
    }

    public final String getDevId() {
        return this.devId;
    }

    public final int getPage() {
        return this.page;
    }

    public final List<CasinoGame> getPreviousGames() {
        return this.previousGames;
    }

    public final Integer getProviderId() {
        return this.providerId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer isLive() {
        return this.isLive;
    }
}
