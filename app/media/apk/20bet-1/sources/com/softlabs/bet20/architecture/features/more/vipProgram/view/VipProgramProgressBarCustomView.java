package com.softlabs.bet20.architecture.features.more.vipProgram.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.ExoPlayer;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ShadowLayout;
import com.softlabs.bet20.databinding.VipProgramProgressBarViewBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: VipProgramProgressBarCustomView.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\u0006\u0010\u0012\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0010J\u001e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/view/VipProgramProgressBarCustomView;", "Lcom/softlabs/bet20/architecture/core/view/customViews/ShadowLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "animationLoader", "Landroid/animation/ObjectAnimator;", "kotlin.jvm.PlatformType", "binding", "Lcom/softlabs/bet20/databinding/VipProgramProgressBarViewBinding;", "animateProgress", "", "progressValue", "playAnimation", "setMaximumLevel", "setProgress", "total", "loadProgress", "minComPoint", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VipProgramProgressBarCustomView extends ShadowLayout {
    public static final int $stable = 8;
    private ObjectAnimator animationLoader;
    private final VipProgramProgressBarViewBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipProgramProgressBarCustomView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipProgramProgressBarCustomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipProgramProgressBarCustomView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VipProgramProgressBarCustomView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipProgramProgressBarCustomView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        VipProgramProgressBarViewBinding inflate = VipProgramProgressBarViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.animationLoader = ObjectAnimator.ofFloat(inflate.viewGradient, Key.ROTATION, 0.0f, 360.0f);
    }

    public final void setProgress(int i, int i2, int i3) {
        boolean z = true;
        if (i3 + 1 > i2 || i2 >= i) {
            z = false;
        }
        if (z) {
            this.binding.progressBar.setMax(i);
            animateProgress(i2);
        }
    }

    public final void setMaximumLevel() {
        this.binding.progressBar.setMax(100);
        animateProgress(100);
    }

    private final void animateProgress(int i) {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.binding.progressBar, "progress", this.binding.progressBar.getProgress(), i);
        ofInt.setDuration(0L);
        ofInt.start();
    }

    public final void playAnimation() {
        if (this.animationLoader.isRunning()) {
            return;
        }
        this.binding.progressBar.setProgressDrawable(ContextCompat.getDrawable(getContext(), R.drawable.custom_forecast_progressbar_bg_alpha));
        this.binding.viewGradient.setVisibility(0);
        this.binding.viewMask.setVisibility(0);
        this.animationLoader.setRepeatCount(-1);
        this.animationLoader.setInterpolator(new LinearInterpolator());
        this.animationLoader.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        this.animationLoader.start();
    }
}
