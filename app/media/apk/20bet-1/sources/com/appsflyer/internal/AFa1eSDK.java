package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
/* loaded from: classes4.dex */
final class AFa1eSDK extends AFb1qSDK<String> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public AFa1eSDK(Context context, AFc1zSDK aFc1zSDK) {
        super(context, aFc1zSDK, "com.facebook.katana.provider.AttributionIdProvider", "E3F9E1E0CF99D0E56A055BA65E241B3399F7CEA524326B0CDD6EC1327ED0FDC1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFb1qSDK
    /* renamed from: valueOf */
    public String AFInAppEventType() {
        Cursor cursor;
        Throwable th;
        try {
            ContentResolver contentResolver = this.AFInAppEventType.getContentResolver();
            StringBuilder sb = new StringBuilder("content://");
            sb.append(this.AFInAppEventParameterName);
            cursor = contentResolver.query(Uri.parse(sb.toString()), new String[]{"aid"}, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(cursor.getColumnIndexOrThrow("aid"));
                        if (cursor != null) {
                            cursor.close();
                        }
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Throwable th3) {
            cursor = null;
            th = th3;
        }
    }

    public final String AFInAppEventParameterName() {
        this.AFKeystoreWrapper.valueOf().execute(this.values);
        return (String) super.values();
    }

    @Override // com.appsflyer.internal.AFb1qSDK
    public final /* synthetic */ String values() {
        this.AFKeystoreWrapper.valueOf().execute(this.values);
        return (String) super.values();
    }
}
