package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.chip.ChipGroup;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewCasinoChipGroupBinding implements ViewBinding {
    public final ChipGroup chipGroup;
    private final ChipGroup rootView;

    private ViewCasinoChipGroupBinding(ChipGroup rootView, ChipGroup chipGroup) {
        this.rootView = rootView;
        this.chipGroup = chipGroup;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ChipGroup getRoot() {
        return this.rootView;
    }

    public static ViewCasinoChipGroupBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCasinoChipGroupBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_casino_chip_group, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewCasinoChipGroupBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        ChipGroup chipGroup = (ChipGroup) rootView;
        return new ViewCasinoChipGroupBinding(chipGroup, chipGroup);
    }
}
