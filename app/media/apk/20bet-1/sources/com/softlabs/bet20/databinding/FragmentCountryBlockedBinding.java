package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FragmentCountryBlockedBinding implements ViewBinding {
    public final AppCompatButton authButton;
    public final Button guestButton;
    private final FrameLayout rootView;

    private FragmentCountryBlockedBinding(FrameLayout rootView, AppCompatButton authButton, Button guestButton) {
        this.rootView = rootView;
        this.authButton = authButton;
        this.guestButton = guestButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCountryBlockedBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCountryBlockedBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_country_blocked, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentCountryBlockedBinding bind(View rootView) {
        int i = R.id.authButton;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.authButton);
        if (appCompatButton != null) {
            i = R.id.guestButton;
            Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.guestButton);
            if (button != null) {
                return new FragmentCountryBlockedBinding((FrameLayout) rootView, appCompatButton, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
