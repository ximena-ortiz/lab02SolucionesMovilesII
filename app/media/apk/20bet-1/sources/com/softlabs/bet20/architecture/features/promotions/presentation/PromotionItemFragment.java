package com.softlabs.bet20.architecture.features.promotions.presentation;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentCallbacks;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.airbnb.epoxy.EpoxyItemSpacingDecorator;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.common.utlis.MetricsUtilsKt;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.promotions.domain.models.PromotionsState;
import com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.PromotionsController;
import com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionItem;
import com.softlabs.bet20.architecture.features.web.domain.CashType;
import com.softlabs.bet20.architecture.features.web.presentation.WebContentType;
import com.softlabs.bet20.databinding.FragmentPromotionItemBinding;
import com.softlabs.core.domain.enums.PromotionsType;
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
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: PromotionItemFragment.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020#H\u0002J\u001a\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020#H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\u001f\u0010 ¨\u0006."}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/presentation/PromotionItemFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/FragmentPromotionItemBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentPromotionItemBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "epoxyController", "Lcom/softlabs/bet20/architecture/features/promotions/presentation/epoxy/PromotionsController;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "typeFiltered", "", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "getUserAlreadyLoggedInManager", "()Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "userAlreadyLoggedInManager$delegate", "viewModel", "Lcom/softlabs/bet20/architecture/features/promotions/presentation/PromotionsViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/promotions/presentation/PromotionsViewModel;", "viewModel$delegate", "copyToClipboard", "", PromotionItemFragment.PROMOCODE, "", "initRecyclerView", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "subscribeUI", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PromotionItemFragment extends BaseFragment {
    private static final String ARG_TYPE = "arg_type";
    private static final String PROMOCODE = "promocode";
    private final Lazy amplitudeUtils$delegate;
    private final ViewBindingProperty binding$delegate;
    private PromotionsController epoxyController;
    private final Lazy navigationUtil$delegate;
    private int typeFiltered;
    private final Lazy userAlreadyLoggedInManager$delegate;
    private final Lazy viewModel$delegate;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PromotionItemFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentPromotionItemBinding;", 0))};
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public PromotionItemFragment() {
        super(R.layout.fragment_promotion_item);
        final PromotionItemFragment promotionItemFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(promotionItemFragment, new Function1<PromotionItemFragment, FragmentPromotionItemBinding>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentPromotionItemBinding invoke(PromotionItemFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentPromotionItemBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PromotionsViewModel>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.promotions.presentation.PromotionsViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PromotionsViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PromotionsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), function04, 4, null);
            }
        });
        final PromotionItemFragment promotionItemFragment2 = this;
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = promotionItemFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
        this.userAlreadyLoggedInManager$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<UserAlreadyLoggedInManager>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UserAlreadyLoggedInManager invoke() {
                ComponentCallbacks componentCallbacks = promotionItemFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserAlreadyLoggedInManager.class), r2, r3);
            }
        });
        final Function0<ParametersHolder> function02 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                FragmentManager supportFragmentManager;
                Object[] objArr = new Object[1];
                FragmentActivity activity = PromotionItemFragment.this.getActivity();
                objArr[0] = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentById(R.id.navHostFragment);
                return ParametersHolderKt.parametersOf(objArr);
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = promotionItemFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function02);
            }
        });
    }

    private final FragmentPromotionItemBinding getBinding() {
        return (FragmentPromotionItemBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PromotionsViewModel getViewModel() {
        return (PromotionsViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserAlreadyLoggedInManager getUserAlreadyLoggedInManager() {
        return (UserAlreadyLoggedInManager) this.userAlreadyLoggedInManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        this.typeFiltered = arguments != null ? arguments.getInt(ARG_TYPE) : 0;
        getBinding().epoxy.addItemDecoration(new EpoxyItemSpacingDecorator(MetricsUtilsKt.toPix(16)));
        initRecyclerView();
        subscribeUI();
    }

    private final void initRecyclerView() {
        PromotionsController promotionsController = new PromotionsController(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$initRecyclerView$1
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
            public final void invoke2(String promocode) {
                UserAlreadyLoggedInManager userAlreadyLoggedInManager;
                AmplitudeUtils amplitudeUtils;
                NavigationUtil navigationUtil;
                Intrinsics.checkNotNullParameter(promocode, "promocode");
                userAlreadyLoggedInManager = PromotionItemFragment.this.getUserAlreadyLoggedInManager();
                if (userAlreadyLoggedInManager.isAuth()) {
                    if (promocode.length() > 0) {
                        PromotionItemFragment.this.copyToClipboard(promocode);
                        CashType cashType = CashType.DEPOSIT;
                        amplitudeUtils = PromotionItemFragment.this.getAmplitudeUtils();
                        amplitudeUtils.webOpenedEvents(null, cashType);
                        navigationUtil = PromotionItemFragment.this.getNavigationUtil();
                        navigationUtil.openPaySessionLoader(cashType);
                        return;
                    }
                    return;
                }
                PromotionItemFragment.this.showNeedLoginDialog();
            }
        }, new Function1<PromotionItem, Unit>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$initRecyclerView$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PromotionItem promotionItem) {
                invoke2(promotionItem);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(PromotionItem promotionItem) {
                UserAlreadyLoggedInManager userAlreadyLoggedInManager;
                AmplitudeUtils amplitudeUtils;
                NavigationUtil navigationUtil;
                Intrinsics.checkNotNullParameter(promotionItem, "promotionItem");
                userAlreadyLoggedInManager = PromotionItemFragment.this.getUserAlreadyLoggedInManager();
                if (userAlreadyLoggedInManager.isAuth()) {
                    if (promotionItem.getUrl().length() > 0) {
                        amplitudeUtils = PromotionItemFragment.this.getAmplitudeUtils();
                        amplitudeUtils.promotionPromoOpen(promotionItem.getId());
                        navigationUtil = PromotionItemFragment.this.getNavigationUtil();
                        String url = promotionItem.getUrl();
                        String promotionName = promotionItem.getPromotionName();
                        PromotionItemFragment promotionItemFragment = PromotionItemFragment.this;
                        if (promotionName.length() == 0) {
                            promotionName = promotionItemFragment.getString(R.string.promotions);
                            Intrinsics.checkNotNullExpressionValue(promotionName, "getString(...)");
                        }
                        navigationUtil.openWebView((r21 & 1) != 0 ? null : url, promotionName, (r21 & 4) != 0 ? null : null, (r21 & 8) != 0 ? false : true, (r21 & 16) != 0 ? false : false, (r21 & 32) != 0 ? false : false, (r21 & 64) != 0 ? WebContentType.OTHER.INSTANCE : WebContentType.PROMOTION.INSTANCE, (r21 & 128) != 0 ? false : false);
                        return;
                    }
                    BaseFragment.showErrorBalloonSnack$default(PromotionItemFragment.this, (int) R.string.wrongData1, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
                    return;
                }
                PromotionItemFragment.this.showNeedLoginDialog();
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$initRecyclerView$3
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
                PromotionsViewModel viewModel;
                viewModel = PromotionItemFragment.this.getViewModel();
                viewModel.getAllPromotionsData();
            }
        });
        this.epoxyController = promotionsController;
        getBinding().epoxy.setController(promotionsController);
    }

    private final void subscribeUI() {
        int i = this.typeFiltered;
        if (i == PromotionsType.ALL.getId()) {
            getViewModel().getAllPromotionsLiveData().observe(getViewLifecycleOwner(), new PromotionItemFragment$sam$androidx_lifecycle_Observer$0(new Function1<PromotionsState, Unit>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$subscribeUI$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PromotionsState promotionsState) {
                    invoke2(promotionsState);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(PromotionsState promotionsState) {
                    PromotionsController promotionsController;
                    promotionsController = PromotionItemFragment.this.epoxyController;
                    if (promotionsController != null) {
                        promotionsController.setData(promotionsState);
                    }
                }
            }));
        } else if (i == PromotionsType.SPORT.getId()) {
            getViewModel().getSportPromotionsLiveData().observe(getViewLifecycleOwner(), new PromotionItemFragment$sam$androidx_lifecycle_Observer$0(new Function1<PromotionsState, Unit>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$subscribeUI$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PromotionsState promotionsState) {
                    invoke2(promotionsState);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(PromotionsState promotionsState) {
                    PromotionsController promotionsController;
                    promotionsController = PromotionItemFragment.this.epoxyController;
                    if (promotionsController != null) {
                        promotionsController.setData(promotionsState);
                    }
                }
            }));
        } else if (i == PromotionsType.CASINO.getId()) {
            getViewModel().getCasinoPromotionsLiveData().observe(getViewLifecycleOwner(), new PromotionItemFragment$sam$androidx_lifecycle_Observer$0(new Function1<PromotionsState, Unit>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$subscribeUI$3
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PromotionsState promotionsState) {
                    invoke2(promotionsState);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(PromotionsState promotionsState) {
                    PromotionsController promotionsController;
                    promotionsController = PromotionItemFragment.this.epoxyController;
                    if (promotionsController != null) {
                        promotionsController.setData(promotionsState);
                    }
                }
            }));
        } else if (i == PromotionsType.VIP.getId()) {
            getViewModel().getVipPromotionsLiveData().observe(getViewLifecycleOwner(), new PromotionItemFragment$sam$androidx_lifecycle_Observer$0(new Function1<PromotionsState, Unit>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$subscribeUI$4
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PromotionsState promotionsState) {
                    invoke2(promotionsState);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(PromotionsState promotionsState) {
                    PromotionsController promotionsController;
                    promotionsController = PromotionItemFragment.this.epoxyController;
                    if (promotionsController != null) {
                        promotionsController.setData(promotionsState);
                    }
                }
            }));
        } else if (i == PromotionsType.OTHER.getId()) {
            getViewModel().getOtherPromotionsLiveData().observe(getViewLifecycleOwner(), new PromotionItemFragment$sam$androidx_lifecycle_Observer$0(new Function1<PromotionsState, Unit>() { // from class: com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment$subscribeUI$5
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PromotionsState promotionsState) {
                    invoke2(promotionsState);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(PromotionsState promotionsState) {
                    PromotionsController promotionsController;
                    promotionsController = PromotionItemFragment.this.epoxyController;
                    if (promotionsController != null) {
                        promotionsController.setData(promotionsState);
                    }
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void copyToClipboard(String str) {
        ClipboardManager clipboardManager = (ClipboardManager) requireContext().getSystemService("clipboard");
        ClipData newPlainText = ClipData.newPlainText(PROMOCODE, str);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(newPlainText);
        }
        if (Build.VERSION.SDK_INT < 33) {
            Toast.makeText(requireContext(), getString(R.string.promocodeCopied), 1).show();
        }
    }

    /* compiled from: PromotionItemFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/presentation/PromotionItemFragment$Companion;", "", "()V", "ARG_TYPE", "", "PROMOCODE", "newInstance", "Lcom/softlabs/bet20/architecture/features/promotions/presentation/PromotionItemFragment;", "type", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PromotionItemFragment newInstance(int i) {
            PromotionItemFragment promotionItemFragment = new PromotionItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(PromotionItemFragment.ARG_TYPE, i);
            promotionItemFragment.setArguments(bundle);
            return promotionItemFragment;
        }
    }
}
