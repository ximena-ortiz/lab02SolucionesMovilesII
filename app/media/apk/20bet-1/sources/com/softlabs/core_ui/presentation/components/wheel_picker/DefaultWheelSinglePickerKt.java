package com.softlabs.core_ui.presentation.components.wheel_picker;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.unit.Dp;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.core_ui.presentation.ui.theme.color.SharedColorKt;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.objectweb.asm.Opcodes;
/* compiled from: DefaultWheelSinglePicker.kt */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a²\u0001\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162+\b\u0002\u0010\u0017\u001a%\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002H\u00020\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0018H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"DefaultWheelSinglePicker", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/softlabs/core_ui/presentation/components/wheel_picker/BaseSnappedItem;", FirebaseAnalytics.Param.ITEMS, "", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "modifier", "Landroidx/compose/ui/Modifier;", ViewHierarchyNode.JsonKeys.HEIGHT, "Landroidx/compose/ui/unit/Dp;", "rowCount", "", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "textColor", "Landroidx/compose/ui/graphics/Color;", "selectedFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "defaultFontFamily", "userScrollEnabled", "", "onSnappedItem", "Lkotlin/Function1;", "Lcom/softlabs/core_ui/presentation/components/wheel_picker/SnappedItem;", "Lkotlin/ParameterName;", "name", "snappedItem", "DefaultWheelSinglePicker-XnxHe8c", "(Ljava/util/List;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/Modifier;FILandroidx/compose/ui/text/TextStyle;JLandroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontFamily;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DefaultWheelSinglePickerKt {
    /* renamed from: DefaultWheelSinglePicker-XnxHe8c  reason: not valid java name */
    public static final <T extends BaseSnappedItem> void m7174DefaultWheelSinglePickerXnxHe8c(final List<? extends T> items, final LazyListState lazyListState, Modifier modifier, float f, int i, TextStyle textStyle, long j, FontFamily fontFamily, FontFamily fontFamily2, boolean z, Function1<? super SnappedItem<T>, Integer> function1, Composer composer, final int i2, final int i3, final int i4) {
        TextStyle textStyle2;
        int i5;
        long j2;
        GenericFontFamily genericFontFamily;
        GenericFontFamily genericFontFamily2;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Composer startRestartGroup = composer.startRestartGroup(1847965682);
        Modifier.Companion companion = (i4 & 4) != 0 ? Modifier.Companion : modifier;
        float m5363constructorimpl = (i4 & 8) != 0 ? Dp.m5363constructorimpl((float) Opcodes.IF_ICMPNE) : f;
        int i6 = (i4 & 16) != 0 ? 3 : i;
        if ((i4 & 32) != 0) {
            textStyle2 = MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getH5();
            i5 = i2 & (-458753);
        } else {
            textStyle2 = textStyle;
            i5 = i2;
        }
        if ((i4 & 64) != 0) {
            j2 = SharedColorKt.getWhite(MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable));
            i5 &= -3670017;
        } else {
            j2 = j;
        }
        if ((i4 & 128) != 0) {
            genericFontFamily = FontFamily.Companion.getMonospace();
            i5 &= -29360129;
        } else {
            genericFontFamily = fontFamily;
        }
        if ((i4 & 256) != 0) {
            genericFontFamily2 = FontFamily.Companion.getMonospace();
            i5 &= -234881025;
        } else {
            genericFontFamily2 = fontFamily2;
        }
        boolean z2 = (i4 & 512) != 0 ? true : z;
        final DefaultWheelSinglePickerKt$DefaultWheelSinglePicker$1 defaultWheelSinglePickerKt$DefaultWheelSinglePicker$1 = (i4 & 1024) != 0 ? new Function1() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.DefaultWheelSinglePickerKt$DefaultWheelSinglePicker$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(SnappedItem<T> snappedItem) {
                Intrinsics.checkNotNullParameter(snappedItem, "<anonymous parameter 0>");
                return null;
            }
        } : function1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1847965682, i5, i3, "com.softlabs.core_ui.presentation.components.wheel_picker.DefaultWheelSinglePicker (DefaultWheelSinglePicker.kt:28)");
        }
        Alignment center = Alignment.Companion.getCenter();
        int i7 = ((i5 >> 6) & 14) | 48;
        startRestartGroup.startReplaceableGroup(733328855);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Box)P(2,1,3)69@3214L67,70@3286L130:Box.kt#2w3rfo");
        int i8 = i7 >> 3;
        final FontFamily fontFamily3 = genericFontFamily2;
        MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, startRestartGroup, (i8 & 14) | (i8 & 112));
        startRestartGroup.startReplaceableGroup(-1323940314);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
        Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
        final FontFamily fontFamily4 = genericFontFamily;
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
        int i9 = ((((i7 << 3) & 112) << 9) & 7168) | 6;
        final Modifier modifier2 = companion;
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
        modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, Integer.valueOf((i9 >> 3) & 112));
        startRestartGroup.startReplaceableGroup(2058660585);
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1253629358, "C71@3331L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        List<? extends T> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BaseSnappedItem) it.next()).getText());
        }
        int i10 = i5 >> 3;
        int i11 = i5 << 3;
        WheelTextPickerKt.m7180WheelTextPickerNgTR8yo(lazyListState, null, m5363constructorimpl, arrayList, i6, z2, textStyle2, j2, fontFamily4, fontFamily3, new Function1<Integer, Integer>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.DefaultWheelSinglePickerKt$DefaultWheelSinglePicker$2$2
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

            public final Integer invoke(int i12) {
                Integer invoke;
                BaseSnappedItem baseSnappedItem = (BaseSnappedItem) CollectionsKt.getOrNull(items, i12);
                if (baseSnappedItem != null && (invoke = defaultWheelSinglePickerKt$DefaultWheelSinglePicker$1.invoke(new SnappedItem(baseSnappedItem, i12))) != null) {
                    return Integer.valueOf(invoke.intValue());
                }
                return Integer.valueOf(i12);
            }
        }, startRestartGroup, (i10 & 896) | (i10 & 14) | 4096 | (57344 & i5) | ((i5 >> 12) & Opcodes.ASM7) | (3670016 & i11) | (29360128 & i11) | (234881024 & i11) | (i11 & 1879048192), 0, 2);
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
        final float f2 = m5363constructorimpl;
        final int i12 = i6;
        final TextStyle textStyle3 = textStyle2;
        final Function1<? super SnappedItem<T>, Integer> function12 = defaultWheelSinglePickerKt$DefaultWheelSinglePicker$1;
        final long j3 = j2;
        final boolean z3 = z2;
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.wheel_picker.DefaultWheelSinglePickerKt$DefaultWheelSinglePicker$3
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

            public final void invoke(Composer composer2, int i13) {
                DefaultWheelSinglePickerKt.m7174DefaultWheelSinglePickerXnxHe8c(items, lazyListState, modifier2, f2, i12, textStyle3, j3, fontFamily4, fontFamily3, z3, function12, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
            }
        });
    }
}
