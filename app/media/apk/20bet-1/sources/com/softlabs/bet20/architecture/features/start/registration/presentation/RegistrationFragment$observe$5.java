package com.softlabs.bet20.architecture.features.start.registration.presentation;

import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.smart_id.presentation.SmartIdLoaderView;
import com.softlabs.bet20.databinding.FragmentRegistrationBinding;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RegistrationFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/ErrorMessageResourceType;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationFragment$observe$5", f = "RegistrationFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RegistrationFragment$observe$5 extends SuspendLambda implements Function2<ErrorMessageResourceType, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RegistrationFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationFragment$observe$5(RegistrationFragment registrationFragment, Continuation<? super RegistrationFragment$observe$5> continuation) {
        super(2, continuation);
        this.this$0 = registrationFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RegistrationFragment$observe$5 registrationFragment$observe$5 = new RegistrationFragment$observe$5(this.this$0, continuation);
        registrationFragment$observe$5.L$0 = obj;
        return registrationFragment$observe$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrorMessageResourceType errorMessageResourceType, Continuation<? super Unit> continuation) {
        return ((RegistrationFragment$observe$5) create(errorMessageResourceType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FragmentRegistrationBinding binding;
        FragmentRegistrationBinding binding2;
        AmplitudeUtils amplitudeUtils;
        AmplitudeUtils amplitudeUtils2;
        RegistrationViewModel model;
        AmplitudeUtils amplitudeUtils3;
        NavigationUtil navigationUtil;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ErrorMessageResourceType errorMessageResourceType = (ErrorMessageResourceType) this.L$0;
            binding = this.this$0.getBinding();
            binding.registrationButton.endAnimation();
            binding2 = this.this$0.getBinding();
            SmartIdLoaderView smartIdLoader = binding2.smartIdLoader;
            Intrinsics.checkNotNullExpressionValue(smartIdLoader, "smartIdLoader");
            smartIdLoader.setVisibility(8);
            String text = errorMessageResourceType.getText();
            if (Intrinsics.areEqual(text, RegistrationConstantsKt.COUNTRY_BLOCKED_MESSAGE)) {
                model = this.this$0.getModel();
                model.setCountryBlocked(true);
                amplitudeUtils3 = this.this$0.getAmplitudeUtils();
                String string = this.this$0.getString(R.string.yourCountryIsBlocked);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                amplitudeUtils3.regFail(string);
                navigationUtil = this.this$0.getNavigationUtil();
                navigationUtil.navigateToCountryBlocked();
            } else if (Intrinsics.areEqual(text, RegistrationConstantsKt.REGISTRATION_SERVER_ERROR_MESSAGE)) {
                BaseFragment.showErrorBalloonSnack$default(this.this$0, (int) R.string.wrongData1, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
                amplitudeUtils2 = this.this$0.getAmplitudeUtils();
                String string2 = this.this$0.getString(R.string.wrongData1);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                amplitudeUtils2.regFail(string2);
            } else {
                BaseFragment.showErrorBalloonSnack$default(this.this$0, errorMessageResourceType.getText(), (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
                amplitudeUtils = this.this$0.getAmplitudeUtils();
                amplitudeUtils.regFail(errorMessageResourceType.getText());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
