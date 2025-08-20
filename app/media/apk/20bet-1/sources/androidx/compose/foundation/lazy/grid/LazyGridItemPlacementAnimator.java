package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemModifierNode;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LazyGridItemPlacementAnimator.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0004H\u0002JD\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0015J\u0006\u0010*\u001a\u00020\u001dJ\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012H\u0002J!\u0010,\u001a\u00020\u001d*\u00020\u00122\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001d0.H\u0082\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u000bj\b\u0012\u0004\u0012\u00020\u0001`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0014\u001a\u00020\u0015*\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019*\u0004\u0018\u00010\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006/"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;", "", "()V", "firstVisibleIndex", "", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "keyToItemInfoMap", "", "Landroidx/compose/foundation/lazy/grid/ItemInfo;", "movingAwayKeys", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "movingAwayToEndBound", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "movingAwayToStartBound", "movingInFromEndBound", "Landroidx/compose/foundation/lazy/grid/LazyGridPositionedItem;", "movingInFromStartBound", "hasAnimations", "", "getHasAnimations", "(Landroidx/compose/foundation/lazy/grid/LazyGridPositionedItem;)Z", "node", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateItemModifierNode;", "getNode", "(Ljava/lang/Object;)Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateItemModifierNode;", "initializeNode", "", "item", "mainAxisOffset", "onMeasured", "consumedScroll", "layoutWidth", "layoutHeight", "positionedItems", "itemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "spanLayoutProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "isVertical", "reset", "startAnimationsIfNeeded", "forEachNode", "block", "Lkotlin/Function1;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyGridItemPlacementAnimator {
    private int firstVisibleIndex;
    private final Map<Object, ItemInfo> keyToItemInfoMap = new LinkedHashMap();
    private LazyLayoutKeyIndexMap keyIndexMap = LazyLayoutKeyIndexMap.Empty;
    private final LinkedHashSet<Object> movingAwayKeys = new LinkedHashSet<>();
    private final List<LazyGridPositionedItem> movingInFromStartBound = new ArrayList();
    private final List<LazyGridPositionedItem> movingInFromEndBound = new ArrayList();
    private final List<LazyGridMeasuredItem> movingAwayToStartBound = new ArrayList();
    private final List<LazyGridMeasuredItem> movingAwayToEndBound = new ArrayList();

    public final void reset() {
        this.keyToItemInfoMap.clear();
        this.keyIndexMap = LazyLayoutKeyIndexMap.Empty;
        this.firstVisibleIndex = -1;
    }

    private final void initializeNode(LazyGridPositionedItem lazyGridPositionedItem, int i) {
        long m5477copyiSbpLlY$default;
        long mo681getOffsetnOccac = lazyGridPositionedItem.mo681getOffsetnOccac();
        if (lazyGridPositionedItem.isVertical()) {
            m5477copyiSbpLlY$default = IntOffset.m5477copyiSbpLlY$default(mo681getOffsetnOccac, 0, i, 1, null);
        } else {
            m5477copyiSbpLlY$default = IntOffset.m5477copyiSbpLlY$default(mo681getOffsetnOccac, i, 0, 2, null);
        }
        int placeablesCount = lazyGridPositionedItem.getPlaceablesCount();
        for (int i2 = 0; i2 < placeablesCount; i2++) {
            LazyLayoutAnimateItemModifierNode node = getNode(lazyGridPositionedItem.getParentData(i2));
            if (node != null) {
                long mo681getOffsetnOccac2 = lazyGridPositionedItem.mo681getOffsetnOccac();
                long IntOffset = IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(mo681getOffsetnOccac2) - IntOffset.m5481getXimpl(mo681getOffsetnOccac), IntOffset.m5482getYimpl(mo681getOffsetnOccac2) - IntOffset.m5482getYimpl(mo681getOffsetnOccac));
                node.m696setRawOffsetgyyYBs(IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(m5477copyiSbpLlY$default) + IntOffset.m5481getXimpl(IntOffset), IntOffset.m5482getYimpl(m5477copyiSbpLlY$default) + IntOffset.m5482getYimpl(IntOffset)));
            }
        }
    }

    private final LazyLayoutAnimateItemModifierNode getNode(Object obj) {
        if (obj instanceof LazyLayoutAnimateItemModifierNode) {
            return (LazyLayoutAnimateItemModifierNode) obj;
        }
        return null;
    }

    private final void forEachNode(LazyGridPositionedItem lazyGridPositionedItem, Function1<? super LazyLayoutAnimateItemModifierNode, Unit> function1) {
        int placeablesCount = lazyGridPositionedItem.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            LazyLayoutAnimateItemModifierNode node = getNode(lazyGridPositionedItem.getParentData(i));
            if (node != null) {
                function1.invoke(node);
            }
        }
    }

    public final void onMeasured(int i, int i2, int i3, List<LazyGridPositionedItem> list, LazyGridMeasuredItemProvider itemProvider, LazyGridSpanLayoutProvider spanLayoutProvider, boolean z) {
        boolean z2;
        long IntOffset;
        long m5316fixedHeightOenEA2s;
        int i4;
        int i5;
        int i6;
        List<LazyGridPositionedItem> positionedItems = list;
        Intrinsics.checkNotNullParameter(positionedItems, "positionedItems");
        Intrinsics.checkNotNullParameter(itemProvider, "itemProvider");
        Intrinsics.checkNotNullParameter(spanLayoutProvider, "spanLayoutProvider");
        int size = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                z2 = false;
                break;
            } else if (getHasAnimations(positionedItems.get(i7))) {
                z2 = true;
                break;
            } else {
                i7++;
            }
        }
        if (!z2 && this.keyToItemInfoMap.isEmpty()) {
            reset();
            return;
        }
        int i8 = this.firstVisibleIndex;
        LazyGridPositionedItem lazyGridPositionedItem = (LazyGridPositionedItem) CollectionsKt.firstOrNull((List<? extends Object>) list);
        this.firstVisibleIndex = lazyGridPositionedItem != null ? lazyGridPositionedItem.getIndex() : 0;
        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap = this.keyIndexMap;
        this.keyIndexMap = itemProvider.getKeyIndexMap();
        int i9 = z ? i3 : i2;
        if (z) {
            IntOffset = IntOffsetKt.IntOffset(0, i);
        } else {
            IntOffset = IntOffsetKt.IntOffset(i, 0);
        }
        this.movingAwayKeys.addAll(this.keyToItemInfoMap.keySet());
        int size2 = list.size();
        int i10 = 0;
        while (i10 < size2) {
            LazyGridPositionedItem lazyGridPositionedItem2 = positionedItems.get(i10);
            this.movingAwayKeys.remove(lazyGridPositionedItem2.getKey());
            if (getHasAnimations(lazyGridPositionedItem2)) {
                ItemInfo itemInfo = this.keyToItemInfoMap.get(lazyGridPositionedItem2.getKey());
                if (itemInfo == null) {
                    this.keyToItemInfoMap.put(lazyGridPositionedItem2.getKey(), new ItemInfo(lazyGridPositionedItem2.getCrossAxisSize(), lazyGridPositionedItem2.getCrossAxisOffset()));
                    int index = lazyLayoutKeyIndexMap.getIndex(lazyGridPositionedItem2.getKey());
                    if (index == -1 || lazyGridPositionedItem2.getIndex() == index) {
                        long mo681getOffsetnOccac = lazyGridPositionedItem2.mo681getOffsetnOccac();
                        initializeNode(lazyGridPositionedItem2, lazyGridPositionedItem2.isVertical() ? IntOffset.m5482getYimpl(mo681getOffsetnOccac) : IntOffset.m5481getXimpl(mo681getOffsetnOccac));
                    } else if (index < i8) {
                        this.movingInFromStartBound.add(lazyGridPositionedItem2);
                    } else {
                        this.movingInFromEndBound.add(lazyGridPositionedItem2);
                    }
                    i4 = size2;
                    i5 = i8;
                } else {
                    int placeablesCount = lazyGridPositionedItem2.getPlaceablesCount();
                    int i11 = 0;
                    while (i11 < placeablesCount) {
                        LazyLayoutAnimateItemModifierNode node = getNode(lazyGridPositionedItem2.getParentData(i11));
                        int i12 = size2;
                        if (node != null) {
                            i6 = i8;
                            if (!IntOffset.m5480equalsimpl0(node.m695getRawOffsetnOccac(), LazyLayoutAnimateItemModifierNode.Companion.m697getNotInitializednOccac())) {
                                long m695getRawOffsetnOccac = node.m695getRawOffsetnOccac();
                                node.m696setRawOffsetgyyYBs(IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(m695getRawOffsetnOccac) + IntOffset.m5481getXimpl(IntOffset), IntOffset.m5482getYimpl(m695getRawOffsetnOccac) + IntOffset.m5482getYimpl(IntOffset)));
                            }
                        } else {
                            i6 = i8;
                        }
                        i11++;
                        size2 = i12;
                        i8 = i6;
                    }
                    i4 = size2;
                    i5 = i8;
                    itemInfo.setCrossAxisSize(lazyGridPositionedItem2.getCrossAxisSize());
                    itemInfo.setCrossAxisOffset(lazyGridPositionedItem2.getCrossAxisOffset());
                    startAnimationsIfNeeded(lazyGridPositionedItem2);
                }
            } else {
                i4 = size2;
                i5 = i8;
                this.keyToItemInfoMap.remove(lazyGridPositionedItem2.getKey());
            }
            i10++;
            positionedItems = list;
            size2 = i4;
            i8 = i5;
        }
        List<LazyGridPositionedItem> list2 = this.movingInFromStartBound;
        if (list2.size() > 1) {
            CollectionsKt.sortWith(list2, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(LazyLayoutKeyIndexMap.this.getIndex(((LazyGridPositionedItem) t2).getKey())), Integer.valueOf(LazyLayoutKeyIndexMap.this.getIndex(((LazyGridPositionedItem) t).getKey())));
                }
            });
        }
        List<LazyGridPositionedItem> list3 = this.movingInFromStartBound;
        int size3 = list3.size();
        int i13 = -1;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < size3; i16++) {
            LazyGridPositionedItem lazyGridPositionedItem3 = list3.get(i16);
            int row = z ? lazyGridPositionedItem3.getRow() : lazyGridPositionedItem3.getColumn();
            if (row != -1 && row == i13) {
                i15 = Math.max(i15, lazyGridPositionedItem3.getMainAxisSize());
            } else {
                i14 += i15;
                i15 = lazyGridPositionedItem3.getMainAxisSize();
                i13 = row;
            }
            initializeNode(lazyGridPositionedItem3, (0 - i14) - lazyGridPositionedItem3.getMainAxisSize());
            startAnimationsIfNeeded(lazyGridPositionedItem3);
        }
        List<LazyGridPositionedItem> list4 = this.movingInFromEndBound;
        if (list4.size() > 1) {
            CollectionsKt.sortWith(list4, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(LazyLayoutKeyIndexMap.this.getIndex(((LazyGridPositionedItem) t).getKey())), Integer.valueOf(LazyLayoutKeyIndexMap.this.getIndex(((LazyGridPositionedItem) t2).getKey())));
                }
            });
        }
        List<LazyGridPositionedItem> list5 = this.movingInFromEndBound;
        int size4 = list5.size();
        int i17 = 0;
        int i18 = 0;
        int i19 = -1;
        for (int i20 = 0; i20 < size4; i20++) {
            LazyGridPositionedItem lazyGridPositionedItem4 = list5.get(i20);
            int row2 = z ? lazyGridPositionedItem4.getRow() : lazyGridPositionedItem4.getColumn();
            if (row2 != -1 && row2 == i19) {
                i18 = Math.max(i18, lazyGridPositionedItem4.getMainAxisSize());
            } else {
                i17 += i18;
                i18 = lazyGridPositionedItem4.getMainAxisSize();
                i19 = row2;
            }
            initializeNode(lazyGridPositionedItem4, i9 + i17);
            startAnimationsIfNeeded(lazyGridPositionedItem4);
        }
        for (Object obj : this.movingAwayKeys) {
            ItemInfo itemInfo2 = (ItemInfo) MapsKt.getValue(this.keyToItemInfoMap, obj);
            int index2 = this.keyIndexMap.getIndex(obj);
            if (index2 == -1) {
                this.keyToItemInfoMap.remove(obj);
            } else {
                if (z) {
                    m5316fixedHeightOenEA2s = Constraints.Companion.m5317fixedWidthOenEA2s(itemInfo2.getCrossAxisSize());
                } else {
                    m5316fixedHeightOenEA2s = Constraints.Companion.m5316fixedHeightOenEA2s(itemInfo2.getCrossAxisSize());
                }
                LazyGridMeasuredItem m685getAndMeasure3p2s80s$default = LazyGridMeasuredItemProvider.m685getAndMeasure3p2s80s$default(itemProvider, index2, 0, m5316fixedHeightOenEA2s, 2, null);
                int placeablesCount2 = m685getAndMeasure3p2s80s$default.getPlaceablesCount();
                boolean z3 = false;
                for (int i21 = 0; i21 < placeablesCount2; i21++) {
                    LazyLayoutAnimateItemModifierNode node2 = getNode(m685getAndMeasure3p2s80s$default.getParentData(i21));
                    if (node2 != null && node2.isAnimationInProgress()) {
                        z3 = true;
                    }
                }
                if (!z3 && index2 == lazyLayoutKeyIndexMap.getIndex(obj)) {
                    this.keyToItemInfoMap.remove(obj);
                } else if (index2 < this.firstVisibleIndex) {
                    this.movingAwayToStartBound.add(m685getAndMeasure3p2s80s$default);
                } else {
                    this.movingAwayToEndBound.add(m685getAndMeasure3p2s80s$default);
                }
            }
        }
        List<LazyGridMeasuredItem> list6 = this.movingAwayToStartBound;
        if (list6.size() > 1) {
            CollectionsKt.sortWith(list6, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$2
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2;
                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap3;
                    lazyLayoutKeyIndexMap2 = LazyGridItemPlacementAnimator.this.keyIndexMap;
                    lazyLayoutKeyIndexMap3 = LazyGridItemPlacementAnimator.this.keyIndexMap;
                    return ComparisonsKt.compareValues(Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((LazyGridMeasuredItem) t2).getKey())), Integer.valueOf(lazyLayoutKeyIndexMap3.getIndex(((LazyGridMeasuredItem) t).getKey())));
                }
            });
        }
        List<LazyGridMeasuredItem> list7 = this.movingAwayToStartBound;
        int size5 = list7.size();
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        for (int i25 = 0; i25 < size5; i25++) {
            LazyGridMeasuredItem lazyGridMeasuredItem = list7.get(i25);
            int lineIndexOfItem = spanLayoutProvider.getLineIndexOfItem(lazyGridMeasuredItem.getIndex());
            if (lineIndexOfItem != -1 && lineIndexOfItem == i22) {
                i24 = Math.max(i24, lazyGridMeasuredItem.getMainAxisSize());
            } else {
                i23 += i24;
                i24 = lazyGridMeasuredItem.getMainAxisSize();
                i22 = lineIndexOfItem;
            }
            LazyGridPositionedItem position = lazyGridMeasuredItem.position((0 - i23) - lazyGridMeasuredItem.getMainAxisSize(), ((ItemInfo) MapsKt.getValue(this.keyToItemInfoMap, lazyGridMeasuredItem.getKey())).getCrossAxisOffset(), i2, i3, -1, -1);
            list.add(position);
            startAnimationsIfNeeded(position);
        }
        List<LazyGridMeasuredItem> list8 = this.movingAwayToEndBound;
        if (list8.size() > 1) {
            CollectionsKt.sortWith(list8, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$2
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2;
                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap3;
                    lazyLayoutKeyIndexMap2 = LazyGridItemPlacementAnimator.this.keyIndexMap;
                    lazyLayoutKeyIndexMap3 = LazyGridItemPlacementAnimator.this.keyIndexMap;
                    return ComparisonsKt.compareValues(Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((LazyGridMeasuredItem) t).getKey())), Integer.valueOf(lazyLayoutKeyIndexMap3.getIndex(((LazyGridMeasuredItem) t2).getKey())));
                }
            });
        }
        List<LazyGridMeasuredItem> list9 = this.movingAwayToEndBound;
        int size6 = list9.size();
        int i26 = -1;
        int i27 = 0;
        int i28 = 0;
        for (int i29 = 0; i29 < size6; i29++) {
            LazyGridMeasuredItem lazyGridMeasuredItem2 = list9.get(i29);
            int lineIndexOfItem2 = spanLayoutProvider.getLineIndexOfItem(lazyGridMeasuredItem2.getIndex());
            if (lineIndexOfItem2 != -1 && lineIndexOfItem2 == i26) {
                i27 = Math.max(i27, lazyGridMeasuredItem2.getMainAxisSize());
            } else {
                i28 += i27;
                i27 = lazyGridMeasuredItem2.getMainAxisSize();
                i26 = lineIndexOfItem2;
            }
            LazyGridPositionedItem position2 = lazyGridMeasuredItem2.position(i9 + i28, ((ItemInfo) MapsKt.getValue(this.keyToItemInfoMap, lazyGridMeasuredItem2.getKey())).getCrossAxisOffset(), i2, i3, -1, -1);
            list.add(position2);
            startAnimationsIfNeeded(position2);
        }
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.clear();
    }

    private final void startAnimationsIfNeeded(LazyGridPositionedItem lazyGridPositionedItem) {
        int placeablesCount = lazyGridPositionedItem.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            LazyLayoutAnimateItemModifierNode node = getNode(lazyGridPositionedItem.getParentData(i));
            if (node != null) {
                long mo681getOffsetnOccac = lazyGridPositionedItem.mo681getOffsetnOccac();
                long m695getRawOffsetnOccac = node.m695getRawOffsetnOccac();
                if (!IntOffset.m5480equalsimpl0(m695getRawOffsetnOccac, LazyLayoutAnimateItemModifierNode.Companion.m697getNotInitializednOccac()) && !IntOffset.m5480equalsimpl0(m695getRawOffsetnOccac, mo681getOffsetnOccac)) {
                    node.m693animatePlacementDeltagyyYBs(IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(mo681getOffsetnOccac) - IntOffset.m5481getXimpl(m695getRawOffsetnOccac), IntOffset.m5482getYimpl(mo681getOffsetnOccac) - IntOffset.m5482getYimpl(m695getRawOffsetnOccac)));
                }
                node.m696setRawOffsetgyyYBs(mo681getOffsetnOccac);
            }
        }
    }

    private final boolean getHasAnimations(LazyGridPositionedItem lazyGridPositionedItem) {
        int placeablesCount = lazyGridPositionedItem.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            if (getNode(lazyGridPositionedItem.getParentData(i)) != null) {
                return true;
            }
        }
        return false;
    }
}
