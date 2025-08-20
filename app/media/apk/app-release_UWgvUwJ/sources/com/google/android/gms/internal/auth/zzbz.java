package com.google.android.gms.internal.auth;

import android.util.Log;
import j0.AbstractC0587c;
import java.io.UnsupportedEncodingException;
/* loaded from: classes.dex */
public abstract class zzbz extends AbstractC0587c {
    public final byte[] toByteArray() {
        try {
            return toString().getBytes("UTF-8");
        } catch (UnsupportedEncodingException e3) {
            Log.e("AUTH", "Error serializing object.", e3);
            return null;
        }
    }
}
