package p0;

import T0.U;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.google.android.gms.common.api.internal.e0;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.common.zza;
import e0.C0541e;
import e1.C0550d;
import i2.C0583c;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
/* renamed from: p0.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0706f {
    public static Boolean d = null;

    /* renamed from: e  reason: collision with root package name */
    public static String f5558e = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f5559f = false;

    /* renamed from: g  reason: collision with root package name */
    public static int f5560g = -1;

    /* renamed from: h  reason: collision with root package name */
    public static Boolean f5561h;

    /* renamed from: l  reason: collision with root package name */
    public static k f5565l;

    /* renamed from: m  reason: collision with root package name */
    public static l f5566m;

    /* renamed from: a  reason: collision with root package name */
    public final Context f5567a;

    /* renamed from: i  reason: collision with root package name */
    public static final ThreadLocal f5562i = new ThreadLocal();

    /* renamed from: j  reason: collision with root package name */
    public static final e0 f5563j = new e0(1);

    /* renamed from: k  reason: collision with root package name */
    public static final C0583c f5564k = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final U f5556b = new U(10);

    /* renamed from: c  reason: collision with root package name */
    public static final C0550d f5557c = new Object();

    public C0706f(Context context) {
        this.f5567a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (!F.k(declaredField.get(null), str)) {
                String valueOf = String.valueOf(declaredField.get(null));
                Log.e("DynamiteModule", "Module descriptor id '" + valueOf + "' didn't match expected id '" + str + "'");
                return 0;
            }
            return declaredField2.getInt(null);
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e3) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e3.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0099, code lost:
        if (r10 != 0) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, p0.j] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p0.C0706f b(android.content.Context r23, p0.InterfaceC0705e r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.C0706f.b(android.content.Context, p0.e, java.lang.String):p0.f");
    }

    public static int c(Context context, String str, boolean z3, boolean z4) {
        boolean z5;
        Cursor cursor = null;
        try {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                long longValue = ((Long) f5563j.get()).longValue();
                String str2 = "api_force_staging";
                boolean z6 = true;
                if (true != z3) {
                    str2 = "api";
                }
                Cursor query = contentResolver.query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(str2).appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(longValue)).build(), null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            boolean z7 = false;
                            int i3 = query.getInt(0);
                            if (i3 > 0) {
                                synchronized (C0706f.class) {
                                    f5558e = query.getString(2);
                                    int columnIndex = query.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        f5560g = query.getInt(columnIndex);
                                    }
                                    int columnIndex2 = query.getColumnIndex("disableStandaloneDynamiteLoader2");
                                    if (columnIndex2 >= 0) {
                                        if (query.getInt(columnIndex2) != 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        f5559f = z5;
                                    } else {
                                        z5 = false;
                                    }
                                }
                                C0710j c0710j = (C0710j) f5562i.get();
                                if (c0710j != null && c0710j.f5571a == null) {
                                    c0710j.f5571a = query;
                                } else {
                                    z6 = false;
                                }
                                if (!z6) {
                                    cursor = query;
                                }
                                z7 = z5;
                            } else {
                                cursor = query;
                            }
                            if (z4 && z7) {
                                throw new Exception("forcing fallback to container DynamiteLoader impl");
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i3;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        if (e instanceof C0702b) {
                            throw e;
                        }
                        throw new Exception("V2 version check failed: " + e.getMessage(), e);
                    } catch (Throwable th) {
                        cursor = query;
                        th = th;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new Exception("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.gms.internal.common.zza] */
    public static void d(ClassLoader classLoader) {
        try {
            l lVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof l) {
                    lVar = (l) queryLocalInterface;
                } else {
                    lVar = new zza(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
                }
            }
            f5566m = lVar;
        } catch (ClassNotFoundException e3) {
            e = e3;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (IllegalAccessException e4) {
            e = e4;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (InstantiationException e5) {
            e = e5;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (NoSuchMethodException e6) {
            e = e6;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (InvocationTargetException e7) {
            e = e7;
            throw new Exception("Failed to instantiate dynamite loader", e);
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f5561h)) {
            return true;
        }
        boolean z3 = false;
        if (f5561h == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (C0541e.f4751b.c(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z3 = true;
            }
            f5561h = Boolean.valueOf(z3);
            if (z3 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f5559f = true;
            }
        }
        if (!z3) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static k f(Context context) {
        k kVar;
        synchronized (C0706f.class) {
            k kVar2 = f5565l;
            if (kVar2 != null) {
                return kVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    kVar = 0;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    if (queryLocalInterface instanceof k) {
                        kVar = (k) queryLocalInterface;
                    } else {
                        kVar = new zza(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
                    }
                }
                if (kVar != 0) {
                    f5565l = kVar;
                    return kVar;
                }
            } catch (Exception e3) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e3.getMessage());
            }
            return null;
        }
    }
}
