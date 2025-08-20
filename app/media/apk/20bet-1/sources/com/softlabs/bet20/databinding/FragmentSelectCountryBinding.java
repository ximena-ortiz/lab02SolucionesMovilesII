package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FragmentSelectCountryBinding implements ViewBinding {
    public final ImageView backImageView;
    public final TextView internetText;
    public final EpoxyRecyclerView recyclerView;
    private final FrameLayout rootView;
    public final EditText search;
    public final ImageView searchImage;
    public final Guideline statusBarLine;
    public final TextView titleTextView;

    private FragmentSelectCountryBinding(FrameLayout rootView, ImageView backImageView, TextView internetText, EpoxyRecyclerView recyclerView, EditText search, ImageView searchImage, Guideline statusBarLine, TextView titleTextView) {
        this.rootView = rootView;
        this.backImageView = backImageView;
        this.internetText = internetText;
        this.recyclerView = recyclerView;
        this.search = search;
        this.searchImage = searchImage;
        this.statusBarLine = statusBarLine;
        this.titleTextView = titleTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSelectCountryBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSelectCountryBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_select_country, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentSelectCountryBinding bind(View rootView) {
        int i = R.id.backImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.backImageView);
        if (imageView != null) {
            i = R.id.internetText;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
            if (textView != null) {
                i = R.id.recyclerView;
                EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.recyclerView);
                if (epoxyRecyclerView != null) {
                    i = R.id.search;
                    EditText editText = (EditText) ViewBindings.findChildViewById(rootView, R.id.search);
                    if (editText != null) {
                        i = R.id.searchImage;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.searchImage);
                        if (imageView2 != null) {
                            i = R.id.statusBarLine;
                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.statusBarLine);
                            if (guideline != null) {
                                i = R.id.titleTextView;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleTextView);
                                if (textView2 != null) {
                                    return new FragmentSelectCountryBinding((FrameLayout) rootView, imageView, textView, epoxyRecyclerView, editText, imageView2, guideline, textView2);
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
