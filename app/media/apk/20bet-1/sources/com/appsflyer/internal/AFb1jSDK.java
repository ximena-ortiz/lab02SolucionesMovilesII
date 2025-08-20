package com.appsflyer.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
/* loaded from: classes4.dex */
public interface AFb1jSDK {
    AFa1xSDK AFInAppEventParameterName(Context context);

    /* loaded from: classes4.dex */
    public static final class AFa1xSDK {
        public final String AFInAppEventType;
        public final float AFKeystoreWrapper;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AFa1xSDK) {
                AFa1xSDK aFa1xSDK = (AFa1xSDK) obj;
                return Intrinsics.areEqual((Object) Float.valueOf(this.AFKeystoreWrapper), (Object) Float.valueOf(aFa1xSDK.AFKeystoreWrapper)) && Intrinsics.areEqual(this.AFInAppEventType, aFa1xSDK.AFInAppEventType);
            }
            return false;
        }

        public final int hashCode() {
            int floatToIntBits = Float.floatToIntBits(this.AFKeystoreWrapper) * 31;
            String str = this.AFInAppEventType;
            return floatToIntBits + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BatteryData(level=");
            sb.append(this.AFKeystoreWrapper);
            sb.append(", charging=");
            sb.append(this.AFInAppEventType);
            sb.append(')');
            return sb.toString();
        }

        public AFa1xSDK(float f, String str) {
            this.AFKeystoreWrapper = f;
            this.AFInAppEventType = str;
        }
    }
}
