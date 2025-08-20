package com.softlabs.core_ui.presentation.components.progressbar;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.softlabs.core_ui.presentation.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ComboBoostView.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aZ\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011\u001a5\u0010\u0012\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"ComboBoostView", "", "modifier", "Landroidx/compose/ui/Modifier;", "oddValue", "", "progress", "", "maxProgress", "maxDisableProgress", "progressColors", "", "Landroidx/compose/ui/graphics/Color;", "onInfoClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;FIIILjava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ComboBoostViewPreview", "(Landroidx/compose/runtime/Composer;I)V", "bottomShadow", "color", "alpha", "allHeight", "Landroidx/compose/ui/unit/Dp;", "bottomShadow-fOGDGlw", "(Landroidx/compose/ui/Modifier;JFF)Landroidx/compose/ui/Modifier;", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComboBoostViewKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ComboBoostView(androidx.compose.ui.Modifier r41, final float r42, final int r43, final int r44, int r45, java.util.List<androidx.compose.ui.graphics.Color> r46, final kotlin.jvm.functions.Function0<kotlin.Unit> r47, androidx.compose.runtime.Composer r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.core_ui.presentation.components.progressbar.ComboBoostViewKt.ComboBoostView(androidx.compose.ui.Modifier, float, int, int, int, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: bottomShadow-fOGDGlw$default  reason: not valid java name */
    public static /* synthetic */ Modifier m7156bottomShadowfOGDGlw$default(Modifier modifier, long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Color.Companion.m3092getBlack0d7_KjU();
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = Dp.m5363constructorimpl(0);
        }
        return m7155bottomShadowfOGDGlw(modifier, j, f, f2);
    }

    /* renamed from: bottomShadow-fOGDGlw  reason: not valid java name */
    public static final Modifier m7155bottomShadowfOGDGlw(Modifier bottomShadow, final long j, final float f, final float f2) {
        Intrinsics.checkNotNullParameter(bottomShadow, "$this$bottomShadow");
        return DrawModifierKt.drawBehind(bottomShadow, new Function1<DrawScope, Unit>() { // from class: com.softlabs.core_ui.presentation.components.progressbar.ComboBoostViewKt$bottomShadow$1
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
                float m2860getHeightimpl;
                Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
                int m3120toArgb8_81llA = ColorKt.m3120toArgb8_81llA(j);
                int m3120toArgb8_81llA2 = ColorKt.m3120toArgb8_81llA(Color.m3065copywmQWz5c$default(j, f, 0.0f, 0.0f, 0.0f, 14, null));
                float f3 = f2;
                Canvas canvas = drawBehind.getDrawContext().getCanvas();
                float f4 = drawBehind.mo388toPx0680j_4(Dp.m5363constructorimpl(8));
                Paint Paint = AndroidPaint_androidKt.Paint();
                android.graphics.Paint asFrameworkPaint = Paint.asFrameworkPaint();
                asFrameworkPaint.setColor(m3120toArgb8_81llA2);
                asFrameworkPaint.setShadowLayer(f4, 0.0f, 0.0f, m3120toArgb8_81llA);
                float f5 = 2;
                float f6 = f4 / f5;
                float f7 = 0.0f - f6;
                float m2860getHeightimpl2 = Size.m2860getHeightimpl(drawBehind.mo3537getSizeNHjbRc()) / f5;
                float m2863getWidthimpl = Size.m2863getWidthimpl(drawBehind.mo3537getSizeNHjbRc()) + f6;
                if (Dp.m5362compareTo0680j_4(f3, Dp.m5363constructorimpl(0)) > 0) {
                    m2860getHeightimpl = drawBehind.mo388toPx0680j_4(f3);
                } else {
                    m2860getHeightimpl = Size.m2860getHeightimpl(drawBehind.mo3537getSizeNHjbRc());
                }
                canvas.drawRoundRect(f7, m2860getHeightimpl2, m2863getWidthimpl, m2860getHeightimpl, 0.0f, 0.0f, Paint);
            }
        });
    }

    public static final void ComboBoostViewPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1370143673);
        ComposerKt.sourceInformation(startRestartGroup, "C(ComboBoostViewPreview)");
        if (i != 0 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1370143673, i, -1, "com.softlabs.core_ui.presentation.components.progressbar.ComboBoostViewPreview (ComboBoostView.kt:112)");
            }
            ThemeKt.SoftLabTheme(ComposableLambdaKt.composableLambda(startRestartGroup, 1554972748, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.progressbar.ComboBoostViewKt$ComboBoostViewPreview$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    if ((i2 & 11) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1554972748, i2, -1, "com.softlabs.core_ui.presentation.components.progressbar.ComboBoostViewPreview.<anonymous> (ComboBoostView.kt:124)");
                        }
                        composer2.startReplaceableGroup(-483455358);
                        ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)75@3779L61,76@3845L133:Column.kt#2w3rfo");
                        int i3 = 0;
                        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(Modifier.Companion);
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer m2666constructorimpl = Updater.m2666constructorimpl(composer2);
                        Updater.m2673setimpl(m2666constructorimpl, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        ComposerKt.sourceInformationMarkerStart(composer2, 276693570, "C77@3893L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComboBoostViewKt.ComboBoostViewPreview$ComboBoostWithSpacer(0, 21, composer2, 54);
                        composer2.startReplaceableGroup(1090244385);
                        int i4 = 1;
                        do {
                            int i5 = i3;
                            i3 = i4;
                            i4 = i5 + i3;
                            ComboBoostViewKt.ComboBoostViewPreview$ComboBoostWithSpacer(i3, 21, composer2, 48);
                        } while (i4 <= 21);
                        composer2.endReplaceableGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), startRestartGroup, 6);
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
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.progressbar.ComboBoostViewKt$ComboBoostViewPreview$2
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
                ComboBoostViewKt.ComboBoostViewPreview(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ComboBoostViewPreview$ComboBoostWithSpacer(int i, int i2, Composer composer, int i3) {
        composer.startReplaceableGroup(1917972920);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1917972920, i3, -1, "com.softlabs.core_ui.presentation.components.progressbar.ComboBoostViewPreview.ComboBoostWithSpacer (ComboBoostView.kt:114)");
        }
        int i4 = i3 << 6;
        ComboBoostView(null, 1 + (i / i2), i, i2, 10, null, new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.progressbar.ComboBoostViewKt$ComboBoostViewPreview$ComboBoostWithSpacer$1
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        }, composer, (i4 & 896) | 1597440 | (i4 & 7168), 33);
        SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(2)), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
    }
}
