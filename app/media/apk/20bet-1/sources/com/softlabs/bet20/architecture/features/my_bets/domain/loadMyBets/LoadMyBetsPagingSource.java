package com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets;

import androidx.paging.PagingSource;
import androidx.paging.PagingState;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.core.socket.SocketDataStore;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.market.domain.MarketUseCase;
import com.softlabs.bet20.architecture.features.my_bets.data.MyBetsRemoteRepository;
import com.softlabs.bet20.architecture.features.my_bets.domain.map.MyBetUIMapper;
import com.softlabs.bet20.architecture.features.my_bets.domain.model.MyBetViewState;
import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.socket.domain.model.payload.CashOutPayload;
import io.sentry.protocol.Message;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
/* compiled from: MyBetsUseCase.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Bs\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0002\u0010\u001eJ#\u0010$\u001a\u0004\u0018\u00010\u00022\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030&H\u0016¢\u0006\u0002\u0010'J+\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020+H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010,R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010#R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006-"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/domain/loadMyBets/LoadMyBetsPagingSource;", "Landroidx/paging/PagingSource;", "", "Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetViewState;", "repository", "Lcom/softlabs/bet20/architecture/features/my_bets/data/MyBetsRemoteRepository;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "marketUseCase", "Lcom/softlabs/bet20/architecture/features/market/domain/MarketUseCase;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "mapper", "Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/MyBetUIMapper;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "betStatus", "dispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "isForMultiBet", "", "cashOutFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/socket/domain/model/payload/CashOutPayload;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "socketDataStore", "Lcom/softlabs/bet20/architecture/core/socket/SocketDataStore;", "(Lcom/softlabs/bet20/architecture/features/my_bets/data/MyBetsRemoteRepository;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;Lcom/softlabs/bet20/architecture/features/market/domain/MarketUseCase;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/MyBetUIMapper;Lcom/softlabs/preferences/AppPrefs;ILcom/softlabs/core/dispatchers/AppDispatchers;ZLkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;Lcom/softlabs/bet20/architecture/core/socket/SocketDataStore;)V", "getCashOutFlow", "()Lkotlinx/coroutines/flow/Flow;", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "()Z", "getRefreshKey", "state", "Landroidx/paging/PagingState;", "(Landroidx/paging/PagingState;)Ljava/lang/Integer;", "load", "Landroidx/paging/PagingSource$LoadResult;", Message.JsonKeys.PARAMS, "Landroidx/paging/PagingSource$LoadParams;", "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadMyBetsPagingSource extends PagingSource<Integer, MyBetViewState> {
    public static final int $stable = 8;
    private final AppLanguageManager appLanguageManager;
    private final AppPrefs appPrefs;
    private final AppTranslationsManager appTranslationsManager;
    private final int betStatus;
    private final Flow<CashOutPayload> cashOutFlow;
    private final CoroutineScope coroutineScope;
    private final AppDispatchers dispatchers;
    private final boolean isForMultiBet;
    private final MyBetUIMapper mapper;
    private final MarketUseCase marketUseCase;
    private final MyBetsRemoteRepository repository;
    private final ResourceProvider resourceProvider;
    private final SocketDataStore socketDataStore;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.paging.PagingSource
    public Integer getRefreshKey(PagingState<Integer, MyBetViewState> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return null;
    }

    public final boolean isForMultiBet() {
        return this.isForMultiBet;
    }

    public final Flow<CashOutPayload> getCashOutFlow() {
        return this.cashOutFlow;
    }

    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    public LoadMyBetsPagingSource(MyBetsRemoteRepository repository, AppLanguageManager appLanguageManager, AppTranslationsManager appTranslationsManager, MarketUseCase marketUseCase, ResourceProvider resourceProvider, MyBetUIMapper mapper, AppPrefs appPrefs, int i, AppDispatchers dispatchers, boolean z, Flow<CashOutPayload> cashOutFlow, CoroutineScope coroutineScope, SocketDataStore socketDataStore) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        Intrinsics.checkNotNullParameter(marketUseCase, "marketUseCase");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(cashOutFlow, "cashOutFlow");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(socketDataStore, "socketDataStore");
        this.repository = repository;
        this.appLanguageManager = appLanguageManager;
        this.appTranslationsManager = appTranslationsManager;
        this.marketUseCase = marketUseCase;
        this.resourceProvider = resourceProvider;
        this.mapper = mapper;
        this.appPrefs = appPrefs;
        this.betStatus = i;
        this.dispatchers = dispatchers;
        this.isForMultiBet = z;
        this.cashOutFlow = cashOutFlow;
        this.coroutineScope = coroutineScope;
        this.socketDataStore = socketDataStore;
    }

    @Override // androidx.paging.PagingSource
    public Object load(PagingSource.LoadParams<Integer> loadParams, Continuation<? super PagingSource.LoadResult<Integer, MyBetViewState>> continuation) {
        return BuildersKt.withContext(this.dispatchers.getIo(), new LoadMyBetsPagingSource$load$2(loadParams, this, null), continuation);
    }
}
