package com.google.android.gms.internal.p002firebaseauthapi;

import java.lang.reflect.Type;
import y.V;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzady  reason: invalid package */
/* loaded from: classes.dex */
public class zzady {
    private zzady() {
    }

    public static Object zza(String str, Type type) {
        if (type == String.class) {
            try {
                zzafu zzafuVar = (zzafu) new zzafu().zza(str);
                if (zzafuVar.zzb()) {
                    return zzafuVar.zza();
                }
                throw new zzabr("No error message: " + str);
            } catch (Exception e3) {
                throw new zzabr(V.e("Json conversion failed! ", e3.getMessage()), e3);
            }
        } else if (type == Void.class) {
            return null;
        } else {
            try {
                try {
                    return ((zzaea) ((Class) type).getConstructor(null).newInstance(null)).zza(str);
                } catch (Exception e4) {
                    throw new zzabr(V.e("Json conversion failed! ", e4.getMessage()), e4);
                }
            } catch (Exception e5) {
                throw new zzabr("Instantiation of JsonResponse failed! ".concat(String.valueOf(type)), e5);
            }
        }
    }
}
