package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewSnackbarBinding implements ViewBinding {
    public final TextView actionText;
    public final ImageView icon;
    public final RelativeLayout root;
    private final RelativeLayout rootView;
    public final TextView titleText;

    private ViewSnackbarBinding(RelativeLayout rootView, TextView actionText, ImageView icon, RelativeLayout root, TextView titleText) {
        this.rootView = rootView;
        this.actionText = actionText;
        this.icon = icon;
        this.root = root;
        this.titleText = titleText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ViewSnackbarBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewSnackbarBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_snackbar, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewSnackbarBinding bind(View rootView) {
        int i = R.id.actionText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.actionText);
        if (textView != null) {
            i = R.id.icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icon);
            if (imageView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) rootView;
                i = R.id.titleText;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleText);
                if (textView2 != null) {
                    return new ViewSnackbarBinding(relativeLayout, textView, imageView, relativeLayout, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
