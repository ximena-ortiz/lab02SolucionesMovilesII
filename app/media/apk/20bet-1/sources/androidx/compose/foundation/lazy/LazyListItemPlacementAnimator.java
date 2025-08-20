package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemModifierNode;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LazyListItemPlacementAnimator.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J<\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0014J\u0006\u0010'\u001a\u00020\u001cJ\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011H\u0002JE\u0010)\u001a\u00020\u001c*\u00020\u001126\u0010*\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u001c0+H\u0082\bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00010\nj\b\u0012\u0004\u0012\u00020\u0001`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\u00020\u0014*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006/"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListItemPlacementAnimator;", "", "()V", "activeKeys", "", "firstVisibleIndex", "", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "movingAwayKeys", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "movingAwayToEndBound", "", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "movingAwayToStartBound", "movingInFromEndBound", "Landroidx/compose/foundation/lazy/LazyListPositionedItem;", "movingInFromStartBound", "hasAnimations", "", "getHasAnimations", "(Landroidx/compose/foundation/lazy/LazyListPositionedItem;)Z", "node", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateItemModifierNode;", "getNode", "(Ljava/lang/Object;)Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateItemModifierNode;", "initializeNode", "", "item", "mainAxisOffset", "onMeasured", "consumedScroll", "layoutWidth", "layoutHeight", "positionedItems", "itemProvider", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "isVertical", "reset", "startAnimationsIfNeeded", "forEachNode", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "placeableIndex", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyListItemPlacementAnimator {
    private int firstVisibleIndex;
    private final Set<Object> activeKeys = new LinkedHashSet();
    private LazyLayoutKeyIndexMap keyIndexMap = LazyLayoutKeyIndexMap.Empty;
    private final LinkedHashSet<Object> movingAwayKeys = new LinkedHashSet<>();
    private final List<LazyListPositionedItem> movingInFromStartBound = new ArrayList();
    private final List<LazyListPositionedItem> movingInFromEndBound = new ArrayList();
    private final List<LazyListMeasuredItem> movingAwayToStartBound = new ArrayList();
    private final List<LazyListMeasuredItem> movingAwayToEndBound = new ArrayList();

    public final void reset() {
        this.activeKeys.clear();
        this.keyIndexMap = LazyLayoutKeyIndexMap.Empty;
        this.firstVisibleIndex = -1;
    }

    private final void initializeNode(LazyListPositionedItem lazyListPositionedItem, int i) {
        long m5477copyiSbpLlY$default;
        long m660getOffsetBjo55l4 = lazyListPositionedItem.m660getOffsetBjo55l4(0);
        if (lazyListPositionedItem.isVertical()) {
            m5477copyiSbpLlY$default = IntOffset.m5477copyiSbpLlY$default(m660getOffsetBjo55l4, 0, i, 1, null);
        } else {
            m5477copyiSbpLlY$default = IntOffset.m5477copyiSbpLlY$default(m660getOffsetBjo55l4, i, 0, 2, null);
        }
        int placeablesCount = lazyListPositionedItem.getPlaceablesCount();
        for (int i2 = 0; i2 < placeablesCount; i2++) {
            LazyLayoutAnimateItemModifierNode node = getNode(lazyListPositionedItem.getParentData(i2));
            if (node != null) {
                long m660getOffsetBjo55l42 = lazyListPositionedItem.m660getOffsetBjo55l4(i2);
                long IntOffset = IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(m660getOffsetBjo55l42) - IntOffset.m5481getXimpl(m660getOffsetBjo55l4), IntOffset.m5482getYimpl(m660getOffsetBjo55l42) - IntOffset.m5482getYimpl(m660getOffsetBjo55l4));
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

    private final void forEachNode(LazyListPositionedItem lazyListPositionedItem, Function2<? super Integer, ? super LazyLayoutAnimateItemModifierNode, Unit> function2) {
        int placeablesCount = lazyListPositionedItem.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            LazyLayoutAnimateItemModifierNode node = getNode(lazyListPositionedItem.getParentData(i));
            if (node != null) {
                function2.invoke(Integer.valueOf(i), node);
            }
        }
    }

    public final void onMeasured(int i, int i2, int i3, List<LazyListPositionedItem> list, LazyListMeasuredItemProvider itemProvider, boolean z) {
        boolean z2;
        long IntOffset;
        int i4;
        List<LazyListPositionedItem> positionedItems = list;
        Intrinsics.checkNotNullParameter(positionedItems, "positionedItems");
        Intrinsics.checkNotNullParameter(itemProvider, "itemProvider");
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                z2 = false;
                break;
            } else if (getHasAnimations(positionedItems.get(i5))) {
                z2 = true;
                break;
            } else {
                i5++;
            }
        }
        if (!z2 && this.activeKeys.isEmpty()) {
            reset();
            return;
        }
        int i6 = this.firstVisibleIndex;
        LazyListPositionedItem lazyListPositionedItem = (LazyListPositionedItem) CollectionsKt.firstOrNull((List<? extends Object>) list);
        this.firstVisibleIndex = lazyListPositionedItem != null ? lazyListPositionedItem.getIndex() : 0;
        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap = this.keyIndexMap;
        this.keyIndexMap = itemProvider.getKeyIndexMap();
        int i7 = z ? i3 : i2;
        if (z) {
            IntOffset = IntOffsetKt.IntOffset(0, i);
        } else {
            IntOffset = IntOffsetKt.IntOffset(i, 0);
        }
        this.movingAwayKeys.addAll(this.activeKeys);
        int size2 = list.size();
        int i8 = 0;
        while (i8 < size2) {
            LazyListPositionedItem lazyListPositionedItem2 = positionedItems.get(i8);
            this.movingAwayKeys.remove(lazyListPositionedItem2.getKey());
            if (getHasAnimations(lazyListPositionedItem2)) {
                if (!this.activeKeys.contains(lazyListPositionedItem2.getKey())) {
                    this.activeKeys.add(lazyListPositionedItem2.getKey());
                    int index = lazyLayoutKeyIndexMap.getIndex(lazyListPositionedItem2.getKey());
                    if (index == -1 || lazyListPositionedItem2.getIndex() == index) {
                        long m660getOffsetBjo55l4 = lazyListPositionedItem2.m660getOffsetBjo55l4(0);
                        initializeNode(lazyListPositionedItem2, lazyListPositionedItem2.isVertical() ? IntOffset.m5482getYimpl(m660getOffsetBjo55l4) : IntOffset.m5481getXimpl(m660getOffsetBjo55l4));
                    } else if (index < i6) {
                        this.movingInFromStartBound.add(lazyListPositionedItem2);
                    } else {
                        this.movingInFromEndBound.add(lazyListPositionedItem2);
                    }
                    i4 = size2;
                } else {
                    int placeablesCount = lazyListPositionedItem2.getPlaceablesCount();
                    int i9 = 0;
                    while (i9 < placeablesCount) {
                        LazyLayoutAnimateItemModifierNode node = getNode(lazyListPositionedItem2.getParentData(i9));
                        int i10 = size2;
                        if (node != null && !IntOffset.m5480equalsimpl0(node.m695getRawOffsetnOccac(), LazyLayoutAnimateItemModifierNode.Companion.m697getNotInitializednOccac())) {
                            long m695getRawOffsetnOccac = node.m695getRawOffsetnOccac();
                            node.m696setRawOffsetgyyYBs(IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(m695getRawOffsetnOccac) + IntOffset.m5481getXimpl(IntOffset), IntOffset.m5482getYimpl(m695getRawOffsetnOccac) + IntOffset.m5482getYimpl(IntOffset)));
                        }
                        i9++;
                        size2 = i10;
                    }
                    i4 = size2;
                    startAnimationsIfNeeded(lazyListPositionedItem2);
                }
            } else {
                i4 = size2;
                this.activeKeys.remove(lazyListPositionedItem2.getKey());
            }
            i8++;
            size2 = i4;
            positionedItems = list;
        }
        List<LazyListPositionedItem> list2 = this.movingInFromStartBound;
        if (list2.size() > 1) {
            CollectionsKt.sortWith(list2, new Comparator() { // from class: androidx.compose.foundation.lazy.LazyListItemPlacementAnimator$onMeasured$$inlined$sortByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(LazyLayoutKeyIndexMap.this.getIndex(((LazyListPositionedItem) t2).getKey())), Integer.valueOf(LazyLayoutKeyIndexMap.this.getIndex(((LazyListPositionedItem) t).getKey())));
                }
            });
        }
        List<LazyListPositionedItem> list3 = this.movingInFromStartBound;
        int size3 = list3.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size3; i12++) {
            LazyListPositionedItem lazyListPositionedItem3 = list3.get(i12);
            i11 += lazyListPositionedItem3.getSize();
            initializeNode(lazyListPositionedItem3, 0 - i11);
            startAnimationsIfNeeded(lazyListPositionedItem3);
        }
        List<LazyListPositionedItem> list4 = this.movingInFromEndBound;
        if (list4.size() > 1) {
            CollectionsKt.sortWith(list4, new Comparator() { // from class: androidx.compose.foundation.lazy.LazyListItemPlacementAnimator$onMeasured$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(LazyLayoutKeyIndexMap.this.getIndex(((LazyListPositionedItem) t).getKey())), Integer.valueOf(LazyLayoutKeyIndexMap.this.getIndex(((LazyListPositionedItem) t2).getKey())));
                }
            });
        }
        List<LazyListPositionedItem> list5 = this.movingInFromEndBound;
        int size4 = list5.size();
        int i13 = 0;
        for (int i14 = 0; i14 < size4; i14++) {
            LazyListPositionedItem lazyListPositionedItem4 = list5.get(i14);
            int i15 = i7 + i13;
            i13 += lazyListPositionedItem4.getSize();
            initializeNode(lazyListPositionedItem4, i15);
            startAnimationsIfNeeded(lazyListPositionedItem4);
        }
        for (Object obj : this.movingAwayKeys) {
            int index2 = this.keyIndexMap.getIndex(obj);
            if (index2 == -1) {
                this.activeKeys.remove(obj);
            } else {
                LazyListMeasuredItem andMeasure = itemProvider.getAndMeasure(index2);
                int placeablesCount2 = andMeasure.getPlaceablesCount();
                boolean z3 = false;
                for (int i16 = 0; i16 < placeablesCount2; i16++) {
                    LazyLayoutAnimateItemModifierNode node2 = getNode(andMeasure.getParentData(i16));
                    if (node2 != null && node2.isAnimationInProgress()) {
                        z3 = true;
                    }
                }
                if (!z3 && index2 == lazyLayoutKeyIndexMap.getIndex(obj)) {
                    this.activeKeys.remove(obj);
                } else if (index2 < this.firstVisibleIndex) {
                    this.movingAwayToStartBound.add(andMeasure);
                } else {
                    this.movingAwayToEndBound.add(andMeasure);
                }
            }
        }
        List<LazyListMeasuredItem> list6 = this.movingAwayToStartBound;
        if (list6.size() > 1) {
            CollectionsKt.sortWith(list6, new Comparator() { // from class: androidx.compose.foundation.lazy.LazyListItemPlacementAnimator$onMeasured$$inlined$sortByDescending$2
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2;
                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap3;
                    lazyLayoutKeyIndexMap2 = LazyListItemPlacementAnimator.this.keyIndexMap;
                    lazyLayoutKeyIndexMap3 = LazyListItemPlacementAnimator.this.keyIndexMap;
                    return ComparisonsKt.compareValues(Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((LazyListMeasuredItem) t2).getKey())), Integer.valueOf(lazyLayoutKeyIndexMap3.getIndex(((LazyListMeasuredItem) t).getKey())));
                }
            });
        }
        List<LazyListMeasuredItem> list7 = this.movingAwayToStartBound;
        int size5 = list7.size();
        int i17 = 0;
        for (int i18 = 0; i18 < size5; i18++) {
            LazyListMeasuredItem lazyListMeasuredItem = list7.get(i18);
            i17 += lazyListMeasuredItem.getSize();
            LazyListPositionedItem position = lazyListMeasuredItem.position(0 - i17, i2, i3);
            list.add(position);
            startAnimationsIfNeeded(position);
        }
        List<LazyListMeasuredItem> list8 = this.movingAwayToEndBound;
        if (list8.size() > 1) {
            CollectionsKt.sortWith(list8, new Comparator() { // from class: androidx.compose.foundation.lazy.LazyListItemPlacementAnimator$onMeasured$$inlined$sortBy$2
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2;
                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap3;
                    lazyLayoutKeyIndexMap2 = LazyListItemPlacementAnimator.this.keyIndexMap;
                    lazyLayoutKeyIndexMap3 = LazyListItemPlacementAnimator.this.keyIndexMap;
                    return ComparisonsKt.compareValues(Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((LazyListMeasuredItem) t).getKey())), Integer.valueOf(lazyLayoutKeyIndexMap3.getIndex(((LazyListMeasuredItem) t2).getKey())));
                }
            });
        }
        List<LazyListMeasuredItem> list9 = this.movingAwayToEndBound;
        int size6 = list9.size();
        int i19 = 0;
        for (int i20 = 0; i20 < size6; i20++) {
            LazyListMeasuredItem lazyListMeasuredItem2 = list9.get(i20);
            int i21 = i7 + i19;
            i19 += lazyListMeasuredItem2.getSize();
            LazyListPositionedItem position2 = lazyListMeasuredItem2.position(i21, i2, i3);
            list.add(position2);
            startAnimationsIfNeeded(position2);
        }
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.clear();
    }

    private final void startAnimationsIfNeeded(LazyListPositionedItem lazyListPositionedItem) {
        int placeablesCount = lazyListPositionedItem.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            LazyLayoutAnimateItemModifierNode node = getNode(lazyListPositionedItem.getParentData(i));
            if (node != null) {
                long m660getOffsetBjo55l4 = lazyListPositionedItem.m660getOffsetBjo55l4(i);
                long m695getRawOffsetnOccac = node.m695getRawOffsetnOccac();
                if (!IntOffset.m5480equalsimpl0(m695getRawOffsetnOccac, LazyLayoutAnimateItemModifierNode.Companion.m697getNotInitializednOccac()) && !IntOffset.m5480equalsimpl0(m695getRawOffsetnOccac, m660getOffsetBjo55l4)) {
                    node.m693animatePlacementDeltagyyYBs(IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(m660getOffsetBjo55l4) - IntOffset.m5481getXimpl(m695getRawOffsetnOccac), IntOffset.m5482getYimpl(m660getOffsetBjo55l4) - IntOffset.m5482getYimpl(m695getRawOffsetnOccac)));
                }
                node.m696setRawOffsetgyyYBs(m660getOffsetBjo55l4);
            }
        }
    }

    private final boolean getHasAnimations(LazyListPositionedItem lazyListPositionedItem) {
        int placeablesCount = lazyListPositionedItem.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            if (getNode(lazyListPositionedItem.getParentData(i)) != null) {
                return true;
            }
        }
        return false;
    }
}
