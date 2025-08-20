package com.softlabs.bet20.architecture.features.start.pin.presentation;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.livechatinc.inappchat.ChatWindowUtils;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.common.workers.StartRefreshWorkerKt;
import com.softlabs.bet20.architecture.core.view.dialogs.biometric.BiometricPromtUtilsKt;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtilsKt;
import com.softlabs.bet20.architecture.features.home.presentation.HomeActivity;
import com.softlabs.bet20.architecture.features.start.pin.data.PinAuthError;
import com.softlabs.bet20.architecture.features.start.pin.data.PinResult;
import com.softlabs.bet20.architecture.features.start.pin.presentation.BiometricState;
import com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity;
import com.softlabs.bet20.databinding.FragmentPinScreenBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import com.softlabs.core.extensions.NumberKt;
import com.softlabs.network.domain.provider.UserTokenManager;
import com.softlabs.preferences.data.LoginType;
import com.softlabs.userinfo.domain.user.domain.BanData;
import io.sentry.protocol.Device;
import javax.crypto.Cipher;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: PinFragment.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010$\u001a\u00020\u001dH\u0002J\u0012\u0010%\u001a\u00020\u001d2\b\b\u0002\u0010&\u001a\u00020'H\u0003J\u0014\u0010(\u001a\u00020\u001d2\n\u0010)\u001a\u00060\"j\u0002`*H\u0002J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u001aH\u0002J\b\u0010-\u001a\u00020\u001dH\u0002J\u001a\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u0014\u00103\u001a\u00020\u001d2\n\b\u0002\u00104\u001a\u0004\u0018\u000102H\u0002J\u0010\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\"H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001b¨\u00067"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/pin/presentation/PinFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/FragmentPinScreenBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentPinScreenBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", Device.JsonKeys.MODEL, "Lcom/softlabs/bet20/architecture/features/start/pin/presentation/PinViewModel;", "getModel", "()Lcom/softlabs/bet20/architecture/features/start/pin/presentation/PinViewModel;", "model$delegate", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", GlobalKt.ARG_REGISTRATION_TYPE, "", "Ljava/lang/Integer;", "biometricPin", "", "cipher", "Ljavax/crypto/Cipher;", "checkPin", "pinCode", "", "createPin", "handleExtras", "initializeUI", "isCheckPin", "", FirebaseAnalytics.Event.LOGIN, "secretPassword", "Lcom/softlabs/secure/domain/storage/SecretPassword;", "navigateToVerification", GlobalKt.ARG_VERIFICATION_AUTH_TYPE, "observe", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "signOut", "bundle", "successPinAuth", "token", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PinFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PinFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentPinScreenBinding;", 0))};
    public static final int $stable = 8;
    private final Lazy amplitudeUtils$delegate;
    private final ViewBindingProperty binding$delegate;
    private final Lazy model$delegate;
    private final Lazy navigationUtil$delegate;
    private Integer registrationType;

    public PinFragment() {
        super(R.layout.fragment_pin_screen);
        final PinFragment pinFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(pinFragment, new Function1<PinFragment, FragmentPinScreenBinding>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentPinScreenBinding invoke(PinFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentPinScreenBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final PinFragment pinFragment2 = this;
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(PinFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = pinFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.model$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PinViewModel>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PinViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ?? resolveViewModel;
                Fragment fragment = Fragment.this;
                Qualifier qualifier = r2;
                Function0 function03 = function02;
                Function0 function04 = r4;
                Function0 function05 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function03.invoke()).getViewModelStore();
                if (function04 == null || (defaultViewModelCreationExtras = (CreationExtras) function04.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(PinViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = pinFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentPinScreenBinding getBinding() {
        return (FragmentPinScreenBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PinViewModel getModel() {
        return (PinViewModel) this.model$delegate.getValue();
    }

    private final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        handleExtras();
        observe();
        initializeUI(getModel().havePin());
    }

    private final void observe() {
        getModel().getAuthError().observe(getViewLifecycleOwner(), new PinFragment$sam$androidx_lifecycle_Observer$0(new Function1<PinAuthError, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$observe$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PinAuthError pinAuthError) {
                invoke2(pinAuthError);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(PinAuthError pinAuthError) {
                FragmentPinScreenBinding binding;
                PinViewModel model;
                binding = PinFragment.this.getBinding();
                PinView pinView = binding.pinView;
                Intrinsics.checkNotNullExpressionValue(pinView, "pinView");
                PinView.endAnimationJob$default(pinView, false, 1, null);
                Integer id = pinAuthError.getId();
                if (id != null && id.intValue() == 23) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean(GlobalKt.ARG_SHOW_SESSION_EXPIRED, true);
                    PinFragment.this.signOut(bundle);
                    return;
                }
                Integer id2 = pinAuthError.getId();
                if (id2 != null && id2.intValue() == -23) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean(GlobalKt.ARG_SHOW_RELOGIN_REQUIRED, true);
                    PinFragment.this.signOut(bundle2);
                    return;
                }
                Integer id3 = pinAuthError.getId();
                if (id3 != null && id3.intValue() == 34) {
                    PinFragment.this.navigateToVerification(NumberKt.orZero(pinAuthError.getVerificationAuthType()));
                } else if (CollectionsKt.contains(GlobalKt.getAllBanCodes(), pinAuthError.getId())) {
                    Integer id4 = pinAuthError.getId();
                    if (id4 != null && id4.intValue() == 5) {
                        return;
                    }
                    model = PinFragment.this.getModel();
                    PinViewModel.logOut$default(model, false, 1, null);
                    PinFragment.this.banUser(new BanData(pinAuthError.getId(), null, 2, null));
                }
            }
        }));
        Flow onEach = FlowKt.onEach(getModel().getErrorMessageFlow(), new PinFragment$observe$2(this, null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowExtentionsKt.repeatOnLifecycle(onEach, viewLifecycleOwner);
    }

    static /* synthetic */ void initializeUI$default(PinFragment pinFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        pinFragment.initializeUI(z);
    }

    private final void initializeUI(boolean z) {
        PinView pinView = getBinding().pinView;
        boolean isBiometricEnabled = getModel().isBiometricEnabled();
        Intrinsics.checkNotNull(pinView);
        PinView.initialize$default(pinView, z, new Function1<PinResult, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$initializeUI$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PinResult pinResult) {
                invoke2(pinResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(PinResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof PinResult.Create) {
                    PinFragment.this.createPin(((PinResult.Create) it).getPinCode());
                } else if (it instanceof PinResult.Check) {
                    PinFragment.this.checkPin(((PinResult.Check) it).getPinCode());
                } else if (it instanceof PinResult.BiometricSuccess) {
                    PinFragment.this.biometricPin(((PinResult.BiometricSuccess) it).getCipher());
                }
            }
        }, false, isBiometricEnabled, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$initializeUI$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PinViewModel model;
                model = PinFragment.this.getModel();
                final PinFragment pinFragment = PinFragment.this;
                model.authWithBiometrics(new Function1<byte[], Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$initializeUI$2.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
                        invoke2(bArr);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2(byte[] bytes) {
                        Intrinsics.checkNotNullParameter(bytes, "bytes");
                        final PinFragment pinFragment2 = PinFragment.this;
                        final PinFragment pinFragment3 = PinFragment.this;
                        final PinFragment pinFragment4 = PinFragment.this;
                        BiometricPromtUtilsKt.showAuthWithBiometrics(PinFragment.this, bytes, new Function1<Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment.initializeUI.2.1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                invoke(bool.booleanValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(boolean z2) {
                                PinViewModel model2;
                                FragmentPinScreenBinding binding;
                                model2 = PinFragment.this.getModel();
                                model2.setBiometricChangedError(z2);
                                BaseFragment.showWarningBalloonSnack$default(PinFragment.this, (int) R.string.biometrics_warning_message, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
                                binding = PinFragment.this.getBinding();
                                binding.pinView.hideBiometricButton();
                            }
                        }, new Function1<BiometricPrompt.AuthenticationResult, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment.initializeUI.2.1.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(BiometricPrompt.AuthenticationResult authenticationResult) {
                                invoke2(authenticationResult);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke  reason: avoid collision after fix types in other method */
                            public final void invoke2(BiometricPrompt.AuthenticationResult result) {
                                Cipher cipher;
                                FragmentPinScreenBinding binding;
                                Intrinsics.checkNotNullParameter(result, "result");
                                BiometricPrompt.CryptoObject cryptoObject = result.getCryptoObject();
                                if (cryptoObject == null || (cipher = cryptoObject.getCipher()) == null) {
                                    return;
                                }
                                binding = PinFragment.this.getBinding();
                                binding.pinView.onAuthenticationSucceeded(cipher);
                            }
                        }, new Function2<Integer, CharSequence, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment.initializeUI.2.1.3
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, CharSequence charSequence) {
                                invoke(num.intValue(), charSequence);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(int i, CharSequence charSequence) {
                                PinViewModel model2;
                                Intrinsics.checkNotNullParameter(charSequence, "<anonymous parameter 1>");
                                model2 = PinFragment.this.getModel();
                                final PinFragment pinFragment5 = PinFragment.this;
                                model2.biometricPromptAuthError(i, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment.initializeUI.2.1.3.1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        FragmentPinScreenBinding binding;
                                        BaseFragment.showWarningBalloonSnack$default(PinFragment.this, (int) R.string.biometrics_permanent_locked_message, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
                                        binding = PinFragment.this.getBinding();
                                        binding.pinView.hideBiometricButton();
                                    }
                                });
                            }
                        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment.initializeUI.2.1.4
                            /* renamed from: invoke  reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
            }
        }, 4, null);
        getBinding().signOutButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        TextView signOutButton = getBinding().signOutButton;
        Intrinsics.checkNotNullExpressionValue(signOutButton, "signOutButton");
        signOutButton.setVisibility(getModel().havePin() ? 0 : 8);
        getBinding().signOutButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PinFragment.initializeUI$lambda$0(PinFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeUI$lambda$0(PinFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        signOut$default(this$0, null, 1, null);
    }

    private final void handleExtras() {
        Bundle arguments = getArguments();
        Integer valueOf = arguments != null ? Integer.valueOf(arguments.getInt(GlobalKt.ARG_REGISTRATION_TYPE)) : null;
        this.registrationType = valueOf;
        if (valueOf != null && (valueOf == null || valueOf.intValue() != 0)) {
            Integer num = this.registrationType;
            int loginTypeId = LoginType.TYPE_PHONE.getLoginTypeId();
            if (num == null || num.intValue() != loginTypeId) {
                BaseFragment.showSuccessBalloonSnack$default(this, (int) R.string.confirmationLinkSent, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, (Function1) null, 14, (Object) null);
            }
        }
        Bundle arguments2 = getArguments();
        boolean z = false;
        if (arguments2 != null && arguments2.getBoolean(GlobalKt.ARG_UPDATE_FAILED)) {
            z = true;
        }
        if (z) {
            BaseFragment.showWarningBalloonSnack$default(this, (int) R.string.updateWasntComplete, (BalloonSnack.LengthOfBalloonSnack) null, BalloonSnack.BalloonIcon.ALERT_TRIANGLE, 2, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToVerification(int i) {
        getModel().logOut(false);
        getNavigationUtil().navigateToVerification(false, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void signOut$default(PinFragment pinFragment, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            bundle = null;
        }
        pinFragment.signOut(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void signOut(Bundle bundle) {
        PinViewModel.logOut$default(getModel(), false, 1, null);
        getAmplitudeUtils().logoutEvent(AmplitudeUtilsKt.PIN_SCREEN);
        requireActivity().finishAffinity();
        Intent intent = new Intent(requireContext(), StartActivity.class);
        intent.addFlags(67108864);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createPin(String str) {
        getModel().savePin(str, true, new Function1<Throwable, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$createPin$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                FragmentPinScreenBinding binding;
                Intrinsics.checkNotNullParameter(it, "it");
                binding = PinFragment.this.getBinding();
                binding.pinView.onIncorrectForCreatePin();
            }
        }, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$createPin$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PinFragment.this.successPinAuth(it);
            }
        }, getBinding().pinView.biometricLoginAllowed(), new Function1<BiometricState, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$createPin$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BiometricState biometricState) {
                invoke2(biometricState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(BiometricState it) {
                PinViewModel model;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof BiometricState.OnBiometricEnable) {
                    BiometricState.OnBiometricEnable onBiometricEnable = (BiometricState.OnBiometricEnable) it;
                    Cipher cipher = onBiometricEnable.getCipher();
                    model = PinFragment.this.getModel();
                    boolean isBiometricChangedError = model.isBiometricChangedError();
                    Function2<Boolean, Cipher, Unit> onBiometricEnable2 = onBiometricEnable.getOnBiometricEnable();
                    final PinFragment pinFragment = PinFragment.this;
                    BiometricPromtUtilsKt.showUseBiometricPrompt(PinFragment.this, cipher, isBiometricChangedError, new Function1<BiometricPrompt.AuthenticationResult, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$createPin$3.1
                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2(BiometricPrompt.AuthenticationResult it2) {
                            Intrinsics.checkNotNullParameter(it2, "it");
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BiometricPrompt.AuthenticationResult authenticationResult) {
                            invoke2(authenticationResult);
                            return Unit.INSTANCE;
                        }
                    }, new Function2<Integer, CharSequence, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$createPin$3.2
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, CharSequence charSequence) {
                            invoke(num.intValue(), charSequence);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(int i, CharSequence charSequence) {
                            PinViewModel model2;
                            Intrinsics.checkNotNullParameter(charSequence, "<anonymous parameter 1>");
                            model2 = PinFragment.this.getModel();
                            final PinFragment pinFragment2 = PinFragment.this;
                            model2.biometricPromptUseError(i, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment.createPin.3.2.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                                    invoke2(str2);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                                public final void invoke2(String token) {
                                    Intrinsics.checkNotNullParameter(token, "token");
                                    PinFragment.this.successPinAuth(token);
                                }
                            });
                        }
                    }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$createPin$3.3
                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }
                    }, onBiometricEnable2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkPin(String str) {
        PinViewModel.checkPinCode$default(getModel(), str, new Function2<Throwable, Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$checkPin$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th, Boolean bool) {
                invoke(th, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th, boolean z) {
                FragmentPinScreenBinding binding;
                FragmentPinScreenBinding binding2;
                Intrinsics.checkNotNullParameter(th, "<anonymous parameter 0>");
                binding = PinFragment.this.getBinding();
                binding.pinView.endAnimationJob(true);
                binding2 = PinFragment.this.getBinding();
                binding2.pinView.onIncorrectForEnterPin(z);
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$checkPin$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PinFragment.signOut$default(PinFragment.this, null, 1, null);
            }
        }, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$checkPin$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String token) {
                Intrinsics.checkNotNullParameter(token, "token");
                PinFragment.this.successPinAuth(token);
            }
        }, false, new Function1<BiometricState, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$checkPin$4
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BiometricState biometricState) {
                invoke2(biometricState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(BiometricState it) {
                PinViewModel model;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof BiometricState.OnBiometricEnable) {
                    BiometricState.OnBiometricEnable onBiometricEnable = (BiometricState.OnBiometricEnable) it;
                    Cipher cipher = onBiometricEnable.getCipher();
                    model = PinFragment.this.getModel();
                    boolean isBiometricChangedError = model.isBiometricChangedError();
                    Function2<Boolean, Cipher, Unit> onBiometricEnable2 = onBiometricEnable.getOnBiometricEnable();
                    final PinFragment pinFragment = PinFragment.this;
                    BiometricPromtUtilsKt.showUseBiometricPrompt(PinFragment.this, cipher, isBiometricChangedError, new Function1<BiometricPrompt.AuthenticationResult, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$checkPin$4.1
                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2(BiometricPrompt.AuthenticationResult it2) {
                            Intrinsics.checkNotNullParameter(it2, "it");
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BiometricPrompt.AuthenticationResult authenticationResult) {
                            invoke2(authenticationResult);
                            return Unit.INSTANCE;
                        }
                    }, new Function2<Integer, CharSequence, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$checkPin$4.2
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, CharSequence charSequence) {
                            invoke(num.intValue(), charSequence);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(int i, CharSequence charSequence) {
                            PinViewModel model2;
                            Intrinsics.checkNotNullParameter(charSequence, "<anonymous parameter 1>");
                            model2 = PinFragment.this.getModel();
                            final PinFragment pinFragment2 = PinFragment.this;
                            model2.biometricPromptUseError(i, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment.checkPin.4.2.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                                    invoke2(str2);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                                public final void invoke2(String token) {
                                    Intrinsics.checkNotNullParameter(token, "token");
                                    PinFragment.this.successPinAuth(token);
                                }
                            });
                        }
                    }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$checkPin$4.3
                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }
                    }, onBiometricEnable2);
                }
            }
        }, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void biometricPin(Cipher cipher) {
        getModel().getSecretByBiometric(cipher, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$biometricPin$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FragmentPinScreenBinding binding;
                binding = PinFragment.this.getBinding();
                binding.pinView.endAnimationJob(true);
            }
        }, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$biometricPin$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String secretPassword) {
                Intrinsics.checkNotNullParameter(secretPassword, "secretPassword");
                PinFragment.this.login(secretPassword);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void login(String str) {
        getModel().login(str, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$login$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PinFragment.this.successPinAuth(it);
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$login$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PinFragment.signOut$default(PinFragment.this, null, 1, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void successPinAuth(String str) {
        getBinding().pinView.endAnimationJob(false);
        UserTokenManager userTokenManager = getModel().getUserTokenManager();
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        StartRefreshWorkerKt.startRefreshWorker(str, userTokenManager, applicationContext);
        ChatWindowUtils.clearSession(getContext());
        PinViewModel model = getModel();
        Integer num = this.registrationType;
        NavigationUtil navigationUtil = getNavigationUtil();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        FragmentActivity fragmentActivity = requireActivity;
        Bundle arguments = getArguments();
        model.successPinAuth(num, navigationUtil, fragmentActivity, arguments != null ? arguments.getBoolean(GlobalKt.ARG_FROM_RESUME) : false, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment$successPinAuth$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Bundle arguments2 = PinFragment.this.getArguments();
                Integer valueOf = arguments2 != null ? Integer.valueOf(arguments2.getInt(GlobalKt.ARG_TOKEN_VALID)) : null;
                Bundle bundle = new Bundle();
                if (valueOf != null) {
                    bundle.putInt(GlobalKt.ARG_TOKEN_VALID, valueOf.intValue());
                }
                BaseFragment.openActivity$default(PinFragment.this, HomeActivity.class, bundle, null, 4, null);
                PinFragment.this.finish();
            }
        });
    }
}
