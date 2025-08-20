package com.softlabs.bet20.architecture.features.transactionHistory.presentation;

import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryPresentationModel;
import com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase;
import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel;
import com.softlabs.userinfo.domain.user.domain.UserDisableStatusCode;
import com.softlabs.userinfo.domain.user.domain.disableStatusCode.UserDisableStatusCodeManager;
import com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManager;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
/* compiled from: TransactionHistoryViewModel.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u00100\u001a\u000201H\u0002J\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u000fJ\u0012\u00105\u001a\u0002012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u000fJ\u0013\u00107\u001a\u0004\u0018\u000108H\u0082@ø\u0001\u0000¢\u0006\u0002\u00109J\u0012\u0010:\u001a\u00020\u001e2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010;\u001a\u000203J\u0012\u0010<\u001a\u0002032\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010=\u001a\u000203J\u0010\u0010>\u001a\u0002032\b\u0010)\u001a\u0004\u0018\u00010\u000fR!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0017\u0010\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0011R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R'\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0013\u001a\u0004\b'\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010)\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b/\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006?"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionHistoryViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "transactionHistoryUseCase", "Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryUseCase;", "userDisableStatusCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;", "userBalanceAmountManager", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "dispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "(Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryUseCase;Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;Lcom/softlabs/core/dispatchers/AppDispatchers;)V", "_errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "get_errorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "_errorLiveData$delegate", "Lkotlin/Lazy;", "_userBalanceLiveData", "disableStatusCodeLiveData", "", "getDisableStatusCodeLiveData", "disableStatusCodeLiveData$delegate", "errorLiveData", "getErrorLiveData", "lastPullTime", "", "loadJob", "Lkotlinx/coroutines/Job;", "page", "getPage", "()I", "setPage", "(I)V", "transactionHistoryLiveData", "", "Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryPresentationModel;", "getTransactionHistoryLiveData", "transactionHistoryLiveData$delegate", "type", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "userBalanceLiveData", "getUserBalanceLiveData", "allowLoad", "", "cancelTransaction", "", "id", "loadFirstPage", "canceledTransactionId", "loadHistory", "Lcom/softlabs/network/model/response/transactionHistory/TransactionHistoryDataModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadHistoryJob", "loadNextPage", "loadTransactionHistory", "observeBalance", "onTabSelected", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionHistoryViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final Lazy _errorLiveData$delegate;
    private final MutableLiveData<String> _userBalanceLiveData;
    private final Lazy disableStatusCodeLiveData$delegate;
    private final AppDispatchers dispatchers;
    private long lastPullTime;
    private Job loadJob;
    private int page;
    private final Lazy transactionHistoryLiveData$delegate;
    private final TransactionHistoryUseCase transactionHistoryUseCase;
    private String type;
    private final UserAlreadyLoggedInManager userAlreadyLoggedInManager;
    private final UserBalanceAmountManager userBalanceAmountManager;
    private final UserDisableStatusCodeManager userDisableStatusCodeManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionHistoryViewModel(TransactionHistoryUseCase transactionHistoryUseCase, UserDisableStatusCodeManager userDisableStatusCodeManager, UserBalanceAmountManager userBalanceAmountManager, UserAlreadyLoggedInManager userAlreadyLoggedInManager, AppDispatchers dispatchers) {
        super(dispatchers);
        Intrinsics.checkNotNullParameter(transactionHistoryUseCase, "transactionHistoryUseCase");
        Intrinsics.checkNotNullParameter(userDisableStatusCodeManager, "userDisableStatusCodeManager");
        Intrinsics.checkNotNullParameter(userBalanceAmountManager, "userBalanceAmountManager");
        Intrinsics.checkNotNullParameter(userAlreadyLoggedInManager, "userAlreadyLoggedInManager");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.transactionHistoryUseCase = transactionHistoryUseCase;
        this.userDisableStatusCodeManager = userDisableStatusCodeManager;
        this.userBalanceAmountManager = userBalanceAmountManager;
        this.userAlreadyLoggedInManager = userAlreadyLoggedInManager;
        this.dispatchers = dispatchers;
        this.page = 1;
        this.transactionHistoryLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<List<? extends TransactionHistoryPresentationModel>>>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<List<? extends TransactionHistoryPresentationModel>> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.disableStatusCodeLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<Integer>>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Integer> invoke() {
                return new MutableLiveData<>();
            }
        });
        this._errorLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$special$$inlined$lazyLiveData$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this._userBalanceLiveData = new MutableLiveData<>();
        FlowKt.launchIn(FlowKt.onEach(userDisableStatusCodeManager.getDisableStatusCodeFlow(), new AnonymousClass1(null)), getCoroutineScope());
    }

    public final int getPage() {
        return this.page;
    }

    public final void setPage(int i) {
        this.page = i;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final MutableLiveData<List<TransactionHistoryPresentationModel>> getTransactionHistoryLiveData() {
        return (MutableLiveData) this.transactionHistoryLiveData$delegate.getValue();
    }

    public final MutableLiveData<Integer> getDisableStatusCodeLiveData() {
        return (MutableLiveData) this.disableStatusCodeLiveData$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<String> get_errorLiveData() {
        return (MutableLiveData) this._errorLiveData$delegate.getValue();
    }

    public final MutableLiveData<String> getErrorLiveData() {
        return get_errorLiveData();
    }

    public final MutableLiveData<String> getUserBalanceLiveData() {
        return this._userBalanceLiveData;
    }

    /* compiled from: TransactionHistoryViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserDisableStatusCode;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$1", f = "TransactionHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<UserDisableStatusCode, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UserDisableStatusCode userDisableStatusCode, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(userDisableStatusCode, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TransactionHistoryViewModel.this.getDisableStatusCodeLiveData().postValue(Boxing.boxInt(((UserDisableStatusCode) this.L$0).getDisableStatusCode()));
            return Unit.INSTANCE;
        }
    }

    public final void observeBalance() {
        FlowKt.launchIn(FlowKt.onEach(this.userBalanceAmountManager.getBalanceFlow(), new TransactionHistoryViewModel$observeBalance$1(this, null)), getCoroutineScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadHistory(Continuation<? super TransactionHistoryDataModel> continuation) {
        String str = this.type;
        if (Intrinsics.areEqual(str, "1")) {
            return this.transactionHistoryUseCase.getTransactionHistory(this.page, CollectionsKt.listOf((Object[]) new String[]{"1", "5"}), continuation);
        }
        if (Intrinsics.areEqual(str, "2")) {
            return this.transactionHistoryUseCase.getTransactionHistory(this.page, CollectionsKt.listOf((Object[]) new String[]{"2", "6"}), continuation);
        }
        return this.transactionHistoryUseCase.getTransactionHistory(this.page, CollectionsKt.listOf(this.type), continuation);
    }

    public static /* synthetic */ Job loadHistoryJob$default(TransactionHistoryViewModel transactionHistoryViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return transactionHistoryViewModel.loadHistoryJob(str);
    }

    public final Job loadHistoryJob(String str) {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatchers.getIo(), null, new TransactionHistoryViewModel$loadHistoryJob$1(this, str, null), 2, null);
        return launch$default;
    }

    public static /* synthetic */ void loadTransactionHistory$default(TransactionHistoryViewModel transactionHistoryViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        transactionHistoryViewModel.loadTransactionHistory(str);
    }

    public final void loadTransactionHistory(String str) {
        Job job = this.loadJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.loadJob = loadHistoryJob(str);
    }

    public final void cancelTransaction(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new TransactionHistoryViewModel$cancelTransaction$1(this, id, null), 3, null);
    }

    public final void onTabSelected(String str) {
        this.page = 1;
        if (Intrinsics.areEqual(str, "0")) {
            str = null;
        }
        this.type = str;
        loadTransactionHistory$default(this, null, 1, null);
    }

    public final void loadNextPage() {
        if (allowLoad()) {
            int i = this.page;
            List<TransactionHistoryPresentationModel> value = getTransactionHistoryLiveData().getValue();
            if (i < (value != null ? value.size() : 0)) {
                this.page++;
                loadTransactionHistory$default(this, null, 1, null);
            }
        }
    }

    public static /* synthetic */ boolean loadFirstPage$default(TransactionHistoryViewModel transactionHistoryViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return transactionHistoryViewModel.loadFirstPage(str);
    }

    public final boolean loadFirstPage(String str) {
        if (allowLoad()) {
            this.page = 1;
            loadTransactionHistory(str);
            return true;
        }
        return false;
    }

    private final boolean allowLoad() {
        if (SystemClock.elapsedRealtime() - this.lastPullTime >= 1000) {
            this.lastPullTime = SystemClock.elapsedRealtime();
            return true;
        }
        return false;
    }
}
