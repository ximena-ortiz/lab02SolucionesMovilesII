package com.softlabs.bet20.architecture.features.fullEventActionBar.presentation;

import com.softlabs.bet20.architecture.core.view.utils.DateAndTimeCombo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ActionBarGeneralPresentationModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006'"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ActionBarGeneralPresentationModel;", "", "dateTime", "Lcom/softlabs/bet20/architecture/core/view/utils/DateAndTimeCombo;", "actionBarModel", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ActionBarPresentationModel;", "eventInfoModel", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/EventInfoPresentationModel;", "statisticsUrl", "", "liveMatchTracker", "vendorEventId", "matchTime", "(Lcom/softlabs/bet20/architecture/core/view/utils/DateAndTimeCombo;Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ActionBarPresentationModel;Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/EventInfoPresentationModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionBarModel", "()Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ActionBarPresentationModel;", "getDateTime", "()Lcom/softlabs/bet20/architecture/core/view/utils/DateAndTimeCombo;", "getEventInfoModel", "()Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/EventInfoPresentationModel;", "getLiveMatchTracker", "()Ljava/lang/String;", "getMatchTime", "getStatisticsUrl", "getVendorEventId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ActionBarGeneralPresentationModel {
    public static final int $stable = 8;
    private final ActionBarPresentationModel actionBarModel;
    private final DateAndTimeCombo dateTime;
    private final EventInfoPresentationModel eventInfoModel;
    private final String liveMatchTracker;
    private final String matchTime;
    private final String statisticsUrl;
    private final String vendorEventId;

    public static /* synthetic */ ActionBarGeneralPresentationModel copy$default(ActionBarGeneralPresentationModel actionBarGeneralPresentationModel, DateAndTimeCombo dateAndTimeCombo, ActionBarPresentationModel actionBarPresentationModel, EventInfoPresentationModel eventInfoPresentationModel, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            dateAndTimeCombo = actionBarGeneralPresentationModel.dateTime;
        }
        if ((i & 2) != 0) {
            actionBarPresentationModel = actionBarGeneralPresentationModel.actionBarModel;
        }
        ActionBarPresentationModel actionBarPresentationModel2 = actionBarPresentationModel;
        if ((i & 4) != 0) {
            eventInfoPresentationModel = actionBarGeneralPresentationModel.eventInfoModel;
        }
        EventInfoPresentationModel eventInfoPresentationModel2 = eventInfoPresentationModel;
        if ((i & 8) != 0) {
            str = actionBarGeneralPresentationModel.statisticsUrl;
        }
        String str5 = str;
        if ((i & 16) != 0) {
            str2 = actionBarGeneralPresentationModel.liveMatchTracker;
        }
        String str6 = str2;
        if ((i & 32) != 0) {
            str3 = actionBarGeneralPresentationModel.vendorEventId;
        }
        String str7 = str3;
        if ((i & 64) != 0) {
            str4 = actionBarGeneralPresentationModel.matchTime;
        }
        return actionBarGeneralPresentationModel.copy(dateAndTimeCombo, actionBarPresentationModel2, eventInfoPresentationModel2, str5, str6, str7, str4);
    }

    public final DateAndTimeCombo component1() {
        return this.dateTime;
    }

    public final ActionBarPresentationModel component2() {
        return this.actionBarModel;
    }

    public final EventInfoPresentationModel component3() {
        return this.eventInfoModel;
    }

    public final String component4() {
        return this.statisticsUrl;
    }

    public final String component5() {
        return this.liveMatchTracker;
    }

    public final String component6() {
        return this.vendorEventId;
    }

    public final String component7() {
        return this.matchTime;
    }

    public final ActionBarGeneralPresentationModel copy(DateAndTimeCombo dateTime, ActionBarPresentationModel actionBarModel, EventInfoPresentationModel eventInfoModel, String statisticsUrl, String liveMatchTracker, String vendorEventId, String matchTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Intrinsics.checkNotNullParameter(actionBarModel, "actionBarModel");
        Intrinsics.checkNotNullParameter(eventInfoModel, "eventInfoModel");
        Intrinsics.checkNotNullParameter(statisticsUrl, "statisticsUrl");
        Intrinsics.checkNotNullParameter(liveMatchTracker, "liveMatchTracker");
        Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
        Intrinsics.checkNotNullParameter(matchTime, "matchTime");
        return new ActionBarGeneralPresentationModel(dateTime, actionBarModel, eventInfoModel, statisticsUrl, liveMatchTracker, vendorEventId, matchTime);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActionBarGeneralPresentationModel) {
            ActionBarGeneralPresentationModel actionBarGeneralPresentationModel = (ActionBarGeneralPresentationModel) obj;
            return Intrinsics.areEqual(this.dateTime, actionBarGeneralPresentationModel.dateTime) && Intrinsics.areEqual(this.actionBarModel, actionBarGeneralPresentationModel.actionBarModel) && Intrinsics.areEqual(this.eventInfoModel, actionBarGeneralPresentationModel.eventInfoModel) && Intrinsics.areEqual(this.statisticsUrl, actionBarGeneralPresentationModel.statisticsUrl) && Intrinsics.areEqual(this.liveMatchTracker, actionBarGeneralPresentationModel.liveMatchTracker) && Intrinsics.areEqual(this.vendorEventId, actionBarGeneralPresentationModel.vendorEventId) && Intrinsics.areEqual(this.matchTime, actionBarGeneralPresentationModel.matchTime);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((this.dateTime.hashCode() * 31) + this.actionBarModel.hashCode()) * 31) + this.eventInfoModel.hashCode()) * 31) + this.statisticsUrl.hashCode()) * 31) + this.liveMatchTracker.hashCode()) * 31) + this.vendorEventId.hashCode()) * 31) + this.matchTime.hashCode();
    }

    public String toString() {
        DateAndTimeCombo dateAndTimeCombo = this.dateTime;
        ActionBarPresentationModel actionBarPresentationModel = this.actionBarModel;
        EventInfoPresentationModel eventInfoPresentationModel = this.eventInfoModel;
        String str = this.statisticsUrl;
        String str2 = this.liveMatchTracker;
        String str3 = this.vendorEventId;
        String str4 = this.matchTime;
        return "ActionBarGeneralPresentationModel(dateTime=" + dateAndTimeCombo + ", actionBarModel=" + actionBarPresentationModel + ", eventInfoModel=" + eventInfoPresentationModel + ", statisticsUrl=" + str + ", liveMatchTracker=" + str2 + ", vendorEventId=" + str3 + ", matchTime=" + str4 + ")";
    }

    public ActionBarGeneralPresentationModel(DateAndTimeCombo dateTime, ActionBarPresentationModel actionBarModel, EventInfoPresentationModel eventInfoModel, String statisticsUrl, String liveMatchTracker, String vendorEventId, String matchTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Intrinsics.checkNotNullParameter(actionBarModel, "actionBarModel");
        Intrinsics.checkNotNullParameter(eventInfoModel, "eventInfoModel");
        Intrinsics.checkNotNullParameter(statisticsUrl, "statisticsUrl");
        Intrinsics.checkNotNullParameter(liveMatchTracker, "liveMatchTracker");
        Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
        Intrinsics.checkNotNullParameter(matchTime, "matchTime");
        this.dateTime = dateTime;
        this.actionBarModel = actionBarModel;
        this.eventInfoModel = eventInfoModel;
        this.statisticsUrl = statisticsUrl;
        this.liveMatchTracker = liveMatchTracker;
        this.vendorEventId = vendorEventId;
        this.matchTime = matchTime;
    }

    public final DateAndTimeCombo getDateTime() {
        return this.dateTime;
    }

    public final ActionBarPresentationModel getActionBarModel() {
        return this.actionBarModel;
    }

    public final EventInfoPresentationModel getEventInfoModel() {
        return this.eventInfoModel;
    }

    public final String getStatisticsUrl() {
        return this.statisticsUrl;
    }

    public final String getLiveMatchTracker() {
        return this.liveMatchTracker;
    }

    public final String getVendorEventId() {
        return this.vendorEventId;
    }

    public final String getMatchTime() {
        return this.matchTime;
    }
}
