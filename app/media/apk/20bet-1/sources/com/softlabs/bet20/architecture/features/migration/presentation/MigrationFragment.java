package com.softlabs.bet20.architecture.features.migration.presentation;

import android.content.ComponentCallbacks;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.livechatinc.inappchat.ChatWindowUtils;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.dialogs.LogoutDialog;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.ButtonParameters;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.DefaultDialogModel;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.DescriptionText;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel;
import com.softlabs.bet20.architecture.features.migration.domain.MigrationState;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationResult;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.FieldModel;
import com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity;
import com.softlabs.bet20.databinding.FragmentMigrationBinding;
import com.softlabs.core_ui.presentation.ui.theme.ThemeKt;
import com.softlabs.network.model.request.migration.MigrationRequest;
import com.softlabs.network.model.response.migration.DocumentType;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import io.sentry.Session;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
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
/* compiled from: MigrationFragment.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020(H\u0002J,\u0010)\u001a\u00020(2\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011`\u0013H\u0002J\u0016\u0010+\u001a\u00020(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002J\b\u0010/\u001a\u00020(H\u0002J\b\u00100\u001a\u00020(H\u0002J\u001a\u00101\u001a\u00020(2\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00106\u001a\u00020(H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000e\u001a\u0004\b$\u0010%¨\u00067"}, d2 = {"Lcom/softlabs/bet20/architecture/features/migration/presentation/MigrationFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/FragmentMigrationBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentMigrationBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "homeModel", "Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "getHomeModel", "()Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "homeModel$delegate", "Lkotlin/Lazy;", "layoutFields", "Ljava/util/HashMap;", "", "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/epoxy/models/FieldModel;", "Lkotlin/collections/HashMap;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "<set-?>", "", "showDocumentTypesDialog", "getShowDocumentTypesDialog", "()Z", "setShowDocumentTypesDialog", "(Z)V", "showDocumentTypesDialog$delegate", "Landroidx/compose/runtime/MutableState;", "viewModel", "Lcom/softlabs/bet20/architecture/features/migration/presentation/MigrationViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/migration/presentation/MigrationViewModel;", "viewModel$delegate", "completeMigration", "", "errorsForFields", Session.JsonKeys.ERRORS, "initDocumentTypesDialog", "documentTypes", "", "Lcom/softlabs/network/model/response/migration/DocumentType;", "initializeUI", "observe", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "showLogoutDialog", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MigrationFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(MigrationFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentMigrationBinding;", 0))};
    public static final int $stable = 8;
    private final ViewBindingProperty binding$delegate;
    private final Lazy homeModel$delegate;
    private HashMap<String, FieldModel> layoutFields;
    private final Lazy navigationUtil$delegate;
    private final MutableState showDocumentTypesDialog$delegate;
    private final Lazy viewModel$delegate;

    public MigrationFragment() {
        super(R.layout.fragment_migration);
        MutableState mutableStateOf$default;
        final MigrationFragment migrationFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(migrationFragment, new Function1<MigrationFragment, FragmentMigrationBinding>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentMigrationBinding invoke(MigrationFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentMigrationBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<MigrationViewModel>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.migration.presentation.MigrationViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final MigrationViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(MigrationViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$special$$inlined$sharedViewModel$default$1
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
        this.homeModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<HomeViewModel>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$special$$inlined$sharedViewModel$default$2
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
        this.layoutFields = new HashMap<>();
        final MigrationFragment migrationFragment2 = this;
        final Function0<ParametersHolder> function03 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(MigrationFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = migrationFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function03);
            }
        });
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.showDocumentTypesDialog$delegate = mutableStateOf$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentMigrationBinding getBinding() {
        return (FragmentMigrationBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MigrationViewModel getViewModel() {
        return (MigrationViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeViewModel getHomeModel() {
        return (HomeViewModel) this.homeModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getShowDocumentTypesDialog() {
        return ((Boolean) this.showDocumentTypesDialog$delegate.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowDocumentTypesDialog(boolean z) {
        this.showDocumentTypesDialog$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.layoutFields = MapsKt.hashMapOf(TuplesKt.to("email", getBinding().emailField), TuplesKt.to("street", getBinding().residenceField), TuplesKt.to(RegistrationConstantsKt.ID_TYPE_OF_DOCUMENT_FIELD, getBinding().typeField), TuplesKt.to(RegistrationConstantsKt.ID_DOCUMENT_NUMBER_FIELD, getBinding().documentField));
        getViewModel().m6942getDocumentTypes();
        observe();
        initializeUI();
    }

    private final void observe() {
        getViewModel().getDocumentTypes().observe(getViewLifecycleOwner(), new MigrationFragment$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends DocumentType>, Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$observe$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends DocumentType> list) {
                invoke2((List<DocumentType>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(List<DocumentType> list) {
                FragmentMigrationBinding binding;
                FragmentMigrationBinding binding2;
                RegistrationFieldModel copy;
                MigrationFragment migrationFragment = MigrationFragment.this;
                Intrinsics.checkNotNull(list);
                migrationFragment.initDocumentTypesDialog(list);
                binding = MigrationFragment.this.getBinding();
                RegistrationFieldModel data = binding.typeField.getData();
                if (data != null) {
                    final MigrationFragment migrationFragment2 = MigrationFragment.this;
                    binding2 = migrationFragment2.getBinding();
                    FieldModel fieldModel = binding2.typeField;
                    copy = data.copy((r40 & 1) != 0 ? data.id : null, (r40 & 2) != 0 ? data.enabled : false, (r40 & 4) != 0 ? data.hint : null, (r40 & 8) != 0 ? data.onClick : new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$observe$1$1$1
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
                            MigrationFragment.this.setShowDocumentTypesDialog(true);
                        }
                    }, (r40 & 16) != 0 ? data.text : null, (r40 & 32) != 0 ? data.maxLength : null, (r40 & 64) != 0 ? data.minLength : null, (r40 & 128) != 0 ? data.onSave : null, (r40 & 256) != 0 ? data.errorData : null, (r40 & 512) != 0 ? data.onlyNumbersForbidden : false, (r40 & 1024) != 0 ? data.onlyLettersForbidden : false, (r40 & 2048) != 0 ? data.allowSpecialCharacters : false, (r40 & 4096) != 0 ? data.genderId : null, (r40 & 8192) != 0 ? data.dateData : null, (r40 & 16384) != 0 ? data.step : 0, (r40 & 32768) != 0 ? data.inputType : null, (r40 & 65536) != 0 ? data.actionDisabled : false, (r40 & 131072) != 0 ? data.optional : false, (r40 & 262144) != 0 ? data.fieldType : 0, (r40 & 524288) != 0 ? data.fieldDetails : null, (r40 & 1048576) != 0 ? data.disableSymbolInput : false, (r40 & 2097152) != 0 ? data.enableInputBorderEffect : false);
                    fieldModel.updateData(copy);
                }
            }
        }));
        getViewModel().getMigrationState().observe(getViewLifecycleOwner(), new MigrationFragment$sam$androidx_lifecycle_Observer$0(new Function1<MigrationState, Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$observe$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MigrationState migrationState) {
                invoke2(migrationState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(MigrationState migrationState) {
                FragmentMigrationBinding binding;
                HomeViewModel homeModel;
                NavigationUtil navigationUtil;
                binding = MigrationFragment.this.getBinding();
                binding.nextButton.endAnimation();
                if (migrationState instanceof MigrationState.Success) {
                    homeModel = MigrationFragment.this.getHomeModel();
                    homeModel.setShowMigrationSuccess(true);
                    navigationUtil = MigrationFragment.this.getNavigationUtil();
                    NavigationUtil.navigateToLobbyFragment$default(navigationUtil, false, 1, null);
                } else if (migrationState instanceof MigrationState.FieldsError) {
                    MigrationFragment.this.errorsForFields(((MigrationState.FieldsError) migrationState).getErrorData());
                } else if (migrationState instanceof MigrationState.BaseError) {
                    BaseFragment.showErrorBalloonSnack$default(MigrationFragment.this, ((MigrationState.BaseError) migrationState).getError(), (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void errorsForFields(HashMap<String, String> hashMap) {
        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            FieldModel fieldModel = this.layoutFields.get(entry.getKey());
            if (fieldModel != null) {
                fieldModel.setError(entry.getValue());
                hashMap.remove(entry.getKey());
            }
        }
    }

    private final void initializeUI() {
        getBinding().statusBarLine.setGuidelineBegin(getStatusBarHeight());
        getBinding().nextButton.setText(R.string.verify);
        getBinding().nextButton.setClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MigrationFragment.initializeUI$lambda$2(MigrationFragment.this, view);
            }
        });
        getBinding().notNowButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MigrationFragment.initializeUI$lambda$3(MigrationFragment.this, view);
            }
        });
        RegistrationFieldModel registrationFieldModel = getViewModel().getFiledData().get("email");
        if (registrationFieldModel != null) {
            getBinding().emailField.updateData(registrationFieldModel);
        }
        RegistrationFieldModel registrationFieldModel2 = getViewModel().getFiledData().get("street");
        if (registrationFieldModel2 != null) {
            getBinding().residenceField.updateData(registrationFieldModel2);
        }
        RegistrationFieldModel registrationFieldModel3 = getViewModel().getFiledData().get(RegistrationConstantsKt.ID_TYPE_OF_DOCUMENT_FIELD);
        if (registrationFieldModel3 != null) {
            getBinding().typeField.updateData(registrationFieldModel3);
        }
        RegistrationFieldModel registrationFieldModel4 = getViewModel().getFiledData().get(RegistrationConstantsKt.ID_DOCUMENT_NUMBER_FIELD);
        if (registrationFieldModel4 != null) {
            getBinding().documentField.updateData(registrationFieldModel4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeUI$lambda$2(MigrationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.completeMigration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeUI$lambda$3(MigrationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showLogoutDialog();
    }

    private final void completeMigration() {
        DocumentType selectedType = getViewModel().getSelectedType();
        ValidationResult emailValid = getViewModel().validations().emailValid(getBinding().emailField.getInput());
        if (emailValid instanceof ValidationResult.Error) {
            getBinding().emailField.setError(((ValidationResult.Error) emailValid).getError());
        }
        ValidationResult notEmptyValid = getViewModel().validations().notEmptyValid(getBinding().residenceField.getInput());
        if (notEmptyValid instanceof ValidationResult.Error) {
            getBinding().residenceField.setError(((ValidationResult.Error) notEmptyValid).getError());
        }
        if (selectedType == null) {
            getBinding().typeField.setError(getString(R.string.cantBeEmpty));
        }
        ValidationResult notEmptyValid2 = getViewModel().validations().notEmptyValid(getBinding().documentField.getInput());
        if (notEmptyValid2 instanceof ValidationResult.Error) {
            getBinding().documentField.setError(((ValidationResult.Error) notEmptyValid2).getError());
        }
        if ((emailValid instanceof ValidationResult.Success) && (notEmptyValid instanceof ValidationResult.Success) && (notEmptyValid2 instanceof ValidationResult.Success) && selectedType != null) {
            getBinding().nextButton.startAnimation();
            getViewModel().completeMigration(new MigrationRequest(getBinding().emailField.getInput(), getBinding().residenceField.getInput(), selectedType.getId(), getBinding().documentField.getInput()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initDocumentTypesDialog(final List<DocumentType> list) {
        getBinding().dialogHolder.setContent(ComposableLambdaKt.composableLambdaInstance(-1151588712, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$initDocumentTypesDialog$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 11) != 2 || !composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1151588712, i, -1, "com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment.initDocumentTypesDialog.<anonymous> (MigrationFragment.kt:150)");
                    }
                    final MigrationFragment migrationFragment = MigrationFragment.this;
                    final List<DocumentType> list2 = list;
                    ThemeKt.SoftLabTheme(ComposableLambdaKt.composableLambda(composer, 1715030955, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$initDocumentTypesDialog$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            boolean showDocumentTypesDialog;
                            MigrationViewModel viewModel;
                            if ((i2 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1715030955, i2, -1, "com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment.initDocumentTypesDialog.<anonymous>.<anonymous> (MigrationFragment.kt:151)");
                                }
                                showDocumentTypesDialog = MigrationFragment.this.getShowDocumentTypesDialog();
                                if (showDocumentTypesDialog) {
                                    viewModel = MigrationFragment.this.getViewModel();
                                    DocumentType selectedType = viewModel.getSelectedType();
                                    List<DocumentType> list3 = list2;
                                    final MigrationFragment migrationFragment2 = MigrationFragment.this;
                                    final MigrationFragment migrationFragment3 = MigrationFragment.this;
                                    DocumentTypesDialogKt.DocumentTypesDialog(selectedType, list3, new Function1<DocumentType, Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment.initDocumentTypesDialog.1.1.1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(DocumentType documentType) {
                                            invoke2(documentType);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                                        public final void invoke2(DocumentType it) {
                                            FragmentMigrationBinding binding;
                                            FragmentMigrationBinding binding2;
                                            MigrationViewModel viewModel2;
                                            FragmentMigrationBinding binding3;
                                            RegistrationFieldModel copy;
                                            FragmentMigrationBinding binding4;
                                            RegistrationFieldModel copy2;
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            MigrationFragment.this.setShowDocumentTypesDialog(false);
                                            binding = MigrationFragment.this.getBinding();
                                            RegistrationFieldModel data = binding.typeField.getData();
                                            if (data != null) {
                                                binding4 = MigrationFragment.this.getBinding();
                                                FieldModel fieldModel = binding4.typeField;
                                                copy2 = data.copy((r40 & 1) != 0 ? data.id : null, (r40 & 2) != 0 ? data.enabled : false, (r40 & 4) != 0 ? data.hint : null, (r40 & 8) != 0 ? data.onClick : null, (r40 & 16) != 0 ? data.text : it.getName(), (r40 & 32) != 0 ? data.maxLength : null, (r40 & 64) != 0 ? data.minLength : null, (r40 & 128) != 0 ? data.onSave : null, (r40 & 256) != 0 ? data.errorData : null, (r40 & 512) != 0 ? data.onlyNumbersForbidden : false, (r40 & 1024) != 0 ? data.onlyLettersForbidden : false, (r40 & 2048) != 0 ? data.allowSpecialCharacters : false, (r40 & 4096) != 0 ? data.genderId : null, (r40 & 8192) != 0 ? data.dateData : null, (r40 & 16384) != 0 ? data.step : 0, (r40 & 32768) != 0 ? data.inputType : null, (r40 & 65536) != 0 ? data.actionDisabled : false, (r40 & 131072) != 0 ? data.optional : false, (r40 & 262144) != 0 ? data.fieldType : 0, (r40 & 524288) != 0 ? data.fieldDetails : null, (r40 & 1048576) != 0 ? data.disableSymbolInput : false, (r40 & 2097152) != 0 ? data.enableInputBorderEffect : false);
                                                fieldModel.updateData(copy2);
                                            }
                                            binding2 = MigrationFragment.this.getBinding();
                                            RegistrationFieldModel data2 = binding2.documentField.getData();
                                            if (data2 != null) {
                                                binding3 = MigrationFragment.this.getBinding();
                                                FieldModel fieldModel2 = binding3.documentField;
                                                copy = data2.copy((r40 & 1) != 0 ? data2.id : null, (r40 & 2) != 0 ? data2.enabled : false, (r40 & 4) != 0 ? data2.hint : it.getPlaceholder(), (r40 & 8) != 0 ? data2.onClick : null, (r40 & 16) != 0 ? data2.text : null, (r40 & 32) != 0 ? data2.maxLength : null, (r40 & 64) != 0 ? data2.minLength : null, (r40 & 128) != 0 ? data2.onSave : null, (r40 & 256) != 0 ? data2.errorData : null, (r40 & 512) != 0 ? data2.onlyNumbersForbidden : false, (r40 & 1024) != 0 ? data2.onlyLettersForbidden : false, (r40 & 2048) != 0 ? data2.allowSpecialCharacters : false, (r40 & 4096) != 0 ? data2.genderId : null, (r40 & 8192) != 0 ? data2.dateData : null, (r40 & 16384) != 0 ? data2.step : 0, (r40 & 32768) != 0 ? data2.inputType : null, (r40 & 65536) != 0 ? data2.actionDisabled : false, (r40 & 131072) != 0 ? data2.optional : false, (r40 & 262144) != 0 ? data2.fieldType : 0, (r40 & 524288) != 0 ? data2.fieldDetails : null, (r40 & 1048576) != 0 ? data2.disableSymbolInput : false, (r40 & 2097152) != 0 ? data2.enableInputBorderEffect : false);
                                                fieldModel2.updateData(copy);
                                            }
                                            viewModel2 = MigrationFragment.this.getViewModel();
                                            viewModel2.setSelectedType(it);
                                        }
                                    }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment.initDocumentTypesDialog.1.1.2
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
                                            MigrationFragment.this.setShowDocumentTypesDialog(false);
                                        }
                                    }, composer2, 72);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composer, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer.skipToGroupEnd();
            }
        }));
    }

    private final void showLogoutDialog() {
        if (isClickAllowed()) {
            new LogoutDialog(new DefaultDialogModel(R.string.are_you_sure, new DescriptionText.DescriptionTextResource(R.string.you_wont_be_able_to_use_the_app), null, new ButtonParameters(R.string.logoutSeparate, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$showLogoutDialog$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(0);
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    HomeViewModel homeModel;
                    homeModel = MigrationFragment.this.getHomeModel();
                    final MigrationFragment migrationFragment = MigrationFragment.this;
                    homeModel.logOut(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.MigrationFragment$showLogoutDialog$1.1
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
                            ChatWindowUtils.clearSession(MigrationFragment.this.getContext());
                            FragmentActivity activity = MigrationFragment.this.getActivity();
                            Unit unit = null;
                            BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                            if (baseActivity != null) {
                                BaseActivity.openActivity$default(baseActivity, StartActivity.class, null, null, 6, null);
                                unit = Unit.INSTANCE;
                            }
                            if (unit == null) {
                                MigrationFragment migrationFragment2 = MigrationFragment.this;
                                Intent intent = new Intent(migrationFragment2.getActivity(), StartActivity.class);
                                intent.addFlags(67108864);
                                migrationFragment2.startActivity(intent);
                            }
                            FragmentActivity activity2 = MigrationFragment.this.getActivity();
                            if (activity2 != null) {
                                activity2.finish();
                            }
                        }
                    });
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            }, true), new ButtonParameters(R.string.back, null, true, 2, null), 4, null)).show(requireActivity().getSupportFragmentManager(), "LogoutDialog");
        }
    }
}
