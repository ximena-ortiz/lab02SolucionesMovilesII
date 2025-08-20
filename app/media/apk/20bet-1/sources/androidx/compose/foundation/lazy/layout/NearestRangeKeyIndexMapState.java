package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
/* compiled from: LazyLayoutKeyIndexMap.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0004¢\u0006\u0002\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMapState;", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "firstVisibleItemIndex", "Lkotlin/Function0;", "", "slidingWindowSize", "extraItemCount", FirebaseAnalytics.Param.CONTENT, "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "nearestRangeState", "Lkotlin/ranges/IntRange;", "getNearestRangeState", "()Lkotlin/ranges/IntRange;", "nearestRangeState$delegate", "Landroidx/compose/runtime/State;", "value", "getValue", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "value$delegate", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class NearestRangeKeyIndexMapState implements State<LazyLayoutKeyIndexMap> {
    private final State nearestRangeState$delegate;
    private final State value$delegate;

    public NearestRangeKeyIndexMapState(final Function0<Integer> firstVisibleItemIndex, final Function0<Integer> slidingWindowSize, final Function0<Integer> extraItemCount, final Function0<? extends LazyLayoutIntervalContent<?>> content) {
        Intrinsics.checkNotNullParameter(firstVisibleItemIndex, "firstVisibleItemIndex");
        Intrinsics.checkNotNullParameter(slidingWindowSize, "slidingWindowSize");
        Intrinsics.checkNotNullParameter(extraItemCount, "extraItemCount");
        Intrinsics.checkNotNullParameter(content, "content");
        this.nearestRangeState$delegate = SnapshotStateKt.derivedStateOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0<IntRange>() { // from class: androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMapState$nearestRangeState$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IntRange invoke() {
                IntRange calculateNearestItemsRange;
                if (content.invoke().getItemCount() >= (extraItemCount.invoke().intValue() * 2) + slidingWindowSize.invoke().intValue()) {
                    calculateNearestItemsRange = LazyLayoutKeyIndexMapKt.calculateNearestItemsRange(firstVisibleItemIndex.invoke().intValue(), slidingWindowSize.invoke().intValue(), extraItemCount.invoke().intValue());
                    return calculateNearestItemsRange;
                }
                return RangesKt.until(0, content.invoke().getItemCount());
            }
        });
        this.value$delegate = SnapshotStateKt.derivedStateOf(SnapshotStateKt.referentialEqualityPolicy(), new Function0<NearestRangeKeyIndexMap>() { // from class: androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMapState$value$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final NearestRangeKeyIndexMap invoke() {
                IntRange nearestRangeState;
                nearestRangeState = NearestRangeKeyIndexMapState.this.getNearestRangeState();
                return new NearestRangeKeyIndexMap(nearestRangeState, content.invoke());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IntRange getNearestRangeState() {
        return (IntRange) this.nearestRangeState$delegate.getValue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.State
    public LazyLayoutKeyIndexMap getValue() {
        return (LazyLayoutKeyIndexMap) this.value$delegate.getValue();
    }
}
