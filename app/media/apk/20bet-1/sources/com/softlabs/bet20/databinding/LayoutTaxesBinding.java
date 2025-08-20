package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class LayoutTaxesBinding implements ViewBinding {
    public final TextView exciseTaxLabel;
    public final TextView exciseTaxValue;
    public final Group invisibleByDefaultGroup;
    public final TextView payoutTaxLabel;
    public final ConstraintLayout payoutTaxLayout;
    public final TextView possibleWinAfterTaxLabel;
    public final TextView possibleWinAfterTaxValue;
    public final TextView possibleWinLabel;
    public final TextView possibleWinValue;
    private final ConstraintLayout rootView;
    public final View spacerBetweenContainers;
    public final TextView stakeAfterTaxLabel;
    public final TextView stakeAfterTaxValue;
    public final TextView stakeTaxLabel;
    public final ConstraintLayout stakeTaxLayout;
    public final TextView winTaxLabel;
    public final TextView winTaxValue;
    public final TextView yourStakeLabel;
    public final TextView yourStakeValue;

    private LayoutTaxesBinding(ConstraintLayout rootView, TextView exciseTaxLabel, TextView exciseTaxValue, Group invisibleByDefaultGroup, TextView payoutTaxLabel, ConstraintLayout payoutTaxLayout, TextView possibleWinAfterTaxLabel, TextView possibleWinAfterTaxValue, TextView possibleWinLabel, TextView possibleWinValue, View spacerBetweenContainers, TextView stakeAfterTaxLabel, TextView stakeAfterTaxValue, TextView stakeTaxLabel, ConstraintLayout stakeTaxLayout, TextView winTaxLabel, TextView winTaxValue, TextView yourStakeLabel, TextView yourStakeValue) {
        this.rootView = rootView;
        this.exciseTaxLabel = exciseTaxLabel;
        this.exciseTaxValue = exciseTaxValue;
        this.invisibleByDefaultGroup = invisibleByDefaultGroup;
        this.payoutTaxLabel = payoutTaxLabel;
        this.payoutTaxLayout = payoutTaxLayout;
        this.possibleWinAfterTaxLabel = possibleWinAfterTaxLabel;
        this.possibleWinAfterTaxValue = possibleWinAfterTaxValue;
        this.possibleWinLabel = possibleWinLabel;
        this.possibleWinValue = possibleWinValue;
        this.spacerBetweenContainers = spacerBetweenContainers;
        this.stakeAfterTaxLabel = stakeAfterTaxLabel;
        this.stakeAfterTaxValue = stakeAfterTaxValue;
        this.stakeTaxLabel = stakeTaxLabel;
        this.stakeTaxLayout = stakeTaxLayout;
        this.winTaxLabel = winTaxLabel;
        this.winTaxValue = winTaxValue;
        this.yourStakeLabel = yourStakeLabel;
        this.yourStakeValue = yourStakeValue;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LayoutTaxesBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutTaxesBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_taxes, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutTaxesBinding bind(View rootView) {
        int i = R.id.exciseTaxLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.exciseTaxLabel);
        if (textView != null) {
            i = R.id.exciseTaxValue;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.exciseTaxValue);
            if (textView2 != null) {
                i = R.id.invisibleByDefaultGroup;
                Group group = (Group) ViewBindings.findChildViewById(rootView, R.id.invisibleByDefaultGroup);
                if (group != null) {
                    i = R.id.payoutTaxLabel;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.payoutTaxLabel);
                    if (textView3 != null) {
                        i = R.id.payoutTaxLayout;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.payoutTaxLayout);
                        if (constraintLayout != null) {
                            i = R.id.possibleWinAfterTaxLabel;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.possibleWinAfterTaxLabel);
                            if (textView4 != null) {
                                i = R.id.possibleWinAfterTaxValue;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.possibleWinAfterTaxValue);
                                if (textView5 != null) {
                                    i = R.id.possibleWinLabel;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.possibleWinLabel);
                                    if (textView6 != null) {
                                        i = R.id.possibleWinValue;
                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.possibleWinValue);
                                        if (textView7 != null) {
                                            i = R.id.spacerBetweenContainers;
                                            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.spacerBetweenContainers);
                                            if (findChildViewById != null) {
                                                i = R.id.stakeAfterTaxLabel;
                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.stakeAfterTaxLabel);
                                                if (textView8 != null) {
                                                    i = R.id.stakeAfterTaxValue;
                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.stakeAfterTaxValue);
                                                    if (textView9 != null) {
                                                        i = R.id.stakeTaxLabel;
                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, R.id.stakeTaxLabel);
                                                        if (textView10 != null) {
                                                            i = R.id.stakeTaxLayout;
                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.stakeTaxLayout);
                                                            if (constraintLayout2 != null) {
                                                                i = R.id.winTaxLabel;
                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, R.id.winTaxLabel);
                                                                if (textView11 != null) {
                                                                    i = R.id.winTaxValue;
                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, R.id.winTaxValue);
                                                                    if (textView12 != null) {
                                                                        i = R.id.yourStakeLabel;
                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, R.id.yourStakeLabel);
                                                                        if (textView13 != null) {
                                                                            i = R.id.yourStakeValue;
                                                                            TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, R.id.yourStakeValue);
                                                                            if (textView14 != null) {
                                                                                return new LayoutTaxesBinding((ConstraintLayout) rootView, textView, textView2, group, textView3, constraintLayout, textView4, textView5, textView6, textView7, findChildViewById, textView8, textView9, textView10, constraintLayout2, textView11, textView12, textView13, textView14);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
