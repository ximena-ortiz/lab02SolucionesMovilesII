package com.fredporciuncula.flow.preferences;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
/* compiled from: SharedPreferencesExtensions.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001d\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"keyFlow", "Lkotlinx/coroutines/flow/Flow;", "", "Landroid/content/SharedPreferences;", "getKeyFlow", "(Landroid/content/SharedPreferences;)Lkotlinx/coroutines/flow/Flow;", "flow-preferences_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SharedPreferencesExtensionsKt {
    public static final Flow<String> getKeyFlow(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        return FlowKt.callbackFlow(new SharedPreferencesExtensionsKt$keyFlow$1(sharedPreferences, null));
    }
}
