package androidx.constraintlayout.compose;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MotionLayoutState.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\ba\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Landroidx/constraintlayout/compose/MotionProgress;", "", "currentProgress", "", "getCurrentProgress", "()F", "updateProgress", "", "newProgress", "Companion", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public interface MotionProgress {
    public static final Companion Companion = Companion.$$INSTANCE;

    float getCurrentProgress();

    void updateProgress(float f);

    /* compiled from: MotionLayoutState.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J7\u0010\b\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\f¨\u0006\u0011"}, d2 = {"Landroidx/constraintlayout/compose/MotionProgress$Companion;", "", "()V", "fromMutableState", "Landroidx/constraintlayout/compose/MotionProgress;", "mutableProgress", "Landroidx/compose/runtime/MutableState;", "", "fromState", "progressState", "Landroidx/compose/runtime/State;", "onUpdate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newProgress", "", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final MotionProgress fromMutableState(final MutableState<Float> mutableProgress) {
            Intrinsics.checkNotNullParameter(mutableProgress, "mutableProgress");
            return fromState(mutableProgress, new Function1<Float, Unit>() { // from class: androidx.constraintlayout.compose.MotionProgress$Companion$fromMutableState$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                    invoke(f.floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(float f) {
                    mutableProgress.setValue(Float.valueOf(f));
                }
            });
        }

        public final MotionProgress fromState(final androidx.compose.runtime.State<Float> progressState, final Function1<? super Float, Unit> onUpdate) {
            Intrinsics.checkNotNullParameter(progressState, "progressState");
            Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
            return new MotionProgress() { // from class: androidx.constraintlayout.compose.MotionProgress$Companion$fromState$1
                @Override // androidx.constraintlayout.compose.MotionProgress
                public float getCurrentProgress() {
                    return progressState.getValue().floatValue();
                }

                @Override // androidx.constraintlayout.compose.MotionProgress
                public void updateProgress(float f) {
                    onUpdate.invoke(Float.valueOf(f));
                }
            };
        }
    }
}
