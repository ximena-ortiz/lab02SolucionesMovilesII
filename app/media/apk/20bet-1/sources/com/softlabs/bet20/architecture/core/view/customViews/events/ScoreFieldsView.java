package com.softlabs.bet20.architecture.core.view.customViews.events;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.databinding.ViewScoreFieldsBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ScoreFieldsView.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0002J\b\u0010\u0017\u001a\u00020\u0010H\u0002R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/events/ScoreFieldsView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ViewScoreFieldsBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/ViewScoreFieldsBinding;", "setInning", "", "player", "setScoreType", "type", "", "setup2xColumnScoreViews", "setup3xColumnScoreView", "setupDefaultScoreViews", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ScoreFieldsView extends LinearLayout {
    public static final int $stable = 8;
    private final ViewScoreFieldsBinding binding;

    public final ViewScoreFieldsBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScoreFieldsView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScoreFieldsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScoreFieldsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewScoreFieldsBinding inflate = ViewScoreFieldsBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public final void setInning(int i) {
        if (i == 1) {
            this.binding.team1CircleImage.setVisibility(0);
            this.binding.team2CircleImage.setVisibility(4);
        } else if (i == 2) {
            this.binding.team2CircleImage.setVisibility(0);
            this.binding.team1CircleImage.setVisibility(4);
        } else {
            this.binding.team1CircleImage.setVisibility(4);
            this.binding.team2CircleImage.setVisibility(4);
        }
    }

    public final void setScoreType(long j) {
        if (j == 3) {
            setup3xColumnScoreView();
            return;
        }
        boolean z = true;
        if (j != 15 && j != 7) {
            z = false;
        }
        if (z) {
            setup2xColumnScoreViews();
        } else if (j == -99) {
            setupDefaultScoreViews();
        } else {
            setupDefaultScoreViews();
        }
    }

    private final void setup3xColumnScoreView() {
        ViewScoreFieldsBinding viewScoreFieldsBinding = this.binding;
        viewScoreFieldsBinding.team1ScoreType.setVisibility(0);
        viewScoreFieldsBinding.team2ScoreType.setVisibility(0);
        viewScoreFieldsBinding.team1MiddleScore.setVisibility(0);
        viewScoreFieldsBinding.team2MiddleScore.setVisibility(0);
        viewScoreFieldsBinding.team1MainScoreView.setBackgroundResource(R.drawable.bg_score_right_top_rounded);
        viewScoreFieldsBinding.team2MainScoreView.setBackgroundResource(R.drawable.bg_score_right_bottom_rounded);
        viewScoreFieldsBinding.team1MiddleScore.setBackgroundResource(R.drawable.bg_score_middle);
        viewScoreFieldsBinding.team2MiddleScore.setBackgroundResource(R.drawable.bg_score_middle);
    }

    private final void setup2xColumnScoreViews() {
        ViewScoreFieldsBinding viewScoreFieldsBinding = this.binding;
        viewScoreFieldsBinding.team1ScoreType.setVisibility(8);
        viewScoreFieldsBinding.team2ScoreType.setVisibility(8);
        viewScoreFieldsBinding.team1MiddleScore.setVisibility(0);
        viewScoreFieldsBinding.team2MiddleScore.setVisibility(0);
        viewScoreFieldsBinding.team1MiddleScore.setBackgroundResource(R.drawable.bg_score_left_top_rounded);
        viewScoreFieldsBinding.team2MiddleScore.setBackgroundResource(R.drawable.bg_score_left_bottom_rounded);
        viewScoreFieldsBinding.team1MainScoreView.setBackgroundResource(R.drawable.bg_score_right_top_rounded);
        viewScoreFieldsBinding.team2MainScoreView.setBackgroundResource(R.drawable.bg_score_right_bottom_rounded);
    }

    private final void setupDefaultScoreViews() {
        ViewScoreFieldsBinding viewScoreFieldsBinding = this.binding;
        viewScoreFieldsBinding.team1ScoreType.setVisibility(8);
        viewScoreFieldsBinding.team2ScoreType.setVisibility(8);
        viewScoreFieldsBinding.team1MiddleScore.setVisibility(8);
        viewScoreFieldsBinding.team2MiddleScore.setVisibility(8);
        viewScoreFieldsBinding.team1MainScoreView.setBackgroundResource(R.drawable.bg_score_all_top_rounded);
        viewScoreFieldsBinding.team2MainScoreView.setBackgroundResource(R.drawable.bg_score_all_bottom_rounded);
    }
}
