package com.softlabs.bet20.architecture.features.start.login.domain;

import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.ktx.Firebase;
import com.google.firebase.messaging.ktx.MessagingKt;
import com.softlabs.core.domain.UseCase;
import com.softlabs.network.api.auth.AuthRepository;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LogoutUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0019\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/login/domain/LogoutUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "authRepository", "Lcom/softlabs/network/api/auth/AuthRepository;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "(Lcom/softlabs/network/api/auth/AuthRepository;Lcom/softlabs/preferences/AppPrefs;)V", "execute", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToken", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LogoutUseCase implements UseCase<Unit, Unit> {
    public static final int $stable = 8;
    private final AppPrefs appPrefs;
    private final AuthRepository authRepository;

    public LogoutUseCase(AuthRepository authRepository, AppPrefs appPrefs) {
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        this.authRepository = authRepository;
        this.appPrefs = appPrefs;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f A[RETURN] */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r6 = r7 instanceof com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase$execute$1
            if (r6 == 0) goto L14
            r6 = r7
            com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase$execute$1 r6 = (com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase$execute$1) r6
            int r0 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r7 = r6.label
            int r7 = r7 - r1
            r6.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase$execute$1 r6 = new com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase$execute$1
            r6.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L41
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L70
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            java.lang.Object r1 = r6.L$1
            com.softlabs.network.api.auth.AuthRepository r1 = (com.softlabs.network.api.auth.AuthRepository) r1
            java.lang.Object r3 = r6.L$0
            com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase r3 = (com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase) r3
            kotlin.ResultKt.throwOnFailure(r7)
            goto L54
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.network.api.auth.AuthRepository r1 = r5.authRepository
            r6.L$0 = r5
            r6.L$1 = r1
            r6.label = r3
            java.lang.Object r7 = r5.getToken(r6)
            if (r7 != r0) goto L53
            return r0
        L53:
            r3 = r5
        L54:
            java.lang.String r7 = (java.lang.String) r7
            com.softlabs.preferences.AppPrefs r3 = r3.appPrefs
            com.fredporciuncula.flow.preferences.Preference r3 = r3.getPublicKey()
            java.lang.Object r3 = r3.get()
            java.lang.String r3 = (java.lang.String) r3
            r4 = 0
            r6.L$0 = r4
            r6.L$1 = r4
            r6.label = r2
            java.lang.Object r6 = r1.logOut(r7, r3, r6)
            if (r6 != r0) goto L70
            return r0
        L70:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getToken(Continuation<? super String> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        Task<String> token = MessagingKt.getMessaging(Firebase.INSTANCE).getToken();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase$getToken$2$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                Continuation<String> continuation2 = safeContinuation2;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.m7703constructorimpl(str));
            }
        };
        token.addOnSuccessListener(new OnSuccessListener(function1) { // from class: com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase$sam$com_google_android_gms_tasks_OnSuccessListener$0
            private final /* synthetic */ Function1 function;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.function = function1;
            }

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final /* synthetic */ void onSuccess(Object obj) {
                this.function.invoke(obj);
            }
        }).addOnCanceledListener(new OnCanceledListener() { // from class: com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase$getToken$2$2
            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                Continuation<String> continuation2 = safeContinuation2;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.m7703constructorimpl(null));
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.softlabs.bet20.architecture.features.start.login.domain.LogoutUseCase$getToken$2$3
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Continuation<String> continuation2 = safeContinuation2;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.m7703constructorimpl(null));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
