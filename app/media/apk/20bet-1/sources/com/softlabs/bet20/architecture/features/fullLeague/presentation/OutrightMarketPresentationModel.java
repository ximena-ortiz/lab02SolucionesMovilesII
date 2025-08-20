package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeaguePresentationModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003JV\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\t\u0010+\u001a\u00020\u0007HÖ\u0001R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightMarketPresentationModel;", "", "id", "", "bottomPadding", "", "categoryTitle", "", "shownMarkets", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/ShownMarkets;", "marketSpecifiers", "bets", "", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightBetPresentationModel;", "(JLjava/lang/Integer;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/ShownMarkets;Ljava/lang/String;Ljava/util/List;)V", "getBets", "()Ljava/util/List;", "getBottomPadding", "()Ljava/lang/Integer;", "setBottomPadding", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCategoryTitle", "()Ljava/lang/String;", "getId", "()J", "getMarketSpecifiers", "getShownMarkets", "()Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/ShownMarkets;", "setShownMarkets", "(Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/ShownMarkets;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(JLjava/lang/Integer;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/ShownMarkets;Ljava/lang/String;Ljava/util/List;)Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightMarketPresentationModel;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OutrightMarketPresentationModel {
    public static final int $stable = 8;
    private final List<OutrightBetPresentationModel> bets;
    private Integer bottomPadding;
    private final String categoryTitle;
    private final long id;
    private final String marketSpecifiers;
    private ShownMarkets shownMarkets;

    public final long component1() {
        return this.id;
    }

    public final Integer component2() {
        return this.bottomPadding;
    }

    public final String component3() {
        return this.categoryTitle;
    }

    public final ShownMarkets component4() {
        return this.shownMarkets;
    }

    public final String component5() {
        return this.marketSpecifiers;
    }

    public final List<OutrightBetPresentationModel> component6() {
        return this.bets;
    }

    public final OutrightMarketPresentationModel copy(long j, Integer num, String categoryTitle, ShownMarkets shownMarkets, String str, List<OutrightBetPresentationModel> list) {
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        Intrinsics.checkNotNullParameter(shownMarkets, "shownMarkets");
        return new OutrightMarketPresentationModel(j, num, categoryTitle, shownMarkets, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightMarketPresentationModel) {
            OutrightMarketPresentationModel outrightMarketPresentationModel = (OutrightMarketPresentationModel) obj;
            return this.id == outrightMarketPresentationModel.id && Intrinsics.areEqual(this.bottomPadding, outrightMarketPresentationModel.bottomPadding) && Intrinsics.areEqual(this.categoryTitle, outrightMarketPresentationModel.categoryTitle) && Intrinsics.areEqual(this.shownMarkets, outrightMarketPresentationModel.shownMarkets) && Intrinsics.areEqual(this.marketSpecifiers, outrightMarketPresentationModel.marketSpecifiers) && Intrinsics.areEqual(this.bets, outrightMarketPresentationModel.bets);
        }
        return false;
    }

    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31;
        Integer num = this.bottomPadding;
        int hashCode = (((((m + (num == null ? 0 : num.hashCode())) * 31) + this.categoryTitle.hashCode()) * 31) + this.shownMarkets.hashCode()) * 31;
        String str = this.marketSpecifiers;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<OutrightBetPresentationModel> list = this.bets;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        Integer num = this.bottomPadding;
        String str = this.categoryTitle;
        ShownMarkets shownMarkets = this.shownMarkets;
        String str2 = this.marketSpecifiers;
        List<OutrightBetPresentationModel> list = this.bets;
        return "OutrightMarketPresentationModel(id=" + j + ", bottomPadding=" + num + ", categoryTitle=" + str + ", shownMarkets=" + shownMarkets + ", marketSpecifiers=" + str2 + ", bets=" + list + ")";
    }

    public OutrightMarketPresentationModel(long j, Integer num, String categoryTitle, ShownMarkets shownMarkets, String str, List<OutrightBetPresentationModel> list) {
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        Intrinsics.checkNotNullParameter(shownMarkets, "shownMarkets");
        this.id = j;
        this.bottomPadding = num;
        this.categoryTitle = categoryTitle;
        this.shownMarkets = shownMarkets;
        this.marketSpecifiers = str;
        this.bets = list;
    }

    public /* synthetic */ OutrightMarketPresentationModel(long j, Integer num, String str, ShownMarkets shownMarkets, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, num, str, shownMarkets, (i & 16) != 0 ? null : str2, list);
    }

    public final long getId() {
        return this.id;
    }

    public final Integer getBottomPadding() {
        return this.bottomPadding;
    }

    public final void setBottomPadding(Integer num) {
        this.bottomPadding = num;
    }

    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    public final ShownMarkets getShownMarkets() {
        return this.shownMarkets;
    }

    public final void setShownMarkets(ShownMarkets shownMarkets) {
        Intrinsics.checkNotNullParameter(shownMarkets, "<set-?>");
        this.shownMarkets = shownMarkets;
    }

    public final String getMarketSpecifiers() {
        return this.marketSpecifiers;
    }

    public final List<OutrightBetPresentationModel> getBets() {
        return this.bets;
    }
}
