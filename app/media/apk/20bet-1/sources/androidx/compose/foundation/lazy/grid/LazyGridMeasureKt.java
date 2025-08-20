package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
/* compiled from: LazyGridMeasure.kt */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aP\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\bH\u0083\bø\u0001\u0000\u001a\u008c\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002\u001aè\u0001\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012/\u00102\u001a+\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002050\b¢\u0006\u0002\b6\u0012\u0004\u0012\u00020703H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a$\u0010:\u001a\u00020\u000e*\u00020\u00022\u0006\u0010;\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006<"}, d2 = {"calculateExtraItems", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "pinnedItems", "", "measuredItemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "itemConstraints", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Constraints;", "filter", "", "calculateItemsOffsets", "", "Landroidx/compose/foundation/lazy/grid/LazyGridPositionedItem;", "lines", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "itemsBefore", "itemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "firstLineScrollOffset", "isVertical", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "measureLazyGrid", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "itemsCount", "measuredLineProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenLines", "firstVisibleLineIndex", "firstVisibleLineScrollOffset", "scrollToBeConsumed", "", "constraints", "placementAnimator", "Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;", "spanLayoutProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", TtmlNode.TAG_LAYOUT, "Lkotlin/Function3;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyGrid-ZRKPzZ8", "(ILandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;IIIIIIFJZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;Ljava/util/List;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "positionExtraItem", "mainAxisOffset", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyGridMeasureKt {
    private static final int calculateItemsOffsets$reverseAware(int i, boolean z, int i2) {
        return !z ? i : (i2 - i) - 1;
    }

    /* renamed from: measureLazyGrid-ZRKPzZ8  reason: not valid java name */
    public static final LazyGridMeasureResult m684measureLazyGridZRKPzZ8(int i, LazyGridMeasuredLineProvider measuredLineProvider, LazyGridMeasuredItemProvider measuredItemProvider, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, boolean z, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z2, Density density, LazyGridItemPlacementAnimator placementAnimator, LazyGridSpanLayoutProvider spanLayoutProvider, List<Integer> pinnedItems, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> layout) {
        int i8;
        int i9;
        int i10;
        int i11;
        int m5321constrainWidthK40F9xA;
        int m5306getMaxHeightimpl;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        float f2;
        int i20;
        int i21;
        int i22;
        LazyGridMeasuredItem[] items;
        LazyGridMeasuredItem lazyGridMeasuredItem;
        int i23;
        int i24;
        Intrinsics.checkNotNullParameter(measuredLineProvider, "measuredLineProvider");
        Intrinsics.checkNotNullParameter(measuredItemProvider, "measuredItemProvider");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(placementAnimator, "placementAnimator");
        Intrinsics.checkNotNullParameter(spanLayoutProvider, "spanLayoutProvider");
        Intrinsics.checkNotNullParameter(pinnedItems, "pinnedItems");
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (i3 >= 0) {
            if (i4 >= 0) {
                if (i <= 0) {
                    return new LazyGridMeasureResult(null, 0, false, 0.0f, layout.invoke(Integer.valueOf(Constraints.m5309getMinWidthimpl(j)), Integer.valueOf(Constraints.m5308getMinHeightimpl(j)), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$1
                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2(Placeable.PlacementScope invoke) {
                            Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                            invoke2(placementScope);
                            return Unit.INSTANCE;
                        }
                    }), CollectionsKt.emptyList(), -i3, i2 + i4, 0, z2, z ? Orientation.Vertical : Orientation.Horizontal, i4, i5);
                }
                int roundToInt = MathKt.roundToInt(f);
                int i25 = i7 - roundToInt;
                if (i6 == 0 && i25 < 0) {
                    roundToInt += i25;
                    i25 = 0;
                }
                ArrayList arrayList = new ArrayList();
                int i26 = -i3;
                int i27 = i26 + (i5 < 0 ? i5 : 0);
                int i28 = i25 + i27;
                int i29 = i6;
                while (i28 < 0 && i29 > 0) {
                    int i30 = i29 - 1;
                    LazyGridMeasuredLine andMeasure = measuredLineProvider.getAndMeasure(i30);
                    arrayList.add(0, andMeasure);
                    i28 += andMeasure.getMainAxisSizeWithSpacings();
                    i29 = i30;
                }
                if (i28 < i27) {
                    roundToInt += i28;
                    i28 = i27;
                }
                int i31 = i28 - i27;
                int i32 = i2 + i4;
                int i33 = i26;
                int coerceAtLeast = RangesKt.coerceAtLeast(i32, 0);
                int i34 = -i31;
                int size = arrayList.size();
                int i35 = i34;
                int i36 = i29;
                for (int i37 = 0; i37 < size; i37++) {
                    i36++;
                    i35 += ((LazyGridMeasuredLine) arrayList.get(i37)).getMainAxisSizeWithSpacings();
                }
                int i38 = i31;
                int i39 = i32;
                int i40 = i35;
                int i41 = i36;
                while (i41 < i && (i40 < coerceAtLeast || i40 <= 0 || arrayList.isEmpty())) {
                    int i42 = coerceAtLeast;
                    LazyGridMeasuredLine andMeasure2 = measuredLineProvider.getAndMeasure(i41);
                    if (andMeasure2.isEmpty()) {
                        break;
                    }
                    int mainAxisSizeWithSpacings = i40 + andMeasure2.getMainAxisSizeWithSpacings();
                    if (mainAxisSizeWithSpacings <= i27) {
                        i23 = i27;
                        i24 = mainAxisSizeWithSpacings;
                        if (((LazyGridMeasuredItem) ArraysKt.last(andMeasure2.getItems())).getIndex() != i - 1) {
                            i38 -= andMeasure2.getMainAxisSizeWithSpacings();
                            i29 = i41 + 1;
                            i41++;
                            coerceAtLeast = i42;
                            i40 = i24;
                            i27 = i23;
                        }
                    } else {
                        i23 = i27;
                        i24 = mainAxisSizeWithSpacings;
                    }
                    arrayList.add(andMeasure2);
                    i41++;
                    coerceAtLeast = i42;
                    i40 = i24;
                    i27 = i23;
                }
                if (i40 < i2) {
                    int i43 = i2 - i40;
                    i40 += i43;
                    int i44 = i38 - i43;
                    while (i44 < i3 && i29 > 0) {
                        int i45 = i29 - 1;
                        LazyGridMeasuredLine andMeasure3 = measuredLineProvider.getAndMeasure(i45);
                        arrayList.add(0, andMeasure3);
                        i44 += andMeasure3.getMainAxisSizeWithSpacings();
                        i29 = i45;
                    }
                    i8 = 0;
                    roundToInt += i43;
                    if (i44 < 0) {
                        roundToInt += i44;
                        i40 += i44;
                        i9 = 0;
                    } else {
                        i9 = i44;
                    }
                } else {
                    int i46 = i38;
                    i8 = 0;
                    i9 = i46;
                }
                int i47 = i40;
                float f3 = (MathKt.getSign(MathKt.roundToInt(f)) != MathKt.getSign(roundToInt) || Math.abs(MathKt.roundToInt(f)) < Math.abs(roundToInt)) ? f : roundToInt;
                if ((i9 >= 0 ? 1 : i8) == 0) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i48 = -i9;
                LazyGridMeasuredLine lazyGridMeasuredLine = (LazyGridMeasuredLine) CollectionsKt.first((List<? extends Object>) arrayList);
                LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) ArraysKt.firstOrNull(lazyGridMeasuredLine.getItems());
                int index = lazyGridMeasuredItem2 != null ? lazyGridMeasuredItem2.getIndex() : i8;
                LazyGridMeasuredLine lazyGridMeasuredLine2 = (LazyGridMeasuredLine) CollectionsKt.lastOrNull((List<? extends Object>) arrayList);
                int index2 = (lazyGridMeasuredLine2 == null || (items = lazyGridMeasuredLine2.getItems()) == null || (lazyGridMeasuredItem = (LazyGridMeasuredItem) ArraysKt.lastOrNull(items)) == null) ? i8 : lazyGridMeasuredItem.getIndex();
                int size2 = pinnedItems.size();
                ArrayList arrayList2 = null;
                int i49 = i9;
                List list = null;
                int i50 = 0;
                while (i50 < size2) {
                    int i51 = size2;
                    int intValue = pinnedItems.get(i50).intValue();
                    if (intValue >= 0 && intValue < index) {
                        long m688itemConstraintsOenEA2s = measuredLineProvider.m688itemConstraintsOenEA2s(intValue);
                        i16 = index2;
                        i17 = index;
                        i18 = i48;
                        i15 = i39;
                        i19 = i47;
                        f2 = f3;
                        i20 = i50;
                        i21 = i33;
                        i22 = i49;
                        LazyGridMeasuredItem m685getAndMeasure3p2s80s$default = LazyGridMeasuredItemProvider.m685getAndMeasure3p2s80s$default(measuredItemProvider, intValue, 0, m688itemConstraintsOenEA2s, 2, null);
                        ArrayList arrayList3 = list == null ? new ArrayList() : list;
                        arrayList3.add(m685getAndMeasure3p2s80s$default);
                        list = arrayList3;
                    } else {
                        i15 = i39;
                        i16 = index2;
                        i17 = index;
                        i18 = i48;
                        i19 = i47;
                        f2 = f3;
                        i20 = i50;
                        i21 = i33;
                        i22 = i49;
                    }
                    i50 = i20 + 1;
                    f3 = f2;
                    i49 = i22;
                    i39 = i15;
                    index2 = i16;
                    index = i17;
                    i48 = i18;
                    i47 = i19;
                    i33 = i21;
                    size2 = i51;
                }
                int i52 = i39;
                int i53 = index2;
                int i54 = index;
                int i55 = i48;
                int i56 = i47;
                float f4 = f3;
                int i57 = i33;
                int i58 = i49;
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                List list2 = list;
                int size3 = pinnedItems.size();
                int i59 = 0;
                while (i59 < size3) {
                    int intValue2 = pinnedItems.get(i59).intValue();
                    int i60 = i53;
                    if (i60 + 1 <= intValue2 && intValue2 < i) {
                        i12 = i59;
                        i13 = i60;
                        i14 = size3;
                        LazyGridMeasuredItem m685getAndMeasure3p2s80s$default2 = LazyGridMeasuredItemProvider.m685getAndMeasure3p2s80s$default(measuredItemProvider, intValue2, 0, measuredLineProvider.m688itemConstraintsOenEA2s(intValue2), 2, null);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        List list3 = arrayList2;
                        list3.add(m685getAndMeasure3p2s80s$default2);
                        arrayList2 = list3;
                    } else {
                        i12 = i59;
                        i13 = i60;
                        i14 = size3;
                    }
                    i59 = i12 + 1;
                    size3 = i14;
                    i53 = i13;
                }
                int i61 = i53;
                if (arrayList2 == null) {
                    arrayList2 = CollectionsKt.emptyList();
                }
                List list4 = arrayList2;
                if (i3 > 0 || i5 < 0) {
                    int size4 = arrayList.size();
                    int i62 = i58;
                    int i63 = 0;
                    while (i63 < size4) {
                        int mainAxisSizeWithSpacings2 = ((LazyGridMeasuredLine) arrayList.get(i63)).getMainAxisSizeWithSpacings();
                        if (i62 == 0 || mainAxisSizeWithSpacings2 > i62 || i63 == CollectionsKt.getLastIndex(arrayList)) {
                            break;
                        }
                        i62 -= mainAxisSizeWithSpacings2;
                        i63++;
                        lazyGridMeasuredLine = (LazyGridMeasuredLine) arrayList.get(i63);
                    }
                    i10 = i62;
                } else {
                    i10 = i58;
                }
                LazyGridMeasuredLine lazyGridMeasuredLine3 = lazyGridMeasuredLine;
                if (z) {
                    m5321constrainWidthK40F9xA = Constraints.m5307getMaxWidthimpl(j);
                    i11 = i56;
                } else {
                    i11 = i56;
                    m5321constrainWidthK40F9xA = ConstraintsKt.m5321constrainWidthK40F9xA(j, i11);
                }
                if (z) {
                    m5306getMaxHeightimpl = ConstraintsKt.m5320constrainHeightK40F9xA(j, i11);
                } else {
                    m5306getMaxHeightimpl = Constraints.m5306getMaxHeightimpl(j);
                }
                int i64 = i11;
                final List<LazyGridPositionedItem> calculateItemsOffsets = calculateItemsOffsets(arrayList, list2, list4, m5321constrainWidthK40F9xA, m5306getMaxHeightimpl, i11, i2, i55, z, vertical, horizontal, z2, density);
                placementAnimator.onMeasured((int) f4, m5321constrainWidthK40F9xA, m5306getMaxHeightimpl, calculateItemsOffsets, measuredItemProvider, spanLayoutProvider, z);
                boolean z3 = i61 != i + (-1) || i64 > i2;
                MeasureResult invoke = layout.invoke(Integer.valueOf(m5321constrainWidthK40F9xA), Integer.valueOf(m5306getMaxHeightimpl), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$3
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                        invoke2(placementScope);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2(Placeable.PlacementScope invoke2) {
                        Intrinsics.checkNotNullParameter(invoke2, "$this$invoke");
                        List<LazyGridPositionedItem> list5 = calculateItemsOffsets;
                        int size5 = list5.size();
                        for (int i65 = 0; i65 < size5; i65++) {
                            list5.get(i65).place(invoke2);
                        }
                    }
                });
                if (!list2.isEmpty() || !list4.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList(calculateItemsOffsets.size());
                    int size5 = calculateItemsOffsets.size();
                    int i65 = 0;
                    while (i65 < size5) {
                        LazyGridPositionedItem lazyGridPositionedItem = calculateItemsOffsets.get(i65);
                        int index3 = lazyGridPositionedItem.getIndex();
                        int i66 = i54;
                        if (i66 <= index3 && index3 <= i61) {
                            arrayList4.add(lazyGridPositionedItem);
                        }
                        i65++;
                        i54 = i66;
                    }
                    calculateItemsOffsets = arrayList4;
                }
                return new LazyGridMeasureResult(lazyGridMeasuredLine3, i10, z3, f4, invoke, calculateItemsOffsets, i57, i52, i, z2, z ? Orientation.Vertical : Orientation.Horizontal, i4, i5);
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private static final List<LazyGridPositionedItem> calculateItemsOffsets(List<LazyGridMeasuredLine> list, List<LazyGridMeasuredItem> list2, List<LazyGridMeasuredItem> list3, int i, int i2, int i3, int i4, int i5, boolean z, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z2, Density density) {
        int i6 = z ? i2 : i;
        boolean z3 = true;
        boolean z4 = i3 < Math.min(i6, i4);
        if (z4) {
            if (!(i5 == 0)) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        int size = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            i7 += list.get(i8).getItems().length;
        }
        ArrayList arrayList = new ArrayList(i7);
        if (z4) {
            if (!((list2.isEmpty() && list3.isEmpty()) ? false : false)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            int size2 = list.size();
            int[] iArr = new int[size2];
            for (int i9 = 0; i9 < size2; i9++) {
                iArr[i9] = list.get(calculateItemsOffsets$reverseAware(i9, z2, size2)).getMainAxisSize();
            }
            int[] iArr2 = new int[size2];
            for (int i10 = 0; i10 < size2; i10++) {
                iArr2[i10] = 0;
            }
            if (z) {
                if (vertical == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                vertical.arrange(density, i6, iArr, iArr2);
            } else if (horizontal == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            } else {
                horizontal.arrange(density, i6, iArr, LayoutDirection.Ltr, iArr2);
            }
            IntRange indices = ArraysKt.getIndices(iArr2);
            if (z2) {
                indices = RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int i11 = iArr2[first];
                    LazyGridMeasuredLine lazyGridMeasuredLine = list.get(calculateItemsOffsets$reverseAware(first, z2, size2));
                    if (z2) {
                        i11 = (i6 - i11) - lazyGridMeasuredLine.getMainAxisSize();
                    }
                    arrayList.addAll(lazyGridMeasuredLine.position(i11, i, i2));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size3 = list2.size();
            int i12 = i5;
            for (int i13 = 0; i13 < size3; i13++) {
                LazyGridMeasuredItem lazyGridMeasuredItem = list2.get(i13);
                i12 -= lazyGridMeasuredItem.getMainAxisSizeWithSpacings();
                arrayList.add(positionExtraItem(lazyGridMeasuredItem, i12, i, i2));
            }
            int size4 = list.size();
            int i14 = i5;
            for (int i15 = 0; i15 < size4; i15++) {
                LazyGridMeasuredLine lazyGridMeasuredLine2 = list.get(i15);
                arrayList.addAll(lazyGridMeasuredLine2.position(i14, i, i2));
                i14 += lazyGridMeasuredLine2.getMainAxisSizeWithSpacings();
            }
            int size5 = list3.size();
            for (int i16 = 0; i16 < size5; i16++) {
                LazyGridMeasuredItem lazyGridMeasuredItem2 = list3.get(i16);
                arrayList.add(positionExtraItem(lazyGridMeasuredItem2, i14, i, i2));
                i14 += lazyGridMeasuredItem2.getMainAxisSizeWithSpacings();
            }
        }
        return arrayList;
    }

    private static final LazyGridPositionedItem positionExtraItem(LazyGridMeasuredItem lazyGridMeasuredItem, int i, int i2, int i3) {
        return lazyGridMeasuredItem.position(i, 0, i2, i3, -1, -1);
    }

    private static final List<LazyGridMeasuredItem> calculateExtraItems(List<Integer> list, LazyGridMeasuredItemProvider lazyGridMeasuredItemProvider, Function1<? super Integer, Constraints> function1, Function1<? super Integer, Boolean> function12) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            int intValue = list.get(i).intValue();
            if (function12.invoke(Integer.valueOf(intValue)).booleanValue()) {
                LazyGridMeasuredItem m685getAndMeasure3p2s80s$default = LazyGridMeasuredItemProvider.m685getAndMeasure3p2s80s$default(lazyGridMeasuredItemProvider, intValue, 0, function1.invoke(Integer.valueOf(intValue)).m5313unboximpl(), 2, null);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(m685getAndMeasure3p2s80s$default);
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }
}
