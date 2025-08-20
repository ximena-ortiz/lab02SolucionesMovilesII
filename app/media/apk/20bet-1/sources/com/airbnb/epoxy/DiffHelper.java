package com.airbnb.epoxy;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
class DiffHelper {
    private final BaseEpoxyAdapter adapter;
    private final boolean immutableModels;
    private final RecyclerView.AdapterDataObserver observer;
    private ArrayList<ModelState> oldStateList = new ArrayList<>();
    private Map<Long, ModelState> oldStateMap = new HashMap();
    private ArrayList<ModelState> currentStateList = new ArrayList<>();
    private Map<Long, ModelState> currentStateMap = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public DiffHelper(BaseEpoxyAdapter baseEpoxyAdapter, boolean z) {
        RecyclerView.AdapterDataObserver adapterDataObserver = new RecyclerView.AdapterDataObserver() { // from class: com.airbnb.epoxy.DiffHelper.1
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                throw new UnsupportedOperationException("Diffing is enabled. You should use notifyModelsChanged instead of notifyDataSetChanged");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i, int i2) {
                for (int i3 = i; i3 < i + i2; i3++) {
                    ((ModelState) DiffHelper.this.currentStateList.get(i3)).hashCode = DiffHelper.this.adapter.getCurrentModels().get(i3).hashCode();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i, int i2) {
                if (i2 == 0) {
                    return;
                }
                if (i2 == 1 || i == DiffHelper.this.currentStateList.size()) {
                    for (int i3 = i; i3 < i + i2; i3++) {
                        DiffHelper.this.currentStateList.add(i3, DiffHelper.this.createStateForPosition(i3));
                    }
                } else {
                    ArrayList arrayList = new ArrayList(i2);
                    for (int i4 = i; i4 < i + i2; i4++) {
                        arrayList.add(DiffHelper.this.createStateForPosition(i4));
                    }
                    DiffHelper.this.currentStateList.addAll(i, arrayList);
                }
                int size = DiffHelper.this.currentStateList.size();
                for (int i5 = i + i2; i5 < size; i5++) {
                    ((ModelState) DiffHelper.this.currentStateList.get(i5)).position += i2;
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int i, int i2) {
                if (i2 == 0) {
                    return;
                }
                List<ModelState> subList = DiffHelper.this.currentStateList.subList(i, i + i2);
                for (ModelState modelState : subList) {
                    DiffHelper.this.currentStateMap.remove(Long.valueOf(modelState.id));
                }
                subList.clear();
                int size = DiffHelper.this.currentStateList.size();
                while (i < size) {
                    ((ModelState) DiffHelper.this.currentStateList.get(i)).position -= i2;
                    i++;
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeMoved(int i, int i2, int i3) {
                if (i == i2) {
                    return;
                }
                if (i3 == 1) {
                    ModelState modelState = (ModelState) DiffHelper.this.currentStateList.remove(i);
                    modelState.position = i2;
                    DiffHelper.this.currentStateList.add(i2, modelState);
                    if (i < i2) {
                        while (i < i2) {
                            ((ModelState) DiffHelper.this.currentStateList.get(i)).position--;
                            i++;
                        }
                        return;
                    }
                    for (int i4 = i2 + 1; i4 <= i; i4++) {
                        ((ModelState) DiffHelper.this.currentStateList.get(i4)).position++;
                    }
                    return;
                }
                throw new IllegalArgumentException("Moving more than 1 item at a time is not supported. Number of items moved: " + i3);
            }
        };
        this.observer = adapterDataObserver;
        this.adapter = baseEpoxyAdapter;
        this.immutableModels = z;
        baseEpoxyAdapter.registerAdapterDataObserver(adapterDataObserver);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyModelChanges() {
        UpdateOpHelper updateOpHelper = new UpdateOpHelper();
        buildDiff(updateOpHelper);
        this.adapter.unregisterAdapterDataObserver(this.observer);
        notifyChanges(updateOpHelper);
        this.adapter.registerAdapterDataObserver(this.observer);
    }

    private void notifyChanges(UpdateOpHelper updateOpHelper) {
        for (UpdateOp updateOp : updateOpHelper.opList) {
            int i = updateOp.type;
            if (i == 0) {
                this.adapter.notifyItemRangeInserted(updateOp.positionStart, updateOp.itemCount);
            } else if (i == 1) {
                this.adapter.notifyItemRangeRemoved(updateOp.positionStart, updateOp.itemCount);
            } else if (i != 2) {
                if (i == 3) {
                    this.adapter.notifyItemMoved(updateOp.positionStart, updateOp.itemCount);
                } else {
                    throw new IllegalArgumentException("Unknown type: " + updateOp.type);
                }
            } else if (this.immutableModels && updateOp.payloads != null) {
                this.adapter.notifyItemRangeChanged(updateOp.positionStart, updateOp.itemCount, new DiffPayload(updateOp.payloads));
            } else {
                this.adapter.notifyItemRangeChanged(updateOp.positionStart, updateOp.itemCount);
            }
        }
    }

    private UpdateOpHelper buildDiff(UpdateOpHelper updateOpHelper) {
        prepareStateForDiff();
        collectRemovals(updateOpHelper);
        if (this.oldStateList.size() - updateOpHelper.getNumRemovals() != this.currentStateList.size()) {
            collectInsertions(updateOpHelper);
        }
        collectMoves(updateOpHelper);
        collectChanges(updateOpHelper);
        resetOldState();
        return updateOpHelper;
    }

    private void resetOldState() {
        this.oldStateList.clear();
        this.oldStateMap.clear();
    }

    private void prepareStateForDiff() {
        this.oldStateList.clear();
        this.oldStateMap.clear();
        ArrayList<ModelState> arrayList = this.oldStateList;
        ArrayList<ModelState> arrayList2 = this.currentStateList;
        this.oldStateList = arrayList2;
        this.currentStateList = arrayList;
        Map<Long, ModelState> map = this.oldStateMap;
        this.oldStateMap = this.currentStateMap;
        this.currentStateMap = map;
        Iterator<ModelState> it = arrayList2.iterator();
        while (it.hasNext()) {
            it.next().pair = null;
        }
        int size = this.adapter.getCurrentModels().size();
        this.currentStateList.ensureCapacity(size);
        for (int i = 0; i < size; i++) {
            this.currentStateList.add(createStateForPosition(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ModelState createStateForPosition(int i) {
        EpoxyModel<?> epoxyModel = this.adapter.getCurrentModels().get(i);
        epoxyModel.addedToAdapter = true;
        ModelState build = ModelState.build(epoxyModel, i, this.immutableModels);
        ModelState put = this.currentStateMap.put(Long.valueOf(build.id), build);
        if (put == null) {
            return build;
        }
        int i2 = put.position;
        throw new IllegalStateException("Two models have the same ID. ID's must be unique! Model at position " + i + ": " + epoxyModel + " Model at position " + i2 + ": " + this.adapter.getCurrentModels().get(i2));
    }

    private void collectRemovals(UpdateOpHelper updateOpHelper) {
        Iterator<ModelState> it = this.oldStateList.iterator();
        while (it.hasNext()) {
            ModelState next = it.next();
            next.position -= updateOpHelper.getNumRemovals();
            next.pair = this.currentStateMap.get(Long.valueOf(next.id));
            if (next.pair != null) {
                next.pair.pair = next;
            } else {
                updateOpHelper.remove(next.position);
            }
        }
    }

    private void collectInsertions(UpdateOpHelper updateOpHelper) {
        Iterator<ModelState> it = this.oldStateList.iterator();
        Iterator<ModelState> it2 = this.currentStateList.iterator();
        while (it2.hasNext()) {
            ModelState next = it2.next();
            if (next.pair != null) {
                ModelState nextItemWithPair = getNextItemWithPair(it);
                if (nextItemWithPair != null) {
                    nextItemWithPair.position += updateOpHelper.getNumInsertions();
                }
            } else {
                updateOpHelper.add(next.position);
            }
        }
    }

    private void collectChanges(UpdateOpHelper updateOpHelper) {
        boolean z;
        Iterator<ModelState> it = this.currentStateList.iterator();
        while (it.hasNext()) {
            ModelState next = it.next();
            ModelState modelState = next.pair;
            if (modelState != null) {
                if (this.immutableModels) {
                    if (modelState.model.isDebugValidationEnabled()) {
                        modelState.model.validateStateHasNotChangedSinceAdded("Model was changed before it could be diffed.", modelState.position);
                    }
                    z = !modelState.model.equals(next.model);
                } else {
                    z = modelState.hashCode != next.hashCode;
                }
                if (z) {
                    updateOpHelper.update(next.position, modelState.model);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x000e, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void collectMoves(com.airbnb.epoxy.UpdateOpHelper r10) {
        /*
            r9 = this;
            java.util.ArrayList<com.airbnb.epoxy.ModelState> r0 = r9.oldStateList
            java.util.Iterator r0 = r0.iterator()
            java.util.ArrayList<com.airbnb.epoxy.ModelState> r1 = r9.currentStateList
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
        Ld:
            r3 = r2
        Le:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L99
            java.lang.Object r4 = r1.next()
            com.airbnb.epoxy.ModelState r4 = (com.airbnb.epoxy.ModelState) r4
            com.airbnb.epoxy.ModelState r5 = r4.pair
            if (r5 != 0) goto L2a
            java.util.List<com.airbnb.epoxy.UpdateOp> r5 = r10.moves
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L27
            goto Le
        L27:
            r4.pairWithSelf()
        L2a:
            if (r3 != 0) goto L34
            com.airbnb.epoxy.ModelState r3 = r9.getNextItemWithPair(r0)
            if (r3 != 0) goto L34
            com.airbnb.epoxy.ModelState r3 = r4.pair
        L34:
            if (r3 == 0) goto Le
            com.airbnb.epoxy.ModelState r5 = r4.pair
            java.util.List<com.airbnb.epoxy.UpdateOp> r6 = r10.moves
            r9.updateItemPosition(r5, r6)
            java.util.List<com.airbnb.epoxy.UpdateOp> r5 = r10.moves
            r9.updateItemPosition(r3, r5)
            long r5 = r4.id
            long r7 = r3.id
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L51
            int r5 = r4.position
            int r6 = r3.position
            if (r5 != r6) goto L51
        L50:
            goto Ld
        L51:
            com.airbnb.epoxy.ModelState r5 = r4.pair
            int r5 = r5.position
            int r6 = r4.position
            int r5 = r5 - r6
            com.airbnb.epoxy.ModelState r6 = r3.pair
            int r6 = r6.position
            int r7 = r3.position
            int r6 = r6 - r7
            if (r5 != 0) goto L64
            if (r6 != 0) goto L64
            goto L50
        L64:
            if (r6 <= r5) goto L80
            int r5 = r3.position
            com.airbnb.epoxy.ModelState r6 = r3.pair
            int r6 = r6.position
            r10.move(r5, r6)
            com.airbnb.epoxy.ModelState r5 = r3.pair
            int r5 = r5.position
            r3.position = r5
            int r5 = r10.getNumMoves()
            r3.lastMoveOp = r5
            com.airbnb.epoxy.ModelState r3 = r9.getNextItemWithPair(r0)
            goto L34
        L80:
            com.airbnb.epoxy.ModelState r5 = r4.pair
            int r5 = r5.position
            int r6 = r4.position
            r10.move(r5, r6)
            com.airbnb.epoxy.ModelState r5 = r4.pair
            int r6 = r4.position
            r5.position = r6
            com.airbnb.epoxy.ModelState r4 = r4.pair
            int r5 = r10.getNumMoves()
            r4.lastMoveOp = r5
            goto Le
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.epoxy.DiffHelper.collectMoves(com.airbnb.epoxy.UpdateOpHelper):void");
    }

    private void updateItemPosition(ModelState modelState, List<UpdateOp> list) {
        int size = list.size();
        for (int i = modelState.lastMoveOp; i < size; i++) {
            UpdateOp updateOp = list.get(i);
            int i2 = updateOp.positionStart;
            int i3 = updateOp.itemCount;
            if (modelState.position > i2 && modelState.position <= i3) {
                modelState.position--;
            } else if (modelState.position < i2 && modelState.position >= i3) {
                modelState.position++;
            }
        }
        modelState.lastMoveOp = size;
    }

    private ModelState getNextItemWithPair(Iterator<ModelState> it) {
        ModelState modelState;
        loop0: while (true) {
            modelState = null;
            while (modelState == null && it.hasNext()) {
                modelState = it.next();
                if (modelState.pair == null) {
                    break;
                }
            }
        }
        return modelState;
    }
}
