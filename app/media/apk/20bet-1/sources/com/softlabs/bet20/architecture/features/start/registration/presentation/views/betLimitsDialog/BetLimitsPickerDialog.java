package com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.start.registration.data.models.BetLimitRegistrationModel;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel;
import com.softlabs.core_ui.presentation.ui.theme.ThemeKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: BetLimitsPickerDialog.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/views/betLimitsDialog/BetLimitsPickerDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "getResourceProvider", "()Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "resourceProvider$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationViewModel;", "viewModel$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetLimitsPickerDialog extends DialogFragment {
    public static final int $stable = 8;
    private final Lazy resourceProvider$delegate;
    private final Lazy viewModel$delegate;

    public BetLimitsPickerDialog() {
        final BetLimitsPickerDialog betLimitsPickerDialog = this;
        final Function0<FragmentActivity> function0 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerDialog$special$$inlined$sharedViewModel$default$1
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
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<RegistrationViewModel>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerDialog$special$$inlined$sharedViewModel$default$2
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
                Function0 function02 = function0;
                Function0 function03 = r4;
                Function0 function04 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function02.invoke()).getViewModelStore();
                if (function03 == null || (defaultViewModelCreationExtras = (CreationExtras) function03.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(RegistrationViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final BetLimitsPickerDialog betLimitsPickerDialog2 = this;
        this.resourceProvider$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ResourceProvider>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerDialog$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ResourceProvider invoke() {
                ComponentCallbacks componentCallbacks = betLimitsPickerDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ResourceProvider.class), r2, r3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RegistrationViewModel getViewModel() {
        return (RegistrationViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ResourceProvider getResourceProvider() {
        return (ResourceProvider) this.resourceProvider$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(requireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        RegistrationPresentationModel registrationPresentationModel = getViewModel().getRegistrationPresentationModel();
        final BetLimitRegistrationModel defaultBetLimit = registrationPresentationModel != null ? registrationPresentationModel.getDefaultBetLimit() : null;
        if (defaultBetLimit != null) {
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1260034423, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerDialog$onCreateView$1$1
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
                            ComposerKt.traceEventStart(1260034423, i, -1, "com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerDialog.onCreateView.<anonymous>.<anonymous> (BetLimitsPickerDialog.kt:31)");
                        }
                        final BetLimitsPickerDialog betLimitsPickerDialog = BetLimitsPickerDialog.this;
                        final BetLimitRegistrationModel betLimitRegistrationModel = defaultBetLimit;
                        ThemeKt.SoftLabTheme(ComposableLambdaKt.composableLambda(composer, -1503374582, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerDialog$onCreateView$1$1.1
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
                                RegistrationViewModel viewModel;
                                RegistrationViewModel viewModel2;
                                List<BetLimitRegistrationModel> emptyList;
                                ResourceProvider resourceProvider;
                                if ((i2 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1503374582, i2, -1, "com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerDialog.onCreateView.<anonymous>.<anonymous>.<anonymous> (BetLimitsPickerDialog.kt:32)");
                                    }
                                    viewModel = BetLimitsPickerDialog.this.getViewModel();
                                    BetLimitRegistrationModel value = viewModel.getCurrentBetLimitLiveData().getValue();
                                    viewModel2 = BetLimitsPickerDialog.this.getViewModel();
                                    RegistrationPresentationModel registrationPresentationModel2 = viewModel2.getRegistrationPresentationModel();
                                    if (registrationPresentationModel2 == null || (emptyList = registrationPresentationModel2.getAllAllowedBetLimits()) == null) {
                                        emptyList = CollectionsKt.emptyList();
                                    }
                                    List<BetLimitRegistrationModel> list = emptyList;
                                    if (value == null) {
                                        value = betLimitRegistrationModel;
                                    }
                                    resourceProvider = BetLimitsPickerDialog.this.getResourceProvider();
                                    final BetLimitsPickerDialog betLimitsPickerDialog2 = BetLimitsPickerDialog.this;
                                    BetLimitsPickerKt.BetLimitsPicker(list, value, resourceProvider, new Function1<BetLimitRegistrationModel, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.BetLimitsPickerDialog.onCreateView.1.1.1.1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(BetLimitRegistrationModel betLimitRegistrationModel2) {
                                            invoke2(betLimitRegistrationModel2);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                                        public final void invoke2(BetLimitRegistrationModel it) {
                                            RegistrationViewModel viewModel3;
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            viewModel3 = BetLimitsPickerDialog.this.getViewModel();
                                            viewModel3.getCurrentBetLimitLiveData().postValue(it);
                                            Dialog dialog2 = BetLimitsPickerDialog.this.getDialog();
                                            if (dialog2 != null) {
                                                dialog2.dismiss();
                                            }
                                        }
                                    }, composer2, 8);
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
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
        window.setBackgroundDrawableResource(R.drawable.bg_dialog_invalid_inset);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 81;
        window.setAttributes(attributes);
        window.getAttributes().windowAnimations = R.style.DefaultDialogAnimation;
    }
}
