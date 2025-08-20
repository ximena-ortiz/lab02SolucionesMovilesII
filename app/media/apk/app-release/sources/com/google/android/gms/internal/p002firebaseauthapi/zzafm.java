package com.google.android.gms.internal.p002firebaseauthapi;

import J0.h;
import W0.z;
import i.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import y.V;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzafm  reason: invalid package */
/* loaded from: classes.dex */
public final class zzafm {
    private static final Map<String, zzafl> zza = new k();
    private static final Map<String, List<WeakReference<zzafo>>> zzb = new k();

    private static String zza(String str, int i3, boolean z3) {
        if (z3) {
            return "http://[" + str + "]:" + i3 + "/";
        }
        return "http://" + str + ":" + i3 + "/";
    }

    public static String zzb(String str) {
        zzafl zzaflVar;
        String str2;
        Map<String, zzafl> map = zza;
        synchronized (map) {
            zzaflVar = map.get(str);
        }
        if (zzaflVar != null) {
            str2 = V.e("", zza(zzaflVar.zzb(), zzaflVar.zza(), zzaflVar.zzb().contains(":")));
        } else {
            str2 = "https://";
        }
        return z.f(str2, "www.googleapis.com/identitytoolkit/v3/relyingparty");
    }

    public static String zzc(String str) {
        zzafl zzaflVar;
        String str2;
        Map<String, zzafl> map = zza;
        synchronized (map) {
            zzaflVar = map.get(str);
        }
        if (zzaflVar != null) {
            str2 = V.e("", zza(zzaflVar.zzb(), zzaflVar.zza(), zzaflVar.zzb().contains(":")));
        } else {
            str2 = "https://";
        }
        return z.f(str2, "identitytoolkit.googleapis.com/v2");
    }

    public static String zzd(String str) {
        zzafl zzaflVar;
        String str2;
        Map<String, zzafl> map = zza;
        synchronized (map) {
            zzaflVar = map.get(str);
        }
        if (zzaflVar != null) {
            str2 = V.e("", zza(zzaflVar.zzb(), zzaflVar.zza(), zzaflVar.zzb().contains(":")));
        } else {
            str2 = "https://";
        }
        return z.f(str2, "securetoken.googleapis.com/v1");
    }

    public static String zza(String str) {
        zzafl zzaflVar;
        Map<String, zzafl> map = zza;
        synchronized (map) {
            zzaflVar = map.get(str);
        }
        if (zzaflVar != null) {
            return z.f(zza(zzaflVar.zzb(), zzaflVar.zza(), zzaflVar.zzb().contains(":")), "emulator/auth/handler");
        }
        throw new IllegalStateException("Tried to get the emulator widget endpoint, but no emulator endpoint overrides found.");
    }

    public static void zza(String str, zzafo zzafoVar) {
        Map<String, List<WeakReference<zzafo>>> map = zzb;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    map.get(str).add(new WeakReference<>(zzafoVar));
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new WeakReference(zzafoVar));
                    map.put(str, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean zza(h hVar) {
        Map<String, zzafl> map = zza;
        hVar.a();
        return map.containsKey(hVar.f764c.f772a);
    }

    public static void zza(h hVar, String str, int i3) {
        hVar.a();
        String str2 = hVar.f764c.f772a;
        Map<String, zzafl> map = zza;
        synchronized (map) {
            map.put(str2, new zzafl(str, i3));
        }
        Map<String, List<WeakReference<zzafo>>> map2 = zzb;
        synchronized (map2) {
            try {
                if (map2.containsKey(str2)) {
                    boolean z3 = false;
                    for (WeakReference<zzafo> weakReference : map2.get(str2)) {
                        zzafo zzafoVar = weakReference.get();
                        if (zzafoVar != null) {
                            zzafoVar.zza();
                            z3 = true;
                        }
                    }
                    if (!z3) {
                        zza.remove(str2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
