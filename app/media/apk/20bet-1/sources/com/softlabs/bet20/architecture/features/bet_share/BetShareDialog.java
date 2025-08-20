package com.softlabs.bet20.architecture.features.bet_share;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.bet_share.BetShareContract;
import com.softlabs.bet20.architecture.features.bet_share.domain.model.BetShareConfig;
import com.softlabs.core.extensions.CommonKt;
import com.softlabs.core_ui.presentation.components.button.ButtonsKt;
import com.softlabs.core_ui.presentation.components.shimmer.ListShimmerKt;
import com.softlabs.core_ui.presentation.components.text.DialogTitleKt;
import com.softlabs.core_ui.presentation.ui.theme.ThemeKt;
import com.softlabs.core_ui.presentation.ui.theme.color.ColorKt;
import com.softlabs.core_ui.presentation.ui.theme.color.SharedColorKt;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: BetShareDialog.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\r\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0002J$\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u001a\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010.\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020#H\u0002J\u0010\u00101\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016¨\u00062"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_share/BetShareDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", GlobalKt.ARG_BET_SHARE_CONFIG, "Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig;", "getBetShareConfig", "()Lcom/softlabs/bet20/architecture/features/bet_share/domain/model/BetShareConfig;", "betShareConfig$delegate", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "viewModel", "Lcom/softlabs/bet20/architecture/features/bet_share/BetShareViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/bet_share/BetShareViewModel;", "viewModel$delegate", "ActionBarPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "BetShareContent", "state", "Lcom/softlabs/bet20/architecture/features/bet_share/BetShareContract$State;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/softlabs/bet20/architecture/features/bet_share/BetShareContract$Listener;", "(Lcom/softlabs/bet20/architecture/features/bet_share/BetShareContract$State;Lcom/softlabs/bet20/architecture/features/bet_share/BetShareContract$Listener;Landroidx/compose/runtime/Composer;I)V", "copyCode", "code", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "shareCode", "showError", "message", "showSuccessCopied", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BetShareDialog extends DialogFragment {
    public static final int $stable = 8;
    private final Lazy amplitudeUtils$delegate;
    private final Lazy betShareConfig$delegate;
    private final Lazy navigationUtil$delegate;
    private final Lazy viewModel$delegate;

    public BetShareDialog() {
        final BetShareDialog betShareDialog = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<BetShareViewModel>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.bet_share.BetShareViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final BetShareViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(BetShareViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final BetShareDialog betShareDialog2 = this;
        final Function0<ParametersHolder> function02 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(BetShareDialog.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = betShareDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function02);
            }
        });
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = betShareDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
        this.betShareConfig$delegate = LazyKt.lazy(new Function0<BetShareConfig>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$betShareConfig$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final BetShareConfig invoke() {
                Serializable serializable;
                if (Build.VERSION.SDK_INT >= 33) {
                    Bundle arguments = BetShareDialog.this.getArguments();
                    if (arguments != null) {
                        serializable = arguments.getSerializable(GlobalKt.ARG_BET_SHARE_CONFIG, BetShareConfig.class);
                        return (BetShareConfig) serializable;
                    }
                    return null;
                }
                Bundle arguments2 = BetShareDialog.this.getArguments();
                Serializable serializable2 = arguments2 != null ? arguments2.getSerializable(GlobalKt.ARG_BET_SHARE_CONFIG) : null;
                if (serializable2 instanceof BetShareConfig) {
                    return (BetShareConfig) serializable2;
                }
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BetShareViewModel getViewModel() {
        return (BetShareViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    private final BetShareConfig getBetShareConfig() {
        return (BetShareConfig) this.betShareConfig$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r7v5, types: [com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$onCreateView$listener$1] */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new BetShareDialog$onCreateView$1(this, null), 3, null);
        final ?? r7 = new BetShareContract.Listener() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$onCreateView$listener$1
            @Override // com.softlabs.bet20.architecture.features.bet_share.BetShareContract.Listener
            public void onCloseClicked() {
                BetShareViewModel viewModel;
                viewModel = BetShareDialog.this.getViewModel();
                viewModel.setEvent(BetShareContract.Event.Close.INSTANCE);
            }

            @Override // com.softlabs.bet20.architecture.features.bet_share.BetShareContract.Listener
            public void onCopyCodeClicked() {
                BetShareViewModel viewModel;
                viewModel = BetShareDialog.this.getViewModel();
                viewModel.setEvent(BetShareContract.Event.CopyCode.INSTANCE);
            }

            @Override // com.softlabs.bet20.architecture.features.bet_share.BetShareContract.Listener
            public void onShareLinkClicked() {
                BetShareViewModel viewModel;
                viewModel = BetShareDialog.this.getViewModel();
                viewModel.setEvent(BetShareContract.Event.ShareLink.INSTANCE);
            }

            @Override // com.softlabs.bet20.architecture.features.bet_share.BetShareContract.Listener
            public void onEnterCodeClicked() {
                BetShareViewModel viewModel;
                viewModel = BetShareDialog.this.getViewModel();
                viewModel.setEvent(BetShareContract.Event.EnterCode.INSTANCE);
            }
        };
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(requireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1594135755, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$onCreateView$2$1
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
                BetShareViewModel viewModel;
                if ((i & 11) != 2 || !composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1594135755, i, -1, "com.softlabs.bet20.architecture.features.bet_share.BetShareDialog.onCreateView.<anonymous>.<anonymous> (BetShareDialog.kt:138)");
                    }
                    viewModel = BetShareDialog.this.getViewModel();
                    final BetShareContract.State value = viewModel.getViewState().getValue();
                    final BetShareDialog betShareDialog = BetShareDialog.this;
                    final BetShareDialog$onCreateView$listener$1 betShareDialog$onCreateView$listener$1 = r7;
                    ThemeKt.SoftLabTheme(ComposableLambdaKt.composableLambda(composer, -698734626, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$onCreateView$2$1.1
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
                            if ((i2 & 11) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-698734626, i2, -1, "com.softlabs.bet20.architecture.features.bet_share.BetShareDialog.onCreateView.<anonymous>.<anonymous>.<anonymous> (BetShareDialog.kt:140)");
                            }
                            BetShareDialog.this.BetShareContent(value, betShareDialog$onCreateView$listener$1, composer2, 512);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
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
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BetShareConfig betShareConfig = getBetShareConfig();
        if (betShareConfig != null) {
            getViewModel().setEvent(new BetShareContract.Event.Init(betShareConfig));
        } else {
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
        window.setBackgroundDrawableResource(R.drawable.bg_transparent_dialog_invalid_inset);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 81;
        window.setAttributes(attributes);
        window.getAttributes().windowAnimations = R.style.DefaultDialogAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void BetShareContent(final BetShareContract.State state, final BetShareContract.Listener listener, Composer composer, final int i) {
        float m5363constructorimpl;
        float f;
        BoxScopeInstance boxScopeInstance;
        String str;
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1776944597);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1776944597, i, -1, "com.softlabs.bet20.architecture.features.bet_share.BetShareDialog.BetShareContent (BetShareDialog.kt:163)");
        }
        boolean isProgress = state.isProgress();
        if (getBetShareConfig() instanceof BetShareConfig.MyBets) {
            m5363constructorimpl = Dp.m5363constructorimpl(280);
        } else {
            m5363constructorimpl = Dp.m5363constructorimpl(344);
        }
        float f2 = m5363constructorimpl;
        float m5363constructorimpl2 = Dp.m5363constructorimpl(3);
        Modifier m581height3ABfNKs = SizeKt.m581height3ABfNKs(Modifier.Companion, f2);
        startRestartGroup.startReplaceableGroup(733328855);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Box)P(2,1,3)69@3214L67,70@3286L130:Box.kt#2w3rfo");
        MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, startRestartGroup, 0);
        startRestartGroup.startReplaceableGroup(-1323940314);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
        Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(m581height3ABfNKs);
        if (!(startRestartGroup.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        startRestartGroup.startReusableNode();
        if (startRestartGroup.getInserting()) {
            startRestartGroup.createNode(constructor);
        } else {
            startRestartGroup.useNode();
        }
        Composer m2666constructorimpl = Updater.m2666constructorimpl(startRestartGroup);
        Updater.m2673setimpl(m2666constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, 0);
        startRestartGroup.startReplaceableGroup(2058660585);
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1253629358, "C71@3331L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
        float f3 = 16;
        RoundedCornerShape m811RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m811RoundedCornerShape0680j_4(Dp.m5363constructorimpl(f3));
        startRestartGroup.startReplaceableGroup(-1482943973);
        if (isProgress) {
            f = f3;
            boxScopeInstance = boxScopeInstance2;
            str = "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh";
            i2 = 0;
            ListShimmerKt.m7163ShimmerProgressIndicatorRLL6an4(m811RoundedCornerShape0680j_4, ColorKt.getEventGradientColors(), SharedColorKt.getGreenProgress(MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable)), f2, m5363constructorimpl2, 0, startRestartGroup, 24640, 32);
        } else {
            f = f3;
            boxScopeInstance = boxScopeInstance2;
            str = "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh";
            i2 = 0;
        }
        startRestartGroup.endReplaceableGroup();
        BetShareConfig betShareConfig = state.getBetShareConfig();
        boolean orTrue = CommonKt.orTrue(betShareConfig != null ? Boolean.valueOf(betShareConfig.isSingle()) : null);
        float f4 = 2;
        RoundedCornerShape roundedCornerShape = m811RoundedCornerShape0680j_4;
        Modifier m548padding3ABfNKs = PaddingKt.m548padding3ABfNKs(ClipKt.clip(BackgroundKt.background$default(boxScopeInstance.align(PaddingKt.m550paddingVpY3zN4$default(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f2 - Dp.m5363constructorimpl(m5363constructorimpl2 * f4))), Dp.m5363constructorimpl(f4), 0.0f, 2, null), Alignment.Companion.getCenter()), Brush.Companion.m3015horizontalGradient8A3gB4$default(Brush.Companion, ColorKt.getEventGradientColors(), 0.0f, 0.0f, 0, 14, (Object) null), roundedCornerShape, 0.0f, 4, null), roundedCornerShape), Dp.m5363constructorimpl(f));
        startRestartGroup.startReplaceableGroup(-483455358);
        ComposerKt.sourceInformation(startRestartGroup, "CC(Column)P(2,3,1)75@3779L61,76@3845L133:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), startRestartGroup, i2);
        startRestartGroup.startReplaceableGroup(-1323940314);
        ComposerKt.sourceInformation(startRestartGroup, str);
        CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
        Function0<ComposeUiNode> constructor2 = ComposeUiNode.Companion.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(m548padding3ABfNKs);
        if (!(startRestartGroup.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        startRestartGroup.startReusableNode();
        if (startRestartGroup.getInserting()) {
            startRestartGroup.createNode(constructor2);
        } else {
            startRestartGroup.useNode();
        }
        Composer m2666constructorimpl2 = Updater.m2666constructorimpl(startRestartGroup);
        Updater.m2673setimpl(m2666constructorimpl2, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.m2673setimpl(m2666constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        modifierMaterializerOf2.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, Integer.valueOf(i2));
        startRestartGroup.startReplaceableGroup(2058660585);
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 276693570, "C77@3893L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        boolean z = !isProgress;
        DialogTitleKt.m7167DialogTitleaezQfng(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), TextAlign.m5238boximpl(TextAlign.Companion.m5245getCentere0LSkKk()), StringResources_androidKt.stringResource(orTrue ? R.string.share_single : R.string.share_multibet, startRestartGroup, i2), startRestartGroup, 6, 0);
        float f5 = 8;
        SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f5)), startRestartGroup, 6);
        SpacerKt.Spacer(ColumnScope.CC.weight$default(columnScopeInstance, Modifier.Companion, 1.0f, false, 2, null), startRestartGroup, i2);
        ButtonsKt.ButtonWithRightIcon(null, StringResources_androidKt.stringResource(R.string.copy_code, startRestartGroup, 6), PainterResources_androidKt.painterResource(R.drawable.ic_copy, startRestartGroup, 6), z, false, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$BetShareContent$1$1$1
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
                BetShareContract.Listener listener2 = BetShareContract.Listener.this;
                if (listener2 != null) {
                    listener2.onCopyCodeClicked();
                }
            }
        }, startRestartGroup, 512, 17);
        SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f5)), startRestartGroup, 6);
        ButtonsKt.ButtonWithRightIcon(null, StringResources_androidKt.stringResource(R.string.share_link, startRestartGroup, 6), PainterResources_androidKt.painterResource(R.drawable.ic_bet_share, startRestartGroup, 6), z, false, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$BetShareContent$1$1$2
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
                BetShareContract.Listener listener2 = BetShareContract.Listener.this;
                if (listener2 != null) {
                    listener2.onShareLinkClicked();
                }
            }
        }, startRestartGroup, 512, 17);
        startRestartGroup.startReplaceableGroup(-2033126496);
        if ((getBetShareConfig() instanceof BetShareConfig.SingleBetCoupon) || (getBetShareConfig() instanceof BetShareConfig.MultiBetCoupon)) {
            SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f5)), startRestartGroup, 6);
            ButtonsKt.ButtonWithRightIcon(null, StringResources_androidKt.stringResource(R.string.enter_code, startRestartGroup, 6), PainterResources_androidKt.painterResource(R.drawable.ic_search_code, startRestartGroup, 6), z, false, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$BetShareContent$1$1$3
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
                    BetShareContract.Listener listener2 = BetShareContract.Listener.this;
                    if (listener2 != null) {
                        listener2.onEnterCodeClicked();
                    }
                }
            }, startRestartGroup, 512, 17);
        }
        startRestartGroup.endReplaceableGroup();
        SpacerKt.Spacer(ColumnScope.CC.weight$default(columnScopeInstance, Modifier.Companion, 1.0f, false, 2, null), startRestartGroup, i2);
        SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(f5)), startRestartGroup, 6);
        ButtonsKt.GreenButton(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), StringResources_androidKt.stringResource(R.string.close, startRestartGroup, 6), z, true, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$BetShareContent$1$1$4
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
                BetShareContract.Listener listener2 = BetShareContract.Listener.this;
                if (listener2 != null) {
                    listener2.onCloseClicked();
                }
            }
        }, startRestartGroup, 3078, 0);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endNode();
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endReplaceableGroup();
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endNode();
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$BetShareContent$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i3) {
                BetShareDialog.this.BetShareContent(state, listener, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    private final void showSuccessCopied(String str) {
        FragmentActivity requireActivity = requireActivity();
        final BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.runOnUiThread(new Runnable() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BetShareDialog.showSuccessCopied$lambda$7$lambda$6(BaseActivity.this, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSuccessCopied$lambda$7$lambda$6(BaseActivity activity, BetShareDialog this$0) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.code_copied);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        BaseActivity.showSuccessBalloonSnack$default(activity, new BalloonSnack.MessageResourceType.Message(string), null, BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.ERROR, null, 18, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showError(final String str) {
        FragmentActivity requireActivity = requireActivity();
        final BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.runOnUiThread(new Runnable() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BetShareDialog.showError$lambda$9$lambda$8(BaseActivity.this, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showError$lambda$9$lambda$8(BaseActivity activity, String message) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(message, "$message");
        activity.showErrorBalloonSnack(new BalloonSnack.MessageResourceType.Message(message), BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void copyCode(String str) {
        ClipboardManager clipboardManager = (ClipboardManager) requireContext().getSystemService("clipboard");
        ClipData newPlainText = ClipData.newPlainText("bet code", str);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(newPlainText);
        }
        showSuccessCopied(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shareCode(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType("text/plain");
        Context context = getContext();
        if (context != null) {
            context.startActivity(Intent.createChooser(intent, null));
        }
    }

    public final void ActionBarPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1940598560);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionBarPreview)");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1940598560, i, -1, "com.softlabs.bet20.architecture.features.bet_share.BetShareDialog.ActionBarPreview (BetShareDialog.kt:280)");
        }
        ThemeKt.SoftLabTheme(ComposableLambdaKt.composableLambda(startRestartGroup, -517555789, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$ActionBarPreview$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                if ((i2 & 11) == 2 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-517555789, i2, -1, "com.softlabs.bet20.architecture.features.bet_share.BetShareDialog.ActionBarPreview.<anonymous> (BetShareDialog.kt:282)");
                }
                BetShareDialog.this.BetShareContent(new BetShareContract.State(null, false, 3, null), null, composer2, 560);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), startRestartGroup, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareDialog$ActionBarPreview$2
            /* JADX INFO: Access modifiers changed from: package-private */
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
                BetShareDialog.this.ActionBarPreview(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
