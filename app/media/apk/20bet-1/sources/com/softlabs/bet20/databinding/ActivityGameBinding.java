package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMH;
/* loaded from: classes6.dex */
public final class ActivityGameBinding implements ViewBinding {
    public final PlaceHolderModelMH placeHolder;
    public final ProgressBar progressBar;
    private final FrameLayout rootView;
    public final WebView webView;

    private ActivityGameBinding(FrameLayout rootView, PlaceHolderModelMH placeHolder, ProgressBar progressBar, WebView webView) {
        this.rootView = rootView;
        this.placeHolder = placeHolder;
        this.progressBar = progressBar;
        this.webView = webView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ActivityGameBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityGameBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_game, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityGameBinding bind(View rootView) {
        int i = R.id.placeHolder;
        PlaceHolderModelMH placeHolderModelMH = (PlaceHolderModelMH) ViewBindings.findChildViewById(rootView, R.id.placeHolder);
        if (placeHolderModelMH != null) {
            i = R.id.progressBar;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progressBar);
            if (progressBar != null) {
                i = R.id.webView;
                WebView webView = (WebView) ViewBindings.findChildViewById(rootView, R.id.webView);
                if (webView != null) {
                    return new ActivityGameBinding((FrameLayout) rootView, placeHolderModelMH, progressBar, webView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
