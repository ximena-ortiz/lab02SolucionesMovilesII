package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.DebounceEditText;
/* loaded from: classes6.dex */
public final class FragmentSearchBinding implements ViewBinding {
    public final ImageView backImageView;
    public final EpoxyRecyclerView eventList;
    public final ConstraintLayout layoutHolder;
    private final ConstraintLayout rootView;
    public final DebounceEditText search;
    public final ImageView searchClearImg;
    public final ConstraintLayout searchHolder;
    public final Guideline statusBarLine;

    private FragmentSearchBinding(ConstraintLayout rootView, ImageView backImageView, EpoxyRecyclerView eventList, ConstraintLayout layoutHolder, DebounceEditText search, ImageView searchClearImg, ConstraintLayout searchHolder, Guideline statusBarLine) {
        this.rootView = rootView;
        this.backImageView = backImageView;
        this.eventList = eventList;
        this.layoutHolder = layoutHolder;
        this.search = search;
        this.searchClearImg = searchClearImg;
        this.searchHolder = searchHolder;
        this.statusBarLine = statusBarLine;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSearchBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSearchBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_search, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentSearchBinding bind(View rootView) {
        int i = R.id.backImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.backImageView);
        if (imageView != null) {
            i = R.id.event_list;
            EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.event_list);
            if (epoxyRecyclerView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                i = R.id.search;
                DebounceEditText debounceEditText = (DebounceEditText) ViewBindings.findChildViewById(rootView, R.id.search);
                if (debounceEditText != null) {
                    i = R.id.searchClearImg;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.searchClearImg);
                    if (imageView2 != null) {
                        i = R.id.searchHolder;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.searchHolder);
                        if (constraintLayout2 != null) {
                            i = R.id.statusBarLine;
                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.statusBarLine);
                            if (guideline != null) {
                                return new FragmentSearchBinding(constraintLayout, imageView, epoxyRecyclerView, constraintLayout, debounceEditText, imageView2, constraintLayout2, guideline);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
