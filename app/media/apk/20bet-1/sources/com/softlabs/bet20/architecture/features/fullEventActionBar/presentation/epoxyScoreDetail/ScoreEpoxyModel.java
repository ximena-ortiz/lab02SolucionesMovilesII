package com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelKt;
import com.softlabs.bet20.databinding.ItemScoreDetailBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ScoreEpoxyModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\rH\u0007J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\rH\u0007J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/epoxyScoreDetail/ScoreEpoxyModel;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "viewBinding", "Lcom/softlabs/bet20/databinding/ItemScoreDetailBinding;", "setBackgroundToFirstTeam", "", "backgroundId", "", "setBackgroundToSecondTeam", "setFirstTeamText", "text", "", "setSecondTeamText", "setTextColorToFirstTeam", "colorId", "setTextColorToSecondTeam", "setTitle", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ScoreEpoxyModel extends LinearLayout {
    public static final int $stable = 8;
    private final ItemScoreDetailBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScoreEpoxyModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        PreMatchAndLeagueModelKt.inflateSelf(this, R.layout.item_score_detail);
        ItemScoreDetailBinding bind = ItemScoreDetailBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.viewBinding = bind;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScoreEpoxyModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        PreMatchAndLeagueModelKt.inflateSelf(this, R.layout.item_score_detail);
        ItemScoreDetailBinding bind = ItemScoreDetailBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.viewBinding = bind;
    }

    public final void setTitle(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.viewBinding.title.setText(text);
    }

    public final void setBackgroundToFirstTeam(int i) {
        this.viewBinding.firstTeam.setBackgroundResource(i);
    }

    public final void setBackgroundToSecondTeam(int i) {
        this.viewBinding.secondTeam.setBackgroundResource(i);
    }

    public final void setFirstTeamText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.viewBinding.firstTeam.setText(text);
    }

    public final void setSecondTeamText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.viewBinding.secondTeam.setText(text);
    }

    public final void setTextColorToFirstTeam(int i) {
        this.viewBinding.firstTeam.setTextColor(getResources().getColor(i));
    }

    public final void setTextColorToSecondTeam(int i) {
        this.viewBinding.secondTeam.setTextColor(getResources().getColor(i));
    }
}
