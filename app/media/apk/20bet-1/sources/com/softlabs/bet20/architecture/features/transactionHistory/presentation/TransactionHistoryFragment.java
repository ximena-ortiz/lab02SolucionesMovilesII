package com.softlabs.bet20.architecture.features.transactionHistory.presentation;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.databinding.FragmentTransactionHistoryBinding;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: TransactionHistoryFragment.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\u001a\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionHistoryFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "adapter", "Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionViewPagerAdapter;", "binding", "Lcom/softlabs/bet20/databinding/FragmentTransactionHistoryBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentTransactionHistoryBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "tabLabels", "", "", "viewModel", "Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionHistoryViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionHistoryViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "initAdapter", "", "initFilterView", "initObserver", "initializeActionBar", "onResume", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "refreshDataFragment", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionHistoryFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(TransactionHistoryFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentTransactionHistoryBinding;", 0))};
    public static final int $stable = 8;
    private TransactionViewPagerAdapter adapter;
    private final ViewBindingProperty binding$delegate;
    private final List<Integer> tabLabels;
    private final Lazy viewModel$delegate;

    public TransactionHistoryFragment() {
        super(R.layout.fragment_transaction_history);
        final TransactionHistoryFragment transactionHistoryFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(transactionHistoryFragment, new Function1<TransactionHistoryFragment, FragmentTransactionHistoryBinding>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentTransactionHistoryBinding invoke(TransactionHistoryFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentTransactionHistoryBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<TransactionHistoryViewModel>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final TransactionHistoryViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(TransactionHistoryViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), function04, 4, null);
            }
        });
        this.tabLabels = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((int) R.string.all), Integer.valueOf((int) R.string.deposit), Integer.valueOf((int) R.string.cashierWithdrawal), Integer.valueOf((int) R.string.refund), Integer.valueOf((int) R.string.balanceCorrect)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentTransactionHistoryBinding getBinding() {
        return (FragmentTransactionHistoryBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TransactionHistoryViewModel getViewModel() {
        return (TransactionHistoryViewModel) this.viewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initAdapter();
        initObserver();
        initializeActionBar();
        initFilterView();
        refreshDataFragment();
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getViewModel().observeBalance();
    }

    private final void initObserver() {
        getViewModel().getUserBalanceLiveData().observe(getViewLifecycleOwner(), new TransactionHistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryFragment$initObserver$1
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
                FragmentTransactionHistoryBinding binding;
                binding = TransactionHistoryFragment.this.getBinding();
                binding.actionBar.updateBalance(str);
            }
        }));
    }

    private final void initAdapter() {
        this.adapter = new TransactionViewPagerAdapter(this, this.tabLabels.size());
        ViewPager2 viewPager2 = getBinding().viewpager;
        TransactionViewPagerAdapter transactionViewPagerAdapter = this.adapter;
        TransactionViewPagerAdapter transactionViewPagerAdapter2 = null;
        if (transactionViewPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            transactionViewPagerAdapter = null;
        }
        viewPager2.setAdapter(transactionViewPagerAdapter);
        TransactionViewPagerAdapter transactionViewPagerAdapter3 = this.adapter;
        if (transactionViewPagerAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            transactionViewPagerAdapter2 = transactionViewPagerAdapter3;
        }
        transactionViewPagerAdapter2.setCurrentPosition(0);
    }

    private final void initFilterView() {
        getBinding().filterView.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryFragment$initFilterView$1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                TransactionHistoryViewModel viewModel;
                TransactionViewPagerAdapter transactionViewPagerAdapter;
                viewModel = TransactionHistoryFragment.this.getViewModel();
                viewModel.onTabSelected(String.valueOf(tab != null ? Integer.valueOf(tab.getPosition()) : null));
                transactionViewPagerAdapter = TransactionHistoryFragment.this.adapter;
                if (transactionViewPagerAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    transactionViewPagerAdapter = null;
                }
                transactionViewPagerAdapter.setCurrentPosition(tab != null ? Integer.valueOf(tab.getPosition()) : null);
            }
        });
        new TabLayoutMediator(getBinding().filterView, getBinding().viewpager, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryFragment$$ExternalSyntheticLambda1
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                TransactionHistoryFragment.initFilterView$lambda$0(TransactionHistoryFragment.this, tab, i);
            }
        }).attach();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initFilterView$lambda$0(TransactionHistoryFragment this$0, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tab, "tab");
        tab.setText(this$0.getResources().getString(this$0.tabLabels.get(i).intValue()));
    }

    private final void refreshDataFragment() {
        getBinding().refreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryFragment$$ExternalSyntheticLambda0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                TransactionHistoryFragment.refreshDataFragment$lambda$1(TransactionHistoryFragment.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshDataFragment$lambda$1(TransactionHistoryFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TransactionViewPagerAdapter transactionViewPagerAdapter = this$0.adapter;
        if (transactionViewPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            transactionViewPagerAdapter = null;
        }
        transactionViewPagerAdapter.refreshDataFragment();
        this$0.getBinding().refreshLayout.setRefreshing(false);
    }

    private final void initializeActionBar() {
        CustomActionBar customActionBar = getBinding().actionBar;
        String obj = getResources().getText(R.string.transactionHistory).toString();
        int statusBarHeight = getStatusBarHeight();
        TransactionHistoryFragment$initializeActionBar$1 transactionHistoryFragment$initializeActionBar$1 = new TransactionHistoryFragment$initializeActionBar$1(this);
        Intrinsics.checkNotNull(customActionBar);
        customActionBar.init((r17 & 1) != 0 ? false : false, obj, (r17 & 4) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryFragment$initializeActionBar$2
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
                FragmentKt.findNavController(TransactionHistoryFragment.this).popBackStack();
            }
        }, (r17 & 8) != 0 ? null : transactionHistoryFragment$initializeActionBar$1, (r17 & 16) != 0 ? null : null, (r17 & 32) != 0 ? null : null, statusBarHeight);
    }
}
