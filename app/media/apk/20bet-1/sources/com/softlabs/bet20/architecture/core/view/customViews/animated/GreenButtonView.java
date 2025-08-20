package com.softlabs.bet20.architecture.core.view.customViews.animated;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.LayoutAnimatedLoginButtonBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GreenButtonView.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0006\u0010\u0019\u001a\u00020\u0014J\u0006\u0010\u001a\u001a\u00020\u0014J\u0006\u0010\u001b\u001a\u00020\u0014J\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\tJ\u0006\u0010\u001e\u001a\u00020\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/animated/GreenButtonView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animation", "Landroid/animation/ObjectAnimator;", "binding", "Lcom/softlabs/bet20/databinding/LayoutAnimatedLoginButtonBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/LayoutAnimatedLoginButtonBinding;", "isSmall", "", "endAnimation", "", "setAllCapsToFalse", "setClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "setDisabled", "setEnabled", "setSmall", "setText", "resource", "startAnimation", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GreenButtonView extends LinearLayout {
    public static final int $stable = 8;
    private ObjectAnimator animation;
    private final LayoutAnimatedLoginButtonBinding binding;
    private boolean isSmall;

    public final LayoutAnimatedLoginButtonBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GreenButtonView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GreenButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GreenButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutAnimatedLoginButtonBinding inflate = LayoutAnimatedLoginButtonBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public final void setSmall() {
        this.isSmall = true;
        this.binding.actionButton.setBackgroundResource(R.drawable.bg_grad_green_fill_small);
    }

    public final void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.actionButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        this.binding.actionButton.setOnClickListener(listener);
    }

    public final void setEnabled() {
        this.binding.actionButton.setBackgroundResource(this.isSmall ? R.drawable.bg_grad_green_fill_small : R.drawable.bg_grad_green_fill);
        this.binding.actionButton.setEnabled(true);
        this.binding.loginButtonText.setTextColor(ContextCompat.getColor(getContext(), R.color.dtWhite));
        this.binding.loginButtonText.setAlpha(1.0f);
    }

    public final void setDisabled() {
        this.binding.actionButton.setBackgroundResource(R.drawable.bg_button_disabled);
        this.binding.actionButton.setEnabled(false);
        this.binding.loginButtonText.setTextColor(ContextCompat.getColor(getContext(), R.color.dtWhite));
        this.binding.loginButtonText.setAlpha(0.5f);
    }

    public final void setAllCapsToFalse() {
        this.binding.loginButtonText.setAllCaps(false);
    }

    public final void setText(int i) {
        this.binding.loginButtonText.setText(i);
    }

    public final void endAnimation() {
        if (this.animation != null) {
            setEnabled();
            ObjectAnimator objectAnimator = this.animation;
            if (objectAnimator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animation");
                objectAnimator = null;
            }
            objectAnimator.cancel();
            this.binding.viewGradientHolder.setVisibility(4);
        }
    }

    public final void startAnimation() {
        this.binding.actionButton.setEnabled(false);
        this.binding.actionButton.setClipToOutline(true);
        this.binding.actionButton.setBackgroundResource(R.drawable.bg_login_disabled);
        this.binding.viewGradientHolder.setVisibility(0);
        this.binding.loginButtonText.setTextColor(ContextCompat.getColor(getContext(), R.color.dtWhite));
        this.binding.loginButtonText.setAlpha(0.5f);
        ObjectAnimator objectAnimator = null;
        if (this.animation == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.binding.viewGradient, Key.ROTATION, 0.0f, 360.0f);
            Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
            this.animation = ofFloat;
            if (ofFloat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animation");
                ofFloat = null;
            }
            ofFloat.setRepeatCount(-1);
            ObjectAnimator objectAnimator2 = this.animation;
            if (objectAnimator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animation");
                objectAnimator2 = null;
            }
            objectAnimator2.setInterpolator(new LinearInterpolator());
            ObjectAnimator objectAnimator3 = this.animation;
            if (objectAnimator3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animation");
                objectAnimator3 = null;
            }
            objectAnimator3.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
        ObjectAnimator objectAnimator4 = this.animation;
        if (objectAnimator4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
        } else {
            objectAnimator = objectAnimator4;
        }
        objectAnimator.start();
    }
}
