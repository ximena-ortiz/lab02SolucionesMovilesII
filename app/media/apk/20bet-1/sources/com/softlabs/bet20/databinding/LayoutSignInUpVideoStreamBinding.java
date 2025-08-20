package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class LayoutSignInUpVideoStreamBinding implements ViewBinding {
    public final AppCompatButton btnSignIn;
    public final AppCompatButton btnSignUp;
    private final CardView rootView;
    public final TextView subtitle;
    public final TextView title;

    private LayoutSignInUpVideoStreamBinding(CardView rootView, AppCompatButton btnSignIn, AppCompatButton btnSignUp, TextView subtitle, TextView title) {
        this.rootView = rootView;
        this.btnSignIn = btnSignIn;
        this.btnSignUp = btnSignUp;
        this.subtitle = subtitle;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static LayoutSignInUpVideoStreamBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutSignInUpVideoStreamBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_sign_in_up_video_stream, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutSignInUpVideoStreamBinding bind(View rootView) {
        int i = R.id.btnSignIn;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.btnSignIn);
        if (appCompatButton != null) {
            i = R.id.btnSignUp;
            AppCompatButton appCompatButton2 = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.btnSignUp);
            if (appCompatButton2 != null) {
                i = R.id.subtitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitle);
                if (textView != null) {
                    i = R.id.title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                    if (textView2 != null) {
                        return new LayoutSignInUpVideoStreamBinding((CardView) rootView, appCompatButton, appCompatButton2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
