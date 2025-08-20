package com.appsflyer.internal;

import androidx.compose.material3.TooltipKt;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import java.io.InterruptedIOException;
/* loaded from: classes4.dex */
public final class AFd1aSDK extends AFd1uSDK<AFe1zSDK> {
    private final AFb1cSDK AFLogger;
    private final String AFLogger$LogLevel;
    private final AFc1qSDK AFVersionDeclaration;
    private final AFd1bSDK afDebugLog;
    public AFe1zSDK afErrorLog;
    private final AFb1tSDK afErrorLogForExcManagerOnly;
    public AFf1uSDK afInfoLog;
    public final AFd1cSDK afRDLog;
    private final AFe1xSDK afWarnLog;
    private final AFe1vSDK getLevel;

    @Override // com.appsflyer.internal.AFd1uSDK
    public final boolean AFInAppEventType() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1uSDK
    public final long AFKeystoreWrapper() {
        return TooltipKt.TooltipDuration;
    }

    public AFd1aSDK(AFd1bSDK aFd1bSDK, AFb1cSDK aFb1cSDK, AFe1xSDK aFe1xSDK, AFb1tSDK aFb1tSDK, AFc1qSDK aFc1qSDK, AFe1vSDK aFe1vSDK, String str, AFd1cSDK aFd1cSDK) {
        super(AFd1vSDK.RC_CDN, new AFd1vSDK[0], "UpdateRemoteConfiguration");
        this.afErrorLog = null;
        this.afDebugLog = aFd1bSDK;
        this.AFLogger = aFb1cSDK;
        this.afWarnLog = aFe1xSDK;
        this.afErrorLogForExcManagerOnly = aFb1tSDK;
        this.AFVersionDeclaration = aFc1qSDK;
        this.getLevel = aFe1vSDK;
        this.AFLogger$LogLevel = str;
        this.afRDLog = aFd1cSDK;
    }

    @Override // com.appsflyer.internal.AFd1uSDK
    public final AFd1ySDK values() throws Exception {
        try {
            AFe1zSDK afDebugLog = afDebugLog();
            this.afErrorLog = afDebugLog;
            if (afDebugLog == AFe1zSDK.FAILURE) {
                return AFd1ySDK.FAILURE;
            }
            return AFd1ySDK.SUCCESS;
        } catch (InterruptedIOException | InterruptedException e) {
            AFLogger.afErrorLogForExcManagerOnly("RC update config failed", e);
            this.afErrorLog = AFe1zSDK.FAILURE;
            return AFd1ySDK.TIMEOUT;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.appsflyer.internal.AFe1zSDK afDebugLog() throws java.lang.InterruptedException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1aSDK.afDebugLog():com.appsflyer.internal.AFe1zSDK");
    }

    private void AFInAppEventType(String str, long j, AFf1sSDK aFf1sSDK, String str2, AFc1gSDK<AFf1vSDK> aFc1gSDK) {
        AFInAppEventParameterName(str, j, aFc1gSDK, aFc1gSDK != null ? aFc1gSDK.getBody() : null, aFf1sSDK, str2 != null ? str2 : null, null);
    }

    private void AFInAppEventParameterName(String str, long j, AFc1gSDK<?> aFc1gSDK, AFf1vSDK aFf1vSDK, AFf1sSDK aFf1sSDK, String str2, Throwable th) {
        long j2;
        int i;
        Throwable th2;
        long j3;
        if (aFc1gSDK != null) {
            j2 = aFc1gSDK.AFInAppEventParameterName.AFInAppEventType;
            i = aFc1gSDK.getStatusCode();
        } else {
            j2 = 0;
            i = 0;
        }
        int i2 = i;
        if (th instanceof HttpException) {
            th2 = th.getCause();
            j3 = ((HttpException) th).getMetrics().AFInAppEventType;
        } else {
            th2 = th;
            j3 = j2;
        }
        this.afInfoLog = new AFf1uSDK(aFf1vSDK != null ? aFf1vSDK.values : null, str, j3, System.currentTimeMillis() - j, i2, aFf1sSDK, str2, th2);
    }
}
