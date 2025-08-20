package com.softlabs.bet20.architecture.features.settings.presentation;

import android.graphics.Typeface;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.core.domain.enums.OddsFormatType;
import com.softlabs.core.utils.FormatterUtilsKt;
import com.softlabs.core_ui.presentation.components.button.ActionStateButtonKt;
import com.softlabs.core_ui.presentation.components.button.ButtonState;
import com.softlabs.core_ui.presentation.components.wheel_picker.SnappedItem;
import com.softlabs.core_ui.presentation.components.wheel_picker.TextSnappedItem;
import com.softlabs.core_ui.presentation.components.wheel_picker.WheelContentPickerKt;
import com.softlabs.core_ui.presentation.components.wheel_picker.WheelSinglePickerKt;
import com.softlabs.core_ui.presentation.ui.theme.color.ColorKt;
import com.softlabs.core_ui.presentation.ui.theme.color.SharedColorKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.objectweb.asm.Opcodes;
/* compiled from: OddFormatPicker.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\\\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"OddFormatPicker", "", "formats", "", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "currentOddFormat", "state", "Lcom/softlabs/core_ui/presentation/components/button/ButtonState;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "onClickSave", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "oddsFormatType", "([Lcom/softlabs/core/domain/enums/OddsFormatType;Lcom/softlabs/core/domain/enums/OddsFormatType;Lcom/softlabs/core_ui/presentation/components/button/ButtonState;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "OddFormatTitle", "(Landroidx/compose/runtime/Composer;I)V", "OddFormatTopPickerItem", "item", "Lcom/softlabs/core_ui/presentation/components/wheel_picker/TextSnappedItem;", "(Lcom/softlabs/core_ui/presentation/components/wheel_picker/TextSnappedItem;Landroidx/compose/runtime/Composer;I)V", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OddFormatPickerKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r8v21 */
    public static final void OddFormatPicker(final OddsFormatType[] formats, final OddsFormatType oddsFormatType, ButtonState buttonState, final ResourceProvider resourceProvider, Function1<? super OddsFormatType, Unit> function1, Composer composer, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(formats, "formats");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Composer startRestartGroup = composer.startRestartGroup(1562609346);
        ComposerKt.sourceInformation(startRestartGroup, "C(OddFormatPicker)P(1!1,4,3)");
        ButtonState buttonState2 = (i2 & 4) != 0 ? ButtonState.DEFAULT : buttonState;
        OddFormatPickerKt$OddFormatPicker$1 oddFormatPickerKt$OddFormatPicker$1 = (i2 & 16) != 0 ? new Function1<OddsFormatType, Unit>() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPickerKt$OddFormatPicker$1
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(OddsFormatType it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OddsFormatType oddsFormatType2) {
                invoke2(oddsFormatType2);
                return Unit.INSTANCE;
            }
        } : function1;
        int i3 = -1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1562609346, i, -1, "com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPicker (OddFormatPicker.kt:40)");
        }
        Brush m3015horizontalGradient8A3gB4$default = Brush.Companion.m3015horizontalGradient8A3gB4$default(Brush.Companion, ColorKt.getEventGradientColors(), 0.0f, 0.0f, 0, 14, (Object) null);
        int length = formats.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                break;
            }
            if (formats[i4] == oddsFormatType) {
                i3 = i4;
                break;
            }
            i4++;
        }
        if (i3 <= 0) {
            i3 = 0;
        }
        startRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(startRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object rememberedValue = startRestartGroup.rememberedValue();
        if (rememberedValue == Composer.Companion.getEmpty()) {
            rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(oddsFormatType, null, 2, null);
            startRestartGroup.updateRememberedValue(rememberedValue);
        }
        startRestartGroup.endReplaceableGroup();
        final MutableState mutableState = (MutableState) rememberedValue;
        Modifier m548padding3ABfNKs = PaddingKt.m548padding3ABfNKs(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), m3015horizontalGradient8A3gB4$default, null, 0.0f, 6, null), Dp.m5363constructorimpl(16));
        Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
        startRestartGroup.startReplaceableGroup(-483455358);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Column)P(2,3,1)75@3779L61,76@3845L133:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), centerHorizontally, startRestartGroup, 54);
        startRestartGroup.startReplaceableGroup(-1323940314);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
        Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(m548padding3ABfNKs);
        if (!(startRestartGroup.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        startRestartGroup.startReusableNode();
        if (startRestartGroup.getInserting()) {
            startRestartGroup.createNode(constructor);
        } else {
            startRestartGroup.useNode();
        }
        Composer m2666constructorimpl = Updater.m2666constructorimpl(startRestartGroup);
        Updater.m2673setimpl(m2666constructorimpl, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, 0);
        startRestartGroup.startReplaceableGroup(2058660585);
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 276693570, "C77@3893L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        float m5363constructorimpl = Dp.m5363constructorimpl(88);
        float m5363constructorimpl2 = Dp.m5363constructorimpl((float) Opcodes.IF_ICMPNE);
        LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(i3, 0, startRestartGroup, 0, 2);
        LazyListState rememberLazyListState2 = LazyListStateKt.rememberLazyListState(i3, 0, startRestartGroup, 0, 2);
        final boolean isScrollInProgress = rememberLazyListState2.isScrollInProgress();
        int firstVisibleItemIndex = rememberLazyListState2.getFirstVisibleItemIndex();
        int firstVisibleItemScrollOffset = rememberLazyListState2.getFirstVisibleItemScrollOffset();
        Boolean valueOf = Boolean.valueOf(isScrollInProgress);
        Integer valueOf2 = Integer.valueOf(firstVisibleItemIndex);
        Integer valueOf3 = Integer.valueOf(firstVisibleItemScrollOffset);
        final ButtonState buttonState3 = buttonState2;
        Object[] objArr = {Dp.m5361boximpl(m5363constructorimpl), 1, Dp.m5361boximpl(m5363constructorimpl2), 5, Integer.valueOf(firstVisibleItemScrollOffset), rememberLazyListState, Integer.valueOf(firstVisibleItemIndex)};
        startRestartGroup.startReplaceableGroup(-568225417);
        ComposerKt.sourceInformation(startRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
        int i5 = 0;
        boolean z = false;
        for (int i6 = 7; i5 < i6; i6 = 7) {
            z |= startRestartGroup.changed(objArr[i5]);
            i5++;
        }
        OddFormatPickerKt$OddFormatPicker$2$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
        if (z || rememberedValue2 == Composer.Companion.getEmpty()) {
            rememberedValue2 = new OddFormatPickerKt$OddFormatPicker$2$1$1(m5363constructorimpl, 1, m5363constructorimpl2, 5, firstVisibleItemScrollOffset, rememberLazyListState, firstVisibleItemIndex, null);
            startRestartGroup.updateRememberedValue(rememberedValue2);
        }
        startRestartGroup.endReplaceableGroup();
        EffectsKt.LaunchedEffect(valueOf, valueOf2, valueOf3, (Function2) rememberedValue2, startRestartGroup, 4096);
        ArrayList arrayList = new ArrayList(formats.length);
        for (OddsFormatType oddsFormatType2 : formats) {
            arrayList.add(new TextSnappedItem(FormatterUtilsKt.getExampleOddString(oddsFormatType2), oddsFormatType2.getId()));
        }
        final ArrayList arrayList2 = arrayList;
        final Function1<? super OddsFormatType, Unit> function12 = oddFormatPickerKt$OddFormatPicker$1;
        WheelContentPickerKt.m7175WheelContentPickerFia00SE(arrayList2, rememberLazyListState, null, m5363constructorimpl, 1, null, false, ComposableLambdaKt.composableLambda(startRestartGroup, 189751588, true, new Function5<LazyItemScope, Integer, Boolean, Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPickerKt$OddFormatPicker$2$2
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

            public final void invoke(LazyItemScope WheelContentPicker, int i7, boolean z2, Composer composer2, int i8) {
                int i9;
                Intrinsics.checkNotNullParameter(WheelContentPicker, "$this$WheelContentPicker");
                if ((i8 & 112) == 0) {
                    i9 = (composer2.changed(i7) ? 32 : 16) | i8;
                } else {
                    i9 = i8;
                }
                if ((i9 & 721) == 144 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(189751588, i8, -1, "com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPicker.<anonymous>.<anonymous> (OddFormatPicker.kt:91)");
                }
                OddFormatPickerKt.OddFormatTopPickerItem(arrayList2.get(i7), composer2, TextSnappedItem.$stable);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), new Function1<SnappedItem<TextSnappedItem>, Unit>() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPickerKt$OddFormatPicker$2$3
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(SnappedItem<TextSnappedItem> it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SnappedItem<TextSnappedItem> snappedItem) {
                invoke2(snappedItem);
                return Unit.INSTANCE;
            }
        }, startRestartGroup, 115043336, 4);
        OddFormatTitle(startRestartGroup, 0);
        startRestartGroup.startReplaceableGroup(2138043265);
        ArrayList arrayList3 = new ArrayList(formats.length);
        for (OddsFormatType oddsFormatType3 : formats) {
            arrayList3.add(new TextSnappedItem(OddsFormatPickerDialogKt.oddFormatStringId(oddsFormatType3, startRestartGroup, 0) + " (" + FormatterUtilsKt.getExampleOddString(oddsFormatType3) + ")", oddsFormatType3.getId()));
        }
        ArrayList arrayList4 = arrayList3;
        startRestartGroup.endReplaceableGroup();
        Typeface font = resourceProvider.getFont(R.font.roboto_bold);
        if (font == null) {
            font = Typeface.DEFAULT;
        }
        Intrinsics.checkNotNull(font);
        FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(font);
        Typeface font2 = resourceProvider.getFont(R.font.roboto_regular);
        if (font2 == null) {
            font2 = Typeface.DEFAULT;
        }
        Intrinsics.checkNotNull(font2);
        FontFamily FontFamily2 = AndroidTypeface_androidKt.FontFamily(font2);
        boolean z2 = buttonState3 == ButtonState.DEFAULT;
        startRestartGroup.startReplaceableGroup(1157296644);
        ComposerKt.sourceInformation(startRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
        boolean changed = startRestartGroup.changed(mutableState);
        Object rememberedValue3 = startRestartGroup.rememberedValue();
        if (changed || rememberedValue3 == Composer.Companion.getEmpty()) {
            rememberedValue3 = (Function1) new Function1<TextSnappedItem, Unit>() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPickerKt$OddFormatPicker$2$4$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TextSnappedItem textSnappedItem) {
                    invoke2(textSnappedItem);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(TextSnappedItem snappedItem) {
                    Intrinsics.checkNotNullParameter(snappedItem, "snappedItem");
                    mutableState.setValue(OddsFormatType.Companion.findById$default(OddsFormatType.Companion, snappedItem.getId(), null, 2, null));
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue3);
        }
        startRestartGroup.endReplaceableGroup();
        WheelSinglePickerKt.m7179WheelSinglePickerXnxHe8c(arrayList4, rememberLazyListState2, null, m5363constructorimpl2, 5, null, 0L, FontFamily, FontFamily2, z2, rememberedValue3, startRestartGroup, 27656, 0, 100);
        String stringResource = StringResources_androidKt.stringResource(R.string.done, startRestartGroup, 6);
        ButtonState buttonState4 = isScrollInProgress ? ButtonState.DISABLED : buttonState3;
        Boolean valueOf4 = Boolean.valueOf(isScrollInProgress);
        startRestartGroup.startReplaceableGroup(1618982084);
        ComposerKt.sourceInformation(startRestartGroup, "CC(remember)P(1,2,3):Composables.kt#9igjgp");
        boolean changed2 = startRestartGroup.changed(valueOf4) | startRestartGroup.changed(function12) | startRestartGroup.changed(mutableState);
        Object rememberedValue4 = startRestartGroup.rememberedValue();
        if (changed2 || rememberedValue4 == Composer.Companion.getEmpty()) {
            rememberedValue4 = (Function0) new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPickerKt$OddFormatPicker$2$5$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (isScrollInProgress) {
                        return;
                    }
                    Function1<OddsFormatType, Unit> function13 = function12;
                    OddsFormatType value = mutableState.getValue();
                    if (value == null) {
                        return;
                    }
                    function13.invoke(value);
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue4);
        }
        startRestartGroup.endReplaceableGroup();
        ActionStateButtonKt.ActionStateButton(stringResource, null, buttonState4, false, rememberedValue4, startRestartGroup, 0, 10);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endNode();
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPickerKt$OddFormatPicker$3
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

            public final void invoke(Composer composer2, int i7) {
                OddFormatPickerKt.OddFormatPicker(formats, oddsFormatType, buttonState3, resourceProvider, function12, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }

    public static final void OddFormatTitle(Composer composer, final int i) {
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-1288193137);
        ComposerKt.sourceInformation(startRestartGroup, "C(OddFormatTitle)");
        if (i != 0 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1288193137, i, -1, "com.softlabs.bet20.architecture.features.settings.presentation.OddFormatTitle (OddFormatPicker.kt:123)");
            }
            Modifier m550paddingVpY3zN4$default = PaddingKt.m550paddingVpY3zN4$default(Modifier.Companion, 0.0f, Dp.m5363constructorimpl(16), 1, null);
            String stringResource = StringResources_androidKt.stringResource(R.string.format_of_coefficients, startRestartGroup, 6);
            TextStyle h3 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getH3();
            composer2 = startRestartGroup;
            TextKt.m1333Text4IGK_g(stringResource, m550paddingVpY3zN4$default, SharedColorKt.getWhite(MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable)), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, h3, composer2, 48, 0, 65528);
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
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPickerKt$OddFormatTitle$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                invoke(composer3, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i2) {
                OddFormatPickerKt.OddFormatTitle(composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    public static final void OddFormatTopPickerItem(final TextSnappedItem item, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(item, "item");
        Composer startRestartGroup = composer.startRestartGroup(1723028040);
        ComposerKt.sourceInformation(startRestartGroup, "C(OddFormatTopPickerItem)");
        if ((i & 14) == 0) {
            i2 = (startRestartGroup.changed(item) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) != 2 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1723028040, i, -1, "com.softlabs.bet20.architecture.features.settings.presentation.OddFormatTopPickerItem (OddFormatPicker.kt:134)");
            }
            startRestartGroup.startReplaceableGroup(693286680);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Row)P(2,1,3)76@3779L58,77@3842L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(Modifier.Companion);
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m2666constructorimpl = Updater.m2666constructorimpl(startRestartGroup);
            Updater.m2673setimpl(m2666constructorimpl, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(2058660585);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -326682417, "C78@3887L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f = 8;
            float f2 = 0;
            float f3 = 12;
            TextKt.m1333Text4IGK_g("1", PaddingKt.m548padding3ABfNKs(BackgroundKt.m220backgroundbw27NRU(Modifier.Companion, MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable).m1104getBackground0d7_KjU(), RoundedCornerShapeKt.m812RoundedCornerShapea9UjIt4(Dp.m5363constructorimpl(f), Dp.m5363constructorimpl(f2), Dp.m5363constructorimpl(f2), Dp.m5363constructorimpl(f))), Dp.m5363constructorimpl(f3)), SharedColorKt.getWhite(MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable)), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.m5293getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getH6(), startRestartGroup, 6, 3120, 55288);
            composer2 = startRestartGroup;
            TextKt.m1333Text4IGK_g(item.getText(), PaddingKt.m548padding3ABfNKs(BackgroundKt.m220backgroundbw27NRU(Modifier.Companion, Color.m3065copywmQWz5c$default(MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable).m1104getBackground0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m812RoundedCornerShapea9UjIt4(Dp.m5363constructorimpl(f2), Dp.m5363constructorimpl(f), Dp.m5363constructorimpl(f), Dp.m5363constructorimpl(f2))), Dp.m5363constructorimpl(f3)), SharedColorKt.getWhite(MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable)), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.m5293getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getH6(), composer2, 0, 3120, 55288);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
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
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPickerKt$OddFormatTopPickerItem$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                invoke(composer3, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i3) {
                OddFormatPickerKt.OddFormatTopPickerItem(TextSnappedItem.this, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
