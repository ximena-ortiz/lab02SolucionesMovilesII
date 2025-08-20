package com.airbnb.epoxy;

import android.widget.CompoundButton;
import com.airbnb.epoxy.EpoxyModel;
/* loaded from: classes4.dex */
public interface OnModelCheckedChangeListener<T extends EpoxyModel<?>, V> {
    void onChecked(T t, V v, CompoundButton compoundButton, boolean z, int i);
}
