package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FieldUserInfoBinding implements ViewBinding {
    public final FrameLayout actionHolder;
    public final TextView hint;
    public final TextView inputError;
    public final FrameLayout inputHolder;
    public final TextInputLayout inputLayout;
    public final TextInputEditText inputText;
    private final LinearLayout rootView;
    public final View spacer;
    public final TextView text;
    public final LinearLayout textHolder;
    public final TextView upperHint;

    private FieldUserInfoBinding(LinearLayout rootView, FrameLayout actionHolder, TextView hint, TextView inputError, FrameLayout inputHolder, TextInputLayout inputLayout, TextInputEditText inputText, View spacer, TextView text, LinearLayout textHolder, TextView upperHint) {
        this.rootView = rootView;
        this.actionHolder = actionHolder;
        this.hint = hint;
        this.inputError = inputError;
        this.inputHolder = inputHolder;
        this.inputLayout = inputLayout;
        this.inputText = inputText;
        this.spacer = spacer;
        this.text = text;
        this.textHolder = textHolder;
        this.upperHint = upperHint;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FieldUserInfoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FieldUserInfoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.field_user_info, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FieldUserInfoBinding bind(View rootView) {
        int i = R.id.actionHolder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.actionHolder);
        if (frameLayout != null) {
            i = R.id.hint;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.hint);
            if (textView != null) {
                i = R.id.inputError;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.inputError);
                if (textView2 != null) {
                    i = R.id.inputHolder;
                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.inputHolder);
                    if (frameLayout2 != null) {
                        i = R.id.inputLayout;
                        TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, R.id.inputLayout);
                        if (textInputLayout != null) {
                            i = R.id.inputText;
                            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, R.id.inputText);
                            if (textInputEditText != null) {
                                i = R.id.spacer;
                                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.spacer);
                                if (findChildViewById != null) {
                                    i = R.id.text;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.text);
                                    if (textView3 != null) {
                                        i = R.id.textHolder;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.textHolder);
                                        if (linearLayout != null) {
                                            i = R.id.upperHint;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.upperHint);
                                            if (textView4 != null) {
                                                return new FieldUserInfoBinding((LinearLayout) rootView, frameLayout, textView, textView2, frameLayout2, textInputLayout, textInputEditText, findChildViewById, textView3, linearLayout, textView4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
