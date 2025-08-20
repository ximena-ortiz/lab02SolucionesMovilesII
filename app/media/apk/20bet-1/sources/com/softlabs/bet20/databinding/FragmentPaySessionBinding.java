package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.customViews.EmptyDataView;
import com.softlabs.bet20.architecture.core.view.customViews.ZeroInsetsConstraintLayout;
/* loaded from: classes6.dex */
public final class FragmentPaySessionBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final EmptyDataView errorView;
    public final FrameLayout progressBar;
    private final ZeroInsetsConstraintLayout rootView;

    private FragmentPaySessionBinding(ZeroInsetsConstraintLayout rootView, CustomActionBar actionBar, EmptyDataView errorView, FrameLayout progressBar) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.errorView = errorView;
        this.progressBar = progressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ZeroInsetsConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentPaySessionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentPaySessionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_pay_session, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentPaySessionBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.errorView;
            EmptyDataView emptyDataView = (EmptyDataView) ViewBindings.findChildViewById(rootView, R.id.errorView);
            if (emptyDataView != null) {
                i = R.id.progressBar;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.progressBar);
                if (frameLayout != null) {
                    return new FragmentPaySessionBinding((ZeroInsetsConstraintLayout) rootView, customActionBar, emptyDataView, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
