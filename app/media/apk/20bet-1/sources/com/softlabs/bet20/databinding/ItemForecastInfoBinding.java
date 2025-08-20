package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemForecastInfoBinding implements ViewBinding {
    public final LinearLayout bronceItemForecastInfo;
    public final TextView description1;
    public final TextView description2;
    public final TextView description3;
    public final LinearLayout golderItemForecastInfo;
    public final LinearLayout plataItemForecastInfo;
    public final TextView prize1;
    public final TextView prize2;
    public final TextView prize3;
    private final ConstraintLayout rootView;
    public final TextView textForecastInfo;

    private ItemForecastInfoBinding(ConstraintLayout rootView, LinearLayout bronceItemForecastInfo, TextView description1, TextView description2, TextView description3, LinearLayout golderItemForecastInfo, LinearLayout plataItemForecastInfo, TextView prize1, TextView prize2, TextView prize3, TextView textForecastInfo) {
        this.rootView = rootView;
        this.bronceItemForecastInfo = bronceItemForecastInfo;
        this.description1 = description1;
        this.description2 = description2;
        this.description3 = description3;
        this.golderItemForecastInfo = golderItemForecastInfo;
        this.plataItemForecastInfo = plataItemForecastInfo;
        this.prize1 = prize1;
        this.prize2 = prize2;
        this.prize3 = prize3;
        this.textForecastInfo = textForecastInfo;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemForecastInfoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemForecastInfoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_forecast_info, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemForecastInfoBinding bind(View rootView) {
        int i = R.id.bronceItemForecastInfo;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.bronceItemForecastInfo);
        if (linearLayout != null) {
            i = R.id.description1;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.description1);
            if (textView != null) {
                i = R.id.description2;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.description2);
                if (textView2 != null) {
                    i = R.id.description3;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.description3);
                    if (textView3 != null) {
                        i = R.id.golderItemForecastInfo;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.golderItemForecastInfo);
                        if (linearLayout2 != null) {
                            i = R.id.plataItemForecastInfo;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.plataItemForecastInfo);
                            if (linearLayout3 != null) {
                                i = R.id.prize1;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.prize1);
                                if (textView4 != null) {
                                    i = R.id.prize2;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.prize2);
                                    if (textView5 != null) {
                                        i = R.id.prize3;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.prize3);
                                        if (textView6 != null) {
                                            i = R.id.textForecastInfo;
                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.textForecastInfo);
                                            if (textView7 != null) {
                                                return new ItemForecastInfoBinding((ConstraintLayout) rootView, linearLayout, textView, textView2, textView3, linearLayout2, linearLayout3, textView4, textView5, textView6, textView7);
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
