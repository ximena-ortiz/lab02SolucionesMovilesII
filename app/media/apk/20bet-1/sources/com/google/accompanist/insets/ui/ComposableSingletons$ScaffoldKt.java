package com.google.accompanist.insets.ui;

import androidx.compose.material.SnackbarHostKt;
import androidx.compose.material.SnackbarHostState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Scaffold.kt */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ComposableSingletons$ScaffoldKt {
    public static final ComposableSingletons$ScaffoldKt INSTANCE = new ComposableSingletons$ScaffoldKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f58lambda1 = ComposableLambdaKt.composableLambdaInstance(502872704, false, new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.insets.ui.ComposableSingletons$ScaffoldKt$lambda-1$1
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
                ComposerKt.traceEventStart(502872704, i, -1, "com.google.accompanist.insets.ui.ComposableSingletons$ScaffoldKt.lambda-1.<anonymous> (Scaffold.kt:110)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-2  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f59lambda2 = ComposableLambdaKt.composableLambdaInstance(1230771088, false, new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.insets.ui.ComposableSingletons$ScaffoldKt$lambda-2$1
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
                ComposerKt.traceEventStart(1230771088, i, -1, "com.google.accompanist.insets.ui.ComposableSingletons$ScaffoldKt.lambda-2.<anonymous> (Scaffold.kt:111)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-3  reason: not valid java name */
    public static Function3<SnackbarHostState, Composer, Integer, Unit> f60lambda3 = ComposableLambdaKt.composableLambdaInstance(-1952991907, false, new Function3<SnackbarHostState, Composer, Integer, Unit>() { // from class: com.google.accompanist.insets.ui.ComposableSingletons$ScaffoldKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(SnackbarHostState snackbarHostState, Composer composer, Integer num) {
            invoke(snackbarHostState, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SnackbarHostState it, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i & 14) == 0) {
                i |= composer.changed(it) ? 4 : 2;
            }
            if ((i & 91) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1952991907, i, -1, "com.google.accompanist.insets.ui.ComposableSingletons$ScaffoldKt.lambda-3.<anonymous> (Scaffold.kt:112)");
            }
            SnackbarHostKt.SnackbarHost(it, null, null, composer, i & 14, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-4  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f61lambda4 = ComposableLambdaKt.composableLambdaInstance(-1805678224, false, new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.insets.ui.ComposableSingletons$ScaffoldKt$lambda-4$1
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
                ComposerKt.traceEventStart(-1805678224, i, -1, "com.google.accompanist.insets.ui.ComposableSingletons$ScaffoldKt.lambda-4.<anonymous> (Scaffold.kt:113)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: getLambda-1$insets_ui_release  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6169getLambda1$insets_ui_release() {
        return f58lambda1;
    }

    /* renamed from: getLambda-2$insets_ui_release  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6170getLambda2$insets_ui_release() {
        return f59lambda2;
    }

    /* renamed from: getLambda-3$insets_ui_release  reason: not valid java name */
    public final Function3<SnackbarHostState, Composer, Integer, Unit> m6171getLambda3$insets_ui_release() {
        return f60lambda3;
    }

    /* renamed from: getLambda-4$insets_ui_release  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6172getLambda4$insets_ui_release() {
        return f61lambda4;
    }
}
