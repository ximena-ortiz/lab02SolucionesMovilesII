package com.airbnb.epoxy;

import com.airbnb.epoxy.ModelList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class ControllerModelList extends ModelList {
    private static final ModelList.ModelListObserver OBSERVER = new ModelList.ModelListObserver() { // from class: com.airbnb.epoxy.ControllerModelList.1
        @Override // com.airbnb.epoxy.ModelList.ModelListObserver
        public void onItemRangeInserted(int i, int i2) {
            throw new IllegalStateException("Models cannot be changed once they are added to the controller");
        }

        @Override // com.airbnb.epoxy.ModelList.ModelListObserver
        public void onItemRangeRemoved(int i, int i2) {
            throw new IllegalStateException("Models cannot be changed once they are added to the controller");
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public ControllerModelList(int i) {
        super(i);
        pauseNotifications();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void freeze() {
        setObserver(OBSERVER);
        resumeNotifications();
    }
}
