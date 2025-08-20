package com.softlabs.bet20.architecture.features.settings.presentation;

import android.content.Context;
import android.view.View;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
import com.softlabs.bet20.databinding.FragmentSettingsBinding;
import com.softlabs.network.model.response.userSettings.UserRemotePreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SettingsFragment$subscribeSettings$1 extends Lambda implements Function1<UserRemotePreferences, Unit> {
    final /* synthetic */ SettingsFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsFragment$subscribeSettings$1(SettingsFragment settingsFragment) {
        super(1);
        this.this$0 = settingsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UserRemotePreferences userRemotePreferences) {
        invoke2(userRemotePreferences);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(UserRemotePreferences userRemotePreferences) {
        FragmentSettingsBinding fragmentSettingsBinding;
        fragmentSettingsBinding = this.this$0.binding;
        String str = null;
        if (fragmentSettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSettingsBinding = null;
        }
        ActionFieldView actionFieldView = fragmentSettingsBinding.formatOfCoefficientsView;
        String string = this.this$0.getString(R.string.format_of_coefficients);
        Context context = this.this$0.getContext();
        if (context != null) {
            str = OddsFormatPickerDialogKt.getStringByType(context, userRemotePreferences != null ? userRemotePreferences.getOddsFormat() : null);
        }
        final SettingsFragment settingsFragment = this.this$0;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.SettingsFragment$subscribeSettings$1$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsFragment$subscribeSettings$1.invoke$lambda$0(SettingsFragment.this, view);
            }
        };
        Integer valueOf = Integer.valueOf((int) R.drawable.ic_format_of_coefficients);
        Intrinsics.checkNotNull(string);
        actionFieldView.setUp(valueOf, str, string, onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(SettingsFragment this$0, View view) {
        NavigationUtil navigationUtil;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isClickAllowed()) {
            navigationUtil = this$0.getNavigationUtil();
            navigationUtil.navigationOddsFormatPicker();
        }
    }
}
