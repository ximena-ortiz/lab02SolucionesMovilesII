package p0;

import B2.C0031w;
import C1.AbstractC0046i;
import S1.o;
import W0.z;
import Y0.B;
import Y0.C;
import Y0.InterfaceC0174a;
import Y0.InterfaceC0175b;
import Y0.InterfaceC0179f;
import Y0.x;
import Y0.y;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.protobuf.AbstractC0482m;
import d1.p;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import l2.C0631j;
import l2.InterfaceC0628g;
import l2.InterfaceC0629h;
import l2.InterfaceC0630i;
import org.json.JSONArray;
import org.json.JSONObject;
import y.V;
/* renamed from: p0.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0708h {

    /* renamed from: a  reason: collision with root package name */
    public static ClassLoader f5568a;

    /* renamed from: b  reason: collision with root package name */
    public static Thread f5569b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f5570c = 0;

    public static void B(String str, boolean z3, Object... objArr) {
        if (z3) {
            return;
        }
        r(str, objArr);
        throw null;
    }

    public static void C(Object obj, String str, Object... objArr) {
        if (obj != null) {
            return;
        }
        r(str, objArr);
        throw null;
    }

    public static InterfaceC0630i E(InterfaceC0628g interfaceC0628g, InterfaceC0629h key) {
        kotlin.jvm.internal.i.e(key, "key");
        if (kotlin.jvm.internal.i.a(interfaceC0628g.getKey(), key)) {
            return C0631j.f5426a;
        }
        return interfaceC0628g;
    }

    public static boolean F(int i3, Parcel parcel) {
        k0(parcel, i3, 4);
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    public static byte G(int i3, Parcel parcel) {
        k0(parcel, i3, 4);
        return (byte) parcel.readInt();
    }

    public static double H(int i3, Parcel parcel) {
        k0(parcel, i3, 8);
        return parcel.readDouble();
    }

    public static Double I(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        if (Q2 == 0) {
            return null;
        }
        i0(parcel, Q2, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float J(int i3, Parcel parcel) {
        k0(parcel, i3, 4);
        return parcel.readFloat();
    }

    public static Float K(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        if (Q2 == 0) {
            return null;
        }
        i0(parcel, Q2, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static IBinder L(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + Q2);
        return readStrongBinder;
    }

    public static int M(int i3, Parcel parcel) {
        k0(parcel, i3, 4);
        return parcel.readInt();
    }

    public static Integer N(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        if (Q2 == 0) {
            return null;
        }
        i0(parcel, Q2, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long O(int i3, Parcel parcel) {
        k0(parcel, i3, 8);
        return parcel.readLong();
    }

    public static Long P(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        if (Q2 == 0) {
            return null;
        }
        i0(parcel, Q2, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int Q(int i3, Parcel parcel) {
        if ((i3 & (-65536)) != -65536) {
            return (char) (i3 >> 16);
        }
        return parcel.readInt();
    }

    public static void U(int i3, Parcel parcel) {
        parcel.setDataPosition(parcel.dataPosition() + Q(i3, parcel));
    }

    public static int V(int i3) {
        return (int) (Integer.rotateLeft((int) (i3 * (-862048943)), 15) * 461845907);
    }

    public static E0.f X(Object obj) {
        return new E0.f(obj.getClass().getSimpleName());
    }

    public static int Y(Parcel parcel) {
        int readInt = parcel.readInt();
        int Q2 = Q(readInt, parcel);
        char c3 = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c3 == 20293) {
            int i3 = Q2 + dataPosition;
            if (i3 >= dataPosition && i3 <= parcel.dataSize()) {
                return i3;
            }
            throw new C0031w(AbstractC0046i.d("Size read is invalid start=", dataPosition, i3, " end="), parcel);
        }
        throw new C0031w("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
    }

    public static Object Z(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if (!(obj instanceof JSONArray) && !(obj instanceof JSONObject)) {
            if (obj.equals(JSONObject.NULL)) {
                return obj;
            }
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                for (Object obj2 : (Collection) obj) {
                    jSONArray.put(Z(obj2));
                }
                return jSONArray;
            } else if (obj.getClass().isArray()) {
                JSONArray jSONArray2 = new JSONArray();
                int length = Array.getLength(obj);
                for (int i3 = 0; i3 < length; i3++) {
                    jSONArray2.put(Z(Array.get(obj, i3)));
                }
                return jSONArray2;
            } else if (obj instanceof Map) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    jSONObject.put((String) entry.getKey(), Z(entry.getValue()));
                }
                return jSONObject;
            } else {
                if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
                    if (obj.getClass().getPackage().getName().startsWith("java.")) {
                        return obj.toString();
                    }
                    return null;
                }
                return obj;
            }
        }
        return obj;
    }

    public static void a(Throwable th, Throwable exception) {
        kotlin.jvm.internal.i.e(th, "<this>");
        kotlin.jvm.internal.i.e(exception, "exception");
        if (th != exception) {
            Integer num = q2.a.f5605a;
            if (num != null && num.intValue() < 19) {
                Method method = p2.a.f5583a;
                if (method != null) {
                    method.invoke(th, exception);
                    return;
                }
                return;
            }
            th.addSuppressed(exception);
        }
    }

    public static ArrayList a0(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof o) {
            o oVar = (o) th;
            arrayList.add(oVar.f1544a);
            arrayList.add(oVar.getMessage());
            arrayList.add(oVar.f1545b);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }

    public static final boolean b(byte[] a3, int i3, byte[] b3, int i4, int i5) {
        kotlin.jvm.internal.i.e(a3, "a");
        kotlin.jvm.internal.i.e(b3, "b");
        for (int i6 = 0; i6 < i5; i6++) {
            if (a3[i6 + i3] != b3[i6 + i4]) {
                return false;
            }
        }
        return true;
    }

    public static int c() {
        kotlin.jvm.internal.i.e(null, "<this>");
        throw null;
    }

    public static void d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(str);
    }

    public static final void e(long j3, long j4, long j5) {
        if ((j4 | j5) >= 0 && j4 <= j3 && j3 - j4 >= j5) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException("size=" + j3 + " offset=" + j4 + " byteCount=" + j5);
    }

    public static void f(InputStream inputStream, ByteArrayOutputStream byteArrayOutputStream) {
        byte[] bArr = new byte[8192];
        int read = inputStream.read(bArr);
        while (read >= 0) {
            byteArrayOutputStream.write(bArr, 0, read);
            read = inputStream.read(bArr);
        }
    }

    public static BigDecimal g(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        int readInt = parcel.readInt();
        parcel.setDataPosition(dataPosition + Q2);
        return new BigDecimal(new BigInteger(createByteArray), readInt);
    }

    public static byte g0(Boolean bool) {
        if (bool != null) {
            if (!bool.booleanValue()) {
                return (byte) 0;
            }
            return (byte) 1;
        }
        return (byte) -1;
    }

    public static Bundle h(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + Q2);
        return readBundle;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a4, code lost:
        if (r1 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.ClassLoader h0() {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.AbstractC0708h.h0():java.lang.ClassLoader");
    }

    public static byte[] i(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + Q2);
        return createByteArray;
    }

    public static void i0(Parcel parcel, int i3, int i4) {
        if (i3 == i4) {
            return;
        }
        String hexString = Integer.toHexString(i3);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i4);
        sb.append(" got ");
        sb.append(i3);
        sb.append(" (0x");
        throw new C0031w(z.h(sb, hexString, ")"), parcel);
    }

    public static int[] j(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + Q2);
        return createIntArray;
    }

    public static Boolean j0(byte b3) {
        if (b3 != 0) {
            if (b3 != 1) {
                return null;
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static Parcelable k(Parcel parcel, int i3, Parcelable.Creator creator) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + Q2);
        return parcelable;
    }

    public static void k0(Parcel parcel, int i3, int i4) {
        int Q2 = Q(i3, parcel);
        if (Q2 == i4) {
            return;
        }
        String hexString = Integer.toHexString(Q2);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i4);
        sb.append(" got ");
        sb.append(Q2);
        sb.append(" (0x");
        throw new C0031w(z.h(sb, hexString, ")"), parcel);
    }

    public static String l(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + Q2);
        return readString;
    }

    public static String[] m(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + Q2);
        return createStringArray;
    }

    public static ArrayList n(int i3, Parcel parcel) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + Q2);
        return createStringArrayList;
    }

    public static Object[] o(Parcel parcel, int i3, Parcelable.Creator creator) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + Q2);
        return createTypedArray;
    }

    public static ArrayList p(Parcel parcel, int i3, Parcelable.Creator creator) {
        int Q2 = Q(i3, parcel);
        int dataPosition = parcel.dataPosition();
        if (Q2 == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + Q2);
        return createTypedArrayList;
    }

    public static void q(int i3, Parcel parcel) {
        if (parcel.dataPosition() == i3) {
            return;
        }
        throw new C0031w(V.d(i3, "Overread allowed size end="), parcel);
    }

    public static void r(String str, Object... objArr) {
        throw new AssertionError("INTERNAL ASSERTION FAILED: ".concat(String.format(str, objArr)));
    }

    public static InterfaceC0628g s(InterfaceC0628g interfaceC0628g, InterfaceC0629h key) {
        kotlin.jvm.internal.i.e(key, "key");
        if (!kotlin.jvm.internal.i.a(interfaceC0628g.getKey(), key)) {
            return null;
        }
        return interfaceC0628g;
    }

    public abstract Y0.V A();

    public abstract boolean D();

    public abstract Object R(String str, p pVar);

    public abstract void S(String str, Runnable runnable);

    public abstract void T();

    public abstract void W();

    public abstract void b0(AbstractC0482m abstractC0482m);

    public abstract void c0(double d);

    public abstract void d0();

    public abstract void e0(long j3);

    public abstract void f0(String str);

    public abstract InterfaceC0174a t();

    public abstract InterfaceC0175b u(U0.e eVar);

    public abstract InterfaceC0179f v(U0.e eVar);

    public abstract x w(U0.e eVar, InterfaceC0179f interfaceC0179f);

    public abstract y x();

    public abstract B y();

    public abstract C z();
}
