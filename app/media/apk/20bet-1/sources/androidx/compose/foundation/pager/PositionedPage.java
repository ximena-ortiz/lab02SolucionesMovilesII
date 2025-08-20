package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.protocol.Device;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PositionedPage.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B>\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\rø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\f\u001a\u00020\rø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/pager/PositionedPage;", "Landroidx/compose/foundation/pager/PageInfo;", FirebaseAnalytics.Param.INDEX, "", TypedValues.CycleType.S_WAVE_OFFSET, "key", "", Device.JsonKeys.ORIENTATION, "Landroidx/compose/foundation/gestures/Orientation;", "wrappers", "", "Landroidx/compose/foundation/pager/PagerPlaceableWrapper;", "visualOffset", "Landroidx/compose/ui/unit/IntOffset;", "(IILjava/lang/Object;Landroidx/compose/foundation/gestures/Orientation;Ljava/util/List;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIndex", "()I", "getKey", "()Ljava/lang/Object;", "getOffset", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "getVisualOffset-nOcc-ac", "()J", "J", "getWrappers", "()Ljava/util/List;", "place", "", "scope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PositionedPage implements PageInfo {
    private final int index;
    private final Object key;
    private final int offset;
    private final Orientation orientation;
    private final long visualOffset;
    private final List<PagerPlaceableWrapper> wrappers;

    public /* synthetic */ PositionedPage(int i, int i2, Object obj, Orientation orientation, List list, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, obj, orientation, list, j);
    }

    private PositionedPage(int i, int i2, Object key, Orientation orientation, List<PagerPlaceableWrapper> wrappers, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(wrappers, "wrappers");
        this.index = i;
        this.offset = i2;
        this.key = key;
        this.orientation = orientation;
        this.wrappers = wrappers;
        this.visualOffset = j;
    }

    @Override // androidx.compose.foundation.pager.PageInfo
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.pager.PageInfo
    public int getOffset() {
        return this.offset;
    }

    public final Object getKey() {
        return this.key;
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final List<PagerPlaceableWrapper> getWrappers() {
        return this.wrappers;
    }

    /* renamed from: getVisualOffset-nOcc-ac  reason: not valid java name */
    public final long m781getVisualOffsetnOccac() {
        return this.visualOffset;
    }

    public final void place(Placeable.PlacementScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        int size = this.wrappers.size();
        for (int i = 0; i < size; i++) {
            Placeable placeable = this.wrappers.get(i).getPlaceable();
            long m776getOffsetnOccac = this.wrappers.get(i).m776getOffsetnOccac();
            if (this.orientation == Orientation.Vertical) {
                long j = this.visualOffset;
                Placeable.PlacementScope.m4382placeWithLayeraW9wM$default(scope, placeable, IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(m776getOffsetnOccac) + IntOffset.m5481getXimpl(j), IntOffset.m5482getYimpl(m776getOffsetnOccac) + IntOffset.m5482getYimpl(j)), 0.0f, null, 6, null);
            } else {
                long j2 = this.visualOffset;
                Placeable.PlacementScope.m4381placeRelativeWithLayeraW9wM$default(scope, placeable, IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(m776getOffsetnOccac) + IntOffset.m5481getXimpl(j2), IntOffset.m5482getYimpl(m776getOffsetnOccac) + IntOffset.m5482getYimpl(j2)), 0.0f, null, 6, null);
            }
        }
    }
}
