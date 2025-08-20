package M1;

import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class k implements l, n {

    /* renamed from: a  reason: collision with root package name */
    public static final k f1054a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final k f1055b = new Object();

    @Override // M1.n
    public ByteBuffer a(B.d dVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", (String) dVar.f59b);
            jSONObject.put("args", AbstractC0708h.Z(dVar.f60c));
            Object Z2 = AbstractC0708h.Z(jSONObject);
            if (Z2 instanceof String) {
                t tVar = t.f1062b;
                String quote = JSONObject.quote((String) Z2);
                tVar.getClass();
                return t.d(quote);
            }
            t tVar2 = t.f1062b;
            String obj = Z2.toString();
            tVar2.getClass();
            return t.d(obj);
        } catch (JSONException e3) {
            throw new IllegalArgumentException("Invalid JSON", e3);
        }
    }

    @Override // M1.l
    public Object b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            t.f1062b.getClass();
            JSONTokener jSONTokener = new JSONTokener(t.a(byteBuffer));
            Object nextValue = jSONTokener.nextValue();
            if (!jSONTokener.more()) {
                return nextValue;
            }
            throw new IllegalArgumentException("Invalid JSON");
        } catch (JSONException e3) {
            throw new IllegalArgumentException("Invalid JSON", e3);
        }
    }

    @Override // M1.l
    public ByteBuffer c(Object obj) {
        if (obj == null) {
            return null;
        }
        Object Z2 = AbstractC0708h.Z(obj);
        if (Z2 instanceof String) {
            t tVar = t.f1062b;
            String quote = JSONObject.quote((String) Z2);
            tVar.getClass();
            return t.d(quote);
        }
        t tVar2 = t.f1062b;
        String obj2 = Z2.toString();
        tVar2.getClass();
        return t.d(obj2);
    }

    @Override // M1.n
    public ByteBuffer d(Object obj) {
        JSONArray put = new JSONArray().put(AbstractC0708h.Z(obj));
        if (put == null) {
            return null;
        }
        Object Z2 = AbstractC0708h.Z(put);
        if (Z2 instanceof String) {
            t tVar = t.f1062b;
            String quote = JSONObject.quote((String) Z2);
            tVar.getClass();
            return t.d(quote);
        }
        t tVar2 = t.f1062b;
        String obj2 = Z2.toString();
        tVar2.getClass();
        return t.d(obj2);
    }

    @Override // M1.n
    public B.d e(ByteBuffer byteBuffer) {
        Object nextValue;
        Object obj = null;
        if (byteBuffer == null) {
            nextValue = null;
        } else {
            try {
                try {
                    t.f1062b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(t.a(byteBuffer));
                    nextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e3) {
                    throw new IllegalArgumentException("Invalid JSON", e3);
                }
            } catch (JSONException e4) {
                throw new IllegalArgumentException("Invalid JSON", e4);
            }
        }
        if (nextValue instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) nextValue;
            Object obj2 = jSONObject.get("method");
            Object opt = jSONObject.opt("args");
            if (opt != JSONObject.NULL) {
                obj = opt;
            }
            if (obj2 instanceof String) {
                return new B.d(18, (String) obj2, obj);
            }
        }
        throw new IllegalArgumentException("Invalid method call: " + nextValue);
    }

    @Override // M1.n
    public Object f(ByteBuffer byteBuffer) {
        Object nextValue;
        Object obj = null;
        if (byteBuffer == null) {
            nextValue = null;
        } else {
            try {
                try {
                    t.f1062b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(t.a(byteBuffer));
                    nextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e3) {
                    throw new IllegalArgumentException("Invalid JSON", e3);
                }
            } catch (JSONException e4) {
                throw new IllegalArgumentException("Invalid JSON", e4);
            }
        }
        if (nextValue instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) nextValue;
            if (jSONArray.length() == 1) {
                Object opt = jSONArray.opt(0);
                if (opt == JSONObject.NULL) {
                    return null;
                }
                return opt;
            } else if (jSONArray.length() == 3) {
                Object obj2 = jSONArray.get(0);
                Object opt2 = jSONArray.opt(1);
                Object obj3 = JSONObject.NULL;
                if (opt2 == obj3) {
                    opt2 = null;
                }
                Object opt3 = jSONArray.opt(2);
                if (opt3 != obj3) {
                    obj = opt3;
                }
                if ((obj2 instanceof String) && (opt2 == null || (opt2 instanceof String))) {
                    throw new j(obj, (String) obj2, (String) opt2);
                }
            }
        }
        throw new IllegalArgumentException("Invalid envelope: " + nextValue);
    }

    @Override // M1.n
    public ByteBuffer g(String str, String str2) {
        JSONArray put = new JSONArray().put("error").put(AbstractC0708h.Z(str)).put(JSONObject.NULL).put(AbstractC0708h.Z(str2));
        if (put == null) {
            return null;
        }
        Object Z2 = AbstractC0708h.Z(put);
        if (Z2 instanceof String) {
            t tVar = t.f1062b;
            String quote = JSONObject.quote((String) Z2);
            tVar.getClass();
            return t.d(quote);
        }
        t tVar2 = t.f1062b;
        String obj = Z2.toString();
        tVar2.getClass();
        return t.d(obj);
    }

    @Override // M1.n
    public ByteBuffer h(Object obj, String str, String str2) {
        JSONArray put = new JSONArray().put(str).put(AbstractC0708h.Z(str2)).put(AbstractC0708h.Z(obj));
        if (put == null) {
            return null;
        }
        Object Z2 = AbstractC0708h.Z(put);
        if (Z2 instanceof String) {
            t tVar = t.f1062b;
            String quote = JSONObject.quote((String) Z2);
            tVar.getClass();
            return t.d(quote);
        }
        t tVar2 = t.f1062b;
        String obj2 = Z2.toString();
        tVar2.getClass();
        return t.d(obj2);
    }
}
