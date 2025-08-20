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
public final class ViewSnackbarWarningBinding implements ViewBinding {
    public final ImageView icon;
    public final LinearLayout root;
    private final LinearLayout rootView;
    public final TextView titleText;

    private ViewSnackbarWarningBinding(LinearLayout rootView, ImageView icon, LinearLayout root, TextView titleText) {
        this.rootView = rootView;
        this.icon = icon;
        this.root = root;
        this.titleText = titleText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewSnackbarWarningBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewSnackbarWarningBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_snackbar_warning, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewSnackbarWarningBinding bind(View rootView) {
        int i = R.id.icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) rootView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleText);
            if (textView != null) {
                return new ViewSnackbarWarningBinding(linearLayout, imageView, linearLayout, textView);
            }
            i = R.id.titleText;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
