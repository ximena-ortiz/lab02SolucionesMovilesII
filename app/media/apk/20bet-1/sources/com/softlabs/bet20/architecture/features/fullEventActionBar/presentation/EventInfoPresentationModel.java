package com.softlabs.bet20.architecture.features.fullEventActionBar.presentation;

import com.softlabs.bet20.architecture.features.fullEvent.presentation.GeneralFields;
import com.softlabs.network.model.response.events.EventStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ActionBarGeneralPresentationModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\u0010HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\u0088\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0012HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001aR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017¨\u00067"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/EventInfoPresentationModel;", "", "team1text", "", "team2text", "team1FlagUrl", "team2FlagUrl", "isPeriodTimeVisible", "", "periodTimeText", "periodDetailsText", "eventTime", "eventStatus", "Lcom/softlabs/network/model/response/events/EventStatus;", "needUpdateScoreView", "generalFields", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/GeneralFields;", "kicker", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/events/EventStatus;ZLcom/softlabs/bet20/architecture/features/fullEvent/presentation/GeneralFields;Ljava/lang/Integer;)V", "getEventStatus", "()Lcom/softlabs/network/model/response/events/EventStatus;", "getEventTime", "()Ljava/lang/String;", "getGeneralFields", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/GeneralFields;", "()Z", "getKicker", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNeedUpdateScoreView", "getPeriodDetailsText", "getPeriodTimeText", "getTeam1FlagUrl", "getTeam1text", "getTeam2FlagUrl", "getTeam2text", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/events/EventStatus;ZLcom/softlabs/bet20/architecture/features/fullEvent/presentation/GeneralFields;Ljava/lang/Integer;)Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/EventInfoPresentationModel;", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventInfoPresentationModel {
    public static final int $stable = 8;
    private final EventStatus eventStatus;
    private final String eventTime;
    private final GeneralFields generalFields;
    private final boolean isPeriodTimeVisible;
    private final Integer kicker;
    private final boolean needUpdateScoreView;
    private final String periodDetailsText;
    private final String periodTimeText;
    private final String team1FlagUrl;
    private final String team1text;
    private final String team2FlagUrl;
    private final String team2text;

    public final String component1() {
        return this.team1text;
    }

    public final boolean component10() {
        return this.needUpdateScoreView;
    }

    public final GeneralFields component11() {
        return this.generalFields;
    }

    public final Integer component12() {
        return this.kicker;
    }

    public final String component2() {
        return this.team2text;
    }

    public final String component3() {
        return this.team1FlagUrl;
    }

    public final String component4() {
        return this.team2FlagUrl;
    }

    public final boolean component5() {
        return this.isPeriodTimeVisible;
    }

    public final String component6() {
        return this.periodTimeText;
    }

    public final String component7() {
        return this.periodDetailsText;
    }

    public final String component8() {
        return this.eventTime;
    }

    public final EventStatus component9() {
        return this.eventStatus;
    }

    public final EventInfoPresentationModel copy(String team1text, String team2text, String team1FlagUrl, String team2FlagUrl, boolean z, String periodTimeText, String periodDetailsText, String eventTime, EventStatus eventStatus, boolean z2, GeneralFields generalFields, Integer num) {
        Intrinsics.checkNotNullParameter(team1text, "team1text");
        Intrinsics.checkNotNullParameter(team2text, "team2text");
        Intrinsics.checkNotNullParameter(team1FlagUrl, "team1FlagUrl");
        Intrinsics.checkNotNullParameter(team2FlagUrl, "team2FlagUrl");
        Intrinsics.checkNotNullParameter(periodTimeText, "periodTimeText");
        Intrinsics.checkNotNullParameter(periodDetailsText, "periodDetailsText");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(eventStatus, "eventStatus");
        Intrinsics.checkNotNullParameter(generalFields, "generalFields");
        return new EventInfoPresentationModel(team1text, team2text, team1FlagUrl, team2FlagUrl, z, periodTimeText, periodDetailsText, eventTime, eventStatus, z2, generalFields, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventInfoPresentationModel) {
            EventInfoPresentationModel eventInfoPresentationModel = (EventInfoPresentationModel) obj;
            return Intrinsics.areEqual(this.team1text, eventInfoPresentationModel.team1text) && Intrinsics.areEqual(this.team2text, eventInfoPresentationModel.team2text) && Intrinsics.areEqual(this.team1FlagUrl, eventInfoPresentationModel.team1FlagUrl) && Intrinsics.areEqual(this.team2FlagUrl, eventInfoPresentationModel.team2FlagUrl) && this.isPeriodTimeVisible == eventInfoPresentationModel.isPeriodTimeVisible && Intrinsics.areEqual(this.periodTimeText, eventInfoPresentationModel.periodTimeText) && Intrinsics.areEqual(this.periodDetailsText, eventInfoPresentationModel.periodDetailsText) && Intrinsics.areEqual(this.eventTime, eventInfoPresentationModel.eventTime) && this.eventStatus == eventInfoPresentationModel.eventStatus && this.needUpdateScoreView == eventInfoPresentationModel.needUpdateScoreView && Intrinsics.areEqual(this.generalFields, eventInfoPresentationModel.generalFields) && Intrinsics.areEqual(this.kicker, eventInfoPresentationModel.kicker);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((this.team1text.hashCode() * 31) + this.team2text.hashCode()) * 31) + this.team1FlagUrl.hashCode()) * 31) + this.team2FlagUrl.hashCode()) * 31;
        boolean z = this.isPeriodTimeVisible;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int hashCode2 = (((((((((hashCode + i) * 31) + this.periodTimeText.hashCode()) * 31) + this.periodDetailsText.hashCode()) * 31) + this.eventTime.hashCode()) * 31) + this.eventStatus.hashCode()) * 31;
        boolean z2 = this.needUpdateScoreView;
        int hashCode3 = (((hashCode2 + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.generalFields.hashCode()) * 31;
        Integer num = this.kicker;
        return hashCode3 + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        String str = this.team1text;
        String str2 = this.team2text;
        String str3 = this.team1FlagUrl;
        String str4 = this.team2FlagUrl;
        boolean z = this.isPeriodTimeVisible;
        String str5 = this.periodTimeText;
        String str6 = this.periodDetailsText;
        String str7 = this.eventTime;
        EventStatus eventStatus = this.eventStatus;
        boolean z2 = this.needUpdateScoreView;
        GeneralFields generalFields = this.generalFields;
        Integer num = this.kicker;
        return "EventInfoPresentationModel(team1text=" + str + ", team2text=" + str2 + ", team1FlagUrl=" + str3 + ", team2FlagUrl=" + str4 + ", isPeriodTimeVisible=" + z + ", periodTimeText=" + str5 + ", periodDetailsText=" + str6 + ", eventTime=" + str7 + ", eventStatus=" + eventStatus + ", needUpdateScoreView=" + z2 + ", generalFields=" + generalFields + ", kicker=" + num + ")";
    }

    public EventInfoPresentationModel(String team1text, String team2text, String team1FlagUrl, String team2FlagUrl, boolean z, String periodTimeText, String periodDetailsText, String eventTime, EventStatus eventStatus, boolean z2, GeneralFields generalFields, Integer num) {
        Intrinsics.checkNotNullParameter(team1text, "team1text");
        Intrinsics.checkNotNullParameter(team2text, "team2text");
        Intrinsics.checkNotNullParameter(team1FlagUrl, "team1FlagUrl");
        Intrinsics.checkNotNullParameter(team2FlagUrl, "team2FlagUrl");
        Intrinsics.checkNotNullParameter(periodTimeText, "periodTimeText");
        Intrinsics.checkNotNullParameter(periodDetailsText, "periodDetailsText");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(eventStatus, "eventStatus");
        Intrinsics.checkNotNullParameter(generalFields, "generalFields");
        this.team1text = team1text;
        this.team2text = team2text;
        this.team1FlagUrl = team1FlagUrl;
        this.team2FlagUrl = team2FlagUrl;
        this.isPeriodTimeVisible = z;
        this.periodTimeText = periodTimeText;
        this.periodDetailsText = periodDetailsText;
        this.eventTime = eventTime;
        this.eventStatus = eventStatus;
        this.needUpdateScoreView = z2;
        this.generalFields = generalFields;
        this.kicker = num;
    }

    public final String getTeam1text() {
        return this.team1text;
    }

    public final String getTeam2text() {
        return this.team2text;
    }

    public final String getTeam1FlagUrl() {
        return this.team1FlagUrl;
    }

    public final String getTeam2FlagUrl() {
        return this.team2FlagUrl;
    }

    public final boolean isPeriodTimeVisible() {
        return this.isPeriodTimeVisible;
    }

    public final String getPeriodTimeText() {
        return this.periodTimeText;
    }

    public final String getPeriodDetailsText() {
        return this.periodDetailsText;
    }

    public final String getEventTime() {
        return this.eventTime;
    }

    public final EventStatus getEventStatus() {
        return this.eventStatus;
    }

    public final boolean getNeedUpdateScoreView() {
        return this.needUpdateScoreView;
    }

    public final GeneralFields getGeneralFields() {
        return this.generalFields;
    }

    public final Integer getKicker() {
        return this.kicker;
    }
}
