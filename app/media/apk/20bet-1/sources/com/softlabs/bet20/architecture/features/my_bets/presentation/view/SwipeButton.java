package com.softlabs.bet20.architecture.features.my_bets.presentation.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.Key;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.exoplayer2.ExoPlayer;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.MetricsUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.features.my_bets.presentation.models.AmountStatus;
import com.softlabs.bet20.databinding.ViewSwipeButtonBinding;
import com.softlabs.core.utils.CurrencyUtilKt;
import io.sentry.Session;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
/* compiled from: SwipeButton.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u0019\u001a\u00020\u0018J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\u0006\u0010\u001b\u001a\u00020\u0018J\u0006\u0010\u001c\u001a\u00020\u0018J%\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"¢\u0006\u0002\u0010#J\b\u0010$\u001a\u00020\u0018H\u0002J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0002J\u000e\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020(R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/presentation/view/SwipeButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "animatorSet", "Landroid/animation/AnimatorSet;", "binding", "Lcom/softlabs/bet20/databinding/ViewSwipeButtonBinding;", "initialX", "", "Ljava/lang/Float;", "isRightSide", "", "()Ljava/lang/Boolean;", "setRightSide", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "toDefaultJob", "Lkotlinx/coroutines/Job;", "animateToEnd", "", "animateToStart", "cancelAnimation", "cancelLoadingAnimation", "playLoadingAnimation", "setAmountText", "amount", AppsFlyerProperties.CURRENCY_CODE, "", "amountStatus", "Lcom/softlabs/bet20/architecture/features/my_bets/presentation/models/AmountStatus;", "(Ljava/lang/Float;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/my_bets/presentation/models/AmountStatus;)V", "setButtonToStart", "setColorAmount", "sliding", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SwipeButton extends ConstraintLayout {
    public static final int $stable = 8;
    private AnimatorSet animatorSet;
    private final ViewSwipeButtonBinding binding;
    private Float initialX;
    private Boolean isRightSide;
    private Job toDefaultJob;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeButton(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.view_swipe_button);
        ViewSwipeButtonBinding bind = ViewSwipeButtonBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        TextView textView = bind.cashoutText;
        CharSequence text = bind.cashoutText.getText();
        textView.setText(((Object) text) + " ");
        TextView textView2 = bind.cashoutTextLoader;
        CharSequence text2 = bind.cashoutText.getText();
        textView2.setText(((Object) text2) + " ");
        bind.arrowButton.setX(MetricsUtilsKt.toPix(6.0f));
        bind.doneButton.setX(MetricsUtilsKt.toPix(6.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.view_swipe_button);
        ViewSwipeButtonBinding bind = ViewSwipeButtonBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        TextView textView = bind.cashoutText;
        CharSequence text = bind.cashoutText.getText();
        textView.setText(((Object) text) + " ");
        TextView textView2 = bind.cashoutTextLoader;
        CharSequence text2 = bind.cashoutText.getText();
        textView2.setText(((Object) text2) + " ");
        bind.arrowButton.setX(MetricsUtilsKt.toPix(6.0f));
        bind.doneButton.setX(MetricsUtilsKt.toPix(6.0f));
    }

    public final Boolean isRightSide() {
        return this.isRightSide;
    }

    public final void setRightSide(Boolean bool) {
        this.isRightSide = bool;
    }

    public final void sliding(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = false;
        boolean z2 = event.getX() + ((float) (this.binding.arrowButton.getWidth() / 2)) > ((float) this.binding.buttonContainer.getWidth()) && this.binding.arrowButton.getX() + ((float) (this.binding.arrowButton.getWidth() / 2)) < ((float) this.binding.buttonContainer.getWidth());
        this.isRightSide = Boolean.valueOf(z2);
        if (event.getX() < this.binding.arrowButton.getWidth() / 2 && this.binding.arrowButton.getX() > 0.0f) {
            z = true;
        }
        if (this.initialX == null) {
            this.initialX = Float.valueOf(this.binding.arrowButton.getX());
        }
        float x = event.getX();
        Float f = this.initialX;
        Intrinsics.checkNotNull(f);
        if (x > f.floatValue() + (this.binding.arrowButton.getWidth() / 2) && event.getX() + (this.binding.arrowButton.getWidth() / 2) < this.binding.buttonContainer.getWidth()) {
            this.binding.overlay.setAlpha(event.getX() > ((float) this.binding.buttonContainer.getWidth()) * 0.2f ? ((event.getX() / this.binding.buttonContainer.getWidth()) - 0.2f) * 1.25f : 0.0f);
            this.binding.arrowButton.setX((event.getX() - this.binding.arrowButton.getWidth()) + MetricsUtilsKt.toPix(18.0f));
            this.binding.doneButton.setX((event.getX() - this.binding.arrowButton.getWidth()) + MetricsUtilsKt.toPix(18.0f));
            if (event.getX() > this.binding.buttonContainer.getWidth() * 0.3f && event.getX() < this.binding.buttonContainer.getWidth() * 0.7f) {
                this.binding.arrowButton.setAlpha(1 - ((event.getX() / this.binding.buttonContainer.getWidth()) * 1.4285715f));
                this.binding.doneButton.setAlpha(((event.getX() / this.binding.buttonContainer.getWidth()) - 0.3f) * 2.5f);
            }
        }
        if (z2) {
            animateToEnd();
        }
        if (z) {
            this.binding.arrowButton.setX(MetricsUtilsKt.toPix(6.0f));
            this.binding.doneButton.setX(MetricsUtilsKt.toPix(6.0f));
        }
    }

    public final void animateToStart() {
        cancelAnimation();
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(this.binding.arrowButton.getX(), MetricsUtilsKt.toPix(6.0f));
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.view.SwipeButton$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SwipeButton.animateToStart$lambda$0(SwipeButton.this, ofFloat, valueAnimator);
            }
        });
        final ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.binding.doneButton.getX(), MetricsUtilsKt.toPix(6.0f));
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.view.SwipeButton$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SwipeButton.animateToStart$lambda$1(SwipeButton.this, ofFloat2, valueAnimator);
            }
        });
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.binding.overlay, "alpha", 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.binding.arrowButton, "alpha", 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.binding.doneButton, "alpha", 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.animatorSet = animatorSet;
        animatorSet.playTogether(ofFloat3, ofFloat2, ofFloat, ofFloat4, ofFloat5);
        AnimatorSet animatorSet2 = this.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.setDuration(300L);
        }
        AnimatorSet animatorSet3 = this.animatorSet;
        if (animatorSet3 != null) {
            animatorSet3.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        AnimatorSet animatorSet4 = this.animatorSet;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateToStart$lambda$0(SwipeButton this$0, ValueAnimator valueAnimator, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        AppCompatImageView appCompatImageView = this$0.binding.arrowButton;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        appCompatImageView.setX(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateToStart$lambda$1(SwipeButton this$0, ValueAnimator valueAnimator, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        AppCompatImageView appCompatImageView = this$0.binding.doneButton;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        appCompatImageView.setX(((Float) animatedValue).floatValue());
    }

    private final void animateToEnd() {
        cancelAnimation();
        this.binding.arrowButton.setX((this.binding.buttonContainer.getWidth() - this.binding.arrowButton.getWidth()) + MetricsUtilsKt.toPix(6.0f));
        this.binding.doneButton.setX((this.binding.buttonContainer.getWidth() - this.binding.arrowButton.getWidth()) + MetricsUtilsKt.toPix(6.0f));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.binding.overlay, "alpha", 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.binding.arrowButton, "alpha", 0.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.binding.doneButton, "alpha", 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.animatorSet = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
        AnimatorSet animatorSet2 = this.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.setDuration(300L);
        }
        AnimatorSet animatorSet3 = this.animatorSet;
        if (animatorSet3 != null) {
            animatorSet3.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        AnimatorSet animatorSet4 = this.animatorSet;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    private final void cancelAnimation() {
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet == null || animatorSet == null) {
            return;
        }
        animatorSet.cancel();
    }

    public final void setAmountText(Float f, String currencyCode, AmountStatus amountStatus) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(amountStatus, "amountStatus");
        String formatAmount = CurrencyUtilKt.formatAmount(f, currencyCode);
        this.binding.amountText.setText(formatAmount);
        this.binding.amountTextLoader.setText(formatAmount);
        setColorAmount(amountStatus);
    }

    private final void setColorAmount(AmountStatus amountStatus) {
        Job launch$default;
        if (amountStatus == AmountStatus.NEW_MORE || amountStatus == AmountStatus.OLD_MORE) {
            this.binding.amountText.setTextColor(ContextCompat.getColor(getContext(), amountStatus.getColor()));
            this.binding.amountTextLoader.setTextColor(ContextCompat.getColor(getContext(), amountStatus.getColor()));
            this.binding.imageArrow.setVisibility(0);
            this.binding.imageArrowLoader.setVisibility(0);
            Integer imageArrow = amountStatus.getImageArrow();
            if (imageArrow != null) {
                int intValue = imageArrow.intValue();
                this.binding.imageArrow.setImageDrawable(ContextCompat.getDrawable(getContext(), intValue));
                this.binding.imageArrowLoader.setImageDrawable(ContextCompat.getDrawable(getContext(), intValue));
            }
            Job job = this.toDefaultJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            launch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new SwipeButton$setColorAmount$2(this, null), 3, null);
            this.toDefaultJob = launch$default;
        }
    }

    private final void setButtonToStart() {
        cancelAnimation();
        this.binding.arrowButton.setX(MetricsUtilsKt.toPix(6.0f));
        this.binding.doneButton.setX(MetricsUtilsKt.toPix(6.0f));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.binding.overlay, "alpha", 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.binding.arrowButton, "alpha", 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.binding.doneButton, "alpha", 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.animatorSet = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
        AnimatorSet animatorSet2 = this.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    public final void playLoadingAnimation() {
        this.binding.getRoot().setAlpha(0.5f);
        this.binding.viewGradientHolder.setClipToOutline(true);
        this.binding.viewGradientHolder.setVisibility(0);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.binding.viewGradient, Key.ROTATION, 0.0f, 360.0f);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ofFloat.start();
        setButtonToStart();
    }

    public final void cancelLoadingAnimation() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.binding.viewGradientHolder, "alpha", 0.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.view.SwipeButton$cancelLoadingAnimation$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                ViewSwipeButtonBinding viewSwipeButtonBinding;
                ViewSwipeButtonBinding viewSwipeButtonBinding2;
                ViewSwipeButtonBinding viewSwipeButtonBinding3;
                ViewSwipeButtonBinding viewSwipeButtonBinding4;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                viewSwipeButtonBinding = SwipeButton.this.binding;
                viewSwipeButtonBinding.viewGradientHolder.setVisibility(4);
                viewSwipeButtonBinding2 = SwipeButton.this.binding;
                viewSwipeButtonBinding2.viewGradient.clearAnimation();
                viewSwipeButtonBinding3 = SwipeButton.this.binding;
                viewSwipeButtonBinding3.viewGradientHolder.setAlpha(1.0f);
                viewSwipeButtonBinding4 = SwipeButton.this.binding;
                viewSwipeButtonBinding4.getRoot().setAlpha(1.0f);
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        setButtonToStart();
    }
}
