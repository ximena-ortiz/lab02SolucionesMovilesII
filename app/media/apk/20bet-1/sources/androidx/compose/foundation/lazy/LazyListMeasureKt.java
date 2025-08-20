package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
/* compiled from: LazyListMeasure.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008c\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0002\u001aB\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0002\u001a4\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0002\u001aî\u0001\u0010%\u001a\u00020&2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00022\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u0010\u0014\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00102\u001a\u0002032\u0006\u0010!\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2/\u00104\u001a+\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020806¢\u0006\u0002\b9\u0012\u0004\u0012\u00020:05H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b;\u0010<\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006="}, d2 = {"EmptyRange", "Lkotlin/Pair;", "", "notInEmptyRange", "", "getNotInEmptyRange", "(I)Z", "calculateItemsOffsets", "", "Landroidx/compose/foundation/lazy/LazyListPositionedItem;", FirebaseAnalytics.Param.ITEMS, "", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "isVertical", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "createItemsAfterList", "visibleItems", "measuredItemProvider", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "itemsCount", "beyondBoundsItemCount", "pinnedItems", "createItemsBeforeList", "currentFirstItemIndex", "measureLazyList", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "scrollToBeConsumed", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "headerIndexes", "placementAnimator", "Landroidx/compose/foundation/lazy/LazyListItemPlacementAnimator;", TtmlNode.TAG_LAYOUT, "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyList-CD5nmq0", "(ILandroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;IIIIIIFJZLjava/util/List;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/LazyListItemPlacementAnimator;ILjava/util/List;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyListMeasureKt {
    private static final Pair<Integer, Integer> EmptyRange = TuplesKt.to(Integer.MIN_VALUE, Integer.MIN_VALUE);

    private static final int calculateItemsOffsets$reverseAware(int i, boolean z, int i2) {
        return !z ? i : (i2 - i) - 1;
    }

    private static final boolean getNotInEmptyRange(int i) {
        return i != Integer.MIN_VALUE;
    }

    /* renamed from: measureLazyList-CD5nmq0  reason: not valid java name */
    public static final LazyListMeasureResult m655measureLazyListCD5nmq0(int i, LazyListMeasuredItemProvider measuredItemProvider, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, boolean z, List<Integer> headerIndexes, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z2, Density density, LazyListItemPlacementAnimator placementAnimator, int i8, List<Integer> pinnedItems, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> layout) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        LazyListMeasuredItem lazyListMeasuredItem;
        ArrayList arrayList;
        int i17;
        int i18;
        Intrinsics.checkNotNullParameter(measuredItemProvider, "measuredItemProvider");
        Intrinsics.checkNotNullParameter(headerIndexes, "headerIndexes");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(placementAnimator, "placementAnimator");
        Intrinsics.checkNotNullParameter(pinnedItems, "pinnedItems");
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (i3 >= 0) {
            if (i4 >= 0) {
                if (i <= 0) {
                    return new LazyListMeasureResult(null, 0, false, 0.0f, layout.invoke(Integer.valueOf(Constraints.m5309getMinWidthimpl(j)), Integer.valueOf(Constraints.m5308getMinHeightimpl(j)), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$1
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
                int i19 = i6;
                if (i19 >= i) {
                    i19 = i - 1;
                    i9 = 0;
                } else {
                    i9 = i7;
                }
                int roundToInt = MathKt.roundToInt(f);
                int i20 = i9 - roundToInt;
                if (i19 == 0 && i20 < 0) {
                    roundToInt += i20;
                    i20 = 0;
                }
                ArrayList arrayList2 = new ArrayList();
                int i21 = -i3;
                int i22 = i21 + (i5 < 0 ? i5 : 0);
                int i23 = i20 + i22;
                int i24 = 0;
                while (i23 < 0 && i19 > 0) {
                    int i25 = i19 - 1;
                    LazyListMeasuredItem andMeasure = measuredItemProvider.getAndMeasure(i25);
                    arrayList2.add(0, andMeasure);
                    i24 = Math.max(i24, andMeasure.getCrossAxisSize());
                    i23 += andMeasure.getSizeWithSpacings();
                    i19 = i25;
                }
                if (i23 < i22) {
                    roundToInt += i23;
                    i23 = i22;
                }
                int i26 = i23 - i22;
                int i27 = i2 + i4;
                int i28 = i24;
                int i29 = i19;
                int coerceAtLeast = RangesKt.coerceAtLeast(i27, 0);
                int i30 = -i26;
                int size = arrayList2.size();
                int i31 = i29;
                int i32 = i26;
                for (int i33 = 0; i33 < size; i33++) {
                    i31++;
                    i30 += ((LazyListMeasuredItem) arrayList2.get(i33)).getSizeWithSpacings();
                }
                int i34 = i28;
                int i35 = i30;
                int i36 = i31;
                while (i36 < i && (i35 < coerceAtLeast || i35 <= 0 || arrayList2.isEmpty())) {
                    int i37 = coerceAtLeast;
                    LazyListMeasuredItem andMeasure2 = measuredItemProvider.getAndMeasure(i36);
                    i35 += andMeasure2.getSizeWithSpacings();
                    if (i35 <= i22) {
                        i17 = i22;
                        if (i36 != i - 1) {
                            i18 = i36 + 1;
                            i32 -= andMeasure2.getSizeWithSpacings();
                            i36++;
                            i29 = i18;
                            coerceAtLeast = i37;
                            i22 = i17;
                        }
                    } else {
                        i17 = i22;
                    }
                    int max = Math.max(i34, andMeasure2.getCrossAxisSize());
                    arrayList2.add(andMeasure2);
                    i34 = max;
                    i18 = i29;
                    i36++;
                    i29 = i18;
                    coerceAtLeast = i37;
                    i22 = i17;
                }
                if (i35 < i2) {
                    int i38 = i2 - i35;
                    int i39 = i35 + i38;
                    int i40 = i29;
                    i14 = i32 - i38;
                    while (i14 < i3 && i40 > 0) {
                        int i41 = i27;
                        int i42 = i40 - 1;
                        int i43 = i36;
                        LazyListMeasuredItem andMeasure3 = measuredItemProvider.getAndMeasure(i42);
                        arrayList2.add(0, andMeasure3);
                        i34 = Math.max(i34, andMeasure3.getCrossAxisSize());
                        i14 += andMeasure3.getSizeWithSpacings();
                        i40 = i42;
                        i27 = i41;
                        i36 = i43;
                    }
                    i10 = i27;
                    i11 = i36;
                    int i44 = roundToInt + i38;
                    if (i14 < 0) {
                        i12 = i39 + i14;
                        i13 = i44 + i14;
                        i15 = i40;
                        i14 = 0;
                    } else {
                        i12 = i39;
                        i13 = i44;
                        i15 = i40;
                    }
                } else {
                    i10 = i27;
                    i11 = i36;
                    i12 = i35;
                    i13 = roundToInt;
                    i14 = i32;
                    i15 = i29;
                }
                int i45 = i34;
                float f2 = (MathKt.getSign(MathKt.roundToInt(f)) != MathKt.getSign(i13) || Math.abs(MathKt.roundToInt(f)) < Math.abs(i13)) ? f : i13;
                if (!(i14 >= 0)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i46 = -i14;
                LazyListMeasuredItem lazyListMeasuredItem2 = (LazyListMeasuredItem) CollectionsKt.first((List<? extends Object>) arrayList2);
                if (i3 > 0 || i5 < 0) {
                    int size2 = arrayList2.size();
                    LazyListMeasuredItem lazyListMeasuredItem3 = lazyListMeasuredItem2;
                    int i47 = i14;
                    int i48 = 0;
                    while (i48 < size2) {
                        int sizeWithSpacings = ((LazyListMeasuredItem) arrayList2.get(i48)).getSizeWithSpacings();
                        if (i47 == 0 || sizeWithSpacings > i47) {
                            break;
                        }
                        int i49 = size2;
                        if (i48 == CollectionsKt.getLastIndex(arrayList2)) {
                            break;
                        }
                        i47 -= sizeWithSpacings;
                        i48++;
                        lazyListMeasuredItem3 = (LazyListMeasuredItem) arrayList2.get(i48);
                        size2 = i49;
                    }
                    i16 = i47;
                    lazyListMeasuredItem = lazyListMeasuredItem3;
                } else {
                    i16 = i14;
                    lazyListMeasuredItem = lazyListMeasuredItem2;
                }
                List<LazyListMeasuredItem> createItemsBeforeList = createItemsBeforeList(i15, measuredItemProvider, i8, pinnedItems);
                int i50 = i45;
                int i51 = 0;
                for (int size3 = createItemsBeforeList.size(); i51 < size3; size3 = size3) {
                    i50 = Math.max(i50, createItemsBeforeList.get(i51).getCrossAxisSize());
                    i51++;
                }
                List<LazyListMeasuredItem> createItemsAfterList = createItemsAfterList(arrayList2, measuredItemProvider, i, i8, pinnedItems);
                int size4 = createItemsAfterList.size();
                for (int i52 = 0; i52 < size4; i52++) {
                    i50 = Math.max(i50, createItemsAfterList.get(i52).getCrossAxisSize());
                }
                boolean z3 = Intrinsics.areEqual(lazyListMeasuredItem, CollectionsKt.first((List<? extends Object>) arrayList2)) && createItemsBeforeList.isEmpty() && createItemsAfterList.isEmpty();
                int m5321constrainWidthK40F9xA = ConstraintsKt.m5321constrainWidthK40F9xA(j, z ? i50 : i12);
                if (z) {
                    i50 = i12;
                }
                int m5320constrainHeightK40F9xA = ConstraintsKt.m5320constrainHeightK40F9xA(j, i50);
                int i53 = i10;
                int i54 = i11;
                final List<LazyListPositionedItem> calculateItemsOffsets = calculateItemsOffsets(arrayList2, createItemsBeforeList, createItemsAfterList, m5321constrainWidthK40F9xA, m5320constrainHeightK40F9xA, i12, i2, i46, z, vertical, horizontal, z2, density);
                int i55 = i12;
                float f3 = f2;
                LazyListMeasuredItem lazyListMeasuredItem4 = lazyListMeasuredItem;
                placementAnimator.onMeasured((int) f2, m5321constrainWidthK40F9xA, m5320constrainHeightK40F9xA, calculateItemsOffsets, measuredItemProvider, z);
                final LazyListPositionedItem findOrComposeLazyListHeader = headerIndexes.isEmpty() ^ true ? LazyListHeadersKt.findOrComposeLazyListHeader(calculateItemsOffsets, measuredItemProvider, headerIndexes, i3, m5321constrainWidthK40F9xA, m5320constrainHeightK40F9xA) : null;
                boolean z4 = i54 < i || i55 > i2;
                MeasureResult invoke = layout.invoke(Integer.valueOf(m5321constrainWidthK40F9xA), Integer.valueOf(m5320constrainHeightK40F9xA), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$5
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
                        List<LazyListPositionedItem> list = calculateItemsOffsets;
                        LazyListPositionedItem lazyListPositionedItem = findOrComposeLazyListHeader;
                        int size5 = list.size();
                        for (int i56 = 0; i56 < size5; i56++) {
                            LazyListPositionedItem lazyListPositionedItem2 = list.get(i56);
                            if (lazyListPositionedItem2 != lazyListPositionedItem) {
                                lazyListPositionedItem2.place(invoke2);
                            }
                        }
                        LazyListPositionedItem lazyListPositionedItem3 = findOrComposeLazyListHeader;
                        if (lazyListPositionedItem3 != null) {
                            lazyListPositionedItem3.place(invoke2);
                        }
                    }
                });
                if (z3) {
                    arrayList = calculateItemsOffsets;
                } else {
                    ArrayList arrayList3 = new ArrayList(calculateItemsOffsets.size());
                    int size5 = calculateItemsOffsets.size();
                    for (int i56 = 0; i56 < size5; i56++) {
                        LazyListPositionedItem lazyListPositionedItem = calculateItemsOffsets.get(i56);
                        LazyListPositionedItem lazyListPositionedItem2 = lazyListPositionedItem;
                        if ((lazyListPositionedItem2.getIndex() >= ((LazyListMeasuredItem) CollectionsKt.first((List<? extends Object>) arrayList2)).getIndex() && lazyListPositionedItem2.getIndex() <= ((LazyListMeasuredItem) CollectionsKt.last((List<? extends Object>) arrayList2)).getIndex()) || lazyListPositionedItem2 == findOrComposeLazyListHeader) {
                            arrayList3.add(lazyListPositionedItem);
                        }
                    }
                    arrayList = arrayList3;
                }
                return new LazyListMeasureResult(lazyListMeasuredItem4, i16, z4, f3, invoke, arrayList, i21, i53, i, z2, z ? Orientation.Vertical : Orientation.Horizontal, i4, i5);
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private static final List<LazyListMeasuredItem> createItemsAfterList(List<LazyListMeasuredItem> list, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i, int i2, List<Integer> list2) {
        int min = Math.min(((LazyListMeasuredItem) CollectionsKt.last((List<? extends Object>) list)).getIndex() + i2, i - 1);
        int index = ((LazyListMeasuredItem) CollectionsKt.last((List<? extends Object>) list)).getIndex() + 1;
        ArrayList arrayList = null;
        if (index <= min) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(index));
                if (index == min) {
                    break;
                }
                index++;
            }
        }
        int size = list2.size();
        for (int i3 = 0; i3 < size; i3++) {
            int intValue = list2.get(i3).intValue();
            if (intValue > min) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(intValue));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final List<LazyListMeasuredItem> createItemsBeforeList(int i, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i2, List<Integer> list) {
        int max = Math.max(0, i - i2);
        int i3 = i - 1;
        ArrayList arrayList = null;
        if (max <= i3) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(i3));
                if (i3 == max) {
                    break;
                }
                i3--;
            }
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            int intValue = list.get(i4).intValue();
            if (intValue < max) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(intValue));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final List<LazyListPositionedItem> calculateItemsOffsets(List<LazyListMeasuredItem> list, List<LazyListMeasuredItem> list2, List<LazyListMeasuredItem> list3, int i, int i2, int i3, int i4, int i5, boolean z, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z2, Density density) {
        int i6 = z ? i2 : i;
        boolean z3 = true;
        boolean z4 = i3 < Math.min(i6, i4);
        if (z4) {
            if (!(i5 == 0)) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (z4) {
            if (!((list2.isEmpty() && list3.isEmpty()) ? false : false)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            int size = list.size();
            int[] iArr = new int[size];
            for (int i7 = 0; i7 < size; i7++) {
                iArr[i7] = list.get(calculateItemsOffsets$reverseAware(i7, z2, size)).getSize();
            }
            int[] iArr2 = new int[size];
            for (int i8 = 0; i8 < size; i8++) {
                iArr2[i8] = 0;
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
                    int i9 = iArr2[first];
                    LazyListMeasuredItem lazyListMeasuredItem = list.get(calculateItemsOffsets$reverseAware(first, z2, size));
                    if (z2) {
                        i9 = (i6 - i9) - lazyListMeasuredItem.getSize();
                    }
                    arrayList.add(lazyListMeasuredItem.position(i9, i, i2));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size2 = list2.size();
            int i10 = i5;
            for (int i11 = 0; i11 < size2; i11++) {
                LazyListMeasuredItem lazyListMeasuredItem2 = list2.get(i11);
                i10 -= lazyListMeasuredItem2.getSizeWithSpacings();
                arrayList.add(lazyListMeasuredItem2.position(i10, i, i2));
            }
            int size3 = list.size();
            int i12 = i5;
            for (int i13 = 0; i13 < size3; i13++) {
                LazyListMeasuredItem lazyListMeasuredItem3 = list.get(i13);
                arrayList.add(lazyListMeasuredItem3.position(i12, i, i2));
                i12 += lazyListMeasuredItem3.getSizeWithSpacings();
            }
            int size4 = list3.size();
            for (int i14 = 0; i14 < size4; i14++) {
                LazyListMeasuredItem lazyListMeasuredItem4 = list3.get(i14);
                arrayList.add(lazyListMeasuredItem4.position(i12, i, i2));
                i12 += lazyListMeasuredItem4.getSizeWithSpacings();
            }
        }
        return arrayList;
    }
}
