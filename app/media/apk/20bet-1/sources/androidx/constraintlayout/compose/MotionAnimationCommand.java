package androidx.constraintlayout.compose;

import androidx.compose.animation.core.AnimationSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MotionLayoutState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/constraintlayout/compose/MotionAnimationCommand;", "", "Animate", "Snap", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public interface MotionAnimationCommand {

    /* compiled from: MotionLayoutState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/MotionAnimationCommand$Animate;", "Landroidx/constraintlayout/compose/MotionAnimationCommand;", "newProgress", "", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "(FLandroidx/compose/animation/core/AnimationSpec;)V", "getAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "getNewProgress", "()F", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Animate implements MotionAnimationCommand {
        public static final int $stable = 8;
        private final AnimationSpec<Float> animationSpec;
        private final float newProgress;

        public Animate(float f, AnimationSpec<Float> animationSpec) {
            Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
            this.newProgress = f;
            this.animationSpec = animationSpec;
        }

        public final float getNewProgress() {
            return this.newProgress;
        }

        public final AnimationSpec<Float> getAnimationSpec() {
            return this.animationSpec;
        }
    }

    /* compiled from: MotionLayoutState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/constraintlayout/compose/MotionAnimationCommand$Snap;", "Landroidx/constraintlayout/compose/MotionAnimationCommand;", "newProgress", "", "(F)V", "getNewProgress", "()F", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Snap implements MotionAnimationCommand {
        public static final int $stable = 0;
        private final float newProgress;

        public Snap(float f) {
            this.newProgress = f;
        }

        public final float getNewProgress() {
            return this.newProgress;
        }
    }
}
