package com.softlabs.bet20.architecture.features.fullEventActionBar.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.softlabs.bet20.architecture.core.view.utils.DateAndTimeCombo;
import com.softlabs.bet20.architecture.features.environmentControl.FeaturesControl;
import com.softlabs.bet20.databinding.ViewEventinfoBinding;
import com.softlabs.network.model.response.events.EventStatus;
import com.softlabs.network.model.response.events.MatchStatisticData;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventInfoView.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u001a\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0017\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010\u001bJ\u0012\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/EventInfoView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ViewEventinfoBinding;", "loadData", "", "data", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/EventInfoPresentationModel;", "dateTime", "Lcom/softlabs/bet20/architecture/core/view/utils/DateAndTimeCombo;", "matchTime", "", "refreshResult", "refreshStatus", "eventStatus", "Lcom/softlabs/network/model/response/events/EventStatus;", "setKickerIcon", "kicker", "(Ljava/lang/Integer;)V", "setRedCardsValue", "redCards", "Lcom/softlabs/network/model/response/events/MatchStatisticData;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventInfoView extends FrameLayout {
    public static final int $stable = 8;
    private final ViewEventinfoBinding binding;

    /* compiled from: EventInfoView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EventStatus.values().length];
            try {
                iArr[EventStatus.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EventStatus.ONLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EventStatus.STOPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventInfoView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewEventinfoBinding inflate = ViewEventinfoBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public final void loadData(EventInfoPresentationModel data, DateAndTimeCombo dateTime, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        this.binding.team1textView.setText(data.getTeam1text());
        this.binding.team2textView.setText(data.getTeam2text());
        setRedCardsValue(data.getGeneralFields().getRedCards());
        refreshStatus(data.getEventStatus(), dateTime);
        refreshResult(data, str);
    }

    private final void setRedCardsValue(MatchStatisticData matchStatisticData) {
        Integer away;
        Integer home;
        Integer away2;
        Integer home2;
        if (FeaturesControl.Companion.getRedCardsFutureEnabled()) {
            if (matchStatisticData != null && (home2 = matchStatisticData.getHome()) != null) {
                this.binding.redCardsTeam1.setText(String.valueOf(home2.intValue()));
            }
            if (matchStatisticData != null && (away2 = matchStatisticData.getAway()) != null) {
                this.binding.redCardsTeam2.setText(String.valueOf(away2.intValue()));
            }
            TextView redCardsTeam1 = this.binding.redCardsTeam1;
            Intrinsics.checkNotNullExpressionValue(redCardsTeam1, "redCardsTeam1");
            boolean z = true;
            redCardsTeam1.setVisibility((matchStatisticData != null ? matchStatisticData.getHome() : null) != null && ((home = matchStatisticData.getHome()) == null || home.intValue() != 0) ? 0 : 8);
            TextView redCardsTeam2 = this.binding.redCardsTeam2;
            Intrinsics.checkNotNullExpressionValue(redCardsTeam2, "redCardsTeam2");
            TextView textView = redCardsTeam2;
            if ((matchStatisticData != null ? matchStatisticData.getAway() : null) == null || ((away = matchStatisticData.getAway()) != null && away.intValue() == 0)) {
                z = false;
            }
            textView.setVisibility(z ? 0 : 8);
            return;
        }
        TextView redCardsTeam12 = this.binding.redCardsTeam1;
        Intrinsics.checkNotNullExpressionValue(redCardsTeam12, "redCardsTeam1");
        redCardsTeam12.setVisibility(8);
        TextView redCardsTeam22 = this.binding.redCardsTeam2;
        Intrinsics.checkNotNullExpressionValue(redCardsTeam22, "redCardsTeam2");
        redCardsTeam22.setVisibility(8);
    }

    private final void refreshResult(EventInfoPresentationModel eventInfoPresentationModel, String str) {
        if (eventInfoPresentationModel.getNeedUpdateScoreView()) {
            setKickerIcon(eventInfoPresentationModel.getKicker());
            this.binding.customScoreLayout.updateScoreData(eventInfoPresentationModel.getGeneralFields());
            TextView periodTime = this.binding.periodTime;
            Intrinsics.checkNotNullExpressionValue(periodTime, "periodTime");
            periodTime.setVisibility(eventInfoPresentationModel.isPeriodTimeVisible() ? 0 : 8);
            this.binding.periodTime.setText(str);
            this.binding.periodDetails.setText(eventInfoPresentationModel.getPeriodDetailsText());
            return;
        }
        this.binding.customScoreLayout.setVisibility(8);
    }

    private final void refreshStatus(EventStatus eventStatus, DateAndTimeCombo dateAndTimeCombo) {
        int i = WhenMappings.$EnumSwitchMapping$0[eventStatus.ordinal()];
        if (i == 1) {
            this.binding.periodTime.setVisibility(4);
            this.binding.prematchLayout.setVisibility(0);
            this.binding.prematchTimeTextView.setText(dateAndTimeCombo.getTime());
            this.binding.prematchDateTextView.setText(dateAndTimeCombo.getDate());
            this.binding.customScoreLayout.setVisibility(8);
            this.binding.periodLayout.setVisibility(8);
            this.binding.liveStubView.setVisibility(8);
        } else if (i == 2 || i == 3) {
            this.binding.customScoreLayout.setVisibility(0);
            this.binding.prematchLayout.setVisibility(8);
            this.binding.periodLayout.setVisibility(0);
            this.binding.liveStubView.setVisibility(0);
        } else {
            this.binding.prematchLayout.setVisibility(4);
            this.binding.customScoreLayout.setVisibility(4);
        }
    }

    private final void setKickerIcon(Integer num) {
        if (num != null && num.intValue() == 1) {
            View kicker1View = this.binding.kicker1View;
            Intrinsics.checkNotNullExpressionValue(kicker1View, "kicker1View");
            kicker1View.setVisibility(0);
            View kicker2View = this.binding.kicker2View;
            Intrinsics.checkNotNullExpressionValue(kicker2View, "kicker2View");
            kicker2View.setVisibility(8);
        } else if (num != null && num.intValue() == 2) {
            View kicker1View2 = this.binding.kicker1View;
            Intrinsics.checkNotNullExpressionValue(kicker1View2, "kicker1View");
            kicker1View2.setVisibility(8);
            View kicker2View2 = this.binding.kicker2View;
            Intrinsics.checkNotNullExpressionValue(kicker2View2, "kicker2View");
            kicker2View2.setVisibility(0);
        } else {
            View kicker1View3 = this.binding.kicker1View;
            Intrinsics.checkNotNullExpressionValue(kicker1View3, "kicker1View");
            kicker1View3.setVisibility(8);
            View kicker2View3 = this.binding.kicker2View;
            Intrinsics.checkNotNullExpressionValue(kicker2View3, "kicker2View");
            kicker2View3.setVisibility(8);
        }
    }
}
