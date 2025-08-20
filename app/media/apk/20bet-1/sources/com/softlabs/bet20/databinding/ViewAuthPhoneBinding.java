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
public final class ViewAuthPhoneBinding implements ViewBinding {
    public final ImageView authIconPhone;
    private final LinearLayout rootView;
    public final TextView textViewPhone;

    private ViewAuthPhoneBinding(LinearLayout rootView, ImageView authIconPhone, TextView textViewPhone) {
        this.rootView = rootView;
        this.authIconPhone = authIconPhone;
        this.textViewPhone = textViewPhone;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewAuthPhoneBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewAuthPhoneBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_auth_phone, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewAuthPhoneBinding bind(View rootView) {
        int i = R.id.authIconPhone;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.authIconPhone);
        if (imageView != null) {
            i = R.id.textViewPhone;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.textViewPhone);
            if (textView != null) {
                return new ViewAuthPhoneBinding((LinearLayout) rootView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
