package com.airbnb.epoxy;

import com.airbnb.epoxy.EpoxyModel;
/* loaded from: classes4.dex */
public interface OnModelVisibilityStateChangedListener<T extends EpoxyModel<V>, V> {
    void onVisibilityStateChanged(T t, V v, int i);
}
