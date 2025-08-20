package e1;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
/* renamed from: e1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC0548b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4775a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0549c f4776b;

    public /* synthetic */ CallableC0548b(C0549c c0549c, int i3) {
        this.f4775a = i3;
        this.f4776b = c0549c;
    }

    private final Object a() {
        String byteArrayOutputStream;
        C0549c c0549c = this.f4776b;
        synchronized (c0549c) {
            try {
                C0554h c0554h = (C0554h) c0549c.f4777a.get();
                ArrayList c3 = c0554h.c();
                c0554h.b();
                JSONArray jSONArray = new JSONArray();
                for (int i3 = 0; i3 < c3.size(); i3++) {
                    C0547a c0547a = (C0547a) c3.get(i3);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", c0547a.f4773a);
                    jSONObject.put("dates", new JSONArray((Collection) c0547a.f4774b));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                gZIPOutputStream.close();
                base64OutputStream.close();
                byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
            } catch (Throwable th) {
                throw th;
            }
        }
        return byteArrayOutputStream;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f4775a) {
            case 0:
                return a();
            default:
                C0549c c0549c = this.f4776b;
                synchronized (c0549c) {
                    ((C0554h) c0549c.f4777a.get()).k(((j1.b) c0549c.f4779c.get()).a(), System.currentTimeMillis());
                }
                return null;
        }
    }
}
