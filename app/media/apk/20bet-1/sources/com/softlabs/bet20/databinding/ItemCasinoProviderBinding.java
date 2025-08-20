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
public final class ItemCasinoProviderBinding implements ViewBinding {
    public final ImageView checkbox;
    public final ImageView image;
    public final FrameLayout imageHolder;
    private final FrameLayout rootView;
    public final TextView textView;

    private ItemCasinoProviderBinding(FrameLayout rootView, ImageView checkbox, ImageView image, FrameLayout imageHolder, TextView textView) {
        this.rootView = rootView;
        this.checkbox = checkbox;
        this.image = image;
        this.imageHolder = imageHolder;
        this.textView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemCasinoProviderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCasinoProviderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_casino_provider, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemCasinoProviderBinding bind(View rootView) {
        int i = R.id.checkbox;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.checkbox);
        if (imageView != null) {
            i = R.id.image;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image);
            if (imageView2 != null) {
                i = R.id.imageHolder;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.imageHolder);
                if (frameLayout != null) {
                    i = R.id.textView;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.textView);
                    if (textView != null) {
                        return new ItemCasinoProviderBinding((FrameLayout) rootView, imageView, imageView2, frameLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
