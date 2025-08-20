package com.softlabs.core_ui.presentation.components.list;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt;
import com.airbnb.lottie.compose.LottieAnimationKt;
import com.airbnb.lottie.compose.LottieAnimationState;
import com.airbnb.lottie.compose.LottieCompositionResult;
import com.airbnb.lottie.compose.LottieCompositionSpec;
import com.airbnb.lottie.compose.RememberLottieCompositionKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.core_ui.presentation.components.button.ButtonsKt;
import com.softlabs.core_ui.presentation.components.shimmer.ListShimmerKt;
import com.softlabs.core_ui.presentation.ui.theme.Dimensions;
import com.softlabs.core_ui.presentation.ui.theme.ThemeKt;
import com.softlabs.core_ui.presentation.ui.theme.color.SharedColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
/* compiled from: PagingLazyList.kt */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\u0015\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010\u0007\u001a\u0096\u0002\u0010\b\u001a\u00020\u0001\"\b\b\u0000\u0010\t*\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u0002H\t\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u001e\b\u0002\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\u001e\b\u0002\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\u001e\b\u0002\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0002\b\u00182\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0002\u0010!¨\u0006\"²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002"}, d2 = {"EmptyViewPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "LoadingItem", "LoadingView", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "PagingLazyColumn", ExifInterface.GPS_DIRECTION_TRUE, "", "pagingData", "Landroidx/paging/compose/LazyPagingItems;", "emptyViewInfo", "Lcom/softlabs/core_ui/presentation/components/list/ListPlaceholderView;", "errorViewInfo", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "reverseLayout", "", "loadingView", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyItemScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "loadingItemView", "errorItemView", "errorRefreshView", "emptyView", FirebaseAnalytics.Param.CONTENT, "Landroidx/compose/foundation/lazy/LazyListScope;", "(Landroidx/compose/ui/Modifier;Landroidx/paging/compose/LazyPagingItems;Lcom/softlabs/core_ui/presentation/components/list/ListPlaceholderView;Lcom/softlabs/core_ui/presentation/components/list/ListPlaceholderView;Landroidx/compose/foundation/lazy/LazyListState;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "PlaceholderView", "(Landroidx/compose/ui/Modifier;Lcom/softlabs/core_ui/presentation/components/list/ListPlaceholderView;Landroidx/compose/runtime/Composer;I)V", "core-ui_bet20com_productionRelease", "progress", ""}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PagingLazyListKt {
    public static final /* synthetic */ void access$LoadingItem(Composer composer, int i) {
        LoadingItem(composer, i);
    }

    public static final /* synthetic */ void access$LoadingView(Modifier modifier, Composer composer, int i) {
        LoadingView(modifier, composer, i);
    }

    public static final /* synthetic */ void access$PlaceholderView(Modifier modifier, ListPlaceholderView listPlaceholderView, Composer composer, int i) {
        PlaceholderView(modifier, listPlaceholderView, composer, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:383:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void PagingLazyColumn(androidx.compose.ui.Modifier r38, final androidx.paging.compose.LazyPagingItems<T> r39, com.softlabs.core_ui.presentation.components.list.ListPlaceholderView r40, com.softlabs.core_ui.presentation.components.list.ListPlaceholderView r41, androidx.compose.foundation.lazy.LazyListState r42, boolean r43, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.lazy.LazyItemScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.lazy.LazyItemScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r45, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.lazy.LazyItemScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r46, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.lazy.LazyItemScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.lazy.LazyItemScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r48, final kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.LazyListScope, kotlin.Unit> r49, androidx.compose.runtime.Composer r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.core_ui.presentation.components.list.PagingLazyListKt.PagingLazyColumn(androidx.compose.ui.Modifier, androidx.paging.compose.LazyPagingItems, com.softlabs.core_ui.presentation.components.list.ListPlaceholderView, com.softlabs.core_ui.presentation.components.list.ListPlaceholderView, androidx.compose.foundation.lazy.LazyListState, boolean, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final void LoadingView(final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-1041155847);
        if ((i & 14) == 0) {
            i2 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) != 2 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1041155847, i2, -1, "com.softlabs.core_ui.presentation.components.list.LoadingView (PagingLazyList.kt:114)");
            }
            int i3 = i2 & 14;
            startRestartGroup.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Column)P(2,3,1)75@3779L61,76@3845L133:Column.kt#2w3rfo");
            int i4 = i3 >> 3;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), startRestartGroup, (i4 & 112) | (i4 & 14));
            startRestartGroup.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
            int i5 = ((((i3 << 3) & 112) << 9) & 7168) | 6;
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
            modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, Integer.valueOf((i5 >> 3) & 112));
            startRestartGroup.startReplaceableGroup(2058660585);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 276693570, "C77@3893L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            SpacerKt.Spacer(SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(16)), startRestartGroup, 6);
            composer2 = startRestartGroup;
            ListShimmerKt.m7165SimpleListShimmerS0FDPhg(null, null, null, 0L, Dimensions.INSTANCE.m7181getBigProgressBarHeightD9Ej5fM(), 0.0f, 0, 0, false, startRestartGroup, 24576, 495);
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
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.list.PagingLazyListKt$LoadingView$2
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

            public final void invoke(Composer composer3, int i6) {
                PagingLazyListKt.LoadingView(Modifier.this, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    public static final void LoadingItem(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-799077484);
        if (i != 0 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-799077484, i, -1, "com.softlabs.core_ui.presentation.components.list.LoadingItem (PagingLazyList.kt:123)");
            }
            Modifier m550paddingVpY3zN4$default = PaddingKt.m550paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0.0f, Dp.m5363constructorimpl(16), 1, null);
            startRestartGroup.startReplaceableGroup(693286680);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Row)P(2,1,3)76@3779L58,77@3842L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getTop(), startRestartGroup, 6);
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
            Updater.m2673setimpl(m2666constructorimpl, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(2058660585);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -326682417, "C78@3887L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ProgressIndicatorKt.m1225CircularProgressIndicatorLxG7B9w(SizeKt.m595size3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl(30)), MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable).m1106getOnBackground0d7_KjU(), Dp.m5363constructorimpl(2), 0L, 0, startRestartGroup, 390, 24);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endNode();
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.list.PagingLazyListKt$LoadingItem$2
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
                PagingLazyListKt.LoadingItem(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v22 */
    public static final void PlaceholderView(final Modifier modifier, final ListPlaceholderView listPlaceholderView, Composer composer, final int i) {
        int i2;
        String str;
        Function0<Unit> function0;
        Composer composer2;
        int i3;
        Composer composer3;
        Composer composer4;
        Composer composer5;
        Composer startRestartGroup = composer.startRestartGroup(-1609732784);
        if ((i & 14) == 0) {
            i2 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= startRestartGroup.changed(listPlaceholderView) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1609732784, i, -1, "com.softlabs.core_ui.presentation.components.list.PlaceholderView (PagingLazyList.kt:142)");
            }
            Integer placeholderAnimationRawFile = listPlaceholderView != null ? listPlaceholderView.getPlaceholderAnimationRawFile() : null;
            String title = listPlaceholderView != null ? listPlaceholderView.getTitle() : null;
            String str2 = title == null ? "" : title;
            String subTitle = listPlaceholderView != null ? listPlaceholderView.getSubTitle() : null;
            String str3 = subTitle == null ? "" : subTitle;
            String buttonText = listPlaceholderView != null ? listPlaceholderView.getButtonText() : null;
            Function0<Unit> buttonClickListener = listPlaceholderView != null ? listPlaceholderView.getButtonClickListener() : null;
            float f = 24;
            Modifier m552paddingqDBjuR0$default = PaddingKt.m552paddingqDBjuR0$default(PaddingKt.m550paddingVpY3zN4$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null), Dp.m5363constructorimpl(f), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m5363constructorimpl(f), 7, null);
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            startRestartGroup.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Column)P(2,3,1)75@3779L61,76@3845L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), centerHorizontally, startRestartGroup, 54);
            startRestartGroup.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(m552paddingqDBjuR0$default);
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
            startRestartGroup.startReplaceableGroup(-799814034);
            if (placeholderAnimationRawFile != null) {
                function0 = buttonClickListener;
                LottieCompositionResult rememberLottieComposition = RememberLottieCompositionKt.rememberLottieComposition(LottieCompositionSpec.RawRes.m6109boximpl(LottieCompositionSpec.RawRes.m6110constructorimpl(placeholderAnimationRawFile.intValue())), null, null, null, null, null, startRestartGroup, 0, 62);
                final LottieAnimationState animateLottieCompositionAsState = AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState(rememberLottieComposition.getValue(), true, false, false, null, 1.0f, Integer.MAX_VALUE, null, false, false, startRestartGroup, 1769528, 924);
                LottieComposition value = rememberLottieComposition.getValue();
                Modifier m581height3ABfNKs = SizeKt.m581height3ABfNKs(Modifier.Companion, Dp.m5363constructorimpl((float) ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
                ContentScale fit = ContentScale.Companion.getFit();
                startRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(startRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                boolean changed = startRestartGroup.changed(animateLottieCompositionAsState);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                    rememberedValue = (Function0) new Function0<Float>() { // from class: com.softlabs.core_ui.presentation.components.list.PagingLazyListKt$PlaceholderView$1$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final Float invoke() {
                            float PlaceholderView$lambda$5$lambda$2;
                            PlaceholderView$lambda$5$lambda$2 = PagingLazyListKt.PlaceholderView$lambda$5$lambda$2(LottieAnimationState.this);
                            return Float.valueOf(PlaceholderView$lambda$5$lambda$2);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                startRestartGroup.endReplaceableGroup();
                str = "CC(remember)P(1):Composables.kt#9igjgp";
                composer2 = startRestartGroup;
                LottieAnimationKt.LottieAnimation(value, rememberedValue, m581height3ABfNKs, false, false, false, null, false, null, null, fit, false, null, null, composer2, 392, 6, 15352);
            } else {
                str = "CC(remember)P(1):Composables.kt#9igjgp";
                function0 = buttonClickListener;
                composer2 = startRestartGroup;
            }
            composer2.endReplaceableGroup();
            Composer composer6 = composer2;
            composer6.startReplaceableGroup(-799813364);
            if (!StringsKt.isBlank(str2)) {
                i3 = 1;
                composer3 = composer6;
                TextKt.m1333Text4IGK_g(str2, PaddingKt.m552paddingqDBjuR0$default(Modifier.Companion, 0.0f, Dp.m5363constructorimpl(32), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColors(composer6, MaterialTheme.$stable).m1106getOnBackground0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m5238boximpl(TextAlign.Companion.m5245getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getH3(), composer3, 48, 0, 65016);
            } else {
                i3 = 1;
                composer3 = composer6;
            }
            composer3.endReplaceableGroup();
            Composer composer7 = composer3;
            composer7.startReplaceableGroup(-799813043);
            if (((StringsKt.isBlank(str3) ? 1 : 0) ^ i3) != 0) {
                composer4 = composer7;
                TextKt.m1333Text4IGK_g(str3, PaddingKt.m552paddingqDBjuR0$default(Modifier.Companion, 0.0f, Dp.m5363constructorimpl(8), 0.0f, 0.0f, 13, null), SharedColorKt.getGrayFont(MaterialTheme.INSTANCE.getColors(composer7, MaterialTheme.$stable)), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m5238boximpl(TextAlign.Companion.m5245getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getBody1(), composer4, 48, 0, 65016);
            } else {
                composer4 = composer7;
            }
            composer4.endReplaceableGroup();
            composer5 = composer4;
            composer5.startReplaceableGroup(266991345);
            String str4 = buttonText;
            if (((str4 == null || StringsKt.isBlank(str4)) ? i3 : 0) == 0) {
                Modifier m552paddingqDBjuR0$default2 = PaddingKt.m552paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i3, null), 0.0f, Dp.m5363constructorimpl(16), 0.0f, 0.0f, 13, null);
                composer5.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composer5, str);
                final Function0<Unit> function02 = function0;
                boolean changed2 = composer5.changed(function02);
                Object rememberedValue2 = composer5.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.Companion.getEmpty()) {
                    rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.softlabs.core_ui.presentation.components.list.PagingLazyListKt$PlaceholderView$1$2$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }
                    };
                    composer5.updateRememberedValue(rememberedValue2);
                }
                composer5.endReplaceableGroup();
                ButtonsKt.ButtonWithIcon(m552paddingqDBjuR0$default2, buttonText, null, false, true, (Function0) rememberedValue2, composer5, 24582, 12);
            }
            composer5.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endReplaceableGroup();
            composer5.endNode();
            composer5.endReplaceableGroup();
            composer5.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            composer5 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer5.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.list.PagingLazyListKt$PlaceholderView$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer8, Integer num) {
                invoke(composer8, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer8, int i4) {
                PagingLazyListKt.PlaceholderView(Modifier.this, listPlaceholderView, composer8, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    public static final float PlaceholderView$lambda$5$lambda$2(LottieAnimationState lottieAnimationState) {
        return lottieAnimationState.getValue().floatValue();
    }

    public static final void EmptyViewPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(193581361);
        if (i != 0 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(193581361, i, -1, "com.softlabs.core_ui.presentation.components.list.EmptyViewPreview (PagingLazyList.kt:208)");
            }
            ThemeKt.SoftLabTheme(ComposableSingletons$PagingLazyListKt.INSTANCE.m7153getLambda4$core_ui_bet20com_productionRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.list.PagingLazyListKt$EmptyViewPreview$1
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
                PagingLazyListKt.EmptyViewPreview(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
