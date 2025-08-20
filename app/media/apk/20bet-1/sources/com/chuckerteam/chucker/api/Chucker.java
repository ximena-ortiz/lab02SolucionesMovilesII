package com.chuckerteam.chucker.api;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Chucker.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0003\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/chuckerteam/chucker/api/Chucker;", "", "()V", "isOp", "", "isOp$annotations", "()Z", "dismissNotifications", "", "context", "Landroid/content/Context;", "getLaunchIntent", "Landroid/content/Intent;", "com.github.ChuckerTeam.Chucker.library-no-op"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Chucker {
    public static final Chucker INSTANCE = new Chucker();
    private static final boolean isOp = false;

    @JvmStatic
    public static final void dismissNotifications(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void isOp$annotations() {
    }

    private Chucker() {
    }

    public final boolean isOp() {
        return isOp;
    }

    @JvmStatic
    public static final Intent getLaunchIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent();
    }
}
