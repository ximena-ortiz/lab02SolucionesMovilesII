package com.softlabs.bet20.architecture.features.fullLeague.domain;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueDomainModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightMarketDomainModel;", "", "marketId", "", "marketSpecifiers", "", "status", "", "categoryTitle", "bets", "", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightBetDomainModel;", "(JLjava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "getBets", "()Ljava/util/List;", "getCategoryTitle", "()Ljava/lang/String;", "getMarketId", "()J", "getMarketSpecifiers", "getStatus", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OutrightMarketDomainModel {
    public static final int $stable = 8;
    private final List<OutrightBetDomainModel> bets;
    private final String categoryTitle;
    private final long marketId;
    private final String marketSpecifiers;
    private final int status;

    public static /* synthetic */ OutrightMarketDomainModel copy$default(OutrightMarketDomainModel outrightMarketDomainModel, long j, String str, int i, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = outrightMarketDomainModel.marketId;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            str = outrightMarketDomainModel.marketSpecifiers;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            i = outrightMarketDomainModel.status;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str2 = outrightMarketDomainModel.categoryTitle;
        }
        String str4 = str2;
        List<OutrightBetDomainModel> list2 = list;
        if ((i2 & 16) != 0) {
            list2 = outrightMarketDomainModel.bets;
        }
        return outrightMarketDomainModel.copy(j2, str3, i3, str4, list2);
    }

    public final long component1() {
        return this.marketId;
    }

    public final String component2() {
        return this.marketSpecifiers;
    }

    public final int component3() {
        return this.status;
    }

    public final String component4() {
        return this.categoryTitle;
    }

    public final List<OutrightBetDomainModel> component5() {
        return this.bets;
    }

    public final OutrightMarketDomainModel copy(long j, String str, int i, String categoryTitle, List<OutrightBetDomainModel> list) {
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        return new OutrightMarketDomainModel(j, str, i, categoryTitle, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightMarketDomainModel) {
            OutrightMarketDomainModel outrightMarketDomainModel = (OutrightMarketDomainModel) obj;
            return this.marketId == outrightMarketDomainModel.marketId && Intrinsics.areEqual(this.marketSpecifiers, outrightMarketDomainModel.marketSpecifiers) && this.status == outrightMarketDomainModel.status && Intrinsics.areEqual(this.categoryTitle, outrightMarketDomainModel.categoryTitle) && Intrinsics.areEqual(this.bets, outrightMarketDomainModel.bets);
        }
        return false;
    }

    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId) * 31;
        String str = this.marketSpecifiers;
        int hashCode = (((((m + (str == null ? 0 : str.hashCode())) * 31) + this.status) * 31) + this.categoryTitle.hashCode()) * 31;
        List<OutrightBetDomainModel> list = this.bets;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        long j = this.marketId;
        String str = this.marketSpecifiers;
        int i = this.status;
        String str2 = this.categoryTitle;
        List<OutrightBetDomainModel> list = this.bets;
        return "OutrightMarketDomainModel(marketId=" + j + ", marketSpecifiers=" + str + ", status=" + i + ", categoryTitle=" + str2 + ", bets=" + list + ")";
    }

    public OutrightMarketDomainModel(long j, String str, int i, String categoryTitle, List<OutrightBetDomainModel> list) {
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        this.marketId = j;
        this.marketSpecifiers = str;
        this.status = i;
        this.categoryTitle = categoryTitle;
        this.bets = list;
    }

    public final long getMarketId() {
        return this.marketId;
    }

    public final String getMarketSpecifiers() {
        return this.marketSpecifiers;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    public final List<OutrightBetDomainModel> getBets() {
        return this.bets;
    }
}
