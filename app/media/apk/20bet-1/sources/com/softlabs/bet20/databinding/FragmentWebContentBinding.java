package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.customViews.EmptyDataView;
import com.softlabs.bet20.architecture.core.view.customViews.ZeroInsetsConstraintLayout;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
/* loaded from: classes6.dex */
public final class FragmentWebContentBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final View authContainer;
    public final EmptyDataView errorView;
    public final FrameLayout progressBar;
    private final ZeroInsetsConstraintLayout rootView;
    public final AppCompatButton signInBtn;
    public final GreenButtonView signUpBtn;
    public final LinearLayout signView;
    public final WebView webView;

    private FragmentWebContentBinding(ZeroInsetsConstraintLayout rootView, CustomActionBar actionBar, View authContainer, EmptyDataView errorView, FrameLayout progressBar, AppCompatButton signInBtn, GreenButtonView signUpBtn, LinearLayout signView, WebView webView) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.authContainer = authContainer;
        this.errorView = errorView;
        this.progressBar = progressBar;
        this.signInBtn = signInBtn;
        this.signUpBtn = signUpBtn;
        this.signView = signView;
        this.webView = webView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ZeroInsetsConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentWebContentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentWebContentBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_web_content, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentWebContentBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.authContainer;
            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.authContainer);
            if (findChildViewById != null) {
                i = R.id.errorView;
                EmptyDataView emptyDataView = (EmptyDataView) ViewBindings.findChildViewById(rootView, R.id.errorView);
                if (emptyDataView != null) {
                    i = R.id.progressBar;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.progressBar);
                    if (frameLayout != null) {
                        i = R.id.signInBtn;
                        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.signInBtn);
                        if (appCompatButton != null) {
                            i = R.id.signUpBtn;
                            GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.signUpBtn);
                            if (greenButtonView != null) {
                                i = R.id.signView;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.signView);
                                if (linearLayout != null) {
                                    i = R.id.webView;
                                    WebView webView = (WebView) ViewBindings.findChildViewById(rootView, R.id.webView);
                                    if (webView != null) {
                                        return new FragmentWebContentBinding((ZeroInsetsConstraintLayout) rootView, customActionBar, findChildViewById, emptyDataView, frameLayout, appCompatButton, greenButtonView, linearLayout, webView);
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
