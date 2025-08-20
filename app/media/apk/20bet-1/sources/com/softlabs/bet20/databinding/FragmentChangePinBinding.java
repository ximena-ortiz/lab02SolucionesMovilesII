package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.features.start.pin.presentation.PinView;
/* loaded from: classes6.dex */
public final class FragmentChangePinBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final PinView pinView;
    private final LinearLayout rootView;

    private FragmentChangePinBinding(LinearLayout rootView, CustomActionBar actionBar, PinView pinView) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.pinView = pinView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentChangePinBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentChangePinBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_change_pin, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentChangePinBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.pinView;
            PinView pinView = (PinView) ViewBindings.findChildViewById(rootView, R.id.pinView);
            if (pinView != null) {
                return new FragmentChangePinBinding((LinearLayout) rootView, customActionBar, pinView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
