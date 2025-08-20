package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class SignUpViewItemBinding implements ViewBinding {
    public final TextView registrationDescription;
    private final FrameLayout rootView;

    private SignUpViewItemBinding(FrameLayout rootView, TextView registrationDescription) {
        this.rootView = rootView;
        this.registrationDescription = registrationDescription;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static SignUpViewItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static SignUpViewItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.sign_up_view_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static SignUpViewItemBinding bind(View rootView) {
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.registrationDescription);
        if (textView != null) {
            return new SignUpViewItemBinding((FrameLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.registrationDescription)));
    }
}
