package androidx.constraintlayout.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.constraintlayout.compose.MotionAnimationCommand;
import androidx.constraintlayout.motion.widget.Key;
import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
/* compiled from: MotionLayoutState.kt */
@ExperimentalMotionApi
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00032\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030%H\u0016J\u0010\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0005H\u0016J\u0010\u0010(\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003H\u0016R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00058@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u00020\u001d8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010 ¨\u0006)"}, d2 = {"Landroidx/constraintlayout/compose/MotionLayoutStateImpl;", "Landroidx/constraintlayout/compose/MotionLayoutState;", "initialProgress", "", "initialDebugMode", "Landroidx/constraintlayout/compose/MotionLayoutDebugFlags;", "motionCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "(FLandroidx/constraintlayout/compose/MotionLayoutDebugFlags;Lkotlinx/coroutines/CoroutineScope;)V", "animatableProgress", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", AppsFlyerProperties.CHANNEL, "Lkotlinx/coroutines/channels/Channel;", "Landroidx/constraintlayout/compose/MotionAnimationCommand;", "currentProgress", "getCurrentProgress", "()F", "debugMode", "getDebugMode$annotations", "()V", "getDebugMode", "()Landroidx/constraintlayout/compose/MotionLayoutDebugFlags;", "debugModeState", "Landroidx/compose/runtime/MutableState;", "isInDebugMode", "", "()Z", Key.MOTIONPROGRESS, "Landroidx/constraintlayout/compose/MotionProgress;", "getMotionProgress$annotations", "getMotionProgress", "()Landroidx/constraintlayout/compose/MotionProgress;", "animateTo", "", "newProgress", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "setDebugMode", "motionDebugFlag", "snapTo", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class MotionLayoutStateImpl implements MotionLayoutState {
    private final Animatable<Float, AnimationVector1D> animatableProgress;
    private final Channel<MotionAnimationCommand> channel;
    private final MutableState<MotionLayoutDebugFlags> debugModeState;
    private final CoroutineScope motionCoroutineScope;
    private final MotionProgress motionProgress;

    public static /* synthetic */ void getDebugMode$annotations() {
    }

    public static /* synthetic */ void getMotionProgress$annotations() {
    }

    public MotionLayoutStateImpl(float f, MotionLayoutDebugFlags initialDebugMode, CoroutineScope motionCoroutineScope) {
        MutableState<MotionLayoutDebugFlags> mutableStateOf$default;
        Intrinsics.checkNotNullParameter(initialDebugMode, "initialDebugMode");
        Intrinsics.checkNotNullParameter(motionCoroutineScope, "motionCoroutineScope");
        this.motionCoroutineScope = motionCoroutineScope;
        Animatable<Float, AnimationVector1D> Animatable$default = AnimatableKt.Animatable$default(f, 0.0f, 2, null);
        this.animatableProgress = Animatable$default;
        Channel<MotionAnimationCommand> Channel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        BuildersKt__Builders_commonKt.launch$default(motionCoroutineScope, null, null, new MotionLayoutStateImpl$channel$1$1(Channel$default, this, null), 3, null);
        this.channel = Channel$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(initialDebugMode, null, 2, null);
        this.debugModeState = mutableStateOf$default;
        this.motionProgress = MotionProgress.Companion.fromState(Animatable$default.asState(), new MotionLayoutStateImpl$motionProgress$1(this));
    }

    public final MotionLayoutDebugFlags getDebugMode() {
        return this.debugModeState.getValue();
    }

    public final MotionProgress getMotionProgress() {
        return this.motionProgress;
    }

    @Override // androidx.constraintlayout.compose.MotionLayoutState
    public float getCurrentProgress() {
        return this.animatableProgress.getValue().floatValue();
    }

    @Override // androidx.constraintlayout.compose.MotionLayoutState
    public boolean isInDebugMode() {
        return this.debugModeState.getValue() == MotionLayoutDebugFlags.SHOW_ALL;
    }

    @Override // androidx.constraintlayout.compose.MotionLayoutState
    public void setDebugMode(MotionLayoutDebugFlags motionDebugFlag) {
        Intrinsics.checkNotNullParameter(motionDebugFlag, "motionDebugFlag");
        this.debugModeState.setValue(motionDebugFlag);
    }

    @Override // androidx.constraintlayout.compose.MotionLayoutState
    public void snapTo(float f) {
        this.channel.mo5966trySendJP2dKIU(new MotionAnimationCommand.Snap(f));
    }

    @Override // androidx.constraintlayout.compose.MotionLayoutState
    public void animateTo(float f, AnimationSpec<Float> animationSpec) {
        Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
        this.channel.mo5966trySendJP2dKIU(new MotionAnimationCommand.Animate(f, animationSpec));
    }
}
