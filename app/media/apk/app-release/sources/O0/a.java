package O0;

import T0.G;
import T0.H;
import W1.C0173z;
import Y0.C0176c;
import Y0.InterfaceC0179f;
import Y0.K;
import Y0.O;
import Y0.x;
import a1.AbstractC0230h;
import a1.C0231i;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import c1.C0390h;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0480l;
import com.google.protobuf.F0;
import com.google.protobuf.Q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import n1.C;
import n1.K0;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class a implements x {

    /* renamed from: a  reason: collision with root package name */
    public int f1202a;

    /* renamed from: b  reason: collision with root package name */
    public Object f1203b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1204c;
    public Object d;

    /* renamed from: e  reason: collision with root package name */
    public Object f1205e;

    /* renamed from: f  reason: collision with root package name */
    public Object f1206f;

    public a(Class cls, Class[] clsArr) {
        this.f1203b = null;
        HashSet hashSet = new HashSet();
        this.f1204c = hashSet;
        this.d = new HashSet();
        this.f1202a = 0;
        this.f1205e = new HashSet();
        hashSet.add(r.a(cls));
        for (Class cls2 : clsArr) {
            AbstractC0708h.d(cls2, "Null interface");
            ((HashSet) this.f1204c).add(r.a(cls2));
        }
    }

    @Override // Y0.x
    public AbstractC0482m a() {
        return (AbstractC0482m) this.f1206f;
    }

    @Override // Y0.x
    public void b() {
        O o3 = (O) this.f1204c;
        A1.b p02 = o3.p0("SELECT batch_id FROM mutations WHERE uid = ? LIMIT 1");
        String str = (String) this.f1203b;
        p02.F(str);
        Cursor k02 = p02.k0();
        try {
            boolean moveToFirst = k02.moveToFirst();
            k02.close();
            if (moveToFirst) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            A1.b p03 = o3.p0("SELECT path FROM document_mutations WHERE uid = ?");
            p03.F(str);
            k02 = p03.k0();
            while (k02.moveToNext()) {
                try {
                    arrayList.add(C.m(k02.getString(0)));
                } finally {
                }
            }
            k02.close();
            AbstractC0708h.B("Document leak -- detected dangling mutation references when queue is empty. Dangling keys: %s", arrayList.isEmpty(), arrayList);
        } finally {
        }
    }

    @Override // Y0.x
    public C0231i c(J0.q qVar, ArrayList arrayList, List list) {
        int i3 = this.f1202a;
        this.f1202a = i3 + 1;
        C0231i c0231i = new C0231i(i3, qVar, arrayList, list);
        D1.i iVar = (D1.i) this.d;
        iVar.getClass();
        b1.j F3 = b1.k.F();
        F3.d();
        b1.k.v((b1.k) F3.f4420b, c0231i.f2699a);
        C0173z c0173z = (C0173z) iVar.f393b;
        F0 P2 = C0173z.P(c0231i.f2700b);
        F3.d();
        b1.k.y((b1.k) F3.f4420b, P2);
        Iterator it = c0231i.f2701c.iterator();
        while (it.hasNext()) {
            K0 M = c0173z.M((AbstractC0230h) it.next());
            F3.d();
            b1.k.w((b1.k) F3.f4420b, M);
        }
        for (AbstractC0230h abstractC0230h : c0231i.d) {
            K0 M3 = c0173z.M(abstractC0230h);
            F3.d();
            b1.k.x((b1.k) F3.f4420b, M3);
        }
        Integer valueOf = Integer.valueOf(i3);
        byte[] d = ((b1.k) F3.b()).d();
        String str = (String) this.f1203b;
        Object[] objArr = {str, valueOf, d};
        O o3 = (O) this.f1204c;
        o3.o0("INSERT INTO mutations (uid, batch_id, mutations) VALUES (?, ?, ?)", objArr);
        HashSet hashSet = new HashSet();
        SQLiteStatement compileStatement = o3.f2303k.compileStatement("INSERT INTO document_mutations (uid, path, batch_id) VALUES (?, ?, ?)");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Z0.h hVar = ((AbstractC0230h) it2.next()).f2696a;
            if (hashSet.add(hVar)) {
                compileStatement.clearBindings();
                O.l0(compileStatement, new Object[]{str, C.p(hVar.f2648a), Integer.valueOf(i3)});
                compileStatement.executeUpdateDelete();
                ((InterfaceC0179f) this.f1205e).u(hVar.d());
            }
        }
        return c0231i;
    }

    @Override // Y0.x
    public C0231i d(int i3) {
        A1.b p02 = ((O) this.f1204c).p0("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id >= ? ORDER BY batch_id ASC LIMIT 1");
        p02.F(1000000, (String) this.f1203b, Integer.valueOf(i3 + 1));
        Cursor k02 = p02.k0();
        try {
            if (k02.moveToFirst()) {
                C0231i n3 = n(k02.getBlob(1), k02.getInt(0));
                k02.close();
                return n3;
            }
            k02.close();
            return null;
        } catch (Throwable th) {
            if (k02 != null) {
                try {
                    k02.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // Y0.x
    public int e() {
        Integer num;
        A1.b p02 = ((O) this.f1204c).p0("SELECT IFNULL(MAX(batch_id), ?) FROM mutations WHERE uid = ?");
        p02.F(-1, (String) this.f1203b);
        Cursor k02 = p02.k0();
        try {
            if (k02.moveToFirst()) {
                num = Integer.valueOf(k02.getInt(0));
                k02.close();
            } else {
                k02.close();
                num = null;
            }
            return num.intValue();
        } catch (Throwable th) {
            if (k02 != null) {
                try {
                    k02.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // Y0.x
    public void f(C0231i c0231i) {
        boolean z3;
        O o3 = (O) this.f1204c;
        SQLiteStatement compileStatement = o3.f2303k.compileStatement("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
        SQLiteStatement compileStatement2 = o3.f2303k.compileStatement("DELETE FROM document_mutations WHERE uid = ? AND path = ? AND batch_id = ?");
        int i3 = c0231i.f2699a;
        Integer valueOf = Integer.valueOf(i3);
        String str = (String) this.f1203b;
        compileStatement.clearBindings();
        O.l0(compileStatement, new Object[]{str, valueOf});
        if (compileStatement.executeUpdateDelete() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Mutation batch (%s, %d) did not exist", z3, str, Integer.valueOf(c0231i.f2699a));
        for (AbstractC0230h abstractC0230h : c0231i.d) {
            Z0.h hVar = abstractC0230h.f2696a;
            compileStatement2.clearBindings();
            O.l0(compileStatement2, new Object[]{str, C.p(hVar.f2648a), Integer.valueOf(i3)});
            compileStatement2.executeUpdateDelete();
            o3.f2301i.a(hVar);
        }
    }

    @Override // Y0.x
    public void g(AbstractC0482m abstractC0482m) {
        abstractC0482m.getClass();
        this.f1206f = abstractC0482m;
        q();
    }

    @Override // Y0.x
    public List h() {
        ArrayList arrayList = new ArrayList();
        A1.b p02 = ((O) this.f1204c).p0("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? ORDER BY batch_id ASC");
        p02.F(1000000, (String) this.f1203b);
        Cursor k02 = p02.k0();
        while (k02.moveToNext()) {
            try {
                arrayList.add(n(k02.getBlob(1), k02.getInt(0)));
            } catch (Throwable th) {
                if (k02 != null) {
                    try {
                        k02.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        k02.close();
        return arrayList;
    }

    @Override // Y0.x
    public ArrayList i(Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(C.p(((Z0.h) it.next()).f2648a));
        }
        a aVar = new a((O) this.f1204c, "SELECT DISTINCT dm.batch_id, SUBSTR(m.mutations, 1, ?) FROM document_mutations dm, mutations m WHERE dm.uid = ? AND dm.path IN (", Arrays.asList(1000000, (String) this.f1203b), arrayList, ") AND dm.uid = m.uid AND dm.batch_id = m.batch_id ORDER BY dm.batch_id");
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        while (((Iterator) aVar.f1206f).hasNext()) {
            aVar.p().O(new K(this, hashSet, arrayList2, 0));
        }
        if (aVar.f1202a > 1) {
            Collections.sort(arrayList2, new C0176c(4));
        }
        return arrayList2;
    }

    @Override // Y0.x
    public C0231i j(int i3) {
        A1.b p02 = ((O) this.f1204c).p0("SELECT SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id = ?");
        p02.F(1000000, (String) this.f1203b, Integer.valueOf(i3));
        Cursor k02 = p02.k0();
        try {
            if (k02.moveToFirst()) {
                C0231i n3 = n(k02.getBlob(0), i3);
                k02.close();
                return n3;
            }
            k02.close();
            return null;
        } catch (Throwable th) {
            if (k02 != null) {
                try {
                    k02.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // Y0.x
    public void k(C0231i c0231i, AbstractC0482m abstractC0482m) {
        abstractC0482m.getClass();
        this.f1206f = abstractC0482m;
        q();
    }

    public void l(j jVar) {
        if (!((HashSet) this.f1204c).contains(jVar.f1227a)) {
            ((HashSet) this.d).add(jVar);
            return;
        }
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }

    public b m() {
        if (((e) this.f1206f) != null) {
            return new b((String) this.f1203b, new HashSet((HashSet) this.f1204c), new HashSet((HashSet) this.d), this.f1202a, (e) this.f1206f, (HashSet) this.f1205e);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public C0231i n(byte[] bArr, int i3) {
        AbstractC0482m g3;
        try {
            int length = bArr.length;
            D1.i iVar = (D1.i) this.d;
            if (length < 1000000) {
                return iVar.k(b1.k.H(bArr));
            }
            ArrayList arrayList = new ArrayList();
            C0480l c0480l = AbstractC0482m.f4525b;
            arrayList.add(AbstractC0482m.k(bArr, 0, bArr.length));
            boolean z3 = true;
            while (z3) {
                A1.b p02 = ((O) this.f1204c).p0("SELECT SUBSTR(mutations, ?, ?) FROM mutations WHERE uid = ? AND batch_id = ?");
                p02.F(Integer.valueOf((arrayList.size() * 1000000) + 1), 1000000, (String) this.f1203b, Integer.valueOf(i3));
                Cursor k02 = p02.k0();
                if (k02.moveToFirst()) {
                    byte[] blob = k02.getBlob(0);
                    C0480l c0480l2 = AbstractC0482m.f4525b;
                    arrayList.add(AbstractC0482m.k(blob, 0, blob.length));
                    if (blob.length < 1000000) {
                        z3 = false;
                    }
                }
                k02.close();
            }
            int size = arrayList.size();
            if (size == 0) {
                g3 = AbstractC0482m.f4525b;
            } else {
                g3 = AbstractC0482m.g(arrayList.iterator(), size);
            }
            return iVar.k(b1.k.G(g3));
        } catch (Q e3) {
            AbstractC0708h.r("MutationBatch failed to parse: %s", e3);
            throw null;
        }
    }

    public void o(Task task) {
        G g3;
        if (this.f1202a > 0) {
            Exception exception = task.getException();
            if ((exception instanceof H) && ((g3 = ((H) exception).f1600a) == G.ABORTED || g3 == G.ALREADY_EXISTS || g3 == G.FAILED_PRECONDITION || !C0390h.a(g3))) {
                this.f1202a--;
                ((d1.n) this.f1205e).a(new G1.b(this, 3));
                return;
            }
        }
        ((TaskCompletionSource) this.f1206f).setException(task.getException());
    }

    public A1.b p() {
        this.f1202a++;
        List list = (List) this.f1205e;
        ArrayList arrayList = new ArrayList(list);
        int i3 = 0;
        while (true) {
            Iterator it = (Iterator) this.f1206f;
            if (!it.hasNext() || i3 >= 900 - list.size()) {
                break;
            }
            arrayList.add(it.next());
            i3++;
        }
        Object[] array = arrayList.toArray();
        A1.b p02 = ((O) this.f1204c).p0(((String) this.f1203b) + ((Object) d1.r.i("?", array.length, ", ")) + ((String) this.d));
        p02.F(array);
        return p02;
    }

    public void q() {
        ((O) this.f1204c).o0("INSERT OR REPLACE INTO mutation_queues (uid, last_acknowledged_batch_id, last_stream_token) VALUES (?, ?, ?)", (String) this.f1203b, -1, ((AbstractC0482m) this.f1206f).u());
    }

    @Override // Y0.x
    public void start() {
        Cursor k02;
        ArrayList arrayList = new ArrayList();
        O o3 = (O) this.f1204c;
        Cursor k03 = o3.p0("SELECT uid FROM mutation_queues").k0();
        while (k03.moveToNext()) {
            try {
                arrayList.add(k03.getString(0));
            } finally {
                if (k03 != null) {
                    try {
                        k03.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                }
            }
        }
        k03.close();
        this.f1202a = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            A1.b p02 = o3.p0("SELECT MAX(batch_id) FROM mutations WHERE uid = ?");
            p02.F((String) it.next());
            k02 = p02.k0();
            while (k02.moveToNext()) {
                try {
                    this.f1202a = Math.max(this.f1202a, k02.getInt(0));
                } finally {
                }
            }
            k02.close();
        }
        this.f1202a++;
        A1.b p03 = o3.p0("SELECT last_stream_token FROM mutation_queues WHERE uid = ?");
        p03.F((String) this.f1203b);
        k02 = p03.k0();
        try {
            if (k02.moveToFirst()) {
                byte[] blob = k02.getBlob(0);
                C0480l c0480l = AbstractC0482m.f4525b;
                this.f1206f = AbstractC0482m.k(blob, 0, blob.length);
                k02.close();
                return;
            }
            k02.close();
            q();
        } finally {
        }
    }

    public a(O o3, String str, List list, ArrayList arrayList, String str2) {
        this.f1202a = 0;
        this.f1204c = o3;
        this.f1203b = str;
        this.f1205e = list;
        this.d = str2;
        this.f1206f = arrayList.iterator();
    }
}
