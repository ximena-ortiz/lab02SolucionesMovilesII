package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventPresentationModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003JW\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\bHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventBetsOneCategory;", "", "groupName", "", "oldMarketId", "", "categoryTitle", "columns", "", "shownMarkets", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/ShownMarkets;", "tip", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/Tip;", "bets", "", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventBet;", "(Ljava/lang/String;JLjava/lang/String;ILcom/softlabs/bet20/architecture/features/fullEvent/presentation/ShownMarkets;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/Tip;Ljava/util/List;)V", "getBets", "()Ljava/util/List;", "getCategoryTitle", "()Ljava/lang/String;", "getColumns", "()I", "getGroupName", "getOldMarketId", "()J", "getShownMarkets", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/ShownMarkets;", "setShownMarkets", "(Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/ShownMarkets;)V", "getTip", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/Tip;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventBetsOneCategory {
    public static final int $stable = 8;
    private final List<FullEventBet> bets;
    private final String categoryTitle;
    private final int columns;
    private final String groupName;
    private final long oldMarketId;
    private ShownMarkets shownMarkets;
    private final Tip tip;

    public final String component1() {
        return this.groupName;
    }

    public final long component2() {
        return this.oldMarketId;
    }

    public final String component3() {
        return this.categoryTitle;
    }

    public final int component4() {
        return this.columns;
    }

    public final ShownMarkets component5() {
        return this.shownMarkets;
    }

    public final Tip component6() {
        return this.tip;
    }

    public final List<FullEventBet> component7() {
        return this.bets;
    }

    public final FullEventBetsOneCategory copy(String groupName, long j, String categoryTitle, int i, ShownMarkets shownMarkets, Tip tip, List<FullEventBet> list) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        Intrinsics.checkNotNullParameter(shownMarkets, "shownMarkets");
        Intrinsics.checkNotNullParameter(tip, "tip");
        return new FullEventBetsOneCategory(groupName, j, categoryTitle, i, shownMarkets, tip, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullEventBetsOneCategory) {
            FullEventBetsOneCategory fullEventBetsOneCategory = (FullEventBetsOneCategory) obj;
            return Intrinsics.areEqual(this.groupName, fullEventBetsOneCategory.groupName) && this.oldMarketId == fullEventBetsOneCategory.oldMarketId && Intrinsics.areEqual(this.categoryTitle, fullEventBetsOneCategory.categoryTitle) && this.columns == fullEventBetsOneCategory.columns && Intrinsics.areEqual(this.shownMarkets, fullEventBetsOneCategory.shownMarkets) && Intrinsics.areEqual(this.tip, fullEventBetsOneCategory.tip) && Intrinsics.areEqual(this.bets, fullEventBetsOneCategory.bets);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((this.groupName.hashCode() * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.oldMarketId)) * 31) + this.categoryTitle.hashCode()) * 31) + this.columns) * 31) + this.shownMarkets.hashCode()) * 31) + this.tip.hashCode()) * 31;
        List<FullEventBet> list = this.bets;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        String str = this.groupName;
        long j = this.oldMarketId;
        String str2 = this.categoryTitle;
        int i = this.columns;
        ShownMarkets shownMarkets = this.shownMarkets;
        Tip tip = this.tip;
        List<FullEventBet> list = this.bets;
        return "FullEventBetsOneCategory(groupName=" + str + ", oldMarketId=" + j + ", categoryTitle=" + str2 + ", columns=" + i + ", shownMarkets=" + shownMarkets + ", tip=" + tip + ", bets=" + list + ")";
    }

    public FullEventBetsOneCategory(String groupName, long j, String categoryTitle, int i, ShownMarkets shownMarkets, Tip tip, List<FullEventBet> list) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        Intrinsics.checkNotNullParameter(shownMarkets, "shownMarkets");
        Intrinsics.checkNotNullParameter(tip, "tip");
        this.groupName = groupName;
        this.oldMarketId = j;
        this.categoryTitle = categoryTitle;
        this.columns = i;
        this.shownMarkets = shownMarkets;
        this.tip = tip;
        this.bets = list;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final long getOldMarketId() {
        return this.oldMarketId;
    }

    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    public final int getColumns() {
        return this.columns;
    }

    public final ShownMarkets getShownMarkets() {
        return this.shownMarkets;
    }

    public final void setShownMarkets(ShownMarkets shownMarkets) {
        Intrinsics.checkNotNullParameter(shownMarkets, "<set-?>");
        this.shownMarkets = shownMarkets;
    }

    public final Tip getTip() {
        return this.tip;
    }

    public final List<FullEventBet> getBets() {
        return this.bets;
    }
}
