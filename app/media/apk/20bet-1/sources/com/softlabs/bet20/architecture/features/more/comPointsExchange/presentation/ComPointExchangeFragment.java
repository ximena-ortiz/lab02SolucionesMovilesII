package com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.betslip.presentation.KeyboardView;
import com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel;
import com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangedState;
import com.softlabs.bet20.databinding.DialogExchangeBinding;
import com.softlabs.core.extensions.CurrencyKt;
import com.softlabs.core.utils.CurrencyUtilKt;
import com.softlabs.userinfo.domain.user.domain.UserComPointsData;
import java.util.Locale;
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
import org.koin.core.qualifier.Qualifier;
/* compiled from: ComPointExchangeDialog.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010#\u001a\u00020\fH\u0016J\b\u0010$\u001a\u00020 H\u0002J\b\u0010%\u001a\u00020 H\u0002J\b\u0010&\u001a\u00020 H\u0002J\b\u0010'\u001a\u00020 H\u0002J\b\u0010(\u001a\u00020 H\u0002J\u0012\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u001a\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020/2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u00100\u001a\u00020 H\u0002J\u0010\u00101\u001a\u00020 2\u0006\u00102\u001a\u00020\u000eH\u0002J\u0010\u00103\u001a\u00020 2\u0006\u00102\u001a\u00020\u000eH\u0002J\b\u00104\u001a\u00020 H\u0002J\b\u00105\u001a\u00020 H\u0002J\b\u00106\u001a\u00020 H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001c\u0010\u001d¨\u00067"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/presentation/ComPointExchangeFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "amount", "", "binding", "Lcom/softlabs/bet20/databinding/DialogExchangeBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/DialogExchangeBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "comPoints", "", "currency", "", "exchangeRate", "exchangedComPoints", "homeModel", "Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "getHomeModel", "()Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "homeModel$delegate", "Lkotlin/Lazy;", "typeArgument", "userId", "", "viewModel", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/presentation/ComPointExchangeViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/presentation/ComPointExchangeViewModel;", "viewModel$delegate", "clearComPoint", "", "completeLoading", "exchangeAmount", "getTheme", "initClearBtn", "initExchangeBtn", "initViewFromError", "initViews", "initializeKeyboard", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "responseFromExchange", "setError", "message", "setErrorInTextChange", "setUpEditText", "showErrorSnack", "startLoading", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComPointExchangeFragment extends BottomSheetDialogFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ComPointExchangeFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/DialogExchangeBinding;", 0))};
    public static final int $stable = 8;
    private double amount;
    private final ViewBindingProperty binding$delegate;
    private int comPoints;
    private String currency;
    private double exchangeRate;
    private int exchangedComPoints;
    private final Lazy homeModel$delegate;
    private String typeArgument;
    private long userId;
    private final Lazy viewModel$delegate;

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.AppBottomSheetDialogTheme;
    }

    public ComPointExchangeFragment() {
        super(R.layout.dialog_exchange);
        this.currency = "";
        this.typeArgument = "";
        final ComPointExchangeFragment comPointExchangeFragment = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$special$$inlined$sharedViewModel$default$1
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
        this.homeModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<HomeViewModel>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$special$$inlined$sharedViewModel$default$2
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
                Function0 function02 = function0;
                Function0 function03 = r4;
                Function0 function04 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function02.invoke()).getViewModelStore();
                if (function03 == null || (defaultViewModelCreationExtras = (CreationExtras) function03.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(HomeViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ComPointExchangeViewModel>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ComPointExchangeViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ComPointExchangeViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(comPointExchangeFragment, new Function1<ComPointExchangeFragment, DialogExchangeBinding>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final DialogExchangeBinding invoke(ComPointExchangeFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return DialogExchangeBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeViewModel getHomeModel() {
        return (HomeViewModel) this.homeModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComPointExchangeViewModel getViewModel() {
        return (ComPointExchangeViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DialogExchangeBinding getBinding() {
        return (DialogExchangeBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initializeKeyboard();
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(GlobalKt.ARG_VIP_TYPE) : null;
        if (string == null) {
            string = "";
        }
        this.typeArgument = string;
        initViews();
        setUpEditText();
        initExchangeBtn();
        responseFromExchange();
        initClearBtn();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        onCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ComPointExchangeFragment.onCreateDialog$lambda$1(onCreateDialog, dialogInterface);
            }
        });
        return onCreateDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$1(Dialog dialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        KeyEvent.Callback findViewById = bottomSheetDialog != null ? bottomSheetDialog.findViewById(R.id.design_bottom_sheet) : null;
        FrameLayout frameLayout = findViewById instanceof FrameLayout ? (FrameLayout) findViewById : null;
        if (frameLayout != null) {
            BottomSheetBehavior.from(frameLayout).setState(3);
        }
    }

    private final void initViews() {
        getViewModel().getUserComPointsLiveData().observe(getViewLifecycleOwner(), new ComPointExchangeDialogKt$sam$androidx_lifecycle_Observer$0(new Function1<UserComPointsData, Unit>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$initViews$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserComPointsData userComPointsData) {
                invoke2(userComPointsData);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(UserComPointsData userComPointsData) {
                ComPointExchangeViewModel viewModel;
                ComPointExchangeViewModel viewModel2;
                DialogExchangeBinding binding;
                String str;
                String str2;
                DialogExchangeBinding binding2;
                DialogExchangeBinding binding3;
                DialogExchangeBinding binding4;
                double d;
                DialogExchangeBinding binding5;
                double d2;
                String str3;
                DialogExchangeBinding binding6;
                DialogExchangeBinding binding7;
                ComPointExchangeFragment comPointExchangeFragment = ComPointExchangeFragment.this;
                viewModel = comPointExchangeFragment.getViewModel();
                comPointExchangeFragment.currency = CurrencyKt.orEuro(viewModel.getCurrencyLiveData().getValue());
                ComPointExchangeFragment comPointExchangeFragment2 = ComPointExchangeFragment.this;
                viewModel2 = comPointExchangeFragment2.getViewModel();
                comPointExchangeFragment2.userId = viewModel2.getUserId();
                binding = ComPointExchangeFragment.this.getBinding();
                TextView textView = binding.currencyExchangeTextView;
                str = ComPointExchangeFragment.this.currency;
                textView.setText(CurrencyUtilKt.getCurrencySymbol(str));
                str2 = ComPointExchangeFragment.this.typeArgument;
                if (Intrinsics.areEqual(str2, "CASINO")) {
                    ComPointExchangeFragment.this.exchangeRate = userComPointsData.getUserComPointsRate().getComPointCasinoRate() * 100.0d;
                    binding6 = ComPointExchangeFragment.this.getBinding();
                    binding6.imageComPoints.setImageResource(R.drawable.ic_brilliant);
                    binding7 = ComPointExchangeFragment.this.getBinding();
                    binding7.comPointsExchangeTextView.setText(ComPointExchangeFragment.this.getString(R.string.compoints_sport, String.valueOf(userComPointsData.getUserComPointsAmount().getComPointCasinoAmount())));
                    ComPointExchangeFragment.this.comPoints = userComPointsData.getUserComPointsAmount().getComPointCasinoAmount();
                } else if (Intrinsics.areEqual(str2, "SPORT")) {
                    ComPointExchangeFragment.this.exchangeRate = userComPointsData.getUserComPointsRate().getComPointSportRate() * 100.0d;
                    binding2 = ComPointExchangeFragment.this.getBinding();
                    binding2.imageComPoints.setImageResource(R.drawable.ic_coin);
                    binding3 = ComPointExchangeFragment.this.getBinding();
                    binding3.comPointsExchangeTextView.setText(ComPointExchangeFragment.this.getString(R.string.compoints_sport, String.valueOf(userComPointsData.getUserComPointsAmount().getComPointSportAmount())));
                    ComPointExchangeFragment.this.comPoints = userComPointsData.getUserComPointsAmount().getComPointSportAmount();
                }
                binding4 = ComPointExchangeFragment.this.getBinding();
                TextView textView2 = binding4.amountExchangeTextView;
                d = ComPointExchangeFragment.this.amount;
                textView2.setText(CurrencyUtilKt.formatNumberByLocale(Double.valueOf(d)));
                binding5 = ComPointExchangeFragment.this.getBinding();
                TextView textView3 = binding5.exchangeRateTextView;
                d2 = ComPointExchangeFragment.this.exchangeRate;
                Float valueOf = Float.valueOf((float) d2);
                str3 = ComPointExchangeFragment.this.currency;
                textView3.setText(ComPointExchangeFragment.this.getString(R.string.exchange_rate, CurrencyUtilKt.formatAmount(valueOf, str3)));
            }
        }));
    }

    private final void initClearBtn() {
        getBinding().clearComPointsButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ComPointExchangeFragment.initClearBtn$lambda$2(ComPointExchangeFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initClearBtn$lambda$2(ComPointExchangeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.clearComPoint();
    }

    private final void initExchangeBtn() {
        getBinding().exchangeCurrencyButton.setDisabled();
        getBinding().exchangeCurrencyButton.setText(R.string.exchange);
        getBinding().exchangeCurrencyButton.setClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ComPointExchangeFragment.initExchangeBtn$lambda$3(ComPointExchangeFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initExchangeBtn$lambda$3(ComPointExchangeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startLoading();
        ComPointExchangeViewModel viewModel = this$0.getViewModel();
        long j = this$0.userId;
        String lowerCase = this$0.typeArgument.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int i = this$0.exchangedComPoints;
        viewModel.exchangeData(j, lowerCase, i, this$0.currency, i, this$0.amount);
    }

    private final void responseFromExchange() {
        getViewModel().getExchangeLiveData().observe(getViewLifecycleOwner(), new ComPointExchangeDialogKt$sam$androidx_lifecycle_Observer$0(new Function1<ExchangedState, Unit>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$responseFromExchange$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExchangedState exchangedState) {
                invoke2(exchangedState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(ExchangedState exchangedState) {
                DialogExchangeBinding binding;
                DialogExchangeBinding binding2;
                HomeViewModel homeModel;
                int i;
                if (exchangedState instanceof ExchangedState.Success) {
                    ComPointExchangeFragment.this.completeLoading();
                    FragmentActivity requireActivity = ComPointExchangeFragment.this.requireActivity();
                    BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
                    if (baseActivity != null) {
                        ComPointExchangeFragment comPointExchangeFragment = ComPointExchangeFragment.this;
                        i = comPointExchangeFragment.exchangedComPoints;
                        String string = comPointExchangeFragment.getString(R.string.successfully_exchanged, String.valueOf(i));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        BaseActivity.showSuccessBalloonSnack$default(baseActivity, new BalloonSnack.MessageResourceType.Message(string), null, BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.SUCCESS, null, 18, null);
                    }
                    ComPointExchangeFragment.this.clearComPoint();
                    binding2 = ComPointExchangeFragment.this.getBinding();
                    binding2.exchangeCurrencyButton.setDisabled();
                    homeModel = ComPointExchangeFragment.this.getHomeModel();
                    HomeViewModel.startSessionValidationJob$default(homeModel, null, 1, null);
                } else if (exchangedState instanceof ExchangedState.Error) {
                    ComPointExchangeFragment.this.completeLoading();
                    binding = ComPointExchangeFragment.this.getBinding();
                    binding.exchangeCurrencyButton.setDisabled();
                    ComPointExchangeFragment comPointExchangeFragment2 = ComPointExchangeFragment.this;
                    String message = ((ExchangedState.Error) exchangedState).getMessage();
                    if (message == null) {
                        message = ComPointExchangeFragment.this.getString(R.string.somethingWentWrong);
                        Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                    }
                    comPointExchangeFragment2.setError(message);
                    ComPointExchangeFragment.this.clearComPoint();
                } else if (exchangedState instanceof ExchangedState.DefaultError) {
                    ComPointExchangeFragment.this.completeLoading();
                    ComPointExchangeFragment.this.showErrorSnack();
                    ComPointExchangeFragment.this.clearComPoint();
                } else {
                    ComPointExchangeFragment.this.showErrorSnack();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void completeLoading() {
        getBinding().keyboardExchange.setEnabledNumberType();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(true);
        }
        Editable text = getBinding().comPointsExchangedEditText.getText();
        if (text != null) {
            text.clear();
        }
        getBinding().comPointsExchangedEditText.setEnabled(true);
        ImageView clearComPointsButton = getBinding().clearComPointsButton;
        Intrinsics.checkNotNullExpressionValue(clearComPointsButton, "clearComPointsButton");
        clearComPointsButton.setVisibility(0);
        getBinding().editTextContainerExchange.setBackgroundResource(R.drawable.bg_textinput_border_exchange);
        TextView textView = getBinding().infoStateExchangeTextView;
        Resources resources = getResources();
        FragmentActivity activity = getActivity();
        textView.setTextColor(resources.getColor(R.color.dtGrayFont, activity != null ? activity.getTheme() : null));
        getBinding().exchangeCurrencyButton.endAnimation();
    }

    private final void startLoading() {
        getBinding().keyboardExchange.setDisabledNumberInput();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        getBinding().comPointsExchangedEditText.setEnabled(false);
        getBinding().exchangeCurrencyButton.startAnimation();
        getBinding().editTextContainerExchange.setBackgroundResource(R.drawable.bg_exchange_item);
        ImageView clearComPointsButton = getBinding().clearComPointsButton;
        Intrinsics.checkNotNullExpressionValue(clearComPointsButton, "clearComPointsButton");
        clearComPointsButton.setVisibility(8);
        TextView textView = getBinding().infoStateExchangeTextView;
        Resources resources = getResources();
        FragmentActivity activity = getActivity();
        textView.setTextColor(resources.getColor(R.color.dtGrayFont50, activity != null ? activity.getTheme() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setError(String str) {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.showErrorBalloonSnack(new BalloonSnack.MessageResourceType.Message(str), BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.ERROR);
        }
        getBinding().infoStateExchangeTextView.setText(str);
        TextView textView = getBinding().infoStateExchangeTextView;
        Resources resources = getResources();
        FragmentActivity activity = getActivity();
        textView.setTextColor(resources.getColor(R.color.salmon, activity != null ? activity.getTheme() : null));
        getBinding().editTextContainerExchange.setBackgroundResource(R.drawable.bg_textinput_border_exchange_error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorSnack() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.showErrorBalloonSnack(new BalloonSnack.MessageResourceType.MessageId(R.string.somethingWentWrong), BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setErrorInTextChange(String str) {
        getBinding().infoStateExchangeTextView.setText(str);
        TextView textView = getBinding().infoStateExchangeTextView;
        Resources resources = getResources();
        FragmentActivity activity = getActivity();
        textView.setTextColor(resources.getColor(R.color.salmon, activity != null ? activity.getTheme() : null));
        getBinding().editTextContainerExchange.setBackgroundResource(R.drawable.bg_textinput_border_exchange_error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initViewFromError() {
        getBinding().infoStateExchangeTextView.setText(getResources().getText(R.string.enter_the_numbers_of_coins));
        TextView textView = getBinding().infoStateExchangeTextView;
        Resources resources = getResources();
        FragmentActivity activity = getActivity();
        textView.setTextColor(resources.getColor(R.color.dtGrayFont, activity != null ? activity.getTheme() : null));
        getBinding().editTextContainerExchange.setBackgroundResource(R.drawable.bg_textinput_border_exchange);
    }

    private final void setUpEditText() {
        getBinding().comPointsExchangedEditText.addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$setUpEditText$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                DialogExchangeBinding binding;
                DialogExchangeBinding binding2;
                String exchangeAmount;
                DialogExchangeBinding binding3;
                DialogExchangeBinding binding4;
                int i4;
                String exchangeAmount2;
                int i5;
                int i6;
                DialogExchangeBinding binding5;
                DialogExchangeBinding binding6;
                if ((charSequence == null || charSequence.length() == 0) || Long.parseLong(charSequence.toString()) <= 0) {
                    binding = ComPointExchangeFragment.this.getBinding();
                    binding.exchangeCurrencyButton.setDisabled();
                    binding2 = ComPointExchangeFragment.this.getBinding();
                    TextView textView = binding2.amountExchangeTextView;
                    exchangeAmount = ComPointExchangeFragment.this.exchangeAmount(0);
                    textView.setText(exchangeAmount);
                    return;
                }
                ComPointExchangeFragment.this.initViewFromError();
                binding3 = ComPointExchangeFragment.this.getBinding();
                binding3.exchangeCurrencyButton.setEnabled();
                ComPointExchangeFragment.this.exchangedComPoints = Integer.parseInt(charSequence.toString());
                binding4 = ComPointExchangeFragment.this.getBinding();
                TextView textView2 = binding4.amountExchangeTextView;
                ComPointExchangeFragment comPointExchangeFragment = ComPointExchangeFragment.this;
                i4 = comPointExchangeFragment.exchangedComPoints;
                exchangeAmount2 = comPointExchangeFragment.exchangeAmount(i4);
                textView2.setText(exchangeAmount2);
                i5 = ComPointExchangeFragment.this.exchangedComPoints;
                i6 = ComPointExchangeFragment.this.comPoints;
                if (i5 > i6) {
                    binding6 = ComPointExchangeFragment.this.getBinding();
                    binding6.exchangeCurrencyButton.setDisabled();
                    ComPointExchangeFragment comPointExchangeFragment2 = ComPointExchangeFragment.this;
                    String string = comPointExchangeFragment2.getString(R.string.not_enough_coins);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    comPointExchangeFragment2.setErrorInTextChange(string);
                    return;
                }
                binding5 = ComPointExchangeFragment.this.getBinding();
                binding5.exchangeCurrencyButton.setEnabled();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String exchangeAmount(int i) {
        return CurrencyUtilKt.formatNumberByLocale(Double.valueOf((i / 100.0d) * this.exchangeRate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearComPoint() {
        initViewFromError();
        Editable text = getBinding().comPointsExchangedEditText.getText();
        if (text != null) {
            text.clear();
        }
        this.exchangedComPoints = 0;
        this.amount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        getBinding().amountExchangeTextView.setText(CurrencyUtilKt.formatNumberByLocale(Double.valueOf(this.amount)));
    }

    private final void initializeKeyboard() {
        if (getHomeModel().isCustomKeyboardEnabled()) {
            getBinding().keyboardExchange.setVisibility(0);
            getBinding().comPointsExchangedEditText.setShowSoftInputOnFocus(false);
            getBinding().keyboardExchange.inputTypeNumber();
            getBinding().keyboardExchange.setOnKeysPressed(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$initializeKeyboard$1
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
                    DialogExchangeBinding binding;
                    DialogExchangeBinding binding2;
                    DialogExchangeBinding binding3;
                    DialogExchangeBinding binding4;
                    Intrinsics.checkNotNullParameter(it, "it");
                    binding = ComPointExchangeFragment.this.getBinding();
                    String valueOf = String.valueOf(binding.comPointsExchangedEditText.getText());
                    if (Intrinsics.areEqual(valueOf, "0") && !Intrinsics.areEqual(it, ".")) {
                        valueOf = "";
                    }
                    String str = valueOf;
                    if (((str.length() == 0) || StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null)) && Intrinsics.areEqual(it, ".")) {
                        return;
                    }
                    binding2 = ComPointExchangeFragment.this.getBinding();
                    TextInputEditText textInputEditText = binding2.comPointsExchangedEditText;
                    textInputEditText.setText(valueOf + it);
                    binding3 = ComPointExchangeFragment.this.getBinding();
                    TextInputEditText textInputEditText2 = binding3.comPointsExchangedEditText;
                    binding4 = ComPointExchangeFragment.this.getBinding();
                    textInputEditText2.setSelection(binding4.comPointsExchangedEditText.length());
                }
            });
            getBinding().keyboardExchange.setOnDelete(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$initializeKeyboard$2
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
                    DialogExchangeBinding binding;
                    DialogExchangeBinding binding2;
                    DialogExchangeBinding binding3;
                    DialogExchangeBinding binding4;
                    binding = ComPointExchangeFragment.this.getBinding();
                    String valueOf = String.valueOf(binding.comPointsExchangedEditText.getText());
                    if (valueOf.length() > 0) {
                        binding2 = ComPointExchangeFragment.this.getBinding();
                        TextInputEditText textInputEditText = binding2.comPointsExchangedEditText;
                        String substring = valueOf.substring(0, valueOf.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        textInputEditText.setText(substring);
                        binding3 = ComPointExchangeFragment.this.getBinding();
                        TextInputEditText textInputEditText2 = binding3.comPointsExchangedEditText;
                        binding4 = ComPointExchangeFragment.this.getBinding();
                        textInputEditText2.setSelection(binding4.comPointsExchangedEditText.length());
                    }
                }
            });
            getBinding().comPointsExchangedEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    ComPointExchangeFragment.initializeKeyboard$lambda$4(ComPointExchangeFragment.this, view, z);
                }
            });
            return;
        }
        getBinding().comPointsExchangedEditText.setShowSoftInputOnFocus(true);
        getBinding().comPointsExchangedEditText.setFocusable(true);
        getBinding().comPointsExchangedEditText.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeKeyboard$lambda$4(ComPointExchangeFragment this$0, View view, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (view.hasFocus()) {
            KeyboardView keyboardExchange = this$0.getBinding().keyboardExchange;
            Intrinsics.checkNotNullExpressionValue(keyboardExchange, "keyboardExchange");
            keyboardExchange.setVisibility(0);
        }
    }
}
