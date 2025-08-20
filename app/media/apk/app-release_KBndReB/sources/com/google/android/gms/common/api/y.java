package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;
/* loaded from: classes.dex */
public final class y extends BasePendingResult {

    /* renamed from: a  reason: collision with root package name */
    public final Status f4059a;

    public y(Status status) {
        super(null);
        this.f4059a = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final s createFailedResult(Status status) {
        return this.f4059a;
    }
}
