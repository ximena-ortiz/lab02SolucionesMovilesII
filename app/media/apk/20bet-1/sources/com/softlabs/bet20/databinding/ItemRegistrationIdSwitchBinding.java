package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.FieldModel;
/* loaded from: classes6.dex */
public final class ItemRegistrationIdSwitchBinding implements ViewBinding {
    public final FieldModel fieldModel;
    public final SwitchMaterial idSwitch;
    public final LinearLayout idSwitchView;
    private final LinearLayout rootView;
    public final FrameLayout switchHolderView;

    private ItemRegistrationIdSwitchBinding(LinearLayout rootView, FieldModel fieldModel, SwitchMaterial idSwitch, LinearLayout idSwitchView, FrameLayout switchHolderView) {
        this.rootView = rootView;
        this.fieldModel = fieldModel;
        this.idSwitch = idSwitch;
        this.idSwitchView = idSwitchView;
        this.switchHolderView = switchHolderView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemRegistrationIdSwitchBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemRegistrationIdSwitchBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_registration_id_switch, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemRegistrationIdSwitchBinding bind(View rootView) {
        int i = R.id.fieldModel;
        FieldModel fieldModel = (FieldModel) ViewBindings.findChildViewById(rootView, R.id.fieldModel);
        if (fieldModel != null) {
            i = R.id.idSwitch;
            SwitchMaterial switchMaterial = (SwitchMaterial) ViewBindings.findChildViewById(rootView, R.id.idSwitch);
            if (switchMaterial != null) {
                LinearLayout linearLayout = (LinearLayout) rootView;
                i = R.id.switchHolderView;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.switchHolderView);
                if (frameLayout != null) {
                    return new ItemRegistrationIdSwitchBinding(linearLayout, fieldModel, switchMaterial, linearLayout, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
