package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewSystemKeyboardBinding implements ViewBinding {
    public final ImageView keyboardImg;
    private final RelativeLayout rootView;
    public final CheckBox systemCheckBox;
    public final TextView systemTextView;

    private ViewSystemKeyboardBinding(RelativeLayout rootView, ImageView keyboardImg, CheckBox systemCheckBox, TextView systemTextView) {
        this.rootView = rootView;
        this.keyboardImg = keyboardImg;
        this.systemCheckBox = systemCheckBox;
        this.systemTextView = systemTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ViewSystemKeyboardBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewSystemKeyboardBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_system_keyboard, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewSystemKeyboardBinding bind(View rootView) {
        int i = R.id.keyboardImg;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.keyboardImg);
        if (imageView != null) {
            i = R.id.systemCheckBox;
            CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(rootView, R.id.systemCheckBox);
            if (checkBox != null) {
                i = R.id.systemTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.systemTextView);
                if (textView != null) {
                    return new ViewSystemKeyboardBinding((RelativeLayout) rootView, imageView, checkBox, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
