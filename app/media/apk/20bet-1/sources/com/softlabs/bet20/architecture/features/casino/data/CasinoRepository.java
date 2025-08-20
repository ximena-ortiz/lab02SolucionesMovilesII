package com.softlabs.bet20.architecture.features.casino.data;

import androidx.core.app.NotificationCompat;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.api.casino.CasinoApi;
import com.softlabs.network.model.request.casino.CasinoSessionRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.casino.CasinoSessionResponse;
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
/* compiled from: CasinoRepository.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ/\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0016Js\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\"JW\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00132\u0006\u0010%\u001a\u00020\u00132\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00102\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010(Js\u0010)\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010*J+\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00102\u0006\u0010 \u001a\u00020\u00132\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010-R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", NotificationCompat.CATEGORY_SERVICE, "Lcom/softlabs/network/api/casino/CasinoApi;", "getService", "()Lcom/softlabs/network/api/casino/CasinoApi;", "service$delegate", "Lkotlin/Lazy;", "createSession", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/casino/CasinoSessionResponse;", "data", "Lcom/softlabs/network/model/request/casino/CasinoSessionRequest;", "(Lcom/softlabs/network/model/request/casino/CasinoSessionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategories", "", "Lcom/softlabs/network/model/response/casino/CasinoCategory;", "isTop", "", "sortType", "", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGames", "Lcom/softlabs/network/model/response/casino/CasinoGamesResponse;", "perPage", "categoryId", "", "devId", "providerId", GlobalKt.ARG_TITLE, "isMobile", "isLive", "page", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGamesByCategories", "Lcom/softlabs/network/model/response/casino/CasinoGamesByCategoriesResponse;", "perCategory", "categoriesIds", "categoriesDevIds", "(Ljava/lang/Integer;Ljava/lang/Integer;ILjava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGamesPaginated", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProducers", "Lcom/softlabs/network/model/response/casino/CasinoProvider;", "(ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CasinoRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy service$delegate;

    public CasinoRepository() {
        final CasinoRepository casinoRepository = this;
        this.service$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<CasinoApi>() { // from class: com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.network.api.casino.CasinoApi, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final CasinoApi invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(CasinoApi.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final CasinoApi getService() {
        return (CasinoApi) this.service$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getGames(java.lang.Integer r14, java.lang.Long r15, java.lang.String r16, java.lang.Integer r17, java.lang.String r18, java.lang.Integer r19, java.lang.Integer r20, java.lang.Integer r21, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.casino.CasinoGamesResponse> r22) {
        /*
            r13 = this;
            r0 = r22
            boolean r1 = r0 instanceof com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGames$1
            if (r1 == 0) goto L17
            r1 = r0
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGames$1 r1 = (com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGames$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L17
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            r2 = r13
            goto L1d
        L17:
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGames$1 r1 = new com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGames$1
            r2 = r13
            r1.<init>(r13, r0)
        L1d:
            r12 = r1
            java.lang.Object r0 = r12.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r12.label
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            kotlin.ResultKt.throwOnFailure(r0)
            goto L55
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L37:
            kotlin.ResultKt.throwOnFailure(r0)
            com.softlabs.network.api.casino.CasinoApi r3 = r13.getService()
            r12.label = r4
            r4 = r18
            r5 = r17
            r6 = r16
            r7 = r15
            r8 = r14
            r9 = r19
            r10 = r21
            r11 = r20
            java.lang.Object r0 = r3.getGames(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r0 != r1) goto L55
            return r1
        L55:
            com.softlabs.network.model.response.BaseApiResponse r0 = (com.softlabs.network.model.response.BaseApiResponse) r0
            java.lang.Object r0 = r0.getData()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.data.CasinoRepository.getGames(java.lang.Integer, java.lang.Long, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object createSession(CasinoSessionRequest casinoSessionRequest, Continuation<? super BaseApiResponse<CasinoSessionResponse>> continuation) {
        return getService().createGameSession(casinoSessionRequest, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getGamesPaginated(java.lang.Integer r14, java.lang.Long r15, java.lang.String r16, java.lang.Integer r17, java.lang.Integer r18, java.lang.String r19, java.lang.Integer r20, java.lang.Integer r21, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.casino.CasinoGamesResponse> r22) {
        /*
            r13 = this;
            r0 = r22
            boolean r1 = r0 instanceof com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGamesPaginated$1
            if (r1 == 0) goto L17
            r1 = r0
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGamesPaginated$1 r1 = (com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGamesPaginated$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L17
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            r2 = r13
            goto L1d
        L17:
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGamesPaginated$1 r1 = new com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGamesPaginated$1
            r2 = r13
            r1.<init>(r13, r0)
        L1d:
            r12 = r1
            java.lang.Object r0 = r12.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r12.label
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            kotlin.ResultKt.throwOnFailure(r0)
            goto L55
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L37:
            kotlin.ResultKt.throwOnFailure(r0)
            com.softlabs.network.api.casino.CasinoApi r3 = r13.getService()
            r12.label = r4
            r4 = r19
            r5 = r18
            r6 = r16
            r7 = r15
            r8 = r14
            r9 = r20
            r10 = r17
            r11 = r21
            java.lang.Object r0 = r3.getGames(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r0 != r1) goto L55
            return r1
        L55:
            com.softlabs.network.model.response.BaseApiResponse r0 = (com.softlabs.network.model.response.BaseApiResponse) r0
            java.lang.Object r0 = r0.getData()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.data.CasinoRepository.getGamesPaginated(java.lang.Integer, java.lang.Long, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object getCategories$default(CasinoRepository casinoRepository, Integer num, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return casinoRepository.getCategories(num, str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getCategories(java.lang.Integer r9, java.lang.String r10, kotlin.coroutines.Continuation<? super java.util.List<com.softlabs.network.model.response.casino.CasinoCategory>> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getCategories$1
            if (r0 == 0) goto L14
            r0 = r11
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getCategories$1 r0 = (com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getCategories$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getCategories$1 r0 = new com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getCategories$1
            r0.<init>(r8, r11)
        L19:
            r5 = r0
            java.lang.Object r11 = r5.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r11)
            goto L48
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            kotlin.ResultKt.throwOnFailure(r11)
            com.softlabs.network.api.casino.CasinoApi r1 = r8.getService()
            r4 = 0
            r6 = 4
            r7 = 0
            r5.label = r2
            r2 = r9
            r3 = r10
            java.lang.Object r11 = com.softlabs.network.api.casino.CasinoApi.DefaultImpls.getCategories$default(r1, r2, r3, r4, r5, r6, r7)
            if (r11 != r0) goto L48
            return r0
        L48:
            com.softlabs.network.model.response.BaseApiResponse r11 = (com.softlabs.network.model.response.BaseApiResponse) r11
            java.lang.Object r9 = r11.getData()
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L56
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L56:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.data.CasinoRepository.getCategories(java.lang.Integer, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object getProducers$default(CasinoRepository casinoRepository, int i, Integer num, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        return casinoRepository.getProducers(i, num, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getProducers(int r5, java.lang.Integer r6, kotlin.coroutines.Continuation<? super java.util.List<com.softlabs.network.model.response.casino.CasinoProvider>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getProducers$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getProducers$1 r0 = (com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getProducers$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getProducers$1 r0 = new com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getProducers$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L46
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.network.api.casino.CasinoApi r7 = r4.getService()
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            r0.label = r3
            java.lang.Object r7 = r7.getProducers(r5, r6, r0)
            if (r7 != r1) goto L46
            return r1
        L46:
            com.softlabs.network.model.response.BaseApiResponse r7 = (com.softlabs.network.model.response.BaseApiResponse) r7
            java.lang.Object r5 = r7.getData()
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L54
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L54:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.data.CasinoRepository.getProducers(int, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getGamesByCategories(java.lang.Integer r9, java.lang.Integer r10, int r11, java.util.List<java.lang.Long> r12, java.util.List<java.lang.String> r13, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.casino.CasinoGamesByCategoriesResponse> r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGamesByCategories$1
            if (r0 == 0) goto L14
            r0 = r14
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGamesByCategories$1 r0 = (com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGamesByCategories$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGamesByCategories$1 r0 = new com.softlabs.bet20.architecture.features.casino.data.CasinoRepository$getGamesByCategories$1
            r0.<init>(r8, r14)
        L19:
            r7 = r0
            java.lang.Object r14 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4b
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            kotlin.ResultKt.throwOnFailure(r14)
            com.softlabs.network.api.casino.CasinoApi r1 = r8.getService()
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11)
            r7.label = r2
            r2 = r9
            r3 = r10
            r5 = r12
            r6 = r13
            java.lang.Object r14 = r1.getGamesByCategories(r2, r3, r4, r5, r6, r7)
            if (r14 != r0) goto L4b
            return r0
        L4b:
            com.softlabs.network.model.response.BaseApiResponse r14 = (com.softlabs.network.model.response.BaseApiResponse) r14
            java.lang.Object r9 = r14.getData()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.data.CasinoRepository.getGamesByCategories(java.lang.Integer, java.lang.Integer, int, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
