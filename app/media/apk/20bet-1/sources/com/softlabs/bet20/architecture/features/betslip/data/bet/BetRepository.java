package com.softlabs.bet20.architecture.features.betslip.data.bet;

import androidx.core.app.NotificationCompat;
import com.softlabs.bet20.architecture.core.network.RetrofitProvider;
import com.softlabs.network.api.coupon.BetService;
import com.softlabs.network.model.response.ItemListResponse;
import com.softlabs.network.model.response.coupon.CouponStatusData;
import com.softlabs.network.model.response.coupon.FreeBetDataModel;
import com.softlabs.network.model.response.risk_free_bet.RiskFreeBetItem;
import com.softlabs.network.model.response.sport_menu.Sports;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: BetRepository.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000e0\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ!\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020!H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\"J!\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\u0006\u0010$\u001a\u00020%H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/data/bet/BetRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", "retrofitProvider", "Lcom/softlabs/bet20/architecture/core/network/RetrofitProvider;", "getRetrofitProvider", "()Lcom/softlabs/bet20/architecture/core/network/RetrofitProvider;", "retrofitProvider$delegate", "Lkotlin/Lazy;", NotificationCompat.CATEGORY_SERVICE, "Lcom/softlabs/network/api/coupon/BetService;", "kotlin.jvm.PlatformType", "getActiveFreeBets", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/ItemListResponse;", "Lcom/softlabs/network/model/response/coupon/FreeBetDataModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveRiskFreeBets", "Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetItem;", "getCouponStatus", "Lcom/softlabs/network/model/response/coupon/CouponStatusData;", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSports", "Lcom/softlabs/network/model/response/sport_menu/Sports;", "lang", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeBetMulti", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/bet/MakeBetResponseDataModel;", "bets", "Lcom/softlabs/network/model/request/bet/MakeMultiBetRequestDataModel;", "(Lcom/softlabs/network/model/request/bet/MakeMultiBetRequestDataModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeBetSingle", "bet", "Lcom/softlabs/network/model/request/bet/MakeBetRequestDataModel;", "(Lcom/softlabs/network/model/request/bet/MakeBetRequestDataModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BetRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy retrofitProvider$delegate;
    private final BetService service = (BetService) getRetrofitProvider().getRetrofitSecure().create(BetService.class);

    public BetRepository() {
        final BetRepository betRepository = this;
        this.retrofitProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<RetrofitProvider>() { // from class: com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.core.network.RetrofitProvider, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final RetrofitProvider invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(RetrofitProvider.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final RetrofitProvider getRetrofitProvider() {
        return (RetrofitProvider) this.retrofitProvider$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object makeBetSingle(com.softlabs.network.model.request.bet.MakeBetRequestDataModel r6, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.BaseApiResponse<com.softlabs.network.model.response.bet.MakeBetResponseDataModel>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$makeBetSingle$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$makeBetSingle$1 r0 = (com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$makeBetSingle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$makeBetSingle$1 r0 = new com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$makeBetSingle$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2b
            goto L43
        L2b:
            r6 = move-exception
            goto L4d
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.network.api.coupon.BetService r7 = r5.service     // Catch: java.lang.Exception -> L2b
            r0.label = r4     // Catch: java.lang.Exception -> L2b
            java.lang.Object r7 = r7.makeBetSingle(r6, r0)     // Catch: java.lang.Exception -> L2b
            if (r7 != r1) goto L43
            return r1
        L43:
            com.softlabs.network.model.response.BaseApiResponse r7 = (com.softlabs.network.model.response.BaseApiResponse) r7     // Catch: java.lang.Exception -> L2b
            java.lang.Object r6 = r7.getData()     // Catch: java.lang.Exception -> L2b
            if (r6 == 0) goto L54
            r3 = r7
            goto L54
        L4d:
            timber.log.Timber$Forest r7 = timber.log.Timber.Forest
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            r7.e(r6)
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository.makeBetSingle(com.softlabs.network.model.request.bet.MakeBetRequestDataModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object makeBetMulti(com.softlabs.network.model.request.bet.MakeMultiBetRequestDataModel r6, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.BaseApiResponse<com.softlabs.network.model.response.bet.MakeBetResponseDataModel>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$makeBetMulti$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$makeBetMulti$1 r0 = (com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$makeBetMulti$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$makeBetMulti$1 r0 = new com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$makeBetMulti$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2b
            goto L43
        L2b:
            r6 = move-exception
            goto L4d
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.network.api.coupon.BetService r7 = r5.service     // Catch: java.lang.Exception -> L2b
            r0.label = r4     // Catch: java.lang.Exception -> L2b
            java.lang.Object r7 = r7.makeBetMulti(r6, r0)     // Catch: java.lang.Exception -> L2b
            if (r7 != r1) goto L43
            return r1
        L43:
            com.softlabs.network.model.response.BaseApiResponse r7 = (com.softlabs.network.model.response.BaseApiResponse) r7     // Catch: java.lang.Exception -> L2b
            java.lang.Object r6 = r7.getData()     // Catch: java.lang.Exception -> L2b
            if (r6 == 0) goto L4c
            r3 = r7
        L4c:
            return r3
        L4d:
            timber.log.Timber$Forest r7 = timber.log.Timber.Forest
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            r7.e(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository.makeBetMulti(com.softlabs.network.model.request.bet.MakeMultiBetRequestDataModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getActiveFreeBets(Continuation<? super ApiResult<ItemListResponse<FreeBetDataModel>>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new BetRepository$getActiveFreeBets$2(this, null), continuation, 3, null);
    }

    public final Object getActiveRiskFreeBets(Continuation<? super ApiResult<ItemListResponse<RiskFreeBetItem>>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new BetRepository$getActiveRiskFreeBets$2(this, null), continuation, 3, null);
    }

    public final Object getCouponStatus(long j, Continuation<? super ApiResult<CouponStatusData>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new BetRepository$getCouponStatus$2(this, j, null), continuation, 3, null);
    }

    public final Object getSports(String str, Continuation<? super ApiResult<Sports>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new BetRepository$getSports$2(this, str, null), continuation, 3, null);
    }
}
