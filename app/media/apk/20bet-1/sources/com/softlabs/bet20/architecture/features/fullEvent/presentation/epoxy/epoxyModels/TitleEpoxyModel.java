package com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.Key;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.ShownMarkets;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.Tip;
import com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelKt;
import com.softlabs.bet20.databinding.ItemFullEventGroupEpoxyBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TitleEpoxyModel.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/epoxy/epoxyModels/TitleEpoxyModel;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "viewBinding", "Lcom/softlabs/bet20/databinding/ItemFullEventGroupEpoxyBinding;", "makeCross", "", "shownMarkets", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/ShownMarkets;", "makePlus", "marketShownClick", "setAnimateShownMarketButton", "setTipText", "tip", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/Tip;", "setTitle", GlobalKt.ARG_TITLE, "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TitleEpoxyModel extends ConstraintLayout {
    public static final int $stable = 8;
    private final ItemFullEventGroupEpoxyBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleEpoxyModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        PreMatchAndLeagueModelKt.inflateSelf(this, R.layout.item_full_event_group_epoxy);
        ItemFullEventGroupEpoxyBinding bind = ItemFullEventGroupEpoxyBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.viewBinding = bind;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleEpoxyModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        PreMatchAndLeagueModelKt.inflateSelf(this, R.layout.item_full_event_group_epoxy);
        ItemFullEventGroupEpoxyBinding bind = ItemFullEventGroupEpoxyBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.viewBinding = bind;
    }

    public final void setTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.viewBinding.titleTextView.setText(title);
    }

    public final void setTipText(Tip tip) {
        Intrinsics.checkNotNullParameter(tip, "tip");
        String tipText = tip.getTipText();
        if ((tipText == null || tipText.length() == 0) || !tip.isVisible()) {
            TextView tipTextView = this.viewBinding.tipTextView;
            Intrinsics.checkNotNullExpressionValue(tipTextView, "tipTextView");
            tipTextView.setVisibility(8);
            return;
        }
        TextView tipTextView2 = this.viewBinding.tipTextView;
        Intrinsics.checkNotNullExpressionValue(tipTextView2, "tipTextView");
        tipTextView2.setVisibility(0);
        this.viewBinding.tipTextView.setText(tip.getTipText());
    }

    public final void marketShownClick(final ShownMarkets shownMarkets) {
        Intrinsics.checkNotNullParameter(shownMarkets, "shownMarkets");
        this.viewBinding.root.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TitleEpoxyModel.marketShownClick$lambda$0(ShownMarkets.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void marketShownClick$lambda$0(ShownMarkets shownMarkets, View view) {
        Intrinsics.checkNotNullParameter(shownMarkets, "$shownMarkets");
        Function2<String, String, Unit> animateMarkets = shownMarkets.getAnimateMarkets();
        if (animateMarkets != null) {
            animateMarkets.invoke(shownMarkets.getCategoryTitle(), shownMarkets.getTabName());
        }
    }

    public final void setAnimateShownMarketButton(ShownMarkets shownMarkets) {
        Intrinsics.checkNotNullParameter(shownMarkets, "shownMarkets");
        boolean isMarketsShown = shownMarkets.isMarketsShown();
        if (isMarketsShown) {
            makeCross(shownMarkets);
        } else if (isMarketsShown) {
        } else {
            makePlus(shownMarkets);
        }
    }

    private final void makePlus(final ShownMarkets shownMarkets) {
        if (shownMarkets.isNeedAnimation()) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.viewBinding.isMarketsShown, Key.ROTATION, this.viewBinding.isMarketsShown.getRotation() + 45);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setDuration(300L);
            ofFloat.start();
            Intrinsics.checkNotNull(ofFloat);
            ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModel$makePlus$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ItemFullEventGroupEpoxyBinding itemFullEventGroupEpoxyBinding;
                    ItemFullEventGroupEpoxyBinding itemFullEventGroupEpoxyBinding2;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    itemFullEventGroupEpoxyBinding = TitleEpoxyModel.this.viewBinding;
                    itemFullEventGroupEpoxyBinding.isMarketsShown.setBackgroundResource(R.drawable.ic_plus_full_event);
                    itemFullEventGroupEpoxyBinding2 = TitleEpoxyModel.this.viewBinding;
                    itemFullEventGroupEpoxyBinding2.isMarketsShown.setRotation(0.0f);
                    Function0<Unit> clearMarkets = shownMarkets.getClearMarkets();
                    if (clearMarkets != null) {
                        clearMarkets.invoke();
                    }
                }
            });
            return;
        }
        this.viewBinding.isMarketsShown.setBackgroundResource(shownMarkets.getImage());
    }

    private final void makeCross(final ShownMarkets shownMarkets) {
        if (shownMarkets.isNeedAnimation()) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.viewBinding.isMarketsShown, Key.ROTATION, this.viewBinding.isMarketsShown.getRotation() - 45);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setDuration(300L);
            ofFloat.start();
            Intrinsics.checkNotNull(ofFloat);
            ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModel$makeCross$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ItemFullEventGroupEpoxyBinding itemFullEventGroupEpoxyBinding;
                    ItemFullEventGroupEpoxyBinding itemFullEventGroupEpoxyBinding2;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    itemFullEventGroupEpoxyBinding = TitleEpoxyModel.this.viewBinding;
                    itemFullEventGroupEpoxyBinding.isMarketsShown.setBackgroundResource(R.drawable.ic_cross_full_event);
                    itemFullEventGroupEpoxyBinding2 = TitleEpoxyModel.this.viewBinding;
                    itemFullEventGroupEpoxyBinding2.isMarketsShown.setRotation(0.0f);
                    Function0<Unit> clearMarkets = shownMarkets.getClearMarkets();
                    if (clearMarkets != null) {
                        clearMarkets.invoke();
                    }
                }
            });
            return;
        }
        this.viewBinding.isMarketsShown.setBackgroundResource(shownMarkets.getImage());
    }
}
