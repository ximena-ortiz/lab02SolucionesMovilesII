package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemCurrencyBinding implements ViewBinding {
    public final TextView codeText;
    public final ImageView currencyImage;
    public final TextView currencyText;
    public final FrameLayout imageHolder;
    private final ConstraintLayout rootView;
    public final View spacer;
    public final View spacer2;
    public final View viewHolder;

    private ItemCurrencyBinding(ConstraintLayout rootView, TextView codeText, ImageView currencyImage, TextView currencyText, FrameLayout imageHolder, View spacer, View spacer2, View viewHolder) {
        this.rootView = rootView;
        this.codeText = codeText;
        this.currencyImage = currencyImage;
        this.currencyText = currencyText;
        this.imageHolder = imageHolder;
        this.spacer = spacer;
        this.spacer2 = spacer2;
        this.viewHolder = viewHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemCurrencyBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCurrencyBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_currency, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemCurrencyBinding bind(View rootView) {
        int i = R.id.codeText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.codeText);
        if (textView != null) {
            i = R.id.currencyImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.currencyImage);
            if (imageView != null) {
                i = R.id.currencyText;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.currencyText);
                if (textView2 != null) {
                    i = R.id.imageHolder;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.imageHolder);
                    if (frameLayout != null) {
                        i = R.id.spacer;
                        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.spacer);
                        if (findChildViewById != null) {
                            i = R.id.spacer2;
                            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.spacer2);
                            if (findChildViewById2 != null) {
                                i = R.id.viewHolder;
                                View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.viewHolder);
                                if (findChildViewById3 != null) {
                                    return new ItemCurrencyBinding((ConstraintLayout) rootView, textView, imageView, textView2, frameLayout, findChildViewById, findChildViewById2, findChildViewById3);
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
