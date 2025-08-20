package com.softlabs.bet20.architecture.features.more.morePresentation;

import android.view.View;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.environmentControl.FeaturesControl;
import com.softlabs.bet20.databinding.FragmentMoreBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MoreFragment.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "isRacingEnabled", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MoreFragment$initRacingViewDependsOnRacingConfig$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ MoreFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreFragment$initRacingViewDependsOnRacingConfig$1(MoreFragment moreFragment) {
        super(1);
        this.this$0 = moreFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        FragmentMoreBinding binding;
        FragmentMoreBinding binding2;
        if (!z || !FeaturesControl.Companion.getLatrobetFutureEnabled()) {
            binding = this.this$0.getBinding();
            binding.racingView.setVisibility(8);
            return;
        }
        binding2 = this.this$0.getBinding();
        ActionFieldView racingView = binding2.racingView;
        Intrinsics.checkNotNullExpressionValue(racingView, "racingView");
        Integer valueOf = Integer.valueOf((int) R.drawable.ic_racing);
        String string = this.this$0.getString(R.string.racing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final MoreFragment moreFragment = this.this$0;
        ActionFieldView.setUp$default(racingView, valueOf, null, string, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.more.morePresentation.MoreFragment$initRacingViewDependsOnRacingConfig$1$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreFragment$initRacingViewDependsOnRacingConfig$1.invoke$lambda$0(MoreFragment.this, view);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(MoreFragment this$0, View view) {
        AmplitudeUtils amplitudeUtils;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        amplitudeUtils = this$0.getAmplitudeUtils();
        amplitudeUtils.latrobetOpenFromMoreFragment();
        this$0.navigateToDestination(18, false);
    }
}
