package com.softlabs.core_ui.presentation.components.wheel_picker;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.MaterialTheme;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.core_ui.presentation.ui.theme.color.SharedColorKt;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.objectweb.asm.Opcodes;
/* compiled from: WheelContentPicker.kt */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÜ\u0001\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112F\u0010\u0012\u001aB\u0012\u0004\u0012\u00020\u0014\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001a2)\b\u0002\u0010\u001b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002H\u00020\u001d¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00010\u001cH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006!"}, d2 = {"WheelContentPicker", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/softlabs/core_ui/presentation/components/wheel_picker/BaseSnappedItem;", FirebaseAnalytics.Param.ITEMS, "", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "modifier", "Landroidx/compose/ui/Modifier;", ViewHierarchyNode.JsonKeys.HEIGHT, "Landroidx/compose/ui/unit/Dp;", "rowCount", "", "separatorColor", "Landroidx/compose/ui/graphics/Color;", "userScrollEnabled", "", FirebaseAnalytics.Param.CONTENT, "Lkotlin/Function3;", "Landroidx/compose/foundation/lazy/LazyItemScope;", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.INDEX, "isSelected", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "onSnappedItem", "Lkotlin/Function1;", "Lcom/softlabs/core_ui/presentation/components/wheel_picker/SnappedItem;", "snappedTime", "WheelContentPicker-Fia00SE", "(Ljava/util/List;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/Modifier;FILandroidx/compose/ui/graphics/Color;ZLkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class WheelContentPickerKt {
    /* renamed from: WheelContentPicker-Fia00SE  reason: not valid java name */
    public static final <T extends BaseSnappedItem> void m7175WheelContentPickerFia00SE(final List<? extends T> items, final LazyListState lazyListState, Modifier modifier, float f, int i, Color color, boolean z, final Function5<? super LazyItemScope, ? super Integer, ? super Boolean, ? super Composer, ? super Integer, Unit> content, Function1<? super SnappedItem<T>, Unit> function1, Composer composer, final int i2, final int i3) {
        Color color2;
        int i4;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(1617222001);
        ComposerKt.sourceInformation(startRestartGroup, "C(WheelContentPicker)P(2,3,4,1:c#ui.unit.Dp,6,7:c#ui.graphics.Color,8)");
        Modifier.Companion companion = (i3 & 4) != 0 ? Modifier.Companion : modifier;
        float m5363constructorimpl = (i3 & 8) != 0 ? Dp.m5363constructorimpl((float) Opcodes.IF_ICMPNE) : f;
        int i5 = (i3 & 16) != 0 ? 5 : i;
        if ((i3 & 32) != 0) {
            color2 = Color.m3056boximpl(SharedColorKt.getGrayFont(MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable)));
            i4 = i2 & (-458753);
        } else {
            color2 = color;
            i4 = i2;
        }
        boolean z2 = (i3 & 64) != 0 ? true : z;
        final WheelContentPickerKt$WheelContentPicker$1 wheelContentPickerKt$WheelContentPicker$1 = (i3 & 256) != 0 ? new Function1<SnappedItem<T>, Unit>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelContentPickerKt$WheelContentPicker$1
            public final void invoke(SnappedItem<T> it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke((SnappedItem) ((SnappedItem) obj));
                return Unit.INSTANCE;
            }
        } : function1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1617222001, i4, -1, "com.softlabs.core_ui.presentation.components.wheel_picker.WheelContentPicker (WheelContentPicker.kt:25)");
        }
        Alignment center = Alignment.Companion.getCenter();
        int i6 = ((i4 >> 6) & 14) | 48;
        startRestartGroup.startReplaceableGroup(733328855);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Box)P(2,1,3)69@3214L67,70@3286L130:Box.kt#2w3rfo");
        int i7 = i6 >> 3;
        MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, startRestartGroup, (i7 & 112) | (i7 & 14));
        startRestartGroup.startReplaceableGroup(-1323940314);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
        Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
        int i8 = ((((i6 << 3) & 112) << 9) & 7168) | 6;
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
        Updater.m2673setimpl(m2666constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, Integer.valueOf((i8 >> 3) & 112));
        startRestartGroup.startReplaceableGroup(2058660585);
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1253629358, "C71@3331L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        int i9 = i4 >> 3;
        int i10 = i4 << 3;
        final Function1<? super SnappedItem<T>, Unit> function12 = wheelContentPickerKt$WheelContentPicker$1;
        WheelPickerKt.m7177WheelPickerg6exlyQ(lazyListState, companion, items.size(), i5, m5363constructorimpl, color2, null, z2, new Function1<Integer, Integer>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelContentPickerKt$WheelContentPicker$2$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Integer invoke(int i11) {
                BaseSnappedItem baseSnappedItem = (BaseSnappedItem) CollectionsKt.getOrNull(items, i11);
                if (baseSnappedItem != null) {
                    wheelContentPickerKt$WheelContentPicker$1.invoke(new SnappedItem(baseSnappedItem, i11));
                }
                return Integer.valueOf(i11);
            }
        }, content, startRestartGroup, (i9 & 7168) | (i9 & 14) | (i9 & 112) | (57344 & i10) | (458752 & i4) | (i10 & 29360128) | (1879048192 & (i4 << 6)), 64);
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
        final Modifier modifier2 = companion;
        final float f2 = m5363constructorimpl;
        final int i11 = i5;
        final Color color3 = color2;
        final boolean z3 = z2;
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.WheelContentPickerKt$WheelContentPicker$3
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

            public final void invoke(Composer composer2, int i12) {
                WheelContentPickerKt.m7175WheelContentPickerFia00SE(items, lazyListState, modifier2, f2, i11, color3, z3, content, function12, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
            }
        });
    }
}
