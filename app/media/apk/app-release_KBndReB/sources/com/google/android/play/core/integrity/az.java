package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.StandardIntegrityManager;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class az implements StandardIntegrityManager {

    /* renamed from: a  reason: collision with root package name */
    private final bn f4278a;

    /* renamed from: b  reason: collision with root package name */
    private final bt f4279b;

    public az(bn bnVar, bt btVar) {
        this.f4278a = bnVar;
        this.f4279b = btVar;
    }

    public final /* synthetic */ Task a(StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest, Long l3) {
        final long b3 = prepareIntegrityTokenRequest.b();
        final long longValue = l3.longValue();
        prepareIntegrityTokenRequest.a();
        final bt btVar = this.f4279b;
        return Tasks.forResult(new StandardIntegrityManager.StandardIntegrityTokenProvider(b3, longValue, 0) { // from class: com.google.android.play.core.integrity.bs

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ long f4318b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ long f4319c;

            @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenProvider
            public final Task request(StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest) {
                return bt.this.a(this.f4318b, this.f4319c, 0, standardIntegrityTokenRequest);
            }
        });
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager
    public final Task<StandardIntegrityManager.StandardIntegrityTokenProvider> prepareIntegrityToken(final StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest) {
        long b3 = prepareIntegrityTokenRequest.b();
        prepareIntegrityTokenRequest.a();
        return this.f4278a.e(b3, 0).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.play.core.integrity.ay
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return az.this.a(prepareIntegrityTokenRequest, (Long) obj);
            }
        });
    }
}
