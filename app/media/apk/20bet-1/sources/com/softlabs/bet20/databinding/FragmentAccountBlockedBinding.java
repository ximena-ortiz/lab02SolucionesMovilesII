package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FragmentAccountBlockedBinding implements ViewBinding {
    public final Button additionalActionButton;
    public final TextView internetText;
    public final AppCompatButton mainActionButton;
    private final FrameLayout rootView;

    private FragmentAccountBlockedBinding(FrameLayout rootView, Button additionalActionButton, TextView internetText, AppCompatButton mainActionButton) {
        this.rootView = rootView;
        this.additionalActionButton = additionalActionButton;
        this.internetText = internetText;
        this.mainActionButton = mainActionButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentAccountBlockedBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentAccountBlockedBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_account_blocked, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentAccountBlockedBinding bind(View rootView) {
        int i = R.id.additionalActionButton;
        Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.additionalActionButton);
        if (button != null) {
            i = R.id.internetText;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
            if (textView != null) {
                i = R.id.mainActionButton;
                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.mainActionButton);
                if (appCompatButton != null) {
                    return new FragmentAccountBlockedBinding((FrameLayout) rootView, button, textView, appCompatButton);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
