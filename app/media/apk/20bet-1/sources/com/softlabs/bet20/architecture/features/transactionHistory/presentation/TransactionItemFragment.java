package com.softlabs.bet20.architecture.features.transactionHistory.presentation;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel;
import com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryPresentationModel;
import com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.TransactionHistoryEpoxyController;
import com.softlabs.bet20.databinding.FragmentTransactionItemBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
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
/* compiled from: TransactionItemFragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020#H\u0016J\u001a\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020#H\u0002J\u0006\u0010,\u001a\u00020#J\b\u0010-\u001a\u00020#H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionItemFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/FragmentTransactionItemBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentTransactionItemBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "epoxyController", "Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/epoxy/TransactionHistoryEpoxyController;", "homeModel", "Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "getHomeModel", "()Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "homeModel$delegate", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "typeFilter", "", "viewModel", "Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionHistoryViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionHistoryViewModel;", "viewModel$delegate", "initRecyclerView", "", "observeErrors", "onResume", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", GlobalKt.ARG_OPEN_DEPOSIT, "refreshDataFragment", "subscribeUI", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionItemFragment extends BaseFragment {
    private final Lazy amplitudeUtils$delegate;
    private final ViewBindingProperty binding$delegate;
    private TransactionHistoryEpoxyController epoxyController;
    private final Lazy homeModel$delegate;
    private final Lazy navigationUtil$delegate;
    private int typeFilter;
    private final Lazy viewModel$delegate;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(TransactionItemFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentTransactionItemBinding;", 0))};
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public TransactionItemFragment() {
        super(R.layout.fragment_transaction_item);
        final TransactionItemFragment transactionItemFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(transactionItemFragment, new Function1<TransactionItemFragment, FragmentTransactionItemBinding>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentTransactionItemBinding invoke(TransactionItemFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentTransactionItemBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<TransactionHistoryViewModel>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final TransactionHistoryViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ?? resolveViewModel;
                Fragment fragment = Fragment.this;
                Qualifier qualifier = r2;
                Function0 function02 = function0;
                Function0 function03 = r4;
                Function0 function04 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function02.invoke()).getViewModelStore();
                if (function03 == null || (defaultViewModelCreationExtras = (CreationExtras) function03.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(TransactionHistoryViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$special$$inlined$sharedViewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                FragmentActivity requireActivity = Fragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity()");
                return requireActivity;
            }
        };
        this.homeModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<HomeViewModel>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$special$$inlined$sharedViewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final HomeViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(HomeViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
        final TransactionItemFragment transactionItemFragment2 = this;
        final Function0<ParametersHolder> function03 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                FragmentManager supportFragmentManager;
                Object[] objArr = new Object[1];
                FragmentActivity activity = TransactionItemFragment.this.getActivity();
                objArr[0] = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentById(R.id.navHostFragment);
                return ParametersHolderKt.parametersOf(objArr);
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = transactionItemFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function03);
            }
        });
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = transactionItemFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentTransactionItemBinding getBinding() {
        return (FragmentTransactionItemBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TransactionHistoryViewModel getViewModel() {
        return (TransactionHistoryViewModel) this.viewModel$delegate.getValue();
    }

    private final HomeViewModel getHomeModel() {
        return (HomeViewModel) this.homeModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    private final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        this.typeFilter = arguments != null ? arguments.getInt("type") : 0;
        initRecyclerView();
        subscribeUI();
        observeErrors();
        TransactionHistoryEpoxyController transactionHistoryEpoxyController = this.epoxyController;
        TransactionHistoryEpoxyController transactionHistoryEpoxyController2 = null;
        if (transactionHistoryEpoxyController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
            transactionHistoryEpoxyController = null;
        }
        transactionHistoryEpoxyController.setLoading(true);
        getViewModel().setType(String.valueOf(this.typeFilter));
        TransactionHistoryEpoxyController transactionHistoryEpoxyController3 = this.epoxyController;
        if (transactionHistoryEpoxyController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
        } else {
            transactionHistoryEpoxyController2 = transactionHistoryEpoxyController3;
        }
        transactionHistoryEpoxyController2.setType(String.valueOf(this.typeFilter));
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        TransactionHistoryViewModel.loadTransactionHistory$default(getViewModel(), null, 1, null);
    }

    private final void subscribeUI() {
        getViewModel().getTransactionHistoryLiveData().observe(getViewLifecycleOwner(), new TransactionItemFragment$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends TransactionHistoryPresentationModel>, Unit>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$subscribeUI$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends TransactionHistoryPresentationModel> list) {
                invoke2((List<TransactionHistoryPresentationModel>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(List<TransactionHistoryPresentationModel> list) {
                FragmentTransactionItemBinding binding;
                TransactionHistoryEpoxyController transactionHistoryEpoxyController;
                if (list != null) {
                    transactionHistoryEpoxyController = TransactionItemFragment.this.epoxyController;
                    if (transactionHistoryEpoxyController == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
                        transactionHistoryEpoxyController = null;
                    }
                    transactionHistoryEpoxyController.setData(list);
                }
                binding = TransactionItemFragment.this.getBinding();
                binding.transactionRecycleView.scrollTo(0, 0);
            }
        }));
        Flow onEach = FlowKt.onEach(getViewModel().getErrorMessageFlow(), new TransactionItemFragment$subscribeUI$2(this, null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowExtentionsKt.repeatOnLifecycle(onEach, viewLifecycleOwner);
    }

    private final void initRecyclerView() {
        this.epoxyController = new TransactionHistoryEpoxyController(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$initRecyclerView$1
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
                TransactionItemFragment.this.openDeposit();
            }
        }, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$initRecyclerView$2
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
            public final void invoke2(String id) {
                TransactionHistoryViewModel viewModel;
                Intrinsics.checkNotNullParameter(id, "id");
                viewModel = TransactionItemFragment.this.getViewModel();
                viewModel.cancelTransaction(id);
            }
        });
        FragmentTransactionItemBinding binding = getBinding();
        EpoxyRecyclerView epoxyRecyclerView = binding.transactionRecycleView;
        TransactionHistoryEpoxyController transactionHistoryEpoxyController = this.epoxyController;
        if (transactionHistoryEpoxyController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
            transactionHistoryEpoxyController = null;
        }
        epoxyRecyclerView.setController(transactionHistoryEpoxyController);
        binding.transactionRecycleView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$initRecyclerView$3$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                TransactionHistoryViewModel viewModel;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (recyclerView.canScrollVertically(1) || i2 <= 0) {
                    return;
                }
                viewModel = TransactionItemFragment.this.getViewModel();
                viewModel.loadNextPage();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openDeposit() {
        getViewModel().getDisableStatusCodeLiveData().observe(getViewLifecycleOwner(), new TransactionItemFragment$sam$androidx_lifecycle_Observer$0(new Function1<Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$openDeposit$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                NavigationUtil navigationUtil;
                if (num != null && num.intValue() == 4) {
                    BaseFragment.openBanDialog$default(TransactionItemFragment.this, 4, false, 2, null);
                } else if (num != null && num.intValue() == 2) {
                    BaseFragment.openBanDialog$default(TransactionItemFragment.this, 2, false, 2, null);
                } else {
                    navigationUtil = TransactionItemFragment.this.getNavigationUtil();
                    navigationUtil.navigateToUserProfileFragment();
                    TransactionItemFragment.this.openCashOut();
                }
            }
        }));
    }

    public final void refreshDataFragment() {
        TransactionHistoryViewModel.loadFirstPage$default(getViewModel(), null, 1, null);
    }

    private final void observeErrors() {
        Flow onEach = FlowKt.onEach(getHomeModel().getErrorMessageFlow(), new TransactionItemFragment$observeErrors$1(this, null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowExtentionsKt.repeatOnLifecycle(onEach, viewLifecycleOwner);
        getViewModel().getErrorLiveData().observe(getViewLifecycleOwner(), new TransactionItemFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionItemFragment$observeErrors$2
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
            public final void invoke2(String str) {
                BaseFragment.showErrorBalloonSnack$default(TransactionItemFragment.this, str, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
            }
        }));
    }

    /* compiled from: TransactionItemFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionItemFragment$Companion;", "", "()V", "newInstance", "Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionItemFragment;", "type", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TransactionItemFragment newInstance(int i) {
            TransactionItemFragment transactionItemFragment = new TransactionItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            transactionItemFragment.setArguments(bundle);
            return transactionItemFragment;
        }
    }
}
