package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
/* loaded from: classes6.dex */
public final class FragmentKeyboardTypeBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final TextView infoView;
    private final RelativeLayout rootView;
    public final AppCompatButton saveBtn;
    public final ViewSystemKeyboardBinding systemKeyboard;
    public final ViewTwoRowsKeyboardBinding twoRowsKeyboard;

    private FragmentKeyboardTypeBinding(RelativeLayout rootView, CustomActionBar actionBar, TextView infoView, AppCompatButton saveBtn, ViewSystemKeyboardBinding systemKeyboard, ViewTwoRowsKeyboardBinding twoRowsKeyboard) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.infoView = infoView;
        this.saveBtn = saveBtn;
        this.systemKeyboard = systemKeyboard;
        this.twoRowsKeyboard = twoRowsKeyboard;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentKeyboardTypeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentKeyboardTypeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_keyboard_type, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentKeyboardTypeBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.infoView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.infoView);
            if (textView != null) {
                i = R.id.saveBtn;
                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.saveBtn);
                if (appCompatButton != null) {
                    i = R.id.systemKeyboard;
                    View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.systemKeyboard);
                    if (findChildViewById != null) {
                        ViewSystemKeyboardBinding bind = ViewSystemKeyboardBinding.bind(findChildViewById);
                        i = R.id.twoRowsKeyboard;
                        View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.twoRowsKeyboard);
                        if (findChildViewById2 != null) {
                            return new FragmentKeyboardTypeBinding((RelativeLayout) rootView, customActionBar, textView, appCompatButton, bind, ViewTwoRowsKeyboardBinding.bind(findChildViewById2));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
