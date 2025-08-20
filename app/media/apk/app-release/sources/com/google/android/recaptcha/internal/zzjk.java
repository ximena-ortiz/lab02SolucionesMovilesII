package com.google.android.recaptcha.internal;
/* loaded from: classes.dex */
public abstract class zzjk implements Iterable {
    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        boolean z3 = true;
        for (Object obj : this) {
            if (!z3) {
                sb.append(", ");
            }
            sb.append(obj);
            z3 = false;
        }
        sb.append(']');
        return sb.toString();
    }
}
