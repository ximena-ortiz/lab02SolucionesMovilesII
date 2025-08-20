package G;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.example.ubicacion_amigos.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class a {
    public static volatile a d;

    /* renamed from: e  reason: collision with root package name */
    public static final Object f606e = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final Context f609c;

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f608b = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f607a = new HashMap();

    public a(Context context) {
        this.f609c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (d == null) {
            synchronized (f606e) {
                try {
                    if (d == null) {
                        d = new a(context);
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f609c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f608b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e3) {
                throw new RuntimeException(e3);
            }
        }
    }

    public final void b(Class cls, HashSet hashSet) {
        if (AbstractC0822g.m()) {
            try {
                Trace.beginSection(AbstractC0822g.r(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!hashSet.contains(cls)) {
            HashMap hashMap = this.f607a;
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                b bVar = (b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a3 = bVar.a();
                if (!a3.isEmpty()) {
                    for (Class cls2 : a3) {
                        if (!hashMap.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                Object b3 = bVar.b(this.f609c);
                hashSet.remove(cls);
                hashMap.put(cls, b3);
            } else {
                hashMap.get(cls);
            }
            Trace.endSection();
            return;
        }
        String name = cls.getName();
        throw new IllegalStateException("Cannot initialize " + name + ". Cycle detected.");
    }
}
