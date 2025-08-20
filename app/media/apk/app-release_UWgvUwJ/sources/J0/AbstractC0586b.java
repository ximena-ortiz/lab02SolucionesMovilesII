package j0;

import android.util.Base64;
import com.google.android.gms.common.internal.F;
import i0.C0578a;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import l0.AbstractC0614a;
import n1.H0;
import y.V;
/* renamed from: j0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0586b {
    public static final void b(StringBuilder sb, C0585a c0585a, Object obj) {
        int i3 = c0585a.f5270b;
        if (i3 != 11) {
            if (i3 == 7) {
                sb.append("\"");
                sb.append(l0.b.a((String) obj));
                sb.append("\"");
                return;
            }
            sb.append(obj);
            return;
        }
        Class cls = c0585a.f5275j;
        F.h(cls);
        sb.append(((AbstractC0586b) cls.cast(obj)).toString());
    }

    public static final Object zaD(C0585a c0585a, Object obj) {
        C0578a c0578a = c0585a.f5278m;
        if (c0578a != null) {
            String str = (String) c0578a.f4940c.get(((Integer) obj).intValue());
            if (str == null && c0578a.f4939b.containsKey("gms_unknown")) {
                return "gms_unknown";
            }
            return str;
        }
        return obj;
    }

    public final void a(C0585a c0585a, Object obj) {
        String str = c0585a.f5273f;
        C0578a c0578a = c0585a.f5278m;
        F.h(c0578a);
        HashMap hashMap = c0578a.f4939b;
        Integer num = (Integer) hashMap.get((String) obj);
        if (num == null) {
            num = (Integer) hashMap.get("gms_unknown");
        }
        F.h(num);
        int i3 = c0585a.d;
        switch (i3) {
            case 0:
                setIntegerInternal(c0585a, str, num.intValue());
                return;
            case 1:
                zaf(c0585a, str, (BigInteger) num);
                return;
            case 2:
                setLongInternal(c0585a, str, ((Long) num).longValue());
                return;
            case 3:
            default:
                throw new IllegalStateException(V.d(i3, "Unsupported type for conversion: "));
            case 4:
                zan(c0585a, str, ((Double) num).doubleValue());
                return;
            case 5:
                zab(c0585a, str, (BigDecimal) num);
                return;
            case 6:
                setBooleanInternal(c0585a, str, ((Boolean) num).booleanValue());
                return;
            case 7:
                setStringInternal(c0585a, str, (String) num);
                return;
            case 8:
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                setDecodedBytesInternal(c0585a, str, (byte[]) num);
                return;
        }
    }

    public <T extends AbstractC0586b> void addConcreteTypeArrayInternal(C0585a c0585a, String str, ArrayList<T> arrayList) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    public <T extends AbstractC0586b> void addConcreteTypeInternal(C0585a c0585a, String str, T t2) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    public abstract Map<String, C0585a> getFieldMappings();

    public Object getFieldValue(C0585a c0585a) {
        boolean z3;
        String str = c0585a.f5273f;
        if (c0585a.f5275j != null) {
            if (getValueObject(str) == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                try {
                    return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), null).invoke(this, null);
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            }
            throw new IllegalStateException("Concrete field shouldn't be value object: " + c0585a.f5273f);
        }
        return getValueObject(str);
    }

    public abstract Object getValueObject(String str);

    public boolean isFieldSet(C0585a c0585a) {
        if (c0585a.d == 11) {
            if (c0585a.f5272e) {
                throw new UnsupportedOperationException("Concrete type arrays not supported");
            }
            throw new UnsupportedOperationException("Concrete types not supported");
        }
        return isPrimitiveFieldSet(c0585a.f5273f);
    }

    public abstract boolean isPrimitiveFieldSet(String str);

    public void setBooleanInternal(C0585a c0585a, String str, boolean z3) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    public void setDecodedBytesInternal(C0585a c0585a, String str, byte[] bArr) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    public void setIntegerInternal(C0585a c0585a, String str, int i3) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    public void setLongInternal(C0585a c0585a, String str, long j3) {
        throw new UnsupportedOperationException("Long not supported");
    }

    public void setStringInternal(C0585a c0585a, String str, String str2) {
        throw new UnsupportedOperationException("String not supported");
    }

    public void setStringMapInternal(C0585a c0585a, String str, Map<String, String> map) {
        throw new UnsupportedOperationException("String map not supported");
    }

    public void setStringsInternal(C0585a c0585a, String str, ArrayList<String> arrayList) {
        throw new UnsupportedOperationException("String list not supported");
    }

    public String toString() {
        Map<String, C0585a> fieldMappings = getFieldMappings();
        StringBuilder sb = new StringBuilder(100);
        for (String str : fieldMappings.keySet()) {
            C0585a c0585a = fieldMappings.get(str);
            if (isFieldSet(c0585a)) {
                Object zaD = zaD(c0585a, getFieldValue(c0585a));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (zaD == null) {
                    sb.append("null");
                } else {
                    switch (c0585a.d) {
                        case 8:
                            sb.append("\"");
                            sb.append(Base64.encodeToString((byte[]) zaD, 0));
                            sb.append("\"");
                            continue;
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            sb.append("\"");
                            sb.append(Base64.encodeToString((byte[]) zaD, 10));
                            sb.append("\"");
                            continue;
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            AbstractC0614a.e(sb, (HashMap) zaD);
                            continue;
                        default:
                            if (c0585a.f5271c) {
                                ArrayList arrayList = (ArrayList) zaD;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    if (i3 > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i3);
                                    if (obj != null) {
                                        b(sb, c0585a, obj);
                                    }
                                }
                                sb.append("]");
                                break;
                            } else {
                                b(sb, c0585a, zaD);
                                continue;
                            }
                    }
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }

    public final void zaA(C0585a c0585a, String str) {
        if (c0585a.f5278m != null) {
            a(c0585a, str);
        } else {
            setStringInternal(c0585a, c0585a.f5273f, str);
        }
    }

    public final void zaB(C0585a c0585a, Map map) {
        if (c0585a.f5278m != null) {
            a(c0585a, map);
        } else {
            setStringMapInternal(c0585a, c0585a.f5273f, map);
        }
    }

    public final void zaC(C0585a c0585a, ArrayList arrayList) {
        if (c0585a.f5278m != null) {
            a(c0585a, arrayList);
        } else {
            setStringsInternal(c0585a, c0585a.f5273f, arrayList);
        }
    }

    public final void zaa(C0585a c0585a, BigDecimal bigDecimal) {
        if (c0585a.f5278m != null) {
            a(c0585a, bigDecimal);
        } else {
            zab(c0585a, c0585a.f5273f, bigDecimal);
        }
    }

    public void zab(C0585a c0585a, String str, BigDecimal bigDecimal) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    public final void zac(C0585a c0585a, ArrayList arrayList) {
        if (c0585a.f5278m != null) {
            a(c0585a, arrayList);
        } else {
            zad(c0585a, c0585a.f5273f, arrayList);
        }
    }

    public void zad(C0585a c0585a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    public final void zae(C0585a c0585a, BigInteger bigInteger) {
        if (c0585a.f5278m != null) {
            a(c0585a, bigInteger);
        } else {
            zaf(c0585a, c0585a.f5273f, bigInteger);
        }
    }

    public void zaf(C0585a c0585a, String str, BigInteger bigInteger) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    public final void zag(C0585a c0585a, ArrayList arrayList) {
        if (c0585a.f5278m != null) {
            a(c0585a, arrayList);
        } else {
            zah(c0585a, c0585a.f5273f, arrayList);
        }
    }

    public void zah(C0585a c0585a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    public final void zai(C0585a c0585a, boolean z3) {
        if (c0585a.f5278m != null) {
            a(c0585a, Boolean.valueOf(z3));
        } else {
            setBooleanInternal(c0585a, c0585a.f5273f, z3);
        }
    }

    public final void zaj(C0585a c0585a, ArrayList arrayList) {
        if (c0585a.f5278m != null) {
            a(c0585a, arrayList);
        } else {
            zak(c0585a, c0585a.f5273f, arrayList);
        }
    }

    public void zak(C0585a c0585a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    public final void zal(C0585a c0585a, byte[] bArr) {
        if (c0585a.f5278m != null) {
            a(c0585a, bArr);
        } else {
            setDecodedBytesInternal(c0585a, c0585a.f5273f, bArr);
        }
    }

    public final void zam(C0585a c0585a, double d) {
        if (c0585a.f5278m != null) {
            a(c0585a, Double.valueOf(d));
        } else {
            zan(c0585a, c0585a.f5273f, d);
        }
    }

    public void zan(C0585a c0585a, String str, double d) {
        throw new UnsupportedOperationException("Double not supported");
    }

    public final void zao(C0585a c0585a, ArrayList arrayList) {
        if (c0585a.f5278m != null) {
            a(c0585a, arrayList);
        } else {
            zap(c0585a, c0585a.f5273f, arrayList);
        }
    }

    public void zap(C0585a c0585a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Double list not supported");
    }

    public final void zaq(C0585a c0585a, float f3) {
        if (c0585a.f5278m != null) {
            a(c0585a, Float.valueOf(f3));
        } else {
            zar(c0585a, c0585a.f5273f, f3);
        }
    }

    public void zar(C0585a c0585a, String str, float f3) {
        throw new UnsupportedOperationException("Float not supported");
    }

    public final void zas(C0585a c0585a, ArrayList arrayList) {
        if (c0585a.f5278m != null) {
            a(c0585a, arrayList);
        } else {
            zat(c0585a, c0585a.f5273f, arrayList);
        }
    }

    public void zat(C0585a c0585a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    public final void zau(C0585a c0585a, int i3) {
        if (c0585a.f5278m != null) {
            a(c0585a, Integer.valueOf(i3));
        } else {
            setIntegerInternal(c0585a, c0585a.f5273f, i3);
        }
    }

    public final void zav(C0585a c0585a, ArrayList arrayList) {
        if (c0585a.f5278m != null) {
            a(c0585a, arrayList);
        } else {
            zaw(c0585a, c0585a.f5273f, arrayList);
        }
    }

    public void zaw(C0585a c0585a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    public final void zax(C0585a c0585a, long j3) {
        if (c0585a.f5278m != null) {
            a(c0585a, Long.valueOf(j3));
        } else {
            setLongInternal(c0585a, c0585a.f5273f, j3);
        }
    }

    public final void zay(C0585a c0585a, ArrayList arrayList) {
        if (c0585a.f5278m != null) {
            a(c0585a, arrayList);
        } else {
            zaz(c0585a, c0585a.f5273f, arrayList);
        }
    }

    public void zaz(C0585a c0585a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Long list not supported");
    }
}
