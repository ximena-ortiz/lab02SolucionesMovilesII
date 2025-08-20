package com.softlabs.network.model.response.forecast.forecastActive;

import com.google.android.exoplayer2.offline.DownloadService;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastInfo.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003JR\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\fHÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006$"}, d2 = {"Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastInfo;", "", "id", "", "forecastEvents", "", "Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastEvent;", "winningCombinations", "Lcom/softlabs/network/model/response/forecast/forecastActive/WinningCombination;", DownloadService.KEY_REQUIREMENTS, "Lcom/softlabs/network/model/response/forecast/forecastActive/Requirements;", "currency", "", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/softlabs/network/model/response/forecast/forecastActive/Requirements;Ljava/lang/String;)V", "getCurrency", "()Ljava/lang/String;", "getForecastEvents", "()Ljava/util/List;", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRequirements", "()Lcom/softlabs/network/model/response/forecast/forecastActive/Requirements;", "getWinningCombinations", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/softlabs/network/model/response/forecast/forecastActive/Requirements;Ljava/lang/String;)Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastInfo;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForecastInfo {
    private final String currency;
    @SerializedName("events")
    private final List<ForecastEvent> forecastEvents;
    private final Integer id;
    private final Requirements requirements;
    private final List<WinningCombination> winningCombinations;

    public static /* synthetic */ ForecastInfo copy$default(ForecastInfo forecastInfo, Integer num, List list, List list2, Requirements requirements, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = forecastInfo.id;
        }
        List<ForecastEvent> list3 = list;
        if ((i & 2) != 0) {
            list3 = forecastInfo.forecastEvents;
        }
        List list4 = list3;
        List<WinningCombination> list5 = list2;
        if ((i & 4) != 0) {
            list5 = forecastInfo.winningCombinations;
        }
        List list6 = list5;
        if ((i & 8) != 0) {
            requirements = forecastInfo.requirements;
        }
        Requirements requirements2 = requirements;
        if ((i & 16) != 0) {
            str = forecastInfo.currency;
        }
        return forecastInfo.copy(num, list4, list6, requirements2, str);
    }

    public final Integer component1() {
        return this.id;
    }

    public final List<ForecastEvent> component2() {
        return this.forecastEvents;
    }

    public final List<WinningCombination> component3() {
        return this.winningCombinations;
    }

    public final Requirements component4() {
        return this.requirements;
    }

    public final String component5() {
        return this.currency;
    }

    public final ForecastInfo copy(Integer num, List<ForecastEvent> list, List<WinningCombination> winningCombinations, Requirements requirements, String str) {
        Intrinsics.checkNotNullParameter(winningCombinations, "winningCombinations");
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        return new ForecastInfo(num, list, winningCombinations, requirements, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForecastInfo) {
            ForecastInfo forecastInfo = (ForecastInfo) obj;
            return Intrinsics.areEqual(this.id, forecastInfo.id) && Intrinsics.areEqual(this.forecastEvents, forecastInfo.forecastEvents) && Intrinsics.areEqual(this.winningCombinations, forecastInfo.winningCombinations) && Intrinsics.areEqual(this.requirements, forecastInfo.requirements) && Intrinsics.areEqual(this.currency, forecastInfo.currency);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.id;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<ForecastEvent> list = this.forecastEvents;
        int hashCode2 = (((((hashCode + (list == null ? 0 : list.hashCode())) * 31) + this.winningCombinations.hashCode()) * 31) + this.requirements.hashCode()) * 31;
        String str = this.currency;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        List<ForecastEvent> list = this.forecastEvents;
        List<WinningCombination> list2 = this.winningCombinations;
        Requirements requirements = this.requirements;
        String str = this.currency;
        return "ForecastInfo(id=" + num + ", forecastEvents=" + list + ", winningCombinations=" + list2 + ", requirements=" + requirements + ", currency=" + str + ")";
    }

    public ForecastInfo(Integer num, List<ForecastEvent> list, List<WinningCombination> winningCombinations, Requirements requirements, String str) {
        Intrinsics.checkNotNullParameter(winningCombinations, "winningCombinations");
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        this.id = num;
        this.forecastEvents = list;
        this.winningCombinations = winningCombinations;
        this.requirements = requirements;
        this.currency = str;
    }

    public final Integer getId() {
        return this.id;
    }

    public final List<ForecastEvent> getForecastEvents() {
        return this.forecastEvents;
    }

    public final List<WinningCombination> getWinningCombinations() {
        return this.winningCombinations;
    }

    public final Requirements getRequirements() {
        return this.requirements;
    }

    public final String getCurrency() {
        return this.currency;
    }
}
