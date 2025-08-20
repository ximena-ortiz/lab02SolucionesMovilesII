package androidx.constraintlayout.compose;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: ConstraintLayoutBaseScope.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/constraintlayout/compose/Wrap;", "", GlobalKt.ARG_DISPLAY_MODE, "", "(I)V", "getMode$compose_release", "()I", "Companion", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class Wrap {
    private final int mode;
    public static final Companion Companion = new Companion(null);
    private static final Wrap None = new Wrap(0);
    private static final Wrap Chain = new Wrap(1);
    private static final Wrap Aligned = new Wrap(2);

    public Wrap(int i) {
        this.mode = i;
    }

    public final int getMode$compose_release() {
        return this.mode;
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/Wrap$Companion;", "", "()V", "Aligned", "Landroidx/constraintlayout/compose/Wrap;", "getAligned", "()Landroidx/constraintlayout/compose/Wrap;", "Chain", "getChain", "None", "getNone", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Wrap getNone() {
            return Wrap.None;
        }

        public final Wrap getChain() {
            return Wrap.Chain;
        }

        public final Wrap getAligned() {
            return Wrap.Aligned;
        }
    }
}
