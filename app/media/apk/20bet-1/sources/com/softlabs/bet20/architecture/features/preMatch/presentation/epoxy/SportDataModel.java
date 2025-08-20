package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

import android.content.Context;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.features.preMatch.data.models.SportsDiscipline;
import com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelKt;
import com.softlabs.bet20.databinding.ItemSportExBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportDataModel.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0010H\u0007J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0016H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/SportDataModel;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "viewBinding", "Lcom/softlabs/bet20/databinding/ItemSportExBinding;", "clickItem", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "isCircleBottom", "isSelected", "", "setData", "sportsDiscipline", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportsDiscipline;", "setIcon", "icon", "", "setShowBotSpacer", "showSpacer", "setTitle", GlobalKt.ARG_TITLE, "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportDataModel extends ConstraintLayout {
    public static final int $stable = 8;
    private final ItemSportExBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportDataModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        PreMatchAndLeagueModelKt.inflateSelf(this, R.layout.item_sport_ex);
        ItemSportExBinding bind = ItemSportExBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.viewBinding = bind;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportDataModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        PreMatchAndLeagueModelKt.inflateSelf(this, R.layout.item_sport_ex);
        ItemSportExBinding bind = ItemSportExBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.viewBinding = bind;
    }

    public final void setTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.viewBinding.sportNameTextView.setText(title);
    }

    public final void setIcon(CharSequence icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        ImageView imageView = this.viewBinding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ImageViewUtilsKt.setAssetsImage(imageView, "sports/" + ((Object) icon) + ".webp");
        ImageView imageView2 = this.viewBinding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
        ImageViewUtilsKt.setImageColor(imageView2, R.color.dtGrayFont);
    }

    public final void clickItem(View.OnClickListener onClickListener) {
        this.viewBinding.rootView.setOnClickListener(onClickListener);
    }

    public final void setData(SportsDiscipline sportsDiscipline) {
        Intrinsics.checkNotNullParameter(sportsDiscipline, "sportsDiscipline");
        if (sportsDiscipline.getCountEventsLive() > 0) {
            this.viewBinding.countLiveTextView.setVisibility(0);
            this.viewBinding.countLiveTextView.setText(String.valueOf(sportsDiscipline.getCountEventsLive()));
        } else {
            this.viewBinding.countLiveTextView.setVisibility(8);
        }
        if (sportsDiscipline.getCountEvents() > 0) {
            this.viewBinding.countTextView.setVisibility(0);
            this.viewBinding.countTextView.setText(String.valueOf(sportsDiscipline.getCountEvents()));
            return;
        }
        this.viewBinding.countTextView.setVisibility(8);
    }

    public final void isCircleBottom(boolean z) {
        if (z) {
            this.viewBinding.cardView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModel$isCircleBottom$1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight() + 20, 20.0f);
                }
            });
            this.viewBinding.cardView.setClipToOutline(true);
            return;
        }
        this.viewBinding.cardView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModel$isCircleBottom$2
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), 20.0f);
            }
        });
        this.viewBinding.cardView.setClipToOutline(true);
    }

    public final void setShowBotSpacer(boolean z) {
        if (z) {
            this.viewBinding.spacer.setVisibility(0);
        } else {
            this.viewBinding.spacer.setVisibility(8);
        }
    }
}
