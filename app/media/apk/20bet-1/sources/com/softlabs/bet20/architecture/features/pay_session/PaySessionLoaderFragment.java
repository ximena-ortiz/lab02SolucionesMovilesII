package com.softlabs.bet20.architecture.features.pay_session;

import android.content.ComponentCallbacks;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.customViews.EmptyDataView;
import com.softlabs.bet20.architecture.core.view.customViews.ZeroInsetsConstraintLayout;
import com.softlabs.bet20.architecture.features.web.domain.CashType;
import com.softlabs.bet20.architecture.features.web.domain.PaymentSessionStatus;
import com.softlabs.bet20.databinding.FragmentPaySessionBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: PaySessionLoaderFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lcom/softlabs/bet20/architecture/features/pay_session/PaySessionLoaderFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/FragmentPaySessionBinding;", GlobalKt.ARG_CASH_TYPE, "Lcom/softlabs/bet20/architecture/features/web/domain/CashType;", "getCashType", "()Lcom/softlabs/bet20/architecture/features/web/domain/CashType;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/softlabs/bet20/architecture/features/pay_session/PaySessionLoaderViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/pay_session/PaySessionLoaderViewModel;", "viewModel$delegate", "initializeActionBar", "", GlobalKt.ARG_TITLE, "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "subsLiveData", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PaySessionLoaderFragment extends BaseFragment {
    public static final int $stable = 8;
    private FragmentPaySessionBinding binding;
    private final Lazy navigationUtil$delegate;
    private final Lazy viewModel$delegate;

    public PaySessionLoaderFragment() {
        final PaySessionLoaderFragment paySessionLoaderFragment = this;
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.pay_session.PaySessionLoaderFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(PaySessionLoaderFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.pay_session.PaySessionLoaderFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = paySessionLoaderFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
        final PaySessionLoaderFragment paySessionLoaderFragment2 = this;
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.pay_session.PaySessionLoaderFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PaySessionLoaderViewModel>() { // from class: com.softlabs.bet20.architecture.features.pay_session.PaySessionLoaderFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.pay_session.PaySessionLoaderViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PaySessionLoaderViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PaySessionLoaderViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), function05, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    private final PaySessionLoaderViewModel getViewModel() {
        return (PaySessionLoaderViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CashType getCashType() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(GlobalKt.ARG_CASH_TYPE) : null;
        if (serializable instanceof CashType) {
            return (CashType) serializable;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentPaySessionBinding inflate = FragmentPaySessionBinding.inflate(inflater, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        subsLiveData();
        CashType cashType = getCashType();
        if (cashType != null) {
            getViewModel().getCashInfo(cashType);
            String string = getString(cashType == CashType.DEPOSIT ? R.string.deposit : R.string.cashierWithdrawal);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            initializeActionBar(string);
        } else {
            getNavigationUtil().popBackStack();
        }
        FragmentPaySessionBinding fragmentPaySessionBinding = this.binding;
        if (fragmentPaySessionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPaySessionBinding = null;
        }
        ZeroInsetsConstraintLayout root = fragmentPaySessionBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    private final void initializeActionBar(String str) {
        FragmentPaySessionBinding fragmentPaySessionBinding = this.binding;
        if (fragmentPaySessionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPaySessionBinding = null;
        }
        CustomActionBar customActionBar = fragmentPaySessionBinding.actionBar;
        int statusBarHeight = getStatusBarHeight();
        Intrinsics.checkNotNull(customActionBar);
        customActionBar.init((r17 & 1) != 0 ? false : false, str, (r17 & 4) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.pay_session.PaySessionLoaderFragment$initializeActionBar$1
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
                PaySessionLoaderFragment.this.hideKeyboard();
                navigationUtil = PaySessionLoaderFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, (r17 & 8) != 0 ? null : null, (r17 & 16) != 0 ? null : null, (r17 & 32) != 0 ? null : null, statusBarHeight);
    }

    private final void subsLiveData() {
        getViewModel().getCashUrlLiveData().observe(getViewLifecycleOwner(), new PaySessionLoaderFragment$sam$androidx_lifecycle_Observer$0(new Function1<PaymentSessionStatus, Unit>() { // from class: com.softlabs.bet20.architecture.features.pay_session.PaySessionLoaderFragment$subsLiveData$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PaymentSessionStatus paymentSessionStatus) {
                invoke2(paymentSessionStatus);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(PaymentSessionStatus paymentSessionStatus) {
                FragmentPaySessionBinding fragmentPaySessionBinding;
                FragmentPaySessionBinding fragmentPaySessionBinding2;
                FragmentPaySessionBinding fragmentPaySessionBinding3;
                NavigationUtil navigationUtil;
                NavigationUtil navigationUtil2;
                CashType cashType;
                NavigationUtil navigationUtil3;
                if (paymentSessionStatus instanceof PaymentSessionStatus.Success) {
                    CustomTabsIntent build = new CustomTabsIntent.Builder().build();
                    Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                    build.launchUrl(PaySessionLoaderFragment.this.requireContext(), Uri.parse(((PaymentSessionStatus.Success) paymentSessionStatus).getUrl()));
                    navigationUtil3 = PaySessionLoaderFragment.this.getNavigationUtil();
                    navigationUtil3.popBackStack();
                    return;
                }
                FragmentPaySessionBinding fragmentPaySessionBinding4 = null;
                if (paymentSessionStatus instanceof PaymentSessionStatus.OpenPaymentPermissionDialog) {
                    navigationUtil = PaySessionLoaderFragment.this.getNavigationUtil();
                    navigationUtil.popBackStack();
                    navigationUtil2 = PaySessionLoaderFragment.this.getNavigationUtil();
                    String message = ((PaymentSessionStatus.OpenPaymentPermissionDialog) paymentSessionStatus).getMessage();
                    if (message == null) {
                        message = "";
                    }
                    cashType = PaySessionLoaderFragment.this.getCashType();
                    String nameType = cashType != null ? cashType.getNameType() : null;
                    navigationUtil2.navigateToPaymentPermissionDialog(message, nameType != null ? nameType : "");
                } else if (paymentSessionStatus instanceof PaymentSessionStatus.Error) {
                    String message2 = ((PaymentSessionStatus.Error) paymentSessionStatus).getMessage();
                    if (message2 != null) {
                        fragmentPaySessionBinding3 = PaySessionLoaderFragment.this.binding;
                        if (fragmentPaySessionBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentPaySessionBinding3 = null;
                        }
                        EmptyDataView errorView = fragmentPaySessionBinding3.errorView;
                        Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
                        EmptyDataView.showError$default(errorView, 0, 0, 0, message2, null, 23, null);
                    }
                    fragmentPaySessionBinding = PaySessionLoaderFragment.this.binding;
                    if (fragmentPaySessionBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPaySessionBinding = null;
                    }
                    fragmentPaySessionBinding.errorView.hideActionButton();
                    fragmentPaySessionBinding2 = PaySessionLoaderFragment.this.binding;
                    if (fragmentPaySessionBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentPaySessionBinding4 = fragmentPaySessionBinding2;
                    }
                    fragmentPaySessionBinding4.errorView.setVisibility(0);
                }
            }
        }));
        Flow onEach = FlowKt.onEach(getViewModel().getErrorMessageFlow(), new PaySessionLoaderFragment$subsLiveData$2(this, null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowExtentionsKt.repeatOnLifecycle(onEach, viewLifecycleOwner);
    }
}
