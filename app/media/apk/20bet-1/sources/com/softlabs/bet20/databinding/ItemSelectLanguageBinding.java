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
public final class ItemSelectLanguageBinding implements ViewBinding {
    public final ImageView checkbox;
    public final TextView codeText;
    public final ImageView countryImage;
    public final ImageView countryImageReg;
    public final TextView countryText;
    public final FrameLayout imageHolder;
    public final ConstraintLayout rootView;
    private final ConstraintLayout rootView_;

    private ItemSelectLanguageBinding(ConstraintLayout rootView_, ImageView checkbox, TextView codeText, ImageView countryImage, ImageView countryImageReg, TextView countryText, FrameLayout imageHolder, ConstraintLayout rootView) {
        this.rootView_ = rootView_;
        this.checkbox = checkbox;
        this.codeText = codeText;
        this.countryImage = countryImage;
        this.countryImageReg = countryImageReg;
        this.countryText = countryText;
        this.imageHolder = imageHolder;
        this.rootView = rootView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView_;
    }

    public static ItemSelectLanguageBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemSelectLanguageBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_select_language, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemSelectLanguageBinding bind(View rootView) {
        int i = R.id.checkbox;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.checkbox);
        if (imageView != null) {
            i = R.id.codeText;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.codeText);
            if (textView != null) {
                i = R.id.countryImage;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.countryImage);
                if (imageView2 != null) {
                    i = R.id.countryImageReg;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.countryImageReg);
                    if (imageView3 != null) {
                        i = R.id.countryText;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.countryText);
                        if (textView2 != null) {
                            i = R.id.imageHolder;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.imageHolder);
                            if (frameLayout != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                                return new ItemSelectLanguageBinding(constraintLayout, imageView, textView, imageView2, imageView3, textView2, frameLayout, constraintLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
