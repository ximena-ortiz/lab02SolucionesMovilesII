package com.softlabs.bet20.architecture.features.casino.presentation.fragments;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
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
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHoldersUIData;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.utils.ViewUtilsKt;
import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers.CategoryController;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel;
import com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoryViewModel;
import com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoSharedViewModel;
import com.softlabs.bet20.architecture.features.casino.presentation.views.CasinoActionBar;
import com.softlabs.bet20.architecture.features.home.presentation.HomeActivity;
import com.softlabs.bet20.databinding.FragmentCasinoCategoryBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import com.softlabs.network.model.response.casino.CasinoGame;
import com.softlabs.network.model.response.casino.CasinoProvider;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: CategoryFragment.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020'H\u0002J\b\u0010)\u001a\u00020'H\u0002J\u0010\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,H\u0002J\u0012\u0010-\u001a\u00020'2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u001a\u00100\u001a\u00020'2\u0006\u00101\u001a\u0002022\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0010\u00103\u001a\u00020'2\u0006\u00101\u001a\u000202H\u0002J\b\u00104\u001a\u00020'H\u0002J\u0012\u00105\u001a\u00020'2\b\b\u0002\u00106\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b#\u0010$¨\u00067"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/fragments/CategoryFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "asSearch", "", "binding", "Lcom/softlabs/bet20/databinding/FragmentCasinoCategoryBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentCasinoCategoryBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "categoryId", "", "Ljava/lang/Long;", "chosenType", "", "devId", "gamesEpoxyController", "Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/controllers/CategoryController;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "Lkotlin/Lazy;", "searchJob", "Lkotlinx/coroutines/Job;", "searchString", "sharedCasinoModel", "Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoSharedViewModel;", "getSharedCasinoModel", "()Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoSharedViewModel;", "sharedCasinoModel$delegate", "viewModel", "Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoCategoryViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoCategoryViewModel;", "viewModel$delegate", "finishSearching", "", "initializeActionBar", "initializeProvidersAndSearch", "observe", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "requestKeyboard", "setUpRecyclerView", "startLoading", "reload", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CategoryFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(CategoryFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentCasinoCategoryBinding;", 0))};
    public static final int $stable = 8;
    private boolean asSearch;
    private final ViewBindingProperty binding$delegate;
    private Long categoryId;
    private String chosenType;
    private String devId;
    private CategoryController gamesEpoxyController;
    private final Lazy navigationUtil$delegate;
    private Job searchJob;
    private String searchString;
    private final Lazy sharedCasinoModel$delegate;
    private final Lazy viewModel$delegate;

    public CategoryFragment() {
        super(R.layout.fragment_casino_category);
        final CategoryFragment categoryFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(categoryFragment, new Function1<CategoryFragment, FragmentCasinoCategoryBinding>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentCasinoCategoryBinding invoke(CategoryFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentCasinoCategoryBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<CasinoCategoryViewModel>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoryViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final CasinoCategoryViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CasinoCategoryViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$special$$inlined$sharedViewModel$default$1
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
        this.sharedCasinoModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<CasinoSharedViewModel>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$special$$inlined$sharedViewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoSharedViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final CasinoSharedViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CasinoSharedViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
        this.searchString = "";
        final CategoryFragment categoryFragment2 = this;
        final Function0<ParametersHolder> function03 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                FragmentManager supportFragmentManager;
                Object[] objArr = new Object[1];
                FragmentActivity activity = CategoryFragment.this.getActivity();
                objArr[0] = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentById(R.id.navHostFragment);
                return ParametersHolderKt.parametersOf(objArr);
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = categoryFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function03);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentCasinoCategoryBinding getBinding() {
        return (FragmentCasinoCategoryBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CasinoCategoryViewModel getViewModel() {
        return (CasinoCategoryViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CasinoSharedViewModel getSharedCasinoModel() {
        return (CasinoSharedViewModel) this.sharedCasinoModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        observe(this);
        Bundle arguments = getArguments();
        this.categoryId = arguments != null ? Long.valueOf(arguments.getLong(GlobalKt.ARG_CATEGORY_ID)) : null;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString(CasinoConstantsKt.ARG_SEARCH_VALUE) : null;
        if (string == null) {
            string = "";
        }
        this.searchString = string;
        Bundle arguments3 = getArguments();
        this.chosenType = arguments3 != null ? arguments3.getString(CasinoConstantsKt.ARG_CASINO_TYPE) : null;
        Bundle arguments4 = getArguments();
        boolean z = false;
        if (arguments4 != null && arguments4.getBoolean(CasinoConstantsKt.ARG_AS_SEARCH)) {
            z = true;
        }
        this.asSearch = z;
        Bundle arguments5 = getArguments();
        this.devId = arguments5 != null ? arguments5.getString(CasinoConstantsKt.ARG_DEV_ID) : null;
        getSharedCasinoModel().setRequireProviderLossDueToBackFromCategory(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        bottomBarVisibility(false);
        initializeActionBar();
        initializeProvidersAndSearch();
        setUpRecyclerView();
        if (!this.asSearch) {
            startLoading(true);
        }
        this.asSearch = false;
        getBinding().epoxyGames.setOnTouchListener(new View.OnTouchListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean onViewCreated$lambda$0;
                onViewCreated$lambda$0 = CategoryFragment.onViewCreated$lambda$0(CategoryFragment.this, view2, motionEvent);
                return onViewCreated$lambda$0;
            }
        });
        EpoxyRecyclerView epoxyGames = getBinding().epoxyGames;
        Intrinsics.checkNotNullExpressionValue(epoxyGames, "epoxyGames");
        ViewUtilsKt.onScrollListener(epoxyGames, new Function1<Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$onViewCreated$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                CategoryFragment.this.finishSearching();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$0(CategoryFragment this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finishSearching();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishSearching() {
        hideKeyboard();
        getBinding().searchProvidersModel.getSearch().clearFocus();
    }

    private final void initializeProvidersAndSearch() {
        SearchProvidersModel searchProvidersModel = getBinding().searchProvidersModel;
        Intrinsics.checkNotNullExpressionValue(searchProvidersModel, "searchProvidersModel");
        searchProvidersModel.init(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$1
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
                String str;
                navigationUtil = CategoryFragment.this.getNavigationUtil();
                str = CategoryFragment.this.chosenType;
                navigationUtil.navigateToCasinoProvidersFragment(str);
            }
        }, (r19 & 2) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code restructure failed: missing block: B:7:0x0020, code lost:
                r0 = r7.this$0.categoryId;
             */
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke2() {
                /*
                    r7 = this;
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoSharedViewModel r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getSharedCasinoModel(r0)
                    java.lang.String r1 = "Type Slots"
                    r2 = 0
                    r0.updateProvider(r2, r1)
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    java.lang.String r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getSearchString$p(r0)
                    java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                    int r0 = r0.length()
                    r1 = 1
                    if (r0 != 0) goto L1d
                    r0 = r1
                    goto L1e
                L1d:
                    r0 = 0
                L1e:
                    if (r0 == 0) goto L4e
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    java.lang.Long r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getCategoryId$p(r0)
                    if (r0 != 0) goto L29
                    goto L4e
                L29:
                    long r3 = r0.longValue()
                    r5 = 0
                    int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r0 != 0) goto L4e
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    java.lang.String r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getDevId$p(r0)
                    if (r0 != 0) goto L4e
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoSharedViewModel r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getSharedCasinoModel(r0)
                    r0.setCategoryOpenedType(r2)
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getNavigationUtil(r0)
                    r0.popBackStack()
                    goto L53
                L4e:
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$startLoading(r0, r1)
                L53:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$2.invoke2():void");
            }
        }, (r19 & 4) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
                r0 = r4.this$0.categoryId;
             */
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke2() {
                /*
                    r4 = this;
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    java.lang.String r1 = ""
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$setSearchString$p(r0, r1)
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoSharedViewModel r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getSharedCasinoModel(r0)
                    com.softlabs.network.model.response.casino.CasinoProvider r0 = r0.getProvider()
                    if (r0 != 0) goto L42
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    java.lang.Long r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getCategoryId$p(r0)
                    if (r0 != 0) goto L1c
                    goto L42
                L1c:
                    long r0 = r0.longValue()
                    r2 = 0
                    int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r0 != 0) goto L42
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    java.lang.String r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getDevId$p(r0)
                    if (r0 != 0) goto L42
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoSharedViewModel r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getSharedCasinoModel(r0)
                    r1 = 0
                    r0.setCategoryOpenedType(r1)
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$getNavigationUtil(r0)
                    r0.popBackStack()
                    goto L4d
                L42:
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    r0.hideKeyboard()
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment r0 = com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.this
                    r1 = 1
                    com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment.access$startLoading(r0, r1)
                L4d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$3.invoke2():void");
            }
        }, (r19 & 8) != 0 ? null : new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$4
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
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CategoryFragment.this.hideKeyboard();
            }
        }, (r19 & 16) != 0 ? null : getSharedCasinoModel().getProvider(), (r19 & 32) != 0 ? null : new Function1<View, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$5
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CategoryFragment.this.requestKeyboard(it);
            }
        }, (r19 & 64) != 0 ? null : new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$6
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
            public final void invoke2(String it) {
                CategoryController categoryController;
                Job job;
                Job launch$default;
                Intrinsics.checkNotNullParameter(it, "it");
                categoryController = CategoryFragment.this.gamesEpoxyController;
                if (categoryController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gamesEpoxyController");
                    categoryController = null;
                }
                categoryController.setLoading(true);
                job = CategoryFragment.this.searchJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                CategoryFragment categoryFragment = CategoryFragment.this;
                Lifecycle lifecycle = categoryFragment.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                launch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), null, null, new AnonymousClass1(it, CategoryFragment.this, null), 3, null);
                categoryFragment.searchJob = launch$default;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: CategoryFragment.kt */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
            @DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$6$1", f = "CategoryFragment.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$6$1  reason: invalid class name */
            /* loaded from: classes5.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $it;
                int label;
                final /* synthetic */ CategoryFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(String str, CategoryFragment categoryFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$it = str;
                    this.this$0 = categoryFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.$it, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CasinoSharedViewModel sharedCasinoModel;
                    CategoryController categoryController;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    if (!(this.$it.length() > 0)) {
                        sharedCasinoModel = this.this$0.getSharedCasinoModel();
                        if (sharedCasinoModel.getProvider() == null) {
                            categoryController = this.this$0.gamesEpoxyController;
                            if (categoryController == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("gamesEpoxyController");
                                categoryController = null;
                            }
                            categoryController.setNone(true);
                            return Unit.INSTANCE;
                        }
                    }
                    this.this$0.searchString = this.$it;
                    this.this$0.startLoading(true);
                    return Unit.INSTANCE;
                }
            }
        }, (r19 & 128) != 0 ? false : false, (r19 & 256) == 0 ? new Function1<Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeProvidersAndSearch$7
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                FragmentActivity requireActivity = CategoryFragment.this.requireActivity();
                HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
                if (homeActivity != null) {
                    HomeActivity.showFastBet$default(homeActivity, z, false, 2, null);
                }
            }
        } : null);
        if (this.searchString.length() > 0) {
            getBinding().searchProvidersModel.getSearch().setText(this.searchString);
            getBinding().searchProvidersModel.getSearchCross().setVisibility(0);
        }
        getBinding().searchProvidersModel.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CategoryFragment.initializeProvidersAndSearch$lambda$1(CategoryFragment.this, view);
            }
        });
        if (this.asSearch) {
            getBinding().searchProvidersModel.performClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeProvidersAndSearch$lambda$1(CategoryFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBinding().searchProvidersModel.getSearch().requestFocus();
        this$0.showKeyboard(this$0.getBinding().searchProvidersModel.getSearch());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestKeyboard(View view) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CategoryFragment$requestKeyboard$1(this, view, null), 3, null);
    }

    private final void initializeActionBar() {
        Bundle arguments = getArguments();
        String str = (arguments == null || (str = arguments.getString(GlobalKt.ARG_TITLE)) == null) ? "" : "";
        CasinoActionBar casinoActionBar = getBinding().actionBar;
        int statusBarHeight = getStatusBarHeight();
        Intrinsics.checkNotNull(casinoActionBar);
        CasinoActionBar.init$default(casinoActionBar, false, str, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeActionBar$1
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
                navigationUtil = CategoryFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$initializeActionBar$2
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
                CategoryFragment.this.openCashOut();
            }
        }, statusBarHeight, 1, null);
        getBinding().actionBar.updateBalance(getViewModel().getUserBalanceLiveData().getValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void startLoading$default(CategoryFragment categoryFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        categoryFragment.startLoading(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLoading(boolean z) {
        List<CasinoGame> value = getViewModel().getGames().getValue();
        CategoryController categoryController = null;
        if ((value == null || value.isEmpty()) || z) {
            CategoryController categoryController2 = this.gamesEpoxyController;
            if (categoryController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gamesEpoxyController");
                categoryController2 = null;
            }
            categoryController2.setLoading(true);
            CasinoCategoryViewModel viewModel = getViewModel();
            Long l = this.categoryId;
            CasinoProvider provider = getSharedCasinoModel().getProvider();
            viewModel.loadGames(l, provider != null ? provider.getId() : null, true, this.searchString, this.chosenType, this.devId);
            return;
        }
        CategoryController categoryController3 = this.gamesEpoxyController;
        if (categoryController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gamesEpoxyController");
        } else {
            categoryController = categoryController3;
        }
        List<CasinoGame> value2 = getViewModel().getGames().getValue();
        if (value2 == null) {
            value2 = CollectionsKt.emptyList();
        }
        categoryController.setGames(value2);
    }

    private final void setUpRecyclerView() {
        PlaceHoldersUIData placeHoldersUIData = PlaceHoldersUIData.DEFAULT_ERROR_PLACEHOLDER;
        Integer valueOf = Integer.valueOf((int) R.string.tryAgain);
        this.gamesEpoxyController = new CategoryController(new PlaceHolderModel(placeHoldersUIData, null, valueOf, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$setUpRecyclerView$errorModel$1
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
                CategoryFragment.startLoading$default(CategoryFragment.this, false, 1, null);
            }
        }, null, null, 50, null), new PlaceHolderModel(PlaceHoldersUIData.CASINO_EMPTY_CATEGORY_PLACEHOLDER, null, null, null, null, null, 62, null), new PlaceHolderModel(PlaceHoldersUIData.NO_INTERNET_PLACEHOLDER, null, valueOf, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$setUpRecyclerView$noInternetModel$1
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
                CategoryFragment.startLoading$default(CategoryFragment.this, false, 1, null);
            }
        }, null, null, 50, null), new Function1<CasinoGame, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$setUpRecyclerView$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CasinoGame casinoGame) {
                invoke2(casinoGame);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(CasinoGame it) {
                CasinoCategoryViewModel viewModel;
                Intrinsics.checkNotNullParameter(it, "it");
                viewModel = CategoryFragment.this.getViewModel();
                Integer value = viewModel.getDisableStatusCodeLiveData().getValue();
                if (value != null && value.intValue() == 4) {
                    BaseFragment.openBanDialog$default(CategoryFragment.this, 4, false, 2, null);
                } else if (value != null && value.intValue() == 2) {
                    BaseFragment.openBanDialog$default(CategoryFragment.this, 2, false, 2, null);
                } else {
                    CategoryFragment.this.openGame(it);
                }
            }
        });
        EpoxyRecyclerView epoxyRecyclerView = getBinding().epoxyGames;
        CategoryController categoryController = this.gamesEpoxyController;
        if (categoryController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gamesEpoxyController");
            categoryController = null;
        }
        epoxyRecyclerView.setController(categoryController);
        getBinding().epoxyGames.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$setUpRecyclerView$2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                CasinoCategoryViewModel viewModel;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (recyclerView.canScrollVertically(1) || i2 <= 0 || !CategoryFragment.this.isClickAllowed()) {
                    return;
                }
                viewModel = CategoryFragment.this.getViewModel();
                viewModel.loadNextPage();
            }
        });
    }

    private final void observe(LifecycleOwner lifecycleOwner) {
        getViewModel().getGames().observe(lifecycleOwner, new CategoryFragment$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends CasinoGame>, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$observe$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends CasinoGame> list) {
                invoke2((List<CasinoGame>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(List<CasinoGame> list) {
                CategoryController categoryController;
                categoryController = CategoryFragment.this.gamesEpoxyController;
                if (categoryController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gamesEpoxyController");
                    categoryController = null;
                }
                Intrinsics.checkNotNull(list);
                categoryController.setGames(list);
            }
        }));
        getViewModel().getUserBalanceLiveData().observe(lifecycleOwner, new CategoryFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CategoryFragment$observe$2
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
                FragmentCasinoCategoryBinding binding;
                binding = CategoryFragment.this.getBinding();
                binding.actionBar.updateBalance(str);
            }
        }));
        FlowExtentionsKt.repeatOnLifecycle(FlowKt.onEach(getViewModel().getErrorMessageFlow(), new CategoryFragment$observe$3(this, null)), lifecycleOwner);
        FlowExtentionsKt.repeatOnLifecycle(FlowKt.onEach(getViewModel().getNetworkStateFlow(), new CategoryFragment$observe$4(this, null)), lifecycleOwner);
    }
}
