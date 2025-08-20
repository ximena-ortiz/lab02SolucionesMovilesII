package com.softlabs.bet20.architecture.features.start.registration.presentation;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.RegistrationDetailsController;
import com.softlabs.bet20.databinding.FragmentSelectCountryBinding;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.network.model.response.common.Country;
import com.softlabs.network.model.response.common.Currency;
import com.softlabs.network.model.response.registration.Province;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import io.sentry.protocol.Device;
import java.util.HashMap;
import java.util.List;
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
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: SelectRegistrationDetailFragment.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010%\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010&\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0002J\u001a\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020 H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/SelectRegistrationDetailFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/FragmentSelectCountryBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentSelectCountryBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "countries", "", "Lcom/softlabs/network/model/response/common/Country;", "currencies", "Lcom/softlabs/network/model/response/common/Currency;", "epoxyController", "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/epoxy/RegistrationDetailsController;", Device.JsonKeys.MODEL, "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationViewModel;", "getModel", "()Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationViewModel;", "model$delegate", "Lkotlin/Lazy;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "searching", "", "type", "", "initArguments", "", "initializeAsCountry", "registrationPresentationModel", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationPresentationModel;", "initializeAsCurrency", "initializeAsPhone", "initializeAsProvince", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", FirebaseAnalytics.Event.SEARCH, "qString", "", "setUpSearch", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SelectRegistrationDetailFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(SelectRegistrationDetailFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentSelectCountryBinding;", 0))};
    public static final int $stable = 8;
    private final ViewBindingProperty binding$delegate;
    private List<Country> countries;
    private List<Currency> currencies;
    private RegistrationDetailsController epoxyController;
    private final Lazy model$delegate;
    private final Lazy navigationUtil$delegate;
    private boolean searching;
    private int type;

    public SelectRegistrationDetailFragment() {
        super(R.layout.fragment_select_country);
        final SelectRegistrationDetailFragment selectRegistrationDetailFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(selectRegistrationDetailFragment, new Function1<SelectRegistrationDetailFragment, FragmentSelectCountryBinding>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentSelectCountryBinding invoke(SelectRegistrationDetailFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentSelectCountryBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final SelectRegistrationDetailFragment selectRegistrationDetailFragment2 = this;
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(SelectRegistrationDetailFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = selectRegistrationDetailFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$special$$inlined$sharedViewModel$default$1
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
        this.model$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<RegistrationViewModel>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$special$$inlined$sharedViewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final RegistrationViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(RegistrationViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
    }

    private final FragmentSelectCountryBinding getBinding() {
        return (FragmentSelectCountryBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RegistrationViewModel getModel() {
        return (RegistrationViewModel) this.model$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initArguments();
        setUpSearch();
        getBinding().backImageView.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelectRegistrationDetailFragment.onViewCreated$lambda$0(SelectRegistrationDetailFragment.this, view2);
            }
        });
        getBinding().statusBarLine.setGuidelineBegin(getStatusBarHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(SelectRegistrationDetailFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hideKeyboard();
        this$0.getNavigationUtil().popBackStack();
    }

    private final void setUpSearch() {
        final FragmentSelectCountryBinding binding = getBinding();
        binding.searchImage.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectRegistrationDetailFragment.setUpSearch$lambda$3$lambda$1(SelectRegistrationDetailFragment.this, binding, view);
            }
        });
        EditText search = binding.search;
        Intrinsics.checkNotNullExpressionValue(search, "search");
        search.addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$setUpSearch$lambda$3$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                SelectRegistrationDetailFragment.this.search(String.valueOf(charSequence));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpSearch$lambda$3$lambda$1(SelectRegistrationDetailFragment this$0, FragmentSelectCountryBinding this_with, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        if (this$0.searching) {
            this$0.searching = false;
            this_with.titleTextView.setVisibility(0);
            FragmentActivity requireActivity = this$0.requireActivity();
            BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
            if (baseActivity != null) {
                baseActivity.hideKeyboard();
            }
            this_with.search.clearFocus();
            this_with.search.setText("");
            this_with.search.setVisibility(8);
            this_with.searchImage.setImageDrawable(ContextCompat.getDrawable(this$0.requireContext(), R.drawable.ic_search));
            return;
        }
        this$0.searching = true;
        this_with.titleTextView.setVisibility(8);
        this_with.searchImage.setImageDrawable(ContextCompat.getDrawable(this$0.requireContext(), R.drawable.ic_close));
        this_with.search.setVisibility(0);
        this_with.search.requestFocus();
        FragmentActivity activity = this$0.getActivity();
        InputMethodManager inputMethodManager = (InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this_with.search, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void search(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment.search(java.lang.String):void");
    }

    private final void initArguments() {
        Bundle arguments = getArguments();
        this.type = arguments != null ? arguments.getInt("type") : 0;
        getModel().getRegistrationStateLiveData().observe(getViewLifecycleOwner(), new SelectRegistrationDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1<OperationStatus<? extends RegistrationPresentationModel>, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$initArguments$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OperationStatus<? extends RegistrationPresentationModel> operationStatus) {
                invoke2((OperationStatus<RegistrationPresentationModel>) operationStatus);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(OperationStatus<RegistrationPresentationModel> operationStatus) {
                int i;
                if (operationStatus instanceof OperationStatus.Success) {
                    i = SelectRegistrationDetailFragment.this.type;
                    if (i == 1) {
                        SelectRegistrationDetailFragment.this.initializeAsCountry((RegistrationPresentationModel) ((OperationStatus.Success) operationStatus).getData());
                    } else if (i == 2) {
                        SelectRegistrationDetailFragment.this.initializeAsPhone((RegistrationPresentationModel) ((OperationStatus.Success) operationStatus).getData());
                    } else if (i == 3) {
                        SelectRegistrationDetailFragment.this.initializeAsCurrency((RegistrationPresentationModel) ((OperationStatus.Success) operationStatus).getData());
                    } else if (i != 4) {
                    } else {
                        SelectRegistrationDetailFragment.this.initializeAsProvince((RegistrationPresentationModel) ((OperationStatus.Success) operationStatus).getData());
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeAsCountry(final RegistrationPresentationModel registrationPresentationModel) {
        this.countries = registrationPresentationModel.getRegistrationConfiguration().getAllowedCountries();
        this.epoxyController = new RegistrationDetailsController(this.type, null, new Function1<Country, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$initializeAsCountry$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Country country) {
                invoke2(country);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Country it) {
                RegistrationViewModel model;
                RegistrationViewModel model2;
                RegistrationViewModel model3;
                RegistrationPresentationModel copy;
                NavigationUtil navigationUtil;
                Intrinsics.checkNotNullParameter(it, "it");
                FragmentActivity activity = SelectRegistrationDetailFragment.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.softlabs.bet20.architecture.core.common.base.BaseActivity");
                ((BaseActivity) activity).hideKeyboard();
                model = SelectRegistrationDetailFragment.this.getModel();
                HashMap<String, RegistrationFieldModel> updateFieldsForCountry = model.updateFieldsForCountry(it.getAlpha2(), registrationPresentationModel);
                model2 = SelectRegistrationDetailFragment.this.getModel();
                PhoneData updatePhonePrefix = model2.updatePhonePrefix(it.getDialCode(), registrationPresentationModel.getPhoneData(), registrationPresentationModel.getRegistrationConfiguration());
                RegistrationFieldModel registrationFieldModel = updateFieldsForCountry.get("country");
                if (registrationFieldModel != null) {
                    registrationFieldModel.setText(it.getName());
                }
                model3 = SelectRegistrationDetailFragment.this.getModel();
                MutableLiveData<OperationStatus<RegistrationPresentationModel>> registrationStateLiveData = model3.getRegistrationStateLiveData();
                copy = r2.copy((r44 & 1) != 0 ? r2.bonuses : null, (r44 & 2) != 0 ? r2.selectedBonus : 0, (r44 & 4) != 0 ? r2.fields : updateFieldsForCountry, (r44 & 8) != 0 ? r2.countryCode : it.getAlpha2(), (r44 & 16) != 0 ? r2.currency : null, (r44 & 32) != 0 ? r2.country : it, (r44 & 64) != 0 ? r2.provinceId : null, (r44 & 128) != 0 ? r2.province : null, (r44 & 256) != 0 ? r2.globalValidationsCount : 0, (r44 & 512) != 0 ? r2.bonusesEnabled : false, (r44 & 1024) != 0 ? r2.promotionsEnabled : false, (r44 & 2048) != 0 ? r2.promotionSwitchSelected : false, (r44 & 4096) != 0 ? r2.nationalitySwitchSelected : false, (r44 & 8192) != 0 ? r2.nationalitySwitchEnabled : false, (r44 & 16384) != 0 ? r2.onNationalityClick : null, (r44 & 32768) != 0 ? r2.passwordData : null, (r44 & 65536) != 0 ? r2.phoneData : updatePhonePrefix, (r44 & 131072) != 0 ? r2.gpsAdId : null, (r44 & 262144) != 0 ? r2.privatePolicyLinkText : null, (r44 & 524288) != 0 ? r2.termsConditionLinkText : null, (r44 & 1048576) != 0 ? r2.requiredAge : 0, (r44 & 2097152) != 0 ? r2.defaultBetLimit : null, (r44 & 4194304) != 0 ? r2.allAllowedBetLimits : null, (r44 & 8388608) != 0 ? r2.emailData : null, (r44 & 16777216) != 0 ? r2.registrationConfiguration : null, (r44 & 33554432) != 0 ? registrationPresentationModel.screenSteps : 0);
                registrationStateLiveData.postValue(new OperationStatus.Success(copy));
                navigationUtil = SelectRegistrationDetailFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, null, null, 26, null);
        EpoxyRecyclerView epoxyRecyclerView = getBinding().recyclerView;
        RegistrationDetailsController registrationDetailsController = this.epoxyController;
        List<Country> list = null;
        if (registrationDetailsController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
            registrationDetailsController = null;
        }
        epoxyRecyclerView.setController(registrationDetailsController);
        RegistrationDetailsController registrationDetailsController2 = this.epoxyController;
        if (registrationDetailsController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
            registrationDetailsController2 = null;
        }
        List<Country> list2 = this.countries;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countries");
        } else {
            list = list2;
        }
        registrationDetailsController2.setCountries(list);
        getBinding().titleTextView.setText(R.string.selectACountry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeAsCurrency(final RegistrationPresentationModel registrationPresentationModel) {
        this.currencies = getModel().getCurrencies();
        this.epoxyController = new RegistrationDetailsController(this.type, null, null, null, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$initializeAsCurrency$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                RegistrationViewModel model;
                RegistrationPresentationModel copy;
                NavigationUtil navigationUtil;
                Intrinsics.checkNotNullParameter(it, "it");
                FragmentActivity activity = SelectRegistrationDetailFragment.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.softlabs.bet20.architecture.core.common.base.BaseActivity");
                ((BaseActivity) activity).hideKeyboard();
                HashMap<String, RegistrationFieldModel> fields = registrationPresentationModel.getFields();
                RegistrationFieldModel registrationFieldModel = fields.get("currency");
                if (registrationFieldModel != null) {
                    registrationFieldModel.setText(it);
                }
                model = SelectRegistrationDetailFragment.this.getModel();
                MutableLiveData<OperationStatus<RegistrationPresentationModel>> registrationStateLiveData = model.getRegistrationStateLiveData();
                copy = r1.copy((r44 & 1) != 0 ? r1.bonuses : null, (r44 & 2) != 0 ? r1.selectedBonus : 0, (r44 & 4) != 0 ? r1.fields : fields, (r44 & 8) != 0 ? r1.countryCode : null, (r44 & 16) != 0 ? r1.currency : it, (r44 & 32) != 0 ? r1.country : null, (r44 & 64) != 0 ? r1.provinceId : null, (r44 & 128) != 0 ? r1.province : null, (r44 & 256) != 0 ? r1.globalValidationsCount : 0, (r44 & 512) != 0 ? r1.bonusesEnabled : false, (r44 & 1024) != 0 ? r1.promotionsEnabled : false, (r44 & 2048) != 0 ? r1.promotionSwitchSelected : false, (r44 & 4096) != 0 ? r1.nationalitySwitchSelected : false, (r44 & 8192) != 0 ? r1.nationalitySwitchEnabled : false, (r44 & 16384) != 0 ? r1.onNationalityClick : null, (r44 & 32768) != 0 ? r1.passwordData : null, (r44 & 65536) != 0 ? r1.phoneData : null, (r44 & 131072) != 0 ? r1.gpsAdId : null, (r44 & 262144) != 0 ? r1.privatePolicyLinkText : null, (r44 & 524288) != 0 ? r1.termsConditionLinkText : null, (r44 & 1048576) != 0 ? r1.requiredAge : 0, (r44 & 2097152) != 0 ? r1.defaultBetLimit : null, (r44 & 4194304) != 0 ? r1.allAllowedBetLimits : null, (r44 & 8388608) != 0 ? r1.emailData : null, (r44 & 16777216) != 0 ? r1.registrationConfiguration : null, (r44 & 33554432) != 0 ? registrationPresentationModel.screenSteps : 0);
                registrationStateLiveData.postValue(new OperationStatus.Success(copy));
                navigationUtil = SelectRegistrationDetailFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, 14, null);
        EpoxyRecyclerView epoxyRecyclerView = getBinding().recyclerView;
        RegistrationDetailsController registrationDetailsController = this.epoxyController;
        List<Currency> list = null;
        if (registrationDetailsController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
            registrationDetailsController = null;
        }
        epoxyRecyclerView.setController(registrationDetailsController);
        RegistrationDetailsController registrationDetailsController2 = this.epoxyController;
        if (registrationDetailsController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
            registrationDetailsController2 = null;
        }
        List<Currency> list2 = this.currencies;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currencies");
        } else {
            list = list2;
        }
        registrationDetailsController2.setCurrencies(list);
        getBinding().titleTextView.setText(R.string.currency);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeAsPhone(final RegistrationPresentationModel registrationPresentationModel) {
        this.countries = registrationPresentationModel.getRegistrationConfiguration().getAllowedCountries();
        this.epoxyController = new RegistrationDetailsController(this.type, null, null, null, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$initializeAsPhone$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                RegistrationViewModel model;
                RegistrationViewModel model2;
                RegistrationPresentationModel copy;
                NavigationUtil navigationUtil;
                Intrinsics.checkNotNullParameter(it, "it");
                FragmentActivity activity = SelectRegistrationDetailFragment.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.softlabs.bet20.architecture.core.common.base.BaseActivity");
                ((BaseActivity) activity).hideKeyboard();
                model = SelectRegistrationDetailFragment.this.getModel();
                PhoneData updatePhonePrefix = model.updatePhonePrefix(it, registrationPresentationModel.getPhoneData(), registrationPresentationModel.getRegistrationConfiguration());
                model2 = SelectRegistrationDetailFragment.this.getModel();
                MutableLiveData<OperationStatus<RegistrationPresentationModel>> registrationStateLiveData = model2.getRegistrationStateLiveData();
                copy = r5.copy((r44 & 1) != 0 ? r5.bonuses : null, (r44 & 2) != 0 ? r5.selectedBonus : 0, (r44 & 4) != 0 ? r5.fields : null, (r44 & 8) != 0 ? r5.countryCode : null, (r44 & 16) != 0 ? r5.currency : null, (r44 & 32) != 0 ? r5.country : null, (r44 & 64) != 0 ? r5.provinceId : null, (r44 & 128) != 0 ? r5.province : null, (r44 & 256) != 0 ? r5.globalValidationsCount : 0, (r44 & 512) != 0 ? r5.bonusesEnabled : false, (r44 & 1024) != 0 ? r5.promotionsEnabled : false, (r44 & 2048) != 0 ? r5.promotionSwitchSelected : false, (r44 & 4096) != 0 ? r5.nationalitySwitchSelected : false, (r44 & 8192) != 0 ? r5.nationalitySwitchEnabled : false, (r44 & 16384) != 0 ? r5.onNationalityClick : null, (r44 & 32768) != 0 ? r5.passwordData : null, (r44 & 65536) != 0 ? r5.phoneData : updatePhonePrefix, (r44 & 131072) != 0 ? r5.gpsAdId : null, (r44 & 262144) != 0 ? r5.privatePolicyLinkText : null, (r44 & 524288) != 0 ? r5.termsConditionLinkText : null, (r44 & 1048576) != 0 ? r5.requiredAge : 0, (r44 & 2097152) != 0 ? r5.defaultBetLimit : null, (r44 & 4194304) != 0 ? r5.allAllowedBetLimits : null, (r44 & 8388608) != 0 ? r5.emailData : null, (r44 & 16777216) != 0 ? r5.registrationConfiguration : null, (r44 & 33554432) != 0 ? registrationPresentationModel.screenSteps : 0);
                registrationStateLiveData.postValue(new OperationStatus.Success(copy));
                navigationUtil = SelectRegistrationDetailFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, 14, null);
        EpoxyRecyclerView epoxyRecyclerView = getBinding().recyclerView;
        RegistrationDetailsController registrationDetailsController = this.epoxyController;
        List<Country> list = null;
        if (registrationDetailsController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
            registrationDetailsController = null;
        }
        epoxyRecyclerView.setController(registrationDetailsController);
        RegistrationDetailsController registrationDetailsController2 = this.epoxyController;
        if (registrationDetailsController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
            registrationDetailsController2 = null;
        }
        List<Country> list2 = this.countries;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countries");
        } else {
            list = list2;
        }
        registrationDetailsController2.setCountries(list);
        getBinding().titleTextView.setText(R.string.selectACode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeAsProvince(final RegistrationPresentationModel registrationPresentationModel) {
        this.epoxyController = new RegistrationDetailsController(this.type, new Function1<Province, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.SelectRegistrationDetailFragment$initializeAsProvince$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Province province) {
                invoke2(province);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Province it) {
                RegistrationViewModel model;
                RegistrationPresentationModel copy;
                NavigationUtil navigationUtil;
                Intrinsics.checkNotNullParameter(it, "it");
                FragmentActivity activity = SelectRegistrationDetailFragment.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.softlabs.bet20.architecture.core.common.base.BaseActivity");
                ((BaseActivity) activity).hideKeyboard();
                HashMap<String, RegistrationFieldModel> fields = registrationPresentationModel.getFields();
                RegistrationFieldModel registrationFieldModel = fields.get(RegistrationConstantsKt.ID_PROVINCE_FIELD);
                if (registrationFieldModel != null) {
                    registrationFieldModel.setText(it.getName());
                }
                model = SelectRegistrationDetailFragment.this.getModel();
                MutableLiveData<OperationStatus<RegistrationPresentationModel>> registrationStateLiveData = model.getRegistrationStateLiveData();
                copy = r2.copy((r44 & 1) != 0 ? r2.bonuses : null, (r44 & 2) != 0 ? r2.selectedBonus : 0, (r44 & 4) != 0 ? r2.fields : fields, (r44 & 8) != 0 ? r2.countryCode : null, (r44 & 16) != 0 ? r2.currency : null, (r44 & 32) != 0 ? r2.country : null, (r44 & 64) != 0 ? r2.provinceId : it.getId(), (r44 & 128) != 0 ? r2.province : null, (r44 & 256) != 0 ? r2.globalValidationsCount : 0, (r44 & 512) != 0 ? r2.bonusesEnabled : false, (r44 & 1024) != 0 ? r2.promotionsEnabled : false, (r44 & 2048) != 0 ? r2.promotionSwitchSelected : false, (r44 & 4096) != 0 ? r2.nationalitySwitchSelected : false, (r44 & 8192) != 0 ? r2.nationalitySwitchEnabled : false, (r44 & 16384) != 0 ? r2.onNationalityClick : null, (r44 & 32768) != 0 ? r2.passwordData : null, (r44 & 65536) != 0 ? r2.phoneData : null, (r44 & 131072) != 0 ? r2.gpsAdId : null, (r44 & 262144) != 0 ? r2.privatePolicyLinkText : null, (r44 & 524288) != 0 ? r2.termsConditionLinkText : null, (r44 & 1048576) != 0 ? r2.requiredAge : 0, (r44 & 2097152) != 0 ? r2.defaultBetLimit : null, (r44 & 4194304) != 0 ? r2.allAllowedBetLimits : null, (r44 & 8388608) != 0 ? r2.emailData : null, (r44 & 16777216) != 0 ? r2.registrationConfiguration : null, (r44 & 33554432) != 0 ? registrationPresentationModel.screenSteps : 0);
                registrationStateLiveData.postValue(new OperationStatus.Success(copy));
                navigationUtil = SelectRegistrationDetailFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, null, null, null, 28, null);
        EpoxyRecyclerView epoxyRecyclerView = getBinding().recyclerView;
        RegistrationDetailsController registrationDetailsController = this.epoxyController;
        RegistrationDetailsController registrationDetailsController2 = null;
        if (registrationDetailsController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
            registrationDetailsController = null;
        }
        epoxyRecyclerView.setController(registrationDetailsController);
        RegistrationDetailsController registrationDetailsController3 = this.epoxyController;
        if (registrationDetailsController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
        } else {
            registrationDetailsController2 = registrationDetailsController3;
        }
        registrationDetailsController2.setProvinces(getModel().getProvincesForCurrentCountry(registrationPresentationModel));
        getBinding().searchImage.setVisibility(8);
        getBinding().titleTextView.setText(R.string.region);
    }
}
