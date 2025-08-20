package F0;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import n1.C;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class n implements Map, Serializable {

    /* renamed from: i  reason: collision with root package name */
    public static final n f584i = new n(null, new Object[0], 0);

    /* renamed from: a  reason: collision with root package name */
    public transient k f585a;

    /* renamed from: b  reason: collision with root package name */
    public transient l f586b;

    /* renamed from: c  reason: collision with root package name */
    public transient m f587c;
    public final transient Object d;

    /* renamed from: e  reason: collision with root package name */
    public final transient Object[] f588e;

    /* renamed from: f  reason: collision with root package name */
    public final transient int f589f;

    public n(Object obj, Object[] objArr, int i3) {
        this.d = obj;
        this.f588e = objArr;
        this.f589f = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.lang.Object[]] */
    public static n a(HashMap hashMap) {
        int i3;
        short[] sArr;
        char c3;
        byte[] bArr;
        n nVar;
        int size;
        Set<Map.Entry> entrySet = hashMap.entrySet();
        boolean z3 = entrySet instanceof Collection;
        if (z3) {
            i3 = entrySet.size();
        } else {
            i3 = 4;
        }
        int i4 = i3 * 2;
        Object[] objArr = new Object[i4];
        if (z3 && (size = entrySet.size() * 2) > i4) {
            objArr = Arrays.copyOf(objArr, b.b(i4, size));
        }
        int i5 = 0;
        for (Map.Entry entry : entrySet) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i6 = i5 + 1;
            int i7 = i6 * 2;
            if (i7 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b.b(objArr.length, i7));
            }
            if (key != null) {
                if (value != null) {
                    int i8 = i5 * 2;
                    objArr[i8] = key;
                    objArr[i8 + 1] = value;
                    i5 = i6;
                } else {
                    throw new NullPointerException("null value in entry: " + key + "=null");
                }
            } else {
                throw new NullPointerException("null key in entry: null=" + value);
            }
        }
        f fVar = null;
        if (i5 == 0) {
            nVar = f584i;
        } else if (i5 == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            nVar = new n(null, objArr, 1);
        } else {
            AbstractC0832d.i(i5, objArr.length >> 1);
            int l3 = g.l(i5);
            if (i5 == 1) {
                Objects.requireNonNull(objArr[0]);
                Objects.requireNonNull(objArr[1]);
                bArr = null;
                c3 = 2;
            } else {
                int i9 = l3 - 1;
                char c4 = 65535;
                if (l3 <= 128) {
                    bArr = new byte[l3];
                    Arrays.fill(bArr, (byte) -1);
                    f fVar2 = null;
                    int i10 = 0;
                    for (int i11 = 0; i11 < i5; i11++) {
                        int i12 = i11 * 2;
                        int i13 = i10 * 2;
                        Object obj = objArr[i12];
                        Objects.requireNonNull(obj);
                        Object obj2 = objArr[i12 ^ 1];
                        Objects.requireNonNull(obj2);
                        int V2 = AbstractC0708h.V(obj.hashCode());
                        while (true) {
                            int i14 = V2 & i9;
                            int i15 = bArr[i14] & 255;
                            if (i15 == 255) {
                                bArr[i14] = (byte) i13;
                                if (i10 < i11) {
                                    objArr[i13] = obj;
                                    objArr[i13 ^ 1] = obj2;
                                }
                                i10++;
                            } else if (obj.equals(objArr[i15])) {
                                int i16 = i15 ^ 1;
                                Object obj3 = objArr[i16];
                                Objects.requireNonNull(obj3);
                                fVar2 = new f(obj, obj2, obj3);
                                objArr[i16] = obj2;
                                break;
                            } else {
                                V2 = i14 + 1;
                            }
                        }
                    }
                    if (i10 != i5) {
                        sArr = new Object[]{bArr, Integer.valueOf(i10), fVar2};
                        bArr = sArr;
                    }
                    c3 = 2;
                } else {
                    if (l3 <= 32768) {
                        sArr = new short[l3];
                        Arrays.fill(sArr, (short) -1);
                        int i17 = 0;
                        f fVar3 = null;
                        for (int i18 = 0; i18 < i5; i18++) {
                            int i19 = i18 * 2;
                            int i20 = i17 * 2;
                            Object obj4 = objArr[i19];
                            Objects.requireNonNull(obj4);
                            Object obj5 = objArr[i19 ^ 1];
                            Objects.requireNonNull(obj5);
                            int V3 = AbstractC0708h.V(obj4.hashCode());
                            while (true) {
                                int i21 = V3 & i9;
                                int i22 = sArr[i21] & 65535;
                                if (i22 == 65535) {
                                    sArr[i21] = (short) i20;
                                    if (i17 < i18) {
                                        objArr[i20] = obj4;
                                        objArr[i20 ^ 1] = obj5;
                                    }
                                    i17++;
                                } else if (obj4.equals(objArr[i22])) {
                                    int i23 = i22 ^ 1;
                                    Object obj6 = objArr[i23];
                                    Objects.requireNonNull(obj6);
                                    fVar3 = new f(obj4, obj5, obj6);
                                    objArr[i23] = obj5;
                                    break;
                                } else {
                                    V3 = i21 + 1;
                                }
                            }
                        }
                        if (i17 != i5) {
                            bArr = new Object[]{sArr, Integer.valueOf(i17), fVar3};
                            c3 = 2;
                        }
                    } else {
                        sArr = new int[l3];
                        Arrays.fill((int[]) sArr, -1);
                        int i24 = 0;
                        int i25 = 0;
                        f fVar4 = null;
                        while (i24 < i5) {
                            int i26 = i24 * 2;
                            int i27 = i25 * 2;
                            Object obj7 = objArr[i26];
                            Objects.requireNonNull(obj7);
                            Object obj8 = objArr[i26 ^ 1];
                            Objects.requireNonNull(obj8);
                            int V4 = AbstractC0708h.V(obj7.hashCode());
                            while (true) {
                                int i28 = V4 & i9;
                                ?? r15 = sArr[i28];
                                if (r15 == c4) {
                                    sArr[i28] = i27;
                                    if (i25 < i24) {
                                        objArr[i27] = obj7;
                                        objArr[i27 ^ 1] = obj8;
                                    }
                                    i25++;
                                } else if (obj7.equals(objArr[r15])) {
                                    int i29 = r15 ^ 1;
                                    Object obj9 = objArr[i29];
                                    Objects.requireNonNull(obj9);
                                    fVar4 = new f(obj7, obj8, obj9);
                                    objArr[i29] = obj8;
                                    break;
                                } else {
                                    V4 = i28 + 1;
                                    c4 = 65535;
                                }
                            }
                            i24++;
                            c4 = 65535;
                        }
                        if (i25 != i5) {
                            c3 = 2;
                            bArr = new Object[]{sArr, Integer.valueOf(i25), fVar4};
                        }
                    }
                    bArr = sArr;
                    c3 = 2;
                }
            }
            if (bArr instanceof Object[]) {
                ?? r5 = (Object[]) bArr;
                fVar = (f) r5[c3];
                ?? r12 = r5[0];
                i5 = ((Integer) r5[1]).intValue();
                objArr = Arrays.copyOf(objArr, i5 * 2);
                bArr = r12;
            } else {
                fVar = null;
            }
            nVar = new n(bArr, objArr, i5);
        }
        if (fVar == null) {
            return nVar;
        }
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj10 = fVar.f569a;
        sb.append(obj10);
        sb.append("=");
        sb.append(fVar.f570b);
        sb.append(" and ");
        sb.append(obj10);
        sb.append("=");
        sb.append(fVar.f571c);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        m mVar = this.f587c;
        if (mVar == null) {
            mVar = new m(this.f588e, 1, this.f589f);
            this.f587c = mVar;
        }
        return mVar.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        k kVar = this.f585a;
        if (kVar == null) {
            k kVar2 = new k(this, this.f588e, this.f589f);
            this.f585a = kVar2;
            return kVar2;
        }
        return kVar;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return ((g) entrySet()).equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f A[RETURN] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L6
        L3:
            r9 = r0
            goto L9c
        L6:
            r1 = 1
            java.lang.Object[] r2 = r8.f588e
            int r3 = r8.f589f
            if (r3 != r1) goto L20
            r3 = 0
            r3 = r2[r3]
            java.util.Objects.requireNonNull(r3)
            boolean r9 = r3.equals(r9)
            if (r9 == 0) goto L3
            r9 = r2[r1]
            java.util.Objects.requireNonNull(r9)
            goto L9c
        L20:
            java.lang.Object r3 = r8.d
            if (r3 != 0) goto L25
            goto L3
        L25:
            boolean r4 = r3 instanceof byte[]
            if (r4 == 0) goto L50
            r4 = r3
            byte[] r4 = (byte[]) r4
            int r3 = r4.length
            int r5 = r3 + (-1)
            int r3 = r9.hashCode()
            int r3 = p0.AbstractC0708h.V(r3)
        L37:
            r3 = r3 & r5
            r6 = r4[r3]
            r7 = 255(0xff, float:3.57E-43)
            r6 = r6 & r7
            if (r6 != r7) goto L40
            goto L3
        L40:
            r7 = r2[r6]
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L4d
            r9 = r6 ^ 1
            r9 = r2[r9]
            goto L9c
        L4d:
            int r3 = r3 + 1
            goto L37
        L50:
            boolean r4 = r3 instanceof short[]
            if (r4 == 0) goto L7c
            r4 = r3
            short[] r4 = (short[]) r4
            int r3 = r4.length
            int r5 = r3 + (-1)
            int r3 = r9.hashCode()
            int r3 = p0.AbstractC0708h.V(r3)
        L62:
            r3 = r3 & r5
            short r6 = r4[r3]
            r7 = 65535(0xffff, float:9.1834E-41)
            r6 = r6 & r7
            if (r6 != r7) goto L6c
            goto L3
        L6c:
            r7 = r2[r6]
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L79
            r9 = r6 ^ 1
            r9 = r2[r9]
            goto L9c
        L79:
            int r3 = r3 + 1
            goto L62
        L7c:
            int[] r3 = (int[]) r3
            int r4 = r3.length
            int r4 = r4 - r1
            int r5 = r9.hashCode()
            int r5 = p0.AbstractC0708h.V(r5)
        L88:
            r5 = r5 & r4
            r6 = r3[r5]
            r7 = -1
            if (r6 != r7) goto L90
            goto L3
        L90:
            r7 = r2[r6]
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto La0
            r9 = r6 ^ 1
            r9 = r2[r9]
        L9c:
            if (r9 != 0) goto L9f
            return r0
        L9f:
            return r9
        La0:
            int r5 = r5 + 1
            goto L88
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.n.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 != null) {
            return obj3;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int i3;
        k kVar = this.f585a;
        if (kVar == null) {
            kVar = new k(this, this.f588e, this.f589f);
            this.f585a = kVar;
        }
        int i4 = 0;
        for (Object obj : kVar) {
            if (obj != null) {
                i3 = obj.hashCode();
            } else {
                i3 = 0;
            }
            i4 = ~(~(i4 + i3));
        }
        return i4;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        l lVar = this.f586b;
        if (lVar == null) {
            l lVar2 = new l(this, new m(this.f588e, 0, this.f589f));
            this.f586b = lVar2;
            return lVar2;
        }
        return lVar;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f589f;
    }

    public final String toString() {
        int i3 = this.f589f;
        C.h(i3, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(i3 * 8, 1073741824L));
        sb.append('{');
        Iterator it = ((k) entrySet()).iterator();
        boolean z3 = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!z3) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z3 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        m mVar = this.f587c;
        if (mVar == null) {
            m mVar2 = new m(this.f588e, 1, this.f589f);
            this.f587c = mVar2;
            return mVar2;
        }
        return mVar;
    }
}
