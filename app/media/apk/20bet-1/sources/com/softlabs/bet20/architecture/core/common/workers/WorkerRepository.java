package com.softlabs.bet20.architecture.core.common.workers;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: WorkerRepository.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/workers/WorkerRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", "api", "Lcom/softlabs/bet20/architecture/core/common/workers/WorkerService;", "getApi", "()Lcom/softlabs/bet20/architecture/core/common/workers/WorkerService;", "api$delegate", "Lkotlin/Lazy;", "refresh", "", "token", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WorkerRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy api$delegate;

    public WorkerRepository() {
        final WorkerRepository workerRepository = this;
        this.api$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<WorkerService>() { // from class: com.softlabs.bet20.architecture.core.common.workers.WorkerRepository$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.workers.WorkerService] */
            @Override // kotlin.jvm.functions.Function0
            public final WorkerService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(WorkerService.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final WorkerService getApi() {
        return (WorkerService) this.api$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.core.common.workers.WorkerRepository$refresh$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.core.common.workers.WorkerRepository$refresh$1 r0 = (com.softlabs.bet20.architecture.core.common.workers.WorkerRepository$refresh$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.core.common.workers.WorkerRepository$refresh$1 r0 = new com.softlabs.bet20.architecture.core.common.workers.WorkerRepository$refresh$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "Bearer "
            r6.<init>(r2)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.softlabs.bet20.architecture.core.common.workers.WorkerService r6 = r4.getApi()
            r0.label = r3
            java.lang.Object r6 = r6.refresh(r5, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            com.softlabs.bet20.model.BaseResponse r6 = (com.softlabs.bet20.model.BaseResponse) r6
            java.lang.Object r5 = r6.getData()
            com.softlabs.network.model.response.auth.AuthResponse r5 = (com.softlabs.network.model.response.auth.AuthResponse) r5
            if (r5 == 0) goto L60
            java.lang.String r5 = r5.getAtoken()
            if (r5 != 0) goto L62
        L60:
            java.lang.String r5 = ""
        L62:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.common.workers.WorkerRepository.refresh(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
