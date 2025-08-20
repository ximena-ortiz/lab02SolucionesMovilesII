package com.airbnb.epoxy;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
class UpdateOpHelper {
    private UpdateOp lastOp;
    private int numInsertionBatches;
    private int numInsertions;
    private int numRemovalBatches;
    private int numRemovals;
    final List<UpdateOp> opList = new ArrayList();
    final List<UpdateOp> moves = new ArrayList();

    void reset() {
        this.opList.clear();
        this.moves.clear();
        this.lastOp = null;
        this.numInsertions = 0;
        this.numInsertionBatches = 0;
        this.numRemovals = 0;
        this.numRemovalBatches = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void add(int i) {
        add(i, 1);
    }

    void add(int i, int i2) {
        this.numInsertions += i2;
        if (isLastOp(0) && (this.lastOp.contains(i) || this.lastOp.positionEnd() == i)) {
            addItemsToLastOperation(i2, null);
            return;
        }
        this.numInsertionBatches++;
        addNewOperation(0, i, i2);
    }

    void update(int i) {
        update(i, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void update(int i, EpoxyModel<?> epoxyModel) {
        if (isLastOp(2)) {
            if (this.lastOp.positionStart == i + 1) {
                addItemsToLastOperation(1, epoxyModel);
                this.lastOp.positionStart = i;
                return;
            } else if (this.lastOp.positionEnd() == i) {
                addItemsToLastOperation(1, epoxyModel);
                return;
            } else if (this.lastOp.contains(i)) {
                addItemsToLastOperation(0, epoxyModel);
                return;
            } else {
                addNewOperation(2, i, 1, epoxyModel);
                return;
            }
        }
        addNewOperation(2, i, 1, epoxyModel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void remove(int i) {
        remove(i, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void remove(int r4, int r5) {
        /*
            r3 = this;
            int r0 = r3.numRemovals
            int r0 = r0 + r5
            r3.numRemovals = r0
            r0 = 1
            boolean r1 = r3.isLastOp(r0)
            if (r1 == 0) goto L29
            com.airbnb.epoxy.UpdateOp r1 = r3.lastOp
            int r1 = r1.positionStart
            if (r1 != r4) goto L14
        L12:
            r1 = r0
            goto L2a
        L14:
            com.airbnb.epoxy.UpdateOp r1 = r3.lastOp
            boolean r1 = r1.isAfter(r4)
            if (r1 == 0) goto L29
            int r1 = r4 + r5
            com.airbnb.epoxy.UpdateOp r2 = r3.lastOp
            int r2 = r2.positionStart
            if (r1 < r2) goto L29
            com.airbnb.epoxy.UpdateOp r1 = r3.lastOp
            r1.positionStart = r4
            goto L12
        L29:
            r1 = 0
        L2a:
            if (r1 == 0) goto L31
            r4 = 0
            r3.addItemsToLastOperation(r5, r4)
            goto L39
        L31:
            int r1 = r3.numRemovalBatches
            int r1 = r1 + r0
            r3.numRemovalBatches = r1
            r3.addNewOperation(r0, r4, r5)
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.epoxy.UpdateOpHelper.remove(int, int):void");
    }

    private boolean isLastOp(int i) {
        UpdateOp updateOp = this.lastOp;
        return updateOp != null && updateOp.type == i;
    }

    private void addNewOperation(int i, int i2, int i3) {
        addNewOperation(i, i2, i3, null);
    }

    private void addNewOperation(int i, int i2, int i3, EpoxyModel<?> epoxyModel) {
        UpdateOp instance = UpdateOp.instance(i, i2, i3, epoxyModel);
        this.lastOp = instance;
        this.opList.add(instance);
    }

    private void addItemsToLastOperation(int i, EpoxyModel<?> epoxyModel) {
        this.lastOp.itemCount += i;
        this.lastOp.addPayload(epoxyModel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void move(int i, int i2) {
        this.lastOp = null;
        UpdateOp instance = UpdateOp.instance(3, i, i2, null);
        this.opList.add(instance);
        this.moves.add(instance);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNumRemovals() {
        return this.numRemovals;
    }

    boolean hasRemovals() {
        return this.numRemovals > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNumInsertions() {
        return this.numInsertions;
    }

    boolean hasInsertions() {
        return this.numInsertions > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNumMoves() {
        return this.moves.size();
    }

    int getNumInsertionBatches() {
        return this.numInsertionBatches;
    }

    int getNumRemovalBatches() {
        return this.numRemovalBatches;
    }
}
