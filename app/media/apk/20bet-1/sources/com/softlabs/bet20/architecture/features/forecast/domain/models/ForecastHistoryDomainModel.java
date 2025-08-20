package com.softlabs.bet20.architecture.features.forecast.domain.models;

import com.softlabs.bet20.architecture.features.forecast.data.models.Outcome;
import com.softlabs.core.domain.enums.ForecastHistoryStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastHistoryDomainModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bHÆ\u0003JY\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;", "", "id", "", "time", "status", "Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", "winningAmount", "", "outcomes", "Lcom/softlabs/bet20/architecture/features/forecast/data/models/Outcome;", "sportIcons", "(Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getOutcomes", "()Ljava/util/List;", "getSportIcons", "getStatus", "()Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", "getTime", "getWinningAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastHistoryDomainModel {
    public static final int $stable = 8;
    private final String id;
    private final List<Outcome> outcomes;
    private final List<String> sportIcons;
    private final ForecastHistoryStatus status;
    private final String time;
    private final List<String> winningAmount;

    public static /* synthetic */ ForecastHistoryDomainModel copy$default(ForecastHistoryDomainModel forecastHistoryDomainModel, String str, String str2, ForecastHistoryStatus forecastHistoryStatus, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = forecastHistoryDomainModel.id;
        }
        if ((i & 2) != 0) {
            str2 = forecastHistoryDomainModel.time;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            forecastHistoryStatus = forecastHistoryDomainModel.status;
        }
        ForecastHistoryStatus forecastHistoryStatus2 = forecastHistoryStatus;
        List<String> list4 = list;
        if ((i & 8) != 0) {
            list4 = forecastHistoryDomainModel.winningAmount;
        }
        List list5 = list4;
        List<Outcome> list6 = list2;
        if ((i & 16) != 0) {
            list6 = forecastHistoryDomainModel.outcomes;
        }
        List list7 = list6;
        List<String> list8 = list3;
        if ((i & 32) != 0) {
            list8 = forecastHistoryDomainModel.sportIcons;
        }
        return forecastHistoryDomainModel.copy(str, str3, forecastHistoryStatus2, list5, list7, list8);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.time;
    }

    public final ForecastHistoryStatus component3() {
        return this.status;
    }

    public final List<String> component4() {
        return this.winningAmount;
    }

    public final List<Outcome> component5() {
        return this.outcomes;
    }

    public final List<String> component6() {
        return this.sportIcons;
    }

    public final ForecastHistoryDomainModel copy(String id, String time, ForecastHistoryStatus status, List<String> winningAmount, List<Outcome> outcomes, List<String> sportIcons) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(winningAmount, "winningAmount");
        Intrinsics.checkNotNullParameter(outcomes, "outcomes");
        Intrinsics.checkNotNullParameter(sportIcons, "sportIcons");
        return new ForecastHistoryDomainModel(id, time, status, winningAmount, outcomes, sportIcons);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForecastHistoryDomainModel) {
            ForecastHistoryDomainModel forecastHistoryDomainModel = (ForecastHistoryDomainModel) obj;
            return Intrinsics.areEqual(this.id, forecastHistoryDomainModel.id) && Intrinsics.areEqual(this.time, forecastHistoryDomainModel.time) && this.status == forecastHistoryDomainModel.status && Intrinsics.areEqual(this.winningAmount, forecastHistoryDomainModel.winningAmount) && Intrinsics.areEqual(this.outcomes, forecastHistoryDomainModel.outcomes) && Intrinsics.areEqual(this.sportIcons, forecastHistoryDomainModel.sportIcons);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.time.hashCode()) * 31) + this.status.hashCode()) * 31) + this.winningAmount.hashCode()) * 31) + this.outcomes.hashCode()) * 31) + this.sportIcons.hashCode();
    }

    public String toString() {
        String str = this.id;
        String str2 = this.time;
        ForecastHistoryStatus forecastHistoryStatus = this.status;
        List<String> list = this.winningAmount;
        List<Outcome> list2 = this.outcomes;
        List<String> list3 = this.sportIcons;
        return "ForecastHistoryDomainModel(id=" + str + ", time=" + str2 + ", status=" + forecastHistoryStatus + ", winningAmount=" + list + ", outcomes=" + list2 + ", sportIcons=" + list3 + ")";
    }

    public ForecastHistoryDomainModel(String id, String time, ForecastHistoryStatus status, List<String> winningAmount, List<Outcome> outcomes, List<String> sportIcons) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(winningAmount, "winningAmount");
        Intrinsics.checkNotNullParameter(outcomes, "outcomes");
        Intrinsics.checkNotNullParameter(sportIcons, "sportIcons");
        this.id = id;
        this.time = time;
        this.status = status;
        this.winningAmount = winningAmount;
        this.outcomes = outcomes;
        this.sportIcons = sportIcons;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTime() {
        return this.time;
    }

    public final ForecastHistoryStatus getStatus() {
        return this.status;
    }

    public final List<String> getWinningAmount() {
        return this.winningAmount;
    }

    public final List<Outcome> getOutcomes() {
        return this.outcomes;
    }

    public final List<String> getSportIcons() {
        return this.sportIcons;
    }
}
