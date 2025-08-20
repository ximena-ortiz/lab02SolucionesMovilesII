package j0;

import B2.C0031w;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseArray;
import com.google.android.gms.common.internal.F;
import i0.C0578a;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import l0.AbstractC0614a;
import n1.H0;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import y.V;
/* renamed from: j0.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0588d extends AbstractC0587c {
    public static final Parcelable.Creator<C0588d> CREATOR = new d0.c(12);

    /* renamed from: a  reason: collision with root package name */
    public final int f5279a;

    /* renamed from: b  reason: collision with root package name */
    public final Parcel f5280b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5281c;
    public final C0592h d;

    /* renamed from: e  reason: collision with root package name */
    public final String f5282e;

    /* renamed from: f  reason: collision with root package name */
    public int f5283f;

    /* renamed from: i  reason: collision with root package name */
    public int f5284i;

    public C0588d(int i3, Parcel parcel, C0592h c0592h) {
        String str;
        this.f5279a = i3;
        F.h(parcel);
        this.f5280b = parcel;
        this.f5281c = 2;
        this.d = c0592h;
        if (c0592h == null) {
            str = null;
        } else {
            str = c0592h.f5293c;
        }
        this.f5282e = str;
        this.f5283f = 2;
    }

    public static void e(StringBuilder sb, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((C0585a) entry.getValue()).f5274i, entry);
        }
        sb.append('{');
        int Y2 = AbstractC0708h.Y(parcel);
        boolean z3 = false;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get((char) readInt);
            if (entry2 != null) {
                if (z3) {
                    sb.append(",");
                }
                C0585a c0585a = (C0585a) entry2.getValue();
                sb.append("\"");
                sb.append((String) entry2.getKey());
                sb.append("\":");
                C0578a c0578a = c0585a.f5278m;
                BigInteger bigInteger = null;
                BigInteger bigInteger2 = null;
                Parcel[] parcelArr = null;
                boolean[] zArr = null;
                BigDecimal[] bigDecimalArr = null;
                double[] dArr = null;
                float[] fArr = null;
                long[] jArr = null;
                BigInteger[] bigIntegerArr = null;
                Parcel obtain = null;
                String str = null;
                String str2 = null;
                int i3 = c0585a.d;
                if (c0578a != null) {
                    switch (i3) {
                        case 0:
                            g(sb, c0585a, AbstractC0586b.zaD(c0585a, Integer.valueOf(AbstractC0708h.M(readInt, parcel))));
                            break;
                        case 1:
                            int Q2 = AbstractC0708h.Q(readInt, parcel);
                            int dataPosition = parcel.dataPosition();
                            if (Q2 != 0) {
                                byte[] createByteArray = parcel.createByteArray();
                                parcel.setDataPosition(dataPosition + Q2);
                                bigInteger2 = new BigInteger(createByteArray);
                            }
                            g(sb, c0585a, AbstractC0586b.zaD(c0585a, bigInteger2));
                            break;
                        case 2:
                            g(sb, c0585a, AbstractC0586b.zaD(c0585a, Long.valueOf(AbstractC0708h.O(readInt, parcel))));
                            break;
                        case 3:
                            g(sb, c0585a, AbstractC0586b.zaD(c0585a, Float.valueOf(AbstractC0708h.J(readInt, parcel))));
                            break;
                        case 4:
                            g(sb, c0585a, AbstractC0586b.zaD(c0585a, Double.valueOf(AbstractC0708h.H(readInt, parcel))));
                            break;
                        case 5:
                            g(sb, c0585a, AbstractC0586b.zaD(c0585a, AbstractC0708h.g(readInt, parcel)));
                            break;
                        case 6:
                            g(sb, c0585a, AbstractC0586b.zaD(c0585a, Boolean.valueOf(AbstractC0708h.F(readInt, parcel))));
                            break;
                        case 7:
                            g(sb, c0585a, AbstractC0586b.zaD(c0585a, AbstractC0708h.l(readInt, parcel)));
                            break;
                        case 8:
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            g(sb, c0585a, AbstractC0586b.zaD(c0585a, AbstractC0708h.i(readInt, parcel)));
                            break;
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            Bundle h3 = AbstractC0708h.h(readInt, parcel);
                            HashMap hashMap = new HashMap();
                            for (String str3 : h3.keySet()) {
                                String string = h3.getString(str3);
                                F.h(string);
                                hashMap.put(str3, string);
                            }
                            g(sb, c0585a, AbstractC0586b.zaD(c0585a, hashMap));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException(V.d(i3, "Unknown field out type = "));
                    }
                } else {
                    boolean z4 = c0585a.f5272e;
                    String str4 = c0585a.f5276k;
                    if (z4) {
                        sb.append("[");
                        switch (i3) {
                            case 0:
                                int[] j3 = AbstractC0708h.j(readInt, parcel);
                                int length = j3.length;
                                for (int i4 = 0; i4 < length; i4++) {
                                    if (i4 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(j3[i4]);
                                }
                                break;
                            case 1:
                                int Q3 = AbstractC0708h.Q(readInt, parcel);
                                int dataPosition2 = parcel.dataPosition();
                                if (Q3 != 0) {
                                    int readInt2 = parcel.readInt();
                                    bigIntegerArr = new BigInteger[readInt2];
                                    for (int i5 = 0; i5 < readInt2; i5++) {
                                        bigIntegerArr[i5] = new BigInteger(parcel.createByteArray());
                                    }
                                    parcel.setDataPosition(dataPosition2 + Q3);
                                }
                                int length2 = bigIntegerArr.length;
                                for (int i6 = 0; i6 < length2; i6++) {
                                    if (i6 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(bigIntegerArr[i6]);
                                }
                                break;
                            case 2:
                                int Q4 = AbstractC0708h.Q(readInt, parcel);
                                int dataPosition3 = parcel.dataPosition();
                                if (Q4 != 0) {
                                    jArr = parcel.createLongArray();
                                    parcel.setDataPosition(dataPosition3 + Q4);
                                }
                                int length3 = jArr.length;
                                for (int i7 = 0; i7 < length3; i7++) {
                                    if (i7 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(jArr[i7]);
                                }
                                break;
                            case 3:
                                int Q5 = AbstractC0708h.Q(readInt, parcel);
                                int dataPosition4 = parcel.dataPosition();
                                if (Q5 != 0) {
                                    fArr = parcel.createFloatArray();
                                    parcel.setDataPosition(dataPosition4 + Q5);
                                }
                                int length4 = fArr.length;
                                for (int i8 = 0; i8 < length4; i8++) {
                                    if (i8 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(fArr[i8]);
                                }
                                break;
                            case 4:
                                int Q6 = AbstractC0708h.Q(readInt, parcel);
                                int dataPosition5 = parcel.dataPosition();
                                if (Q6 != 0) {
                                    dArr = parcel.createDoubleArray();
                                    parcel.setDataPosition(dataPosition5 + Q6);
                                }
                                int length5 = dArr.length;
                                for (int i9 = 0; i9 < length5; i9++) {
                                    if (i9 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(dArr[i9]);
                                }
                                break;
                            case 5:
                                int Q7 = AbstractC0708h.Q(readInt, parcel);
                                int dataPosition6 = parcel.dataPosition();
                                if (Q7 != 0) {
                                    int readInt3 = parcel.readInt();
                                    bigDecimalArr = new BigDecimal[readInt3];
                                    for (int i10 = 0; i10 < readInt3; i10++) {
                                        byte[] createByteArray2 = parcel.createByteArray();
                                        bigDecimalArr[i10] = new BigDecimal(new BigInteger(createByteArray2), parcel.readInt());
                                    }
                                    parcel.setDataPosition(dataPosition6 + Q7);
                                }
                                int length6 = bigDecimalArr.length;
                                for (int i11 = 0; i11 < length6; i11++) {
                                    if (i11 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(bigDecimalArr[i11]);
                                }
                                break;
                            case 6:
                                int Q8 = AbstractC0708h.Q(readInt, parcel);
                                int dataPosition7 = parcel.dataPosition();
                                if (Q8 != 0) {
                                    zArr = parcel.createBooleanArray();
                                    parcel.setDataPosition(dataPosition7 + Q8);
                                }
                                int length7 = zArr.length;
                                for (int i12 = 0; i12 < length7; i12++) {
                                    if (i12 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(zArr[i12]);
                                }
                                break;
                            case 7:
                                String[] m3 = AbstractC0708h.m(readInt, parcel);
                                int length8 = m3.length;
                                for (int i13 = 0; i13 < length8; i13++) {
                                    if (i13 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append("\"");
                                    sb.append(m3[i13]);
                                    sb.append("\"");
                                }
                                break;
                            case 8:
                            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            case 11:
                                int Q9 = AbstractC0708h.Q(readInt, parcel);
                                int dataPosition8 = parcel.dataPosition();
                                if (Q9 != 0) {
                                    int readInt4 = parcel.readInt();
                                    Parcel[] parcelArr2 = new Parcel[readInt4];
                                    for (int i14 = 0; i14 < readInt4; i14++) {
                                        int readInt5 = parcel.readInt();
                                        if (readInt5 != 0) {
                                            int dataPosition9 = parcel.dataPosition();
                                            Parcel obtain2 = Parcel.obtain();
                                            obtain2.appendFrom(parcel, dataPosition9, readInt5);
                                            parcelArr2[i14] = obtain2;
                                            parcel.setDataPosition(dataPosition9 + readInt5);
                                        } else {
                                            parcelArr2[i14] = null;
                                        }
                                    }
                                    parcel.setDataPosition(dataPosition8 + Q9);
                                    parcelArr = parcelArr2;
                                }
                                int length9 = parcelArr.length;
                                for (int i15 = 0; i15 < length9; i15++) {
                                    if (i15 > 0) {
                                        sb.append(",");
                                    }
                                    parcelArr[i15].setDataPosition(0);
                                    F.h(str4);
                                    F.h(c0585a.f5277l);
                                    Map map2 = (Map) c0585a.f5277l.f5292b.get(str4);
                                    F.h(map2);
                                    e(sb, map2, parcelArr[i15]);
                                }
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out.");
                        }
                        sb.append("]");
                    } else {
                        switch (i3) {
                            case 0:
                                sb.append(AbstractC0708h.M(readInt, parcel));
                                break;
                            case 1:
                                int Q10 = AbstractC0708h.Q(readInt, parcel);
                                int dataPosition10 = parcel.dataPosition();
                                if (Q10 != 0) {
                                    byte[] createByteArray3 = parcel.createByteArray();
                                    parcel.setDataPosition(dataPosition10 + Q10);
                                    bigInteger = new BigInteger(createByteArray3);
                                }
                                sb.append(bigInteger);
                                break;
                            case 2:
                                sb.append(AbstractC0708h.O(readInt, parcel));
                                break;
                            case 3:
                                sb.append(AbstractC0708h.J(readInt, parcel));
                                break;
                            case 4:
                                sb.append(AbstractC0708h.H(readInt, parcel));
                                break;
                            case 5:
                                sb.append(AbstractC0708h.g(readInt, parcel));
                                break;
                            case 6:
                                sb.append(AbstractC0708h.F(readInt, parcel));
                                break;
                            case 7:
                                String l3 = AbstractC0708h.l(readInt, parcel);
                                sb.append("\"");
                                sb.append(l0.b.a(l3));
                                sb.append("\"");
                                break;
                            case 8:
                                byte[] i16 = AbstractC0708h.i(readInt, parcel);
                                sb.append("\"");
                                if (i16 != null) {
                                    str2 = Base64.encodeToString(i16, 0);
                                }
                                sb.append(str2);
                                sb.append("\"");
                                break;
                            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                byte[] i17 = AbstractC0708h.i(readInt, parcel);
                                sb.append("\"");
                                if (i17 != null) {
                                    str = Base64.encodeToString(i17, 10);
                                }
                                sb.append(str);
                                sb.append("\"");
                                break;
                            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                Bundle h4 = AbstractC0708h.h(readInt, parcel);
                                Set<String> keySet = h4.keySet();
                                sb.append("{");
                                boolean z5 = true;
                                for (String str5 : keySet) {
                                    if (!z5) {
                                        sb.append(",");
                                    }
                                    sb.append("\"");
                                    sb.append(str5);
                                    sb.append("\":\"");
                                    sb.append(l0.b.a(h4.getString(str5)));
                                    sb.append("\"");
                                    z5 = false;
                                }
                                sb.append("}");
                                break;
                            case 11:
                                int Q11 = AbstractC0708h.Q(readInt, parcel);
                                int dataPosition11 = parcel.dataPosition();
                                if (Q11 != 0) {
                                    obtain = Parcel.obtain();
                                    obtain.appendFrom(parcel, dataPosition11, Q11);
                                    parcel.setDataPosition(dataPosition11 + Q11);
                                }
                                obtain.setDataPosition(0);
                                F.h(str4);
                                F.h(c0585a.f5277l);
                                Map map3 = (Map) c0585a.f5277l.f5292b.get(str4);
                                F.h(map3);
                                e(sb, map3, obtain);
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out");
                        }
                    }
                }
                z3 = true;
            }
        }
        if (parcel.dataPosition() == Y2) {
            sb.append('}');
            return;
        }
        throw new C0031w(V.d(Y2, "Overread allowed size end="), parcel);
    }

    public static final void f(StringBuilder sb, int i3, Object obj) {
        String str = null;
        switch (i3) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                F.h(obj);
                sb.append(l0.b.a(obj.toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                byte[] bArr = (byte[]) obj;
                if (bArr != null) {
                    str = Base64.encodeToString(bArr, 0);
                }
                sb.append(str);
                sb.append("\"");
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                sb.append("\"");
                byte[] bArr2 = (byte[]) obj;
                if (bArr2 != null) {
                    str = Base64.encodeToString(bArr2, 10);
                }
                sb.append(str);
                sb.append("\"");
                return;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                F.h(obj);
                AbstractC0614a.e(sb, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException(V.d(i3, "Unknown type = "));
        }
    }

    public static final void g(StringBuilder sb, C0585a c0585a, Object obj) {
        boolean z3 = c0585a.f5271c;
        int i3 = c0585a.f5270b;
        if (z3) {
            ArrayList arrayList = (ArrayList) obj;
            sb.append("[");
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 != 0) {
                    sb.append(",");
                }
                f(sb, i3, arrayList.get(i4));
            }
            sb.append("]");
            return;
        }
        f(sb, i3, obj);
    }

    @Override // j0.AbstractC0586b
    public final void addConcreteTypeArrayInternal(C0585a c0585a, String str, ArrayList arrayList) {
        d(c0585a);
        ArrayList arrayList2 = new ArrayList();
        F.h(arrayList);
        arrayList.size();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(((C0588d) ((AbstractC0586b) arrayList.get(i3))).c());
        }
        int i4 = c0585a.f5274i;
        Parcel parcel = this.f5280b;
        int H2 = AbstractC0822g.H(i4, parcel);
        int size2 = arrayList2.size();
        parcel.writeInt(size2);
        for (int i5 = 0; i5 < size2; i5++) {
            Parcel parcel2 = (Parcel) arrayList2.get(i5);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        AbstractC0822g.L(H2, parcel);
    }

    @Override // j0.AbstractC0586b
    public final void addConcreteTypeInternal(C0585a c0585a, String str, AbstractC0586b abstractC0586b) {
        d(c0585a);
        Parcel c3 = ((C0588d) abstractC0586b).c();
        Parcel parcel = this.f5280b;
        int i3 = c0585a.f5274i;
        if (c3 == null) {
            AbstractC0822g.N(parcel, i3, 0);
            return;
        }
        int H2 = AbstractC0822g.H(i3, parcel);
        parcel.appendFrom(c3, 0, c3.dataSize());
        AbstractC0822g.L(H2, parcel);
    }

    public final Parcel c() {
        int i3 = this.f5283f;
        Parcel parcel = this.f5280b;
        if (i3 != 0) {
            if (i3 == 1) {
                AbstractC0822g.L(this.f5284i, parcel);
                this.f5283f = 2;
            }
        } else {
            int H2 = AbstractC0822g.H(20293, parcel);
            this.f5284i = H2;
            AbstractC0822g.L(H2, parcel);
            this.f5283f = 2;
        }
        return parcel;
    }

    public final void d(C0585a c0585a) {
        if (c0585a.f5274i != -1) {
            Parcel parcel = this.f5280b;
            if (parcel != null) {
                int i3 = this.f5283f;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return;
                    }
                    throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
                }
                this.f5284i = AbstractC0822g.H(20293, parcel);
                this.f5283f = 1;
                return;
            }
            throw new IllegalStateException("Internal Parcel object is null.");
        }
        throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
    }

    @Override // j0.AbstractC0586b
    public final Map getFieldMappings() {
        C0592h c0592h = this.d;
        if (c0592h == null) {
            return null;
        }
        String str = this.f5282e;
        F.h(str);
        return (Map) c0592h.f5292b.get(str);
    }

    @Override // j0.AbstractC0587c, j0.AbstractC0586b
    public final Object getValueObject(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // j0.AbstractC0587c, j0.AbstractC0586b
    public final boolean isPrimitiveFieldSet(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // j0.AbstractC0586b
    public final void setBooleanInternal(C0585a c0585a, String str, boolean z3) {
        d(c0585a);
        Parcel parcel = this.f5280b;
        AbstractC0822g.N(parcel, c0585a.f5274i, 4);
        parcel.writeInt(z3 ? 1 : 0);
    }

    @Override // j0.AbstractC0586b
    public final void setDecodedBytesInternal(C0585a c0585a, String str, byte[] bArr) {
        d(c0585a);
        AbstractC0822g.t(this.f5280b, c0585a.f5274i, bArr, true);
    }

    @Override // j0.AbstractC0586b
    public final void setIntegerInternal(C0585a c0585a, String str, int i3) {
        d(c0585a);
        Parcel parcel = this.f5280b;
        AbstractC0822g.N(parcel, c0585a.f5274i, 4);
        parcel.writeInt(i3);
    }

    @Override // j0.AbstractC0586b
    public final void setLongInternal(C0585a c0585a, String str, long j3) {
        d(c0585a);
        Parcel parcel = this.f5280b;
        AbstractC0822g.N(parcel, c0585a.f5274i, 8);
        parcel.writeLong(j3);
    }

    @Override // j0.AbstractC0586b
    public final void setStringInternal(C0585a c0585a, String str, String str2) {
        d(c0585a);
        AbstractC0822g.C(this.f5280b, c0585a.f5274i, str2, true);
    }

    @Override // j0.AbstractC0586b
    public final void setStringMapInternal(C0585a c0585a, String str, Map map) {
        d(c0585a);
        Bundle bundle = new Bundle();
        F.h(map);
        for (String str2 : map.keySet()) {
            bundle.putString(str2, (String) map.get(str2));
        }
        AbstractC0822g.s(this.f5280b, c0585a.f5274i, bundle, true);
    }

    @Override // j0.AbstractC0586b
    public final void setStringsInternal(C0585a c0585a, String str, ArrayList arrayList) {
        d(c0585a);
        F.h(arrayList);
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i3 = 0; i3 < size; i3++) {
            strArr[i3] = (String) arrayList.get(i3);
        }
        AbstractC0822g.D(this.f5280b, c0585a.f5274i, strArr, true);
    }

    @Override // j0.AbstractC0586b
    public final String toString() {
        C0592h c0592h = this.d;
        F.i(c0592h, "Cannot convert to JSON on client side.");
        Parcel c3 = c();
        c3.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        String str = this.f5282e;
        F.h(str);
        Map map = (Map) c0592h.f5292b.get(str);
        F.h(map);
        e(sb, map, c3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        C0592h c0592h;
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5279a);
        Parcel c3 = c();
        if (c3 != null) {
            int H3 = AbstractC0822g.H(2, parcel);
            parcel.appendFrom(c3, 0, c3.dataSize());
            AbstractC0822g.L(H3, parcel);
        }
        if (this.f5281c != 0) {
            c0592h = this.d;
        } else {
            c0592h = null;
        }
        AbstractC0822g.B(parcel, 3, c0592h, i3, false);
        AbstractC0822g.L(H2, parcel);
    }

    @Override // j0.AbstractC0586b
    public final void zab(C0585a c0585a, String str, BigDecimal bigDecimal) {
        d(c0585a);
        Parcel parcel = this.f5280b;
        int i3 = c0585a.f5274i;
        if (bigDecimal == null) {
            AbstractC0822g.N(parcel, i3, 0);
            return;
        }
        int H2 = AbstractC0822g.H(i3, parcel);
        parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
        parcel.writeInt(bigDecimal.scale());
        AbstractC0822g.L(H2, parcel);
    }

    @Override // j0.AbstractC0586b
    public final void zad(C0585a c0585a, String str, ArrayList arrayList) {
        d(c0585a);
        F.h(arrayList);
        int size = arrayList.size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i3 = 0; i3 < size; i3++) {
            bigDecimalArr[i3] = (BigDecimal) arrayList.get(i3);
        }
        int i4 = c0585a.f5274i;
        Parcel parcel = this.f5280b;
        int H2 = AbstractC0822g.H(i4, parcel);
        parcel.writeInt(size);
        for (int i5 = 0; i5 < size; i5++) {
            parcel.writeByteArray(bigDecimalArr[i5].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i5].scale());
        }
        AbstractC0822g.L(H2, parcel);
    }

    @Override // j0.AbstractC0586b
    public final void zaf(C0585a c0585a, String str, BigInteger bigInteger) {
        d(c0585a);
        Parcel parcel = this.f5280b;
        int i3 = c0585a.f5274i;
        if (bigInteger == null) {
            AbstractC0822g.N(parcel, i3, 0);
            return;
        }
        int H2 = AbstractC0822g.H(i3, parcel);
        parcel.writeByteArray(bigInteger.toByteArray());
        AbstractC0822g.L(H2, parcel);
    }

    @Override // j0.AbstractC0586b
    public final void zah(C0585a c0585a, String str, ArrayList arrayList) {
        d(c0585a);
        F.h(arrayList);
        int size = arrayList.size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i3 = 0; i3 < size; i3++) {
            bigIntegerArr[i3] = (BigInteger) arrayList.get(i3);
        }
        int i4 = c0585a.f5274i;
        Parcel parcel = this.f5280b;
        int H2 = AbstractC0822g.H(i4, parcel);
        parcel.writeInt(size);
        for (int i5 = 0; i5 < size; i5++) {
            parcel.writeByteArray(bigIntegerArr[i5].toByteArray());
        }
        AbstractC0822g.L(H2, parcel);
    }

    @Override // j0.AbstractC0586b
    public final void zak(C0585a c0585a, String str, ArrayList arrayList) {
        d(c0585a);
        F.h(arrayList);
        int size = arrayList.size();
        boolean[] zArr = new boolean[size];
        for (int i3 = 0; i3 < size; i3++) {
            zArr[i3] = ((Boolean) arrayList.get(i3)).booleanValue();
        }
        int i4 = c0585a.f5274i;
        Parcel parcel = this.f5280b;
        int H2 = AbstractC0822g.H(i4, parcel);
        parcel.writeBooleanArray(zArr);
        AbstractC0822g.L(H2, parcel);
    }

    @Override // j0.AbstractC0586b
    public final void zan(C0585a c0585a, String str, double d) {
        d(c0585a);
        Parcel parcel = this.f5280b;
        AbstractC0822g.N(parcel, c0585a.f5274i, 8);
        parcel.writeDouble(d);
    }

    @Override // j0.AbstractC0586b
    public final void zap(C0585a c0585a, String str, ArrayList arrayList) {
        d(c0585a);
        F.h(arrayList);
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i3 = 0; i3 < size; i3++) {
            dArr[i3] = ((Double) arrayList.get(i3)).doubleValue();
        }
        int i4 = c0585a.f5274i;
        Parcel parcel = this.f5280b;
        int H2 = AbstractC0822g.H(i4, parcel);
        parcel.writeDoubleArray(dArr);
        AbstractC0822g.L(H2, parcel);
    }

    @Override // j0.AbstractC0586b
    public final void zar(C0585a c0585a, String str, float f3) {
        d(c0585a);
        Parcel parcel = this.f5280b;
        AbstractC0822g.N(parcel, c0585a.f5274i, 4);
        parcel.writeFloat(f3);
    }

    @Override // j0.AbstractC0586b
    public final void zat(C0585a c0585a, String str, ArrayList arrayList) {
        d(c0585a);
        F.h(arrayList);
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i3 = 0; i3 < size; i3++) {
            fArr[i3] = ((Float) arrayList.get(i3)).floatValue();
        }
        int i4 = c0585a.f5274i;
        Parcel parcel = this.f5280b;
        int H2 = AbstractC0822g.H(i4, parcel);
        parcel.writeFloatArray(fArr);
        AbstractC0822g.L(H2, parcel);
    }

    @Override // j0.AbstractC0586b
    public final void zaw(C0585a c0585a, String str, ArrayList arrayList) {
        d(c0585a);
        F.h(arrayList);
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = ((Integer) arrayList.get(i3)).intValue();
        }
        AbstractC0822g.y(this.f5280b, c0585a.f5274i, iArr, true);
    }

    @Override // j0.AbstractC0586b
    public final void zaz(C0585a c0585a, String str, ArrayList arrayList) {
        d(c0585a);
        F.h(arrayList);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i3 = 0; i3 < size; i3++) {
            jArr[i3] = ((Long) arrayList.get(i3)).longValue();
        }
        int i4 = c0585a.f5274i;
        Parcel parcel = this.f5280b;
        int H2 = AbstractC0822g.H(i4, parcel);
        parcel.writeLongArray(jArr);
        AbstractC0822g.L(H2, parcel);
    }
}
