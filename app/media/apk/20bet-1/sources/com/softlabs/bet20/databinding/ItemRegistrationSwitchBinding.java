package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemRegistrationSwitchBinding implements ViewBinding {
    public final SwitchMaterial promotionSwitch;
    public final FrameLayout promotionView;
    private final FrameLayout rootView;

    private ItemRegistrationSwitchBinding(FrameLayout rootView, SwitchMaterial promotionSwitch, FrameLayout promotionView) {
        this.rootView = rootView;
        this.promotionSwitch = promotionSwitch;
        this.promotionView = promotionView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemRegistrationSwitchBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemRegistrationSwitchBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_registration_switch, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemRegistrationSwitchBinding bind(View rootView) {
        SwitchMaterial switchMaterial = (SwitchMaterial) ViewBindings.findChildViewById(rootView, R.id.promotionSwitch);
        if (switchMaterial != null) {
            FrameLayout frameLayout = (FrameLayout) rootView;
            return new ItemRegistrationSwitchBinding(frameLayout, switchMaterial, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.promotionSwitch)));
    }
}
