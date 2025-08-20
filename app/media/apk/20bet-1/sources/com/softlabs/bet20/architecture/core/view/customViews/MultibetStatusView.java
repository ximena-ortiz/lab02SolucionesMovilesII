package com.softlabs.bet20.architecture.core.view.customViews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.databinding.ViewMultibetStatusesBinding;
import com.softlabs.bet20.model.bet.BetStatus;
import com.softlabs.core.domain.enums.ForecastOutcomeHistoryStatus;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MultibetStatusView.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0014\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0014J\u0014\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00160\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/MultibetStatusView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ViewMultibetStatusesBinding;", "addStatus", "", "background", "alpha", "", "addStatuses", "statuses", "", "addStatusesForecast", "Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MultibetStatusView extends LinearLayout {
    public static final int $stable = 8;
    private final ViewMultibetStatusesBinding binding;

    /* compiled from: MultibetStatusView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ForecastOutcomeHistoryStatus.values().length];
            try {
                iArr[ForecastOutcomeHistoryStatus.WON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ForecastOutcomeHistoryStatus.LOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ForecastOutcomeHistoryStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultibetStatusView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultibetStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultibetStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewMultibetStatusesBinding inflate = ViewMultibetStatusesBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.getRoot().removeAllViews();
    }

    private final void addStatus(int i, float f) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMargins((int) frameLayout.getResources().getDimension(R.dimen.margin2dp), 0, (int) frameLayout.getResources().getDimension(R.dimen.margin2dp), 0);
        layoutParams.weight = 1.0f;
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setBackgroundResource(i);
        frameLayout.setAlpha(f);
        this.binding.getRoot().addView(frameLayout);
    }

    public final void addStatuses(List<Integer> statuses) {
        Intrinsics.checkNotNullParameter(statuses, "statuses");
        this.binding.getRoot().removeAllViews();
        for (Number number : statuses) {
            int intValue = number.intValue();
            if (intValue == BetStatus.WIN.getValue()) {
                addStatus(R.drawable.bg_mybet_won, 1.0f);
            } else if (intValue == BetStatus.LOSE.getValue()) {
                addStatus(R.drawable.bg_mybet_lost, 1.0f);
            } else if (intValue == BetStatus.RETURN.getValue()) {
                addStatus(R.drawable.bg_mybet_return, 1.0f);
            } else if (intValue == BetStatus.OTHER.getValue()) {
                addStatus(R.drawable.bg_background_corner, 0.5f);
            }
        }
    }

    public final void addStatusesForecast(List<? extends ForecastOutcomeHistoryStatus> statuses) {
        Intrinsics.checkNotNullParameter(statuses, "statuses");
        this.binding.getRoot().removeAllViews();
        for (ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus : statuses) {
            int i = WhenMappings.$EnumSwitchMapping$0[forecastOutcomeHistoryStatus.ordinal()];
            if (i == 1) {
                addStatus(R.drawable.forecast_outcome_item_success, 1.0f);
            } else if (i == 2) {
                addStatus(R.drawable.forecast_outcome_item_lose, 1.0f);
            } else if (i == 3) {
                addStatus(R.drawable.forecast_outcome_item_empty, 1.0f);
            }
        }
    }
}
