package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class DialogNotificationsBinding implements ViewBinding {
    public final Button cancelButton;
    private final LinearLayout rootView;
    public final AppCompatButton settingsButton;

    private DialogNotificationsBinding(LinearLayout rootView, Button cancelButton, AppCompatButton settingsButton) {
        this.rootView = rootView;
        this.cancelButton = cancelButton;
        this.settingsButton = settingsButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogNotificationsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogNotificationsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_notifications, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogNotificationsBinding bind(View rootView) {
        int i = R.id.cancelButton;
        Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.cancelButton);
        if (button != null) {
            i = R.id.settingsButton;
            AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.settingsButton);
            if (appCompatButton != null) {
                return new DialogNotificationsBinding((LinearLayout) rootView, button, appCompatButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
