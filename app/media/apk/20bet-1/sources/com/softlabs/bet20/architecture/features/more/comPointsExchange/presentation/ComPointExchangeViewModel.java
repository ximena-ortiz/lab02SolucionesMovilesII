package com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangeUseCase;
import com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangedState;
import com.softlabs.network.model.response.exchange.ExchangeDataModel;
import com.softlabs.network.model.response.exchange.ExchangeResponseModel;
import com.softlabs.userinfo.domain.user.domain.UserComPointsData;
import com.softlabs.userinfo.domain.user.domain.userComPointsData.UserComPointsDataManager;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager;
import com.softlabs.userinfo.domain.user.domain.userId.UserIdManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
/* compiled from: ComPointExchangeViewModel.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ6\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'J\u0006\u0010)\u001a\u00020!J1\u0010*\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010+\u001a\u00020,H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0018\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001c\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/presentation/ComPointExchangeViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "exchangeUseCase", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangeUseCase;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "userComPointsDataManager", "Lcom/softlabs/userinfo/domain/user/domain/userComPointsData/UserComPointsDataManager;", "userCurrencyCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;", "userIdManager", "Lcom/softlabs/userinfo/domain/user/domain/userId/UserIdManager;", "(Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangeUseCase;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;Lcom/softlabs/userinfo/domain/user/domain/userComPointsData/UserComPointsDataManager;Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;Lcom/softlabs/userinfo/domain/user/domain/userId/UserIdManager;)V", "currencyLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "getCurrencyLiveData", "()Landroidx/lifecycle/MutableLiveData;", "currencyLiveData$delegate", "Lkotlin/Lazy;", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exchangeLiveData", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState;", "getExchangeLiveData", "exchangeLiveData$delegate", "userComPointsLiveData", "Lcom/softlabs/userinfo/domain/user/domain/UserComPointsData;", "getUserComPointsLiveData", "userComPointsLiveData$delegate", "exchangeData", "", "userId", "", "type", "amount", "", "currency", "exchangedPoints", "", "amountCash", "getUserId", "startExchange", "data", "Lcom/softlabs/network/model/response/exchange/ExchangeResponseModel;", "(JLjava/lang/String;ILcom/softlabs/network/model/response/exchange/ExchangeResponseModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComPointExchangeViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final AppTranslationsManager appTranslationsManager;
    private final Lazy currencyLiveData$delegate;
    private final CoroutineExceptionHandler exceptionHandler;
    private final Lazy exchangeLiveData$delegate;
    private final ExchangeUseCase exchangeUseCase;
    private final UserComPointsDataManager userComPointsDataManager;
    private final Lazy userComPointsLiveData$delegate;
    private final UserCurrencyCodeManager userCurrencyCodeManager;
    private final UserIdManager userIdManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComPointExchangeViewModel(ExchangeUseCase exchangeUseCase, AppTranslationsManager appTranslationsManager, UserComPointsDataManager userComPointsDataManager, UserCurrencyCodeManager userCurrencyCodeManager, UserIdManager userIdManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(exchangeUseCase, "exchangeUseCase");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        Intrinsics.checkNotNullParameter(userComPointsDataManager, "userComPointsDataManager");
        Intrinsics.checkNotNullParameter(userCurrencyCodeManager, "userCurrencyCodeManager");
        Intrinsics.checkNotNullParameter(userIdManager, "userIdManager");
        this.exchangeUseCase = exchangeUseCase;
        this.appTranslationsManager = appTranslationsManager;
        this.userComPointsDataManager = userComPointsDataManager;
        this.userCurrencyCodeManager = userCurrencyCodeManager;
        this.userIdManager = userIdManager;
        this.exchangeLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<ExchangedState>>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<ExchangedState> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.userComPointsLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<UserComPointsData>>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<UserComPointsData> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.currencyLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$special$$inlined$lazyLiveData$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3, null);
        FlowKt.launchIn(FlowKt.onEach(userComPointsDataManager.getUserComPointsDataFlow(), new AnonymousClass2(null)), getCoroutineScope());
        this.exceptionHandler = new ComPointExchangeViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this);
    }

    public final MutableLiveData<ExchangedState> getExchangeLiveData() {
        return (MutableLiveData) this.exchangeLiveData$delegate.getValue();
    }

    public final MutableLiveData<UserComPointsData> getUserComPointsLiveData() {
        return (MutableLiveData) this.userComPointsLiveData$delegate.getValue();
    }

    public final MutableLiveData<String> getCurrencyLiveData() {
        return (MutableLiveData) this.currencyLiveData$delegate.getValue();
    }

    /* compiled from: ComPointExchangeViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$1", f = "ComPointExchangeViewModel.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.MutableLiveData] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableLiveData<String> mutableLiveData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableLiveData<String> currencyLiveData = ComPointExchangeViewModel.this.getCurrencyLiveData();
                this.L$0 = currencyLiveData;
                this.label = 1;
                Object userCurrencyCode = ComPointExchangeViewModel.this.userCurrencyCodeManager.getUserCurrencyCode(this);
                if (userCurrencyCode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData = currencyLiveData;
                obj = userCurrencyCode;
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                mutableLiveData = (MutableLiveData) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mutableLiveData.postValue(obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ComPointExchangeViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserComPointsData;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$2", f = "ComPointExchangeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<UserComPointsData, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UserComPointsData userComPointsData, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(userComPointsData, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ComPointExchangeViewModel.this.getUserComPointsLiveData().postValue((UserComPointsData) this.L$0);
            return Unit.INSTANCE;
        }
    }

    public final void exchangeData(long j, String type, int i, String currency, double d, double d2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(currency, "currency");
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), Dispatchers.getIO().plus(this.exceptionHandler), null, new ComPointExchangeViewModel$exchangeData$1(this, j, type, i, new ExchangeResponseModel(new ExchangeDataModel(d2, currency, d)), null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startExchange(long r9, java.lang.String r11, int r12, com.softlabs.network.model.response.exchange.ExchangeResponseModel r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$startExchange$1
            if (r0 == 0) goto L14
            r0 = r14
            com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$startExchange$1 r0 = (com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$startExchange$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$startExchange$1 r0 = new com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$startExchange$1
            r0.<init>(r8, r14)
        L19:
            r7 = r0
            java.lang.Object r14 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r9 = r7.L$0
            com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel r9 = (com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel) r9
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4c
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            kotlin.ResultKt.throwOnFailure(r14)
            com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangeUseCase r1 = r8.exchangeUseCase
            r7.L$0 = r8
            r7.label = r2
            r2 = r9
            r4 = r13
            r5 = r11
            r6 = r12
            java.lang.Object r14 = r1.exchange(r2, r4, r5, r6, r7)
            if (r14 != r0) goto L4b
            return r0
        L4b:
            r9 = r8
        L4c:
            com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangedState r14 = (com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangedState) r14
            androidx.lifecycle.MutableLiveData r9 = r9.getExchangeLiveData()
            r9.postValue(r14)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel.startExchange(long, java.lang.String, int, com.softlabs.network.model.response.exchange.ExchangeResponseModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long getUserId() {
        return this.userIdManager.getUserId();
    }
}
