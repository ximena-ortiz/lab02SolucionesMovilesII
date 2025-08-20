package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class DialogLoginErrorBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final AppCompatButton tryAgainButton;

    private DialogLoginErrorBinding(LinearLayout rootView, AppCompatButton tryAgainButton) {
        this.rootView = rootView;
        this.tryAgainButton = tryAgainButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogLoginErrorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogLoginErrorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_login_error, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogLoginErrorBinding bind(View rootView) {
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.tryAgainButton);
        if (appCompatButton != null) {
            return new DialogLoginErrorBinding((LinearLayout) rootView, appCompatButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.tryAgainButton)));
    }
}
