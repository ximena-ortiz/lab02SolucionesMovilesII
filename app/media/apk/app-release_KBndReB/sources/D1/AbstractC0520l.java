package d1;

import T0.AbstractC0126y;
import T0.C0109g;
import T0.C0116n;
import T0.L;
import T0.i0;
import W0.z;
import android.net.Uri;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import y.V;
/* renamed from: d1.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0520l {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap f4664a = new ConcurrentHashMap();

    public static void a(String str, boolean z3) {
        if (z3) {
            return;
        }
        throw new RuntimeException("Hard assert failed: ".concat(str));
    }

    public static Object b(Object obj, C0519k c0519k) {
        Object obj2;
        Object b3;
        int i3 = c0519k.f4661a;
        if (i3 <= 500) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof Number) {
                if (!(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Double) && !(obj instanceof Float)) {
                    String simpleName = obj.getClass().getSimpleName();
                    throw c(c0519k, "Numbers of type " + simpleName + " are not supported, please use an int, long, float or double");
                }
                return obj;
            } else if (obj instanceof String) {
                return obj;
            } else {
                if (obj instanceof Boolean) {
                    return obj;
                }
                if (!(obj instanceof Character)) {
                    if (obj instanceof Map) {
                        HashMap hashMap = new HashMap();
                        for (Map.Entry entry : ((Map) obj).entrySet()) {
                            Object key = entry.getKey();
                            if (key instanceof String) {
                                String str = (String) key;
                                hashMap.put(str, b(entry.getValue(), new C0519k(c0519k, str, i3 + 1)));
                            } else {
                                throw c(c0519k, "Maps with non-string keys are not supported");
                            }
                        }
                        return hashMap;
                    } else if (obj instanceof Collection) {
                        if (obj instanceof List) {
                            List list = (List) obj;
                            ArrayList arrayList = new ArrayList(list.size());
                            for (int i4 = 0; i4 < list.size(); i4++) {
                                arrayList.add(b(list.get(i4), new C0519k(c0519k, z.e("[", i4, "]"), i3 + 1)));
                            }
                            return arrayList;
                        }
                        throw c(c0519k, "Serializing Collections is not supported, please use Lists instead");
                    } else if (!obj.getClass().isArray()) {
                        if (obj instanceof Enum) {
                            String name = ((Enum) obj).name();
                            try {
                                Field field = obj.getClass().getField(name);
                                String b4 = C0518j.b(field);
                                if (b4 == null) {
                                    return field.getName();
                                }
                                return b4;
                            } catch (NoSuchFieldException unused) {
                                return name;
                            }
                        } else if (!(obj instanceof Date) && !(obj instanceof J0.q) && !(obj instanceof L) && !(obj instanceof C0109g) && !(obj instanceof C0116n) && !(obj instanceof AbstractC0126y) && !(obj instanceof i0)) {
                            if (!(obj instanceof Uri) && !(obj instanceof URI) && !(obj instanceof URL)) {
                                Class<?> cls = obj.getClass();
                                ConcurrentHashMap concurrentHashMap = f4664a;
                                C0518j c0518j = (C0518j) concurrentHashMap.get(cls);
                                if (c0518j == null) {
                                    c0518j = new C0518j(cls);
                                    concurrentHashMap.put(cls, c0518j);
                                }
                                Class<?> cls2 = obj.getClass();
                                Class cls3 = c0518j.f4655a;
                                if (cls3.isAssignableFrom(cls2)) {
                                    HashMap hashMap2 = new HashMap();
                                    for (String str2 : c0518j.f4656b.values()) {
                                        if (!c0518j.f4660g.contains(str2)) {
                                            HashMap hashMap3 = c0518j.f4657c;
                                            if (hashMap3.containsKey(str2)) {
                                                try {
                                                    obj2 = ((Method) hashMap3.get(str2)).invoke(obj, null);
                                                } catch (IllegalAccessException e3) {
                                                    throw new RuntimeException(e3);
                                                } catch (InvocationTargetException e4) {
                                                    throw new RuntimeException(e4);
                                                }
                                            } else {
                                                Field field2 = (Field) c0518j.f4658e.get(str2);
                                                if (field2 != null) {
                                                    try {
                                                        obj2 = field2.get(obj);
                                                    } catch (IllegalAccessException e5) {
                                                        throw new RuntimeException(e5);
                                                    }
                                                } else {
                                                    throw new IllegalStateException(V.e("Bean property without field or getter: ", str2));
                                                }
                                            }
                                            if (c0518j.f4659f.contains(str2) && obj2 == null) {
                                                b3 = AbstractC0126y.f1686b;
                                            } else {
                                                b3 = b(obj2, new C0519k(c0519k, str2, i3 + 1));
                                            }
                                            hashMap2.put(str2, b3);
                                        }
                                    }
                                    return hashMap2;
                                }
                                throw new IllegalArgumentException("Can't serialize object of class " + obj.getClass() + " with BeanMapper for class " + cls3);
                            }
                            return obj.toString();
                        } else {
                            return obj;
                        }
                    } else {
                        throw c(c0519k, "Serializing Arrays is not supported, please use Lists instead");
                    }
                }
                throw c(c0519k, "Characters are not supported, please use Strings");
            }
        }
        throw c(c0519k, "Exceeded maximum depth of 500, which likely indicates there's an object cycle");
    }

    public static IllegalArgumentException c(C0519k c0519k, String str) {
        String concat = "Could not serialize object. ".concat(str);
        if (c0519k.f4661a > 0) {
            concat = concat + " (found in field '" + c0519k.toString() + "')";
        }
        return new IllegalArgumentException(concat);
    }
}
