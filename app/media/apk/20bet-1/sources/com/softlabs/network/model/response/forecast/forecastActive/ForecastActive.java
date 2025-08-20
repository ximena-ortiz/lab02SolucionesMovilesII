package com.softlabs.network.model.response.forecast.forecastActive;

import com.google.gson.annotations.SerializedName;
import com.softlabs.network.model.response.forecast.forecastHistory.Forecast;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastActive.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\nJ2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastActive;", "", "forecastInfo", "Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastInfo;", "userForecast", "Lcom/softlabs/network/model/response/forecast/forecastHistory/Forecast;", "apiErrorCode", "", "(Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastInfo;Lcom/softlabs/network/model/response/forecast/forecastHistory/Forecast;Ljava/lang/Integer;)V", "getApiErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getForecastInfo", "()Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastInfo;", "getUserForecast", "()Lcom/softlabs/network/model/response/forecast/forecastHistory/Forecast;", "component1", "component2", "component3", "copy", "(Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastInfo;Lcom/softlabs/network/model/response/forecast/forecastHistory/Forecast;Ljava/lang/Integer;)Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastActive;", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForecastActive {
    private final Integer apiErrorCode;
    @SerializedName("forecast")
    private final ForecastInfo forecastInfo;
    @SerializedName("user_forecast")
    private final Forecast userForecast;

    public static /* synthetic */ ForecastActive copy$default(ForecastActive forecastActive, ForecastInfo forecastInfo, Forecast forecast, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            forecastInfo = forecastActive.forecastInfo;
        }
        if ((i & 2) != 0) {
            forecast = forecastActive.userForecast;
        }
        if ((i & 4) != 0) {
            num = forecastActive.apiErrorCode;
        }
        return forecastActive.copy(forecastInfo, forecast, num);
    }

    public final ForecastInfo component1() {
        return this.forecastInfo;
    }

    public final Forecast component2() {
        return this.userForecast;
    }

    public final Integer component3() {
        return this.apiErrorCode;
    }

    public final ForecastActive copy(ForecastInfo forecastInfo, Forecast forecast, Integer num) {
        return new ForecastActive(forecastInfo, forecast, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForecastActive) {
            ForecastActive forecastActive = (ForecastActive) obj;
            return Intrinsics.areEqual(this.forecastInfo, forecastActive.forecastInfo) && Intrinsics.areEqual(this.userForecast, forecastActive.userForecast) && Intrinsics.areEqual(this.apiErrorCode, forecastActive.apiErrorCode);
        }
        return false;
    }

    public int hashCode() {
        ForecastInfo forecastInfo = this.forecastInfo;
        int hashCode = (forecastInfo == null ? 0 : forecastInfo.hashCode()) * 31;
        Forecast forecast = this.userForecast;
        int hashCode2 = (hashCode + (forecast == null ? 0 : forecast.hashCode())) * 31;
        Integer num = this.apiErrorCode;
        return hashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        ForecastInfo forecastInfo = this.forecastInfo;
        Forecast forecast = this.userForecast;
        Integer num = this.apiErrorCode;
        return "ForecastActive(forecastInfo=" + forecastInfo + ", userForecast=" + forecast + ", apiErrorCode=" + num + ")";
    }

    public ForecastActive(ForecastInfo forecastInfo, Forecast forecast, Integer num) {
        this.forecastInfo = forecastInfo;
        this.userForecast = forecast;
        this.apiErrorCode = num;
    }

    public /* synthetic */ ForecastActive(ForecastInfo forecastInfo, Forecast forecast, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(forecastInfo, forecast, (i & 4) != 0 ? null : num);
    }

    public final ForecastInfo getForecastInfo() {
        return this.forecastInfo;
    }

    public final Forecast getUserForecast() {
        return this.userForecast;
    }

    public final Integer getApiErrorCode() {
        return this.apiErrorCode;
    }
}
