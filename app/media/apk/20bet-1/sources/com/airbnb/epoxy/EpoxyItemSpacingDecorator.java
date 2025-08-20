package com.airbnb.epoxy;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes4.dex */
public class EpoxyItemSpacingDecorator extends RecyclerView.ItemDecoration {
    private boolean fillsLastSpan;
    private boolean firstItem;
    private boolean grid;
    private boolean horizontallyScrolling;
    private boolean isFirstItemInRow;
    private boolean isInFirstRow;
    private boolean isInLastRow;
    private boolean lastItem;
    private int pxBetweenItems;
    private boolean verticallyScrolling;

    public EpoxyItemSpacingDecorator() {
        this(0);
    }

    public EpoxyItemSpacingDecorator(int i) {
        setPxBetweenItems(i);
    }

    public void setPxBetweenItems(int i) {
        this.pxBetweenItems = i;
    }

    public int getPxBetweenItems() {
        return this.pxBetweenItems;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.setEmpty();
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == -1) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        calculatePositionDetails(recyclerView, childAdapterPosition, layoutManager);
        boolean useLeftPadding = useLeftPadding();
        boolean useRightPadding = useRightPadding();
        boolean useTopPadding = useTopPadding();
        boolean useBottomPadding = useBottomPadding();
        if (!shouldReverseLayout(layoutManager, this.horizontallyScrolling)) {
            useRightPadding = useLeftPadding;
            useLeftPadding = useRightPadding;
        } else if (!this.horizontallyScrolling) {
            useRightPadding = useLeftPadding;
            useLeftPadding = useRightPadding;
            useBottomPadding = useTopPadding;
            useTopPadding = useBottomPadding;
        }
        int i = this.pxBetweenItems / 2;
        rect.right = useLeftPadding ? i : 0;
        rect.left = useRightPadding ? i : 0;
        rect.top = useTopPadding ? i : 0;
        if (!useBottomPadding) {
            i = 0;
        }
        rect.bottom = i;
    }

    private void calculatePositionDetails(RecyclerView recyclerView, int i, RecyclerView.LayoutManager layoutManager) {
        int itemCount = recyclerView.getAdapter().getItemCount();
        boolean z = false;
        this.firstItem = i == 0;
        this.lastItem = i == itemCount + (-1);
        this.horizontallyScrolling = layoutManager.canScrollHorizontally();
        this.verticallyScrolling = layoutManager.canScrollVertically();
        boolean z2 = layoutManager instanceof GridLayoutManager;
        this.grid = z2;
        if (z2) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            int spanSize = spanSizeLookup.getSpanSize(i);
            int spanCount = gridLayoutManager.getSpanCount();
            int spanIndex = spanSizeLookup.getSpanIndex(i, spanCount);
            this.isFirstItemInRow = spanIndex == 0;
            this.fillsLastSpan = spanIndex + spanSize == spanCount;
            boolean isInFirstRow = isInFirstRow(i, spanSizeLookup, spanCount);
            this.isInFirstRow = isInFirstRow;
            if (!isInFirstRow && isInLastRow(i, itemCount, spanSizeLookup, spanCount)) {
                z = true;
            }
            this.isInLastRow = z;
        }
    }

    private static boolean shouldReverseLayout(RecyclerView.LayoutManager layoutManager, boolean z) {
        boolean z2 = (layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).getReverseLayout();
        return (z && (layoutManager.getLayoutDirection() == 1)) ? !z2 : z2;
    }

    private boolean useBottomPadding() {
        if (!this.grid) {
            return this.verticallyScrolling && !this.lastItem;
        } else if (!this.horizontallyScrolling || this.fillsLastSpan) {
            return this.verticallyScrolling && !this.isInLastRow;
        } else {
            return true;
        }
    }

    private boolean useTopPadding() {
        if (!this.grid) {
            return this.verticallyScrolling && !this.firstItem;
        } else if (!this.horizontallyScrolling || this.isFirstItemInRow) {
            return this.verticallyScrolling && !this.isInFirstRow;
        } else {
            return true;
        }
    }

    private boolean useRightPadding() {
        if (!this.grid) {
            return this.horizontallyScrolling && !this.lastItem;
        } else if (!this.horizontallyScrolling || this.isInLastRow) {
            return this.verticallyScrolling && !this.fillsLastSpan;
        } else {
            return true;
        }
    }

    private boolean useLeftPadding() {
        if (!this.grid) {
            return this.horizontallyScrolling && !this.firstItem;
        } else if (!this.horizontallyScrolling || this.isInFirstRow) {
            return this.verticallyScrolling && !this.isFirstItemInRow;
        } else {
            return true;
        }
    }

    private static boolean isInFirstRow(int i, GridLayoutManager.SpanSizeLookup spanSizeLookup, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 <= i; i4++) {
            i3 += spanSizeLookup.getSpanSize(i4);
            if (i3 > i2) {
                return false;
            }
        }
        return true;
    }

    private static boolean isInLastRow(int i, int i2, GridLayoutManager.SpanSizeLookup spanSizeLookup, int i3) {
        int i4 = 0;
        for (int i5 = i2 - 1; i5 >= i; i5--) {
            i4 += spanSizeLookup.getSpanSize(i5);
            if (i4 > i3) {
                return false;
            }
        }
        return true;
    }
}
