package com.softlabs.core_ui.presentation.components.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TextUtils.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\b"}, d2 = {"strikeThroughText", "Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", "lineOffset", "Landroidx/compose/ui/unit/Dp;", "strikeThroughText-Hht5A8o", "(Landroidx/compose/ui/Modifier;JF)Landroidx/compose/ui/Modifier;", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TextUtilsKt {
    /* renamed from: strikeThroughText-Hht5A8o  reason: not valid java name */
    public static final Modifier m7170strikeThroughTextHht5A8o(Modifier strikeThroughText, final long j, final float f) {
        Intrinsics.checkNotNullParameter(strikeThroughText, "$this$strikeThroughText");
        return ComposedModifierKt.composed$default(strikeThroughText, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.softlabs.core_ui.presentation.components.text.TextUtilsKt$strikeThroughText$1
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
                composer.startReplaceableGroup(-1515146557);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1515146557, i, -1, "com.softlabs.core_ui.presentation.components.text.strikeThroughText.<anonymous> (TextUtils.kt:12)");
                }
                Dp m5361boximpl = Dp.m5361boximpl(f);
                Color m3056boximpl = Color.m3056boximpl(j);
                final float f2 = f;
                final long j2 = j;
                composer.startReplaceableGroup(511388516);
                ComposerKt.sourceInformation(composer, "CC(remember)P(1,2):Composables.kt#9igjgp");
                boolean changed = composer.changed(m5361boximpl) | composer.changed(m3056boximpl);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                    rememberedValue = (Function1) new Function1<CacheDrawScope, DrawResult>() { // from class: com.softlabs.core_ui.presentation.components.text.TextUtilsKt$strikeThroughText$1$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final DrawResult invoke(CacheDrawScope drawWithCache) {
                            Intrinsics.checkNotNullParameter(drawWithCache, "$this$drawWithCache");
                            final float m2860getHeightimpl = Size.m2860getHeightimpl(drawWithCache.m2700getSizeNHjbRc()) / 2;
                            final float f3 = -drawWithCache.mo388toPx0680j_4(f2);
                            final float m2863getWidthimpl = Size.m2863getWidthimpl(drawWithCache.m2700getSizeNHjbRc()) + drawWithCache.mo388toPx0680j_4(f2);
                            final long j3 = j2;
                            return drawWithCache.onDrawBehind(new Function1<DrawScope, Unit>() { // from class: com.softlabs.core_ui.presentation.components.text.TextUtilsKt$strikeThroughText$1$1$1.1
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
                                public final void invoke2(DrawScope onDrawBehind) {
                                    Intrinsics.checkNotNullParameter(onDrawBehind, "$this$onDrawBehind");
                                    DrawScope.CC.m3609drawLineNGM6Ib0$default(onDrawBehind, j3, OffsetKt.Offset(f3, m2860getHeightimpl), OffsetKt.Offset(m2863getWidthimpl, m2860getHeightimpl), 2.0f, 0, null, 0.0f, null, 0, 496, null);
                                }
                            });
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                composer.endReplaceableGroup();
                Modifier then = composed.then(DrawModifierKt.drawWithCache(composed, (Function1) rememberedValue));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceableGroup();
                return then;
            }
        }, 1, null);
    }

    /* renamed from: strikeThroughText-Hht5A8o$default  reason: not valid java name */
    public static /* synthetic */ Modifier m7171strikeThroughTextHht5A8o$default(Modifier modifier, long j, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = Dp.m5363constructorimpl(0);
        }
        return m7170strikeThroughTextHht5A8o(modifier, j, f);
    }
}
