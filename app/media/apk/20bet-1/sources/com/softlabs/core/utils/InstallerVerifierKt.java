package com.softlabs.core.utils;

import android.content.Context;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: InstallerVerifier.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0006"}, d2 = {"checkInstallationSource", "", "context", "Landroid/content/Context;", "isGooglePlayInstaller", "", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class InstallerVerifierKt {
    public static final boolean isGooglePlayInstaller(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ArrayList(CollectionsKt.listOf((Object[]) new String[]{"com.android.vending", "com.google.android.feedback"})).contains(checkInstallationSource(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.lang.String checkInstallationSource(android.content.Context r4) {
        /*
            android.content.pm.PackageManager r0 = r4.getPackageManager()
            java.lang.String r4 = r4.getPackageName()
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L38
            r2 = 30
            java.lang.String r3 = "Direct Install"
            if (r1 < r2) goto L2f
            android.content.pm.InstallSourceInfo r4 = com.softlabs.secure.utils.Base64Utils$$ExternalSyntheticApiModelOutline0.m(r0, r4)     // Catch: java.lang.Exception -> L38
            java.lang.String r0 = "getInstallSourceInfo(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> L38
            java.lang.String r4 = com.softlabs.secure.utils.Base64Utils$$ExternalSyntheticApiModelOutline0.m(r4)     // Catch: java.lang.Exception -> L38
            r0 = r4
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Exception -> L38
            if (r0 == 0) goto L2b
            int r0 = r0.length()     // Catch: java.lang.Exception -> L38
            if (r0 != 0) goto L29
            goto L2b
        L29:
            r0 = 0
            goto L2c
        L2b:
            r0 = 1
        L2c:
            if (r0 != 0) goto L37
            goto L36
        L2f:
            java.lang.String r4 = r0.getInstallerPackageName(r4)     // Catch: java.lang.Exception -> L38
            if (r4 != 0) goto L36
            goto L37
        L36:
            r3 = r4
        L37:
            return r3
        L38:
            r4 = move-exception
            r4.printStackTrace()
            java.lang.String r4 = "Unknown"
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.core.utils.InstallerVerifierKt.checkInstallationSource(android.content.Context):java.lang.String");
    }
}
