package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPositionInLayoutKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.protocol.Device;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
/* compiled from: PagerMeasure.kt */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aH\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u000bH\u0002\u001a@\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u000bH\u0002\u001a\u0017\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0082\b\u001a\u008c\u0001\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002\u001a}\u0010\n\u001a\u00020\u0004*\u00020\u00162\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020 2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u0002042\u0006\u0010!\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b5\u00106\u001aä\u0001\u00107\u001a\u000208*\u00020\u00162\u0006\u00109\u001a\u00020\u00062\u0006\u0010)\u001a\u00020*2\u0006\u0010:\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020 2\b\u0010/\u001a\u0004\u0018\u0001002\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010!\u001a\u00020\u00012\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032/\u0010@\u001a+\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\u0002\bC\u0012\u0004\u0012\u00020D0AH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bE\u0010F\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006G"}, d2 = {"DEBUG", "", "createPagesAfterList", "", "Landroidx/compose/foundation/pager/MeasuredPage;", "currentLastPage", "", "pagesCount", "beyondBoundsPageCount", "pinnedPages", "getAndMeasure", "Lkotlin/Function1;", "createPagesBeforeList", "currentFirstPage", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "calculatePagesOffsets", "", "Landroidx/compose/foundation/pager/PositionedPage;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "pages", "extraPagesBefore", "extraPagesAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "pagesScrollOffset", Device.JsonKeys.ORIENTATION, "Landroidx/compose/foundation/gestures/Orientation;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "spaceBetweenPages", "pageAvailableSize", FirebaseAnalytics.Param.INDEX, "childConstraints", "Landroidx/compose/ui/unit/Constraints;", "pagerItemProvider", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "visualPageOffset", "Landroidx/compose/ui/unit/IntOffset;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "afterContentPadding", "beforeContentPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getAndMeasure-aaYU--A", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;IJLandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;JLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;IILandroidx/compose/ui/unit/LayoutDirection;ZI)Landroidx/compose/foundation/pager/MeasuredPage;", "measurePager", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "pageCount", "mainAxisAvailableSize", "firstVisiblePage", "firstVisiblePageOffset", "scrollToBeConsumed", "", "constraints", TtmlNode.TAG_LAYOUT, "Lkotlin/Function3;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measurePager-ntgEbfI", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;ILandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;IIIIIIFJLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/Alignment$Horizontal;ZJIILjava/util/List;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/pager/PagerMeasureResult;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PagerMeasureKt {
    private static final boolean DEBUG = false;

    private static final int calculatePagesOffsets$reverseAware(int i, boolean z, int i2) {
        return !z ? i : (i2 - i) - 1;
    }

    private static final void debugLog(Function0<String> function0) {
    }

    /* renamed from: measurePager-ntgEbfI  reason: not valid java name */
    public static final PagerMeasureResult m773measurePagerntgEbfI(final LazyLayoutMeasureScope measurePager, int i, final PagerLazyLayoutItemProvider pagerItemProvider, int i2, final int i3, final int i4, int i5, int i6, int i7, float f, long j, final Orientation orientation, final Alignment.Vertical vertical, final Alignment.Horizontal horizontal, final boolean z, final long j2, final int i8, int i9, List<Integer> pinnedPages, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> layout) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        ArrayList arrayList;
        int i15;
        int i16;
        ArrayList arrayList2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        MeasuredPage measuredPage;
        int i24;
        int i25;
        long j3;
        ArrayList arrayList3;
        boolean z2;
        PositionedPage positionedPage;
        int i26;
        int i27;
        ArrayList arrayList4;
        Intrinsics.checkNotNullParameter(measurePager, "$this$measurePager");
        Intrinsics.checkNotNullParameter(pagerItemProvider, "pagerItemProvider");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(pinnedPages, "pinnedPages");
        Intrinsics.checkNotNullParameter(layout, "layout");
        int i28 = 0;
        if (i3 >= 0) {
            if (!(i4 >= 0)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            int coerceAtLeast = RangesKt.coerceAtLeast(i8 + i5, 0);
            if (i <= 0) {
                return new PagerMeasureResult(CollectionsKt.emptyList(), 0, i8, i5, i4, orientation, -i3, i2 + i4, false, 0.0f, null, null, 0, false, layout.invoke(Integer.valueOf(Constraints.m5309getMinWidthimpl(j)), Integer.valueOf(Constraints.m5308getMinHeightimpl(j)), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$2
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2(Placeable.PlacementScope invoke) {
                        Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                        invoke2(placementScope);
                        return Unit.INSTANCE;
                    }
                }));
            }
            final long Constraints$default = ConstraintsKt.Constraints$default(0, orientation == Orientation.Vertical ? Constraints.m5307getMaxWidthimpl(j) : i8, 0, orientation != Orientation.Vertical ? Constraints.m5306getMaxHeightimpl(j) : i8, 5, null);
            int i29 = i6;
            if (i29 >= i) {
                i29 = i - 1;
                i10 = 0;
            } else {
                i10 = i7;
            }
            int roundToInt = MathKt.roundToInt(f);
            int i30 = i10 - roundToInt;
            if (i29 == 0 && i30 < 0) {
                roundToInt += i30;
                i30 = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i31 = -i3;
            int i32 = i31 + (i5 < 0 ? i5 : 0);
            int i33 = i30 + i32;
            int i34 = 0;
            while (i33 < 0 && i29 > 0) {
                int i35 = i29 - 1;
                int i36 = coerceAtLeast;
                int i37 = i34;
                int i38 = i28;
                MeasuredPage m772getAndMeasureaaYUA = m772getAndMeasureaaYUA(measurePager, i35, Constraints$default, pagerItemProvider, j2, orientation, horizontal, vertical, i4, i3, measurePager.getLayoutDirection(), z, i8);
                arrayList5.add(i38, m772getAndMeasureaaYUA);
                i33 += i36;
                coerceAtLeast = i36;
                i28 = i38;
                i32 = i32;
                i34 = Math.max(i37, m772getAndMeasureaaYUA.getCrossAxisSize());
                i29 = i35;
            }
            int i39 = coerceAtLeast;
            int i40 = i32;
            ArrayList arrayList6 = arrayList5;
            int i41 = i34;
            int i42 = i28;
            int i43 = i40;
            if (i33 < i43) {
                roundToInt += i33;
                i33 = i43;
            }
            int i44 = i33 - i43;
            int i45 = i2;
            int i46 = i45 + i4;
            int coerceAtLeast2 = RangesKt.coerceAtLeast(i46, i42);
            int size = arrayList6.size();
            int i47 = i29;
            int i48 = -i44;
            for (int i49 = i42; i49 < size; i49++) {
                MeasuredPage measuredPage2 = (MeasuredPage) arrayList6.get(i49);
                i47++;
                i48 += i39;
            }
            int i50 = i29;
            int i51 = i44;
            int i52 = i48;
            int i53 = i47;
            int i54 = i;
            int i55 = i41;
            while (true) {
                if (i53 >= i54) {
                    i11 = i55;
                    i12 = i53;
                    i13 = i52;
                    i14 = i46;
                    arrayList = arrayList6;
                    i15 = i39;
                    i16 = i2;
                    break;
                } else if (i52 >= coerceAtLeast2 && i52 > 0 && !arrayList6.isEmpty()) {
                    i11 = i55;
                    i12 = i53;
                    i13 = i52;
                    i14 = i46;
                    i16 = i45;
                    arrayList = arrayList6;
                    i15 = i39;
                    break;
                } else {
                    int i56 = i55;
                    int i57 = i53;
                    int i58 = coerceAtLeast2;
                    int i59 = i46;
                    int i60 = i43;
                    int i61 = i39;
                    ArrayList arrayList7 = arrayList6;
                    MeasuredPage m772getAndMeasureaaYUA2 = m772getAndMeasureaaYUA(measurePager, i53, Constraints$default, pagerItemProvider, j2, orientation, horizontal, vertical, i4, i3, measurePager.getLayoutDirection(), z, i8);
                    i52 += i61;
                    if (i52 <= i60) {
                        i26 = i;
                        i27 = i57;
                        if (i27 != i26 - 1) {
                            i51 -= i61;
                            i50 = i27 + 1;
                            i55 = i56;
                            arrayList4 = arrayList7;
                            i53 = i27 + 1;
                            i54 = i26;
                            i39 = i61;
                            i43 = i60;
                            coerceAtLeast2 = i58;
                            i46 = i59;
                            arrayList6 = arrayList4;
                            i45 = i2;
                        }
                    } else {
                        i26 = i;
                        i27 = i57;
                    }
                    int max = Math.max(i56, m772getAndMeasureaaYUA2.getCrossAxisSize());
                    arrayList4 = arrayList7;
                    arrayList4.add(m772getAndMeasureaaYUA2);
                    i55 = max;
                    i53 = i27 + 1;
                    i54 = i26;
                    i39 = i61;
                    i43 = i60;
                    coerceAtLeast2 = i58;
                    i46 = i59;
                    arrayList6 = arrayList4;
                    i45 = i2;
                }
            }
            if (i13 < i16) {
                int i62 = i16 - i13;
                int i63 = i13 + i62;
                int i64 = i3;
                int i65 = i11;
                int i66 = i51 - i62;
                while (i66 < i64 && i50 > 0) {
                    i50--;
                    ArrayList arrayList8 = arrayList;
                    int i67 = i15;
                    MeasuredPage m772getAndMeasureaaYUA3 = m772getAndMeasureaaYUA(measurePager, i50, Constraints$default, pagerItemProvider, j2, orientation, horizontal, vertical, i4, i3, measurePager.getLayoutDirection(), z, i8);
                    arrayList8.add(0, m772getAndMeasureaaYUA3);
                    i65 = Math.max(i65, m772getAndMeasureaaYUA3.getCrossAxisSize());
                    i66 += i67;
                    i64 = i3;
                    i15 = i67;
                    arrayList = arrayList8;
                    i12 = i12;
                }
                int i68 = i65;
                int i69 = i66;
                arrayList2 = arrayList;
                i17 = i12;
                i18 = i15;
                int i70 = roundToInt + i62;
                if (i69 < 0) {
                    i19 = i68;
                    i20 = i63 + i69;
                    i21 = i70 + i69;
                    i22 = i50;
                    i23 = 0;
                } else {
                    i19 = i68;
                    i21 = i70;
                    i22 = i50;
                    i20 = i63;
                    i23 = i69;
                }
            } else {
                arrayList2 = arrayList;
                i17 = i12;
                i18 = i15;
                i19 = i11;
                i20 = i13;
                i21 = roundToInt;
                i22 = i50;
                i23 = i51;
            }
            float f2 = (MathKt.getSign(MathKt.roundToInt(f)) != MathKt.getSign(i21) || Math.abs(MathKt.roundToInt(f)) < Math.abs(i21)) ? f : i21;
            if (!(i23 >= 0)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            int i71 = -i23;
            MeasuredPage measuredPage3 = (MeasuredPage) CollectionsKt.first((List<? extends Object>) arrayList2);
            if (i3 > 0 || i5 < 0) {
                int size2 = arrayList2.size();
                int i72 = i23;
                int i73 = 0;
                while (i73 < size2 && i72 != 0 && i18 <= i72 && i73 != CollectionsKt.getLastIndex(arrayList2)) {
                    i72 -= i18;
                    i73++;
                    measuredPage3 = (MeasuredPage) arrayList2.get(i73);
                }
                measuredPage = measuredPage3;
                i24 = i72;
            } else {
                measuredPage = measuredPage3;
                i24 = i23;
            }
            int i74 = i19;
            MeasuredPage measuredPage4 = measuredPage;
            int i75 = i20;
            List<MeasuredPage> createPagesBeforeList = createPagesBeforeList(i22, i9, pinnedPages, new Function1<Integer, MeasuredPage>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesBefore$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ MeasuredPage invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final MeasuredPage invoke(int i76) {
                    MeasuredPage m772getAndMeasureaaYUA4;
                    LazyLayoutMeasureScope lazyLayoutMeasureScope = LazyLayoutMeasureScope.this;
                    m772getAndMeasureaaYUA4 = PagerMeasureKt.m772getAndMeasureaaYUA(lazyLayoutMeasureScope, i76, Constraints$default, pagerItemProvider, j2, orientation, horizontal, vertical, i4, i3, lazyLayoutMeasureScope.getLayoutDirection(), z, i8);
                    return m772getAndMeasureaaYUA4;
                }
            });
            int size3 = createPagesBeforeList.size();
            int i76 = i74;
            for (int i77 = 0; i77 < size3; i77++) {
                i76 = Math.max(i76, createPagesBeforeList.get(i77).getCrossAxisSize());
            }
            ArrayList arrayList9 = arrayList2;
            List<MeasuredPage> createPagesAfterList = createPagesAfterList(((MeasuredPage) CollectionsKt.last((List<? extends Object>) arrayList2)).getIndex(), i, i9, pinnedPages, new Function1<Integer, MeasuredPage>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesAfter$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ MeasuredPage invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final MeasuredPage invoke(int i78) {
                    MeasuredPage m772getAndMeasureaaYUA4;
                    LazyLayoutMeasureScope lazyLayoutMeasureScope = LazyLayoutMeasureScope.this;
                    m772getAndMeasureaaYUA4 = PagerMeasureKt.m772getAndMeasureaaYUA(lazyLayoutMeasureScope, i78, Constraints$default, pagerItemProvider, j2, orientation, horizontal, vertical, i4, i3, lazyLayoutMeasureScope.getLayoutDirection(), z, i8);
                    return m772getAndMeasureaaYUA4;
                }
            });
            int size4 = createPagesAfterList.size();
            int i78 = i76;
            for (int i79 = 0; i79 < size4; i79++) {
                i78 = Math.max(i78, createPagesAfterList.get(i79).getCrossAxisSize());
            }
            boolean z3 = Intrinsics.areEqual(measuredPage4, CollectionsKt.first((List<? extends Object>) arrayList9)) && createPagesBeforeList.isEmpty() && createPagesAfterList.isEmpty();
            if (orientation == Orientation.Vertical) {
                j3 = j;
                i25 = i78;
            } else {
                i25 = i75;
                j3 = j;
            }
            int m5321constrainWidthK40F9xA = ConstraintsKt.m5321constrainWidthK40F9xA(j3, i25);
            if (orientation == Orientation.Vertical) {
                i78 = i75;
            }
            int m5320constrainHeightK40F9xA = ConstraintsKt.m5320constrainHeightK40F9xA(j3, i78);
            LazyLayoutMeasureScope lazyLayoutMeasureScope = measurePager;
            final List<PositionedPage> calculatePagesOffsets = calculatePagesOffsets(measurePager, arrayList9, createPagesBeforeList, createPagesAfterList, m5321constrainWidthK40F9xA, m5320constrainHeightK40F9xA, i75, i2, i71, orientation, z, lazyLayoutMeasureScope, i5, i8);
            if (z3) {
                arrayList3 = calculatePagesOffsets;
            } else {
                ArrayList arrayList10 = new ArrayList(calculatePagesOffsets.size());
                int size5 = calculatePagesOffsets.size();
                for (int i80 = 0; i80 < size5; i80++) {
                    PositionedPage positionedPage2 = calculatePagesOffsets.get(i80);
                    PositionedPage positionedPage3 = positionedPage2;
                    if (positionedPage3.getIndex() >= ((MeasuredPage) CollectionsKt.first((List<? extends Object>) arrayList9)).getIndex() && positionedPage3.getIndex() <= ((MeasuredPage) CollectionsKt.last((List<? extends Object>) arrayList9)).getIndex()) {
                        arrayList10.add(positionedPage2);
                    }
                }
                arrayList3 = arrayList10;
            }
            int i81 = orientation == Orientation.Vertical ? m5320constrainHeightK40F9xA : m5321constrainWidthK40F9xA;
            if (arrayList3.isEmpty()) {
                positionedPage = null;
                z2 = true;
            } else {
                PositionedPage positionedPage4 = arrayList3.get(0);
                PositionedPage positionedPage5 = positionedPage4;
                float f3 = -Math.abs(SnapPositionInLayoutKt.calculateDistanceToDesiredSnapPosition(lazyLayoutMeasureScope, i81, i3, i4, i8, positionedPage5.getOffset(), positionedPage5.getIndex(), PagerStateKt.getSnapAlignmentStartToStart()));
                int lastIndex = CollectionsKt.getLastIndex(arrayList3);
                z2 = true;
                if (1 <= lastIndex) {
                    PositionedPage positionedPage6 = positionedPage4;
                    int i82 = 1;
                    float f4 = f3;
                    while (true) {
                        PositionedPage positionedPage7 = arrayList3.get(i82);
                        PositionedPage positionedPage8 = positionedPage7;
                        int i83 = i82;
                        float f5 = -Math.abs(SnapPositionInLayoutKt.calculateDistanceToDesiredSnapPosition(lazyLayoutMeasureScope, i81, i3, i4, i8, positionedPage8.getOffset(), positionedPage8.getIndex(), PagerStateKt.getSnapAlignmentStartToStart()));
                        if (Float.compare(f4, f5) < 0) {
                            f4 = f5;
                            positionedPage6 = positionedPage7;
                        }
                        if (i83 == lastIndex) {
                            break;
                        }
                        i82 = i83 + 1;
                    }
                    positionedPage = positionedPage6;
                } else {
                    positionedPage = positionedPage4;
                }
            }
            return new PagerMeasureResult(arrayList3, i, i8, i5, i4, orientation, i31, i14, z, f2, measuredPage4, positionedPage, i24, (i17 < i || i75 > i2) ? z2 : false, layout.invoke(Integer.valueOf(m5321constrainWidthK40F9xA), Integer.valueOf(m5320constrainHeightK40F9xA), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$6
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
                public final void invoke2(Placeable.PlacementScope invoke) {
                    Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
                    List<PositionedPage> list = calculatePagesOffsets;
                    int size6 = list.size();
                    for (int i84 = 0; i84 < size6; i84++) {
                        list.get(i84).place(invoke);
                    }
                }
            }));
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private static final List<MeasuredPage> createPagesAfterList(int i, int i2, int i3, List<Integer> list, Function1<? super Integer, MeasuredPage> function1) {
        int min = Math.min(i3 + i, i2 - 1);
        int i4 = i + 1;
        ArrayList arrayList = null;
        if (i4 <= min) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i4)));
                if (i4 == min) {
                    break;
                }
                i4++;
            }
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            int intValue = list.get(i5).intValue();
            if (min + 1 <= intValue && intValue < i2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(intValue)));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final List<MeasuredPage> createPagesBeforeList(int i, int i2, List<Integer> list, Function1<? super Integer, MeasuredPage> function1) {
        int max = Math.max(0, i - i2);
        int i3 = i - 1;
        ArrayList arrayList = null;
        if (max <= i3) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i3)));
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
                arrayList.add(function1.invoke(Integer.valueOf(intValue)));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getAndMeasure-aaYU--A  reason: not valid java name */
    public static final MeasuredPage m772getAndMeasureaaYUA(LazyLayoutMeasureScope lazyLayoutMeasureScope, int i, long j, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, long j2, Orientation orientation, Alignment.Horizontal horizontal, Alignment.Vertical vertical, int i2, int i3, LayoutDirection layoutDirection, boolean z, int i4) {
        return new MeasuredPage(i, i4, lazyLayoutMeasureScope.mo707measure0kLqBqw(i, j), j2, pagerLazyLayoutItemProvider.getKey(i), orientation, horizontal, vertical, layoutDirection, z, i3, i2, null);
    }

    private static final List<PositionedPage> calculatePagesOffsets(LazyLayoutMeasureScope lazyLayoutMeasureScope, List<MeasuredPage> list, List<MeasuredPage> list2, List<MeasuredPage> list3, int i, int i2, int i3, int i4, int i5, Orientation orientation, boolean z, Density density, int i6, int i7) {
        int i8;
        int i9;
        int i10 = i7 + i6;
        if (orientation == Orientation.Vertical) {
            i8 = i4;
            i9 = i2;
        } else {
            i8 = i4;
            i9 = i;
        }
        boolean z2 = true;
        boolean z3 = i3 < Math.min(i9, i8);
        if (z3) {
            if (!(i5 == 0)) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (z3) {
            if (!((list2.isEmpty() && list3.isEmpty()) ? false : false)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            int size = list.size();
            int[] iArr = new int[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = i7;
            }
            int[] iArr2 = new int[size];
            for (int i12 = 0; i12 < size; i12++) {
                iArr2[i12] = 0;
            }
            Arrangement.HorizontalOrVertical m458spacedBy0680j_4 = Arrangement.Absolute.INSTANCE.m458spacedBy0680j_4(lazyLayoutMeasureScope.mo385toDpu2uoSUM(i7));
            if (orientation == Orientation.Vertical) {
                m458spacedBy0680j_4.arrange(density, i9, iArr, iArr2);
            } else {
                m458spacedBy0680j_4.arrange(density, i9, iArr, LayoutDirection.Ltr, iArr2);
            }
            IntRange indices = ArraysKt.getIndices(iArr2);
            if (z) {
                indices = RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int i13 = iArr2[first];
                    MeasuredPage measuredPage = list.get(calculatePagesOffsets$reverseAware(first, z, size));
                    if (z) {
                        i13 = (i9 - i13) - measuredPage.getSize();
                    }
                    arrayList.add(measuredPage.position(i13, i, i2));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size2 = list2.size();
            int i14 = i5;
            for (int i15 = 0; i15 < size2; i15++) {
                i14 -= i10;
                arrayList.add(list2.get(i15).position(i14, i, i2));
            }
            int size3 = list.size();
            int i16 = i5;
            for (int i17 = 0; i17 < size3; i17++) {
                arrayList.add(list.get(i17).position(i16, i, i2));
                i16 += i10;
            }
            int size4 = list3.size();
            for (int i18 = 0; i18 < size4; i18++) {
                arrayList.add(list3.get(i18).position(i16, i, i2));
                i16 += i10;
            }
        }
        return arrayList;
    }
}
