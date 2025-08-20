package androidx.constraintlayout.compose;

import android.graphics.Matrix;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MotionMeasurer.kt */
@ExperimentalMotionApi
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\fH\u0016J4\u0010\u000e\u001a\u00020\f2\n\u0010\u000f\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\f2\n\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011J.\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0006J8\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\u0010\u0007\u001a\u0004\u0018\u00010*2\u0006\u0010\u0016\u001a\u00020\u0006J;\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020$2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u000202H\u0002ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b3\u00104J\u001d\u00105\u001a\u00020\u00042\u0006\u00101\u001a\u000202H\u0002ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b6\u00107Js\u00108\u001a\u0002092\u0006\u00101\u001a\u0002022\u0006\u0010(\u001a\u00020)2\u0006\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020$2\b\u0010\u0007\u001a\u0004\u0018\u00010*2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00062\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010?\u001a\u00020@ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\bA\u0010BJe\u0010C\u001a\u00020\f2\u0006\u00101\u001a\u0002022\u0006\u0010(\u001a\u00020)2\u0006\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020$2\b\u0010\u0007\u001a\u0004\u0018\u00010*2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010D\u001a\u00020\u0004H\u0002ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\bE\u0010FJ\n\u0010G\u001a\u00020\f*\u00020HJ1\u0010I\u001a\u00020\f*\u00020H2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u001bH\u0002ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\bO\u0010PJI\u0010Q\u001a\u00020\f*\u00020H2\u0006\u0010R\u001a\u00020\u00062\u0006\u0010S\u001a\u00020\u00062\u0006\u0010T\u001a\u00020K2\u0006\u0010U\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u001bH\u0002ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\bV\u0010WR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006X"}, d2 = {"Landroidx/constraintlayout/compose/MotionMeasurer;", "Landroidx/constraintlayout/compose/Measurer;", "()V", "DEBUG", "", "lastProgressInInterpolation", "", "transition", "Landroidx/constraintlayout/core/state/Transition;", "getTransition", "()Landroidx/constraintlayout/core/state/Transition;", "clearConstraintSets", "", "computeLayoutResult", "encodeKeyFrames", "json", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", FirebaseAnalytics.Param.LOCATION, "", "types", "", "progress", "count", "", "encodeRoot", "getCustomColor", "Landroidx/compose/ui/graphics/Color;", "id", "", "name", "getCustomColor-XeAY9LY", "(Ljava/lang/String;Ljava/lang/String;F)J", "getCustomFloat", "initWith", TtmlNode.START, "Landroidx/constraintlayout/compose/ConstraintSet;", TtmlNode.END, "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/constraintlayout/compose/TransitionImpl;", "measureConstraintSet", "optimizationLevel", "constraintSet", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measureConstraintSet--hBUhpc", "(ILandroidx/constraintlayout/compose/ConstraintSet;Ljava/util/List;J)V", "needsRemeasure", "needsRemeasure-BRTryo0", "(J)Z", "performInterpolationMeasure", "Landroidx/compose/ui/unit/IntSize;", "constraintSetStart", "constraintSetEnd", "motionLayoutFlags", "", "Landroidx/constraintlayout/compose/MotionLayoutFlag;", "measureScope", "Landroidx/compose/ui/layout/MeasureScope;", "performInterpolationMeasure-lUsXzhU", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/TransitionImpl;Ljava/util/List;IFLjava/util/Set;Landroidx/compose/ui/layout/MeasureScope;)J", "recalculateInterpolation", "remeasure", "recalculateInterpolation-36Wf7g4", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/TransitionImpl;Ljava/util/List;IFZ)V", "drawDebug", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawFrame", TypedValues.AttributesType.S_FRAME, "Landroidx/constraintlayout/core/state/WidgetFrame;", "pathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "color", "drawFrame-g2O1Hgs", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/constraintlayout/core/state/WidgetFrame;Landroidx/compose/ui/graphics/PathEffect;J)V", "drawFrameDebug", "parentWidth", "parentHeight", "startFrame", "endFrame", "drawFrameDebug-PE3pjmc", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFLandroidx/constraintlayout/core/state/WidgetFrame;Landroidx/constraintlayout/core/state/WidgetFrame;Landroidx/compose/ui/graphics/PathEffect;J)V", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class MotionMeasurer extends Measurer {
    private final boolean DEBUG;
    private float lastProgressInInterpolation;
    private final androidx.constraintlayout.core.state.Transition transition = new androidx.constraintlayout.core.state.Transition();

    public final androidx.constraintlayout.core.state.Transition getTransition() {
        return this.transition;
    }

    /* renamed from: measureConstraintSet--hBUhpc  reason: not valid java name */
    private final void m5719measureConstraintSethBUhpc(int i, ConstraintSet constraintSet, List<? extends Measurable> list, long j) {
        String str;
        Object layoutId;
        getState().reset();
        constraintSet.applyTo(getState(), list);
        getState().apply(getRoot());
        ArrayList<ConstraintWidget> children = getRoot().getChildren();
        Intrinsics.checkNotNullExpressionValue(children, "root.children");
        ArrayList<ConstraintWidget> arrayList = children;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.get(i2).setAnimated(true);
        }
        m5678applyRootSizeBRTryo0(j);
        getRoot().updateHierarchy();
        if (this.DEBUG) {
            getRoot().setDebugName("ConstraintLayout");
            ArrayList<ConstraintWidget> children2 = getRoot().getChildren();
            Intrinsics.checkNotNullExpressionValue(children2, "root.children");
            for (ConstraintWidget constraintWidget : children2) {
                Object companionWidget = constraintWidget.getCompanionWidget();
                Measurable measurable = companionWidget instanceof Measurable ? (Measurable) companionWidget : null;
                if (measurable == null || (layoutId = LayoutIdKt.getLayoutId(measurable)) == null || (str = layoutId.toString()) == null) {
                    str = "NOTAG";
                }
                constraintWidget.setDebugName(str);
            }
        }
        getRoot().setOptimizationLevel(i);
        getRoot().measure(0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
        if (r2 != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
        if (r10 != false) goto L28;
     */
    /* renamed from: performInterpolationMeasure-lUsXzhU  reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m5724performInterpolationMeasurelUsXzhU(long r13, androidx.compose.ui.unit.LayoutDirection r15, androidx.constraintlayout.compose.ConstraintSet r16, androidx.constraintlayout.compose.ConstraintSet r17, androidx.constraintlayout.compose.TransitionImpl r18, java.util.List<? extends androidx.compose.ui.layout.Measurable> r19, int r20, float r21, java.util.Set<? extends androidx.constraintlayout.compose.MotionLayoutFlag> r22, androidx.compose.ui.layout.MeasureScope r23) {
        /*
            r12 = this;
            r11 = r12
            r0 = r22
            r1 = r23
            java.lang.String r2 = "layoutDirection"
            r3 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r2)
            java.lang.String r2 = "constraintSetStart"
            r4 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.lang.String r2 = "constraintSetEnd"
            r5 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.lang.String r2 = "measurables"
            r7 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            java.lang.String r2 = "motionLayoutFlags"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            java.lang.String r2 = "measureScope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            r2 = r1
            androidx.compose.ui.unit.Density r2 = (androidx.compose.ui.unit.Density) r2
            r12.setDensity(r2)
            r12.setMeasureScope(r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            androidx.constraintlayout.compose.MotionLayoutFlag r0 = (androidx.constraintlayout.compose.MotionLayoutFlag) r0
            androidx.constraintlayout.compose.MotionLayoutFlag r1 = androidx.constraintlayout.compose.MotionLayoutFlag.Default
            r2 = 1
            r6 = 0
            if (r0 == r1) goto L4c
            if (r0 != 0) goto L44
            goto L4c
        L44:
            androidx.constraintlayout.compose.MotionLayoutFlag r1 = androidx.constraintlayout.compose.MotionLayoutFlag.FullMeasure
            if (r0 != r1) goto L4a
            r10 = r2
            goto L51
        L4a:
            r10 = r6
            goto L51
        L4c:
            boolean r0 = r12.m5720needsRemeasureBRTryo0(r13)
            r10 = r0
        L51:
            float r0 = r11.lastProgressInInterpolation
            int r0 = (r0 > r21 ? 1 : (r0 == r21 ? 0 : -1))
            if (r0 != 0) goto L59
            r0 = r2
            goto L5a
        L59:
            r0 = r6
        L5a:
            if (r0 == 0) goto L81
            androidx.constraintlayout.compose.LayoutInformationReceiver r0 = r12.getLayoutInformationReceiver()
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == 0) goto L6c
            int r0 = r0.getForcedWidth()
            if (r0 != r1) goto L6c
            r0 = r2
            goto L6d
        L6c:
            r0 = r6
        L6d:
            if (r0 != 0) goto L7f
            androidx.constraintlayout.compose.LayoutInformationReceiver r0 = r12.getLayoutInformationReceiver()
            if (r0 == 0) goto L7c
            int r0 = r0.getForcedHeight()
            if (r0 != r1) goto L7c
            goto L7d
        L7c:
            r2 = r6
        L7d:
            if (r2 == 0) goto L81
        L7f:
            if (r10 == 0) goto L93
        L81:
            r0 = r12
            r1 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r0.m5722recalculateInterpolation36Wf7g4(r1, r3, r4, r5, r6, r7, r8, r9, r10)
        L93:
            androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r0 = r12.getRoot()
            int r0 = r0.getWidth()
            androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r1 = r12.getRoot()
            int r1 = r1.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.compose.MotionMeasurer.m5724performInterpolationMeasurelUsXzhU(long, androidx.compose.ui.unit.LayoutDirection, androidx.constraintlayout.compose.ConstraintSet, androidx.constraintlayout.compose.ConstraintSet, androidx.constraintlayout.compose.TransitionImpl, java.util.List, int, float, java.util.Set, androidx.compose.ui.layout.MeasureScope):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009f A[LOOP:0: B:17:0x0053->B:37:0x009f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3 A[SYNTHETIC] */
    /* renamed from: needsRemeasure-BRTryo0  reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean m5720needsRemeasureBRTryo0(long r8) {
        /*
            r7 = this;
            androidx.constraintlayout.core.state.Transition r0 = r7.transition
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 != 0) goto La3
            java.util.Map r0 = r7.getFrameCache()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15
            goto La3
        L15:
            boolean r0 = androidx.compose.ui.unit.Constraints.m5304getHasFixedHeightimpl(r8)
            if (r0 == 0) goto L29
            androidx.constraintlayout.compose.State r0 = r7.getState()
            int r2 = androidx.compose.ui.unit.Constraints.m5306getMaxHeightimpl(r8)
            boolean r0 = r0.sameFixedHeight(r2)
            if (r0 == 0) goto L3d
        L29:
            boolean r0 = androidx.compose.ui.unit.Constraints.m5305getHasFixedWidthimpl(r8)
            if (r0 == 0) goto L3e
            androidx.constraintlayout.compose.State r0 = r7.getState()
            int r8 = androidx.compose.ui.unit.Constraints.m5307getMaxWidthimpl(r8)
            boolean r8 = r0.sameFixedWidth(r8)
            if (r8 != 0) goto L3e
        L3d:
            return r1
        L3e:
            androidx.constraintlayout.core.widgets.ConstraintWidgetContainer r8 = r7.getRoot()
            java.util.ArrayList r8 = r8.getChildren()
            java.lang.String r9 = "root.children"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            java.util.List r8 = (java.util.List) r8
            int r9 = r8.size()
            r0 = 0
            r2 = r0
        L53:
            if (r2 >= r9) goto La2
            java.lang.Object r3 = r8.get(r2)
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r3
            java.lang.Object r4 = r3.getCompanionWidget()
            boolean r5 = r4 instanceof androidx.compose.ui.layout.Measurable
            if (r5 == 0) goto L66
            androidx.compose.ui.layout.Measurable r4 = (androidx.compose.ui.layout.Measurable) r4
            goto L67
        L66:
            r4 = 0
        L67:
            if (r4 != 0) goto L6b
        L69:
            r3 = r0
            goto L9c
        L6b:
            androidx.constraintlayout.core.state.Transition r5 = r7.transition
            androidx.constraintlayout.core.state.WidgetFrame r3 = r5.getInterpolated(r3)
            if (r3 != 0) goto L74
            goto L69
        L74:
            java.lang.String r5 = "this.transition.getInter…) ?: return@fastAny false"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            java.util.Map r5 = r7.getPlaceables()
            java.lang.Object r4 = r5.get(r4)
            androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
            if (r4 != 0) goto L87
            goto L69
        L87:
            int r5 = r4.getWidth()
            int r4 = r4.getHeight()
            int r6 = r3.width()
            if (r5 != r6) goto L9b
            int r3 = r3.height()
            if (r4 == r3) goto L69
        L9b:
            r3 = r1
        L9c:
            if (r3 == 0) goto L9f
            goto La3
        L9f:
            int r2 = r2 + 1
            goto L53
        La2:
            r1 = r0
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.compose.MotionMeasurer.m5720needsRemeasureBRTryo0(long):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x013d, code lost:
        if (r2.intValue() != r5) goto L40;
     */
    /* renamed from: recalculateInterpolation-36Wf7g4  reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m5722recalculateInterpolation36Wf7g4(long r13, androidx.compose.ui.unit.LayoutDirection r15, androidx.constraintlayout.compose.ConstraintSet r16, androidx.constraintlayout.compose.ConstraintSet r17, androidx.constraintlayout.compose.TransitionImpl r18, java.util.List<? extends androidx.compose.ui.layout.Measurable> r19, int r20, float r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.compose.MotionMeasurer.m5722recalculateInterpolation36Wf7g4(long, androidx.compose.ui.unit.LayoutDirection, androidx.constraintlayout.compose.ConstraintSet, androidx.constraintlayout.compose.ConstraintSet, androidx.constraintlayout.compose.TransitionImpl, java.util.List, int, float, boolean):void");
    }

    private final void encodeKeyFrames(StringBuilder sb, float[] fArr, int[] iArr, int[] iArr2, int i) {
        if (i == 0) {
            return;
        }
        sb.append("keyTypes : [");
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(" " + iArr[i2] + ',');
        }
        sb.append("],\n");
        sb.append("keyPos : [");
        int i3 = i * 2;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(" " + fArr[i4] + ',');
        }
        sb.append("],\n ");
        sb.append("keyFrames : [");
        for (int i5 = 0; i5 < i; i5++) {
            sb.append(" " + iArr2[i5] + ',');
        }
        sb.append("],\n ");
    }

    public final void encodeRoot(StringBuilder json) {
        Intrinsics.checkNotNullParameter(json, "json");
        json.append("  root: {");
        json.append("interpolated: { left:  0,");
        json.append("  top:  0,");
        json.append("  right:   " + getRoot().getWidth() + " ,");
        json.append("  bottom:  " + getRoot().getHeight() + " ,");
        json.append(" } }");
    }

    @Override // androidx.constraintlayout.compose.Measurer
    public void computeLayoutResult() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ ");
        encodeRoot(sb);
        int[] iArr = new int[50];
        int[] iArr2 = new int[50];
        float[] fArr = new float[100];
        Iterator<ConstraintWidget> it = getRoot().getChildren().iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            WidgetFrame start = this.transition.getStart(next.stringId);
            WidgetFrame end = this.transition.getEnd(next.stringId);
            WidgetFrame interpolated = this.transition.getInterpolated(next.stringId);
            float[] path = this.transition.getPath(next.stringId);
            int keyFrames = this.transition.getKeyFrames(next.stringId, fArr, iArr, iArr2);
            sb.append(" " + next.stringId + ": {");
            sb.append(" interpolated : ");
            interpolated.serialize(sb, true);
            sb.append(", start : ");
            start.serialize(sb);
            sb.append(", end : ");
            end.serialize(sb);
            encodeKeyFrames(sb, fArr, iArr, iArr2, keyFrames);
            sb.append(" path : [");
            Intrinsics.checkNotNullExpressionValue(path, "path");
            for (float f : path) {
                sb.append(" " + f + " ,");
            }
            sb.append(" ] ");
            sb.append("}, ");
        }
        sb.append(" }");
        LayoutInformationReceiver layoutInformationReceiver = getLayoutInformationReceiver();
        if (layoutInformationReceiver != null) {
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "json.toString()");
            layoutInformationReceiver.setLayoutInformation(sb2);
        }
    }

    public final void drawDebug(DrawScope drawScope) {
        Intrinsics.checkNotNullParameter(drawScope, "<this>");
        PathEffect dashPathEffect = PathEffect.Companion.dashPathEffect(new float[]{10.0f, 10.0f}, 0.0f);
        Iterator<ConstraintWidget> it = getRoot().getChildren().iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            WidgetFrame startFrame = this.transition.getStart(next);
            WidgetFrame endFrame = this.transition.getEnd(next);
            drawScope.getDrawContext().getTransform().translate(2.0f, 2.0f);
            float m2863getWidthimpl = Size.m2863getWidthimpl(drawScope.mo3537getSizeNHjbRc());
            float m2860getHeightimpl = Size.m2860getHeightimpl(drawScope.mo3537getSizeNHjbRc());
            Intrinsics.checkNotNullExpressionValue(startFrame, "startFrame");
            Intrinsics.checkNotNullExpressionValue(endFrame, "endFrame");
            m5718drawFrameDebugPE3pjmc(drawScope, m2863getWidthimpl, m2860getHeightimpl, startFrame, endFrame, dashPathEffect, Color.Companion.m3103getWhite0d7_KjU());
            drawScope.getDrawContext().getTransform().translate(-2.0f, -2.0f);
            m5718drawFrameDebugPE3pjmc(drawScope, Size.m2863getWidthimpl(drawScope.mo3537getSizeNHjbRc()), Size.m2860getHeightimpl(drawScope.mo3537getSizeNHjbRc()), startFrame, endFrame, dashPathEffect, Color.Companion.m3093getBlue0d7_KjU());
        }
    }

    /* renamed from: drawFrameDebug-PE3pjmc  reason: not valid java name */
    private final void m5718drawFrameDebugPE3pjmc(DrawScope drawScope, float f, float f2, WidgetFrame widgetFrame, WidgetFrame widgetFrame2, PathEffect pathEffect, long j) {
        m5717drawFrameg2O1Hgs(drawScope, widgetFrame, pathEffect, j);
        m5717drawFrameg2O1Hgs(drawScope, widgetFrame2, pathEffect, j);
        int numberKeyPositions = this.transition.getNumberKeyPositions(widgetFrame);
        new MotionRenderDebug(23.0f).draw(AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas()), this.transition.getMotion(widgetFrame.widget.stringId), 1000, 1, (int) f, (int) f2);
        if (numberKeyPositions == 0) {
            return;
        }
        float[] fArr = new float[numberKeyPositions];
        float[] fArr2 = new float[numberKeyPositions];
        float[] fArr3 = new float[numberKeyPositions];
        this.transition.fillKeyPositions(widgetFrame, fArr, fArr2, fArr3);
        int i = numberKeyPositions - 1;
        if (i < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            float f3 = fArr3[i2] / 100.0f;
            float f4 = 1 - f3;
            float width = (widgetFrame.width() * f4) + (widgetFrame2.width() * f3);
            float height = (f4 * widgetFrame.height()) + (f3 * widgetFrame2.height());
            float f5 = (fArr[i2] * f) + (width / 2.0f);
            float f6 = (fArr2[i2] * f2) + (height / 2.0f);
            Path Path = AndroidPath_androidKt.Path();
            Path.moveTo(f5 - 20.0f, f6);
            Path.lineTo(f5, f6 + 20.0f);
            Path.lineTo(f5 + 20.0f, f6);
            Path.lineTo(f5, f6 - 20.0f);
            Path.close();
            DrawScope.CC.m3613drawPathLG529CI$default(drawScope, Path, j, 1.0f, new Stroke(3.0f, 0.0f, 0, 0, null, 30, null), null, 0, 48, null);
            if (i2 == i) {
                return;
            }
            i2++;
        }
    }

    /* renamed from: drawFrame-g2O1Hgs  reason: not valid java name */
    private final void m5717drawFrameg2O1Hgs(DrawScope drawScope, WidgetFrame widgetFrame, PathEffect pathEffect, long j) {
        if (widgetFrame.isDefaultTransform()) {
            DrawScope.CC.m3617drawRectnJ9OG0$default(drawScope, j, OffsetKt.Offset(widgetFrame.left, widgetFrame.top), SizeKt.Size(widgetFrame.width(), widgetFrame.height()), 0.0f, new Stroke(3.0f, 0.0f, 0, 0, pathEffect, 14, null), null, 0, 104, null);
            return;
        }
        Matrix matrix = new Matrix();
        if (!Float.isNaN(widgetFrame.rotationZ)) {
            matrix.preRotate(widgetFrame.rotationZ, widgetFrame.centerX(), widgetFrame.centerY());
        }
        matrix.preScale(Float.isNaN(widgetFrame.scaleX) ? 1.0f : widgetFrame.scaleX, Float.isNaN(widgetFrame.scaleY) ? 1.0f : widgetFrame.scaleY, widgetFrame.centerX(), widgetFrame.centerY());
        float[] fArr = {widgetFrame.left, widgetFrame.top, widgetFrame.right, widgetFrame.top, widgetFrame.right, widgetFrame.bottom, widgetFrame.left, widgetFrame.bottom};
        matrix.mapPoints(fArr);
        DrawScope.CC.m3609drawLineNGM6Ib0$default(drawScope, j, OffsetKt.Offset(fArr[0], fArr[1]), OffsetKt.Offset(fArr[2], fArr[3]), 3.0f, 0, pathEffect, 0.0f, null, 0, 464, null);
        DrawScope.CC.m3609drawLineNGM6Ib0$default(drawScope, j, OffsetKt.Offset(fArr[2], fArr[3]), OffsetKt.Offset(fArr[4], fArr[5]), 3.0f, 0, pathEffect, 0.0f, null, 0, 464, null);
        DrawScope.CC.m3609drawLineNGM6Ib0$default(drawScope, j, OffsetKt.Offset(fArr[4], fArr[5]), OffsetKt.Offset(fArr[6], fArr[7]), 3.0f, 0, pathEffect, 0.0f, null, 0, 464, null);
        DrawScope.CC.m3609drawLineNGM6Ib0$default(drawScope, j, OffsetKt.Offset(fArr[6], fArr[7]), OffsetKt.Offset(fArr[0], fArr[1]), 3.0f, 0, pathEffect, 0.0f, null, 0, 464, null);
    }

    /* renamed from: getCustomColor-XeAY9LY  reason: not valid java name */
    public final long m5723getCustomColorXeAY9LY(String id, String name, float f) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!this.transition.contains(id)) {
            return Color.Companion.m3092getBlack0d7_KjU();
        }
        this.transition.interpolate(getRoot().getWidth(), getRoot().getHeight(), f);
        return ColorKt.Color(this.transition.getInterpolated(id).getCustomColor(name));
    }

    public final float getCustomFloat(String id, String name, float f) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.transition.contains(id)) {
            this.transition.interpolate(getRoot().getWidth(), getRoot().getHeight(), f);
            return this.transition.getInterpolated(id).getCustomFloat(name);
        }
        return 0.0f;
    }

    public final void clearConstraintSets() {
        this.transition.clear();
        getFrameCache().clear();
    }

    public final void initWith(ConstraintSet start, ConstraintSet end, Density density, LayoutDirection layoutDirection, TransitionImpl transitionImpl, float f) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        clearConstraintSets();
        State state = new State(density);
        state.setLayoutDirection(layoutDirection);
        start.applyTo(state, CollectionsKt.emptyList());
        start.applyTo(this.transition, 0);
        state.apply(getRoot());
        this.transition.updateFrom(getRoot(), 0);
        start.applyTo(state, CollectionsKt.emptyList());
        end.applyTo(this.transition, 1);
        state.apply(getRoot());
        this.transition.updateFrom(getRoot(), 1);
        this.transition.interpolate(0, 0, f);
        if (transitionImpl != null) {
            transitionImpl.applyAllTo(this.transition);
        }
    }
}
