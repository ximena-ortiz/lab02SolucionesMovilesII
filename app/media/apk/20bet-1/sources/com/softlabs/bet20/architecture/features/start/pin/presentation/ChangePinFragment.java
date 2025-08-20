package com.softlabs.bet20.architecture.features.start.pin.presentation;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.features.start.pin.data.PinResult;
import com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity;
import com.softlabs.bet20.databinding.FragmentChangePinBinding;
import io.sentry.protocol.Device;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: ChangePinFragment.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u001a\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/pin/presentation/ChangePinFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/FragmentChangePinBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentChangePinBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", Device.JsonKeys.MODEL, "Lcom/softlabs/bet20/architecture/features/start/pin/presentation/PinViewModel;", "getModel", "()Lcom/softlabs/bet20/architecture/features/start/pin/presentation/PinViewModel;", "model$delegate", "Lkotlin/Lazy;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "initializeActionBar", "", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ChangePinFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ChangePinFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentChangePinBinding;", 0))};
    public static final int $stable = 8;
    private final ViewBindingProperty binding$delegate;
    private final Lazy model$delegate;
    private final Lazy navigationUtil$delegate;

    public ChangePinFragment() {
        super(R.layout.fragment_change_pin);
        final ChangePinFragment changePinFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(changePinFragment, new Function1<ChangePinFragment, FragmentChangePinBinding>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentChangePinBinding invoke(ChangePinFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentChangePinBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final ChangePinFragment changePinFragment2 = this;
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(ChangePinFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = changePinFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.model$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PinViewModel>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$special$$inlined$viewModel$default$2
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentChangePinBinding getBinding() {
        return (FragmentChangePinBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PinViewModel getModel() {
        return (PinViewModel) this.model$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initializeActionBar();
        PinView pinView = getBinding().pinView;
        Intrinsics.checkNotNullExpressionValue(pinView, "pinView");
        PinView.initialize$default(pinView, true, new Function1<PinResult, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$onViewCreated$1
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
                PinViewModel model;
                PinViewModel model2;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof PinResult.Check) {
                    model2 = ChangePinFragment.this.getModel();
                    String pinCode = ((PinResult.Check) it).getPinCode();
                    final ChangePinFragment changePinFragment = ChangePinFragment.this;
                    final ChangePinFragment changePinFragment2 = ChangePinFragment.this;
                    final ChangePinFragment changePinFragment3 = ChangePinFragment.this;
                    PinViewModel.checkPinCode$default(model2, pinCode, new Function2<Throwable, Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$onViewCreated$1.1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th, Boolean bool) {
                            invoke(th, bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Throwable th, boolean z) {
                            FragmentChangePinBinding binding;
                            FragmentChangePinBinding binding2;
                            Intrinsics.checkNotNullParameter(th, "<anonymous parameter 0>");
                            binding = ChangePinFragment.this.getBinding();
                            binding.pinView.endAnimationJob(true);
                            binding2 = ChangePinFragment.this.getBinding();
                            binding2.pinView.onIncorrectForEnterPin(z);
                        }
                    }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$onViewCreated$1.2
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
                            PinViewModel model3;
                            model3 = ChangePinFragment.this.getModel();
                            PinViewModel.logOut$default(model3, false, 1, null);
                            ChangePinFragment.this.openActivity(StartActivity.class);
                            ChangePinFragment.this.finish();
                        }
                    }, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$onViewCreated$1.3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            invoke2(str);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2(String it2) {
                            FragmentChangePinBinding binding;
                            Intrinsics.checkNotNullParameter(it2, "it");
                            binding = ChangePinFragment.this.getBinding();
                            binding.pinView.startChangePin();
                        }
                    }, true, null, 32, null);
                } else if (it instanceof PinResult.Create) {
                    model = ChangePinFragment.this.getModel();
                    String pinCode2 = ((PinResult.Create) it).getPinCode();
                    final ChangePinFragment changePinFragment4 = ChangePinFragment.this;
                    final ChangePinFragment changePinFragment5 = ChangePinFragment.this;
                    PinViewModel.savePin$default(model, pinCode2, false, new Function1<Throwable, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$onViewCreated$1.4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable it2) {
                            FragmentChangePinBinding binding;
                            Intrinsics.checkNotNullParameter(it2, "it");
                            binding = ChangePinFragment.this.getBinding();
                            binding.pinView.onIncorrectForCreatePin();
                        }
                    }, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$onViewCreated$1.5
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            invoke2(str);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2(String it2) {
                            NavigationUtil navigationUtil;
                            Intrinsics.checkNotNullParameter(it2, "it");
                            navigationUtil = ChangePinFragment.this.getNavigationUtil();
                            navigationUtil.popBackStack();
                        }
                    }, false, null, 48, null);
                }
            }
        }, true, false, null, 24, null);
    }

    private final void initializeActionBar() {
        CustomActionBar customActionBar = getBinding().actionBar;
        String obj = getResources().getText(R.string.changePin).toString();
        int statusBarHeight = getStatusBarHeight();
        Intrinsics.checkNotNull(customActionBar);
        customActionBar.init((r17 & 1) != 0 ? false : false, obj, (r17 & 4) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.ChangePinFragment$initializeActionBar$1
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
                NavigationUtil navigationUtil;
                navigationUtil = ChangePinFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, (r17 & 8) != 0 ? null : null, (r17 & 16) != 0 ? null : null, (r17 & 32) != 0 ? null : null, statusBarHeight);
    }
}
