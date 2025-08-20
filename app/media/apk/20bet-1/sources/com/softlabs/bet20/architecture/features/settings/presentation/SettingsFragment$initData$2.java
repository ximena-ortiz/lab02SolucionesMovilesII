package com.softlabs.bet20.architecture.features.settings.presentation;

import android.view.View;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
import com.softlabs.bet20.databinding.FragmentSettingsBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "hasPassword", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SettingsFragment$initData$2 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ SettingsFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsFragment$initData$2(SettingsFragment settingsFragment) {
        super(1);
        this.this$0 = settingsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(final Boolean bool) {
        FragmentSettingsBinding fragmentSettingsBinding;
        fragmentSettingsBinding = this.this$0.binding;
        if (fragmentSettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSettingsBinding = null;
        }
        ActionFieldView changePasswordView = fragmentSettingsBinding.changePasswordView;
        Intrinsics.checkNotNullExpressionValue(changePasswordView, "changePasswordView");
        Integer valueOf = Integer.valueOf((int) R.drawable.ic_lock);
        SettingsFragment settingsFragment = this.this$0;
        Intrinsics.checkNotNull(bool);
        String string = settingsFragment.getString(bool.booleanValue() ? R.string.changePassword : R.string.create_password);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final SettingsFragment settingsFragment2 = this.this$0;
        ActionFieldView.setUp$default(changePasswordView, valueOf, null, string, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.SettingsFragment$initData$2$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsFragment$initData$2.invoke$lambda$0(SettingsFragment.this, bool, view);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(SettingsFragment this$0, Boolean bool, View view) {
        NavigationUtil navigationUtil;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isClickAllowed()) {
            navigationUtil = this$0.getNavigationUtil();
            Intrinsics.checkNotNull(bool);
            navigationUtil.navigateToChangePasswordFragment(bool.booleanValue());
        }
    }
}
