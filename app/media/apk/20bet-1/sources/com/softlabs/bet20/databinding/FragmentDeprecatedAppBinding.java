package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FragmentDeprecatedAppBinding implements ViewBinding {
    public final AppCompatButton buttonToUpdateApp;
    public final ProgressBar progressBarUpdating;
    private final ConstraintLayout rootView;
    public final ItemOfUpdateLayoutBinding topOfLayout;

    private FragmentDeprecatedAppBinding(ConstraintLayout rootView, AppCompatButton buttonToUpdateApp, ProgressBar progressBarUpdating, ItemOfUpdateLayoutBinding topOfLayout) {
        this.rootView = rootView;
        this.buttonToUpdateApp = buttonToUpdateApp;
        this.progressBarUpdating = progressBarUpdating;
        this.topOfLayout = topOfLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDeprecatedAppBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentDeprecatedAppBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_deprecated_app, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentDeprecatedAppBinding bind(View rootView) {
        int i = R.id.buttonToUpdateApp;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.buttonToUpdateApp);
        if (appCompatButton != null) {
            i = R.id.progressBarUpdating;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progressBarUpdating);
            if (progressBar != null) {
                i = R.id.topOfLayout;
                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.topOfLayout);
                if (findChildViewById != null) {
                    return new FragmentDeprecatedAppBinding((ConstraintLayout) rootView, appCompatButton, progressBar, ItemOfUpdateLayoutBinding.bind(findChildViewById));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
