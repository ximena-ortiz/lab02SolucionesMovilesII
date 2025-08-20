package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewParent;
/* loaded from: classes4.dex */
public abstract class EpoxyHolder {
    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void bindView(View view);

    public EpoxyHolder(ViewParent viewParent) {
        this();
    }

    public EpoxyHolder() {
    }
}
