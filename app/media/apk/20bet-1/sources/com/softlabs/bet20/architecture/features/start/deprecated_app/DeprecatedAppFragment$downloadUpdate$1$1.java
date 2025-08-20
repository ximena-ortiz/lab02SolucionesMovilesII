package com.softlabs.bet20.architecture.features.start.deprecated_app;

import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.FragmentActivity;
import com.softlabs.bet20.databinding.FragmentDeprecatedAppBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DeprecatedAppFragment.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DeprecatedAppFragment$downloadUpdate$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ DeprecatedAppFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeprecatedAppFragment$downloadUpdate$1$1(DeprecatedAppFragment deprecatedAppFragment) {
        super(0);
        this.this$0 = deprecatedAppFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        FragmentActivity activity = this.this$0.getActivity();
        if (activity != null) {
            final DeprecatedAppFragment deprecatedAppFragment = this.this$0;
            activity.runOnUiThread(new Runnable() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$downloadUpdate$1$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DeprecatedAppFragment$downloadUpdate$1$1.invoke$lambda$0(DeprecatedAppFragment.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(DeprecatedAppFragment this$0) {
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding;
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        fragmentDeprecatedAppBinding = this$0.binding;
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding3 = null;
        if (fragmentDeprecatedAppBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeprecatedAppBinding = null;
        }
        AppCompatButton buttonToUpdateApp = fragmentDeprecatedAppBinding.buttonToUpdateApp;
        Intrinsics.checkNotNullExpressionValue(buttonToUpdateApp, "buttonToUpdateApp");
        buttonToUpdateApp.setVisibility(0);
        fragmentDeprecatedAppBinding2 = this$0.binding;
        if (fragmentDeprecatedAppBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDeprecatedAppBinding3 = fragmentDeprecatedAppBinding2;
        }
        ProgressBar progressBarUpdating = fragmentDeprecatedAppBinding3.progressBarUpdating;
        Intrinsics.checkNotNullExpressionValue(progressBarUpdating, "progressBarUpdating");
        progressBarUpdating.setVisibility(8);
    }
}
