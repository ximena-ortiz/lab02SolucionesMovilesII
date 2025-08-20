package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
/* loaded from: classes6.dex */
public final class FragmentInfoBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final TextView addressSubtitle;
    public final TextView addressTitle;
    public final TextView depositSubtitle;
    public final TextView depositTitle;
    public final TextView identifySubtitle;
    public final TextView identifyTitle;
    private final LinearLayout rootView;
    public final TextView tag1;
    public final TextView tag2;
    public final TextView tag3;
    public final TextView tag4;
    public final TextView tag5;
    public final TextView tag6;
    public final TextView tag7;
    public final TextView tag8;
    public final TextView tag9;

    private FragmentInfoBinding(LinearLayout rootView, CustomActionBar actionBar, TextView addressSubtitle, TextView addressTitle, TextView depositSubtitle, TextView depositTitle, TextView identifySubtitle, TextView identifyTitle, TextView tag1, TextView tag2, TextView tag3, TextView tag4, TextView tag5, TextView tag6, TextView tag7, TextView tag8, TextView tag9) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.addressSubtitle = addressSubtitle;
        this.addressTitle = addressTitle;
        this.depositSubtitle = depositSubtitle;
        this.depositTitle = depositTitle;
        this.identifySubtitle = identifySubtitle;
        this.identifyTitle = identifyTitle;
        this.tag1 = tag1;
        this.tag2 = tag2;
        this.tag3 = tag3;
        this.tag4 = tag4;
        this.tag5 = tag5;
        this.tag6 = tag6;
        this.tag7 = tag7;
        this.tag8 = tag8;
        this.tag9 = tag9;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentInfoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentInfoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_info, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentInfoBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.addressSubtitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.addressSubtitle);
            if (textView != null) {
                i = R.id.addressTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.addressTitle);
                if (textView2 != null) {
                    i = R.id.depositSubtitle;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.depositSubtitle);
                    if (textView3 != null) {
                        i = R.id.depositTitle;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.depositTitle);
                        if (textView4 != null) {
                            i = R.id.identifySubtitle;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.identifySubtitle);
                            if (textView5 != null) {
                                i = R.id.identifyTitle;
                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.identifyTitle);
                                if (textView6 != null) {
                                    i = R.id.tag1;
                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tag1);
                                    if (textView7 != null) {
                                        i = R.id.tag2;
                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tag2);
                                        if (textView8 != null) {
                                            i = R.id.tag3;
                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tag3);
                                            if (textView9 != null) {
                                                i = R.id.tag4;
                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tag4);
                                                if (textView10 != null) {
                                                    i = R.id.tag5;
                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tag5);
                                                    if (textView11 != null) {
                                                        i = R.id.tag6;
                                                        TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tag6);
                                                        if (textView12 != null) {
                                                            i = R.id.tag7;
                                                            TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tag7);
                                                            if (textView13 != null) {
                                                                i = R.id.tag8;
                                                                TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tag8);
                                                                if (textView14 != null) {
                                                                    i = R.id.tag9;
                                                                    TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tag9);
                                                                    if (textView15 != null) {
                                                                        return new FragmentInfoBinding((LinearLayout) rootView, customActionBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
