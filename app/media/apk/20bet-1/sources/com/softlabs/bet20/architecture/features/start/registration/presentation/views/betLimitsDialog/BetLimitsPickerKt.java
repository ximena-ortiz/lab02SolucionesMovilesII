package com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog;

import android.graphics.Typeface;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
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
import androidx.compose.ui.unit.Dp;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.start.registration.data.models.BetLimitRegistrationModel;
import com.softlabs.core_ui.presentation.components.button.ActionStateButtonKt;
import com.softlabs.core_ui.presentation.components.button.ButtonState;
import com.softlabs.core_ui.presentation.components.wheel_picker.TextSnappedItem;
import com.softlabs.core_ui.presentation.components.wheel_picker.WheelSinglePickerKt;
import com.softlabs.core_ui.presentation.ui.theme.ThemeKt;
import com.softlabs.core_ui.presentation.ui.theme.color.ColorKt;
import com.softlabs.core_ui.presentation.ui.theme.color.SharedColorKt;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.objectweb.asm.Opcodes;
/* compiled from: BetLimitsPicker.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aP\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000f¨\u0006\u0011"}, d2 = {"BetLimitsPicker", "", RegistrationConstantsKt.ID_BET_LIMITS_CODE, "", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/BetLimitRegistrationModel;", "currentBetLimit", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "onClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "betLimit", "(Ljava/util/List;Lcom/softlabs/bet20/architecture/features/start/registration/data/models/BetLimitRegistrationModel;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "BetLimitsTitle", "(Landroidx/compose/runtime/Composer;I)V", "PreviewDefault", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetLimitsPickerKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v17 */
    public static final void BetLimitsPicker(final List<BetLimitRegistrationModel> betLimits, final BetLimitRegistrationModel currentBetLimit, final ResourceProvider resourceProvider, final Function1<? super BetLimitRegistrationModel, Unit> onClick, Composer composer, final int i) {
        Typeface typeface;
        Typeface typeface2;
        Intrinsics.checkNotNullParameter(betLimits, "betLimits");
        Intrinsics.checkNotNullParameter(currentBetLimit, "currentBetLimit");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1892547462);
        ComposerKt.sourceInformation(startRestartGroup, "C(BetLimitsPicker)P(!2,3)");
        int i2 = -1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1892547462, i, -1, "com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPicker (BetLimitsPicker.kt:40)");
        }
        Brush m3015horizontalGradient8A3gB4$default = Brush.Companion.m3015horizontalGradient8A3gB4$default(Brush.Companion, ColorKt.getEventGradientColors(), 0.0f, 0.0f, 0, 14, (Object) null);
        Iterator<BetLimitRegistrationModel> it = betLimits.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (Intrinsics.areEqual(it.next(), currentBetLimit)) {
                i2 = i3;
                break;
            } else {
                i3++;
            }
        }
        if (i2 <= 0) {
            i2 = 0;
        }
        startRestartGroup.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(startRestartGroup, "CC(remember):Composables.kt#9igjgp");
        Object rememberedValue = startRestartGroup.rememberedValue();
        if (rememberedValue == Composer.Companion.getEmpty()) {
            rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(currentBetLimit, null, 2, null);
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
        float m5363constructorimpl = Dp.m5363constructorimpl((float) Opcodes.IF_ICMPNE);
        LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(i2, 0, startRestartGroup, 0, 2);
        final boolean isScrollInProgress = rememberLazyListState.isScrollInProgress();
        BetLimitsTitle(startRestartGroup, 0);
        List<BetLimitRegistrationModel> list = betLimits;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (BetLimitRegistrationModel betLimitRegistrationModel : list) {
            arrayList.add(new TextSnappedItem(betLimitRegistrationModel.getFullName(), betLimitRegistrationModel.getId()));
        }
        ArrayList arrayList2 = arrayList;
        if (resourceProvider == null || (typeface = resourceProvider.getFont(R.font.roboto_bold)) == null) {
            typeface = Typeface.DEFAULT;
        }
        Intrinsics.checkNotNull(typeface);
        FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typeface);
        if (resourceProvider == null || (typeface2 = resourceProvider.getFont(R.font.roboto_regular)) == null) {
            typeface2 = Typeface.DEFAULT;
        }
        Intrinsics.checkNotNull(typeface2);
        WheelSinglePickerKt.m7179WheelSinglePickerXnxHe8c(arrayList2, rememberLazyListState, null, m5363constructorimpl, 5, null, 0L, FontFamily, AndroidTypeface_androidKt.FontFamily(typeface2), true, new Function1<TextSnappedItem, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerKt$BetLimitsPicker$1$1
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

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(TextSnappedItem snappedItem) {
                Intrinsics.checkNotNullParameter(snappedItem, "snappedItem");
                MutableState<BetLimitRegistrationModel> mutableState2 = mutableState;
                for (Object obj : betLimits) {
                    if (Intrinsics.areEqual(((BetLimitRegistrationModel) obj).getFullName(), snappedItem.getText())) {
                        mutableState2.setValue(obj);
                        return;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }, startRestartGroup, 805334024, 0, 100);
        String stringResource = StringResources_androidKt.stringResource(R.string.done, startRestartGroup, 6);
        ButtonState buttonState = isScrollInProgress ? ButtonState.DISABLED : ButtonState.DEFAULT;
        Boolean valueOf = Boolean.valueOf(isScrollInProgress);
        startRestartGroup.startReplaceableGroup(1618982084);
        ComposerKt.sourceInformation(startRestartGroup, "CC(remember)P(1,2,3):Composables.kt#9igjgp");
        boolean changed = startRestartGroup.changed(valueOf) | startRestartGroup.changed(onClick) | startRestartGroup.changed(mutableState);
        Object rememberedValue2 = startRestartGroup.rememberedValue();
        if (changed || rememberedValue2 == Composer.Companion.getEmpty()) {
            rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerKt$BetLimitsPicker$1$2$1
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
                    onClick.invoke(mutableState.getValue());
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue2);
        }
        startRestartGroup.endReplaceableGroup();
        ActionStateButtonKt.ActionStateButton(stringResource, null, buttonState, false, rememberedValue2, startRestartGroup, 0, 10);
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
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerKt$BetLimitsPicker$2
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

            public final void invoke(Composer composer2, int i4) {
                BetLimitsPickerKt.BetLimitsPicker(betLimits, currentBetLimit, resourceProvider, onClick, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    public static final void BetLimitsTitle(Composer composer, final int i) {
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-561358384);
        ComposerKt.sourceInformation(startRestartGroup, "C(BetLimitsTitle)");
        if (i != 0 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-561358384, i, -1, "com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsTitle (BetLimitsPicker.kt:91)");
            }
            Modifier m550paddingVpY3zN4$default = PaddingKt.m550paddingVpY3zN4$default(Modifier.Companion, 0.0f, Dp.m5363constructorimpl(16), 1, null);
            String stringResource = StringResources_androidKt.stringResource(R.string.select_limit_type, startRestartGroup, 6);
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
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerKt$BetLimitsTitle$1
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
                BetLimitsPickerKt.BetLimitsTitle(composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PreviewDefault(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-4350586);
        if (i != 0 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-4350586, i, -1, "com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.PreviewDefault (BetLimitsPicker.kt:100)");
            }
            ThemeKt.SoftLabTheme(ComposableSingletons$BetLimitsPickerKt.INSTANCE.m7090getLambda1$app_bet20com_productionRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerKt$PreviewDefault$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                BetLimitsPickerKt.PreviewDefault(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
