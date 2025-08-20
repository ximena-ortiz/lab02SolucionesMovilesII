package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewScoreFieldsBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final ImageView team1CircleImage;
    public final TextView team1MainScoreView;
    public final TextView team1MiddleScore;
    public final TextView team1ScoreType;
    public final ImageView team2CircleImage;
    public final TextView team2MainScoreView;
    public final TextView team2MiddleScore;
    public final TextView team2ScoreType;

    private ViewScoreFieldsBinding(LinearLayout rootView, ImageView team1CircleImage, TextView team1MainScoreView, TextView team1MiddleScore, TextView team1ScoreType, ImageView team2CircleImage, TextView team2MainScoreView, TextView team2MiddleScore, TextView team2ScoreType) {
        this.rootView = rootView;
        this.team1CircleImage = team1CircleImage;
        this.team1MainScoreView = team1MainScoreView;
        this.team1MiddleScore = team1MiddleScore;
        this.team1ScoreType = team1ScoreType;
        this.team2CircleImage = team2CircleImage;
        this.team2MainScoreView = team2MainScoreView;
        this.team2MiddleScore = team2MiddleScore;
        this.team2ScoreType = team2ScoreType;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewScoreFieldsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewScoreFieldsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_score_fields, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewScoreFieldsBinding bind(View rootView) {
        int i = R.id.team1CircleImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.team1CircleImage);
        if (imageView != null) {
            i = R.id.team1MainScoreView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.team1MainScoreView);
            if (textView != null) {
                i = R.id.team1MiddleScore;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team1MiddleScore);
                if (textView2 != null) {
                    i = R.id.team1ScoreType;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team1ScoreType);
                    if (textView3 != null) {
                        i = R.id.team2CircleImage;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.team2CircleImage);
                        if (imageView2 != null) {
                            i = R.id.team2MainScoreView;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team2MainScoreView);
                            if (textView4 != null) {
                                i = R.id.team2MiddleScore;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team2MiddleScore);
                                if (textView5 != null) {
                                    i = R.id.team2ScoreType;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team2ScoreType);
                                    if (textView6 != null) {
                                        return new ViewScoreFieldsBinding((LinearLayout) rootView, imageView, textView, textView2, textView3, imageView2, textView4, textView5, textView6);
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
