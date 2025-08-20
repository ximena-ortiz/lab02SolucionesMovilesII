package com.softlabs.core_ui.presentation.components.button;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
/* compiled from: ActionStateButton.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$ActionStateButtonKt {
    public static final ComposableSingletons$ActionStateButtonKt INSTANCE = new ComposableSingletons$ActionStateButtonKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f102lambda1 = ComposableLambdaKt.composableLambdaInstance(-1149239594, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ActionStateButtonKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1149239594, i, -1, "com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ActionStateButtonKt.lambda-1.<anonymous> (ActionStateButton.kt:157)");
                }
                ActionStateButtonKt.ActionStateButton("Done", null, ButtonState.DEFAULT, false, null, composer, 390, 26);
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
    public static Function2<Composer, Integer, Unit> f103lambda2 = ComposableLambdaKt.composableLambdaInstance(-44779780, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ActionStateButtonKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-44779780, i, -1, "com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ActionStateButtonKt.lambda-2.<anonymous> (ActionStateButton.kt:168)");
                }
                ActionStateButtonKt.ActionStateButton("Done", null, ButtonState.PROGRESS, false, null, composer, 390, 26);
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
    public static Function2<Composer, Integer, Unit> f104lambda3 = ComposableLambdaKt.composableLambdaInstance(124207563, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ActionStateButtonKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(124207563, i, -1, "com.softlabs.core_ui.presentation.components.button.ComposableSingletons$ActionStateButtonKt.lambda-3.<anonymous> (ActionStateButton.kt:179)");
                }
                ActionStateButtonKt.ActionStateButton("Done", null, ButtonState.DISABLED, false, null, composer, 390, 26);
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
    public final Function2<Composer, Integer, Unit> m7141getLambda1$core_ui_bet20com_productionRelease() {
        return f102lambda1;
    }

    /* renamed from: getLambda-2$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7142getLambda2$core_ui_bet20com_productionRelease() {
        return f103lambda2;
    }

    /* renamed from: getLambda-3$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7143getLambda3$core_ui_bet20com_productionRelease() {
        return f104lambda3;
    }
}
