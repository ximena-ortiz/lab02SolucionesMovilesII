package com.softlabs.bet20.architecture.features.fullEventActionBar.presentation;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.GeneralFields;
import com.softlabs.bet20.architecture.features.fullEventActionBar.domain.MapToPresentationKt;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.ScoreDetailPresentationModel;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreDetailsEpoxyController;
import com.softlabs.bet20.databinding.ViewScoreDefaultBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DetailScoreView.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!H\u0002J\u000e\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/DetailScoreView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ViewScoreDefaultBinding;", "controllerMain", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/epoxyScoreDetail/ScoreDetailsEpoxyController;", "controllerSub", "isNavOpen", "", "alphaAnimation", "Landroid/animation/ValueAnimator;", "fromAlpha", "", "toAlpha", "setCurrentScoreBackground", "", "sportType", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ScoreDetailPresentationModel$SportType;", "setTennisTotal", "isCurrentPeriodLayoutVisible", "teamsScore", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ScoreDetailPresentationModel$TeamsScore;", "updateScore", "data", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ScoreDetailPresentationModel;", "updateScoreData", "generalFields", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/GeneralFields;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DetailScoreView extends LinearLayout {
    public static final int $stable = 8;
    private final ViewScoreDefaultBinding binding;
    private final ScoreDetailsEpoxyController controllerMain;
    private final ScoreDetailsEpoxyController controllerSub;
    private boolean isNavOpen;

    /* compiled from: DetailScoreView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScoreDetailPresentationModel.SportType.values().length];
            try {
                iArr[ScoreDetailPresentationModel.SportType.TENNIS_LIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScoreDetailPresentationModel.SportType.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DetailScoreView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DetailScoreView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailScoreView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewScoreDefaultBinding inflate = ViewScoreDefaultBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ScoreDetailsEpoxyController scoreDetailsEpoxyController = new ScoreDetailsEpoxyController(context2);
        this.controllerMain = scoreDetailsEpoxyController;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        ScoreDetailsEpoxyController scoreDetailsEpoxyController2 = new ScoreDetailsEpoxyController(context3);
        this.controllerSub = scoreDetailsEpoxyController2;
        inflate.recyclerViewScoreMain.setController(scoreDetailsEpoxyController);
        inflate.recyclerViewScoreSub.setController(scoreDetailsEpoxyController2);
    }

    private final void updateScore(final ScoreDetailPresentationModel scoreDetailPresentationModel) {
        this.binding.team1TotalScoreView.setText(scoreDetailPresentationModel.getTotalScore().getTeam1());
        this.binding.team2TotalScoreView.setText(scoreDetailPresentationModel.getTotalScore().getTeam2());
        this.binding.backgroundTeam1.setBackgroundResource(scoreDetailPresentationModel.getTeam1TotalScoreBackground());
        this.binding.backgroundTeam2.setBackgroundResource(scoreDetailPresentationModel.getTeam2TotalScoreBackground());
        this.binding.navigationImageView.setImageResource(scoreDetailPresentationModel.getNavigationImage());
        int i = WhenMappings.$EnumSwitchMapping$0[scoreDetailPresentationModel.getSportType().ordinal()];
        if (i == 1) {
            setCurrentScoreBackground(scoreDetailPresentationModel.getSportType());
            setTennisTotal(scoreDetailPresentationModel.isCurrentPeriodLayoutVisible(), scoreDetailPresentationModel.getTennisTotal());
        } else if (i == 2) {
            setCurrentScoreBackground(scoreDetailPresentationModel.getSportType());
        }
        this.binding.hCurrent.setText(scoreDetailPresentationModel.getHCurrentText());
        this.binding.t1Current.setText(scoreDetailPresentationModel.getCurrentScore().getTeam1());
        this.binding.t2Current.setText(scoreDetailPresentationModel.getCurrentScore().getTeam2());
        LinearLayout currentPeriodLayout = this.binding.currentPeriodLayout;
        Intrinsics.checkNotNullExpressionValue(currentPeriodLayout, "currentPeriodLayout");
        currentPeriodLayout.setVisibility(scoreDetailPresentationModel.isCurrentPeriodLayoutVisible() ? 0 : 8);
        ImageView navigationImageView = this.binding.navigationImageView;
        Intrinsics.checkNotNullExpressionValue(navigationImageView, "navigationImageView");
        navigationImageView.setVisibility(scoreDetailPresentationModel.isNavigationImageVisible() ? 0 : 8);
        this.controllerMain.setData(scoreDetailPresentationModel.getScoreDetailDTOMain());
        this.controllerSub.setData(scoreDetailPresentationModel.getScoreDetailDTOSub());
        this.binding.navigationImageView.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.DetailScoreView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DetailScoreView.updateScore$lambda$0(DetailScoreView.this, scoreDetailPresentationModel, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateScore$lambda$0(DetailScoreView this$0, ScoreDetailPresentationModel data, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(data, "$data");
        boolean z = !this$0.isNavOpen;
        this$0.isNavOpen = z;
        if (z) {
            this$0.alphaAnimation(0.0f, 1.0f).start();
            this$0.binding.recyclerViewScoreSub.setVisibility(0);
            this$0.binding.recyclerViewScoreMain.setVisibility(8);
        } else {
            this$0.alphaAnimation(1.0f, 0.0f).start();
            this$0.binding.recyclerViewScoreSub.setVisibility(8);
            this$0.binding.recyclerViewScoreMain.setVisibility(0);
        }
        this$0.updateScoreData(data.getGeneralFields());
    }

    private final void setCurrentScoreBackground(ScoreDetailPresentationModel.SportType sportType) {
        LinearLayout totalTennisLayout = this.binding.totalTennisLayout;
        Intrinsics.checkNotNullExpressionValue(totalTennisLayout, "totalTennisLayout");
        totalTennisLayout.setVisibility(sportType.isTotalTennisLayoutVisible() ? 0 : 8);
        this.binding.t1Current.setBackgroundResource(sportType.getT1CurrentBackground());
        this.binding.t2Current.setBackgroundResource(sportType.getT2CurrentBackground());
    }

    private final void setTennisTotal(boolean z, ScoreDetailPresentationModel.TeamsScore teamsScore) {
        if (z) {
            this.binding.t1TennisTotal.setBackgroundResource(R.drawable.bg_score_roundedright_curr_dark);
            this.binding.t2TennisTotal.setBackgroundResource(R.drawable.bg_score_roundedright_curr_dark);
        } else {
            this.binding.t1TennisTotal.setBackgroundResource(R.drawable.bg_score_rounded_curr_dark);
            this.binding.t2TennisTotal.setBackgroundResource(R.drawable.bg_score_rounded_curr_dark);
        }
        this.binding.t1TennisTotal.setText(teamsScore.getTeam1());
        this.binding.t2TennisTotal.setText(teamsScore.getTeam2());
    }

    public final void updateScoreData(GeneralFields generalFields) {
        Intrinsics.checkNotNullParameter(generalFields, "generalFields");
        updateScore(MapToPresentationKt.mapToPresentationScoreDetails(generalFields, this.isNavOpen));
    }

    private final ValueAnimator alphaAnimation(float f, float f2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.DetailScoreView$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DetailScoreView.alphaAnimation$lambda$1(DetailScoreView.this, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(ofFloat);
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void alphaAnimation$lambda$1(DetailScoreView this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.binding.recyclerViewScoreSub.setAlpha(((Float) animatedValue).floatValue());
    }
}
