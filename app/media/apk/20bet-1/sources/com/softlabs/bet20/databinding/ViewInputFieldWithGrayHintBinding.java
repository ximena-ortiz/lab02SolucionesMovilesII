package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewInputFieldWithGrayHintBinding implements ViewBinding {
    public final TextInputEditText input;
    public final TextInputLayout inputLayout;
    private final LinearLayout rootView;

    private ViewInputFieldWithGrayHintBinding(LinearLayout rootView, TextInputEditText input, TextInputLayout inputLayout) {
        this.rootView = rootView;
        this.input = input;
        this.inputLayout = inputLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewInputFieldWithGrayHintBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewInputFieldWithGrayHintBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_input_field_with_gray_hint, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewInputFieldWithGrayHintBinding bind(View rootView) {
        int i = R.id.input;
        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.input);
        if (textInputEditText != null) {
            i = R.id.inputLayout;
            TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.inputLayout);
            if (textInputLayout != null) {
                return new ViewInputFieldWithGrayHintBinding((LinearLayout) rootView, textInputEditText, textInputLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
