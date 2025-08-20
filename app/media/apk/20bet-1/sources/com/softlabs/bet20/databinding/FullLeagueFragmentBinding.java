package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
import com.softlabs.bet20.architecture.features.couponView.presentation.CouponView;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueActionBar;
/* loaded from: classes6.dex */
public final class FullLeagueFragmentBinding implements ViewBinding {
    public final FullLeagueActionBar actionBar;
    public final CouponView couponView;
    public final TextView internetText;
    public final LinearLayout loaderFullLeague;
    public final LoaderView loaderView1;
    public final LoaderView loaderView2;
    public final LoaderView loaderView3;
    public final LoaderView loaderView4;
    public final LoaderView loaderView5;
    public final LoaderView loaderView6;
    public final LoaderView loaderView7;
    public final LoaderView loaderView8;
    public final LoaderView loaderView9;
    public final FrameLayout loaderViewHolder;
    public final EpoxyRecyclerView recyclerView;
    private final LinearLayout rootView;

    private FullLeagueFragmentBinding(LinearLayout rootView, FullLeagueActionBar actionBar, CouponView couponView, TextView internetText, LinearLayout loaderFullLeague, LoaderView loaderView1, LoaderView loaderView2, LoaderView loaderView3, LoaderView loaderView4, LoaderView loaderView5, LoaderView loaderView6, LoaderView loaderView7, LoaderView loaderView8, LoaderView loaderView9, FrameLayout loaderViewHolder, EpoxyRecyclerView recyclerView) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.couponView = couponView;
        this.internetText = internetText;
        this.loaderFullLeague = loaderFullLeague;
        this.loaderView1 = loaderView1;
        this.loaderView2 = loaderView2;
        this.loaderView3 = loaderView3;
        this.loaderView4 = loaderView4;
        this.loaderView5 = loaderView5;
        this.loaderView6 = loaderView6;
        this.loaderView7 = loaderView7;
        this.loaderView8 = loaderView8;
        this.loaderView9 = loaderView9;
        this.loaderViewHolder = loaderViewHolder;
        this.recyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FullLeagueFragmentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FullLeagueFragmentBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.full_league_fragment, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FullLeagueFragmentBinding bind(View rootView) {
        int i = R.id.actionBar;
        FullLeagueActionBar fullLeagueActionBar = (FullLeagueActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (fullLeagueActionBar != null) {
            i = R.id.couponView;
            CouponView couponView = (CouponView) ViewBindings.findChildViewById(rootView, R.id.couponView);
            if (couponView != null) {
                i = R.id.internetText;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
                if (textView != null) {
                    i = R.id.loaderFullLeague;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.loaderFullLeague);
                    if (linearLayout != null) {
                        i = R.id.loaderView1;
                        LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView1);
                        if (loaderView != null) {
                            i = R.id.loaderView2;
                            LoaderView loaderView2 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView2);
                            if (loaderView2 != null) {
                                i = R.id.loaderView3;
                                LoaderView loaderView3 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView3);
                                if (loaderView3 != null) {
                                    i = R.id.loaderView4;
                                    LoaderView loaderView4 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView4);
                                    if (loaderView4 != null) {
                                        i = R.id.loaderView5;
                                        LoaderView loaderView5 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView5);
                                        if (loaderView5 != null) {
                                            i = R.id.loaderView6;
                                            LoaderView loaderView6 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView6);
                                            if (loaderView6 != null) {
                                                i = R.id.loaderView7;
                                                LoaderView loaderView7 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView7);
                                                if (loaderView7 != null) {
                                                    i = R.id.loaderView8;
                                                    LoaderView loaderView8 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView8);
                                                    if (loaderView8 != null) {
                                                        i = R.id.loaderView9;
                                                        LoaderView loaderView9 = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView9);
                                                        if (loaderView9 != null) {
                                                            i = R.id.loaderViewHolder;
                                                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.loaderViewHolder);
                                                            if (frameLayout != null) {
                                                                i = R.id.recyclerView;
                                                                EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.recyclerView);
                                                                if (epoxyRecyclerView != null) {
                                                                    return new FullLeagueFragmentBinding((LinearLayout) rootView, fullLeagueActionBar, couponView, textView, linearLayout, loaderView, loaderView2, loaderView3, loaderView4, loaderView5, loaderView6, loaderView7, loaderView8, loaderView9, frameLayout, epoxyRecyclerView);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
