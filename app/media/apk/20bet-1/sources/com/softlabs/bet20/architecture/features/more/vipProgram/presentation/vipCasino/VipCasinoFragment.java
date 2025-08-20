package com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.softlabs.bet20.BuildConfig;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils;
import com.softlabs.bet20.architecture.features.more.morePresentation.MoreFragment;
import com.softlabs.bet20.architecture.features.more.vipProgram.VipProgramType;
import com.softlabs.bet20.architecture.features.more.vipProgram.data.models.VipCasinoWidgetData;
import com.softlabs.bet20.architecture.features.more.vipProgram.presentation.MapVipWidgetDataToPresentationKt;
import com.softlabs.bet20.architecture.features.more.vipProgram.view.VipProgramProgressBarCustomView;
import com.softlabs.bet20.architecture.features.web.presentation.WebContentType;
import com.softlabs.bet20.databinding.FragmentVipCasinoBinding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: VipCasinoFragment.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001bH\u0002J\u001a\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u001bH\u0002J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/presentation/vipCasino/VipCasinoFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "Lorg/koin/core/component/KoinComponent;", "()V", "binding", "Lcom/softlabs/bet20/databinding/FragmentVipCasinoBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentVipCasinoBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "vipCasinoViewModel", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/presentation/vipCasino/VipCasinoViewModel;", "getVipCasinoViewModel", "()Lcom/softlabs/bet20/architecture/features/more/vipProgram/presentation/vipCasino/VipCasinoViewModel;", "vipCasinoViewModel$delegate", "goToExchange", "", "inMaxLevel", "inProgress", "vipCasinoWidgetData", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/models/VipCasinoWidgetData;", "initViewModel", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "openWebView", "setMaximumLevel", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VipCasinoFragment extends BaseFragment implements KoinComponent {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(VipCasinoFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentVipCasinoBinding;", 0))};
    public static final int $stable = 8;
    private final ViewBindingProperty binding$delegate;
    private final Lazy imageViewUtils$delegate;
    private final Lazy navigationUtil$delegate;
    private final Lazy vipCasinoViewModel$delegate;

    public VipCasinoFragment() {
        super(R.layout.fragment_vip_casino);
        final VipCasinoFragment vipCasinoFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.vipCasinoViewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<VipCasinoViewModel>() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final VipCasinoViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(VipCasinoViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final VipCasinoFragment vipCasinoFragment2 = this;
        this.imageViewUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ImageViewUtils invoke() {
                ComponentCallbacks componentCallbacks = vipCasinoFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ImageViewUtils.class), r2, r3);
            }
        });
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(vipCasinoFragment, new Function1<VipCasinoFragment, FragmentVipCasinoBinding>() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentVipCasinoBinding invoke(VipCasinoFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentVipCasinoBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<ParametersHolder> function02 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                FragmentManager supportFragmentManager;
                Object[] objArr = new Object[1];
                FragmentActivity activity = VipCasinoFragment.this.getActivity();
                objArr[0] = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentById(R.id.navHostFragment);
                return ParametersHolderKt.parametersOf(objArr);
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = vipCasinoFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function02);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final VipCasinoViewModel getVipCasinoViewModel() {
        return (VipCasinoViewModel) this.vipCasinoViewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageViewUtils getImageViewUtils() {
        return (ImageViewUtils) this.imageViewUtils$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentVipCasinoBinding getBinding() {
        return (FragmentVipCasinoBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewModel();
        openWebView();
        goToExchange();
    }

    private final void initViewModel() {
        getVipCasinoViewModel().getComPointCasinoAmountLiveData().observe(getViewLifecycleOwner(), new VipCasinoFragment$sam$androidx_lifecycle_Observer$0(new Function1<Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoFragment$initViewModel$1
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
                FragmentVipCasinoBinding binding;
                binding = VipCasinoFragment.this.getBinding();
                binding.compointsTextViewCasino.setText(VipCasinoFragment.this.getString(R.string.compoints_sport, String.valueOf(num)));
            }
        }));
        getVipCasinoViewModel().getVipCasinoWidgetData();
        getVipCasinoViewModel().getVipCasinoLiveData().observe(getViewLifecycleOwner(), new VipCasinoFragment$sam$androidx_lifecycle_Observer$0(new Function1<VipCasinoWidgetData, Unit>() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoFragment$initViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(VipCasinoWidgetData vipCasinoWidgetData) {
                invoke2(vipCasinoWidgetData);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(VipCasinoWidgetData vipCasinoWidgetData) {
                FragmentVipCasinoBinding binding;
                ImageViewUtils imageViewUtils;
                FragmentVipCasinoBinding binding2;
                ImageViewUtils imageViewUtils2;
                FragmentVipCasinoBinding binding3;
                FragmentVipCasinoBinding binding4;
                FragmentVipCasinoBinding binding5;
                FragmentVipCasinoBinding binding6;
                VipCasinoFragment vipCasinoFragment = VipCasinoFragment.this;
                Intrinsics.checkNotNull(vipCasinoWidgetData);
                vipCasinoFragment.setMaximumLevel(vipCasinoWidgetData);
                binding = VipCasinoFragment.this.getBinding();
                ImageView imageCurrentLevelCasino = binding.imageCurrentLevelCasino;
                Intrinsics.checkNotNullExpressionValue(imageCurrentLevelCasino, "imageCurrentLevelCasino");
                String currentLevelIcon = vipCasinoWidgetData.getCurrentLevelIcon();
                imageViewUtils = VipCasinoFragment.this.getImageViewUtils();
                MapVipWidgetDataToPresentationKt.setLevelIcon(imageCurrentLevelCasino, currentLevelIcon, R.drawable.ic_def_vip_casino, imageViewUtils);
                binding2 = VipCasinoFragment.this.getBinding();
                ImageView imageNextLevelCasino = binding2.imageNextLevelCasino;
                Intrinsics.checkNotNullExpressionValue(imageNextLevelCasino, "imageNextLevelCasino");
                String nextLevelIcon = vipCasinoWidgetData.getNextLevelIcon();
                imageViewUtils2 = VipCasinoFragment.this.getImageViewUtils();
                MapVipWidgetDataToPresentationKt.setLevelIcon(imageNextLevelCasino, nextLevelIcon, R.drawable.ic_def_vip_casino, imageViewUtils2);
                binding3 = VipCasinoFragment.this.getBinding();
                binding3.maxCompointsTextViewCasino.setText(vipCasinoWidgetData.getMaxComPoint());
                binding4 = VipCasinoFragment.this.getBinding();
                binding4.currentCompointsTextViewCasino.setText(vipCasinoWidgetData.getCurrentComPoint());
                binding5 = VipCasinoFragment.this.getBinding();
                binding5.currentLevelTextViewCasino.setText(vipCasinoWidgetData.getCurrentLevel());
                binding6 = VipCasinoFragment.this.getBinding();
                binding6.vipCasinoRewardTextView.setText(vipCasinoWidgetData.getVipCasinoRewards());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMaximumLevel(VipCasinoWidgetData vipCasinoWidgetData) {
        if (StringsKt.equals$default(vipCasinoWidgetData.getCurrentLevel(), getString(R.string.maximum_level), false, 2, null)) {
            inMaxLevel();
        } else {
            inProgress(vipCasinoWidgetData);
        }
    }

    private final void inMaxLevel() {
        getBinding().progressBarCasino.setMaximumLevel();
        getBinding().imageNextLevelCasino.setVisibility(8);
        getBinding().animationLevelViewCasino.setVisibility(8);
        getBinding().imageNextLevelCasino.setVisibility(4);
        getBinding().linearLayoutProgressCasino.setVisibility(8);
        getBinding().imageMaxLevelCasino.setVisibility(0);
        getBinding().linearLayoutNextLevelCasino.setVisibility(8);
        getBinding().mainCardCasino.getLayoutParams().height = -2;
        getBinding().mainCardCasino.requestLayout();
        Fragment parentFragment = getParentFragment();
        MoreFragment moreFragment = parentFragment instanceof MoreFragment ? (MoreFragment) parentFragment : null;
        if (moreFragment != null) {
            moreFragment.requestViewPagerLayout();
        }
    }

    private final void inProgress(VipCasinoWidgetData vipCasinoWidgetData) {
        getBinding().vipCasinoRewardTextView.setTextAppearance(R.style.YellowBold12);
        getBinding().animationLevelViewCasino.setVisibility(0);
        getBinding().imageNextLevelCasino.setVisibility(0);
        getBinding().linearLayoutProgressCasino.setVisibility(0);
        getBinding().imageMaxLevelCasino.setVisibility(8);
        getBinding().vipCasinoRewardTextView.setText(getString(R.string.vip_sport_reward, vipCasinoWidgetData.getVipCasinoRewards()));
        VipProgramProgressBarCustomView vipProgramProgressBarCustomView = getBinding().progressBarCasino;
        String maxComPoint = vipCasinoWidgetData.getMaxComPoint();
        int parseInt = maxComPoint != null ? Integer.parseInt(maxComPoint) : 0;
        String currentComPoint = vipCasinoWidgetData.getCurrentComPoint();
        int parseInt2 = currentComPoint != null ? Integer.parseInt(currentComPoint) : 0;
        String minComPoint = vipCasinoWidgetData.getMinComPoint();
        vipProgramProgressBarCustomView.setProgress(parseInt, parseInt2, minComPoint != null ? Integer.parseInt(minComPoint) : 0);
    }

    private final void openWebView() {
        getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipCasinoFragment.openWebView$lambda$0(VipCasinoFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openWebView$lambda$0(VipCasinoFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        NavigationUtil navigationUtil = this$0.getNavigationUtil();
        String string = this$0.getString(R.string.vipCasino);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        navigationUtil.openWebView((r21 & 1) != 0 ? null : BuildConfig.VIP_CASINO_URL, string, (r21 & 4) != 0 ? null : GlobalKt.URL_TYPE_CASINO, (r21 & 8) != 0 ? false : true, (r21 & 16) != 0 ? false : false, (r21 & 32) != 0 ? false : true, (r21 & 64) != 0 ? WebContentType.OTHER.INSTANCE : null, (r21 & 128) != 0 ? false : false);
    }

    private final void goToExchange() {
        getBinding().exchangeButtonCasino.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.more.vipProgram.presentation.vipCasino.VipCasinoFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipCasinoFragment.goToExchange$lambda$1(VipCasinoFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void goToExchange$lambda$1(VipCasinoFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getNavigationUtil().navigateToExchangeFragmentDialog(VipProgramType.CASINO);
    }
}
