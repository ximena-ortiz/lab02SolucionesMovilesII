package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.legacy.widget.Space;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.DebounceEditText;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
/* loaded from: classes6.dex */
public final class ItemCasinoSearchProvidersBinding implements ViewBinding {
    public final ImageView image;
    public final LoaderView loaderView1;
    public final LoaderView loaderView2;
    public final ConstraintLayout loadersHolder;
    public final ConstraintLayout mainHolder;
    public final ImageView providerCross;
    public final TextView providerName;
    public final ConstraintLayout providerSelected;
    public final LinearLayout providers;
    private final FrameLayout rootView;
    public final DebounceEditText search;
    public final ImageView searchCross;
    public final ConstraintLayout searchHolder;
    public final ImageView searchIcon;
    public final Space space;

    private ItemCasinoSearchProvidersBinding(FrameLayout rootView, ImageView image, LoaderView loaderView1, LoaderView loaderView2, ConstraintLayout loadersHolder, ConstraintLayout mainHolder, ImageView providerCross, TextView providerName, ConstraintLayout providerSelected, LinearLayout providers, DebounceEditText search, ImageView searchCross, ConstraintLayout searchHolder, ImageView searchIcon, Space space) {
        this.rootView = rootView;
        this.image = image;
        this.loaderView1 = loaderView1;
        this.loaderView2 = loaderView2;
        this.loadersHolder = loadersHolder;
        this.mainHolder = mainHolder;
        this.providerCross = providerCross;
        this.providerName = providerName;
        this.providerSelected = providerSelected;
        this.providers = providers;
        this.search = search;
        this.searchCross = searchCross;
        this.searchHolder = searchHolder;
        this.searchIcon = searchIcon;
        this.space = space;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemCasinoSearchProvidersBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCasinoSearchProvidersBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_casino_search_providers, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemCasinoSearchProvidersBinding bind(View rootView) {
        int i = R.id.image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image);
        if (imageView != null) {
            i = R.id.loaderView1;
            LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView1);
            if (loaderView != null) {
                i = R.id.loaderView2;
                LoaderView loaderView2 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView2);
                if (loaderView2 != null) {
                    i = R.id.loadersHolder;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.loadersHolder);
                    if (constraintLayout != null) {
                        i = R.id.mainHolder;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.mainHolder);
                        if (constraintLayout2 != null) {
                            i = R.id.providerCross;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.providerCross);
                            if (imageView2 != null) {
                                i = R.id.providerName;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.providerName);
                                if (textView != null) {
                                    i = R.id.providerSelected;
                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.providerSelected);
                                    if (constraintLayout3 != null) {
                                        i = R.id.providers;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.providers);
                                        if (linearLayout != null) {
                                            i = R.id.search;
                                            DebounceEditText debounceEditText = (DebounceEditText) ViewBindings.findChildViewById(rootView, R.id.search);
                                            if (debounceEditText != null) {
                                                i = R.id.searchCross;
                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.searchCross);
                                                if (imageView3 != null) {
                                                    i = R.id.searchHolder;
                                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.searchHolder);
                                                    if (constraintLayout4 != null) {
                                                        i = R.id.searchIcon;
                                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.searchIcon);
                                                        if (imageView4 != null) {
                                                            i = R.id.space;
                                                            Space space = (Space) ViewBindings.findChildViewById(rootView, R.id.space);
                                                            if (space != null) {
                                                                return new ItemCasinoSearchProvidersBinding((FrameLayout) rootView, imageView, loaderView, loaderView2, constraintLayout, constraintLayout2, imageView2, textView, constraintLayout3, linearLayout, debounceEditText, imageView3, constraintLayout4, imageView4, space);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
