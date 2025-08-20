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
public final class DialogDeleteBetBinding implements ViewBinding {
    public final Button noButton;
    private final LinearLayout rootView;
    public final AppCompatButton yesButton;

    private DialogDeleteBetBinding(LinearLayout rootView, Button noButton, AppCompatButton yesButton) {
        this.rootView = rootView;
        this.noButton = noButton;
        this.yesButton = yesButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogDeleteBetBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogDeleteBetBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_delete_bet, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogDeleteBetBinding bind(View rootView) {
        int i = R.id.noButton;
        Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.noButton);
        if (button != null) {
            i = R.id.yesButton;
            AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.yesButton);
            if (appCompatButton != null) {
                return new DialogDeleteBetBinding((LinearLayout) rootView, button, appCompatButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
