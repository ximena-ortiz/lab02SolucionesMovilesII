package com.softlabs.network.model.response.forecast.forecastHistory;

import com.google.gson.annotations.SerializedName;
import com.softlabs.core.domain.enums.ForecastHistoryStatus;
import com.softlabs.core.domain.enums.ForecastOutcomeHistoryStatus;
import com.softlabs.network.model.response.forecast.forecastActive.WinningCombination;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Forecast.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0001\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\"\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u0007j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0013`\t\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ%\u0010)\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u0007j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0013`\tHÆ\u0003J\t\u0010*\u001a\u00020\u0015HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ)\u0010-\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00100\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003JÌ\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2$\b\u0002\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u0007j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0013`\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0003HÖ\u0001J\t\u00109\u001a\u00020\u000bHÖ\u0001R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0005\u0010\u001aR1\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR-\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u0007j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0013`\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b#\u0010\u001aR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006:"}, d2 = {"Lcom/softlabs/network/model/response/forecast/forecastHistory/Forecast;", "", "forecastId", "", "id", "isCalculated", "outcomes", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "time", "", "userId", "winningCombinationsCount", "winningCombinations", "", "Lcom/softlabs/network/model/response/forecast/forecastActive/WinningCombination;", "currency", "outcomesStatus", "Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus;", "status", "Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Object;Ljava/util/List;Ljava/lang/String;Ljava/util/HashMap;Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;)V", "getCurrency", "()Ljava/lang/String;", "getForecastId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "getOutcomes", "()Ljava/util/HashMap;", "getOutcomesStatus", "getStatus", "()Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", "getTime", "getUserId", "getWinningCombinations", "()Ljava/util/List;", "getWinningCombinationsCount", "()Ljava/lang/Object;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Object;Ljava/util/List;Ljava/lang/String;Ljava/util/HashMap;Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;)Lcom/softlabs/network/model/response/forecast/forecastHistory/Forecast;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Forecast {
    private final String currency;
    @SerializedName("forecast_id")
    private final Integer forecastId;
    private final Integer id;
    @SerializedName("is_calculated")
    private final Integer isCalculated;
    private final HashMap<Long, Integer> outcomes;
    private final HashMap<String, ForecastOutcomeHistoryStatus> outcomesStatus;
    private final ForecastHistoryStatus status;
    private final String time;
    @SerializedName("user_id")
    private final Integer userId;
    private final List<WinningCombination> winningCombinations;
    private final Object winningCombinationsCount;

    public final Integer component1() {
        return this.forecastId;
    }

    public final HashMap<String, ForecastOutcomeHistoryStatus> component10() {
        return this.outcomesStatus;
    }

    public final ForecastHistoryStatus component11() {
        return this.status;
    }

    public final Integer component2() {
        return this.id;
    }

    public final Integer component3() {
        return this.isCalculated;
    }

    public final HashMap<Long, Integer> component4() {
        return this.outcomes;
    }

    public final String component5() {
        return this.time;
    }

    public final Integer component6() {
        return this.userId;
    }

    public final Object component7() {
        return this.winningCombinationsCount;
    }

    public final List<WinningCombination> component8() {
        return this.winningCombinations;
    }

    public final String component9() {
        return this.currency;
    }

    public final Forecast copy(Integer num, Integer num2, Integer num3, HashMap<Long, Integer> hashMap, String str, Integer num4, Object obj, List<WinningCombination> winningCombinations, String str2, HashMap<String, ForecastOutcomeHistoryStatus> outcomesStatus, ForecastHistoryStatus status) {
        Intrinsics.checkNotNullParameter(winningCombinations, "winningCombinations");
        Intrinsics.checkNotNullParameter(outcomesStatus, "outcomesStatus");
        Intrinsics.checkNotNullParameter(status, "status");
        return new Forecast(num, num2, num3, hashMap, str, num4, obj, winningCombinations, str2, outcomesStatus, status);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Forecast) {
            Forecast forecast = (Forecast) obj;
            return Intrinsics.areEqual(this.forecastId, forecast.forecastId) && Intrinsics.areEqual(this.id, forecast.id) && Intrinsics.areEqual(this.isCalculated, forecast.isCalculated) && Intrinsics.areEqual(this.outcomes, forecast.outcomes) && Intrinsics.areEqual(this.time, forecast.time) && Intrinsics.areEqual(this.userId, forecast.userId) && Intrinsics.areEqual(this.winningCombinationsCount, forecast.winningCombinationsCount) && Intrinsics.areEqual(this.winningCombinations, forecast.winningCombinations) && Intrinsics.areEqual(this.currency, forecast.currency) && Intrinsics.areEqual(this.outcomesStatus, forecast.outcomesStatus) && this.status == forecast.status;
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.forecastId;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.id;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.isCalculated;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        HashMap<Long, Integer> hashMap = this.outcomes;
        int hashCode4 = (hashCode3 + (hashMap == null ? 0 : hashMap.hashCode())) * 31;
        String str = this.time;
        int hashCode5 = (hashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num4 = this.userId;
        int hashCode6 = (hashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Object obj = this.winningCombinationsCount;
        int hashCode7 = (((hashCode6 + (obj == null ? 0 : obj.hashCode())) * 31) + this.winningCombinations.hashCode()) * 31;
        String str2 = this.currency;
        return ((((hashCode7 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.outcomesStatus.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        Integer num = this.forecastId;
        Integer num2 = this.id;
        Integer num3 = this.isCalculated;
        HashMap<Long, Integer> hashMap = this.outcomes;
        String str = this.time;
        Integer num4 = this.userId;
        Object obj = this.winningCombinationsCount;
        List<WinningCombination> list = this.winningCombinations;
        String str2 = this.currency;
        HashMap<String, ForecastOutcomeHistoryStatus> hashMap2 = this.outcomesStatus;
        ForecastHistoryStatus forecastHistoryStatus = this.status;
        return "Forecast(forecastId=" + num + ", id=" + num2 + ", isCalculated=" + num3 + ", outcomes=" + hashMap + ", time=" + str + ", userId=" + num4 + ", winningCombinationsCount=" + obj + ", winningCombinations=" + list + ", currency=" + str2 + ", outcomesStatus=" + hashMap2 + ", status=" + forecastHistoryStatus + ")";
    }

    public Forecast(Integer num, Integer num2, Integer num3, HashMap<Long, Integer> hashMap, String str, Integer num4, Object obj, List<WinningCombination> winningCombinations, String str2, HashMap<String, ForecastOutcomeHistoryStatus> outcomesStatus, ForecastHistoryStatus status) {
        Intrinsics.checkNotNullParameter(winningCombinations, "winningCombinations");
        Intrinsics.checkNotNullParameter(outcomesStatus, "outcomesStatus");
        Intrinsics.checkNotNullParameter(status, "status");
        this.forecastId = num;
        this.id = num2;
        this.isCalculated = num3;
        this.outcomes = hashMap;
        this.time = str;
        this.userId = num4;
        this.winningCombinationsCount = obj;
        this.winningCombinations = winningCombinations;
        this.currency = str2;
        this.outcomesStatus = outcomesStatus;
        this.status = status;
    }

    public final Integer getForecastId() {
        return this.forecastId;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Integer isCalculated() {
        return this.isCalculated;
    }

    public final HashMap<Long, Integer> getOutcomes() {
        return this.outcomes;
    }

    public final String getTime() {
        return this.time;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public final Object getWinningCombinationsCount() {
        return this.winningCombinationsCount;
    }

    public final List<WinningCombination> getWinningCombinations() {
        return this.winningCombinations;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final HashMap<String, ForecastOutcomeHistoryStatus> getOutcomesStatus() {
        return this.outcomesStatus;
    }

    public final ForecastHistoryStatus getStatus() {
        return this.status;
    }
}
