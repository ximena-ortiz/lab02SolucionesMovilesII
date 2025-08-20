package com.appsflyer.internal;

import android.content.Context;
import java.util.Map;
/* loaded from: classes4.dex */
public final class AFf1gSDK extends AFf1nSDK {
    private final AFc1zSDK valueOf;

    public AFf1gSDK(Runnable runnable, AFc1zSDK aFc1zSDK) {
        super("store", "huawei", runnable);
        this.valueOf = aFc1zSDK;
    }

    @Override // com.appsflyer.internal.AFf1jSDK
    public final void AFKeystoreWrapper(Context context) {
        values(this.valueOf.AFKeystoreWrapper(), new AFb1qSDK<Map<String, Object>>(context, this.valueOf, "com.huawei.appmarket.commondata", "FFE391E0EA186D0734ED601E4E70E3224B7309D48E2075BAC46D8C667EAE7212", "3BAF59A2E5331C30675FAB35FF5FFF0D116142D3D4664F1C3CB804068B40614F") { // from class: com.appsflyer.internal.AFf1gSDK.2
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x00f9, code lost:
                if (r2 != null) goto L18;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x010d, code lost:
                if (0 == 0) goto L15;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x010f, code lost:
                r2.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0112, code lost:
                r11.valueOf.AFInAppEventType();
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x011b, code lost:
                return r11.valueOf.AFKeystoreWrapper;
             */
            @Override // com.appsflyer.internal.AFb1qSDK
            /* renamed from: AFInAppEventParameterName */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.util.Map<java.lang.String, java.lang.Object> AFInAppEventType() {
                /*
                    Method dump skipped, instructions count: 290
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1gSDK.AnonymousClass2.AFInAppEventType():java.util.Map");
            }
        });
    }
}
