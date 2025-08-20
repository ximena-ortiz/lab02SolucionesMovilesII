package com.softlabs.bet20.architecture.features.betslip.presentation.share_code;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.DismissDirection;
import androidx.compose.material.DismissState;
import androidx.compose.material.DismissValue;
import androidx.compose.material.FractionalThreshold;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.SwipeToDismissKt;
import androidx.compose.material.TextKt;
import androidx.compose.material.ThresholdConfig;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeContract;
import com.softlabs.core_ui.presentation.components.bottom_sheet.TopSheetDividerKt;
import com.softlabs.core_ui.presentation.components.button.ActionStateButtonKt;
import com.softlabs.core_ui.presentation.components.input.ClearableTextFieldKt;
import com.softlabs.core_ui.presentation.ui.theme.Dimensions;
import com.softlabs.core_ui.presentation.ui.theme.ThemeKt;
import com.softlabs.core_ui.presentation.ui.theme.color.ColorKt;
import com.softlabs.core_ui.presentation.ui.theme.color.SharedColorKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import presentation.components.containers.SwipeToDismissVerticalKt;
/* compiled from: ShareCodeInputDialog.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/ShareCodeInputDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "ShareCodeInputContent", "", "state", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$State;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Listener;", "(Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$State;Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Listener;Landroidx/compose/runtime/Composer;I)V", "ShareCodeInputScreen", "viewModel", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeViewModel;", "(Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeViewModel;Landroidx/compose/runtime/Composer;II)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "showError", "message", "", "showSuccess", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShareCodeInputDialog extends DialogFragment {
    public static final int $stable = 0;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(requireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1168761256, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$onCreateView$1$1
            /* JADX INFO: Access modifiers changed from: package-private */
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
                        ComposerKt.traceEventStart(-1168761256, i, -1, "com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog.onCreateView.<anonymous>.<anonymous> (ShareCodeInputDialog.kt:66)");
                    }
                    final ShareCodeInputDialog shareCodeInputDialog = ShareCodeInputDialog.this;
                    ThemeKt.SoftLabTheme(ComposableLambdaKt.composableLambda(composer, 882715819, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$onCreateView$1$1.1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            if ((i2 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(882715819, i2, -1, "com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog.onCreateView.<anonymous>.<anonymous>.<anonymous> (ShareCodeInputDialog.kt:67)");
                                }
                                final ShareCodeInputDialog shareCodeInputDialog2 = ShareCodeInputDialog.this;
                                composer2.startReplaceableGroup(1157296644);
                                ComposerKt.sourceInformation(composer2, "CC(remember)P(1):Composables.kt#9igjgp");
                                boolean changed = composer2.changed(shareCodeInputDialog2);
                                Object rememberedValue = composer2.rememberedValue();
                                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                                    rememberedValue = (Function1) new Function1<DismissValue, Boolean>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$onCreateView$1$1$1$dismissState$1$1
                                        /* JADX INFO: Access modifiers changed from: package-private */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Boolean invoke(DismissValue it) {
                                            Dialog dialog;
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            if (it == DismissValue.DismissedToEnd && (dialog = ShareCodeInputDialog.this.getDialog()) != null) {
                                                dialog.dismiss();
                                            }
                                            return true;
                                        }
                                    };
                                    composer2.updateRememberedValue(rememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                DismissState rememberDismissState = SwipeToDismissKt.rememberDismissState(null, (Function1) rememberedValue, composer2, 0, 1);
                                Set of = SetsKt.setOf(DismissDirection.StartToEnd);
                                C01091 c01091 = new Function1<DismissDirection, ThresholdConfig>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog.onCreateView.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final ThresholdConfig invoke(DismissDirection it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        return new FractionalThreshold(0.2f);
                                    }
                                };
                                Function3<RowScope, Composer, Integer, Unit> m6693getLambda1$app_bet20com_productionRelease = ComposableSingletons$ShareCodeInputDialogKt.INSTANCE.m6693getLambda1$app_bet20com_productionRelease();
                                final ShareCodeInputDialog shareCodeInputDialog3 = ShareCodeInputDialog.this;
                                SwipeToDismissVerticalKt.SwipeToDismissVertical(rememberDismissState, null, of, c01091, m6693getLambda1$app_bet20com_productionRelease, ComposableLambdaKt.composableLambda(composer2, 1927308400, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog.onCreateView.1.1.1.2
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                        invoke(rowScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope SwipeToDismissVertical, Composer composer3, int i3) {
                                        Intrinsics.checkNotNullParameter(SwipeToDismissVertical, "$this$SwipeToDismissVertical");
                                        if ((i3 & 81) == 16 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1927308400, i3, -1, "com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ShareCodeInputDialog.kt:79)");
                                        }
                                        ShareCodeInputDialog.this.ShareCodeInputScreen(null, composer3, 0, 1);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), composer2, 224640, 2);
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
        window.setBackgroundDrawableResource(R.drawable.bg_transparent_dialog_zero_inset);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 81;
        window.setAttributes(attributes);
        window.getAttributes().windowAnimations = R.style.DefaultDialogAnimation;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ShareCodeInputScreen(com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeViewModel r17, androidx.compose.runtime.Composer r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog.ShareCodeInputScreen(com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeViewModel, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSuccess() {
        FragmentActivity requireActivity = requireActivity();
        final BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.runOnUiThread(new Runnable() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ShareCodeInputDialog.showSuccess$lambda$4$lambda$3(BaseActivity.this, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSuccess$lambda$4$lambda$3(BaseActivity activity, ShareCodeInputDialog this$0) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.outcomes_added);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        BaseActivity.showSuccessBalloonSnack$default(activity, new BalloonSnack.MessageResourceType.Message(string), null, BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.SUCCESS, null, 18, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showError(final String str) {
        FragmentActivity requireActivity = requireActivity();
        final BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.runOnUiThread(new Runnable() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ShareCodeInputDialog.showError$lambda$6$lambda$5(BaseActivity.this, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showError$lambda$6$lambda$5(BaseActivity activity, String message) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(message, "$message");
        activity.showErrorBalloonSnack(new BalloonSnack.MessageResourceType.Message(message), BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.ERROR);
    }

    public final void ShareCodeInputContent(final CouponByShareCodeContract.State state, final CouponByShareCodeContract.Listener listener, Composer composer, final int i) {
        int i2;
        Composer composer2;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-1046987736);
        ComposerKt.sourceInformation(startRestartGroup, "C(ShareCodeInputContent)P(1)");
        if ((i & 14) == 0) {
            i2 = (startRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= startRestartGroup.changed(listener) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1046987736, i, -1, "com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog.ShareCodeInputContent (ShareCodeInputDialog.kt:162)");
            }
            float f = 16;
            float f2 = 8;
            float f3 = 12;
            Modifier m550paddingVpY3zN4$default = PaddingKt.m550paddingVpY3zN4$default(PaddingKt.m552paddingqDBjuR0$default(BackgroundKt.m221backgroundbw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.m813RoundedCornerShapea9UjIt4$default(Dp.m5363constructorimpl(f), Dp.m5363constructorimpl(f), 0.0f, 0.0f, 12, null)), ColorKt.getEventColor(), null, 2, null), 0.0f, Dp.m5363constructorimpl(f2), 0.0f, Dp.m5363constructorimpl(f3), 5, null), Dp.m5363constructorimpl(f), 0.0f, 2, null);
            startRestartGroup.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Column)P(2,3,1)75@3779L61,76@3845L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(m550paddingVpY3zN4$default);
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
            Updater.m2673setimpl(m2666constructorimpl, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(2058660585);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 276693570, "C77@3893L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            startRestartGroup.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation(startRestartGroup, "CC(remember):Composables.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new FocusRequester();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            startRestartGroup.endReplaceableGroup();
            final FocusRequester focusRequester = (FocusRequester) rememberedValue;
            Unit unit = Unit.INSTANCE;
            startRestartGroup.startReplaceableGroup(1157296644);
            ComposerKt.sourceInformation(startRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
            boolean changed = startRestartGroup.changed(focusRequester);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$ShareCodeInputContent$1$1$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                        FocusRequester.this.requestFocus();
                        return new DisposableEffectResult() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$ShareCodeInputContent$1$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            startRestartGroup.endReplaceableGroup();
            EffectsKt.DisposableEffect(unit, (Function1) rememberedValue2, startRestartGroup, 6);
            TopSheetDividerKt.TopSheetDivider(columnScopeInstance, startRestartGroup, 6);
            composer2 = startRestartGroup;
            TextKt.m1333Text4IGK_g(StringResources_androidKt.stringResource(R.string.enter_code, startRestartGroup, 6), PaddingKt.m552paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0.0f, Dp.m5363constructorimpl(f3), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable).m1106getOnBackground0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m5238boximpl(TextAlign.Companion.m5245getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getH4(), startRestartGroup, 48, 0, 65016);
            Modifier m552paddingqDBjuR0$default = PaddingKt.m552paddingqDBjuR0$default(Modifier.Companion, 0.0f, Dp.m5363constructorimpl(f), 0.0f, 0.0f, 13, null);
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            composer2.startReplaceableGroup(693286680);
            ComposerKt.sourceInformation(composer2, "CC(Row)P(2,1,3)76@3779L58,77@3842L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
            composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.Companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(m552paddingqDBjuR0$default);
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer m2666constructorimpl2 = Updater.m2666constructorimpl(composer2);
            Updater.m2673setimpl(m2666constructorimpl2, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m2673setimpl(m2666constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            modifierMaterializerOf2.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            ComposerKt.sourceInformationMarkerStart(composer2, -326682417, "C78@3887L9:Row.kt#2w3rfo");
            ClearableTextFieldKt.ClearableTextField(FocusRequesterModifierKt.focusRequester(SizeKt.m581height3ABfNKs(RowScope.CC.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, null), Dimensions.INSTANCE.m7182getButtonHeightD9Ej5fM()), focusRequester), !state.isProgress(), 6, state.isError(), new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$ShareCodeInputContent$1$2$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                    invoke2(str2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    CouponByShareCodeContract.Listener listener2 = CouponByShareCodeContract.Listener.this;
                    if (listener2 != null) {
                        listener2.onCodeTextChanged(text);
                    }
                }
            }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$ShareCodeInputContent$1$2$2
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
                    CouponByShareCodeContract.Listener listener2 = CouponByShareCodeContract.Listener.this;
                    if (listener2 != null) {
                        listener2.onVerifyClicked();
                    }
                }
            }, composer2, 384, 0);
            ActionStateButtonKt.ActionStateButton(StringResources_androidKt.stringResource(R.string.verify, composer2, 6), PaddingKt.m552paddingqDBjuR0$default(SizeKt.m600width3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(129)), Dp.m5363constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), state.getButtonState(), false, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$ShareCodeInputContent$1$2$3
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
                    CouponByShareCodeContract.Listener listener2 = CouponByShareCodeContract.Listener.this;
                    if (listener2 != null) {
                        listener2.onVerifyClicked();
                    }
                }
            }, composer2, 48, 8);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.startReplaceableGroup(-191188531);
            if (state.isError()) {
                String serverError = state.getServerError();
                if (serverError == null || StringsKt.isBlank(serverError)) {
                    str = StringResources_androidKt.stringResource(R.string.code_is_not_valid, composer2, 6);
                } else {
                    str = state.getServerError();
                }
            } else {
                str = "";
            }
            composer2.endReplaceableGroup();
            TextKt.m1333Text4IGK_g(str, PaddingKt.m552paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0.0f, Dp.m5363constructorimpl(4), 0.0f, 0.0f, 13, null), SharedColorKt.getSalmon(MaterialTheme.INSTANCE.getColors(composer2, MaterialTheme.$stable)), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getSubtitle1(), composer2, 48, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ShareCodeInputDialog$ShareCodeInputContent$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                invoke(composer3, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i3) {
                ShareCodeInputDialog.this.ShareCodeInputContent(state, listener, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
