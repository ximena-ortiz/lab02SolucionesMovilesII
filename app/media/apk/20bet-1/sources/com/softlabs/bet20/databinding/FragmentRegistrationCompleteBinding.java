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
public final class FragmentRegistrationCompleteBinding implements ViewBinding {
    public final TextView internetText;
    public final Button laterButton;
    private final FrameLayout rootView;
    public final AppCompatButton startButton;
    public final TextView subTitle;
    public final TextView title;

    private FragmentRegistrationCompleteBinding(FrameLayout rootView, TextView internetText, Button laterButton, AppCompatButton startButton, TextView subTitle, TextView title) {
        this.rootView = rootView;
        this.internetText = internetText;
        this.laterButton = laterButton;
        this.startButton = startButton;
        this.subTitle = subTitle;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentRegistrationCompleteBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentRegistrationCompleteBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_registration_complete, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentRegistrationCompleteBinding bind(View rootView) {
        int i = R.id.internetText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
        if (textView != null) {
            i = R.id.laterButton;
            Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.laterButton);
            if (button != null) {
                i = R.id.startButton;
                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.startButton);
                if (appCompatButton != null) {
                    i = R.id.subTitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.subTitle);
                    if (textView2 != null) {
                        i = R.id.title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                        if (textView3 != null) {
                            return new FragmentRegistrationCompleteBinding((FrameLayout) rootView, textView, button, appCompatButton, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
