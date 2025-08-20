package com.softlabs.core_ui.presentation.components.wheel_picker;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
/* compiled from: WheelPicker.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$WheelPickerKt {
    public static final ComposableSingletons$WheelPickerKt INSTANCE = new ComposableSingletons$WheelPickerKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f118lambda1 = ComposableLambdaKt.composableLambdaInstance(1274160492, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.ComposableSingletons$WheelPickerKt$lambda-1$1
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
                ComposerKt.traceEventStart(1274160492, i, -1, "com.softlabs.core_ui.presentation.components.wheel_picker.ComposableSingletons$WheelPickerKt.lambda-1.<anonymous> (WheelPicker.kt:64)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-2  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f119lambda2 = ComposableLambdaKt.composableLambdaInstance(-1764392688, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.ComposableSingletons$WheelPickerKt$lambda-2$1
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
                ComposerKt.traceEventStart(-1764392688, i, -1, "com.softlabs.core_ui.presentation.components.wheel_picker.ComposableSingletons$WheelPickerKt.lambda-2.<anonymous> (WheelPicker.kt:74)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: getLambda-1$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7172getLambda1$core_ui_bet20com_productionRelease() {
        return f118lambda1;
    }

    /* renamed from: getLambda-2$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7173getLambda2$core_ui_bet20com_productionRelease() {
        return f119lambda2;
    }
}
