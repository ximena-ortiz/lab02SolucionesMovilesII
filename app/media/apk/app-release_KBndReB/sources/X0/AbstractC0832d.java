package x0;

import L2.n;
import M0.C;
import M0.t;
import M0.z;
import Q1.r;
import Q1.x;
import S1.o;
import T0.H;
import W0.A;
import W0.C0138k;
import W0.EnumC0137j;
import a.AbstractC0221a;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import com.example.ubicacion_amigos.R;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.p002firebaseauthapi.zzagz;
import com.google.android.gms.internal.p002firebaseauthapi.zzaia;
import f0.InterfaceC0558b;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.i;
import l2.InterfaceC0625d;
import t.h;
import y.V;
/* renamed from: x0.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0832d {

    /* renamed from: a  reason: collision with root package name */
    public static int f5941a = 2;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f5942b = false;

    /* renamed from: c  reason: collision with root package name */
    public static Method f5943c;

    public static final L2.c A(Socket socket) {
        int i3 = L2.g.f914a;
        n nVar = new n(socket);
        InputStream inputStream = socket.getInputStream();
        i.d(inputStream, "getInputStream()");
        return new L2.c(nVar, new L2.c(inputStream, nVar));
    }

    public static final void B(Object obj) {
        if (!(obj instanceof j2.e)) {
            return;
        }
        throw ((j2.e) obj).f5305a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [x2.f, x2.d] */
    public static x2.f C(int i3, int i4) {
        if (i4 <= Integer.MIN_VALUE) {
            x2.f fVar = x2.f.d;
            return x2.f.d;
        }
        return new x2.d(i3, i4 - 1, 1);
    }

    public static ArrayList D(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof r) {
            r rVar = (r) th;
            arrayList.add(rVar.f1452a);
            arrayList.add(rVar.getMessage());
            arrayList.add(rVar.f1453b);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }

    public static t E(zzagz zzagzVar) {
        if (zzagzVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(zzagzVar.zze())) {
            String zzd = zzagzVar.zzd();
            String zzc = zzagzVar.zzc();
            long zza = zzagzVar.zza();
            String zze = zzagzVar.zze();
            F.e(zze);
            return new z(zzd, zzc, zza, zze);
        } else if (zzagzVar.zzb() == null) {
            return null;
        } else {
            String zzd2 = zzagzVar.zzd();
            String zzc2 = zzagzVar.zzc();
            long zza2 = zzagzVar.zza();
            zzaia zzb = zzagzVar.zzb();
            F.i(zzb, "totpInfo cannot be null.");
            return new C(zzd2, zzc2, zza2, zzb);
        }
    }

    public static Parcelable F(String str, Bundle bundle) {
        ClassLoader classLoader = AbstractC0832d.class.getClassLoader();
        F.h(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(classLoader);
        return bundle2.getParcelable(str);
    }

    public static ArrayList G(List list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                t E3 = E((zzagz) it.next());
                if (E3 != null) {
                    arrayList.add(E3);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static void H(Bundle bundle, Bundle bundle2) {
        if (bundle != null && bundle2 != null) {
            Parcelable F3 = F("MapOptions", bundle);
            if (F3 != null) {
                I(bundle2, "MapOptions", F3);
            }
            Parcelable F4 = F("StreetViewPanoramaOptions", bundle);
            if (F4 != null) {
                I(bundle2, "StreetViewPanoramaOptions", F4);
            }
            Parcelable F5 = F("camera", bundle);
            if (F5 != null) {
                I(bundle2, "camera", F5);
            }
            if (bundle.containsKey("position")) {
                bundle2.putString("position", bundle.getString("position"));
            }
            if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
                bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
            }
        }
    }

    public static void I(Bundle bundle, String str, Parcelable parcelable) {
        ClassLoader classLoader = AbstractC0832d.class.getClassLoader();
        F.h(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(classLoader);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }

    public static String a(int i3, int i4, String str) {
        if (i3 < 0) {
            return AbstractC0221a.q("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return AbstractC0221a.q("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IllegalArgumentException(V.d(i4, "negative size: "));
    }

    public static void b(int i3, String str, boolean z3) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException(AbstractC0221a.q(str, Integer.valueOf(i3)));
    }

    public static void c(Object obj, String str, boolean z3) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException(AbstractC0221a.q(str, obj));
    }

    public static void d(String str, boolean z3) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public static void e(boolean z3) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void f(boolean z3, String str, long j3) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException(AbstractC0221a.q(str, Long.valueOf(j3)));
    }

    public static void g(int i3, int i4) {
        String q3;
        if (i3 >= 0 && i3 < i4) {
            return;
        }
        if (i3 >= 0) {
            if (i4 >= 0) {
                q3 = AbstractC0221a.q("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i4));
            } else {
                throw new IllegalArgumentException(V.d(i4, "negative size: "));
            }
        } else {
            q3 = AbstractC0221a.q("%s (%s) must not be negative", "index", Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(q3);
    }

    public static void h(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(String.valueOf(str));
    }

    public static void i(int i3, int i4) {
        if (i3 >= 0 && i3 <= i4) {
            return;
        }
        throw new IndexOutOfBoundsException(a(i3, i4, "index"));
    }

    public static void j(int i3, int i4, int i5) {
        String a3;
        if (i3 >= 0 && i4 >= i3 && i4 <= i5) {
            return;
        }
        if (i3 >= 0 && i3 <= i5) {
            if (i4 >= 0 && i4 <= i5) {
                a3 = AbstractC0221a.q("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3));
            } else {
                a3 = a(i4, i5, "end index");
            }
        } else {
            a3 = a(i3, i5, "start index");
        }
        throw new IndexOutOfBoundsException(a3);
    }

    public static void k(Object obj, String str, boolean z3) {
        if (z3) {
            return;
        }
        throw new IllegalStateException(AbstractC0221a.q(str, obj));
    }

    public static void l(String str, boolean z3) {
        if (z3) {
            return;
        }
        throw new IllegalStateException(String.valueOf(str));
    }

    public static HashMap m(Exception exc) {
        S1.a aVar;
        Throwable cause;
        HashMap hashMap = new HashMap();
        if (exc == null) {
            return hashMap;
        }
        if (exc instanceof H) {
            aVar = new S1.a((H) exc, exc.getCause());
        } else if (exc.getCause() != null && (exc.getCause() instanceof H)) {
            H h3 = (H) exc.getCause();
            if (exc.getCause().getCause() != null) {
                cause = exc.getCause().getCause();
            } else {
                cause = exc.getCause();
            }
            aVar = new S1.a(h3, cause);
        } else {
            aVar = null;
        }
        if (aVar != null) {
            hashMap.put("code", aVar.f1502a);
            hashMap.put("message", aVar.f1503b);
        }
        if (hashMap.containsKey("code")) {
            String str = (String) hashMap.get("code");
            Objects.requireNonNull(str);
            if (str.equals("unknown")) {
                Log.e("FLTFirebaseFirestore", "An unknown error occurred", exc);
            }
        }
        return hashMap;
    }

    public static final j2.e n(Throwable exception) {
        i.e(exception, "exception");
        return new j2.e(exception);
    }

    public static InterfaceC0558b o(byte[] bArr, Parcelable.Creator creator) {
        F.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        InterfaceC0558b interfaceC0558b = (InterfaceC0558b) creator.createFromParcel(obtain);
        obtain.recycle();
        return interfaceC0558b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, t.g] */
    public static boolean p(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        int i3 = h.f5672a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = t.g.d;
        t.g gVar = (t.g) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        t.g gVar2 = gVar;
        if (gVar == null) {
            ?? obj = new Object();
            obj.f5669a = null;
            obj.f5670b = null;
            obj.f5671c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, obj);
            gVar2 = obj;
        }
        WeakReference weakReference2 = gVar2.f5671c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        gVar2.f5671c = new WeakReference(keyEvent);
        if (gVar2.f5670b == null) {
            gVar2.f5670b = new SparseArray();
        }
        SparseArray sparseArray = gVar2.f5670b;
        if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
            sparseArray.removeAt(indexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    public static int q(int i3, int i4, RoundingMode roundingMode) {
        boolean z3;
        roundingMode.getClass();
        if (i4 != 0) {
            int i5 = i3 / i4;
            int i6 = i3 - (i4 * i5);
            if (i6 == 0) {
                return i5;
            }
            boolean z4 = true;
            int i7 = ((i3 ^ i4) >> 31) | 1;
            switch (H0.a.f682a[roundingMode.ordinal()]) {
                case 1:
                    if (i6 == 0) {
                        return i5;
                    }
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                case 2:
                    return i5;
                case 3:
                    if (i7 >= 0) {
                        return i5;
                    }
                    break;
                case 4:
                    break;
                case 5:
                    if (i7 <= 0) {
                        return i5;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    int abs = Math.abs(i6);
                    int abs2 = abs - (Math.abs(i4) - abs);
                    if (abs2 == 0) {
                        if (roundingMode != RoundingMode.HALF_UP) {
                            if (roundingMode == RoundingMode.HALF_EVEN) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i5 & 1) == 0) {
                                z4 = false;
                            }
                            if (!(z3 & z4)) {
                                return i5;
                            }
                        }
                    } else if (abs2 <= 0) {
                        return i5;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
            return i5 + i7;
        }
        throw new ArithmeticException("/ by zero");
    }

    public static int r(int i3, int i4, RoundingMode roundingMode) {
        boolean z3;
        if (i4 != 0) {
            int i5 = i3 / i4;
            int i6 = i3 - (i4 * i5);
            if (i6 == 0) {
                return i5;
            }
            boolean z4 = true;
            int i7 = ((i3 ^ i4) >> 31) | 1;
            switch (X0.d.f2243a[roundingMode.ordinal()]) {
                case 1:
                case 2:
                    return i5;
                case 3:
                    break;
                case 4:
                    if (i7 <= 0) {
                        return i5;
                    }
                    break;
                case 5:
                    if (i7 >= 0) {
                        return i5;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    int abs = Math.abs(i6);
                    int abs2 = abs - (Math.abs(i4) - abs);
                    if (abs2 == 0) {
                        if (roundingMode != RoundingMode.HALF_UP) {
                            if (roundingMode == RoundingMode.HALF_EVEN) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i5 & 1) == 0) {
                                z4 = false;
                            }
                            if (!(z3 & z4)) {
                                return i5;
                            }
                        }
                    } else if (abs2 <= 0) {
                        return i5;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
            return i5 + i7;
        }
        throw new ArithmeticException("/ by zero");
    }

    public static void s(int i3, String str, String str2, Object... objArr) {
        if (V.g(i3) >= V.g(f5941a)) {
            String concat = W0.z.l("(25.1.3) [", str, "]: ").concat(String.format(str2, objArr));
            int g3 = V.g(i3);
            if (g3 != 0) {
                if (g3 != 1) {
                    if (g3 == 2) {
                        throw new IllegalStateException("Trying to log something on level NONE");
                    }
                    return;
                }
                Log.w("Firestore", concat);
                return;
            }
            Log.i("Firestore", concat);
        }
    }

    public static InterfaceC0625d t(InterfaceC0625d interfaceC0625d) {
        n2.c cVar;
        InterfaceC0625d intercepted;
        i.e(interfaceC0625d, "<this>");
        if (interfaceC0625d instanceof n2.c) {
            cVar = (n2.c) interfaceC0625d;
        } else {
            cVar = null;
        }
        if (cVar != null && (intercepted = cVar.intercepted()) != null) {
            return intercepted;
        }
        return interfaceC0625d;
    }

    public static boolean u() {
        if (V.g(f5941a) >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int v(int i3, RoundingMode roundingMode) {
        boolean z3;
        if (i3 > 0) {
            boolean z4 = true;
            switch (H0.a.f682a[roundingMode.ordinal()]) {
                case 1:
                    if (i3 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (((i3 - 1) & i3) != 0) {
                        z4 = false;
                    }
                    if (!(z3 & z4)) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                    break;
                case 2:
                case 3:
                    break;
                case 4:
                case 5:
                    return 32 - Integer.numberOfLeadingZeros(i3 - 1);
                case 6:
                case 7:
                case 8:
                    int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i3);
                    return (31 - numberOfLeadingZeros) + ((~(~(((-1257966797) >>> numberOfLeadingZeros) - i3))) >>> 31);
                default:
                    throw new AssertionError();
            }
            return 31 - Integer.numberOfLeadingZeros(i3);
        }
        throw new IllegalArgumentException(W0.z.e("x (", i3, ") must be > 0"));
    }

    public static boolean w(C0138k c0138k, Z0.d dVar) {
        boolean z3;
        if (c0138k == null) {
            return false;
        }
        if (!c0138k.f1874c.equals(dVar.f2640a)) {
            return false;
        }
        EnumC0137j enumC0137j = EnumC0137j.ARRAY_CONTAINS;
        EnumC0137j enumC0137j2 = c0138k.f1872a;
        if (!enumC0137j2.equals(enumC0137j) && !enumC0137j2.equals(EnumC0137j.ARRAY_CONTAINS_ANY)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (V.c(dVar.f2641b, 3) != z3) {
            return false;
        }
        return true;
    }

    public static boolean x(A a3, Z0.d dVar) {
        if (!a3.f1767b.equals(dVar.f2640a)) {
            return false;
        }
        int i3 = dVar.f2641b;
        boolean c3 = V.c(i3, 1);
        int i4 = a3.f1766a;
        if ((!c3 || !V.c(i4, 1)) && (!V.c(i3, 2) || !V.c(i4, 2))) {
            return false;
        }
        return true;
    }

    public static void y(x xVar, Exception exc) {
        xVar.c(new o("firebase_firestore", exc.getMessage(), m(exc)));
    }

    public static final L2.b z(Socket socket) {
        int i3 = L2.g.f914a;
        n nVar = new n(socket);
        OutputStream outputStream = socket.getOutputStream();
        i.d(outputStream, "getOutputStream()");
        return new L2.b(nVar, new L2.b(outputStream, nVar));
    }
}
