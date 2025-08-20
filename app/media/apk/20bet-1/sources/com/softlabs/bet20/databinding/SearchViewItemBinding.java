package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class SearchViewItemBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final TextView search;
    public final ImageView searchImage;

    private SearchViewItemBinding(FrameLayout rootView, TextView search, ImageView searchImage) {
        this.rootView = rootView;
        this.search = search;
        this.searchImage = searchImage;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static SearchViewItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static SearchViewItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.search_view_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static SearchViewItemBinding bind(View rootView) {
        int i = R.id.search;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.search);
        if (textView != null) {
            i = R.id.searchImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.searchImage);
            if (imageView != null) {
                return new SearchViewItemBinding((FrameLayout) rootView, textView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
