package com.softlabs.bet20.architecture.core.common.workers;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.softlabs.network.domain.provider.UserTokenManager;
import io.sentry.protocol.Message;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
/* compiled from: RefreshTokenWorker.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0011\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/workers/RefreshTokenWorker;", "Landroidx/work/CoroutineWorker;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", Message.JsonKeys.PARAMS, "Landroidx/work/WorkerParameters;", "userTokenManager", "Lcom/softlabs/network/domain/provider/UserTokenManager;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/softlabs/network/domain/provider/UserTokenManager;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease", "repository", "Lcom/softlabs/bet20/architecture/core/common/workers/WorkerRepository;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RefreshTokenWorker extends CoroutineWorker implements KoinComponent {
    public static final int $stable = 8;
    private final UserTokenManager userTokenManager;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshTokenWorker(Context context, WorkerParameters params, UserTokenManager userTokenManager) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(userTokenManager, "userTokenManager");
        this.userTokenManager = userTokenManager;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(9:5|6|7|(1:(2:10|11)(2:21|22))(5:23|(1:25)|26|(1:28)(1:36)|(2:30|(1:32)(1:33))(2:34|35))|12|(1:14)|(1:16)(1:20)|17|18))|38|6|7|(0)(0)|12|(0)|(0)(0)|17|18) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0098, code lost:
        r9 = androidx.work.ListenableWorker.Result.failure();
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089 A[Catch: IOException -> 0x0098, TryCatch #0 {IOException -> 0x0098, blocks: (B:12:0x002b, B:28:0x007b, B:32:0x0089, B:33:0x0093, B:24:0x006b), top: B:39:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093 A[Catch: IOException -> 0x0098, TRY_LEAVE, TryCatch #0 {IOException -> 0x0098, blocks: (B:12:0x002b, B:28:0x007b, B:32:0x0089, B:33:0x0093, B:24:0x006b), top: B:39:0x0023 }] */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.ListenableWorker.Result> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker$doWork$1
            if (r0 == 0) goto L14
            r0 = r9
            com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker$doWork$1 r0 = (com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker$doWork$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker$doWork$1 r0 = new com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker$doWork$1
            r0.<init>(r8, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker r0 = (com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.io.IOException -> L98
            goto L7b
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.work.Data r9 = r8.getInputData()
            java.lang.String r2 = "token"
            java.lang.String r9 = r9.getString(r2)
            if (r9 != 0) goto L48
            java.lang.String r9 = ""
        L48:
            r2 = r8
            org.koin.core.component.KoinComponent r2 = (org.koin.core.component.KoinComponent) r2
            org.koin.mp.KoinPlatformTools r5 = org.koin.mp.KoinPlatformTools.INSTANCE
            kotlin.LazyThreadSafetyMode r5 = r5.defaultLazyMode()
            com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker$doWork$$inlined$inject$default$1 r6 = new com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker$doWork$$inlined$inject$default$1
            r7 = 0
            r6.<init>()
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r5, r6)
            r5 = r9
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            int r5 = r5.length()
            if (r5 <= 0) goto L68
            r5 = r4
            goto L69
        L68:
            r5 = r3
        L69:
            if (r5 == 0) goto La0
            com.softlabs.bet20.architecture.core.common.workers.WorkerRepository r2 = doWork$lambda$0(r2)     // Catch: java.io.IOException -> L98
            r0.L$0 = r8     // Catch: java.io.IOException -> L98
            r0.label = r4     // Catch: java.io.IOException -> L98
            java.lang.Object r9 = r2.refresh(r9, r0)     // Catch: java.io.IOException -> L98
            if (r9 != r1) goto L7a
            return r1
        L7a:
            r0 = r8
        L7b:
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.io.IOException -> L98
            r1 = r9
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.io.IOException -> L98
            int r1 = r1.length()     // Catch: java.io.IOException -> L98
            if (r1 <= 0) goto L87
            r3 = r4
        L87:
            if (r3 == 0) goto L93
            com.softlabs.network.domain.provider.UserTokenManager r0 = r0.userTokenManager     // Catch: java.io.IOException -> L98
            r0.saveToken(r9)     // Catch: java.io.IOException -> L98
            androidx.work.ListenableWorker$Result r9 = androidx.work.ListenableWorker.Result.success()     // Catch: java.io.IOException -> L98
            goto L9c
        L93:
            androidx.work.ListenableWorker$Result r9 = androidx.work.ListenableWorker.Result.failure()     // Catch: java.io.IOException -> L98
            goto L9c
        L98:
            androidx.work.ListenableWorker$Result r9 = androidx.work.ListenableWorker.Result.failure()
        L9c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            goto La9
        La0:
            androidx.work.ListenableWorker$Result r9 = androidx.work.ListenableWorker.Result.failure()
            java.lang.String r0 = "failure(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
        La9:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final WorkerRepository doWork$lambda$0(Lazy<WorkerRepository> lazy) {
        return lazy.getValue();
    }
}
