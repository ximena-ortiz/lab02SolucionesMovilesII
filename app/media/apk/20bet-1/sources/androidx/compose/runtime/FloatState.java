package androidx.compose.runtime;

import kotlin.Metadata;
/* compiled from: SnapshotFloatState.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0012\u0010\u0003\u001a\u00020\u0002X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u00028VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/FloatState;", "Landroidx/compose/runtime/State;", "", "floatValue", "getFloatValue", "()F", "value", "getValue$annotations", "()V", "getValue", "()Ljava/lang/Float;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface FloatState extends State<Float> {
    float getFloatValue();

    @Override // androidx.compose.runtime.State
    Float getValue();

    /* compiled from: SnapshotFloatState.kt */
    /* renamed from: androidx.compose.runtime.FloatState$-CC  reason: invalid class name */
    /* loaded from: classes3.dex */
    public final /* synthetic */ class CC {
        public static /* synthetic */ float access$getValue$jd(FloatState floatState) {
            return $default$getValue(floatState).floatValue();
        }

        public static Float $default$getValue(FloatState _this) {
            return Float.valueOf(_this.getFloatValue());
        }
    }

    /* compiled from: SnapshotFloatState.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void getValue$annotations() {
        }

        @Deprecated
        public static Float getValue(FloatState floatState) {
            return Float.valueOf(CC.access$getValue$jd(floatState));
        }
    }
}
