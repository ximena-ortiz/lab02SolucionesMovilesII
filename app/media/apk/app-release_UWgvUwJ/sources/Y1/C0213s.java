package Y1;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import x0.AbstractC0832d;
/* renamed from: Y1.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0213s {

    /* renamed from: c  reason: collision with root package name */
    public static final E0.d f2562c = new E0.d(String.valueOf(','), 0);
    public static final C0213s d = new C0213s(C0204i.f2486b, false, new C0213s(new C0204i(2), true, new C0213s()));

    /* renamed from: a  reason: collision with root package name */
    public final Map f2563a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f2564b;

    public C0213s(InterfaceC0205j interfaceC0205j, boolean z3, C0213s c0213s) {
        String e3 = interfaceC0205j.e();
        AbstractC0832d.d("Comma is currently not allowed in message encoding", !e3.contains(","));
        int size = c0213s.f2563a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(c0213s.f2563a.containsKey(interfaceC0205j.e()) ? size : size + 1);
        for (r rVar : c0213s.f2563a.values()) {
            String e4 = rVar.f2557a.e();
            if (!e4.equals(e3)) {
                linkedHashMap.put(e4, new r(rVar.f2557a, rVar.f2558b));
            }
        }
        linkedHashMap.put(e3, new r(interfaceC0205j, z3));
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.f2563a = unmodifiableMap;
        HashSet hashSet = new HashSet(unmodifiableMap.size());
        for (Map.Entry entry : unmodifiableMap.entrySet()) {
            if (((r) entry.getValue()).f2558b) {
                hashSet.add((String) entry.getKey());
            }
        }
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        E0.d dVar = f2562c;
        dVar.getClass();
        Iterator it = unmodifiableSet.iterator();
        StringBuilder sb = new StringBuilder();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) dVar.f489b);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
            this.f2564b = sb.toString().getBytes(Charset.forName("US-ASCII"));
        } catch (IOException e5) {
            throw new AssertionError(e5);
        }
    }

    public C0213s() {
        this.f2563a = new LinkedHashMap(0);
        this.f2564b = new byte[0];
    }
}
