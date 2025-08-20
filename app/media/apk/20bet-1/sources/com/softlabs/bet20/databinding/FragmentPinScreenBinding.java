package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.start.pin.presentation.PinView;
/* loaded from: classes6.dex */
public final class FragmentPinScreenBinding implements ViewBinding {
    public final ConstraintLayout background;
    public final TextView internetText;
    public final PinView pinView;
    private final ConstraintLayout rootView;
    public final TextView signOutButton;

    private FragmentPinScreenBinding(ConstraintLayout rootView, ConstraintLayout background, TextView internetText, PinView pinView, TextView signOutButton) {
        this.rootView = rootView;
        this.background = background;
        this.internetText = internetText;
        this.pinView = pinView;
        this.signOutButton = signOutButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentPinScreenBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentPinScreenBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_pin_screen, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentPinScreenBinding bind(View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i = R.id.internetText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
        if (textView != null) {
            i = R.id.pinView;
            PinView pinView = (PinView) ViewBindings.findChildViewById(rootView, R.id.pinView);
            if (pinView != null) {
                i = R.id.signOutButton;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.signOutButton);
                if (textView2 != null) {
                    return new FragmentPinScreenBinding(constraintLayout, constraintLayout, textView, pinView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
