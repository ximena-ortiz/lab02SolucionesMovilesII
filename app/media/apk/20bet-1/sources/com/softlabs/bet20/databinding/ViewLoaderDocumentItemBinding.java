package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
/* loaded from: classes6.dex */
public final class ViewLoaderDocumentItemBinding implements ViewBinding {
    public final LoaderView loaderView;
    private final ConstraintLayout rootView;

    private ViewLoaderDocumentItemBinding(ConstraintLayout rootView, LoaderView loaderView) {
        this.rootView = rootView;
        this.loaderView = loaderView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewLoaderDocumentItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewLoaderDocumentItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_loader_document_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewLoaderDocumentItemBinding bind(View rootView) {
        LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loader_view);
        if (loaderView != null) {
            return new ViewLoaderDocumentItemBinding((ConstraintLayout) rootView, loaderView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.loader_view)));
    }
}
