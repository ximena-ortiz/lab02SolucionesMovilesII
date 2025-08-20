package com.softlabs.core_ui.presentation.components.wheel_picker;

import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import com.google.firebase.analytics.FirebaseAnalytics;
import dev.chrisbanes.snapper.SnapperLayoutInfo;
import dev.chrisbanes.snapper.SnapperLayoutItemInfo;
import io.sentry.protocol.ViewHierarchyNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: WheelPicker.kt */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aÐ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00122F\u0010\u0016\u001aB\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\u001b¢\u0006\u0002\b\u001cH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\u001f\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010#\u001a-\u0010$\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010#\u001a-\u0010%\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010#\u001a\u0017\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020\"H\u0002¢\u0006\u0002\u0010'\u001a'\u0010(\u001a\u00020\u0005*\u00020\u00052\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\fø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b+\u0010,\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006-"}, d2 = {"WheelPicker", "", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "modifier", "Landroidx/compose/ui/Modifier;", "count", "", "rowCount", ViewHierarchyNode.JsonKeys.HEIGHT, "Landroidx/compose/ui/unit/Dp;", "separatorColor", "Landroidx/compose/ui/graphics/Color;", "selectorProperties", "Lcom/softlabs/core_ui/presentation/components/wheel_picker/SelectorProperties;", "userScrollEnabled", "", "onScrollFinished", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "snappedIndex", FirebaseAnalytics.Param.CONTENT, "Lkotlin/Function3;", "Landroidx/compose/foundation/lazy/LazyItemScope;", FirebaseAnalytics.Param.INDEX, "isSelected", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "WheelPicker-g6exlyQ", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/Modifier;IIFLandroidx/compose/ui/graphics/Color;Lcom/softlabs/core_ui/presentation/components/wheel_picker/SelectorProperties;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;II)V", "calculateAnimatedAlpha", "", "snapperLayoutInfo", "Ldev/chrisbanes/snapper/SnapperLayoutInfo;", "(Landroidx/compose/foundation/lazy/LazyListState;Ldev/chrisbanes/snapper/SnapperLayoutInfo;IILandroidx/compose/runtime/Composer;I)F", "calculateAnimatedRotationX", "calculateAnimatedScale", "calculateSnappedItemIndex", "(Ldev/chrisbanes/snapper/SnapperLayoutInfo;)Ljava/lang/Integer;", "topBottomBorder", "strokeWidth", "color", "topBottomBorder-H2RKhps", "(Landroidx/compose/ui/Modifier;FJ)Landroidx/compose/ui/Modifier;", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class WheelPickerKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* renamed from: WheelPicker-g6exlyQ  reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7177WheelPickerg6exlyQ(final androidx.compose.foundation.lazy.LazyListState r35, androidx.compose.ui.Modifier r36, final int r37, final int r38, float r39, androidx.compose.ui.graphics.Color r40, com.softlabs.core_ui.presentation.components.wheel_picker.SelectorProperties r41, boolean r42, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r43, final kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.LazyItemScope, ? super java.lang.Integer, ? super java.lang.Boolean, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, androidx.compose.runtime.Composer r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.core_ui.presentation.components.wheel_picker.WheelPickerKt.m7177WheelPickerg6exlyQ(androidx.compose.foundation.lazy.LazyListState, androidx.compose.ui.Modifier, int, int, float, androidx.compose.ui.graphics.Color, com.softlabs.core_ui.presentation.components.wheel_picker.SelectorProperties, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function5, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer calculateSnappedItemIndex(SnapperLayoutInfo snapperLayoutInfo) {
        SnapperLayoutItemInfo currentItem = snapperLayoutInfo.getCurrentItem();
        Integer valueOf = currentItem != null ? Integer.valueOf(currentItem.getIndex()) : null;
        SnapperLayoutItemInfo currentItem2 = snapperLayoutInfo.getCurrentItem();
        boolean z = false;
        if (currentItem2 != null && currentItem2.getOffset() == 0) {
            z = true;
        }
        return (z || valueOf == null) ? valueOf : Integer.valueOf(valueOf.intValue() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
        if (r3 >= 0.17f) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float calculateAnimatedAlpha(final androidx.compose.foundation.lazy.LazyListState r3, dev.chrisbanes.snapper.SnapperLayoutInfo r4, int r5, int r6, androidx.compose.runtime.Composer r7, int r8) {
        /*
            r0 = 1643291763(0x61f2a473, float:5.5949524E20)
            r7.startReplaceableGroup(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.softlabs.core_ui.presentation.components.wheel_picker.calculateAnimatedAlpha (WheelPicker.kt:145)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r1, r2)
        L12:
            int r4 = r4.distanceToIndexSnap(r5)
            int r4 = java.lang.Math.abs(r4)
            r5 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r7.startReplaceableGroup(r5)
            java.lang.String r5 = "CC(remember):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r5)
            java.lang.Object r5 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r5 != r8) goto L3f
            com.softlabs.core_ui.presentation.components.wheel_picker.WheelPickerKt$calculateAnimatedAlpha$layoutInfo$1$1 r5 = new com.softlabs.core_ui.presentation.components.wheel_picker.WheelPickerKt$calculateAnimatedAlpha$layoutInfo$1$1
            r5.<init>()
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            androidx.compose.runtime.State r5 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r5)
            r7.updateRememberedValue(r5)
        L3f:
            r7.endReplaceableGroup()
            androidx.compose.runtime.State r5 = (androidx.compose.runtime.State) r5
            java.lang.Object r3 = r5.getValue()
            androidx.compose.foundation.lazy.LazyListLayoutInfo r3 = (androidx.compose.foundation.lazy.LazyListLayoutInfo) r3
            long r0 = r3.mo650getViewportSizeYbymL2g()
            int r3 = androidx.compose.ui.unit.IntSize.m5522getHeightimpl(r0)
            float r3 = (float) r3
            float r5 = (float) r6
            float r3 = r3 / r5
            r5 = 1
            r6 = 0
            if (r4 < 0) goto L5e
            int r8 = (int) r3
            if (r4 > r8) goto L5e
            r8 = r5
            goto L5f
        L5e:
            r8 = r6
        L5f:
            if (r8 == 0) goto L68
            float r4 = (float) r4
            float r4 = r4 / r3
            r3 = 1068708659(0x3fb33333, float:1.4)
            float r3 = r3 - r4
            goto L8d
        L68:
            int r8 = (int) r3
            int r8 = r8 + r5
            r0 = 3
            float r0 = (float) r0
            float r0 = r0 * r3
            int r0 = (int) r0
            if (r4 > r0) goto L73
            if (r8 > r4) goto L73
            goto L74
        L73:
            r5 = r6
        L74:
            r6 = 1043207291(0x3e2e147b, float:0.17)
            if (r5 == 0) goto L8c
            float r4 = (float) r4
            float r4 = r4 / r3
            r3 = 10
            float r3 = (float) r3
            float r4 = r4 / r3
            r3 = 1036831949(0x3dcccccd, float:0.1)
            float r4 = r4 - r3
            r3 = 1051931443(0x3eb33333, float:0.35)
            float r3 = r3 - r4
            int r4 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r4 < 0) goto L8c
            goto L8d
        L8c:
            r3 = r6
        L8d:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L96
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L96:
            r7.endReplaceableGroup()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.core_ui.presentation.components.wheel_picker.WheelPickerKt.calculateAnimatedAlpha(androidx.compose.foundation.lazy.LazyListState, dev.chrisbanes.snapper.SnapperLayoutInfo, int, int, androidx.compose.runtime.Composer, int):float");
    }

    private static final float calculateAnimatedScale(final LazyListState lazyListState, SnapperLayoutInfo snapperLayoutInfo, int i, int i2, Composer composer, int i3) {
        composer.startReplaceableGroup(-1434370977);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1434370977, i3, -1, "com.softlabs.core_ui.presentation.components.wheel_picker.calculateAnimatedScale (WheelPicker.kt:175)");
        }
        int distanceToIndexSnap = snapperLayoutInfo.distanceToIndexSnap(i);
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "CC(remember):Composables.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.Companion.getEmpty()) {
            rememberedValue = SnapshotStateKt.derivedStateOf(new Function0<LazyListLayoutInfo>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelPickerKt$calculateAnimatedScale$layoutInfo$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final LazyListLayoutInfo invoke() {
                    return LazyListState.this.getLayoutInfo();
                }
            });
            composer.updateRememberedValue(rememberedValue);
        }
        composer.endReplaceableGroup();
        float abs = 1 - Math.abs((distanceToIndexSnap / (IntSize.m5522getHeightimpl(((LazyListLayoutInfo) ((State) rememberedValue).getValue()).mo650getViewportSizeYbymL2g()) / i2)) * 0.1f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return abs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float calculateAnimatedRotationX(final LazyListState lazyListState, SnapperLayoutInfo snapperLayoutInfo, int i, int i2, Composer composer, int i3) {
        composer.startReplaceableGroup(422336815);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(422336815, i3, -1, "com.softlabs.core_ui.presentation.components.wheel_picker.calculateAnimatedRotationX (WheelPicker.kt:191)");
        }
        int distanceToIndexSnap = snapperLayoutInfo.distanceToIndexSnap(i);
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "CC(remember):Composables.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.Companion.getEmpty()) {
            rememberedValue = SnapshotStateKt.derivedStateOf(new Function0<LazyListLayoutInfo>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelPickerKt$calculateAnimatedRotationX$layoutInfo$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final LazyListLayoutInfo invoke() {
                    return LazyListState.this.getLayoutInfo();
                }
            });
            composer.updateRememberedValue(rememberedValue);
        }
        composer.endReplaceableGroup();
        float m5522getHeightimpl = (distanceToIndexSnap / (IntSize.m5522getHeightimpl(((LazyListLayoutInfo) ((State) rememberedValue).getValue()).mo650getViewportSizeYbymL2g()) / i2)) * (-10.0f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return m5522getHeightimpl;
    }

    /* renamed from: topBottomBorder-H2RKhps  reason: not valid java name */
    public static final Modifier m7178topBottomBorderH2RKhps(Modifier topBottomBorder, final float f, final long j) {
        Intrinsics.checkNotNullParameter(topBottomBorder, "$this$topBottomBorder");
        return ComposedModifierKt.composed$default(topBottomBorder, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelPickerKt$topBottomBorder$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
                return invoke(modifier, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                composer.startReplaceableGroup(-822164543);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-822164543, i, -1, "com.softlabs.core_ui.presentation.components.wheel_picker.topBottomBorder.<anonymous> (WheelPicker.kt:202)");
                }
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(CompositionLocalsKt.getLocalDensity());
                ComposerKt.sourceInformationMarkerEnd(composer);
                final float mo388toPx0680j_4 = ((Density) consume).mo388toPx0680j_4(f);
                Modifier.Companion companion = Modifier.Companion;
                Float valueOf = Float.valueOf(mo388toPx0680j_4);
                Color m3056boximpl = Color.m3056boximpl(j);
                final long j2 = j;
                composer.startReplaceableGroup(511388516);
                ComposerKt.sourceInformation(composer, "CC(remember)P(1,2):Composables.kt#9igjgp");
                boolean changed = composer.changed(valueOf) | composer.changed(m3056boximpl);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                    rememberedValue = (Function1) new Function1<DrawScope, Unit>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelPickerKt$topBottomBorder$1$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                            invoke2(drawScope);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2(DrawScope drawBehind) {
                            Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
                            float m2863getWidthimpl = Size.m2863getWidthimpl(drawBehind.mo3537getSizeNHjbRc());
                            float m2860getHeightimpl = Size.m2860getHeightimpl(drawBehind.mo3537getSizeNHjbRc()) - (mo388toPx0680j_4 / 2);
                            Brush m3015horizontalGradient8A3gB4$default = Brush.Companion.m3015horizontalGradient8A3gB4$default(Brush.Companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m3056boximpl(Color.m3065copywmQWz5c$default(j2, 0.0f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m3056boximpl(j2), Color.m3056boximpl(Color.m3065copywmQWz5c$default(j2, 0.0f, 0.0f, 0.0f, 0.0f, 14, null))}), 0.0f, 0.0f, 0, 14, (Object) null);
                            DrawScope.CC.m3608drawLine1RTmtNc$default(drawBehind, m3015horizontalGradient8A3gB4$default, OffsetKt.Offset(0.0f, 0.0f), OffsetKt.Offset(m2863getWidthimpl, 0.0f), mo388toPx0680j_4, 0, null, 0.0f, null, 0, 496, null);
                            DrawScope.CC.m3608drawLine1RTmtNc$default(drawBehind, m3015horizontalGradient8A3gB4$default, OffsetKt.Offset(0.0f, m2860getHeightimpl), OffsetKt.Offset(m2863getWidthimpl, m2860getHeightimpl), mo388toPx0680j_4, 0, null, 0.0f, null, 0, 496, null);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                composer.endReplaceableGroup();
                Modifier drawBehind = DrawModifierKt.drawBehind(companion, (Function1) rememberedValue);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceableGroup();
                return drawBehind;
            }
        }, 1, null);
    }
}
