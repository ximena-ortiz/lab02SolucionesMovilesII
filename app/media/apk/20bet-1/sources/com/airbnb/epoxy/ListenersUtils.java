package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes4.dex */
public class ListenersUtils {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static EpoxyViewHolder getEpoxyHolderForChildView(View view) {
        RecyclerView.ViewHolder findContainingViewHolder;
        RecyclerView findParentRecyclerView = findParentRecyclerView(view);
        if (findParentRecyclerView == null || (findContainingViewHolder = findParentRecyclerView.findContainingViewHolder(view)) == null || !(findContainingViewHolder instanceof EpoxyViewHolder)) {
            return null;
        }
        return (EpoxyViewHolder) findContainingViewHolder;
    }

    private static RecyclerView findParentRecyclerView(View view) {
        if (view == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof RecyclerView) {
            return (RecyclerView) parent;
        }
        if (parent instanceof View) {
            return findParentRecyclerView((View) parent);
        }
        return null;
    }
}
