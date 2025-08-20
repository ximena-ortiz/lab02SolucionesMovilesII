package io.sentry;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.loader.ResourcesLoader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.security.NetworkSecurityPolicy;
import dalvik.system.DelegateLastClassLoader;
import java.util.Locale;
/* compiled from: D8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class SentryInstantDate$$ExternalSyntheticApiModelOutline0 {
    public static /* bridge */ /* synthetic */ ComponentName m(Context context, Intent intent) {
        return context.startForegroundService(intent);
    }

    public static /* synthetic */ ResourcesLoader m() {
        return new ResourcesLoader();
    }

    public static /* synthetic */ DelegateLastClassLoader m(String str, ClassLoader classLoader) {
        return new DelegateLastClassLoader(str, classLoader);
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Locale.Category m7582m() {
        return Locale.Category.DISPLAY;
    }

    public static /* bridge */ /* synthetic */ Locale m(Locale.Category category) {
        return Locale.getDefault(category);
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* synthetic */ void m7584m() {
    }

    public static /* bridge */ /* synthetic */ boolean m(NetworkSecurityPolicy networkSecurityPolicy, String str) {
        return networkSecurityPolicy.isCleartextTrafficPermitted(str);
    }

    /* renamed from: m  reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m7587m(Object obj) {
        return obj instanceof AdaptiveIconDrawable;
    }

    /* renamed from: m$1  reason: collision with other method in class */
    public static /* synthetic */ void m7590m$1() {
    }

    public static /* synthetic */ void m$2() {
    }
}
