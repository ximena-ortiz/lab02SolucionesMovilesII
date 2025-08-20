package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewAuthEmailBinding implements ViewBinding {
    public final ImageView authIconEmail;
    private final LinearLayout rootView;
    public final TextView textViewEmail;

    private ViewAuthEmailBinding(LinearLayout rootView, ImageView authIconEmail, TextView textViewEmail) {
        this.rootView = rootView;
        this.authIconEmail = authIconEmail;
        this.textViewEmail = textViewEmail;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewAuthEmailBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewAuthEmailBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_auth_email, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewAuthEmailBinding bind(View rootView) {
        int i = R.id.authIconEmail;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.authIconEmail);
        if (imageView != null) {
            i = R.id.textViewEmail;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.textViewEmail);
            if (textView != null) {
                return new ViewAuthEmailBinding((LinearLayout) rootView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
