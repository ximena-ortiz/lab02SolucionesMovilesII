package com.softlabs.core_ui.presentation.components.action_bar;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material.IconKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.SettingsKt;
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
import com.softlabs.core_ui.R;
import com.softlabs.core_ui.presentation.ui.theme.color.SharedColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ActionBarComponents.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$ActionBarComponentsKt {
    public static final ComposableSingletons$ActionBarComponentsKt INSTANCE = new ComposableSingletons$ActionBarComponentsKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f79lambda1 = ComposableLambdaKt.composableLambdaInstance(-1472577489, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarComponentsKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBarTwoActions, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBarTwoActions, "$this$ActionBarTwoActions");
            if ((i & 81) != 16 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1472577489, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarComponentsKt.lambda-1.<anonymous> (ActionBarComponents.kt:188)");
                }
                IconKt.m1191Iconww6aTOc(VectorPainterKt.rememberVectorPainter(SearchKt.getSearch(Icons.INSTANCE.getDefault()), composer, 0), "", (Modifier) null, MaterialTheme.INSTANCE.getColors(composer, MaterialTheme.$stable).m1106getOnBackground0d7_KjU(), composer, VectorPainter.$stable | 48, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-2  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f80lambda2 = ComposableLambdaKt.composableLambdaInstance(-330229904, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarComponentsKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBarTwoActions, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBarTwoActions, "$this$ActionBarTwoActions");
            if ((i & 81) != 16 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-330229904, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarComponentsKt.lambda-2.<anonymous> (ActionBarComponents.kt:195)");
                }
                IconKt.m1191Iconww6aTOc(VectorPainterKt.rememberVectorPainter(PersonKt.getPerson(Icons.INSTANCE.getDefault()), composer, 0), "", (Modifier) null, MaterialTheme.INSTANCE.getColors(composer, MaterialTheme.$stable).m1106getOnBackground0d7_KjU(), composer, VectorPainter.$stable | 48, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-3  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f81lambda3 = ComposableLambdaKt.composableLambdaInstance(1433240580, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarComponentsKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1433240580, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarComponentsKt.lambda-3.<anonymous> (ActionBarComponents.kt:177)");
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
                ActionBarComponentsKt.ActionBarTitle(null, "Title", Integer.valueOf(R.drawable.ic_add_balance), composer, 48, 1);
                ActionBarComponentsKt.BackButton(new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarComponentsKt$lambda-3$1$1$1
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, 6);
                ActionBarComponentsKt.BalanceView("€ 3,361.81", new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarComponentsKt$lambda-3$1$1$2
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, 54);
                ActionBarComponentsKt.ActionBarIconInCircle(VectorPainterKt.rememberVectorPainter(SettingsKt.getSettings(Icons.INSTANCE.getDefault()), composer, 0), new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarComponentsKt$lambda-3$1$1$3
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, VectorPainter.$stable | 48);
                composer.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation(composer, "CC(Row)P(2,1,3)76@3779L58,77@3842L130:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composer, 0);
                composer.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation(composer, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.Companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(Modifier.Companion);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer m2666constructorimpl2 = Updater.m2666constructorimpl(composer);
                Updater.m2673setimpl(m2666constructorimpl2, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.m2673setimpl(m2666constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                modifierMaterializerOf2.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(composer)), composer, 0);
                composer.startReplaceableGroup(2058660585);
                ComposerKt.sourceInformationMarkerStart(composer, -326682417, "C78@3887L9:Row.kt#2w3rfo");
                ActionBarComponentsKt.ActionBarTwoActions(RowScopeInstance.INSTANCE, ComposableSingletons$ActionBarComponentsKt.INSTANCE.m7117getLambda1$core_ui_bet20com_productionRelease(), ComposableSingletons$ActionBarComponentsKt.INSTANCE.m7118getLambda2$core_ui_bet20com_productionRelease(), composer, 438);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceableGroup();
                composer.endNode();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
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
    public final Function3<RowScope, Composer, Integer, Unit> m7117getLambda1$core_ui_bet20com_productionRelease() {
        return f79lambda1;
    }

    /* renamed from: getLambda-2$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7118getLambda2$core_ui_bet20com_productionRelease() {
        return f80lambda2;
    }

    /* renamed from: getLambda-3$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7119getLambda3$core_ui_bet20com_productionRelease() {
        return f81lambda3;
    }
}
