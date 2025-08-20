package com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail;

import android.content.Context;
import android.widget.LinearLayout;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.TypedEpoxyController;
import com.softlabs.bet20.architecture.core.common.utlis.MetricsUtilsKt;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.ScoreDetailPresentationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ScoreDetailsEpoxyController.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014J\u001c\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/epoxyScoreDetail/ScoreDetailsEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ScoreDetailPresentationModel$ScoreDetailDTO;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "buildModels", "", "data", "constructList", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ScoreDetailsEpoxyController extends TypedEpoxyController<List<? extends ScoreDetailPresentationModel.ScoreDetailDTO>> {
    public static final int $stable = 8;
    private final Context context;

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(List<? extends ScoreDetailPresentationModel.ScoreDetailDTO> list) {
        buildModels2((List<ScoreDetailPresentationModel.ScoreDetailDTO>) list);
    }

    public final Context getContext() {
        return this.context;
    }

    public ScoreDetailsEpoxyController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* renamed from: buildModels  reason: avoid collision after fix types in other method */
    protected void buildModels2(List<ScoreDetailPresentationModel.ScoreDetailDTO> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        constructList(list, this.context);
    }

    public final void constructList(final List<ScoreDetailPresentationModel.ScoreDetailDTO> data, final Context context) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        for (Object obj : data) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final ScoreDetailPresentationModel.ScoreDetailDTO scoreDetailDTO = (ScoreDetailPresentationModel.ScoreDetailDTO) obj;
            ScoreEpoxyModelModel_ scoreEpoxyModelModel_ = new ScoreEpoxyModelModel_();
            ScoreEpoxyModelModel_ scoreEpoxyModelModel_2 = scoreEpoxyModelModel_;
            String titleText = scoreDetailDTO.getTitleText();
            scoreEpoxyModelModel_2.mo6833id((CharSequence) ("id" + titleText));
            scoreEpoxyModelModel_2.onBind(new OnModelBoundListener() { // from class: com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreDetailsEpoxyController$$ExternalSyntheticLambda0
                @Override // com.airbnb.epoxy.OnModelBoundListener
                public final void onModelBound(EpoxyModel epoxyModel, Object obj2, int i3) {
                    ScoreDetailsEpoxyController.constructList$lambda$2$lambda$1$lambda$0(data, context, scoreDetailDTO, (ScoreEpoxyModelModel_) epoxyModel, (ScoreEpoxyModel) obj2, i3);
                }
            });
            scoreEpoxyModelModel_2.title((CharSequence) scoreDetailDTO.getTitleText());
            scoreEpoxyModelModel_2.backgroundToFirstTeam(scoreDetailDTO.getFirstTeamBackground());
            scoreEpoxyModelModel_2.backgroundToSecondTeam(scoreDetailDTO.getSecondTeamBackground());
            scoreEpoxyModelModel_2.firstTeamText((CharSequence) scoreDetailDTO.getFirstTeamText());
            scoreEpoxyModelModel_2.secondTeamText((CharSequence) scoreDetailDTO.getSecondTeamText());
            scoreEpoxyModelModel_2.textColorToFirstTeam(scoreDetailDTO.getFirstTeamTextColor());
            scoreEpoxyModelModel_2.textColorToSecondTeam(scoreDetailDTO.getSecondTeamTextColor());
            add(scoreEpoxyModelModel_);
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void constructList$lambda$2$lambda$1$lambda$0(List data, Context context, ScoreDetailPresentationModel.ScoreDetailDTO item, ScoreEpoxyModelModel_ scoreEpoxyModelModel_, ScoreEpoxyModel scoreEpoxyModel, int i) {
        int dpToPx;
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(item, "$item");
        if (data.size() == 1) {
            dpToPx = MetricsUtilsKt.dpToPx(10, context);
        } else if (item.getCountOfDigits() == 2) {
            dpToPx = MetricsUtilsKt.dpToPx(-2, context);
        } else {
            dpToPx = MetricsUtilsKt.dpToPx(8, context);
        }
        scoreEpoxyModel.setLayoutParams(new LinearLayout.LayoutParams((MetricsUtilsKt.spToPx(14.0f, context) * item.getCountOfDigits()) + dpToPx, -1));
    }
}
