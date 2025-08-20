package com.softlabs.bet20.architecture.features.my_bets.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.features.my_bets.domain.map.TeamsScores;
import com.softlabs.bet20.databinding.ViewTeamScoreBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TeamsScoresView.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/presentation/view/TeamsScoresView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ViewTeamScoreBinding;", "oldTeamsScores", "Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;", "setTeamsScores", "", "teamsScores", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TeamsScoresView extends RelativeLayout {
    public static final int $stable = 8;
    private final ViewTeamScoreBinding binding;
    private TeamsScores oldTeamsScores;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamsScoresView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.oldTeamsScores = new TeamsScores(null, null, null, null, 15, null);
        ImageViewUtilsKt.inflateSelf(this, R.layout.view_team_score);
        ViewTeamScoreBinding bind = ViewTeamScoreBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        this.oldTeamsScores = new TeamsScores(null, null, null, null, 15, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamsScoresView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.oldTeamsScores = new TeamsScores(null, null, null, null, 15, null);
        ImageViewUtilsKt.inflateSelf(this, R.layout.view_team_score);
        ViewTeamScoreBinding bind = ViewTeamScoreBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        this.oldTeamsScores = new TeamsScores(null, null, null, null, 15, null);
    }

    public final void setTeamsScores(TeamsScores teamsScores) {
        this.binding.team1ScoreText.setText(teamsScores != null ? teamsScores.getTeam1Score() : null);
        this.binding.team2ScoreText.setText(teamsScores != null ? teamsScores.getTeam2Score() : null);
        if ((teamsScores != null ? teamsScores.getTeam1Color() : null) == null || teamsScores.getTeam2Color() == null) {
            return;
        }
        this.binding.team1ScoreText.setTextColor(ContextCompat.getColor(getContext(), teamsScores.getTeam1Color().intValue()));
        this.binding.team2ScoreText.setTextColor(ContextCompat.getColor(getContext(), teamsScores.getTeam2Color().intValue()));
    }
}
