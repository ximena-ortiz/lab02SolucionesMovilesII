package com.softlabs.bet20.architecture.features.casino.data.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GamesByCategoriesData.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JH\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/data/models/GamesByCategoriesData;", "", "providerId", "", "categoriesIds", "", "", "categoriesDevIds", "", "perCategory", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;I)V", "getCategoriesDevIds", "()Ljava/util/List;", "getCategoriesIds", "getPerCategory", "()I", "getProviderId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;I)Lcom/softlabs/bet20/architecture/features/casino/data/models/GamesByCategoriesData;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GamesByCategoriesData {
    public static final int $stable = 8;
    private final List<String> categoriesDevIds;
    private final List<Long> categoriesIds;
    private final int perCategory;
    private final Integer providerId;

    public GamesByCategoriesData() {
        this(null, null, null, 0, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GamesByCategoriesData copy$default(GamesByCategoriesData gamesByCategoriesData, Integer num, List list, List list2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = gamesByCategoriesData.providerId;
        }
        if ((i2 & 2) != 0) {
            list = gamesByCategoriesData.categoriesIds;
        }
        if ((i2 & 4) != 0) {
            list2 = gamesByCategoriesData.categoriesDevIds;
        }
        if ((i2 & 8) != 0) {
            i = gamesByCategoriesData.perCategory;
        }
        return gamesByCategoriesData.copy(num, list, list2, i);
    }

    public final Integer component1() {
        return this.providerId;
    }

    public final List<Long> component2() {
        return this.categoriesIds;
    }

    public final List<String> component3() {
        return this.categoriesDevIds;
    }

    public final int component4() {
        return this.perCategory;
    }

    public final GamesByCategoriesData copy(Integer num, List<Long> list, List<String> list2, int i) {
        return new GamesByCategoriesData(num, list, list2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GamesByCategoriesData) {
            GamesByCategoriesData gamesByCategoriesData = (GamesByCategoriesData) obj;
            return Intrinsics.areEqual(this.providerId, gamesByCategoriesData.providerId) && Intrinsics.areEqual(this.categoriesIds, gamesByCategoriesData.categoriesIds) && Intrinsics.areEqual(this.categoriesDevIds, gamesByCategoriesData.categoriesDevIds) && this.perCategory == gamesByCategoriesData.perCategory;
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.providerId;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Long> list = this.categoriesIds;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.categoriesDevIds;
        return ((hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.perCategory;
    }

    public String toString() {
        Integer num = this.providerId;
        List<Long> list = this.categoriesIds;
        List<String> list2 = this.categoriesDevIds;
        int i = this.perCategory;
        return "GamesByCategoriesData(providerId=" + num + ", categoriesIds=" + list + ", categoriesDevIds=" + list2 + ", perCategory=" + i + ")";
    }

    public GamesByCategoriesData(Integer num, List<Long> list, List<String> list2, int i) {
        this.providerId = num;
        this.categoriesIds = list;
        this.categoriesDevIds = list2;
        this.perCategory = i;
    }

    public /* synthetic */ GamesByCategoriesData(Integer num, List list, List list2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? null : list2, (i2 & 8) != 0 ? 5 : i);
    }

    public final Integer getProviderId() {
        return this.providerId;
    }

    public final List<Long> getCategoriesIds() {
        return this.categoriesIds;
    }

    public final List<String> getCategoriesDevIds() {
        return this.categoriesDevIds;
    }

    public final int getPerCategory() {
        return this.perCategory;
    }
}
