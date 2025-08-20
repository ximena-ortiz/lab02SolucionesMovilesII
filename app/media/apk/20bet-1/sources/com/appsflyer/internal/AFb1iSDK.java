package com.appsflyer.internal;

import android.app.Activity;
import android.content.Context;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\bf\u0018\u0000 \u00012\u00020\u000f:\u0002\u0001\u000eJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lcom/appsflyer/internal/AFb1iSDK;", "AFa1zSDK", "", "AFKeystoreWrapper", "()Z", "Landroid/content/Context;", "p0", "Lcom/appsflyer/internal/AFb1iSDK$AFa1wSDK;", "p1", "", "AFInAppEventParameterName", "(Landroid/content/Context;Lcom/appsflyer/internal/AFb1iSDK$AFa1wSDK;)V", "valueOf", "(Landroid/content/Context;)V", "AFa1wSDK", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface AFb1iSDK {
    public static final AFa1zSDK AFa1zSDK = AFa1zSDK.values;

    /* loaded from: classes4.dex */
    public interface AFa1wSDK {
        void AFKeystoreWrapper(Context context);

        void values(Activity activity);
    }

    void AFInAppEventParameterName(Context context, AFa1wSDK aFa1wSDK);

    boolean AFKeystoreWrapper();

    void valueOf(Context context);

    /* loaded from: classes4.dex */
    public static final class AFa1zSDK {
        static final /* synthetic */ AFa1zSDK values = new AFa1zSDK();
        private static long AFKeystoreWrapper = 500;

        private AFa1zSDK() {
        }

        public static long valueOf() {
            return AFKeystoreWrapper;
        }
    }
}
