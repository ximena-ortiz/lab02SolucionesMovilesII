package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
/* loaded from: classes6.dex */
public final class ItemRegistrationButtonBinding implements ViewBinding {
    public final GreenButtonView registrationButton;
    private final LinearLayout rootView;
    public final Space space;

    private ItemRegistrationButtonBinding(LinearLayout rootView, GreenButtonView registrationButton, Space space) {
        this.rootView = rootView;
        this.registrationButton = registrationButton;
        this.space = space;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemRegistrationButtonBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemRegistrationButtonBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_registration_button, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemRegistrationButtonBinding bind(View rootView) {
        int i = R.id.registrationButton;
        GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.registrationButton);
        if (greenButtonView != null) {
            i = R.id.space;
            Space space = (Space) ViewBindings.findChildViewById(rootView, R.id.space);
            if (space != null) {
                return new ItemRegistrationButtonBinding((LinearLayout) rootView, greenButtonView, space);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
