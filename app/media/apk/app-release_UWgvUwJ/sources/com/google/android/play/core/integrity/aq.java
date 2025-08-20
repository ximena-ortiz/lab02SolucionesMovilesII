package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
/* loaded from: classes.dex */
final class aq extends IntegrityTokenResponse {

    /* renamed from: a  reason: collision with root package name */
    private final String f4263a;

    /* renamed from: b  reason: collision with root package name */
    private final y f4264b;

    public aq(String str, y yVar) {
        this.f4263a = str;
        this.f4264b = yVar;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final Task<Integer> showDialog(Activity activity, int i3) {
        return this.f4264b.a(activity, i3);
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final String token() {
        return this.f4263a;
    }
}
