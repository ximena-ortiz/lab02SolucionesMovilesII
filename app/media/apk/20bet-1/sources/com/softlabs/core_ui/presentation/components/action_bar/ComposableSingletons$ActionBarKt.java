package com.softlabs.core_ui.presentation.components.action_bar;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PersonKt;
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
import androidx.compose.ui.unit.Dp;
import com.softlabs.core_ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ActionBar.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$ActionBarKt {
    public static final ComposableSingletons$ActionBarKt INSTANCE = new ComposableSingletons$ActionBarKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f82lambda1 = ComposableLambdaKt.composableLambdaInstance(1076784041, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1076784041, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-1.<anonymous> (ActionBar.kt:34)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-2  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f93lambda2 = ComposableLambdaKt.composableLambdaInstance(-599486832, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope rowScope, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(rowScope, "$this$null");
            if ((i & 81) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-599486832, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-2.<anonymous> (ActionBar.kt:35)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-3  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f95lambda3 = ComposableLambdaKt.composableLambdaInstance(960656779, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope rowScope, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(rowScope, "$this$null");
            if ((i & 81) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(960656779, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-3.<anonymous> (ActionBar.kt:36)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-4  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f96lambda4 = ComposableLambdaKt.composableLambdaInstance(25793514, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(25793514, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-4.<anonymous> (ActionBar.kt:110)");
                }
                ActionBarComponentsKt.BackButton(new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-4$1.1
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-5  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f97lambda5 = ComposableLambdaKt.composableLambdaInstance(722444307, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(722444307, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-5.<anonymous> (ActionBar.kt:118)");
                }
                ActionBarComponentsKt.BackButton(new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-5$1.1
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-6  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f98lambda6 = ComposableLambdaKt.composableLambdaInstance(-193602500, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBar, "$this$ActionBar");
            if ((i & 81) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-193602500, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-6.<anonymous> (ActionBar.kt:122)");
            }
            ActionBarComponentsKt.ActionBarTitle(null, "Title", null, composer, 48, 5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-7  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f99lambda7 = ComposableLambdaKt.composableLambdaInstance(-627566181, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBar, "$this$ActionBar");
            if ((i & 81) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-627566181, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-7.<anonymous> (ActionBar.kt:126)");
            }
            ActionBarComponentsKt.ActionBarTitle(null, "Title", null, composer, 48, 5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-8  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f100lambda8 = ComposableLambdaKt.composableLambdaInstance(-411694495, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBarTwoActions, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBarTwoActions, "$this$ActionBarTwoActions");
            if ((i & 81) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-411694495, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-8.<anonymous> (ActionBar.kt:129)");
            }
            ActionBarComponentsKt.BalanceView("€ 3,361.81", new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-8$1.1
                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            }, composer, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-9  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f101lambda9 = ComposableLambdaKt.composableLambdaInstance(632093474, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBarTwoActions, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBarTwoActions, "$this$ActionBarTwoActions");
            if ((i & 81) != 16 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(632093474, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-9.<anonymous> (ActionBar.kt:132)");
                }
                IconKt.m1191Iconww6aTOc(VectorPainterKt.rememberVectorPainter(PersonKt.getPerson(Icons.INSTANCE.getDefault()), composer, 0), "", (Modifier) null, 0L, composer, VectorPainter.$stable | 48, 12);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-10  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f83lambda10 = ComposableLambdaKt.composableLambdaInstance(1908041244, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBar, "$this$ActionBar");
            if ((i & 14) == 0) {
                i |= composer.changed(ActionBar) ? 4 : 2;
            }
            if ((i & 91) != 18 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1908041244, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-10.<anonymous> (ActionBar.kt:128)");
                }
                ActionBarComponentsKt.ActionBarTwoActions(ActionBar, ComposableSingletons$ActionBarKt.INSTANCE.m7138getLambda8$core_ui_bet20com_productionRelease(), ComposableSingletons$ActionBarKt.INSTANCE.m7139getLambda9$core_ui_bet20com_productionRelease(), composer, (i & 14) | 432);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-11  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f84lambda11 = ComposableLambdaKt.composableLambdaInstance(-1061529862, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBar, "$this$ActionBar");
            if ((i & 81) != 16 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1061529862, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-11.<anonymous> (ActionBar.kt:141)");
                }
                ActionBarComponentsKt.ActionBarTitle(null, "Title Title Title Title", Integer.valueOf(R.drawable.ic_compoboost_info), composer, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-12  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f85lambda12 = ComposableLambdaKt.composableLambdaInstance(-845658176, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBarTwoActions, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBarTwoActions, "$this$ActionBarTwoActions");
            if ((i & 81) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-845658176, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-12.<anonymous> (ActionBar.kt:149)");
            }
            ActionBarComponentsKt.BalanceView("€ 3,361.81", new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-12$1.1
                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            }, composer, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-13  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f86lambda13 = ComposableLambdaKt.composableLambdaInstance(198129793, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBarTwoActions, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBarTwoActions, "$this$ActionBarTwoActions");
            if ((i & 81) != 16 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(198129793, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-13.<anonymous> (ActionBar.kt:152)");
                }
                ActionBarComponentsKt.ActionBarIconInCircle(VectorPainterKt.rememberVectorPainter(SettingsKt.getSettings(Icons.INSTANCE.getDefault()), composer, 0), new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-13$1.1
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, VectorPainter.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-14  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f87lambda14 = ComposableLambdaKt.composableLambdaInstance(1474077563, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBar, "$this$ActionBar");
            if ((i & 14) == 0) {
                i |= composer.changed(ActionBar) ? 4 : 2;
            }
            if ((i & 91) != 18 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1474077563, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-14.<anonymous> (ActionBar.kt:147)");
                }
                ActionBarComponentsKt.ActionBarTwoActions(ActionBar, ComposableSingletons$ActionBarKt.INSTANCE.m7123getLambda12$core_ui_bet20com_productionRelease(), ComposableSingletons$ActionBarKt.INSTANCE.m7124getLambda13$core_ui_bet20com_productionRelease(), composer, (i & 14) | 432);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-15  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f88lambda15 = ComposableLambdaKt.composableLambdaInstance(-579446736, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-15$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-579446736, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-15.<anonymous> (ActionBar.kt:162)");
                }
                ActionBarComponentsKt.BackButton(new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-15$1.1
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-16  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f89lambda16 = ComposableLambdaKt.composableLambdaInstance(-1495493543, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-16$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBar, "$this$ActionBar");
            if ((i & 81) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1495493543, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-16.<anonymous> (ActionBar.kt:166)");
            }
            ActionBarComponentsKt.ActionBarTitle(null, "Title", null, composer, 48, 5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-17  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f90lambda17 = ComposableLambdaKt.composableLambdaInstance(-1279621857, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-17$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBarTwoActions, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBarTwoActions, "$this$ActionBarTwoActions");
            if ((i & 81) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1279621857, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-17.<anonymous> (ActionBar.kt:169)");
            }
            ActionBarComponentsKt.BalanceView("€ 3,361.81 2321321312312312312312312321321321", new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-17$1.1
                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            }, composer, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-18  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f91lambda18 = ComposableLambdaKt.composableLambdaInstance(-235833888, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-18$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBarTwoActions, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBarTwoActions, "$this$ActionBarTwoActions");
            if ((i & 81) != 16 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-235833888, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-18.<anonymous> (ActionBar.kt:172)");
                }
                IconKt.m1191Iconww6aTOc(VectorPainterKt.rememberVectorPainter(PersonKt.getPerson(Icons.INSTANCE.getDefault()), composer, 0), "", (Modifier) null, 0L, composer, VectorPainter.$stable | 48, 12);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-19  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f92lambda19 = ComposableLambdaKt.composableLambdaInstance(1040113882, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-19$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBar, "$this$ActionBar");
            if ((i & 14) == 0) {
                i |= composer.changed(ActionBar) ? 4 : 2;
            }
            if ((i & 91) != 18 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1040113882, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-19.<anonymous> (ActionBar.kt:168)");
                }
                ActionBarComponentsKt.ActionBarTwoActions(ActionBar, ComposableSingletons$ActionBarKt.INSTANCE.m7128getLambda17$core_ui_bet20com_productionRelease(), ComposableSingletons$ActionBarKt.INSTANCE.m7129getLambda18$core_ui_bet20com_productionRelease(), composer, (i & 14) | 432);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-20  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f94lambda20 = ComposableLambdaKt.composableLambdaInstance(740648240, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt$lambda-20$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(740648240, i, -1, "com.softlabs.core_ui.presentation.components.action_bar.ComposableSingletons$ActionBarKt.lambda-20.<anonymous> (ActionBar.kt:107)");
                }
                composer.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation(composer, "CC(Column)P(2,3,1)75@3779L61,76@3845L133:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
                composer.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation(composer, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(Modifier.Companion);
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
                ActionBarKt.m7116ActionBarEUb7tLY(null, 0.0f, ComposableSingletons$ActionBarKt.INSTANCE.m7134getLambda4$core_ui_bet20com_productionRelease(), null, null, composer, 384, 27);
                float f = 4;
                SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f)), composer, 6);
                ActionBarKt.m7116ActionBarEUb7tLY(null, 0.0f, ComposableSingletons$ActionBarKt.INSTANCE.m7135getLambda5$core_ui_bet20com_productionRelease(), ComposableSingletons$ActionBarKt.INSTANCE.m7136getLambda6$core_ui_bet20com_productionRelease(), null, composer, 3456, 19);
                SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f)), composer, 6);
                ActionBarKt.m7116ActionBarEUb7tLY(null, 0.0f, null, ComposableSingletons$ActionBarKt.INSTANCE.m7137getLambda7$core_ui_bet20com_productionRelease(), ComposableSingletons$ActionBarKt.INSTANCE.m7121getLambda10$core_ui_bet20com_productionRelease(), composer, 27648, 7);
                SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f)), composer, 6);
                ActionBarKt.m7116ActionBarEUb7tLY(null, 0.0f, null, ComposableSingletons$ActionBarKt.INSTANCE.m7122getLambda11$core_ui_bet20com_productionRelease(), ComposableSingletons$ActionBarKt.INSTANCE.m7125getLambda14$core_ui_bet20com_productionRelease(), composer, 27648, 7);
                SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f)), composer, 6);
                ActionBarKt.m7116ActionBarEUb7tLY(null, 0.0f, ComposableSingletons$ActionBarKt.INSTANCE.m7126getLambda15$core_ui_bet20com_productionRelease(), ComposableSingletons$ActionBarKt.INSTANCE.m7127getLambda16$core_ui_bet20com_productionRelease(), ComposableSingletons$ActionBarKt.INSTANCE.m7130getLambda19$core_ui_bet20com_productionRelease(), composer, 28032, 3);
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
    public final Function2<Composer, Integer, Unit> m7120getLambda1$core_ui_bet20com_productionRelease() {
        return f82lambda1;
    }

    /* renamed from: getLambda-10$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7121getLambda10$core_ui_bet20com_productionRelease() {
        return f83lambda10;
    }

    /* renamed from: getLambda-11$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7122getLambda11$core_ui_bet20com_productionRelease() {
        return f84lambda11;
    }

    /* renamed from: getLambda-12$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7123getLambda12$core_ui_bet20com_productionRelease() {
        return f85lambda12;
    }

    /* renamed from: getLambda-13$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7124getLambda13$core_ui_bet20com_productionRelease() {
        return f86lambda13;
    }

    /* renamed from: getLambda-14$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7125getLambda14$core_ui_bet20com_productionRelease() {
        return f87lambda14;
    }

    /* renamed from: getLambda-15$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7126getLambda15$core_ui_bet20com_productionRelease() {
        return f88lambda15;
    }

    /* renamed from: getLambda-16$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7127getLambda16$core_ui_bet20com_productionRelease() {
        return f89lambda16;
    }

    /* renamed from: getLambda-17$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7128getLambda17$core_ui_bet20com_productionRelease() {
        return f90lambda17;
    }

    /* renamed from: getLambda-18$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7129getLambda18$core_ui_bet20com_productionRelease() {
        return f91lambda18;
    }

    /* renamed from: getLambda-19$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7130getLambda19$core_ui_bet20com_productionRelease() {
        return f92lambda19;
    }

    /* renamed from: getLambda-2$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7131getLambda2$core_ui_bet20com_productionRelease() {
        return f93lambda2;
    }

    /* renamed from: getLambda-20$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7132getLambda20$core_ui_bet20com_productionRelease() {
        return f94lambda20;
    }

    /* renamed from: getLambda-3$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7133getLambda3$core_ui_bet20com_productionRelease() {
        return f95lambda3;
    }

    /* renamed from: getLambda-4$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7134getLambda4$core_ui_bet20com_productionRelease() {
        return f96lambda4;
    }

    /* renamed from: getLambda-5$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7135getLambda5$core_ui_bet20com_productionRelease() {
        return f97lambda5;
    }

    /* renamed from: getLambda-6$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7136getLambda6$core_ui_bet20com_productionRelease() {
        return f98lambda6;
    }

    /* renamed from: getLambda-7$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7137getLambda7$core_ui_bet20com_productionRelease() {
        return f99lambda7;
    }

    /* renamed from: getLambda-8$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7138getLambda8$core_ui_bet20com_productionRelease() {
        return f100lambda8;
    }

    /* renamed from: getLambda-9$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7139getLambda9$core_ui_bet20com_productionRelease() {
        return f101lambda9;
    }
}
