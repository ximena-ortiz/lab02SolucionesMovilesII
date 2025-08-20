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
public final class EventLeagueItemViewBinding implements ViewBinding {
    public final ImageView leagueImageView;
    public final TextView leagueTextView;
    private final LinearLayout rootView;

    private EventLeagueItemViewBinding(LinearLayout rootView, ImageView leagueImageView, TextView leagueTextView) {
        this.rootView = rootView;
        this.leagueImageView = leagueImageView;
        this.leagueTextView = leagueTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EventLeagueItemViewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static EventLeagueItemViewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.event_league_item_view, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static EventLeagueItemViewBinding bind(View rootView) {
        int i = R.id.leagueImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.leagueImageView);
        if (imageView != null) {
            i = R.id.leagueTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.leagueTextView);
            if (textView != null) {
                return new EventLeagueItemViewBinding((LinearLayout) rootView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
