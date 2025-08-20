package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class M {
    public static final Uri d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* renamed from: a  reason: collision with root package name */
    public final String f4088a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4089b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4090c;

    public M(String str, String str2, boolean z3) {
        F.e(str);
        this.f4088a = str;
        F.e(str2);
        this.f4089b = str2;
        this.f4090c = z3;
    }

    public final Intent a(Context context) {
        Bundle bundle;
        Intent intent = null;
        String str = this.f4088a;
        if (str != null) {
            if (this.f4090c) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("serviceActionBundleKey", str);
                try {
                    bundle = context.getContentResolver().call(d, "serviceIntentCall", (String) null, bundle2);
                } catch (IllegalArgumentException e3) {
                    Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e3.toString()));
                    bundle = null;
                }
                if (bundle != null) {
                    intent = (Intent) bundle.getParcelable("serviceResponseIntentKey");
                }
                if (intent == null) {
                    Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
                }
            }
            if (intent == null) {
                return new Intent(str).setPackage(this.f4089b);
            }
            return intent;
        }
        return new Intent().setComponent(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m3 = (M) obj;
        if (F.k(this.f4088a, m3.f4088a) && F.k(this.f4089b, m3.f4089b) && F.k(null, null) && this.f4090c == m3.f4090c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4088a, this.f4089b, null, 4225, Boolean.valueOf(this.f4090c)});
    }

    public final String toString() {
        String str = this.f4088a;
        if (str != null) {
            return str;
        }
        F.h(null);
        throw null;
    }
}
