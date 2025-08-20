package androidx.constraintlayout.compose;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: ConstraintLayoutBaseScope.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/constraintlayout/compose/FlowStyle;", "", TtmlNode.TAG_STYLE, "", "(I)V", "getStyle$compose_release", "()I", "Companion", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class FlowStyle {
    private final int style;
    public static final Companion Companion = new Companion(null);
    private static final FlowStyle Spread = new FlowStyle(0);
    private static final FlowStyle SpreadInside = new FlowStyle(1);
    private static final FlowStyle Packed = new FlowStyle(2);

    public FlowStyle(int i) {
        this.style = i;
    }

    public final int getStyle$compose_release() {
        return this.style;
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/FlowStyle$Companion;", "", "()V", "Packed", "Landroidx/constraintlayout/compose/FlowStyle;", "getPacked", "()Landroidx/constraintlayout/compose/FlowStyle;", "Spread", "getSpread", "SpreadInside", "getSpreadInside", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FlowStyle getSpread() {
            return FlowStyle.Spread;
        }

        public final FlowStyle getSpreadInside() {
            return FlowStyle.SpreadInside;
        }

        public final FlowStyle getPacked() {
            return FlowStyle.Packed;
        }
    }
}
