package com.softlabs.bet20.architecture.features.keyboardType.presentation;

import android.content.ComponentCallbacks;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtilsKt;
import com.softlabs.bet20.architecture.features.home.presentation.HomeActivity;
import com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel;
import com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity;
import com.softlabs.bet20.databinding.FragmentKeyboardTypeBinding;
import io.sentry.protocol.Device;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: KeyboardTypeFragment.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0002J\b\u0010$\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\"H\u0002J\u001a\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\b\u001a\u0004\b\u001e\u0010\u001f¨\u0006+"}, d2 = {"Lcom/softlabs/bet20/architecture/features/keyboardType/presentation/KeyboardTypeFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/FragmentKeyboardTypeBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentKeyboardTypeBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "fromSettings", "", "getFromSettings", "()Z", "setFromSettings", "(Z)V", "isAfterRegistration", "setAfterRegistration", Device.JsonKeys.MODEL, "Lcom/softlabs/bet20/architecture/features/settings/presentation/SettingsViewModel;", "getModel", "()Lcom/softlabs/bet20/architecture/features/settings/presentation/SettingsViewModel;", "model$delegate", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "initActionBar", "", "initCheckBoxes", "initListeners", "intentToHome", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class KeyboardTypeFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(KeyboardTypeFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentKeyboardTypeBinding;", 0))};
    public static final int $stable = 8;
    private final Lazy amplitudeUtils$delegate;
    private final ViewBindingProperty binding$delegate;
    private boolean fromSettings;
    private boolean isAfterRegistration;
    private final Lazy model$delegate;
    private final Lazy navigationUtil$delegate;

    public KeyboardTypeFragment() {
        super(R.layout.fragment_keyboard_type);
        final KeyboardTypeFragment keyboardTypeFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(keyboardTypeFragment, new Function1<KeyboardTypeFragment, FragmentKeyboardTypeBinding>() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentKeyboardTypeBinding invoke(KeyboardTypeFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentKeyboardTypeBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final KeyboardTypeFragment keyboardTypeFragment2 = this;
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(KeyboardTypeFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = keyboardTypeFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.model$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<SettingsViewModel>() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final SettingsViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(SettingsViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = keyboardTypeFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
    }

    private final FragmentKeyboardTypeBinding getBinding() {
        return (FragmentKeyboardTypeBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    private final SettingsViewModel getModel() {
        return (SettingsViewModel) this.model$delegate.getValue();
    }

    private final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    public final boolean isAfterRegistration() {
        return this.isAfterRegistration;
    }

    public final void setAfterRegistration(boolean z) {
        this.isAfterRegistration = z;
    }

    public final boolean getFromSettings() {
        return this.fromSettings;
    }

    public final void setFromSettings(boolean z) {
        this.fromSettings = z;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        this.isAfterRegistration = arguments != null ? arguments.getBoolean(KeyboardTypeFragmentKt.ARG_AFTER_REG) : false;
        Bundle arguments2 = getArguments();
        this.fromSettings = arguments2 != null ? arguments2.getBoolean(GlobalKt.ARG_FROM_SETTINGS) : false;
        initActionBar();
        initListeners();
        initCheckBoxes();
    }

    private final void initCheckBoxes() {
        getBinding().systemKeyboard.systemCheckBox.setChecked(getModel().isSystemKeyboardEnabled());
        getBinding().twoRowsKeyboard.twoRowsCheckBox.setChecked(!getModel().isSystemKeyboardEnabled());
    }

    private final void initListeners() {
        getBinding().systemKeyboard.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KeyboardTypeFragment.initListeners$lambda$0(KeyboardTypeFragment.this, view);
            }
        });
        getBinding().twoRowsKeyboard.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KeyboardTypeFragment.initListeners$lambda$1(KeyboardTypeFragment.this, view);
            }
        });
        getBinding().systemKeyboard.systemCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                KeyboardTypeFragment.initListeners$lambda$2(KeyboardTypeFragment.this, compoundButton, z);
            }
        });
        getBinding().twoRowsKeyboard.twoRowsCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                KeyboardTypeFragment.initListeners$lambda$3(KeyboardTypeFragment.this, compoundButton, z);
            }
        });
        getBinding().saveBtn.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        getBinding().saveBtn.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KeyboardTypeFragment.initListeners$lambda$4(KeyboardTypeFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0(KeyboardTypeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBinding().systemKeyboard.systemCheckBox.setChecked(!this$0.getBinding().systemKeyboard.systemCheckBox.isChecked());
        this$0.getBinding().twoRowsKeyboard.twoRowsCheckBox.setChecked(!this$0.getBinding().systemKeyboard.systemCheckBox.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$1(KeyboardTypeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBinding().twoRowsKeyboard.twoRowsCheckBox.setChecked(!this$0.getBinding().twoRowsKeyboard.twoRowsCheckBox.isChecked());
        this$0.getBinding().systemKeyboard.systemCheckBox.setChecked(!this$0.getBinding().twoRowsKeyboard.twoRowsCheckBox.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$2(KeyboardTypeFragment this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBinding().twoRowsKeyboard.twoRowsCheckBox.setChecked(!z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$3(KeyboardTypeFragment this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBinding().systemKeyboard.systemCheckBox.setChecked(!z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$4(KeyboardTypeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getBinding().systemKeyboard.systemCheckBox.isChecked()) {
            this$0.getAmplitudeUtils().onKeyBoardTypeSelected(AmplitudeUtilsKt.KEYBOARD_TYPE_SYSTEM_PARAMETER, this$0.fromSettings);
        } else {
            this$0.getAmplitudeUtils().onKeyBoardTypeSelected(AmplitudeUtilsKt.KEYBOARD_TYPE_TWO_LINES_PARAMETER, this$0.fromSettings);
        }
        this$0.getModel().setSystemKeyboardEnabled(this$0.getBinding().systemKeyboard.systemCheckBox.isChecked());
        if (this$0.getModel().isFirstInput()) {
            this$0.getModel().setFirstInput(false);
        }
        if (this$0.isAfterRegistration) {
            NavigationUtil.navigateToRegistrationComplete$default(this$0.getNavigationUtil(), true, false, 2, null);
        } else if (this$0.fromSettings) {
            this$0.getNavigationUtil().popBackStack();
        } else {
            this$0.intentToHome();
        }
    }

    private final void intentToHome() {
        if (getActivity() instanceof StartActivity) {
            Intent intent = new Intent(getActivity(), HomeActivity.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean(KeyboardTypeFragmentKt.ARG_SHOW_SUCCESS, true);
            intent.putExtras(bundle);
            startActivity(intent);
            closeActivity();
            return;
        }
        NavigationUtil.navigateToLobbyFragment$default(getNavigationUtil(), false, 1, null);
    }

    private final void initActionBar() {
        if (getModel().isFirstInput()) {
            CustomActionBar actionBar = getBinding().actionBar;
            Intrinsics.checkNotNullExpressionValue(actionBar, "actionBar");
            String string = getString(R.string.chooseKeyboardType);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            actionBar.init((r17 & 1) != 0 ? false : false, string, (r17 & 4) != 0 ? null : null, (r17 & 8) != 0 ? null : null, (r17 & 16) != 0 ? null : null, (r17 & 32) != 0 ? null : null, getStatusBarHeight());
            return;
        }
        CustomActionBar actionBar2 = getBinding().actionBar;
        Intrinsics.checkNotNullExpressionValue(actionBar2, "actionBar");
        String string2 = getString(R.string.chooseKeyboardType);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        actionBar2.init((r17 & 1) != 0 ? false : false, string2, (r17 & 4) != 0 ? null : new KeyboardTypeFragment$initActionBar$1(getNavigationUtil()), (r17 & 8) != 0 ? null : null, (r17 & 16) != 0 ? null : null, (r17 & 32) != 0 ? null : null, getStatusBarHeight());
    }
}
