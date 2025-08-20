package com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.features.forecast.data.models.Outcome;
import com.softlabs.bet20.databinding.ItemForecastHistoryBinding;
import com.softlabs.core.domain.enums.ForecastHistoryStatus;
import com.softlabs.core.domain.enums.ForecastOutcomeHistoryStatus;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: ForecastHistoryItemView.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u00122\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001aH\u0007J\u0012\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 H\u0007J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#H\u0007J\u001a\u0010$\u001a\u00020\u00122\u0010\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u0014H\u0007J\u0010\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0017H\u0007J\u0012\u0010)\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u001dH\u0007J\u0016\u0010+\u001a\u00020\u00122\f\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\u0014H\u0007J*\u0010-\u001a\u00020\u0012*\u00020.2\u0006\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u0002002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u00062"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/presentation/epoxy/model/ForecastHistoryItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemForecastHistoryBinding;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "getResourceProvider", "()Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "resourceProvider$delegate", "Lkotlin/Lazy;", "initPossibleWin", "", "outcomesList", "", "Lcom/softlabs/bet20/architecture/features/forecast/data/models/Outcome;", "forecastStatus", "Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", "setClickOpenForecast", "action", "Lkotlin/Function0;", "setIdForecastHistory", "id", "", "setOutcomesNumber", "outcomesNumber", "", "setOutcomesStatus", "outcomesStatusWithForecastStatus", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/epoxy/model/OutcomesStatusWithForecastStatus;", "setSportIcons", "iconList", "", "setStatus", "status", "setTime", "time", "setWinningAmount", "winningAmount", "showStrikeThrough", "Landroid/widget/TextView;", "show", "", "isNeedWhiteColor", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastHistoryItemView extends ConstraintLayout implements KoinComponent {
    public static final int $stable = 8;
    private final ItemForecastHistoryBinding binding;
    private final Lazy resourceProvider$delegate;

    /* compiled from: ForecastHistoryItemView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ForecastHistoryStatus.values().length];
            try {
                iArr[ForecastHistoryStatus.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ForecastHistoryStatus.CALCULATING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ForecastHistoryStatus.WON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ForecastHistoryStatus.LOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastHistoryItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final ForecastHistoryItemView forecastHistoryItemView = this;
        this.resourceProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ResourceProvider>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemView$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ResourceProvider invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ResourceProvider.class), qualifier, function0);
            }
        });
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_forecast_history);
        ItemForecastHistoryBinding bind = ItemForecastHistoryBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastHistoryItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        final ForecastHistoryItemView forecastHistoryItemView = this;
        this.resourceProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ResourceProvider>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemView$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ResourceProvider invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ResourceProvider.class), qualifier, function0);
            }
        });
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_forecast_history);
        ItemForecastHistoryBinding bind = ItemForecastHistoryBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    private final ResourceProvider getResourceProvider() {
        return (ResourceProvider) this.resourceProvider$delegate.getValue();
    }

    public final void setWinningAmount(List<String> winningAmount) {
        Intrinsics.checkNotNullParameter(winningAmount, "winningAmount");
        TextView outcomeWinValue1000 = this.binding.outcomeWinValue1000;
        Intrinsics.checkNotNullExpressionValue(outcomeWinValue1000, "outcomeWinValue1000");
        List<String> list = winningAmount;
        outcomeWinValue1000.setVisibility(list.isEmpty() ^ true ? 0 : 8);
        TextView outcomeWinValue100 = this.binding.outcomeWinValue100;
        Intrinsics.checkNotNullExpressionValue(outcomeWinValue100, "outcomeWinValue100");
        outcomeWinValue100.setVisibility(list.isEmpty() ^ true ? 0 : 8);
        TextView outcomeWinValue50 = this.binding.outcomeWinValue50;
        Intrinsics.checkNotNullExpressionValue(outcomeWinValue50, "outcomeWinValue50");
        outcomeWinValue50.setVisibility(list.isEmpty() ^ true ? 0 : 8);
        View bottomSpacer = this.binding.bottomSpacer;
        Intrinsics.checkNotNullExpressionValue(bottomSpacer, "bottomSpacer");
        bottomSpacer.setVisibility(winningAmount.isEmpty() ? 0 : 8);
        View line = this.binding.line;
        Intrinsics.checkNotNullExpressionValue(line, "line");
        line.setVisibility(list.isEmpty() ^ true ? 0 : 8);
        if (winningAmount.size() >= 1) {
            this.binding.outcomeWinValue1000.setText(winningAmount.get(0));
        }
        if (winningAmount.size() >= 2) {
            this.binding.outcomeWinValue100.setText(winningAmount.get(1));
        }
        if (winningAmount.size() >= 3) {
            this.binding.outcomeWinValue50.setText(winningAmount.get(2));
        }
    }

    public final void setSportIcons(List<String> list) {
        if (list != null) {
            this.binding.sportIconsView.hideSportsIcons();
            this.binding.sportIconsView.setSportsIcons(list);
            return;
        }
        this.binding.sportIconsView.hideSportsIcons();
    }

    public final void setOutcomesNumber(int i) {
        TextView textView = this.binding.outcomesNumberTextView;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(getResourceProvider().getString(R.string.outcomesForecast, Integer.valueOf(i)), Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        textView.setText(format);
    }

    public final void setTime(CharSequence charSequence) {
        if (charSequence != null) {
            this.binding.dateForecastText.setText(charSequence.toString());
            TextView idForecastText = this.binding.idForecastText;
            Intrinsics.checkNotNullExpressionValue(idForecastText, "idForecastText");
            idForecastText.setVisibility(0);
            TextView dateForecastText = this.binding.dateForecastText;
            Intrinsics.checkNotNullExpressionValue(dateForecastText, "dateForecastText");
            dateForecastText.setVisibility(0);
            TextView forecastLobbyTitle = this.binding.forecastLobbyTitle;
            Intrinsics.checkNotNullExpressionValue(forecastLobbyTitle, "forecastLobbyTitle");
            forecastLobbyTitle.setVisibility(8);
            return;
        }
        TextView forecastLobbyTitle2 = this.binding.forecastLobbyTitle;
        Intrinsics.checkNotNullExpressionValue(forecastLobbyTitle2, "forecastLobbyTitle");
        forecastLobbyTitle2.setVisibility(0);
        TextView dateForecastText2 = this.binding.dateForecastText;
        Intrinsics.checkNotNullExpressionValue(dateForecastText2, "dateForecastText");
        dateForecastText2.setVisibility(8);
        TextView idForecastText2 = this.binding.idForecastText;
        Intrinsics.checkNotNullExpressionValue(idForecastText2, "idForecastText");
        idForecastText2.setVisibility(8);
        this.binding.forecastLobbyTitle.setText(getResourceProvider().getString(R.string.forecast));
    }

    public final void setIdForecastHistory(CharSequence charSequence) {
        if (charSequence != null) {
            TextView textView = this.binding.idForecastText;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("ID %s", Arrays.copyOf(new Object[]{charSequence}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            textView.setText(format);
        }
    }

    public final void setStatus(ForecastHistoryStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        int i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        if (i == 1) {
            this.binding.statusText.setText(getResourceProvider().getString(R.string.pending));
            this.binding.statusText.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.bg_mybet_pending));
        } else if (i == 2) {
            this.binding.statusText.setText(getResourceProvider().getString(R.string.calculation));
            this.binding.statusText.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.bg_mybet_pending));
        } else if (i == 3) {
            this.binding.statusText.setText(getResourceProvider().getString(R.string.betStatusWon));
            this.binding.statusText.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.bg_mybet_won));
        } else if (i != 4) {
        } else {
            this.binding.statusText.setText(getResourceProvider().getString(R.string.betStatusLose));
            this.binding.statusText.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.bg_mybet_lost));
        }
    }

    public final void setOutcomesStatus(OutcomesStatusWithForecastStatus outcomesStatusWithForecastStatus) {
        Intrinsics.checkNotNullParameter(outcomesStatusWithForecastStatus, "outcomesStatusWithForecastStatus");
        List<Outcome> outcomesList = outcomesStatusWithForecastStatus.getOutcomesList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(outcomesList, 10));
        for (Outcome outcome : outcomesList) {
            arrayList.add(outcome.getStatus());
        }
        this.binding.forecastStatusesView.addStatusesForecast(arrayList);
        initPossibleWin(outcomesStatusWithForecastStatus.getOutcomesList(), outcomesStatusWithForecastStatus.getForecastStatus());
    }

    private final void initPossibleWin(List<Outcome> list, ForecastHistoryStatus forecastHistoryStatus) {
        List<Outcome> list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Outcome) next).getStatus() == ForecastOutcomeHistoryStatus.LOST) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (((Outcome) obj).getStatus() == ForecastOutcomeHistoryStatus.WON) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            if (((Outcome) obj2).getStatus() == ForecastOutcomeHistoryStatus.PENDING) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.size() == 0) {
            if (size >= 3) {
                TextView outcomeWinValue50 = this.binding.outcomeWinValue50;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue50, "outcomeWinValue50");
                showStrikeThrough$default(this, outcomeWinValue50, true, false, forecastHistoryStatus, 2, null);
                TextView outcomeWinValue100 = this.binding.outcomeWinValue100;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue100, "outcomeWinValue100");
                showStrikeThrough$default(this, outcomeWinValue100, true, false, forecastHistoryStatus, 2, null);
                TextView outcomeWinValue1000 = this.binding.outcomeWinValue1000;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue1000, "outcomeWinValue1000");
                showStrikeThrough$default(this, outcomeWinValue1000, true, false, forecastHistoryStatus, 2, null);
            } else if (size == 2) {
                TextView outcomeWinValue502 = this.binding.outcomeWinValue50;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue502, "outcomeWinValue50");
                showStrikeThrough$default(this, outcomeWinValue502, false, false, forecastHistoryStatus, 2, null);
                TextView outcomeWinValue1002 = this.binding.outcomeWinValue100;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue1002, "outcomeWinValue100");
                showStrikeThrough$default(this, outcomeWinValue1002, true, false, forecastHistoryStatus, 2, null);
                TextView outcomeWinValue10002 = this.binding.outcomeWinValue1000;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue10002, "outcomeWinValue1000");
                showStrikeThrough$default(this, outcomeWinValue10002, true, false, forecastHistoryStatus, 2, null);
            } else if (size == 1) {
                TextView outcomeWinValue503 = this.binding.outcomeWinValue50;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue503, "outcomeWinValue50");
                showStrikeThrough$default(this, outcomeWinValue503, true, false, forecastHistoryStatus, 2, null);
                TextView outcomeWinValue1003 = this.binding.outcomeWinValue100;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue1003, "outcomeWinValue100");
                showStrikeThrough$default(this, outcomeWinValue1003, false, false, forecastHistoryStatus, 2, null);
                TextView outcomeWinValue10003 = this.binding.outcomeWinValue1000;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue10003, "outcomeWinValue1000");
                showStrikeThrough$default(this, outcomeWinValue10003, true, false, forecastHistoryStatus, 2, null);
            } else if (size2 == 10) {
                TextView outcomeWinValue504 = this.binding.outcomeWinValue50;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue504, "outcomeWinValue50");
                showStrikeThrough$default(this, outcomeWinValue504, true, false, forecastHistoryStatus, 2, null);
                TextView outcomeWinValue1004 = this.binding.outcomeWinValue100;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue1004, "outcomeWinValue100");
                showStrikeThrough$default(this, outcomeWinValue1004, true, false, forecastHistoryStatus, 2, null);
                TextView outcomeWinValue10004 = this.binding.outcomeWinValue1000;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue10004, "outcomeWinValue1000");
                showStrikeThrough$default(this, outcomeWinValue10004, false, false, forecastHistoryStatus, 2, null);
            } else {
                TextView outcomeWinValue505 = this.binding.outcomeWinValue50;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue505, "outcomeWinValue50");
                showStrikeThrough$default(this, outcomeWinValue505, false, false, forecastHistoryStatus, 2, null);
                TextView outcomeWinValue1005 = this.binding.outcomeWinValue100;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue1005, "outcomeWinValue100");
                showStrikeThrough$default(this, outcomeWinValue1005, false, false, forecastHistoryStatus, 2, null);
                TextView outcomeWinValue10005 = this.binding.outcomeWinValue1000;
                Intrinsics.checkNotNullExpressionValue(outcomeWinValue10005, "outcomeWinValue1000");
                showStrikeThrough$default(this, outcomeWinValue10005, false, false, forecastHistoryStatus, 2, null);
            }
        } else if (size >= 3) {
            TextView outcomeWinValue506 = this.binding.outcomeWinValue50;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue506, "outcomeWinValue50");
            showStrikeThrough$default(this, outcomeWinValue506, true, false, forecastHistoryStatus, 2, null);
            TextView outcomeWinValue1006 = this.binding.outcomeWinValue100;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue1006, "outcomeWinValue100");
            showStrikeThrough$default(this, outcomeWinValue1006, true, false, forecastHistoryStatus, 2, null);
            TextView outcomeWinValue10006 = this.binding.outcomeWinValue1000;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue10006, "outcomeWinValue1000");
            showStrikeThrough$default(this, outcomeWinValue10006, true, false, forecastHistoryStatus, 2, null);
        } else if (size == 2) {
            TextView outcomeWinValue507 = this.binding.outcomeWinValue50;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue507, "outcomeWinValue50");
            showStrikeThrough$default(this, outcomeWinValue507, false, false, forecastHistoryStatus, 2, null);
            TextView outcomeWinValue1007 = this.binding.outcomeWinValue100;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue1007, "outcomeWinValue100");
            showStrikeThrough$default(this, outcomeWinValue1007, true, false, forecastHistoryStatus, 2, null);
            TextView outcomeWinValue10007 = this.binding.outcomeWinValue1000;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue10007, "outcomeWinValue1000");
            showStrikeThrough$default(this, outcomeWinValue10007, true, false, forecastHistoryStatus, 2, null);
        } else if (size == 1) {
            TextView outcomeWinValue508 = this.binding.outcomeWinValue50;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue508, "outcomeWinValue50");
            showStrikeThrough$default(this, outcomeWinValue508, false, false, forecastHistoryStatus, 2, null);
            TextView outcomeWinValue1008 = this.binding.outcomeWinValue100;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue1008, "outcomeWinValue100");
            showStrikeThrough$default(this, outcomeWinValue1008, false, false, forecastHistoryStatus, 2, null);
            TextView outcomeWinValue10008 = this.binding.outcomeWinValue1000;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue10008, "outcomeWinValue1000");
            showStrikeThrough$default(this, outcomeWinValue10008, true, false, forecastHistoryStatus, 2, null);
        } else if (size2 == 9) {
            TextView outcomeWinValue509 = this.binding.outcomeWinValue50;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue509, "outcomeWinValue50");
            showStrikeThrough$default(this, outcomeWinValue509, true, false, forecastHistoryStatus, 2, null);
            TextView outcomeWinValue1009 = this.binding.outcomeWinValue100;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue1009, "outcomeWinValue100");
            showStrikeThrough$default(this, outcomeWinValue1009, false, false, forecastHistoryStatus, 2, null);
            TextView outcomeWinValue10009 = this.binding.outcomeWinValue1000;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue10009, "outcomeWinValue1000");
            showStrikeThrough$default(this, outcomeWinValue10009, false, false, forecastHistoryStatus, 2, null);
        } else {
            TextView outcomeWinValue5010 = this.binding.outcomeWinValue50;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue5010, "outcomeWinValue50");
            showStrikeThrough$default(this, outcomeWinValue5010, false, false, forecastHistoryStatus, 2, null);
            TextView outcomeWinValue10010 = this.binding.outcomeWinValue100;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue10010, "outcomeWinValue100");
            showStrikeThrough$default(this, outcomeWinValue10010, false, false, forecastHistoryStatus, 2, null);
            TextView outcomeWinValue100010 = this.binding.outcomeWinValue1000;
            Intrinsics.checkNotNullExpressionValue(outcomeWinValue100010, "outcomeWinValue1000");
            showStrikeThrough$default(this, outcomeWinValue100010, false, false, forecastHistoryStatus, 2, null);
        }
    }

    public final void setClickOpenForecast(final Function0<Unit> function0) {
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForecastHistoryItemView.setClickOpenForecast$lambda$4(Function0.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickOpenForecast$lambda$4(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    static /* synthetic */ void showStrikeThrough$default(ForecastHistoryItemView forecastHistoryItemView, TextView textView, boolean z, boolean z2, ForecastHistoryStatus forecastHistoryStatus, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            forecastHistoryStatus = null;
        }
        forecastHistoryItemView.showStrikeThrough(textView, z, z2, forecastHistoryStatus);
    }

    private final void showStrikeThrough(TextView textView, boolean z, boolean z2, ForecastHistoryStatus forecastHistoryStatus) {
        int i = R.color.dtWhite;
        if (z) {
            textView.setPaintFlags(textView.getPaintFlags() | 16);
            Context context = textView.getContext();
            if (!z2) {
                i = R.color.white60;
            }
            textView.setTextColor(ContextCompat.getColor(context, i));
            return;
        }
        textView.setPaintFlags(textView.getPaintFlags() & (-17));
        Context context2 = textView.getContext();
        if (forecastHistoryStatus != ForecastHistoryStatus.WON) {
            i = R.color.white60;
        }
        textView.setTextColor(ContextCompat.getColor(context2, i));
    }
}
