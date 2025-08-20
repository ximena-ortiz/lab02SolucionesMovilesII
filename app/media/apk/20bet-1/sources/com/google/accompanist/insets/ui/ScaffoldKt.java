package com.google.accompanist.insets.ui;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.FabPosition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Scaffold.kt */
@Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a¬\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0013\b\u0002\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0002\b\u00132\u0013\b\u0002\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0002\b\u00132\u0019\b\u0002\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0002\b\u00132\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2 \b\u0002\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\f\u0018\u00010\u0016¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u001f2\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00012\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020%2\b\b\u0002\u0010)\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020\t2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0002\b\u0013H\u0007ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a\u0092\u0001\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u001a2\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0002\b\u00132\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0002\b\u00132\u0011\u00101\u001a\r\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0002\b\u00132\u0011\u00102\u001a\r\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0002\b\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0002\b\u00132\u0006\u0010*\u001a\u00020\tH\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b3\u00104\"\u0013\u0010\u0000\u001a\u00020\u0001X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0002\"\u001c\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u00065"}, d2 = {"FabSpacing", "Landroidx/compose/ui/unit/Dp;", "F", "LocalFabPlacement", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/google/accompanist/insets/ui/FabPlacement;", "getLocalFabPlacement", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalScaffoldPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getLocalScaffoldPadding", "Scaffold", "", "modifier", "Landroidx/compose/ui/Modifier;", "scaffoldState", "Landroidx/compose/material/ScaffoldState;", "topBar", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "bottomBar", "snackbarHost", "Lkotlin/Function1;", "Landroidx/compose/material/SnackbarHostState;", "floatingActionButton", "floatingActionButtonPosition", "Landroidx/compose/material/FabPosition;", "isFloatingActionButtonDocked", "", "drawerContent", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "drawerGesturesEnabled", "drawerShape", "Landroidx/compose/ui/graphics/Shape;", "drawerElevation", "drawerBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "drawerContentColor", "drawerScrimColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "contentPadding", FirebaseAnalytics.Param.CONTENT, "Scaffold-h0nUXl4", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/ScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/Shape;FJJJJJLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "ScaffoldLayout", "isFabDocked", "fabPosition", "snackbar", "fab", "ScaffoldLayout-i1QSOvI", "(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)V", "insets-ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ScaffoldKt {
    private static final ProvidableCompositionLocal<PaddingValues> LocalScaffoldPadding = CompositionLocalKt.staticCompositionLocalOf(new Function0<PaddingValues>() { // from class: com.google.accompanist.insets.ui.ScaffoldKt$LocalScaffoldPadding$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PaddingValues invoke() {
            return PaddingKt.m541PaddingValues0680j_4(Dp.m5363constructorimpl(0));
        }
    });
    private static final ProvidableCompositionLocal<FabPlacement> LocalFabPlacement = CompositionLocalKt.staticCompositionLocalOf(new Function0<FabPlacement>() { // from class: com.google.accompanist.insets.ui.ScaffoldKt$LocalFabPlacement$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FabPlacement invoke() {
            return null;
        }
    });
    private static final float FabSpacing = Dp.m5363constructorimpl(16);

    public static final ProvidableCompositionLocal<PaddingValues> getLocalScaffoldPadding() {
        return LocalScaffoldPadding;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:323:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0140  */
    /* renamed from: Scaffold-h0nUXl4  reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6183Scaffoldh0nUXl4(androidx.compose.ui.Modifier r35, androidx.compose.material.ScaffoldState r36, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, kotlin.jvm.functions.Function3<? super androidx.compose.material.SnackbarHostState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, int r41, boolean r42, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r43, boolean r44, androidx.compose.ui.graphics.Shape r45, float r46, long r47, long r49, long r51, long r53, long r55, androidx.compose.foundation.layout.PaddingValues r57, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.PaddingValues, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r58, androidx.compose.runtime.Composer r59, final int r60, final int r61, final int r62) {
        /*
            Method dump skipped, instructions count: 1363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.accompanist.insets.ui.ScaffoldKt.m6183Scaffoldh0nUXl4(androidx.compose.ui.Modifier, androidx.compose.material.ScaffoldState, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, int, boolean, kotlin.jvm.functions.Function3, boolean, androidx.compose.ui.graphics.Shape, float, long, long, long, long, long, androidx.compose.foundation.layout.PaddingValues, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ScaffoldLayout-i1QSOvI  reason: not valid java name */
    public static final void m6184ScaffoldLayouti1QSOvI(final boolean z, final int i, final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final Function2<? super Composer, ? super Integer, Unit> function24, final PaddingValues paddingValues, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-539348828);
        int i4 = (i2 & 14) == 0 ? (startRestartGroup.changed(z) ? 4 : 2) | i2 : i2;
        if ((i2 & 112) == 0) {
            i4 |= startRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= startRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i4 |= startRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i4 |= startRestartGroup.changedInstance(function22) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i4 |= startRestartGroup.changedInstance(function23) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i4 |= startRestartGroup.changedInstance(function24) ? 1048576 : 524288;
        }
        if ((29360128 & i2) == 0) {
            i4 |= startRestartGroup.changed(paddingValues) ? 8388608 : 4194304;
        }
        final int i5 = i4;
        if ((23967451 & i5) != 4793490 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-539348828, i5, -1, "com.google.accompanist.insets.ui.ScaffoldLayout (Scaffold.kt:175)");
            }
            startRestartGroup.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation(startRestartGroup, "CC(remember):Composables.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new MutablePaddingValues();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            startRestartGroup.endReplaceableGroup();
            final MutablePaddingValues mutablePaddingValues = (MutablePaddingValues) rememberedValue;
            Object[] objArr = {function2, function22, function23, FabPosition.m1174boximpl(i), Boolean.valueOf(z), function24, paddingValues, mutablePaddingValues, function3};
            startRestartGroup.startReplaceableGroup(-568225417);
            ComposerKt.sourceInformation(startRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
            boolean z2 = false;
            for (int i6 = 0; i6 < 9; i6++) {
                z2 |= startRestartGroup.changed(objArr[i6]);
            }
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.Companion.getEmpty()) {
                i3 = 0;
                composer2 = startRestartGroup;
                rememberedValue2 = (Function2) new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: com.google.accompanist.insets.ui.ScaffoldKt$ScaffoldLayout$1$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                        return m6186invoke0kLqBqw(subcomposeMeasureScope, constraints.m5313unboximpl());
                    }

                    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
                    public final MeasureResult m6186invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, long j) {
                        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                        final int m5307getMaxWidthimpl = Constraints.m5307getMaxWidthimpl(j);
                        final int m5306getMaxHeightimpl = Constraints.m5306getMaxHeightimpl(j);
                        final long m5298copyZbe2FdA$default = Constraints.m5298copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
                        final Function2<Composer, Integer, Unit> function25 = function2;
                        final Function2<Composer, Integer, Unit> function26 = function22;
                        final Function2<Composer, Integer, Unit> function27 = function23;
                        final int i7 = i;
                        final boolean z3 = z;
                        final MutablePaddingValues mutablePaddingValues2 = mutablePaddingValues;
                        final Function2<Composer, Integer, Unit> function28 = function24;
                        final int i8 = i5;
                        final PaddingValues paddingValues2 = paddingValues;
                        final Function3<PaddingValues, Composer, Integer, Unit> function32 = function3;
                        return MeasureScope.CC.layout$default(SubcomposeLayout, m5307getMaxWidthimpl, m5306getMaxHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.google.accompanist.insets.ui.ScaffoldKt$ScaffoldLayout$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke  reason: avoid collision after fix types in other method */
                            public final void invoke2(Placeable.PlacementScope layout) {
                                Object next;
                                Object next2;
                                final FabPlacement fabPlacement;
                                Object next3;
                                Integer num;
                                float f;
                                int height;
                                float f2;
                                Object next4;
                                Object next5;
                                int i9;
                                float f3;
                                float f4;
                                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                List<Measurable> subcompose = SubcomposeMeasureScope.this.subcompose(ScaffoldLayoutContent.TopBar, function25);
                                long j2 = m5298copyZbe2FdA$default;
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(subcompose, 10));
                                for (Measurable measurable : subcompose) {
                                    arrayList.add(measurable.mo4320measureBRTryo0(j2));
                                }
                                ArrayList<Placeable> arrayList2 = arrayList;
                                Iterator it = arrayList2.iterator();
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (it.hasNext()) {
                                        int height2 = ((Placeable) next).getHeight();
                                        do {
                                            Object next6 = it.next();
                                            int height3 = ((Placeable) next6).getHeight();
                                            if (height2 < height3) {
                                                next = next6;
                                                height2 = height3;
                                            }
                                        } while (it.hasNext());
                                    }
                                } else {
                                    next = null;
                                }
                                Placeable placeable = (Placeable) next;
                                int height4 = placeable != null ? placeable.getHeight() : 0;
                                List<Measurable> subcompose2 = SubcomposeMeasureScope.this.subcompose(ScaffoldLayoutContent.Snackbar, function26);
                                long j3 = m5298copyZbe2FdA$default;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(subcompose2, 10));
                                for (Measurable measurable2 : subcompose2) {
                                    arrayList3.add(measurable2.mo4320measureBRTryo0(j3));
                                }
                                ArrayList<Placeable> arrayList4 = arrayList3;
                                Iterator it2 = arrayList4.iterator();
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    if (it2.hasNext()) {
                                        int height5 = ((Placeable) next2).getHeight();
                                        do {
                                            Object next7 = it2.next();
                                            int height6 = ((Placeable) next7).getHeight();
                                            if (height5 < height6) {
                                                next2 = next7;
                                                height5 = height6;
                                            }
                                        } while (it2.hasNext());
                                    }
                                } else {
                                    next2 = null;
                                }
                                Placeable placeable2 = (Placeable) next2;
                                int height7 = placeable2 != null ? placeable2.getHeight() : 0;
                                long j4 = m5298copyZbe2FdA$default;
                                ArrayList arrayList5 = new ArrayList();
                                Iterator<T> it3 = SubcomposeMeasureScope.this.subcompose(ScaffoldLayoutContent.Fab, function27).iterator();
                                while (true) {
                                    boolean z4 = true;
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Placeable mo4320measureBRTryo0 = ((Measurable) it3.next()).mo4320measureBRTryo0(j4);
                                    if (!((mo4320measureBRTryo0.getHeight() == 0 || mo4320measureBRTryo0.getWidth() == 0) ? false : false)) {
                                        mo4320measureBRTryo0 = null;
                                    }
                                    if (mo4320measureBRTryo0 != null) {
                                        arrayList5.add(mo4320measureBRTryo0);
                                    }
                                }
                                ArrayList<Placeable> arrayList6 = arrayList5;
                                if (!arrayList6.isEmpty()) {
                                    ArrayList arrayList7 = arrayList6;
                                    Iterator it4 = arrayList7.iterator();
                                    if (it4.hasNext()) {
                                        next4 = it4.next();
                                        if (it4.hasNext()) {
                                            int width = ((Placeable) next4).getWidth();
                                            do {
                                                Object next8 = it4.next();
                                                int width2 = ((Placeable) next8).getWidth();
                                                if (width < width2) {
                                                    width = width2;
                                                    next4 = next8;
                                                }
                                            } while (it4.hasNext());
                                        }
                                    } else {
                                        next4 = null;
                                    }
                                    Intrinsics.checkNotNull(next4);
                                    int width3 = ((Placeable) next4).getWidth();
                                    Iterator it5 = arrayList7.iterator();
                                    if (it5.hasNext()) {
                                        next5 = it5.next();
                                        if (it5.hasNext()) {
                                            int height8 = ((Placeable) next5).getHeight();
                                            do {
                                                Object next9 = it5.next();
                                                int height9 = ((Placeable) next9).getHeight();
                                                if (height8 < height9) {
                                                    next5 = next9;
                                                    height8 = height9;
                                                }
                                            } while (it5.hasNext());
                                        }
                                    } else {
                                        next5 = null;
                                    }
                                    Intrinsics.checkNotNull(next5);
                                    int height10 = ((Placeable) next5).getHeight();
                                    if (!FabPosition.m1177equalsimpl0(i7, FabPosition.Companion.m1182getEnd5ygKITE())) {
                                        i9 = (m5307getMaxWidthimpl - width3) / 2;
                                    } else if (SubcomposeMeasureScope.this.getLayoutDirection() == LayoutDirection.Ltr) {
                                        int i10 = m5307getMaxWidthimpl;
                                        SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeMeasureScope.this;
                                        f4 = ScaffoldKt.FabSpacing;
                                        i9 = (i10 - subcomposeMeasureScope.mo382roundToPx0680j_4(f4)) - width3;
                                    } else {
                                        SubcomposeMeasureScope subcomposeMeasureScope2 = SubcomposeMeasureScope.this;
                                        f3 = ScaffoldKt.FabSpacing;
                                        i9 = subcomposeMeasureScope2.mo382roundToPx0680j_4(f3);
                                    }
                                    fabPlacement = new FabPlacement(z3, i9, width3, height10);
                                } else {
                                    fabPlacement = null;
                                }
                                SubcomposeMeasureScope subcomposeMeasureScope3 = SubcomposeMeasureScope.this;
                                ScaffoldLayoutContent scaffoldLayoutContent = ScaffoldLayoutContent.BottomBar;
                                final Function2<Composer, Integer, Unit> function29 = function28;
                                final int i11 = i8;
                                List<Measurable> subcompose3 = subcomposeMeasureScope3.subcompose(scaffoldLayoutContent, ComposableLambdaKt.composableLambdaInstance(-500965994, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.insets.ui.ScaffoldKt$ScaffoldLayout$1$1$1$bottomBarPlaceables$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num2) {
                                        invoke(composer3, num2.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i12) {
                                        if ((i12 & 11) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-500965994, i12, -1, "com.google.accompanist.insets.ui.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:235)");
                                            }
                                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ScaffoldKt.getLocalFabPlacement().provides(FabPlacement.this)}, function29, composer3, ((i11 >> 15) & 112) | 8);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }));
                                long j5 = m5298copyZbe2FdA$default;
                                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(subcompose3, 10));
                                for (Measurable measurable3 : subcompose3) {
                                    arrayList8.add(measurable3.mo4320measureBRTryo0(j5));
                                }
                                ArrayList<Placeable> arrayList9 = arrayList8;
                                Iterator it6 = arrayList9.iterator();
                                if (it6.hasNext()) {
                                    next3 = it6.next();
                                    if (it6.hasNext()) {
                                        int height11 = ((Placeable) next3).getHeight();
                                        do {
                                            Object next10 = it6.next();
                                            int height12 = ((Placeable) next10).getHeight();
                                            if (height11 < height12) {
                                                height11 = height12;
                                                next3 = next10;
                                            }
                                        } while (it6.hasNext());
                                    }
                                } else {
                                    next3 = null;
                                }
                                Placeable placeable3 = (Placeable) next3;
                                int height13 = placeable3 != null ? placeable3.getHeight() : 0;
                                if (fabPlacement != null) {
                                    SubcomposeMeasureScope subcomposeMeasureScope4 = SubcomposeMeasureScope.this;
                                    PaddingValues paddingValues3 = paddingValues2;
                                    boolean z5 = z3;
                                    if (height13 == 0) {
                                        int height14 = fabPlacement.getHeight();
                                        f2 = ScaffoldKt.FabSpacing;
                                        height = height14 + subcomposeMeasureScope4.mo382roundToPx0680j_4(f2) + subcomposeMeasureScope4.mo382roundToPx0680j_4(paddingValues3.mo497calculateBottomPaddingD9Ej5fM());
                                    } else if (z5) {
                                        height = height13 + (fabPlacement.getHeight() / 2);
                                    } else {
                                        f = ScaffoldKt.FabSpacing;
                                        height = fabPlacement.getHeight() + height13 + subcomposeMeasureScope4.mo382roundToPx0680j_4(f);
                                    }
                                    num = Integer.valueOf(height);
                                } else {
                                    num = null;
                                }
                                int intValue = height7 != 0 ? height7 + (num != null ? num.intValue() : height13) : 0;
                                MutablePaddingValues mutablePaddingValues3 = mutablePaddingValues2;
                                PaddingValues paddingValues4 = paddingValues2;
                                SubcomposeMeasureScope subcomposeMeasureScope5 = SubcomposeMeasureScope.this;
                                mutablePaddingValues3.m6181setStart0680j_4(PaddingKt.calculateStartPadding(paddingValues4, LayoutDirection.Ltr));
                                mutablePaddingValues3.m6182setTop0680j_4(Dp.m5363constructorimpl(subcomposeMeasureScope5.mo385toDpu2uoSUM(height4) + paddingValues4.mo500calculateTopPaddingD9Ej5fM()));
                                mutablePaddingValues3.m6180setEnd0680j_4(PaddingKt.calculateEndPadding(paddingValues4, LayoutDirection.Ltr));
                                mutablePaddingValues3.m6179setBottom0680j_4(Dp.m5363constructorimpl(subcomposeMeasureScope5.mo385toDpu2uoSUM(height13) + paddingValues4.mo497calculateBottomPaddingD9Ej5fM()));
                                SubcomposeMeasureScope subcomposeMeasureScope6 = SubcomposeMeasureScope.this;
                                ScaffoldLayoutContent scaffoldLayoutContent2 = ScaffoldLayoutContent.MainContent;
                                final MutablePaddingValues mutablePaddingValues4 = mutablePaddingValues2;
                                final Function3<PaddingValues, Composer, Integer, Unit> function33 = function32;
                                final int i12 = i8;
                                List<Measurable> subcompose4 = subcomposeMeasureScope6.subcompose(scaffoldLayoutContent2, ComposableLambdaKt.composableLambdaInstance(-2008517787, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.insets.ui.ScaffoldKt$ScaffoldLayout$1$1$1$bodyContentPlaceables$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num2) {
                                        invoke(composer3, num2.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i13) {
                                        if ((i13 & 11) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-2008517787, i13, -1, "com.google.accompanist.insets.ui.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:274)");
                                            }
                                            ProvidedValue[] providedValueArr = {ScaffoldKt.getLocalScaffoldPadding().provides(MutablePaddingValues.this)};
                                            final Function3<PaddingValues, Composer, Integer, Unit> function34 = function33;
                                            final MutablePaddingValues mutablePaddingValues5 = MutablePaddingValues.this;
                                            final int i14 = i12;
                                            CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.composableLambda(composer3, -1940539355, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.insets.ui.ScaffoldKt$ScaffoldLayout$1$1$1$bodyContentPlaceables$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num2) {
                                                    invoke(composer4, num2.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer4, int i15) {
                                                    if ((i15 & 11) == 2 && composer4.getSkipping()) {
                                                        composer4.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-1940539355, i15, -1, "com.google.accompanist.insets.ui.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:275)");
                                                    }
                                                    function34.invoke(mutablePaddingValues5, composer4, Integer.valueOf(((i14 >> 6) & 112) | 6));
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }), composer3, 56);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }));
                                long j6 = m5298copyZbe2FdA$default;
                                int i13 = m5306getMaxHeightimpl;
                                ArrayList<Placeable> arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(subcompose4, 10));
                                Iterator it7 = subcompose4.iterator();
                                while (it7.hasNext()) {
                                    arrayList10.add(((Measurable) it7.next()).mo4320measureBRTryo0(Constraints.m5298copyZbe2FdA$default(j6, 0, 0, 0, i13, 7, null)));
                                    it7 = it7;
                                    j6 = j6;
                                }
                                for (Placeable placeable4 : arrayList10) {
                                    Placeable.PlacementScope.place$default(layout, placeable4, 0, 0, 0.0f, 4, null);
                                }
                                for (Placeable placeable5 : arrayList2) {
                                    Placeable.PlacementScope.place$default(layout, placeable5, 0, 0, 0.0f, 4, null);
                                }
                                int i14 = m5306getMaxHeightimpl;
                                for (Placeable placeable6 : arrayList4) {
                                    Placeable.PlacementScope.place$default(layout, placeable6, 0, i14 - intValue, 0.0f, 4, null);
                                }
                                int i15 = m5306getMaxHeightimpl;
                                for (Placeable placeable7 : arrayList9) {
                                    Placeable.PlacementScope.place$default(layout, placeable7, 0, i15 - height13, 0.0f, 4, null);
                                }
                                if (fabPlacement != null) {
                                    int i16 = m5306getMaxHeightimpl;
                                    for (Placeable placeable8 : arrayList6) {
                                        int left = fabPlacement.getLeft();
                                        Intrinsics.checkNotNull(num);
                                        Placeable.PlacementScope.place$default(layout, placeable8, left, i16 - num.intValue(), 0.0f, 4, null);
                                    }
                                }
                            }
                        }, 4, null);
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            } else {
                i3 = 0;
                composer2 = startRestartGroup;
            }
            composer2.endReplaceableGroup();
            SubcomposeLayoutKt.SubcomposeLayout(null, (Function2) rememberedValue2, composer2, i3, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.insets.ui.ScaffoldKt$ScaffoldLayout$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                invoke(composer3, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i7) {
                ScaffoldKt.m6184ScaffoldLayouti1QSOvI(z, i, function2, function3, function22, function23, function24, paddingValues, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
            }
        });
    }

    public static final ProvidableCompositionLocal<FabPlacement> getLocalFabPlacement() {
        return LocalFabPlacement;
    }
}
