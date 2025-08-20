package V0;

import W0.A;
import W0.C;
import W0.C0130c;
import Z0.j;
import Z0.k;
import Z0.l;
import Z0.m;
import Z0.n;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import n1.G0;
import n1.H0;
import org.json.JSONArray;
import org.json.JSONObject;
import x0.AbstractC0832d;
import y.V;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: f  reason: collision with root package name */
    public static final Charset f1745f = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final B.d f1746a;

    /* renamed from: b  reason: collision with root package name */
    public final ByteArrayInputStream f1747b;

    /* renamed from: c  reason: collision with root package name */
    public e f1748c;
    public final ByteBuffer d;

    /* renamed from: e  reason: collision with root package name */
    public long f1749e;

    public f(B.d dVar, ByteArrayInputStream byteArrayInputStream) {
        this.f1746a = dVar;
        this.f1747b = byteArrayInputStream;
        new InputStreamReader(byteArrayInputStream);
        ByteBuffer allocate = ByteBuffer.allocate(1024);
        this.d = allocate;
        allocate.flip();
    }

    public final void a(String str) {
        this.f1747b.close();
        throw new IllegalArgumentException(V.e("Invalid bundle: ", str));
    }

    public final boolean b() {
        boolean z3;
        ByteBuffer byteBuffer = this.d;
        byteBuffer.compact();
        int read = this.f1747b.read(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
        if (read > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            byteBuffer.position(byteBuffer.position() + read);
        }
        byteBuffer.flip();
        return z3;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [V0.b, java.lang.Object] */
    public final c c() {
        ByteBuffer byteBuffer;
        int i3;
        String charBuffer;
        c cVar;
        String str;
        m mVar;
        boolean z3;
        C0130c c0130c;
        C0130c c0130c2;
        int optInt;
        int i4;
        int i5;
        do {
            byteBuffer = this.d;
            byteBuffer.mark();
            i3 = 0;
            while (true) {
                try {
                    if (i3 < byteBuffer.remaining()) {
                        if (byteBuffer.get() == 123) {
                            break;
                        }
                        i3++;
                    } else {
                        byteBuffer.reset();
                        i3 = -1;
                        break;
                    }
                } finally {
                    byteBuffer.reset();
                }
            }
            if (i3 != -1) {
                break;
            }
        } while (b());
        int remaining = byteBuffer.remaining();
        Charset charset = f1745f;
        if (remaining == 0) {
            charBuffer = null;
        } else if (i3 != -1) {
            byte[] bArr = new byte[i3];
            byteBuffer.get(bArr);
            charBuffer = charset.decode(ByteBuffer.wrap(bArr)).toString();
        } else {
            a("Reached the end of bundle when a length string is expected.");
            throw null;
        }
        if (charBuffer == null) {
            return null;
        }
        int parseInt = Integer.parseInt(charBuffer);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i6 = parseInt;
        while (i6 > 0) {
            if (byteBuffer.remaining() == 0 && !b()) {
                a("Reached the end of bundle when more data was expected.");
                throw null;
            }
            int min = Math.min(i6, byteBuffer.remaining());
            byteArrayOutputStream.write(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), min);
            byteBuffer.position(byteBuffer.position() + min);
            i6 -= min;
        }
        String byteArrayOutputStream2 = byteArrayOutputStream.toString(charset.name());
        this.f1749e += charBuffer.getBytes(charset).length + parseInt;
        JSONObject jSONObject = new JSONObject(byteArrayOutputStream2);
        boolean has = jSONObject.has("metadata");
        B.d dVar = this.f1746a;
        if (has) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("metadata");
            dVar.getClass();
            e eVar = new e(jSONObject2.getString("id"), jSONObject2.getInt("version"), new n(dVar.q(jSONObject2.get("createTime"))), jSONObject2.getInt("totalDocuments"), jSONObject2.getLong("totalBytes"));
            AbstractC0832d.s(1, "BundleElement", "BundleMetadata element loaded", new Object[0]);
            return eVar;
        }
        if (jSONObject.has("namedQuery")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("namedQuery");
            dVar.getClass();
            String string = jSONObject3.getString("name");
            JSONObject jSONObject4 = jSONObject3.getJSONObject("bundledQuery");
            JSONObject jSONObject5 = jSONObject4.getJSONObject("structuredQuery");
            if (!jSONObject5.has("select")) {
                m o3 = dVar.o(jSONObject4.getString("parent"));
                JSONArray jSONArray = jSONObject5.getJSONArray("from");
                if (jSONArray.length() == 1) {
                    JSONObject jSONObject6 = jSONArray.getJSONObject(0);
                    if (jSONObject6.optBoolean("allDescendants", false)) {
                        mVar = o3;
                        str = jSONObject6.getString("collectionId");
                    } else {
                        str = null;
                        mVar = (m) o3.b(jSONObject6.getString("collectionId"));
                    }
                    JSONObject optJSONObject = jSONObject5.optJSONObject("where");
                    ArrayList arrayList = new ArrayList();
                    if (optJSONObject != null) {
                        dVar.m(arrayList, optJSONObject);
                    }
                    JSONArray optJSONArray = jSONObject5.optJSONArray("orderBy");
                    ArrayList arrayList2 = new ArrayList();
                    if (optJSONArray != null) {
                        int i7 = 0;
                        while (i7 < optJSONArray.length()) {
                            JSONObject jSONObject7 = optJSONArray.getJSONObject(i7);
                            JSONArray jSONArray2 = optJSONArray;
                            j l3 = j.l(jSONObject7.getJSONObject("field").getString("fieldPath"));
                            ArrayList arrayList3 = arrayList;
                            if (jSONObject7.optString("direction", "ASCENDING").equals("ASCENDING")) {
                                i5 = 1;
                            } else {
                                i5 = 2;
                            }
                            arrayList2.add(new A(i5, l3));
                            i7++;
                            optJSONArray = jSONArray2;
                            arrayList = arrayList3;
                        }
                    }
                    ArrayList arrayList4 = arrayList;
                    JSONObject optJSONObject2 = jSONObject5.optJSONObject("startAt");
                    if (optJSONObject2 != null) {
                        z3 = false;
                        c0130c = new C0130c(dVar.p(optJSONObject2), optJSONObject2.optBoolean("before", false));
                    } else {
                        z3 = false;
                        c0130c = null;
                    }
                    JSONObject optJSONObject3 = jSONObject5.optJSONObject("endAt");
                    if (optJSONObject3 != null) {
                        c0130c2 = new C0130c(dVar.p(optJSONObject3), !optJSONObject3.optBoolean("before", z3));
                    } else {
                        c0130c2 = null;
                    }
                    if (!jSONObject5.has("offset")) {
                        JSONObject optJSONObject4 = jSONObject5.optJSONObject("limit");
                        if (optJSONObject4 != null) {
                            optInt = optJSONObject4.optInt("value", -1);
                        } else {
                            optInt = jSONObject5.optInt("limit", -1);
                        }
                        String optString = jSONObject4.optString("limitType", "FIRST");
                        if (optString.equals("FIRST")) {
                            i4 = 1;
                        } else if (optString.equals("LAST")) {
                            i4 = 2;
                        } else {
                            throw new IllegalArgumentException("Invalid limit type for bundle query: ".concat(optString));
                        }
                        c iVar = new i(string, new h(new C(mVar, str, arrayList4, arrayList2, optInt, 1, c0130c, c0130c2).i(), i4), new n(dVar.q(jSONObject3.get("readTime"))));
                        AbstractC0832d.s(1, "BundleElement", V.e("Query loaded: ", string), new Object[0]);
                        cVar = iVar;
                    } else {
                        throw new IllegalArgumentException("Queries with offsets are not supported by the Android SDK");
                    }
                } else {
                    throw new IllegalArgumentException("Only queries with a single 'from' clause are supported by the Android SDK");
                }
            } else {
                throw new IllegalArgumentException("Queries with 'select' statements are not supported by the Android SDK");
            }
        } else if (jSONObject.has("documentMetadata")) {
            JSONObject jSONObject8 = jSONObject.getJSONObject("documentMetadata");
            dVar.getClass();
            Z0.h hVar = new Z0.h(dVar.o(jSONObject8.getString("name")));
            n nVar = new n(dVar.q(jSONObject8.get("readTime")));
            boolean optBoolean = jSONObject8.optBoolean("exists", false);
            JSONArray optJSONArray2 = jSONObject8.optJSONArray("queries");
            ArrayList arrayList5 = new ArrayList();
            if (optJSONArray2 != null) {
                for (int i8 = 0; i8 < optJSONArray2.length(); i8++) {
                    arrayList5.add(optJSONArray2.getString(i8));
                }
            }
            c gVar = new g(hVar, nVar, optBoolean, arrayList5);
            AbstractC0832d.s(1, "BundleElement", "Document metadata loaded: " + hVar, new Object[0]);
            cVar = gVar;
        } else if (jSONObject.has("document")) {
            JSONObject jSONObject9 = jSONObject.getJSONObject("document");
            dVar.getClass();
            Z0.h hVar2 = new Z0.h(dVar.o(jSONObject9.getString("name")));
            n nVar2 = new n(dVar.q(jSONObject9.get("updateTime")));
            G0 S = H0.S();
            dVar.n(S, jSONObject9.getJSONObject("fields"));
            l e3 = l.e(((H0) S.f4420b).N().y());
            k kVar = new k(hVar2);
            kVar.a(nVar2, e3);
            ?? obj = new Object();
            obj.f1734a = kVar;
            AbstractC0832d.s(1, "BundleElement", "Document loaded: " + hVar2, new Object[0]);
            cVar = obj;
        } else {
            a("Cannot decode unknown Bundle element: " + byteArrayOutputStream2);
            throw null;
        }
        return cVar;
    }
}
