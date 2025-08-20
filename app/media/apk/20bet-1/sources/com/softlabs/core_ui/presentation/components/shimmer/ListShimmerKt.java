package com.softlabs.core_ui.presentation.components.shimmer;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.softlabs.core_ui.presentation.ui.theme.Dimensions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
/* compiled from: ListShimmer.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\u001a(\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001aS\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0003H\u0007ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aS\u0010\u0013\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0003H\u0007ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0012\u001au\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001e\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002"}, d2 = {"AnimatedSweepGradient", "", "animationDuration", "", "colors", "", "Landroidx/compose/ui/graphics/Color;", "(ILjava/util/List;Landroidx/compose/runtime/Composer;II)V", "ShimmerProgressIndicator", "roundedCornerShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "bgColors", "progressColor", "itemHeight", "Landroidx/compose/ui/unit/Dp;", "loaderPadding", "duration", "ShimmerProgressIndicator-RLL6an4", "(Landroidx/compose/foundation/shape/RoundedCornerShape;Ljava/util/List;JFFILandroidx/compose/runtime/Composer;II)V", "ShimmerView", "ShimmerView-RLL6an4", "SimpleListShimmer", "modifier", "Landroidx/compose/ui/Modifier;", "itemCount", "withGradientShadow", "", "SimpleListShimmer-S0FDPhg", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/shape/RoundedCornerShape;Ljava/util/List;JFFIIZLandroidx/compose/runtime/Composer;II)V", "SimpleListShimmerPreview", "(Landroidx/compose/runtime/Composer;I)V", "core-ui_bet20com_productionRelease", "animatedRotation", ""}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ListShimmerKt {
    /* JADX WARN: Removed duplicated region for block: B:107:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* renamed from: SimpleListShimmer-S0FDPhg  reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7165SimpleListShimmerS0FDPhg(androidx.compose.ui.Modifier r25, androidx.compose.foundation.shape.RoundedCornerShape r26, java.util.List<androidx.compose.ui.graphics.Color> r27, long r28, float r30, float r31, int r32, int r33, boolean r34, androidx.compose.runtime.Composer r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 1055
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.core_ui.presentation.components.shimmer.ListShimmerKt.m7165SimpleListShimmerS0FDPhg(androidx.compose.ui.Modifier, androidx.compose.foundation.shape.RoundedCornerShape, java.util.List, long, float, float, int, int, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: ShimmerView-RLL6an4  reason: not valid java name */
    public static final void m7164ShimmerViewRLL6an4(final RoundedCornerShape roundedCornerShape, final List<Color> bgColors, long j, float f, float f2, int i, Composer composer, final int i2, final int i3) {
        Intrinsics.checkNotNullParameter(roundedCornerShape, "roundedCornerShape");
        Intrinsics.checkNotNullParameter(bgColors, "bgColors");
        Composer startRestartGroup = composer.startRestartGroup(381417632);
        ComposerKt.sourceInformation(startRestartGroup, "C(ShimmerView)P(5!1,4:c#ui.graphics.Color,2:c#ui.unit.Dp,3:c#ui.unit.Dp)");
        long m3103getWhite0d7_KjU = (i3 & 4) != 0 ? Color.Companion.m3103getWhite0d7_KjU() : j;
        float m7181getBigProgressBarHeightD9Ej5fM = (i3 & 8) != 0 ? Dimensions.INSTANCE.m7181getBigProgressBarHeightD9Ej5fM() : f;
        float m5363constructorimpl = (i3 & 16) != 0 ? Dp.m5363constructorimpl(3) : f2;
        int i4 = (i3 & 32) != 0 ? 2000 : i;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(381417632, i2, -1, "com.softlabs.core_ui.presentation.components.shimmer.ShimmerView (ListShimmer.kt:82)");
        }
        Modifier background$default = BackgroundKt.background$default(ClipKt.clip(SizeKt.m581height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), m7181getBigProgressBarHeightD9Ej5fM), roundedCornerShape), Brush.Companion.m3015horizontalGradient8A3gB4$default(Brush.Companion, bgColors, 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);
        Alignment center = Alignment.Companion.getCenter();
        startRestartGroup.startReplaceableGroup(733328855);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Box)P(2,1,3)69@3214L67,70@3286L130:Box.kt#2w3rfo");
        MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, startRestartGroup, 6);
        startRestartGroup.startReplaceableGroup(-1323940314);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
        Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(background$default);
        if (!(startRestartGroup.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        startRestartGroup.startReusableNode();
        if (startRestartGroup.getInserting()) {
            startRestartGroup.createNode(constructor);
        } else {
            startRestartGroup.useNode();
        }
        Composer m2666constructorimpl = Updater.m2666constructorimpl(startRestartGroup);
        Updater.m2673setimpl(m2666constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, 0);
        startRestartGroup.startReplaceableGroup(2058660585);
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1253629358, "C71@3331L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        final float f3 = m7181getBigProgressBarHeightD9Ej5fM;
        m7163ShimmerProgressIndicatorRLL6an4(roundedCornerShape, bgColors, m3103getWhite0d7_KjU, m7181getBigProgressBarHeightD9Ej5fM, m5363constructorimpl, i4, startRestartGroup, (i2 & 14) | 64 | (i2 & 896) | (i2 & 7168) | (57344 & i2) | (458752 & i2), 0);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endNode();
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        final long j2 = m3103getWhite0d7_KjU;
        final float f4 = m5363constructorimpl;
        final int i5 = i4;
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.shimmer.ListShimmerKt$ShimmerView$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i6) {
                ListShimmerKt.m7164ShimmerViewRLL6an4(RoundedCornerShape.this, bgColors, j2, f3, f4, i5, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
            }
        });
    }

    /* renamed from: ShimmerProgressIndicator-RLL6an4  reason: not valid java name */
    public static final void m7163ShimmerProgressIndicatorRLL6an4(final RoundedCornerShape roundedCornerShape, final List<Color> bgColors, long j, float f, float f2, int i, Composer composer, final int i2, final int i3) {
        Intrinsics.checkNotNullParameter(roundedCornerShape, "roundedCornerShape");
        Intrinsics.checkNotNullParameter(bgColors, "bgColors");
        Composer startRestartGroup = composer.startRestartGroup(245467671);
        ComposerKt.sourceInformation(startRestartGroup, "C(ShimmerProgressIndicator)P(5!1,4:c#ui.graphics.Color,2:c#ui.unit.Dp,3:c#ui.unit.Dp)");
        long m3103getWhite0d7_KjU = (i3 & 4) != 0 ? Color.Companion.m3103getWhite0d7_KjU() : j;
        float m7181getBigProgressBarHeightD9Ej5fM = (i3 & 8) != 0 ? Dimensions.INSTANCE.m7181getBigProgressBarHeightD9Ej5fM() : f;
        float m5363constructorimpl = (i3 & 16) != 0 ? Dp.m5363constructorimpl(3) : f2;
        int i4 = (i3 & 32) != 0 ? 2000 : i;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(245467671, i2, -1, "com.softlabs.core_ui.presentation.components.shimmer.ShimmerProgressIndicator (ListShimmer.kt:114)");
        }
        AnimatedSweepGradient(i4, CollectionsKt.listOf((Object[]) new Color[]{Color.m3056boximpl(Color.Companion.m3101getTransparent0d7_KjU()), Color.m3056boximpl(Color.Companion.m3101getTransparent0d7_KjU()), Color.m3056boximpl(m3103getWhite0d7_KjU)}), startRestartGroup, (i2 >> 15) & 14, 0);
        final int i5 = i4;
        BoxKt.Box(SizeKt.fillMaxWidth$default(BackgroundKt.background$default(ClipKt.clip(SizeKt.m581height3ABfNKs(PaddingKt.m548padding3ABfNKs(Modifier.Companion, m5363constructorimpl), m7181getBigProgressBarHeightD9Ej5fM), roundedCornerShape), Brush.Companion.m3015horizontalGradient8A3gB4$default(Brush.Companion, bgColors, 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), 0.0f, 1, null), startRestartGroup, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        final long j2 = m3103getWhite0d7_KjU;
        final float f3 = m7181getBigProgressBarHeightD9Ej5fM;
        final float f4 = m5363constructorimpl;
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.shimmer.ListShimmerKt$ShimmerProgressIndicator$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i6) {
                ListShimmerKt.m7163ShimmerProgressIndicatorRLL6an4(RoundedCornerShape.this, bgColors, j2, f3, f4, i5, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
            }
        });
    }

    public static final void AnimatedSweepGradient(int i, final List<Color> colors, Composer composer, final int i2, final int i3) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Composer startRestartGroup = composer.startRestartGroup(677092099);
        ComposerKt.sourceInformation(startRestartGroup, "C(AnimatedSweepGradient)");
        final int i4 = (i3 & 1) != 0 ? 2000 : i;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(677092099, i2, -1, "com.softlabs.core_ui.presentation.components.shimmer.AnimatedSweepGradient (ListShimmer.kt:133)");
        }
        InfiniteTransition rememberInfiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition(null, startRestartGroup, 0, 1);
        Integer valueOf = Integer.valueOf(i4);
        startRestartGroup.startReplaceableGroup(1157296644);
        ComposerKt.sourceInformation(startRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
        boolean changed = startRestartGroup.changed(valueOf);
        Object rememberedValue = startRestartGroup.rememberedValue();
        if (changed || rememberedValue == Composer.Companion.getEmpty()) {
            rememberedValue = (Function1) new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: com.softlabs.core_ui.presentation.components.shimmer.ListShimmerKt$AnimatedSweepGradient$animatedRotation$2$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(KeyframesSpec.KeyframesSpecConfig<Float> keyframes) {
                    Intrinsics.checkNotNullParameter(keyframes, "$this$keyframes");
                    keyframes.setDurationMillis(i4);
                    keyframes.at(Float.valueOf(0.0f), 0);
                    keyframes.at(Float.valueOf(360.0f), i4);
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue);
        }
        startRestartGroup.endReplaceableGroup();
        final State<Float> animateFloat = InfiniteTransitionKt.animateFloat(rememberInfiniteTransition, 90.0f, 360.0f, AnimationSpecKt.m131infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) rememberedValue), RepeatMode.Restart, 0L, 4, null), null, startRestartGroup, (InfiniteRepeatableSpec.$stable << 9) | InfiniteTransition.$stable | 432, 8);
        Modifier aspectRatio = AspectRatioKt.aspectRatio(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), 0.5f, false);
        startRestartGroup.startReplaceableGroup(733328855);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Box)P(2,1,3)69@3214L67,70@3286L130:Box.kt#2w3rfo");
        MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, startRestartGroup, 0);
        startRestartGroup.startReplaceableGroup(-1323940314);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
        Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(aspectRatio);
        if (!(startRestartGroup.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        startRestartGroup.startReusableNode();
        if (startRestartGroup.getInserting()) {
            startRestartGroup.createNode(constructor);
        } else {
            startRestartGroup.useNode();
        }
        Composer m2666constructorimpl = Updater.m2666constructorimpl(startRestartGroup);
        Updater.m2673setimpl(m2666constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, 0);
        startRestartGroup.startReplaceableGroup(2058660585);
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1253629358, "C71@3331L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        CanvasKt.Canvas(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), new Function1<DrawScope, Unit>() { // from class: com.softlabs.core_ui.presentation.components.shimmer.ListShimmerKt$AnimatedSweepGradient$1$1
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
            public final void invoke2(DrawScope Canvas) {
                float AnimatedSweepGradient$lambda$4;
                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                float coerceAtLeast = RangesKt.coerceAtLeast(Size.m2863getWidthimpl(Canvas.mo3537getSizeNHjbRc()), Size.m2860getHeightimpl(Canvas.mo3537getSizeNHjbRc())) * 2.0f;
                AnimatedSweepGradient$lambda$4 = ListShimmerKt.AnimatedSweepGradient$lambda$4(animateFloat);
                List<Color> list = colors;
                long mo3536getCenterF1C5BW0 = Canvas.mo3536getCenterF1C5BW0();
                DrawContext drawContext = Canvas.getDrawContext();
                long mo3543getSizeNHjbRc = drawContext.mo3543getSizeNHjbRc();
                drawContext.getCanvas().save();
                drawContext.getTransform().mo3549rotateUv8p0NA(AnimatedSweepGradient$lambda$4, mo3536getCenterF1C5BW0);
                DrawScope.CC.m3616drawRectAsUm42w$default(Canvas, Brush.Companion.m3021sweepGradientUv8p0NA$default(Brush.Companion, list, 0L, 2, (Object) null), 0L, androidx.compose.ui.geometry.SizeKt.Size(coerceAtLeast, coerceAtLeast), 0.0f, null, null, 0, 122, null);
                drawContext.getCanvas().restore();
                drawContext.mo3544setSizeuvyYCjk(mo3543getSizeNHjbRc);
            }
        }, startRestartGroup, 6);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endNode();
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.shimmer.ListShimmerKt$AnimatedSweepGradient$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i5) {
                ListShimmerKt.AnimatedSweepGradient(i4, colors, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
            }
        });
    }

    public static final void SimpleListShimmerPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(71143342);
        ComposerKt.sourceInformation(startRestartGroup, "C(SimpleListShimmerPreview)");
        if (i != 0 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(71143342, i, -1, "com.softlabs.core_ui.presentation.components.shimmer.SimpleListShimmerPreview (ListShimmer.kt:168)");
            }
            float f = 16;
            m7165SimpleListShimmerS0FDPhg(PaddingKt.m552paddingqDBjuR0$default(Modifier.Companion, Dp.m5363constructorimpl(f), Dp.m5363constructorimpl(f), Dp.m5363constructorimpl(f), 0.0f, 8, null), RoundedCornerShapeKt.m811RoundedCornerShape0680j_4(Dp.m5363constructorimpl(6)), null, ColorKt.Color(4281221464L), Dimensions.INSTANCE.m7181getBigProgressBarHeightD9Ej5fM(), Dp.m5363constructorimpl(4), PathInterpolatorCompat.MAX_NUM_POINTS, 5, false, startRestartGroup, 14380032, 260);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.shimmer.ListShimmerKt$SimpleListShimmerPreview$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                ListShimmerKt.SimpleListShimmerPreview(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float AnimatedSweepGradient$lambda$4(State<Float> state) {
        return state.getValue().floatValue();
    }
}
