package com.airbnb.epoxy;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;
/* loaded from: classes4.dex */
public class DiffResult {
    final DiffUtil.DiffResult differResult;
    final List<? extends EpoxyModel<?>> newModels;
    final List<? extends EpoxyModel<?>> previousModels;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DiffResult noOp(List<? extends EpoxyModel<?>> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        return new DiffResult(list, list, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DiffResult inserted(List<? extends EpoxyModel<?>> list) {
        return new DiffResult(Collections.EMPTY_LIST, list, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DiffResult clear(List<? extends EpoxyModel<?>> list) {
        return new DiffResult(list, Collections.EMPTY_LIST, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DiffResult diff(List<? extends EpoxyModel<?>> list, List<? extends EpoxyModel<?>> list2, DiffUtil.DiffResult diffResult) {
        return new DiffResult(list, list2, diffResult);
    }

    private DiffResult(List<? extends EpoxyModel<?>> list, List<? extends EpoxyModel<?>> list2, DiffUtil.DiffResult diffResult) {
        this.previousModels = list;
        this.newModels = list2;
        this.differResult = diffResult;
    }

    public void dispatchTo(RecyclerView.Adapter adapter) {
        dispatchTo(new AdapterListUpdateCallback(adapter));
    }

    public void dispatchTo(ListUpdateCallback listUpdateCallback) {
        DiffUtil.DiffResult diffResult = this.differResult;
        if (diffResult != null) {
            diffResult.dispatchUpdatesTo(listUpdateCallback);
        } else if (this.newModels.isEmpty() && !this.previousModels.isEmpty()) {
            listUpdateCallback.onRemoved(0, this.previousModels.size());
        } else if (this.newModels.isEmpty() || !this.previousModels.isEmpty()) {
        } else {
            listUpdateCallback.onInserted(0, this.newModels.size());
        }
    }
}
