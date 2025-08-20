package com.appsflyer.internal;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import com.appsflyer.AFLogger;
/* loaded from: classes4.dex */
public final class AFf1iSDK extends AFf1jSDK {
    final ProviderInfo valueOf;
    private final AFc1zSDK values;

    public AFf1iSDK(ProviderInfo providerInfo, Runnable runnable, AFc1zSDK aFc1zSDK) {
        super("af_referrer", providerInfo.authority, runnable);
        this.values = aFc1zSDK;
        this.valueOf = providerInfo;
    }

    @Override // com.appsflyer.internal.AFf1jSDK
    public final void AFKeystoreWrapper(final Context context) {
        this.values.valueOf().execute(new Runnable() { // from class: com.appsflyer.internal.AFf1iSDK.1
            /* JADX WARN: Code restructure failed: missing block: B:13:0x006c, code lost:
                if (android.os.Build.VERSION.SDK_INT < 24) goto L39;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
                if (android.os.Build.VERSION.SDK_INT < 24) goto L39;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
                if (android.os.Build.VERSION.SDK_INT < 24) goto L39;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
                r0.release();
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x0088, code lost:
                r0.release();
             */
            /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00e2  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 292
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1iSDK.AnonymousClass1.run():void");
            }
        });
    }

    public static ContentProviderClient AFKeystoreWrapper(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e) {
            AFLogger.afErrorLog("[Preinstall]: Failed to acquire unstable content providerClient due to SecurityException", e, false);
            return null;
        } catch (Throwable th) {
            AFLogger.afErrorLog("[Preinstall]: Failed to acquire unstable content providerClient due to unexpected throwable", th, false);
            return null;
        }
    }
}
