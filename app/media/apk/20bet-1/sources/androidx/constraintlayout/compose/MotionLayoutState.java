package androidx.constraintlayout.compose;

import androidx.compose.animation.core.AnimationSpec;
import kotlin.Metadata;
/* compiled from: MotionLayoutState.kt */
@ExperimentalMotionApi
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rH&J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0012\u0010\u0011\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b¨\u0006\u0012"}, d2 = {"Landroidx/constraintlayout/compose/MotionLayoutState;", "", "currentProgress", "", "getCurrentProgress", "()F", "isInDebugMode", "", "()Z", "animateTo", "", "newProgress", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "setDebugMode", "motionDebugFlag", "Landroidx/constraintlayout/compose/MotionLayoutDebugFlags;", "snapTo", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public interface MotionLayoutState {
    void animateTo(float f, AnimationSpec<Float> animationSpec);

    float getCurrentProgress();

    boolean isInDebugMode();

    void setDebugMode(MotionLayoutDebugFlags motionLayoutDebugFlags);

    void snapTo(float f);
}
