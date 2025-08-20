package com.softlabs.bet20.architecture.features.forecast.presentation.models;

import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventPresentationState;
import com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastHistoryDomainModel;
import com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastInfoDataDomain;
import com.softlabs.network.model.response.forecast.forecastActive.ForecastActive;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastPresentationModel.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003JQ\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u000bHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastPresentationModel;", "", "forecastActive", "Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastActive;", "eventPresentationState", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "forecastHistoryDomainModel", "Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;", "forecastInfoDataDomain", "Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastInfoDataDomain;", "notEnoughDeposit", "", "forecastOutcomesData", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastOutcomesData;", "(Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastActive;Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastInfoDataDomain;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastOutcomesData;)V", "getEventPresentationState", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "getForecastActive", "()Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastActive;", "getForecastHistoryDomainModel", "()Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;", "getForecastInfoDataDomain", "()Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastInfoDataDomain;", "getForecastOutcomesData", "()Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastOutcomesData;", "getNotEnoughDeposit", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastPresentationModel {
    public static final int $stable = 8;
    private final EventPresentationState eventPresentationState;
    private final ForecastActive forecastActive;
    private final ForecastHistoryDomainModel forecastHistoryDomainModel;
    private final ForecastInfoDataDomain forecastInfoDataDomain;
    private final ForecastOutcomesData forecastOutcomesData;
    private final String notEnoughDeposit;

    public static /* synthetic */ ForecastPresentationModel copy$default(ForecastPresentationModel forecastPresentationModel, ForecastActive forecastActive, EventPresentationState eventPresentationState, ForecastHistoryDomainModel forecastHistoryDomainModel, ForecastInfoDataDomain forecastInfoDataDomain, String str, ForecastOutcomesData forecastOutcomesData, int i, Object obj) {
        if ((i & 1) != 0) {
            forecastActive = forecastPresentationModel.forecastActive;
        }
        if ((i & 2) != 0) {
            eventPresentationState = forecastPresentationModel.eventPresentationState;
        }
        EventPresentationState eventPresentationState2 = eventPresentationState;
        if ((i & 4) != 0) {
            forecastHistoryDomainModel = forecastPresentationModel.forecastHistoryDomainModel;
        }
        ForecastHistoryDomainModel forecastHistoryDomainModel2 = forecastHistoryDomainModel;
        if ((i & 8) != 0) {
            forecastInfoDataDomain = forecastPresentationModel.forecastInfoDataDomain;
        }
        ForecastInfoDataDomain forecastInfoDataDomain2 = forecastInfoDataDomain;
        if ((i & 16) != 0) {
            str = forecastPresentationModel.notEnoughDeposit;
        }
        String str2 = str;
        if ((i & 32) != 0) {
            forecastOutcomesData = forecastPresentationModel.forecastOutcomesData;
        }
        return forecastPresentationModel.copy(forecastActive, eventPresentationState2, forecastHistoryDomainModel2, forecastInfoDataDomain2, str2, forecastOutcomesData);
    }

    public final ForecastActive component1() {
        return this.forecastActive;
    }

    public final EventPresentationState component2() {
        return this.eventPresentationState;
    }

    public final ForecastHistoryDomainModel component3() {
        return this.forecastHistoryDomainModel;
    }

    public final ForecastInfoDataDomain component4() {
        return this.forecastInfoDataDomain;
    }

    public final String component5() {
        return this.notEnoughDeposit;
    }

    public final ForecastOutcomesData component6() {
        return this.forecastOutcomesData;
    }

    public final ForecastPresentationModel copy(ForecastActive forecastActive, EventPresentationState eventPresentationState, ForecastHistoryDomainModel forecastHistoryDomainModel, ForecastInfoDataDomain forecastInfoDataDomain, String str, ForecastOutcomesData forecastOutcomesData) {
        return new ForecastPresentationModel(forecastActive, eventPresentationState, forecastHistoryDomainModel, forecastInfoDataDomain, str, forecastOutcomesData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForecastPresentationModel) {
            ForecastPresentationModel forecastPresentationModel = (ForecastPresentationModel) obj;
            return Intrinsics.areEqual(this.forecastActive, forecastPresentationModel.forecastActive) && Intrinsics.areEqual(this.eventPresentationState, forecastPresentationModel.eventPresentationState) && Intrinsics.areEqual(this.forecastHistoryDomainModel, forecastPresentationModel.forecastHistoryDomainModel) && Intrinsics.areEqual(this.forecastInfoDataDomain, forecastPresentationModel.forecastInfoDataDomain) && Intrinsics.areEqual(this.notEnoughDeposit, forecastPresentationModel.notEnoughDeposit) && Intrinsics.areEqual(this.forecastOutcomesData, forecastPresentationModel.forecastOutcomesData);
        }
        return false;
    }

    public int hashCode() {
        ForecastActive forecastActive = this.forecastActive;
        int hashCode = (forecastActive == null ? 0 : forecastActive.hashCode()) * 31;
        EventPresentationState eventPresentationState = this.eventPresentationState;
        int hashCode2 = (hashCode + (eventPresentationState == null ? 0 : eventPresentationState.hashCode())) * 31;
        ForecastHistoryDomainModel forecastHistoryDomainModel = this.forecastHistoryDomainModel;
        int hashCode3 = (hashCode2 + (forecastHistoryDomainModel == null ? 0 : forecastHistoryDomainModel.hashCode())) * 31;
        ForecastInfoDataDomain forecastInfoDataDomain = this.forecastInfoDataDomain;
        int hashCode4 = (hashCode3 + (forecastInfoDataDomain == null ? 0 : forecastInfoDataDomain.hashCode())) * 31;
        String str = this.notEnoughDeposit;
        int hashCode5 = (hashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        ForecastOutcomesData forecastOutcomesData = this.forecastOutcomesData;
        return hashCode5 + (forecastOutcomesData != null ? forecastOutcomesData.hashCode() : 0);
    }

    public String toString() {
        ForecastActive forecastActive = this.forecastActive;
        EventPresentationState eventPresentationState = this.eventPresentationState;
        ForecastHistoryDomainModel forecastHistoryDomainModel = this.forecastHistoryDomainModel;
        ForecastInfoDataDomain forecastInfoDataDomain = this.forecastInfoDataDomain;
        String str = this.notEnoughDeposit;
        ForecastOutcomesData forecastOutcomesData = this.forecastOutcomesData;
        return "ForecastPresentationModel(forecastActive=" + forecastActive + ", eventPresentationState=" + eventPresentationState + ", forecastHistoryDomainModel=" + forecastHistoryDomainModel + ", forecastInfoDataDomain=" + forecastInfoDataDomain + ", notEnoughDeposit=" + str + ", forecastOutcomesData=" + forecastOutcomesData + ")";
    }

    public ForecastPresentationModel(ForecastActive forecastActive, EventPresentationState eventPresentationState, ForecastHistoryDomainModel forecastHistoryDomainModel, ForecastInfoDataDomain forecastInfoDataDomain, String str, ForecastOutcomesData forecastOutcomesData) {
        this.forecastActive = forecastActive;
        this.eventPresentationState = eventPresentationState;
        this.forecastHistoryDomainModel = forecastHistoryDomainModel;
        this.forecastInfoDataDomain = forecastInfoDataDomain;
        this.notEnoughDeposit = str;
        this.forecastOutcomesData = forecastOutcomesData;
    }

    public /* synthetic */ ForecastPresentationModel(ForecastActive forecastActive, EventPresentationState eventPresentationState, ForecastHistoryDomainModel forecastHistoryDomainModel, ForecastInfoDataDomain forecastInfoDataDomain, String str, ForecastOutcomesData forecastOutcomesData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(forecastActive, (i & 2) != 0 ? null : eventPresentationState, (i & 4) != 0 ? null : forecastHistoryDomainModel, (i & 8) != 0 ? null : forecastInfoDataDomain, (i & 16) != 0 ? null : str, (i & 32) == 0 ? forecastOutcomesData : null);
    }

    public final ForecastActive getForecastActive() {
        return this.forecastActive;
    }

    public final EventPresentationState getEventPresentationState() {
        return this.eventPresentationState;
    }

    public final ForecastHistoryDomainModel getForecastHistoryDomainModel() {
        return this.forecastHistoryDomainModel;
    }

    public final ForecastInfoDataDomain getForecastInfoDataDomain() {
        return this.forecastInfoDataDomain;
    }

    public final String getNotEnoughDeposit() {
        return this.notEnoughDeposit;
    }

    public final ForecastOutcomesData getForecastOutcomesData() {
        return this.forecastOutcomesData;
    }
}
