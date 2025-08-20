package com.softlabs.bet20.architecture.features.forecast.domain.models;

import com.google.android.exoplayer2.offline.DownloadService;
import com.softlabs.network.model.response.forecast.forecastActive.Requirements;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastInfoDataDomain.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastInfoDataDomain;", "", "winningCount", "", "", "winningAmount", "", DownloadService.KEY_REQUIREMENTS, "Lcom/softlabs/network/model/response/forecast/forecastActive/Requirements;", "currency", "(Ljava/util/List;Ljava/util/List;Lcom/softlabs/network/model/response/forecast/forecastActive/Requirements;Ljava/lang/String;)V", "getCurrency", "()Ljava/lang/String;", "getRequirements", "()Lcom/softlabs/network/model/response/forecast/forecastActive/Requirements;", "getWinningAmount", "()Ljava/util/List;", "getWinningCount", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastInfoDataDomain {
    public static final int $stable = 8;
    private final String currency;
    private final Requirements requirements;
    private final List<String> winningAmount;
    private final List<Integer> winningCount;

    public ForecastInfoDataDomain(List<Integer> winningCount, List<String> winningAmount, Requirements requirements, String currency) {
        Intrinsics.checkNotNullParameter(winningCount, "winningCount");
        Intrinsics.checkNotNullParameter(winningAmount, "winningAmount");
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.winningCount = winningCount;
        this.winningAmount = winningAmount;
        this.requirements = requirements;
        this.currency = currency;
    }

    public final List<Integer> getWinningCount() {
        return this.winningCount;
    }

    public final List<String> getWinningAmount() {
        return this.winningAmount;
    }

    public final Requirements getRequirements() {
        return this.requirements;
    }

    public final String getCurrency() {
        return this.currency;
    }
}
