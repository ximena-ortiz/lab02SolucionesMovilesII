package com.softlabs.core_ui.presentation.components.button;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.softlabs.core_ui.presentation.ui.theme.color.SharedColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.objectweb.asm.Opcodes;
/* compiled from: Buttons.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$ButtonsKt {
    public static final ComposableSingletons$ButtonsKt INSTANCE = new ComposableSingletons$ButtonsKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f105lambda1 = ComposableLambdaKt.composableLambdaInstance(1951034384, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ButtonsKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1951034384, i, -1, "com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ButtonsKt.lambda-1.<anonymous> (Buttons.kt:200)");
                }
                Modifier m221backgroundbw27NRU$default = BackgroundKt.m221backgroundbw27NRU$default(Modifier.Companion, SharedColorKt.getEvent(MaterialTheme.INSTANCE.getColors(composer, MaterialTheme.$stable)), null, 2, null);
                composer.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation(composer, "CC(Column)P(2,3,1)75@3779L61,76@3845L133:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
                composer.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation(composer, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(m221backgroundbw27NRU$default);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer m2666constructorimpl = Updater.m2666constructorimpl(composer);
                Updater.m2673setimpl(m2666constructorimpl, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(composer)), composer, 0);
                composer.startReplaceableGroup(2058660585);
                ComposerKt.sourceInformationMarkerStart(composer, 276693570, "C77@3893L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ButtonsKt.ButtonWithIcon(null, "Share", VectorPainterKt.rememberVectorPainter(ShareKt.getShare(Icons.INSTANCE.getDefault()), composer, 0), false, true, new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ButtonsKt$lambda-1$1$1$1
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, (VectorPainter.$stable << 6) | 221232, 9);
                float f = 6;
                SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f)), composer, 6);
                ButtonsKt.ButtonWithIcon(SizeKt.m600width3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl((float) Opcodes.LCMP)), "", VectorPainterKt.rememberVectorPainter(ShareKt.getShare(Icons.INSTANCE.getDefault()), composer, 0), false, false, new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ButtonsKt$lambda-1$1$1$2
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, (VectorPainter.$stable << 6) | 196662, 24);
                SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f)), composer, 6);
                ButtonsKt.BorderButton(null, "Share", VectorPainterKt.rememberVectorPainter(ShareKt.getShare(Icons.INSTANCE.getDefault()), composer, 0), false, new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ButtonsKt$lambda-1$1$1$3
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, (VectorPainter.$stable << 6) | 24624, 9);
                SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f)), composer, 6);
                ButtonsKt.BorderButton(SizeKt.m600width3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(48)), "", VectorPainterKt.rememberVectorPainter(ShareKt.getShare(Icons.INSTANCE.getDefault()), composer, 0), false, new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ButtonsKt$lambda-1$1$1$4
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, (VectorPainter.$stable << 6) | 24630, 8);
                SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f)), composer, 6);
                ButtonsKt.ButtonWithRightIcon(null, "Share link", VectorPainterKt.rememberVectorPainter(ShareKt.getShare(Icons.INSTANCE.getDefault()), composer, 0), false, false, new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ButtonsKt$lambda-1$1$1$5
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, (VectorPainter.$stable << 6) | 196656, 25);
                SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f)), composer, 6);
                ButtonsKt.GreenButton(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), "Close", false, true, new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ButtonsKt$lambda-1$1$1$6
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, 27702, 4);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceableGroup();
                composer.endNode();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: getLambda-1$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7144getLambda1$core_ui_bet20com_productionRelease() {
        return f105lambda1;
    }
}
