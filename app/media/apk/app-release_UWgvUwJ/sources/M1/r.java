package M1;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import n1.A0;
import n1.H0;
/* loaded from: classes.dex */
public class r implements l {

    /* renamed from: a  reason: collision with root package name */
    public static final r f1056a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f1057b;

    /* renamed from: c  reason: collision with root package name */
    public static final Charset f1058c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, M1.r] */
    static {
        boolean z3;
        if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            z3 = true;
        } else {
            z3 = false;
        }
        f1057b = z3;
        f1058c = Charset.forName("UTF8");
    }

    public static final void a(ByteBuffer byteBuffer, int i3) {
        int position = byteBuffer.position() % i3;
        if (position != 0) {
            byteBuffer.position((byteBuffer.position() + i3) - position);
        }
    }

    public static final int d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            int i3 = byteBuffer.get() & 255;
            if (i3 < 254) {
                return i3;
            }
            if (i3 == 254) {
                return byteBuffer.getChar();
            }
            return byteBuffer.getInt();
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public static final void g(q qVar, int i3) {
        int size = qVar.size() % i3;
        if (size != 0) {
            for (int i4 = 0; i4 < i3 - size; i4++) {
                qVar.write(0);
            }
        }
    }

    public static final void h(q qVar, int i3) {
        if (f1057b) {
            qVar.write(i3);
            qVar.write(i3 >>> 8);
            qVar.write(i3 >>> 16);
            qVar.write(i3 >>> 24);
            return;
        }
        qVar.write(i3 >>> 24);
        qVar.write(i3 >>> 16);
        qVar.write(i3 >>> 8);
        qVar.write(i3);
    }

    public static final void i(q qVar, long j3) {
        if (f1057b) {
            qVar.write((byte) j3);
            qVar.write((byte) (j3 >>> 8));
            qVar.write((byte) (j3 >>> 16));
            qVar.write((byte) (j3 >>> 24));
            qVar.write((byte) (j3 >>> 32));
            qVar.write((byte) (j3 >>> 40));
            qVar.write((byte) (j3 >>> 48));
            qVar.write((byte) (j3 >>> 56));
            return;
        }
        qVar.write((byte) (j3 >>> 56));
        qVar.write((byte) (j3 >>> 48));
        qVar.write((byte) (j3 >>> 40));
        qVar.write((byte) (j3 >>> 32));
        qVar.write((byte) (j3 >>> 24));
        qVar.write((byte) (j3 >>> 16));
        qVar.write((byte) (j3 >>> 8));
        qVar.write((byte) j3);
    }

    public static final void j(q qVar, int i3) {
        if (i3 < 254) {
            qVar.write(i3);
        } else if (i3 <= 65535) {
            qVar.write(254);
            if (f1057b) {
                qVar.write(i3);
                qVar.write(i3 >>> 8);
                return;
            }
            qVar.write(i3 >>> 8);
            qVar.write(i3);
        } else {
            qVar.write(255);
            h(qVar, i3);
        }
    }

    @Override // M1.l
    public final Object b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        Object e3 = e(byteBuffer);
        if (!byteBuffer.hasRemaining()) {
            return e3;
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.ByteArrayOutputStream, M1.q] */
    @Override // M1.l
    public final ByteBuffer c(Object obj) {
        if (obj == null) {
            return null;
        }
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        k(byteArrayOutputStream, obj);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    public final Object e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            return f(byteBuffer.get(), byteBuffer);
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public Object f(byte b3, ByteBuffer byteBuffer) {
        Object bigInteger;
        Charset charset = f1058c;
        int i3 = 0;
        switch (b3) {
            case 0:
                return null;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            case 3:
                return Integer.valueOf(byteBuffer.getInt());
            case 4:
                return Long.valueOf(byteBuffer.getLong());
            case 5:
                byte[] bArr = new byte[d(byteBuffer)];
                byteBuffer.get(bArr);
                bigInteger = new BigInteger(new String(bArr, charset), 16);
                break;
            case 6:
                a(byteBuffer, 8);
                return Double.valueOf(byteBuffer.getDouble());
            case 7:
                byte[] bArr2 = new byte[d(byteBuffer)];
                byteBuffer.get(bArr2);
                bigInteger = new String(bArr2, charset);
                break;
            case 8:
                byte[] bArr3 = new byte[d(byteBuffer)];
                byteBuffer.get(bArr3);
                return bArr3;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                int d = d(byteBuffer);
                int[] iArr = new int[d];
                a(byteBuffer, 4);
                byteBuffer.asIntBuffer().get(iArr);
                byteBuffer.position((d * 4) + byteBuffer.position());
                return iArr;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                int d3 = d(byteBuffer);
                long[] jArr = new long[d3];
                a(byteBuffer, 8);
                byteBuffer.asLongBuffer().get(jArr);
                byteBuffer.position((d3 * 8) + byteBuffer.position());
                return jArr;
            case 11:
                int d4 = d(byteBuffer);
                double[] dArr = new double[d4];
                a(byteBuffer, 8);
                byteBuffer.asDoubleBuffer().get(dArr);
                byteBuffer.position((d4 * 8) + byteBuffer.position());
                return dArr;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                int d5 = d(byteBuffer);
                ArrayList arrayList = new ArrayList(d5);
                while (i3 < d5) {
                    arrayList.add(e(byteBuffer));
                    i3++;
                }
                return arrayList;
            case 13:
                int d6 = d(byteBuffer);
                HashMap hashMap = new HashMap();
                while (i3 < d6) {
                    hashMap.put(e(byteBuffer), e(byteBuffer));
                    i3++;
                }
                return hashMap;
            case 14:
                int d7 = d(byteBuffer);
                float[] fArr = new float[d7];
                a(byteBuffer, 4);
                byteBuffer.asFloatBuffer().get(fArr);
                byteBuffer.position((d7 * 4) + byteBuffer.position());
                return fArr;
            default:
                throw new IllegalArgumentException("Message corrupted");
        }
        return bigInteger;
    }

    public void k(q qVar, Object obj) {
        int i3;
        int i4 = 0;
        if (obj != null && !obj.equals(null)) {
            if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                qVar.write(i3);
                return;
            }
            boolean z3 = obj instanceof Number;
            Charset charset = f1058c;
            if (z3) {
                if (!(obj instanceof Integer) && !(obj instanceof Short) && !(obj instanceof Byte)) {
                    if (obj instanceof Long) {
                        qVar.write(4);
                        i(qVar, ((Long) obj).longValue());
                        return;
                    } else if (!(obj instanceof Float) && !(obj instanceof Double)) {
                        if (obj instanceof BigInteger) {
                            qVar.write(5);
                            byte[] bytes = ((BigInteger) obj).toString(16).getBytes(charset);
                            j(qVar, bytes.length);
                            qVar.write(bytes, 0, bytes.length);
                            return;
                        }
                        throw new IllegalArgumentException("Unsupported Number type: " + obj.getClass());
                    } else {
                        qVar.write(6);
                        g(qVar, 8);
                        i(qVar, Double.doubleToLongBits(((Number) obj).doubleValue()));
                        return;
                    }
                }
                qVar.write(3);
                h(qVar, ((Number) obj).intValue());
                return;
            } else if (obj instanceof CharSequence) {
                qVar.write(7);
                byte[] bytes2 = obj.toString().getBytes(charset);
                j(qVar, bytes2.length);
                qVar.write(bytes2, 0, bytes2.length);
                return;
            } else if (obj instanceof byte[]) {
                qVar.write(8);
                byte[] bArr = (byte[]) obj;
                j(qVar, bArr.length);
                qVar.write(bArr, 0, bArr.length);
                return;
            } else if (obj instanceof int[]) {
                qVar.write(9);
                int[] iArr = (int[]) obj;
                j(qVar, iArr.length);
                g(qVar, 4);
                int length = iArr.length;
                while (i4 < length) {
                    h(qVar, iArr[i4]);
                    i4++;
                }
                return;
            } else if (obj instanceof long[]) {
                qVar.write(10);
                long[] jArr = (long[]) obj;
                j(qVar, jArr.length);
                g(qVar, 8);
                int length2 = jArr.length;
                while (i4 < length2) {
                    i(qVar, jArr[i4]);
                    i4++;
                }
                return;
            } else if (obj instanceof double[]) {
                qVar.write(11);
                double[] dArr = (double[]) obj;
                j(qVar, dArr.length);
                g(qVar, 8);
                int length3 = dArr.length;
                while (i4 < length3) {
                    i(qVar, Double.doubleToLongBits(dArr[i4]));
                    i4++;
                }
                return;
            } else if (obj instanceof List) {
                qVar.write(12);
                List<Object> list = (List) obj;
                j(qVar, list.size());
                for (Object obj2 : list) {
                    k(qVar, obj2);
                }
                return;
            } else if (obj instanceof Map) {
                qVar.write(13);
                Map map = (Map) obj;
                j(qVar, map.size());
                for (Map.Entry entry : map.entrySet()) {
                    k(qVar, entry.getKey());
                    k(qVar, entry.getValue());
                }
                return;
            } else if (obj instanceof float[]) {
                qVar.write(14);
                float[] fArr = (float[]) obj;
                j(qVar, fArr.length);
                g(qVar, 4);
                int length4 = fArr.length;
                while (i4 < length4) {
                    h(qVar, Float.floatToIntBits(fArr[i4]));
                    i4++;
                }
                return;
            } else {
                throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass() + "'");
            }
        }
        qVar.write(0);
    }
}
