package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
/* loaded from: classes6.dex */
public final class DialogNoPermissionBinding implements ViewBinding {
    public final Button closeButton;
    public final TextView descriptionText;
    public final TextView mainText;
    private final LinearLayout rootView;
    public final GreenButtonView settingButton;

    private DialogNoPermissionBinding(LinearLayout rootView, Button closeButton, TextView descriptionText, TextView mainText, GreenButtonView settingButton) {
        this.rootView = rootView;
        this.closeButton = closeButton;
        this.descriptionText = descriptionText;
        this.mainText = mainText;
        this.settingButton = settingButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogNoPermissionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogNoPermissionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_no_permission, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogNoPermissionBinding bind(View rootView) {
        int i = R.id.closeButton;
        Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.closeButton);
        if (button != null) {
            i = R.id.descriptionText;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.descriptionText);
            if (textView != null) {
                i = R.id.mainText;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.mainText);
                if (textView2 != null) {
                    i = R.id.settingButton;
                    GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.settingButton);
                    if (greenButtonView != null) {
                        return new DialogNoPermissionBinding((LinearLayout) rootView, button, textView, textView2, greenButtonView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
