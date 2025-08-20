package com.airbnb.epoxy;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import io.sentry.protocol.ViewHierarchyNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EpoxyVisibilityItem.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\tJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\tJ\u0016\u0010!\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\tJ \u0010\"\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\t2\b\b\u0001\u0010#\u001a\u00020\u0003J\u0016\u0010$\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\tJ\b\u0010%\u001a\u00020\tH\u0002J\b\u0010&\u001a\u00020\tH\u0002J\u0012\u0010'\u001a\u00020\t2\b\b\u0001\u0010#\u001a\u00020\u0003H\u0002J\b\u0010(\u001a\u00020\tH\u0002J\u000e\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u0003J\u000e\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u0003J\u001e\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u0010 \u001a\u00020\tR\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/airbnb/epoxy/EpoxyVisibilityItem;", "", "adapterPosition", "", "(Ljava/lang/Integer;)V", "<set-?>", "getAdapterPosition", "()I", "focusedVisible", "", "fullyVisible", ViewHierarchyNode.JsonKeys.HEIGHT, "lastVisibilityNotified", "Ljava/lang/Integer;", "lastVisibleHeightNotified", "lastVisibleWidthNotified", "localVisibleRect", "Landroid/graphics/Rect;", "partiallyVisible", "viewVisibility", "viewportHeight", "viewportWidth", "visible", "visibleHeight", "visibleWidth", ViewHierarchyNode.JsonKeys.WIDTH, "handleChanged", "epoxyHolder", "Lcom/airbnb/epoxy/EpoxyViewHolder;", "visibilityChangedEnabled", "handleFocus", "", "detachEvent", "handleFullImpressionVisible", "handlePartialImpressionVisible", "thresholdPercentage", "handleVisible", "isFullyVisible", "isInFocusVisible", "isPartiallyVisible", "isVisible", "reset", "newAdapterPosition", "shiftBy", "offsetPosition", "update", "view", "Landroid/view/View;", "parent", "Landroid/view/ViewGroup;", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class EpoxyVisibilityItem {
    private int adapterPosition;
    private boolean focusedVisible;
    private boolean fullyVisible;
    private int height;
    private Integer lastVisibilityNotified;
    private Integer lastVisibleHeightNotified;
    private Integer lastVisibleWidthNotified;
    private final Rect localVisibleRect;
    private boolean partiallyVisible;
    private int viewVisibility;
    private int viewportHeight;
    private int viewportWidth;
    private boolean visible;
    private int visibleHeight;
    private int visibleWidth;
    private int width;

    public EpoxyVisibilityItem() {
        this(null, 1, null);
    }

    public EpoxyVisibilityItem(Integer num) {
        this.localVisibleRect = new Rect();
        this.adapterPosition = -1;
        this.viewVisibility = 8;
        if (num != null) {
            reset(num.intValue());
        }
    }

    public /* synthetic */ EpoxyVisibilityItem(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num);
    }

    public final int getAdapterPosition() {
        return this.adapterPosition;
    }

    public final boolean update(View view, ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.localVisibleRect.setEmpty();
        boolean z2 = view.getLocalVisibleRect(this.localVisibleRect) && !z;
        this.height = view.getHeight();
        this.width = view.getWidth();
        this.viewportHeight = parent.getHeight();
        this.viewportWidth = parent.getWidth();
        this.visibleHeight = z2 ? this.localVisibleRect.height() : 0;
        this.visibleWidth = z2 ? this.localVisibleRect.width() : 0;
        this.viewVisibility = view.getVisibility();
        return this.height > 0 && this.width > 0;
    }

    public final void reset(int i) {
        this.fullyVisible = false;
        this.visible = false;
        this.focusedVisible = false;
        this.adapterPosition = i;
        this.lastVisibleHeightNotified = null;
        this.lastVisibleWidthNotified = null;
        this.lastVisibilityNotified = null;
    }

    public final void handleVisible(EpoxyViewHolder epoxyHolder, boolean z) {
        Intrinsics.checkNotNullParameter(epoxyHolder, "epoxyHolder");
        boolean z2 = this.visible;
        boolean z3 = !z && isVisible();
        this.visible = z3;
        if (z3 != z2) {
            if (z3) {
                epoxyHolder.visibilityStateChanged(0);
            } else {
                epoxyHolder.visibilityStateChanged(1);
            }
        }
    }

    public final void handleFocus(EpoxyViewHolder epoxyHolder, boolean z) {
        Intrinsics.checkNotNullParameter(epoxyHolder, "epoxyHolder");
        boolean z2 = this.focusedVisible;
        boolean z3 = !z && isInFocusVisible();
        this.focusedVisible = z3;
        if (z3 != z2) {
            if (z3) {
                epoxyHolder.visibilityStateChanged(2);
            } else {
                epoxyHolder.visibilityStateChanged(3);
            }
        }
    }

    public final void handlePartialImpressionVisible(EpoxyViewHolder epoxyHolder, boolean z, int i) {
        Intrinsics.checkNotNullParameter(epoxyHolder, "epoxyHolder");
        boolean z2 = this.partiallyVisible;
        boolean z3 = !z && isPartiallyVisible(i);
        this.partiallyVisible = z3;
        if (z3 != z2) {
            if (z3) {
                epoxyHolder.visibilityStateChanged(5);
            } else {
                epoxyHolder.visibilityStateChanged(6);
            }
        }
    }

    public final void handleFullImpressionVisible(EpoxyViewHolder epoxyHolder, boolean z) {
        Intrinsics.checkNotNullParameter(epoxyHolder, "epoxyHolder");
        boolean z2 = this.fullyVisible;
        boolean z3 = !z && isFullyVisible();
        this.fullyVisible = z3;
        if (z3 == z2 || !z3) {
            return;
        }
        epoxyHolder.visibilityStateChanged(4);
    }

    public final boolean handleChanged(EpoxyViewHolder epoxyHolder, boolean z) {
        Intrinsics.checkNotNullParameter(epoxyHolder, "epoxyHolder");
        int i = this.visibleHeight;
        Integer num = this.lastVisibleHeightNotified;
        if (num != null && i == num.intValue()) {
            int i2 = this.visibleWidth;
            Integer num2 = this.lastVisibleWidthNotified;
            if (num2 != null && i2 == num2.intValue()) {
                int i3 = this.viewVisibility;
                Integer num3 = this.lastVisibilityNotified;
                if (num3 != null && i3 == num3.intValue()) {
                    return false;
                }
            }
        }
        if (z) {
            if (this.viewVisibility == 8) {
                epoxyHolder.visibilityChanged(0.0f, 0.0f, 0, 0);
            } else {
                int i4 = this.visibleHeight;
                float f = (100.0f / this.height) * i4;
                float f2 = 100.0f / this.width;
                int i5 = this.visibleWidth;
                epoxyHolder.visibilityChanged(f, f2 * i5, i4, i5);
            }
        }
        this.lastVisibleHeightNotified = Integer.valueOf(this.visibleHeight);
        this.lastVisibleWidthNotified = Integer.valueOf(this.visibleWidth);
        this.lastVisibilityNotified = Integer.valueOf(this.viewVisibility);
        return true;
    }

    private final boolean isVisible() {
        return this.viewVisibility == 0 && this.visibleHeight > 0 && this.visibleWidth > 0;
    }

    private final boolean isInFocusVisible() {
        int i = (this.viewportHeight * this.viewportWidth) / 2;
        int i2 = this.height * this.width;
        int i3 = this.visibleHeight * this.visibleWidth;
        if (this.viewVisibility == 0) {
            return i2 < i ? i2 == i3 : i3 >= i;
        }
        return false;
    }

    private final boolean isPartiallyVisible(int i) {
        if (i == 0) {
            return isVisible();
        }
        return this.viewVisibility == 0 && (((float) (this.visibleHeight * this.visibleWidth)) / ((float) (this.height * this.width))) * ((float) 100) >= ((float) i);
    }

    private final boolean isFullyVisible() {
        return this.viewVisibility == 0 && this.visibleHeight == this.height && this.visibleWidth == this.width;
    }

    public final void shiftBy(int i) {
        this.adapterPosition += i;
    }
}
