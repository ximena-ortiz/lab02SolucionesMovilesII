package com.softlabs.bet20.architecture.core.sse.data;

import androidx.core.app.NotificationCompat;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.network.RetrofitProvider;
import com.softlabs.bet20.architecture.core.sse.domain.ApiStatus;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: WebSocketRepository.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/core/sse/data/WebSocketRepository;", "Lorg/koin/core/component/KoinComponent;", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "(Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;)V", "retrofitProvider", "Lcom/softlabs/bet20/architecture/core/network/RetrofitProvider;", "getRetrofitProvider", "()Lcom/softlabs/bet20/architecture/core/network/RetrofitProvider;", "retrofitProvider$delegate", "Lkotlin/Lazy;", NotificationCompat.CATEGORY_SERVICE, "Lcom/softlabs/bet20/architecture/core/sse/data/WebSocketService;", "kotlin.jvm.PlatformType", "getApiStatus", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/bet20/architecture/core/sse/domain/ApiStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToken", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WebSocketRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy retrofitProvider$delegate;
    private final WebSocketService service;
    private final UserAlreadyLoggedInManager userAlreadyLoggedInManager;

    public WebSocketRepository(UserAlreadyLoggedInManager userAlreadyLoggedInManager) {
        Intrinsics.checkNotNullParameter(userAlreadyLoggedInManager, "userAlreadyLoggedInManager");
        this.userAlreadyLoggedInManager = userAlreadyLoggedInManager;
        final WebSocketRepository webSocketRepository = this;
        this.retrofitProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<RetrofitProvider>() { // from class: com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository$special$$inlined$inject$default$1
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
        this.service = (WebSocketService) getRetrofitProvider().getRetrofitSecure().create(WebSocketService.class);
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final RetrofitProvider getRetrofitProvider() {
        return (RetrofitProvider) this.retrofitProvider$delegate.getValue();
    }

    public final Object getApiStatus(Continuation<? super ApiResult<ApiStatus>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new WebSocketRepository$getApiStatus$2(this, null), continuation, 3, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(10:5|6|7|(1:(1:10)(2:29|30))(3:31|(2:33|(1:35))|28)|11|(3:13|(1:15)(1:23)|(2:17|(2:19|20)(1:22)))|24|25|(1:27)|28))|38|6|7|(0)(0)|11|(0)|24|25|(0)|28) */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
        r0 = kotlin.Result.Companion;
        r6 = kotlin.Result.m7703constructorimpl(kotlin.ResultKt.createFailure(r6));
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:11:0x0027, B:22:0x0050, B:24:0x0060, B:26:0x0068, B:29:0x0070, B:31:0x0078, B:33:0x007d, B:19:0x0040), top: B:40:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getToken(kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository$getToken$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository$getToken$1 r0 = (com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository$getToken$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository$getToken$1 r0 = new com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository$getToken$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2b
            goto L50
        L2b:
            r6 = move-exception
            goto L84
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager r6 = r5.userAlreadyLoggedInManager
            boolean r6 = r6.isAuth()
            if (r6 == 0) goto L99
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L2b
            r6 = r5
            com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository r6 = (com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository) r6     // Catch: java.lang.Throwable -> L2b
            com.softlabs.bet20.architecture.core.sse.data.WebSocketService r6 = r5.service     // Catch: java.lang.Throwable -> L2b
            r0.label = r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r6 = r6.getWebSocketsToken(r0)     // Catch: java.lang.Throwable -> L2b
            if (r6 != r1) goto L50
            return r1
        L50:
            retrofit2.Response r6 = (retrofit2.Response) r6     // Catch: java.lang.Throwable -> L2b
            com.softlabs.bet20.architecture.core.common.logging.WebSocketLog$Companion r0 = com.softlabs.bet20.architecture.core.common.logging.WebSocketLog.Companion     // Catch: java.lang.Throwable -> L2b
            java.lang.String r1 = "get token"
            r2 = 2
            com.softlabs.bet20.architecture.core.common.logging.WebSocketLog.Companion.i$default(r0, r1, r4, r2, r4)     // Catch: java.lang.Throwable -> L2b
            boolean r0 = r6.isSuccessful()     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r6.body()     // Catch: java.lang.Throwable -> L2b
            com.softlabs.bet20.architecture.core.sse.data.TokenData r0 = (com.softlabs.bet20.architecture.core.sse.data.TokenData) r0     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.getToken()     // Catch: java.lang.Throwable -> L2b
            goto L6e
        L6d:
            r0 = r4
        L6e:
            if (r0 == 0) goto L7d
            java.lang.Object r6 = r6.body()     // Catch: java.lang.Throwable -> L2b
            com.softlabs.bet20.architecture.core.sse.data.TokenData r6 = (com.softlabs.bet20.architecture.core.sse.data.TokenData) r6     // Catch: java.lang.Throwable -> L2b
            if (r6 == 0) goto L7c
            java.lang.String r4 = r6.getToken()     // Catch: java.lang.Throwable -> L2b
        L7c:
            return r4
        L7d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r6 = kotlin.Result.m7703constructorimpl(r6)     // Catch: java.lang.Throwable -> L2b
            goto L8e
        L84:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m7703constructorimpl(r6)
        L8e:
            java.lang.Throwable r6 = kotlin.Result.m7706exceptionOrNullimpl(r6)
            if (r6 == 0) goto L99
            timber.log.Timber$Forest r0 = timber.log.Timber.Forest
            r0.e(r6)
        L99:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository.getToken(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
