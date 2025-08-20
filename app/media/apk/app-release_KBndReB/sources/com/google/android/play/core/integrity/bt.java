package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.StandardIntegrityManager;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class bt {

    /* renamed from: a  reason: collision with root package name */
    private final bn f4320a;

    public bt(bn bnVar) {
        this.f4320a = bnVar;
    }

    public final /* synthetic */ Task a(long j3, long j4, int i3, StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest) {
        return this.f4320a.d(standardIntegrityTokenRequest.a(), j3, j4, 0);
    }
}
