package com.softlabs.core_ui.presentation.components.wheel_picker;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.core_ui.presentation.ui.theme.color.SharedColorKt;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.objectweb.asm.Opcodes;
/* compiled from: WheelTextPicker.kt */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a \u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0017H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"WheelTextPicker", "", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "modifier", "Landroidx/compose/ui/Modifier;", ViewHierarchyNode.JsonKeys.HEIGHT, "Landroidx/compose/ui/unit/Dp;", "texts", "", "", "rowCount", "", "userScrollEnabled", "", TtmlNode.TAG_STYLE, "Landroidx/compose/ui/text/TextStyle;", "color", "Landroidx/compose/ui/graphics/Color;", "selectedFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "defaultFontFamily", "onScrollFinished", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "snappedIndex", "WheelTextPicker-NgTR8yo", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/Modifier;FLjava/util/List;IZLandroidx/compose/ui/text/TextStyle;JLandroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontFamily;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class WheelTextPickerKt {
    /* renamed from: WheelTextPicker-NgTR8yo  reason: not valid java name */
    public static final void m7180WheelTextPickerNgTR8yo(final LazyListState lazyListState, Modifier modifier, float f, final List<String> texts, final int i, boolean z, TextStyle textStyle, long j, FontFamily fontFamily, FontFamily fontFamily2, Function1<? super Integer, Integer> function1, Composer composer, final int i2, final int i3, final int i4) {
        TextStyle textStyle2;
        int i5;
        long j2;
        GenericFontFamily genericFontFamily;
        GenericFontFamily genericFontFamily2;
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(texts, "texts");
        Composer startRestartGroup = composer.startRestartGroup(1080687792);
        ComposerKt.sourceInformation(startRestartGroup, "C(WheelTextPicker)P(3,4,2:c#ui.unit.Dp,9,6,10,8,0:c#ui.graphics.Color,7)");
        Modifier.Companion companion = (i4 & 2) != 0 ? Modifier.Companion : modifier;
        float m5363constructorimpl = (i4 & 4) != 0 ? Dp.m5363constructorimpl((float) Opcodes.IF_ICMPNE) : f;
        boolean z2 = (i4 & 32) != 0 ? true : z;
        if ((i4 & 64) != 0) {
            i5 = i2 & (-3670017);
            textStyle2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getH5();
        } else {
            textStyle2 = textStyle;
            i5 = i2;
        }
        if ((i4 & 128) != 0) {
            i5 &= -29360129;
            j2 = SharedColorKt.getWhite(MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable));
        } else {
            j2 = j;
        }
        if ((i4 & 256) != 0) {
            i5 &= -234881025;
            genericFontFamily = FontFamily.Companion.getMonospace();
        } else {
            genericFontFamily = fontFamily;
        }
        if ((i4 & 512) != 0) {
            i5 &= -1879048193;
            genericFontFamily2 = FontFamily.Companion.getMonospace();
        } else {
            genericFontFamily2 = fontFamily2;
        }
        final int i6 = i5;
        WheelTextPickerKt$WheelTextPicker$1 wheelTextPickerKt$WheelTextPicker$1 = (i4 & 1024) != 0 ? new Function1() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelTextPickerKt$WheelTextPicker$1
            public final Void invoke(int i7) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        } : function1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1080687792, i6, i3, "com.softlabs.core_ui.presentation.components.wheel_picker.WheelTextPicker (WheelTextPicker.kt:31)");
        }
        startRestartGroup.startReplaceableGroup(773894976);
        ComposerKt.sourceInformation(startRestartGroup, "CC(rememberCoroutineScope)488@20446L144:Effects.kt#9igjgp");
        startRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(startRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object rememberedValue = startRestartGroup.rememberedValue();
        if (rememberedValue == Composer.Companion.getEmpty()) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup));
            startRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            rememberedValue = compositionScopedCoroutineScopeCanceller;
        }
        startRestartGroup.endReplaceableGroup();
        final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
        startRestartGroup.endReplaceableGroup();
        int size = texts.size();
        final FontFamily fontFamily3 = genericFontFamily;
        final FontFamily fontFamily4 = genericFontFamily2;
        final boolean z3 = z2;
        final long j3 = j2;
        final TextStyle textStyle3 = textStyle2;
        ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(startRestartGroup, -1202699367, true, new Function5<LazyItemScope, Integer, Boolean, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelTextPickerKt$WheelTextPicker$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Boolean bool, Composer composer2, Integer num2) {
                invoke(lazyItemScope, num.intValue(), bool.booleanValue(), composer2, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope WheelPicker, final int i7, boolean z4, Composer composer2, int i8) {
                int i9;
                Intrinsics.checkNotNullParameter(WheelPicker, "$this$WheelPicker");
                if ((i8 & 112) == 0) {
                    i9 = (composer2.changed(i7) ? 32 : 16) | i8;
                } else {
                    i9 = i8;
                }
                if ((i8 & 896) == 0) {
                    i9 |= composer2.changed(z4) ? 256 : 128;
                }
                if ((i9 & 5841) != 1168 || !composer2.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1202699367, i8, -1, "com.softlabs.core_ui.presentation.components.wheel_picker.WheelTextPicker.<anonymous> (WheelTextPicker.kt:42)");
                    }
                    FontFamily fontFamily5 = z4 ? FontFamily.this : fontFamily4;
                    int m5293getEllipsisgIe3tQ8 = TextOverflow.Companion.m5293getEllipsisgIe3tQ8();
                    Modifier.Companion companion2 = Modifier.Companion;
                    boolean z5 = z3;
                    final CoroutineScope coroutineScope2 = coroutineScope;
                    final LazyListState lazyListState2 = lazyListState;
                    Modifier m254clickableXHw0xAI$default = ClickableKt.m254clickableXHw0xAI$default(companion2, z5, null, null, new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelTextPickerKt$WheelTextPicker$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* compiled from: WheelTextPicker.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                        @DebugMetadata(c = "com.softlabs.core_ui.presentation.components.wheel_picker.WheelTextPickerKt$WheelTextPicker$2$1$1", f = "WheelTextPicker.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.softlabs.core_ui.presentation.components.wheel_picker.WheelTextPickerKt$WheelTextPicker$2$1$1  reason: invalid class name and collision with other inner class name */
                        /* loaded from: classes6.dex */
                        public static final class C01251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ int $index;
                            final /* synthetic */ LazyListState $lazyListState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            C01251(LazyListState lazyListState, int i, Continuation<? super C01251> continuation) {
                                super(2, continuation);
                                this.$lazyListState = lazyListState;
                                this.$index = i;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C01251(this.$lazyListState, this.$index, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((C01251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    this.label = 1;
                                    if (LazyListState.animateScrollToItem$default(this.$lazyListState, this.$index, 0, this, 2, null) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                } else {
                                    ResultKt.throwOnFailure(obj);
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScope.this, null, null, new C01251(lazyListState2, i7, null), 3, null);
                        }
                    }, 6, null);
                    long j4 = j3;
                    TextStyle textStyle4 = textStyle3;
                    int i10 = i6;
                    TextKt.m1947Text4IGK_g(texts.get(i7), m254clickableXHw0xAI$default, j4, 0L, (FontStyle) null, (FontWeight) null, fontFamily5, 0L, (TextDecoration) null, (TextAlign) null, 0L, m5293getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle4, composer2, (i10 >> 15) & 896, (i10 & 3670016) | 3120, 55224);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer2.skipToGroupEnd();
            }
        });
        int i7 = i6 << 6;
        WheelPickerKt.m7177WheelPickerg6exlyQ(lazyListState, companion, size, i, m5363constructorimpl, null, null, z2, wheelTextPickerKt$WheelTextPicker$1, composableLambda, startRestartGroup, (i6 & 14) | C.ENCODING_PCM_32BIT | (i6 & 112) | ((i6 >> 3) & 7168) | (57344 & i7) | (i7 & 29360128) | ((i3 << 24) & 234881024), 96);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        final Modifier modifier2 = companion;
        final float f2 = m5363constructorimpl;
        final boolean z4 = z2;
        final TextStyle textStyle4 = textStyle2;
        final long j4 = j2;
        final FontFamily fontFamily5 = genericFontFamily;
        final FontFamily fontFamily6 = genericFontFamily2;
        final Function1<? super Integer, Integer> function12 = wheelTextPickerKt$WheelTextPicker$1;
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelTextPickerKt$WheelTextPicker$3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i8) {
                WheelTextPickerKt.m7180WheelTextPickerNgTR8yo(LazyListState.this, modifier2, f2, texts, i, z4, textStyle4, j4, fontFamily5, fontFamily6, function12, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
            }
        });
    }
}
