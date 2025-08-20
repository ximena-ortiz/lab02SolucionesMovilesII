package androidx.constraintlayout.compose;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.helpers.BarrierReference;
import androidx.constraintlayout.core.state.helpers.FlowReference;
import androidx.constraintlayout.core.state.helpers.GuidelineReference;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConstraintLayoutBaseScope.kt */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000e\b'\u0018\u00002\u00020\u0001:\u0003mnoB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000fJ'\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u001aJ'\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u001c2\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u001aJ'\u0010\u0015\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u001e2\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u001aJ1\u0010\u001f\u001a\u00020 2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#2\b\b\u0002\u0010$\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b&\u0010'J1\u0010(\u001a\u00020 2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#2\b\b\u0002\u0010$\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010'J1\u0010*\u001a\u00020+2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#2\b\b\u0002\u0010$\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b,\u0010-J1\u0010.\u001a\u00020 2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#2\b\b\u0002\u0010$\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b/\u0010'JÁ\u0001\u00100\u001a\u00020\u00182\u0016\u0010!\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010#0\"\"\u0004\u0018\u00010#2\b\b\u0002\u00101\u001a\u0002022\b\b\u0002\u00103\u001a\u00020%2\b\b\u0002\u00104\u001a\u00020%2\b\b\u0002\u00105\u001a\u00020\u00042\b\b\u0002\u00106\u001a\u00020%2\b\b\u0002\u00107\u001a\u00020%2\b\b\u0002\u00108\u001a\u00020%2\b\b\u0002\u00109\u001a\u00020%2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020?2\b\b\u0002\u0010@\u001a\u00020A2\b\b\u0002\u0010B\u001a\u00020A2\b\b\u0002\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020Dø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bF\u0010GJ\u00ad\u0001\u00100\u001a\u00020\u00182\u0016\u0010!\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010#0\"\"\u0004\u0018\u00010#2\b\b\u0002\u00101\u001a\u0002022\b\b\u0002\u00103\u001a\u00020%2\b\b\u0002\u00104\u001a\u00020%2\b\b\u0002\u00105\u001a\u00020\u00042\b\b\u0002\u0010H\u001a\u00020%2\b\b\u0002\u0010I\u001a\u00020%2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020?2\b\b\u0002\u0010@\u001a\u00020A2\b\b\u0002\u0010B\u001a\u00020A2\b\b\u0002\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020Dø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bJ\u0010KJ£\u0001\u00100\u001a\u00020\u00182\u0016\u0010!\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010#0\"\"\u0004\u0018\u00010#2\b\b\u0002\u00101\u001a\u0002022\b\b\u0002\u00103\u001a\u00020%2\b\b\u0002\u00104\u001a\u00020%2\b\b\u0002\u00105\u001a\u00020\u00042\b\b\u0002\u0010L\u001a\u00020%2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020?2\b\b\u0002\u0010@\u001a\u00020A2\b\b\u0002\u0010B\u001a\u00020A2\b\b\u0002\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020Dø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bM\u0010NJ\u001b\u0010O\u001a\u00020 2\u0006\u0010P\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bQ\u0010RJ\u000e\u0010O\u001a\u00020 2\u0006\u0010S\u001a\u00020AJ\u001b\u0010T\u001a\u00020 2\u0006\u0010P\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bU\u0010RJ\u000e\u0010T\u001a\u00020 2\u0006\u0010S\u001a\u00020AJ\u001b\u0010V\u001a\u00020+2\u0006\u0010P\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bW\u0010XJ\u000e\u0010V\u001a\u00020+2\u0006\u0010S\u001a\u00020AJ\u001b\u0010Y\u001a\u00020 2\u0006\u0010P\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bZ\u0010RJ\u000e\u0010Y\u001a\u00020 2\u0006\u0010S\u001a\u00020AJ\u001b\u0010[\u001a\u00020 2\u0006\u0010P\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\\\u0010RJ\u000e\u0010[\u001a\u00020 2\u0006\u0010S\u001a\u00020AJ\u001b\u0010]\u001a\u00020+2\u0006\u0010P\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b^\u0010XJ\u000e\u0010]\u001a\u00020+2\u0006\u0010S\u001a\u00020AJ\b\u0010_\u001a\u00020\u0004H\u0002J)\u0010`\u001a\u00020\u001c2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#2\b\b\u0002\u0010a\u001a\u00020b¢\u0006\u0002\u0010cJ1\u0010d\u001a\u00020 2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#2\b\b\u0002\u0010$\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\be\u0010'J1\u0010f\u001a\u00020+2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#2\b\b\u0002\u0010$\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bg\u0010-J)\u0010h\u001a\u00020\u001e2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#2\b\b\u0002\u0010a\u001a\u00020b¢\u0006\u0002\u0010iJ\b\u0010j\u001a\u00020\u0010H\u0016J\u0010\u0010k\u001a\u00020\u00102\u0006\u0010l\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0\rX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006p"}, d2 = {"Landroidx/constraintlayout/compose/ConstraintLayoutBaseScope;", "", "()V", "HelpersStartId", "", "helperId", "helpersHashCode", "getHelpersHashCode$annotations", "getHelpersHashCode", "()I", "setHelpersHashCode", "(I)V", "tasks", "", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/State;", "", "getTasks", "()Ljava/util/List;", "applyTo", "state", "constrain", "Landroidx/constraintlayout/compose/ConstrainScope;", "ref", "Landroidx/constraintlayout/compose/ConstrainedLayoutReference;", "constrainBlock", "Lkotlin/ExtensionFunctionType;", "Landroidx/constraintlayout/compose/HorizontalChainScope;", "Landroidx/constraintlayout/compose/HorizontalChainReference;", "Landroidx/constraintlayout/compose/VerticalChainScope;", "Landroidx/constraintlayout/compose/VerticalChainReference;", "createAbsoluteLeftBarrier", "Landroidx/constraintlayout/compose/ConstraintLayoutBaseScope$VerticalAnchor;", "elements", "", "Landroidx/constraintlayout/compose/LayoutReference;", "margin", "Landroidx/compose/ui/unit/Dp;", "createAbsoluteLeftBarrier-3ABfNKs", "([Landroidx/constraintlayout/compose/LayoutReference;F)Landroidx/constraintlayout/compose/ConstraintLayoutBaseScope$VerticalAnchor;", "createAbsoluteRightBarrier", "createAbsoluteRightBarrier-3ABfNKs", "createBottomBarrier", "Landroidx/constraintlayout/compose/ConstraintLayoutBaseScope$HorizontalAnchor;", "createBottomBarrier-3ABfNKs", "([Landroidx/constraintlayout/compose/LayoutReference;F)Landroidx/constraintlayout/compose/ConstraintLayoutBaseScope$HorizontalAnchor;", "createEndBarrier", "createEndBarrier-3ABfNKs", "createFlow", "flowVertically", "", "verticalGap", "horizontalGap", "maxElement", "paddingLeft", "paddingTop", "paddingRight", "paddingBottom", "wrapMode", "Landroidx/constraintlayout/compose/Wrap;", "verticalAlign", "Landroidx/constraintlayout/compose/VerticalAlign;", "horizontalAlign", "Landroidx/constraintlayout/compose/HorizontalAlign;", "horizontalFlowBias", "", "verticalFlowBias", "verticalStyle", "Landroidx/constraintlayout/compose/FlowStyle;", "horizontalStyle", "createFlow-Fgo90cY", "([Landroidx/constraintlayout/compose/LayoutReference;ZFFIFFFFLandroidx/constraintlayout/compose/Wrap;Landroidx/constraintlayout/compose/VerticalAlign;Landroidx/constraintlayout/compose/HorizontalAlign;FFLandroidx/constraintlayout/compose/FlowStyle;Landroidx/constraintlayout/compose/FlowStyle;)Landroidx/constraintlayout/compose/ConstrainedLayoutReference;", "paddingHorizontal", "paddingVertical", "createFlow-6oEtc9w", "([Landroidx/constraintlayout/compose/LayoutReference;ZFFIFFLandroidx/constraintlayout/compose/Wrap;Landroidx/constraintlayout/compose/VerticalAlign;Landroidx/constraintlayout/compose/HorizontalAlign;FFLandroidx/constraintlayout/compose/FlowStyle;Landroidx/constraintlayout/compose/FlowStyle;)Landroidx/constraintlayout/compose/ConstrainedLayoutReference;", "padding", "createFlow-IkjhEj4", "([Landroidx/constraintlayout/compose/LayoutReference;ZFFIFLandroidx/constraintlayout/compose/Wrap;Landroidx/constraintlayout/compose/VerticalAlign;Landroidx/constraintlayout/compose/HorizontalAlign;FFLandroidx/constraintlayout/compose/FlowStyle;Landroidx/constraintlayout/compose/FlowStyle;)Landroidx/constraintlayout/compose/ConstrainedLayoutReference;", "createGuidelineFromAbsoluteLeft", TypedValues.CycleType.S_WAVE_OFFSET, "createGuidelineFromAbsoluteLeft-0680j_4", "(F)Landroidx/constraintlayout/compose/ConstraintLayoutBaseScope$VerticalAnchor;", "fraction", "createGuidelineFromAbsoluteRight", "createGuidelineFromAbsoluteRight-0680j_4", "createGuidelineFromBottom", "createGuidelineFromBottom-0680j_4", "(F)Landroidx/constraintlayout/compose/ConstraintLayoutBaseScope$HorizontalAnchor;", "createGuidelineFromEnd", "createGuidelineFromEnd-0680j_4", "createGuidelineFromStart", "createGuidelineFromStart-0680j_4", "createGuidelineFromTop", "createGuidelineFromTop-0680j_4", "createHelperId", "createHorizontalChain", "chainStyle", "Landroidx/constraintlayout/compose/ChainStyle;", "([Landroidx/constraintlayout/compose/LayoutReference;Landroidx/constraintlayout/compose/ChainStyle;)Landroidx/constraintlayout/compose/HorizontalChainReference;", "createStartBarrier", "createStartBarrier-3ABfNKs", "createTopBarrier", "createTopBarrier-3ABfNKs", "createVerticalChain", "([Landroidx/constraintlayout/compose/LayoutReference;Landroidx/constraintlayout/compose/ChainStyle;)Landroidx/constraintlayout/compose/VerticalChainReference;", "reset", "updateHelpersHashCode", "value", "BaselineAnchor", "HorizontalAnchor", "VerticalAnchor", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public abstract class ConstraintLayoutBaseScope {
    public static final int $stable = 8;
    private int helpersHashCode;
    private final List<Function1<State, Unit>> tasks = new ArrayList();
    private final int HelpersStartId = 1000;
    private int helperId = 1000;

    public static /* synthetic */ void getHelpersHashCode$annotations() {
    }

    protected final List<Function1<State, Unit>> getTasks() {
        return this.tasks;
    }

    public final void applyTo(State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator<T> it = this.tasks.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(state);
        }
    }

    public void reset() {
        this.tasks.clear();
        this.helperId = this.HelpersStartId;
        this.helpersHashCode = 0;
    }

    public final int getHelpersHashCode() {
        return this.helpersHashCode;
    }

    public final void setHelpersHashCode(int i) {
        this.helpersHashCode = i;
    }

    private final void updateHelpersHashCode(int i) {
        this.helpersHashCode = ((this.helpersHashCode * 1009) + i) % 1000000007;
    }

    private final int createHelperId() {
        int i = this.helperId;
        this.helperId = i + 1;
        return i;
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u0001HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0004HÀ\u0003¢\u0006\u0002\b\u0011J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/ConstraintLayoutBaseScope$VerticalAnchor;", "", "id", FirebaseAnalytics.Param.INDEX, "", TypedValues.Custom.S_REFERENCE, "Landroidx/constraintlayout/compose/LayoutReference;", "(Ljava/lang/Object;ILandroidx/constraintlayout/compose/LayoutReference;)V", "getId$compose_release", "()Ljava/lang/Object;", "getIndex$compose_release", "()I", "getReference", "()Landroidx/constraintlayout/compose/LayoutReference;", "component1", "component1$compose_release", "component2", "component2$compose_release", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class VerticalAnchor {
        private final Object id;
        private final int index;
        private final LayoutReference reference;

        public static /* synthetic */ VerticalAnchor copy$default(VerticalAnchor verticalAnchor, Object obj, int i, LayoutReference layoutReference, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = verticalAnchor.id;
            }
            if ((i2 & 2) != 0) {
                i = verticalAnchor.index;
            }
            if ((i2 & 4) != 0) {
                layoutReference = verticalAnchor.reference;
            }
            return verticalAnchor.copy(obj, i, layoutReference);
        }

        public final Object component1$compose_release() {
            return this.id;
        }

        public final int component2$compose_release() {
            return this.index;
        }

        public final LayoutReference component3() {
            return this.reference;
        }

        public final VerticalAnchor copy(Object id, int i, LayoutReference reference) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(reference, "reference");
            return new VerticalAnchor(id, i, reference);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VerticalAnchor) {
                VerticalAnchor verticalAnchor = (VerticalAnchor) obj;
                return Intrinsics.areEqual(this.id, verticalAnchor.id) && this.index == verticalAnchor.index && Intrinsics.areEqual(this.reference, verticalAnchor.reference);
            }
            return false;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.index) * 31) + this.reference.hashCode();
        }

        public String toString() {
            return "VerticalAnchor(id=" + this.id + ", index=" + this.index + ", reference=" + this.reference + ')';
        }

        public VerticalAnchor(Object id, int i, LayoutReference reference) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(reference, "reference");
            this.id = id;
            this.index = i;
            this.reference = reference;
        }

        public final Object getId$compose_release() {
            return this.id;
        }

        public final int getIndex$compose_release() {
            return this.index;
        }

        public final LayoutReference getReference() {
            return this.reference;
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u0001HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0004HÀ\u0003¢\u0006\u0002\b\u0011J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/ConstraintLayoutBaseScope$HorizontalAnchor;", "", "id", FirebaseAnalytics.Param.INDEX, "", TypedValues.Custom.S_REFERENCE, "Landroidx/constraintlayout/compose/LayoutReference;", "(Ljava/lang/Object;ILandroidx/constraintlayout/compose/LayoutReference;)V", "getId$compose_release", "()Ljava/lang/Object;", "getIndex$compose_release", "()I", "getReference", "()Landroidx/constraintlayout/compose/LayoutReference;", "component1", "component1$compose_release", "component2", "component2$compose_release", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class HorizontalAnchor {
        private final Object id;
        private final int index;
        private final LayoutReference reference;

        public static /* synthetic */ HorizontalAnchor copy$default(HorizontalAnchor horizontalAnchor, Object obj, int i, LayoutReference layoutReference, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = horizontalAnchor.id;
            }
            if ((i2 & 2) != 0) {
                i = horizontalAnchor.index;
            }
            if ((i2 & 4) != 0) {
                layoutReference = horizontalAnchor.reference;
            }
            return horizontalAnchor.copy(obj, i, layoutReference);
        }

        public final Object component1$compose_release() {
            return this.id;
        }

        public final int component2$compose_release() {
            return this.index;
        }

        public final LayoutReference component3() {
            return this.reference;
        }

        public final HorizontalAnchor copy(Object id, int i, LayoutReference reference) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(reference, "reference");
            return new HorizontalAnchor(id, i, reference);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof HorizontalAnchor) {
                HorizontalAnchor horizontalAnchor = (HorizontalAnchor) obj;
                return Intrinsics.areEqual(this.id, horizontalAnchor.id) && this.index == horizontalAnchor.index && Intrinsics.areEqual(this.reference, horizontalAnchor.reference);
            }
            return false;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.index) * 31) + this.reference.hashCode();
        }

        public String toString() {
            return "HorizontalAnchor(id=" + this.id + ", index=" + this.index + ", reference=" + this.reference + ')';
        }

        public HorizontalAnchor(Object id, int i, LayoutReference reference) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(reference, "reference");
            this.id = id;
            this.index = i;
            this.reference = reference;
        }

        public final Object getId$compose_release() {
            return this.id;
        }

        public final int getIndex$compose_release() {
            return this.index;
        }

        public final LayoutReference getReference() {
            return this.reference;
        }
    }

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\n\u001a\u00020\u0001HÀ\u0003¢\u0006\u0002\b\u000bJ\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Landroidx/constraintlayout/compose/ConstraintLayoutBaseScope$BaselineAnchor;", "", "id", TypedValues.Custom.S_REFERENCE, "Landroidx/constraintlayout/compose/LayoutReference;", "(Ljava/lang/Object;Landroidx/constraintlayout/compose/LayoutReference;)V", "getId$compose_release", "()Ljava/lang/Object;", "getReference", "()Landroidx/constraintlayout/compose/LayoutReference;", "component1", "component1$compose_release", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class BaselineAnchor {
        private final Object id;
        private final LayoutReference reference;

        public static /* synthetic */ BaselineAnchor copy$default(BaselineAnchor baselineAnchor, Object obj, LayoutReference layoutReference, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = baselineAnchor.id;
            }
            if ((i & 2) != 0) {
                layoutReference = baselineAnchor.reference;
            }
            return baselineAnchor.copy(obj, layoutReference);
        }

        public final Object component1$compose_release() {
            return this.id;
        }

        public final LayoutReference component2() {
            return this.reference;
        }

        public final BaselineAnchor copy(Object id, LayoutReference reference) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(reference, "reference");
            return new BaselineAnchor(id, reference);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BaselineAnchor) {
                BaselineAnchor baselineAnchor = (BaselineAnchor) obj;
                return Intrinsics.areEqual(this.id, baselineAnchor.id) && Intrinsics.areEqual(this.reference, baselineAnchor.reference);
            }
            return false;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.reference.hashCode();
        }

        public String toString() {
            return "BaselineAnchor(id=" + this.id + ", reference=" + this.reference + ')';
        }

        public BaselineAnchor(Object id, LayoutReference reference) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(reference, "reference");
            this.id = id;
            this.reference = reference;
        }

        public final Object getId$compose_release() {
            return this.id;
        }

        public final LayoutReference getReference() {
            return this.reference;
        }
    }

    public final HorizontalChainScope constrain(HorizontalChainReference ref, Function1<? super HorizontalChainScope, Unit> constrainBlock) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(constrainBlock, "constrainBlock");
        HorizontalChainScope horizontalChainScope = new HorizontalChainScope(ref.getId$compose_release());
        constrainBlock.invoke(horizontalChainScope);
        this.tasks.addAll(horizontalChainScope.getTasks$compose_release());
        return horizontalChainScope;
    }

    public final VerticalChainScope constrain(VerticalChainReference ref, Function1<? super VerticalChainScope, Unit> constrainBlock) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(constrainBlock, "constrainBlock");
        VerticalChainScope verticalChainScope = new VerticalChainScope(ref.getId$compose_release());
        constrainBlock.invoke(verticalChainScope);
        this.tasks.addAll(verticalChainScope.getTasks$compose_release());
        return verticalChainScope;
    }

    public final ConstrainScope constrain(ConstrainedLayoutReference ref, Function1<? super ConstrainScope, Unit> constrainBlock) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(constrainBlock, "constrainBlock");
        ConstrainScope constrainScope = new ConstrainScope(ref.getId$compose_release());
        constrainBlock.invoke(constrainScope);
        this.tasks.addAll(constrainScope.getTasks$compose_release());
        return constrainScope;
    }

    /* renamed from: createGuidelineFromStart-0680j_4  reason: not valid java name */
    public final VerticalAnchor m5648createGuidelineFromStart0680j_4(final float f) {
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createGuidelineFromStart$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                GuidelineReference verticalGuideline = state.verticalGuideline(Integer.valueOf(createHelperId));
                float f2 = f;
                if (state.getLayoutDirection() == LayoutDirection.Ltr) {
                    verticalGuideline.start(Dp.m5361boximpl(f2));
                } else {
                    verticalGuideline.end(Dp.m5361boximpl(f2));
                }
            }
        });
        updateHelpersHashCode(1);
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new VerticalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    /* renamed from: createGuidelineFromAbsoluteLeft-0680j_4  reason: not valid java name */
    public final VerticalAnchor m5644createGuidelineFromAbsoluteLeft0680j_4(final float f) {
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createGuidelineFromAbsoluteLeft$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                state.verticalGuideline(Integer.valueOf(createHelperId)).start(Dp.m5361boximpl(f));
            }
        });
        updateHelpersHashCode(2);
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new VerticalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    public final VerticalAnchor createGuidelineFromStart(final float f) {
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createGuidelineFromStart$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                GuidelineReference verticalGuideline = state.verticalGuideline(Integer.valueOf(createHelperId));
                float f2 = f;
                if (state.getLayoutDirection() == LayoutDirection.Ltr) {
                    verticalGuideline.percent(f2);
                } else {
                    verticalGuideline.percent(1.0f - f2);
                }
            }
        });
        updateHelpersHashCode(3);
        updateHelpersHashCode(Float.floatToIntBits(f));
        return new VerticalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    public final VerticalAnchor createGuidelineFromAbsoluteLeft(final float f) {
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createGuidelineFromAbsoluteLeft$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                state.verticalGuideline(Integer.valueOf(createHelperId)).percent(f);
            }
        });
        updateHelpersHashCode(4);
        updateHelpersHashCode(Float.floatToIntBits(f));
        return new VerticalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    /* renamed from: createGuidelineFromEnd-0680j_4  reason: not valid java name */
    public final VerticalAnchor m5647createGuidelineFromEnd0680j_4(final float f) {
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createGuidelineFromEnd$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                GuidelineReference verticalGuideline = state.verticalGuideline(Integer.valueOf(createHelperId));
                float f2 = f;
                if (state.getLayoutDirection() == LayoutDirection.Ltr) {
                    verticalGuideline.end(Dp.m5361boximpl(f2));
                } else {
                    verticalGuideline.start(Dp.m5361boximpl(f2));
                }
            }
        });
        updateHelpersHashCode(5);
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new VerticalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    /* renamed from: createGuidelineFromAbsoluteRight-0680j_4  reason: not valid java name */
    public final VerticalAnchor m5645createGuidelineFromAbsoluteRight0680j_4(final float f) {
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createGuidelineFromAbsoluteRight$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                state.verticalGuideline(Integer.valueOf(createHelperId)).end(Dp.m5361boximpl(f));
            }
        });
        updateHelpersHashCode(6);
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new VerticalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    public final VerticalAnchor createGuidelineFromEnd(float f) {
        return createGuidelineFromStart(1.0f - f);
    }

    public final VerticalAnchor createGuidelineFromAbsoluteRight(float f) {
        return createGuidelineFromAbsoluteLeft(1.0f - f);
    }

    /* renamed from: createGuidelineFromTop-0680j_4  reason: not valid java name */
    public final HorizontalAnchor m5649createGuidelineFromTop0680j_4(final float f) {
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createGuidelineFromTop$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                state.horizontalGuideline(Integer.valueOf(createHelperId)).start(Dp.m5361boximpl(f));
            }
        });
        updateHelpersHashCode(7);
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new HorizontalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    public final HorizontalAnchor createGuidelineFromTop(final float f) {
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createGuidelineFromTop$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                state.horizontalGuideline(Integer.valueOf(createHelperId)).percent(f);
            }
        });
        updateHelpersHashCode(8);
        updateHelpersHashCode(Float.floatToIntBits(f));
        return new HorizontalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    /* renamed from: createGuidelineFromBottom-0680j_4  reason: not valid java name */
    public final HorizontalAnchor m5646createGuidelineFromBottom0680j_4(final float f) {
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createGuidelineFromBottom$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                state.horizontalGuideline(Integer.valueOf(createHelperId)).end(Dp.m5361boximpl(f));
            }
        });
        updateHelpersHashCode(9);
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new HorizontalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    public final HorizontalAnchor createGuidelineFromBottom(float f) {
        return createGuidelineFromTop(1.0f - f);
    }

    /* renamed from: createStartBarrier-3ABfNKs  reason: not valid java name */
    public final VerticalAnchor m5650createStartBarrier3ABfNKs(final LayoutReference[] elements, final float f) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createStartBarrier$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                State.Direction direction;
                Intrinsics.checkNotNullParameter(state, "state");
                if (state.getLayoutDirection() == LayoutDirection.Ltr) {
                    direction = State.Direction.LEFT;
                } else {
                    direction = State.Direction.RIGHT;
                }
                BarrierReference barrier = state.barrier(Integer.valueOf(createHelperId), direction);
                LayoutReference[] layoutReferenceArr = elements;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                for (LayoutReference layoutReference : layoutReferenceArr) {
                    arrayList.add(layoutReference.getId$compose_release());
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                barrier.add(Arrays.copyOf(array, array.length));
                barrier.margin(state.convertDimension(Dp.m5361boximpl(f)));
            }
        });
        updateHelpersHashCode(10);
        for (LayoutReference layoutReference : elements) {
            updateHelpersHashCode(layoutReference.hashCode());
        }
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new VerticalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    /* renamed from: createAbsoluteLeftBarrier-3ABfNKs  reason: not valid java name */
    public final VerticalAnchor m5637createAbsoluteLeftBarrier3ABfNKs(final LayoutReference[] elements, final float f) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createAbsoluteLeftBarrier$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                BarrierReference barrier = state.barrier(Integer.valueOf(createHelperId), State.Direction.LEFT);
                LayoutReference[] layoutReferenceArr = elements;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                for (LayoutReference layoutReference : layoutReferenceArr) {
                    arrayList.add(layoutReference.getId$compose_release());
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                barrier.add(Arrays.copyOf(array, array.length));
                barrier.margin(state.convertDimension(Dp.m5361boximpl(f)));
            }
        });
        updateHelpersHashCode(11);
        for (LayoutReference layoutReference : elements) {
            updateHelpersHashCode(layoutReference.hashCode());
        }
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new VerticalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    /* renamed from: createTopBarrier-3ABfNKs  reason: not valid java name */
    public final HorizontalAnchor m5651createTopBarrier3ABfNKs(final LayoutReference[] elements, final float f) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createTopBarrier$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                BarrierReference barrier = state.barrier(Integer.valueOf(createHelperId), State.Direction.TOP);
                LayoutReference[] layoutReferenceArr = elements;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                for (LayoutReference layoutReference : layoutReferenceArr) {
                    arrayList.add(layoutReference.getId$compose_release());
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                barrier.add(Arrays.copyOf(array, array.length));
                barrier.margin(state.convertDimension(Dp.m5361boximpl(f)));
            }
        });
        updateHelpersHashCode(12);
        for (LayoutReference layoutReference : elements) {
            updateHelpersHashCode(layoutReference.hashCode());
        }
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new HorizontalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    /* renamed from: createEndBarrier-3ABfNKs  reason: not valid java name */
    public final VerticalAnchor m5640createEndBarrier3ABfNKs(final LayoutReference[] elements, final float f) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createEndBarrier$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                State.Direction direction;
                Intrinsics.checkNotNullParameter(state, "state");
                if (state.getLayoutDirection() == LayoutDirection.Ltr) {
                    direction = State.Direction.RIGHT;
                } else {
                    direction = State.Direction.LEFT;
                }
                BarrierReference barrier = state.barrier(Integer.valueOf(createHelperId), direction);
                LayoutReference[] layoutReferenceArr = elements;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                for (LayoutReference layoutReference : layoutReferenceArr) {
                    arrayList.add(layoutReference.getId$compose_release());
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                barrier.add(Arrays.copyOf(array, array.length));
                barrier.margin(state.convertDimension(Dp.m5361boximpl(f)));
            }
        });
        updateHelpersHashCode(13);
        for (LayoutReference layoutReference : elements) {
            updateHelpersHashCode(layoutReference.hashCode());
        }
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new VerticalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    /* renamed from: createAbsoluteRightBarrier-3ABfNKs  reason: not valid java name */
    public final VerticalAnchor m5638createAbsoluteRightBarrier3ABfNKs(final LayoutReference[] elements, final float f) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createAbsoluteRightBarrier$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                BarrierReference barrier = state.barrier(Integer.valueOf(createHelperId), State.Direction.RIGHT);
                LayoutReference[] layoutReferenceArr = elements;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                for (LayoutReference layoutReference : layoutReferenceArr) {
                    arrayList.add(layoutReference.getId$compose_release());
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                barrier.add(Arrays.copyOf(array, array.length));
                barrier.margin(state.convertDimension(Dp.m5361boximpl(f)));
            }
        });
        updateHelpersHashCode(14);
        for (LayoutReference layoutReference : elements) {
            updateHelpersHashCode(layoutReference.hashCode());
        }
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new VerticalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    /* renamed from: createBottomBarrier-3ABfNKs  reason: not valid java name */
    public final HorizontalAnchor m5639createBottomBarrier3ABfNKs(final LayoutReference[] elements, final float f) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createBottomBarrier$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                BarrierReference barrier = state.barrier(Integer.valueOf(createHelperId), State.Direction.BOTTOM);
                LayoutReference[] layoutReferenceArr = elements;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                for (LayoutReference layoutReference : layoutReferenceArr) {
                    arrayList.add(layoutReference.getId$compose_release());
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                barrier.add(Arrays.copyOf(array, array.length));
                barrier.margin(state.convertDimension(Dp.m5361boximpl(f)));
            }
        });
        updateHelpersHashCode(15);
        for (LayoutReference layoutReference : elements) {
            updateHelpersHashCode(layoutReference.hashCode());
        }
        updateHelpersHashCode(Dp.m5369hashCodeimpl(f));
        return new HorizontalAnchor(Integer.valueOf(createHelperId), 0, new LayoutReferenceImpl(Integer.valueOf(createHelperId)));
    }

    /* renamed from: createFlow-IkjhEj4  reason: not valid java name */
    public final ConstrainedLayoutReference m5643createFlowIkjhEj4(final LayoutReference[] elements, final boolean z, final float f, final float f2, final int i, final float f3, final Wrap wrapMode, final VerticalAlign verticalAlign, final HorizontalAlign horizontalAlign, final float f4, final float f5, final FlowStyle verticalStyle, final FlowStyle horizontalStyle) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(wrapMode, "wrapMode");
        Intrinsics.checkNotNullParameter(verticalAlign, "verticalAlign");
        Intrinsics.checkNotNullParameter(horizontalAlign, "horizontalAlign");
        Intrinsics.checkNotNullParameter(verticalStyle, "verticalStyle");
        Intrinsics.checkNotNullParameter(horizontalStyle, "horizontalStyle");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createFlow$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                FlowReference flow = state.getFlow(Integer.valueOf(createHelperId), z);
                LayoutReference[] layoutReferenceArr = elements;
                FlowStyle flowStyle = horizontalStyle;
                FlowStyle flowStyle2 = verticalStyle;
                float f6 = f5;
                float f7 = f4;
                HorizontalAlign horizontalAlign2 = horizontalAlign;
                VerticalAlign verticalAlign2 = verticalAlign;
                Wrap wrap = wrapMode;
                float f8 = f3;
                int i2 = i;
                float f9 = f2;
                float f10 = f;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                int i3 = 0;
                for (int length = layoutReferenceArr.length; i3 < length; length = length) {
                    LayoutReference layoutReference = layoutReferenceArr[i3];
                    arrayList.add(layoutReference != null ? layoutReference.getId$compose_release() : null);
                    i3++;
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                flow.add(Arrays.copyOf(array, array.length));
                flow.setHorizontalChainStyle(flowStyle.getStyle$compose_release());
                flow.setVerticalChainStyle(flowStyle2.getStyle$compose_release());
                flow.verticalBias(f6);
                flow.horizontalBias(f7);
                flow.setHorizontalAlign(horizontalAlign2.getMode$compose_release());
                flow.setVerticalAlign(verticalAlign2.getMode$compose_release());
                flow.setWrapMode(wrap.getMode$compose_release());
                flow.setPaddingLeft(state.convertDimension(Dp.m5361boximpl(f8)));
                flow.setPaddingTop(state.convertDimension(Dp.m5361boximpl(f8)));
                flow.setPaddingRight(state.convertDimension(Dp.m5361boximpl(f8)));
                flow.setPaddingBottom(state.convertDimension(Dp.m5361boximpl(f8)));
                flow.setMaxElementsWrap(i2);
                flow.setHorizontalGap(state.convertDimension(Dp.m5361boximpl(f9)));
                flow.setVerticalGap(state.convertDimension(Dp.m5361boximpl(f10)));
            }
        });
        updateHelpersHashCode(16);
        int length = elements.length;
        for (int i2 = 0; i2 < length; i2++) {
            LayoutReference layoutReference = elements[i2];
            updateHelpersHashCode(layoutReference != null ? layoutReference.hashCode() : 0);
        }
        return new ConstrainedLayoutReference(Integer.valueOf(createHelperId));
    }

    /* renamed from: createFlow-6oEtc9w  reason: not valid java name */
    public final ConstrainedLayoutReference m5641createFlow6oEtc9w(final LayoutReference[] elements, final boolean z, final float f, final float f2, final int i, final float f3, final float f4, final Wrap wrapMode, final VerticalAlign verticalAlign, final HorizontalAlign horizontalAlign, final float f5, final float f6, final FlowStyle verticalStyle, final FlowStyle horizontalStyle) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(wrapMode, "wrapMode");
        Intrinsics.checkNotNullParameter(verticalAlign, "verticalAlign");
        Intrinsics.checkNotNullParameter(horizontalAlign, "horizontalAlign");
        Intrinsics.checkNotNullParameter(verticalStyle, "verticalStyle");
        Intrinsics.checkNotNullParameter(horizontalStyle, "horizontalStyle");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createFlow$3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                FlowReference flow = state.getFlow(Integer.valueOf(createHelperId), z);
                LayoutReference[] layoutReferenceArr = elements;
                FlowStyle flowStyle = horizontalStyle;
                FlowStyle flowStyle2 = verticalStyle;
                float f7 = f6;
                float f8 = f5;
                HorizontalAlign horizontalAlign2 = horizontalAlign;
                VerticalAlign verticalAlign2 = verticalAlign;
                Wrap wrap = wrapMode;
                float f9 = f3;
                float f10 = f4;
                int i2 = i;
                float f11 = f2;
                float f12 = f;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                int length = layoutReferenceArr.length;
                int i3 = 0;
                while (i3 < length) {
                    LayoutReference layoutReference = layoutReferenceArr[i3];
                    arrayList.add(layoutReference != null ? layoutReference.getId$compose_release() : null);
                    i3++;
                    layoutReferenceArr = layoutReferenceArr;
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                flow.add(Arrays.copyOf(array, array.length));
                flow.setHorizontalChainStyle(flowStyle.getStyle$compose_release());
                flow.setVerticalChainStyle(flowStyle2.getStyle$compose_release());
                flow.verticalBias(f7);
                flow.horizontalBias(f8);
                flow.setHorizontalAlign(horizontalAlign2.getMode$compose_release());
                flow.setVerticalAlign(verticalAlign2.getMode$compose_release());
                flow.setWrapMode(wrap.getMode$compose_release());
                flow.setPaddingLeft(state.convertDimension(Dp.m5361boximpl(f9)));
                flow.setPaddingTop(state.convertDimension(Dp.m5361boximpl(f10)));
                flow.setPaddingRight(state.convertDimension(Dp.m5361boximpl(f9)));
                flow.setPaddingBottom(state.convertDimension(Dp.m5361boximpl(f10)));
                flow.setMaxElementsWrap(i2);
                flow.setHorizontalGap(state.convertDimension(Dp.m5361boximpl(f11)));
                flow.setVerticalGap(state.convertDimension(Dp.m5361boximpl(f12)));
            }
        });
        updateHelpersHashCode(16);
        int length = elements.length;
        for (int i2 = 0; i2 < length; i2++) {
            LayoutReference layoutReference = elements[i2];
            updateHelpersHashCode(layoutReference != null ? layoutReference.hashCode() : 0);
        }
        return new ConstrainedLayoutReference(Integer.valueOf(createHelperId));
    }

    /* renamed from: createFlow-Fgo90cY  reason: not valid java name */
    public final ConstrainedLayoutReference m5642createFlowFgo90cY(final LayoutReference[] elements, final boolean z, final float f, final float f2, final int i, final float f3, final float f4, final float f5, final float f6, final Wrap wrapMode, final VerticalAlign verticalAlign, final HorizontalAlign horizontalAlign, final float f7, final float f8, final FlowStyle verticalStyle, final FlowStyle horizontalStyle) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(wrapMode, "wrapMode");
        Intrinsics.checkNotNullParameter(verticalAlign, "verticalAlign");
        Intrinsics.checkNotNullParameter(horizontalAlign, "horizontalAlign");
        Intrinsics.checkNotNullParameter(verticalStyle, "verticalStyle");
        Intrinsics.checkNotNullParameter(horizontalStyle, "horizontalStyle");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createFlow$5
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                FlowReference flow = state.getFlow(Integer.valueOf(createHelperId), z);
                LayoutReference[] layoutReferenceArr = elements;
                FlowStyle flowStyle = horizontalStyle;
                FlowStyle flowStyle2 = verticalStyle;
                float f9 = f8;
                float f10 = f7;
                HorizontalAlign horizontalAlign2 = horizontalAlign;
                VerticalAlign verticalAlign2 = verticalAlign;
                Wrap wrap = wrapMode;
                float f11 = f3;
                float f12 = f4;
                float f13 = f5;
                float f14 = f6;
                int i2 = i;
                float f15 = f2;
                float f16 = f;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                int length = layoutReferenceArr.length;
                int i3 = 0;
                while (i3 < length) {
                    LayoutReference layoutReference = layoutReferenceArr[i3];
                    arrayList.add(layoutReference != null ? layoutReference.getId$compose_release() : null);
                    i3++;
                    layoutReferenceArr = layoutReferenceArr;
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                flow.add(Arrays.copyOf(array, array.length));
                flow.setHorizontalChainStyle(flowStyle.getStyle$compose_release());
                flow.setVerticalChainStyle(flowStyle2.getStyle$compose_release());
                flow.verticalBias(f9);
                flow.horizontalBias(f10);
                flow.setHorizontalAlign(horizontalAlign2.getMode$compose_release());
                flow.setVerticalAlign(verticalAlign2.getMode$compose_release());
                flow.setWrapMode(wrap.getMode$compose_release());
                flow.setPaddingLeft(state.convertDimension(Dp.m5361boximpl(f11)));
                flow.setPaddingTop(state.convertDimension(Dp.m5361boximpl(f12)));
                flow.setPaddingRight(state.convertDimension(Dp.m5361boximpl(f13)));
                flow.setPaddingBottom(state.convertDimension(Dp.m5361boximpl(f14)));
                flow.setMaxElementsWrap(i2);
                flow.setHorizontalGap(state.convertDimension(Dp.m5361boximpl(f15)));
                flow.setVerticalGap(state.convertDimension(Dp.m5361boximpl(f16)));
            }
        });
        updateHelpersHashCode(16);
        int length = elements.length;
        for (int i2 = 0; i2 < length; i2++) {
            LayoutReference layoutReference = elements[i2];
            updateHelpersHashCode(layoutReference != null ? layoutReference.hashCode() : 0);
        }
        return new ConstrainedLayoutReference(Integer.valueOf(createHelperId));
    }

    public static /* synthetic */ HorizontalChainReference createHorizontalChain$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, ChainStyle chainStyle, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                chainStyle = ChainStyle.Companion.getSpread();
            }
            return constraintLayoutBaseScope.createHorizontalChain(layoutReferenceArr, chainStyle);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createHorizontalChain");
    }

    public final HorizontalChainReference createHorizontalChain(final LayoutReference[] elements, final ChainStyle chainStyle) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(chainStyle, "chainStyle");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createHorizontalChain$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                HelperReference helper = state.helper(Integer.valueOf(createHelperId), State.Helper.HORIZONTAL_CHAIN);
                Intrinsics.checkNotNull(helper, "null cannot be cast to non-null type androidx.constraintlayout.core.state.helpers.HorizontalChainReference");
                androidx.constraintlayout.core.state.helpers.HorizontalChainReference horizontalChainReference = (androidx.constraintlayout.core.state.helpers.HorizontalChainReference) helper;
                LayoutReference[] layoutReferenceArr = elements;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                for (LayoutReference layoutReference : layoutReferenceArr) {
                    arrayList.add(layoutReference.getId$compose_release());
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                horizontalChainReference.add(Arrays.copyOf(array, array.length));
                horizontalChainReference.style(chainStyle.getStyle$compose_release());
                horizontalChainReference.apply();
                if (chainStyle.getBias$compose_release() != null) {
                    state.constraints(elements[0].getId$compose_release()).horizontalBias(chainStyle.getBias$compose_release().floatValue());
                }
            }
        });
        updateHelpersHashCode(16);
        for (LayoutReference layoutReference : elements) {
            updateHelpersHashCode(layoutReference.hashCode());
        }
        updateHelpersHashCode(chainStyle.hashCode());
        return new HorizontalChainReference(Integer.valueOf(createHelperId));
    }

    public static /* synthetic */ VerticalChainReference createVerticalChain$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, ChainStyle chainStyle, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                chainStyle = ChainStyle.Companion.getSpread();
            }
            return constraintLayoutBaseScope.createVerticalChain(layoutReferenceArr, chainStyle);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createVerticalChain");
    }

    public final VerticalChainReference createVerticalChain(final LayoutReference[] elements, final ChainStyle chainStyle) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(chainStyle, "chainStyle");
        final int createHelperId = createHelperId();
        this.tasks.add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createVerticalChain$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                HelperReference helper = state.helper(Integer.valueOf(createHelperId), State.Helper.VERTICAL_CHAIN);
                Intrinsics.checkNotNull(helper, "null cannot be cast to non-null type androidx.constraintlayout.core.state.helpers.VerticalChainReference");
                androidx.constraintlayout.core.state.helpers.VerticalChainReference verticalChainReference = (androidx.constraintlayout.core.state.helpers.VerticalChainReference) helper;
                LayoutReference[] layoutReferenceArr = elements;
                ArrayList arrayList = new ArrayList(layoutReferenceArr.length);
                for (LayoutReference layoutReference : layoutReferenceArr) {
                    arrayList.add(layoutReference.getId$compose_release());
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                verticalChainReference.add(Arrays.copyOf(array, array.length));
                verticalChainReference.style(chainStyle.getStyle$compose_release());
                verticalChainReference.apply();
                if (chainStyle.getBias$compose_release() != null) {
                    state.constraints(elements[0].getId$compose_release()).verticalBias(chainStyle.getBias$compose_release().floatValue());
                }
            }
        });
        updateHelpersHashCode(17);
        for (LayoutReference layoutReference : elements) {
            updateHelpersHashCode(layoutReference.hashCode());
        }
        updateHelpersHashCode(chainStyle.hashCode());
        return new VerticalChainReference(Integer.valueOf(createHelperId));
    }

    /* renamed from: createStartBarrier-3ABfNKs$default  reason: not valid java name */
    public static /* synthetic */ VerticalAnchor m5635createStartBarrier3ABfNKs$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = Dp.m5363constructorimpl(0);
            }
            return constraintLayoutBaseScope.m5650createStartBarrier3ABfNKs(layoutReferenceArr, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createStartBarrier-3ABfNKs");
    }

    /* renamed from: createAbsoluteLeftBarrier-3ABfNKs$default  reason: not valid java name */
    public static /* synthetic */ VerticalAnchor m5628createAbsoluteLeftBarrier3ABfNKs$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = Dp.m5363constructorimpl(0);
            }
            return constraintLayoutBaseScope.m5637createAbsoluteLeftBarrier3ABfNKs(layoutReferenceArr, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAbsoluteLeftBarrier-3ABfNKs");
    }

    /* renamed from: createTopBarrier-3ABfNKs$default  reason: not valid java name */
    public static /* synthetic */ HorizontalAnchor m5636createTopBarrier3ABfNKs$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = Dp.m5363constructorimpl(0);
            }
            return constraintLayoutBaseScope.m5651createTopBarrier3ABfNKs(layoutReferenceArr, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTopBarrier-3ABfNKs");
    }

    /* renamed from: createEndBarrier-3ABfNKs$default  reason: not valid java name */
    public static /* synthetic */ VerticalAnchor m5631createEndBarrier3ABfNKs$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = Dp.m5363constructorimpl(0);
            }
            return constraintLayoutBaseScope.m5640createEndBarrier3ABfNKs(layoutReferenceArr, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createEndBarrier-3ABfNKs");
    }

    /* renamed from: createAbsoluteRightBarrier-3ABfNKs$default  reason: not valid java name */
    public static /* synthetic */ VerticalAnchor m5629createAbsoluteRightBarrier3ABfNKs$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = Dp.m5363constructorimpl(0);
            }
            return constraintLayoutBaseScope.m5638createAbsoluteRightBarrier3ABfNKs(layoutReferenceArr, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAbsoluteRightBarrier-3ABfNKs");
    }

    /* renamed from: createBottomBarrier-3ABfNKs$default  reason: not valid java name */
    public static /* synthetic */ HorizontalAnchor m5630createBottomBarrier3ABfNKs$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = Dp.m5363constructorimpl(0);
            }
            return constraintLayoutBaseScope.m5639createBottomBarrier3ABfNKs(layoutReferenceArr, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBottomBarrier-3ABfNKs");
    }

    /* renamed from: createFlow-IkjhEj4$default  reason: not valid java name */
    public static /* synthetic */ ConstrainedLayoutReference m5634createFlowIkjhEj4$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, boolean z, float f, float f2, int i, float f3, Wrap wrap, VerticalAlign verticalAlign, HorizontalAlign horizontalAlign, float f4, float f5, FlowStyle flowStyle, FlowStyle flowStyle2, int i2, Object obj) {
        if (obj == null) {
            return constraintLayoutBaseScope.m5643createFlowIkjhEj4(layoutReferenceArr, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? Dp.m5363constructorimpl(0) : f, (i2 & 8) != 0 ? Dp.m5363constructorimpl(0) : f2, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? Dp.m5363constructorimpl(0) : f3, (i2 & 64) != 0 ? Wrap.Companion.getNone() : wrap, (i2 & 128) != 0 ? VerticalAlign.Companion.getCenter() : verticalAlign, (i2 & 256) != 0 ? HorizontalAlign.Companion.getCenter() : horizontalAlign, (i2 & 512) != 0 ? 0.0f : f4, (i2 & 1024) == 0 ? f5 : 0.0f, (i2 & 2048) != 0 ? FlowStyle.Companion.getPacked() : flowStyle, (i2 & 4096) != 0 ? FlowStyle.Companion.getPacked() : flowStyle2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFlow-IkjhEj4");
    }

    /* renamed from: createFlow-6oEtc9w$default  reason: not valid java name */
    public static /* synthetic */ ConstrainedLayoutReference m5632createFlow6oEtc9w$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, boolean z, float f, float f2, int i, float f3, float f4, Wrap wrap, VerticalAlign verticalAlign, HorizontalAlign horizontalAlign, float f5, float f6, FlowStyle flowStyle, FlowStyle flowStyle2, int i2, Object obj) {
        if (obj == null) {
            return constraintLayoutBaseScope.m5641createFlow6oEtc9w(layoutReferenceArr, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? Dp.m5363constructorimpl(0) : f, (i2 & 8) != 0 ? Dp.m5363constructorimpl(0) : f2, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? Dp.m5363constructorimpl(0) : f3, (i2 & 64) != 0 ? Dp.m5363constructorimpl(0) : f4, (i2 & 128) != 0 ? Wrap.Companion.getNone() : wrap, (i2 & 256) != 0 ? VerticalAlign.Companion.getCenter() : verticalAlign, (i2 & 512) != 0 ? HorizontalAlign.Companion.getCenter() : horizontalAlign, (i2 & 1024) != 0 ? 0.0f : f5, (i2 & 2048) == 0 ? f6 : 0.0f, (i2 & 4096) != 0 ? FlowStyle.Companion.getPacked() : flowStyle, (i2 & 8192) != 0 ? FlowStyle.Companion.getPacked() : flowStyle2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFlow-6oEtc9w");
    }

    /* renamed from: createFlow-Fgo90cY$default  reason: not valid java name */
    public static /* synthetic */ ConstrainedLayoutReference m5633createFlowFgo90cY$default(ConstraintLayoutBaseScope constraintLayoutBaseScope, LayoutReference[] layoutReferenceArr, boolean z, float f, float f2, int i, float f3, float f4, float f5, float f6, Wrap wrap, VerticalAlign verticalAlign, HorizontalAlign horizontalAlign, float f7, float f8, FlowStyle flowStyle, FlowStyle flowStyle2, int i2, Object obj) {
        if (obj == null) {
            return constraintLayoutBaseScope.m5642createFlowFgo90cY(layoutReferenceArr, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? Dp.m5363constructorimpl(0) : f, (i2 & 8) != 0 ? Dp.m5363constructorimpl(0) : f2, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? Dp.m5363constructorimpl(0) : f3, (i2 & 64) != 0 ? Dp.m5363constructorimpl(0) : f4, (i2 & 128) != 0 ? Dp.m5363constructorimpl(0) : f5, (i2 & 256) != 0 ? Dp.m5363constructorimpl(0) : f6, (i2 & 512) != 0 ? Wrap.Companion.getNone() : wrap, (i2 & 1024) != 0 ? VerticalAlign.Companion.getCenter() : verticalAlign, (i2 & 2048) != 0 ? HorizontalAlign.Companion.getCenter() : horizontalAlign, (i2 & 4096) != 0 ? 0.0f : f7, (i2 & 8192) == 0 ? f8 : 0.0f, (i2 & 16384) != 0 ? FlowStyle.Companion.getPacked() : flowStyle, (i2 & 32768) != 0 ? FlowStyle.Companion.getPacked() : flowStyle2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFlow-Fgo90cY");
    }
}
