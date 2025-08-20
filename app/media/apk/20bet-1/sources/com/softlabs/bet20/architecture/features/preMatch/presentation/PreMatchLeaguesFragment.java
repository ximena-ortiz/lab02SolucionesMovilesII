package com.softlabs.bet20.architecture.features.preMatch.presentation;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.utils.DateUtil;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerKt;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchMode;
import com.softlabs.bet20.architecture.features.preMatch.presentation.LeagueAdapter;
import com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.PreMatchLeaguesViewModel;
import com.softlabs.bet20.databinding.FragmentPrematchLeaguesBinding;
import com.softlabs.core.data.models.AppLanguageKt;
import com.softlabs.core.data.models.ApplicationLanguageData;
import com.softlabs.network.model.response.events.EventStatus;
import com.softlabs.network.model.response.preMatch.League;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: PreMatchLeaguesFragment.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J$\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0010\u0010:\u001a\u0002002\u0006\u0010;\u001a\u00020\u0016H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0014\u001a\u0012\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u0016\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\b\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010 \u001a\u0004\u0018\u00010!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\b\u001a\u0004\b\"\u0010#R\u001d\u0010%\u001a\u0004\u0018\u00010&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\b\u001a\u0004\b'\u0010(R\u001b\u0010*\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\b\u001a\u0004\b,\u0010-¨\u0006="}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/PreMatchLeaguesFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", AppLanguageManagerKt.ARG_APPLICATION_LANGUAGE_DATA, "Lcom/softlabs/core/data/models/ApplicationLanguageData;", "getApplicationLanguageData", "()Lcom/softlabs/core/data/models/ApplicationLanguageData;", "applicationLanguageData$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/FragmentPrematchLeaguesBinding;", GlobalKt.ARG_DATE, "Ljava/util/Date;", "eventsStatus", "", "getEventsStatus", "()Ljava/lang/Integer;", "eventsStatus$delegate", "lastClickTime", "", "leagueList", "Ljava/util/ArrayList;", "Lcom/softlabs/network/model/response/preMatch/League;", "kotlin.jvm.PlatformType", "getLeagueList", "()Ljava/util/ArrayList;", "leagueList$delegate", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "preMatchMode", "Ljava/io/Serializable;", "getPreMatchMode", "()Ljava/io/Serializable;", "preMatchMode$delegate", "subTitle", "", "getSubTitle", "()Ljava/lang/String;", "subTitle$delegate", "viewModel", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/PreMatchLeaguesViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/PreMatchLeaguesViewModel;", "viewModel$delegate", "initializeActionBar", "", GlobalKt.ARG_TITLE, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "openPreMatchDetails", "item", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PreMatchLeaguesFragment extends BaseFragment {
    private FragmentPrematchLeaguesBinding binding;
    private Date date;
    private long lastClickTime;
    private final Lazy navigationUtil$delegate;
    private final Lazy subTitle$delegate;
    private final Lazy viewModel$delegate;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private final Lazy applicationLanguageData$delegate = LazyKt.lazy(new Function0<ApplicationLanguageData>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$applicationLanguageData$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ApplicationLanguageData invoke() {
            Bundle arguments = PreMatchLeaguesFragment.this.getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable(AppLanguageManagerKt.ARG_APPLICATION_LANGUAGE_DATA) : null;
            ApplicationLanguageData applicationLanguageData = serializable instanceof ApplicationLanguageData ? (ApplicationLanguageData) serializable : null;
            return applicationLanguageData == null ? AppLanguageKt.getDefaultAppLanguage() : applicationLanguageData;
        }
    });
    private final Lazy leagueList$delegate = LazyKt.lazy(new Function0<ArrayList<League>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$leagueList$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<League> invoke() {
            Bundle arguments = PreMatchLeaguesFragment.this.getArguments();
            if (arguments != null) {
                return arguments.getParcelableArrayList(GlobalKt.ARG_LEAGUE_ARRAY);
            }
            return null;
        }
    });
    private final Lazy preMatchMode$delegate = LazyKt.lazy(new Function0<Serializable>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$preMatchMode$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Serializable invoke() {
            Bundle arguments = PreMatchLeaguesFragment.this.getArguments();
            if (arguments != null) {
                return arguments.getSerializable(GlobalKt.ARG_PREMATCH_MODE);
            }
            return null;
        }
    });
    private final Lazy eventsStatus$delegate = LazyKt.lazy(new Function0<Integer>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$eventsStatus$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Bundle arguments = PreMatchLeaguesFragment.this.getArguments();
            if (arguments != null) {
                return Integer.valueOf(arguments.getInt(GlobalKt.ARG_DISPLAY_MODE));
            }
            return null;
        }
    });

    public PreMatchLeaguesFragment() {
        final PreMatchLeaguesFragment preMatchLeaguesFragment = this;
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(PreMatchLeaguesFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = preMatchLeaguesFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
        this.subTitle$delegate = LazyKt.lazy(new Function0<String>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$subTitle$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Bundle arguments = PreMatchLeaguesFragment.this.getArguments();
                if (arguments != null) {
                    return arguments.getString(GlobalKt.ARG_SUBTITLE);
                }
                return null;
            }
        });
        final PreMatchLeaguesFragment preMatchLeaguesFragment2 = this;
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PreMatchLeaguesViewModel>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.PreMatchLeaguesViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PreMatchLeaguesViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(PreMatchLeaguesViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
    }

    private final ApplicationLanguageData getApplicationLanguageData() {
        return (ApplicationLanguageData) this.applicationLanguageData$delegate.getValue();
    }

    private final ArrayList<League> getLeagueList() {
        return (ArrayList) this.leagueList$delegate.getValue();
    }

    private final Serializable getPreMatchMode() {
        return (Serializable) this.preMatchMode$delegate.getValue();
    }

    private final Integer getEventsStatus() {
        return (Integer) this.eventsStatus$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    private final String getSubTitle() {
        return (String) this.subTitle$delegate.getValue();
    }

    private final PreMatchLeaguesViewModel getViewModel() {
        return (PreMatchLeaguesViewModel) this.viewModel$delegate.getValue();
    }

    /* compiled from: PreMatchLeaguesFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/PreMatchLeaguesFragment$Companion;", "", "()V", "newInstance", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/PreMatchLeaguesFragment;", "bundle", "Landroid/os/Bundle;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ PreMatchLeaguesFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        public final PreMatchLeaguesFragment newInstance(Bundle bundle) {
            PreMatchLeaguesFragment preMatchLeaguesFragment = new PreMatchLeaguesFragment();
            preMatchLeaguesFragment.setArguments(bundle);
            return preMatchLeaguesFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentPrematchLeaguesBinding inflate = FragmentPrematchLeaguesBinding.inflate(inflater, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt(GlobalKt.ARG_DISPLAY_MODE) : 0;
        Bundle arguments2 = getArguments();
        FragmentPrematchLeaguesBinding fragmentPrematchLeaguesBinding = null;
        if ((arguments2 != null ? arguments2.getSerializable(GlobalKt.ARG_DATE) : null) != null) {
            Bundle arguments3 = getArguments();
            Serializable serializable = arguments3 != null ? arguments3.getSerializable(GlobalKt.ARG_DATE) : null;
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.Date");
            this.date = (Date) serializable;
        }
        Bundle arguments4 = getArguments();
        String str2 = (arguments4 == null || (str2 = arguments4.getString(GlobalKt.ARG_TITLE)) == null) ? "" : "";
        if (this.date != null) {
            DateUtil.Companion companion = DateUtil.Companion;
            Date date = this.date;
            Intrinsics.checkNotNull(date);
            str = companion.dateToSubTitle(date, getApplicationLanguageData());
        } else {
            str = null;
        }
        initializeActionBar(str2, str);
        ArrayList<League> leagueList = getLeagueList();
        if (leagueList != null) {
            FragmentPrematchLeaguesBinding fragmentPrematchLeaguesBinding2 = this.binding;
            if (fragmentPrematchLeaguesBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPrematchLeaguesBinding2 = null;
            }
            fragmentPrematchLeaguesBinding2.leaguesView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
            LeagueAdapter leagueAdapter = new LeagueAdapter(i, true, getPreMatchMode() instanceof PreMatchMode.Live);
            leagueAdapter.setListener(new LeagueAdapter.OnLeagueItemClickListener() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$onCreateView$1$1
                @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.LeagueAdapter.OnLeagueItemClickListener
                public void onItemClick(League item) {
                    long j;
                    Intrinsics.checkNotNullParameter(item, "item");
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    j = PreMatchLeaguesFragment.this.lastClickTime;
                    if (elapsedRealtime - j < 700) {
                        return;
                    }
                    PreMatchLeaguesFragment.this.lastClickTime = SystemClock.elapsedRealtime();
                    PreMatchLeaguesFragment.this.openPreMatchDetails(item);
                }
            });
            leagueAdapter.setData(leagueList);
            FragmentPrematchLeaguesBinding fragmentPrematchLeaguesBinding3 = this.binding;
            if (fragmentPrematchLeaguesBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPrematchLeaguesBinding3 = null;
            }
            fragmentPrematchLeaguesBinding3.leaguesView.setAdapter(leagueAdapter);
        }
        FragmentPrematchLeaguesBinding fragmentPrematchLeaguesBinding4 = this.binding;
        if (fragmentPrematchLeaguesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentPrematchLeaguesBinding = fragmentPrematchLeaguesBinding4;
        }
        LinearLayout root = fragmentPrematchLeaguesBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    private final void initializeActionBar(String str, String str2) {
        FragmentPrematchLeaguesBinding fragmentPrematchLeaguesBinding = this.binding;
        if (fragmentPrematchLeaguesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPrematchLeaguesBinding = null;
        }
        CustomActionBar customActionBar = fragmentPrematchLeaguesBinding.actionBar;
        int statusBarHeight = getStatusBarHeight();
        Intrinsics.checkNotNull(customActionBar);
        customActionBar.init((r17 & 1) != 0 ? false : false, str, (r17 & 4) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$initializeActionBar$1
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
                NavigationUtil navigationUtil;
                navigationUtil = PreMatchLeaguesFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, (r17 & 8) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$initializeActionBar$2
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
                PreMatchLeaguesFragment.this.openCashOut();
            }
        }, (r17 & 16) != 0 ? null : null, (r17 & 32) != 0 ? null : str2, statusBarHeight);
        getViewModel().getUserBalanceLiveData().observe(getViewLifecycleOwner(), new PreMatchLeaguesFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.PreMatchLeaguesFragment$initializeActionBar$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                invoke2(str3);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String str3) {
                FragmentPrematchLeaguesBinding fragmentPrematchLeaguesBinding2;
                fragmentPrematchLeaguesBinding2 = PreMatchLeaguesFragment.this.binding;
                if (fragmentPrematchLeaguesBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPrematchLeaguesBinding2 = null;
                }
                fragmentPrematchLeaguesBinding2.actionBar.updateBalance(str3);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openPreMatchDetails(League league) {
        NavigationUtil navigationUtil = getNavigationUtil();
        Integer eventsStatus = getEventsStatus();
        navigationUtil.navigateToEventsFragment(eventsStatus != null ? eventsStatus.intValue() : EventStatus.LINE_ONLINE.getId(), league.getName(), league.getSportId(), new long[]{league.getId()}, getPreMatchMode(), this.date, getSubTitle());
    }
}
