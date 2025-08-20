package com.softlabs.bet20.architecture.features.profile.presentation;

import android.view.View;
import com.softlabs.bet20.BuildConfig;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.databinding.FragmentUserProfileBinding;
import com.softlabs.database.entities.PromoBlockers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserProfileFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/softlabs/database/entities/PromoBlockers;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserProfileFragment$initUiDependsOnPromoBlockers$1 extends Lambda implements Function1<PromoBlockers, Unit> {
    final /* synthetic */ UserProfileFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserProfileFragment$initUiDependsOnPromoBlockers$1(UserProfileFragment userProfileFragment) {
        super(1);
        this.this$0 = userProfileFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PromoBlockers promoBlockers) {
        invoke2(promoBlockers);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(PromoBlockers promoBlockers) {
        FragmentUserProfileBinding fragmentUserProfileBinding;
        FragmentUserProfileBinding fragmentUserProfileBinding2;
        FragmentUserProfileBinding fragmentUserProfileBinding3;
        FragmentUserProfileBinding fragmentUserProfileBinding4;
        FragmentUserProfileBinding fragmentUserProfileBinding5;
        FragmentUserProfileBinding fragmentUserProfileBinding6;
        FragmentUserProfileBinding fragmentUserProfileBinding7;
        FragmentUserProfileBinding fragmentUserProfileBinding8;
        FragmentUserProfileBinding fragmentUserProfileBinding9;
        FragmentUserProfileBinding fragmentUserProfileBinding10 = null;
        if (promoBlockers.isBlockedPromotions()) {
            fragmentUserProfileBinding = this.this$0.binding;
            if (fragmentUserProfileBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentUserProfileBinding10 = fragmentUserProfileBinding;
            }
            fragmentUserProfileBinding10.promotionsLayout.setVisibility(8);
            return;
        }
        if (!promoBlockers.isBlockedVip()) {
            fragmentUserProfileBinding9 = this.this$0.binding;
            if (fragmentUserProfileBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUserProfileBinding9 = null;
            }
            ActionFieldView vipSportView = fragmentUserProfileBinding9.vipSportView;
            Intrinsics.checkNotNullExpressionValue(vipSportView, "vipSportView");
            Integer valueOf = Integer.valueOf((int) R.drawable.ic_vip_sport);
            String string = this.this$0.getString(R.string.vipSport);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            final UserProfileFragment userProfileFragment = this.this$0;
            ActionFieldView.setUp$default(vipSportView, valueOf, null, string, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.profile.presentation.UserProfileFragment$initUiDependsOnPromoBlockers$1$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserProfileFragment$initUiDependsOnPromoBlockers$1.invoke$lambda$0(UserProfileFragment.this, view);
                }
            }, 2, null);
        } else {
            fragmentUserProfileBinding2 = this.this$0.binding;
            if (fragmentUserProfileBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUserProfileBinding2 = null;
            }
            fragmentUserProfileBinding2.vipSportView.setVisibility(8);
        }
        if (promoBlockers.isBlockedVip() || promoBlockers.isBlockedCasino()) {
            fragmentUserProfileBinding3 = this.this$0.binding;
            if (fragmentUserProfileBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUserProfileBinding3 = null;
            }
            fragmentUserProfileBinding3.vipCasinoView.setVisibility(8);
        } else {
            fragmentUserProfileBinding8 = this.this$0.binding;
            if (fragmentUserProfileBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUserProfileBinding8 = null;
            }
            ActionFieldView vipCasinoView = fragmentUserProfileBinding8.vipCasinoView;
            Intrinsics.checkNotNullExpressionValue(vipCasinoView, "vipCasinoView");
            Integer valueOf2 = Integer.valueOf((int) R.drawable.ic_vip_casino);
            String string2 = this.this$0.getString(R.string.vipCasino);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            final UserProfileFragment userProfileFragment2 = this.this$0;
            ActionFieldView.setUp$default(vipCasinoView, valueOf2, null, string2, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.profile.presentation.UserProfileFragment$initUiDependsOnPromoBlockers$1$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserProfileFragment$initUiDependsOnPromoBlockers$1.invoke$lambda$1(UserProfileFragment.this, view);
                }
            }, 2, null);
        }
        if (!promoBlockers.isBlockedCasino()) {
            fragmentUserProfileBinding7 = this.this$0.binding;
            if (fragmentUserProfileBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUserProfileBinding7 = null;
            }
            ActionFieldView casinoBonusView = fragmentUserProfileBinding7.casinoBonusView;
            Intrinsics.checkNotNullExpressionValue(casinoBonusView, "casinoBonusView");
            Integer valueOf3 = Integer.valueOf((int) R.drawable.ic_casino_bonus);
            String string3 = this.this$0.getString(R.string.casinoBonus);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            final UserProfileFragment userProfileFragment3 = this.this$0;
            ActionFieldView.setUp$default(casinoBonusView, valueOf3, null, string3, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.profile.presentation.UserProfileFragment$initUiDependsOnPromoBlockers$1$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserProfileFragment$initUiDependsOnPromoBlockers$1.invoke$lambda$2(UserProfileFragment.this, view);
                }
            }, 2, null);
        } else {
            fragmentUserProfileBinding4 = this.this$0.binding;
            if (fragmentUserProfileBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUserProfileBinding4 = null;
            }
            fragmentUserProfileBinding4.casinoBonusView.setVisibility(8);
        }
        fragmentUserProfileBinding5 = this.this$0.binding;
        if (fragmentUserProfileBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUserProfileBinding5 = null;
        }
        ActionFieldView sportBonusView = fragmentUserProfileBinding5.sportBonusView;
        Intrinsics.checkNotNullExpressionValue(sportBonusView, "sportBonusView");
        Integer valueOf4 = Integer.valueOf((int) R.drawable.ic_sport_bonus);
        String string4 = this.this$0.getString(R.string.sportBonus);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        final UserProfileFragment userProfileFragment4 = this.this$0;
        ActionFieldView.setUp$default(sportBonusView, valueOf4, null, string4, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.profile.presentation.UserProfileFragment$initUiDependsOnPromoBlockers$1$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileFragment$initUiDependsOnPromoBlockers$1.invoke$lambda$3(UserProfileFragment.this, view);
            }
        }, 2, null);
        fragmentUserProfileBinding6 = this.this$0.binding;
        if (fragmentUserProfileBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentUserProfileBinding10 = fragmentUserProfileBinding6;
        }
        ActionFieldView promotionHistoryView = fragmentUserProfileBinding10.promotionHistoryView;
        Intrinsics.checkNotNullExpressionValue(promotionHistoryView, "promotionHistoryView");
        Integer valueOf5 = Integer.valueOf((int) R.drawable.ic_promotion_history);
        String string5 = this.this$0.getString(R.string.promotionHistory);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        final UserProfileFragment userProfileFragment5 = this.this$0;
        ActionFieldView.setUp$default(promotionHistoryView, valueOf5, null, string5, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.profile.presentation.UserProfileFragment$initUiDependsOnPromoBlockers$1$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileFragment$initUiDependsOnPromoBlockers$1.invoke$lambda$4(UserProfileFragment.this, view);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(UserProfileFragment this$0, View view) {
        AmplitudeUtils amplitudeUtils;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        amplitudeUtils = this$0.getAmplitudeUtils();
        AmplitudeUtils.webOpenedEvents$default(amplitudeUtils, BuildConfig.VIP_SPORT_URL, null, 2, null);
        String string = this$0.getString(R.string.vipSport);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UserProfileFragment.openWebView$default(this$0, BuildConfig.VIP_SPORT_URL, string, null, false, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1(UserProfileFragment this$0, View view) {
        AmplitudeUtils amplitudeUtils;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        amplitudeUtils = this$0.getAmplitudeUtils();
        AmplitudeUtils.webOpenedEvents$default(amplitudeUtils, BuildConfig.VIP_CASINO_URL, null, 2, null);
        String string = this$0.getString(R.string.vipCasino);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UserProfileFragment.openWebView$default(this$0, BuildConfig.VIP_CASINO_URL, string, null, false, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(UserProfileFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.casinoBonus);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UserProfileFragment.openWebView$default(this$0, BuildConfig.PROMOTIONS_URL, string, GlobalKt.URL_TYPE_CASINO, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$3(UserProfileFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.sportBonus);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UserProfileFragment.openWebView$default(this$0, BuildConfig.PROMOTIONS_URL, string, GlobalKt.URL_TYPE_SPORT, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$4(UserProfileFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.promotionHistory);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UserProfileFragment.openWebView$default(this$0, BuildConfig.PROMOTIONS_URL, string, GlobalKt.URL_TYPE_HISTORY, false, 8, null);
    }
}
