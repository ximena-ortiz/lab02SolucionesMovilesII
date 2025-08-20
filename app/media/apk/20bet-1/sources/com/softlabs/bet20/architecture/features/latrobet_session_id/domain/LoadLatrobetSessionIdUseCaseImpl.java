package com.softlabs.bet20.architecture.features.latrobet_session_id.domain;

import com.softlabs.bet20.architecture.features.latrobet_session_id.data.LoadLatrobetSessionIdRepository;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.userinfo.domain.user.domain.userId.UserIdManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadLatrobetSessionIdUseCase.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/latrobet_session_id/domain/LoadLatrobetSessionIdUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/latrobet_session_id/domain/LoadLatrobetSessionIdUseCase;", "repository", "Lcom/softlabs/bet20/architecture/features/latrobet_session_id/data/LoadLatrobetSessionIdRepository;", "userIdManager", "Lcom/softlabs/userinfo/domain/user/domain/userId/UserIdManager;", "(Lcom/softlabs/bet20/architecture/features/latrobet_session_id/data/LoadLatrobetSessionIdRepository;Lcom/softlabs/userinfo/domain/user/domain/userId/UserIdManager;)V", "execute", "Lcom/softlabs/core/domain/OperationStatus;", "", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoadLatrobetSessionIdUseCaseImpl implements LoadLatrobetSessionIdUseCase {
    public static final int $stable = 8;
    private final LoadLatrobetSessionIdRepository repository;
    private final UserIdManager userIdManager;

    public LoadLatrobetSessionIdUseCaseImpl(LoadLatrobetSessionIdRepository repository, UserIdManager userIdManager) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(userIdManager, "userIdManager");
        this.repository = repository;
        this.userIdManager = userIdManager;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Unit unit, Continuation<? super OperationStatus<? extends String>> continuation) {
        return execute2(unit, (Continuation<? super OperationStatus<String>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(kotlin.Unit r6, kotlin.coroutines.Continuation<? super com.softlabs.core.domain.OperationStatus<java.lang.String>> r7) {
        /*
            r5 = this;
            boolean r6 = r7 instanceof com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LoadLatrobetSessionIdUseCaseImpl$execute$1
            if (r6 == 0) goto L14
            r6 = r7
            com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LoadLatrobetSessionIdUseCaseImpl$execute$1 r6 = (com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LoadLatrobetSessionIdUseCaseImpl$execute$1) r6
            int r0 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r7 = r6.label
            int r7 = r7 - r1
            r6.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LoadLatrobetSessionIdUseCaseImpl$execute$1 r6 = new com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LoadLatrobetSessionIdUseCaseImpl$execute$1
            r6.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4a
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.features.latrobet_session_id.data.LoadLatrobetSessionIdRepository r7 = r5.repository
            com.softlabs.userinfo.domain.user.domain.userId.UserIdManager r1 = r5.userIdManager
            long r3 = r1.getUserId()
            java.lang.String r1 = java.lang.String.valueOf(r3)
            r6.label = r2
            java.lang.Object r7 = r7.loadLatrobetSessionId(r1, r6)
            if (r7 != r0) goto L4a
            return r0
        L4a:
            retrofit2.Response r7 = (retrofit2.Response) r7
            boolean r6 = r7.isSuccessful()
            if (r6 == 0) goto L6c
            com.softlabs.core.domain.OperationStatus$Success r6 = new com.softlabs.core.domain.OperationStatus$Success
            java.lang.Object r7 = r7.body()
            com.softlabs.network.model.response.latrobet_session_id.SessionIdResponse r7 = (com.softlabs.network.model.response.latrobet_session_id.SessionIdResponse) r7
            if (r7 == 0) goto L61
            java.lang.String r7 = r7.getSessionId()
            goto L62
        L61:
            r7 = 0
        L62:
            if (r7 != 0) goto L66
            java.lang.String r7 = ""
        L66:
            r6.<init>(r7)
            com.softlabs.core.domain.OperationStatus r6 = (com.softlabs.core.domain.OperationStatus) r6
            goto L7c
        L6c:
            com.softlabs.core.domain.OperationStatus$Error r6 = new com.softlabs.core.domain.OperationStatus$Error
            java.lang.String r7 = r7.message()
            java.lang.String r0 = "message(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            r6.<init>(r7)
            com.softlabs.core.domain.OperationStatus r6 = (com.softlabs.core.domain.OperationStatus) r6
        L7c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LoadLatrobetSessionIdUseCaseImpl.execute2(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
