package B;

import C1.AbstractC0046i;
import C1.C;
import C1.D;
import C1.F;
import C1.H;
import C1.x;
import E1.f;
import J0.q;
import L1.e;
import L1.i;
import L1.k;
import M0.AbstractC0065o;
import M0.C0052b;
import M0.C0066p;
import M1.l;
import M1.m;
import M1.n;
import M1.s;
import N.h;
import N0.B;
import N0.C0071c;
import N0.C0073e;
import N0.C0074f;
import N0.w;
import T0.C0109g;
import T0.C0116n;
import T0.EnumC0117o;
import T0.L;
import T0.i0;
import W0.z;
import W1.C0173z;
import Z0.o;
import android.app.Application;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import androidx.lifecycle.K;
import androidx.lifecycle.M;
import androidx.lifecycle.r;
import androidx.lifecycle.y;
import com.google.android.gms.internal.p002firebaseauthapi.zzadv;
import com.google.android.gms.internal.p002firebaseauthapi.zzae;
import com.google.android.gms.internal.p002firebaseauthapi.zzaed;
import com.google.android.gms.internal.p002firebaseauthapi.zzagt;
import com.google.android.gms.internal.p002firebaseauthapi.zzagw;
import com.google.android.gms.internal.p002firebaseauthapi.zzv;
import com.google.android.gms.internal.p002firebaseauthapi.zzzp;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.GenericIdpActivity;
import com.google.firebase.auth.internal.RecaptchaActivity;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0480l;
import com.google.protobuf.E0;
import com.google.protobuf.F0;
import d0.j;
import e0.C0545i;
import f0.InterfaceC0558b;
import h0.C0573a;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;
import n0.AbstractC0644a;
import n1.A0;
import n1.C0651c;
import n1.C0653d;
import n1.G0;
import n1.H0;
import n1.J;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
import y.V;
import z1.C0900a;
import z1.C0901b;
/* loaded from: classes.dex */
public final class d implements OnCompleteListener, F, m, M1.c, h, Continuation, M1.d {
    public static d d;

    /* renamed from: g  reason: collision with root package name */
    public static H f57g;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f58a;

    /* renamed from: b  reason: collision with root package name */
    public Object f59b;

    /* renamed from: c  reason: collision with root package name */
    public Object f60c;

    public /* synthetic */ d(int i3, Object obj, Object obj2) {
        this.f58a = i3;
        this.f59b = obj;
        this.f60c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0088, code lost:
        if (r2 != true) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(B.d r11, org.json.JSONArray r12) {
        /*
            r11.getClass()
            r11 = 0
            r0 = r11
            r1 = r0
            r2 = r1
        L7:
            int r3 = r12.length()
            r4 = 2
            r5 = 4
            r6 = 1
            if (r0 >= r3) goto L6b
            java.lang.String r3 = r12.getString(r0)
            int[] r5 = y.V.h(r5)
            int r7 = r5.length
            r8 = r11
        L1a:
            if (r8 >= r7) goto L5f
            r9 = r5[r8]
            r10 = 1
            if (r9 == r10) goto L35
            r10 = 2
            if (r9 == r10) goto L32
            r10 = 3
            if (r9 == r10) goto L2f
            r10 = 4
            if (r9 != r10) goto L2d
            java.lang.String r10 = "DeviceOrientation.landscapeRight"
            goto L37
        L2d:
            r11 = 0
            throw r11
        L2f:
            java.lang.String r10 = "DeviceOrientation.landscapeLeft"
            goto L37
        L32:
            java.lang.String r10 = "DeviceOrientation.portraitDown"
            goto L37
        L35:
            java.lang.String r10 = "DeviceOrientation.portraitUp"
        L37:
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto L5c
            int r3 = y.V.g(r9)
            if (r3 == 0) goto L54
            if (r3 == r6) goto L51
            if (r3 == r4) goto L4e
            r4 = 3
            if (r3 == r4) goto L4b
            goto L56
        L4b:
            r1 = r1 | 8
            goto L56
        L4e:
            r1 = r1 | 2
            goto L56
        L51:
            r1 = r1 | 4
            goto L56
        L54:
            r1 = r1 | 1
        L56:
            if (r2 != 0) goto L59
            r2 = r1
        L59:
            int r0 = r0 + 1
            goto L7
        L5c:
            int r8 = r8 + 1
            goto L1a
        L5f:
            java.lang.NoSuchFieldException r11 = new java.lang.NoSuchFieldException
            java.lang.String r12 = "No such DeviceOrientation: "
            java.lang.String r12 = y.V.e(r12, r3)
            r11.<init>(r12)
            throw r11
        L6b:
            if (r1 == 0) goto L8c
            r12 = 8
            r0 = 9
            switch(r1) {
                case 2: goto L8d;
                case 3: goto L84;
                case 4: goto L82;
                case 5: goto L7f;
                case 6: goto L84;
                case 7: goto L84;
                case 8: goto L7d;
                case 9: goto L84;
                case 10: goto L7a;
                case 11: goto L78;
                case 12: goto L84;
                case 13: goto L84;
                case 14: goto L84;
                case 15: goto L75;
                default: goto L74;
            }
        L74:
            goto L8a
        L75:
            r11 = 13
            goto L8d
        L78:
            r11 = r4
            goto L8d
        L7a:
            r11 = 11
            goto L8d
        L7d:
            r11 = r12
            goto L8d
        L7f:
            r11 = 12
            goto L8d
        L82:
            r11 = r0
            goto L8d
        L84:
            if (r2 == r4) goto L8d
            if (r2 == r5) goto L82
            if (r2 == r12) goto L7d
        L8a:
            r11 = r6
            goto L8d
        L8c:
            r11 = -1
        L8d:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: B.d.c(B.d, org.json.JSONArray):int");
    }

    public static ArrayList d(d dVar, JSONArray jSONArray) {
        e[] values;
        dVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            String string = jSONArray.getString(i3);
            for (e eVar : e.values()) {
                if (eVar.f840a.equals(string)) {
                    int ordinal = eVar.ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            arrayList.add(e.BOTTOM_OVERLAYS);
                        }
                    } else {
                        arrayList.add(e.TOP_OVERLAYS);
                    }
                }
            }
            throw new NoSuchFieldException(V.e("No such SystemUiOverlay: ", string));
        }
        return arrayList;
    }

    public static int e(d dVar, String str) {
        int[] h3;
        String str2;
        dVar.getClass();
        for (int i3 : V.h(4)) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 == 4) {
                            str2 = "SystemUiMode.edgeToEdge";
                        } else {
                            throw null;
                        }
                    } else {
                        str2 = "SystemUiMode.immersiveSticky";
                    }
                } else {
                    str2 = "SystemUiMode.immersive";
                }
            } else {
                str2 = "SystemUiMode.leanBack";
            }
            if (str2.equals(str)) {
                int g3 = V.g(i3);
                if (g3 == 0) {
                    return 1;
                }
                if (g3 == 1) {
                    return 2;
                }
                if (g3 != 2) {
                    return 4;
                }
                return 3;
            }
        }
        throw new NoSuchFieldException(V.e("No such SystemUiMode: ", str));
    }

    public static L1.d f(d dVar, JSONObject jSONObject) {
        Integer num;
        int i3;
        Boolean bool;
        Integer num2;
        int i4;
        Integer num3;
        dVar.getClass();
        Boolean bool2 = null;
        if (!jSONObject.isNull("statusBarColor")) {
            num = Integer.valueOf(jSONObject.getInt("statusBarColor"));
        } else {
            num = null;
        }
        if (!jSONObject.isNull("statusBarIconBrightness")) {
            i3 = AbstractC0046i.a(jSONObject.getString("statusBarIconBrightness"));
        } else {
            i3 = 0;
        }
        if (!jSONObject.isNull("systemStatusBarContrastEnforced")) {
            bool = Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced"));
        } else {
            bool = null;
        }
        if (!jSONObject.isNull("systemNavigationBarColor")) {
            num2 = Integer.valueOf(jSONObject.getInt("systemNavigationBarColor"));
        } else {
            num2 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarIconBrightness")) {
            i4 = AbstractC0046i.a(jSONObject.getString("systemNavigationBarIconBrightness"));
        } else {
            i4 = 0;
        }
        if (!jSONObject.isNull("systemNavigationBarDividerColor")) {
            num3 = Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor"));
        } else {
            num3 = null;
        }
        if (!jSONObject.isNull("systemNavigationBarContrastEnforced")) {
            bool2 = Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced"));
        }
        return new L1.d(num, i3, bool, num2, i4, num3, bool2);
    }

    public static HashMap l(String str, int i3, int i4, int i5, int i6) {
        HashMap hashMap = new HashMap();
        hashMap.put("text", str);
        hashMap.put("selectionBase", Integer.valueOf(i3));
        hashMap.put("selectionExtent", Integer.valueOf(i4));
        hashMap.put("composingBase", Integer.valueOf(i5));
        hashMap.put("composingExtent", Integer.valueOf(i6));
        return hashMap;
    }

    @Override // C1.F
    public void a(KeyEvent keyEvent, b bVar) {
        String str;
        int action = keyEvent.getAction();
        boolean z3 = true;
        if (action != 0 && action != 1) {
            bVar.a(false);
            return;
        }
        Character c3 = ((D) this.f60c).c(keyEvent.getUnicodeChar());
        if (action == 0) {
            z3 = false;
        }
        x xVar = new x(bVar, 0);
        j jVar = (j) this.f59b;
        HashMap hashMap = new HashMap();
        if (z3) {
            str = "keyup";
        } else {
            str = "keydown";
        }
        hashMap.put("type", str);
        hashMap.put("keymap", "android");
        hashMap.put("flags", Integer.valueOf(keyEvent.getFlags()));
        hashMap.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        hashMap.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        hashMap.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        hashMap.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        hashMap.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        hashMap.put("character", c3.toString());
        hashMap.put("source", Integer.valueOf(keyEvent.getSource()));
        hashMap.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        hashMap.put("repeatCount", Integer.valueOf(keyEvent.getRepeatCount()));
        ((A1.b) jVar.f4627b).h0(hashMap, new x(xVar, 1));
    }

    @Override // M1.c
    public void b(Object obj) {
        switch (this.f58a) {
            case 11:
                A1.b bVar = (A1.b) this.f60c;
                k kVar = (k) this.f59b;
                ((ConcurrentLinkedQueue) bVar.f5a).remove(kVar);
                if (!((ConcurrentLinkedQueue) bVar.f5a).isEmpty()) {
                    Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + String.valueOf(kVar.f876a));
                    return;
                }
                return;
            default:
                ((f) this.f59b).a(((l) ((A1.b) ((d) this.f60c).f60c).f7c).c(obj));
                return;
        }
    }

    public void g(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            ((Bundle) this.f60c).putString((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public Object h(String str) {
        Object obj = this.f60c;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).opt(str);
        }
        throw new ClassCastException();
    }

    @Override // M1.m
    public void i(d dVar, i iVar) {
        C0545i c0545i = (C0545i) this.f60c;
        if (((A1.b) c0545i.f4759b) == null) {
            iVar.c((Map) this.f59b);
            return;
        }
        String str = (String) dVar.f59b;
        str.getClass();
        if (!str.equals("getKeyboardState")) {
            iVar.b();
            return;
        }
        try {
            this.f59b = Collections.unmodifiableMap(((C) ((F[]) ((A1.b) c0545i.f4759b).f5a)[0]).f242b);
        } catch (IllegalStateException e3) {
            iVar.a(null, "error", e3.getMessage());
        }
        iVar.c((Map) this.f59b);
    }

    public HashMap j(Map map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            hashMap.put((String) entry.getKey(), k((H0) entry.getValue()));
        }
        return hashMap;
    }

    public Object k(H0 h02) {
        H0 i3;
        boolean z3;
        switch (o.l(h02)) {
            case 0:
                return null;
            case 1:
                return Boolean.valueOf(h02.H());
            case 2:
                if (V.c(h02.R(), 3)) {
                    return Long.valueOf(h02.M());
                }
                return Double.valueOf(h02.K());
            case 3:
                F0 Q2 = h02.Q();
                return new q(Q2.y(), Q2.z());
            case 4:
                int ordinal = ((EnumC0117o) this.f60c).ordinal();
                if (ordinal != 1) {
                    if (ordinal != 2 || (i3 = AbstractC0822g.i(h02)) == null) {
                        return null;
                    }
                    return k(i3);
                }
                F0 h3 = AbstractC0822g.h(h02);
                return new q(h3.y(), h3.z());
            case 5:
                return h02.P();
            case 6:
                AbstractC0482m I3 = h02.I();
                AbstractC0644a.j(I3, "Provided ByteString must not be null.");
                return new C0109g(I3);
            case 7:
                Z0.m l3 = Z0.m.l(h02.O());
                if (l3.f2642a.size() > 3 && l3.g(0).equals("projects") && l3.g(2).equals("databases")) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("Tried to parse an invalid resource name: %s", z3, l3);
                String g3 = l3.g(1);
                String g4 = l3.g(3);
                Z0.f fVar = new Z0.f(g3, g4);
                Z0.h c3 = Z0.h.c(h02.O());
                FirebaseFirestore firebaseFirestore = (FirebaseFirestore) this.f59b;
                Z0.f fVar2 = firebaseFirestore.f4388c;
                if (!fVar.equals(fVar2)) {
                    AbstractC0832d.s(2, "DocumentSnapshot", "Document %s contains a document reference within a different database (%s/%s) which is not supported. It will be treated as a reference in the current database (%s/%s) instead.", c3.f2648a, g3, g4, fVar2.f2643a, fVar2.f2644b);
                }
                return new C0116n(c3, firebaseFirestore);
            case 8:
                return new L(h02.L().y(), h02.L().z());
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                C0653d G3 = h02.G();
                ArrayList arrayList = new ArrayList(G3.A());
                for (H0 h03 : G3.a()) {
                    arrayList.add(k(h03));
                }
                return arrayList;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                List a3 = ((H0) h02.N().y().get("value")).G().a();
                double[] dArr = new double[a3.size()];
                for (int i4 = 0; i4 < a3.size(); i4++) {
                    dArr[i4] = ((H0) a3.get(i4)).K();
                }
                return new i0(dArr);
            case 11:
                return j(h02.N().y());
            default:
                AbstractC0708h.r("Unknown value type: ".concat(z.r(h02.R())), new Object[0]);
                throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bb, code lost:
        if (r9.equals("IS_NULL") == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m(java.util.ArrayList r8, org.json.JSONObject r9) {
        /*
            r7 = this;
            r0 = 1
            r1 = 0
            java.lang.String r2 = "compositeFilter"
            boolean r3 = r9.has(r2)
            java.lang.String r4 = "op"
            if (r3 == 0) goto L3b
            org.json.JSONObject r9 = r9.getJSONObject(r2)
            java.lang.String r2 = r9.getString(r4)
            java.lang.String r3 = "AND"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L33
            java.lang.String r2 = "filters"
            org.json.JSONArray r9 = r9.optJSONArray(r2)
            if (r9 == 0) goto Lfe
        L24:
            int r2 = r9.length()
            if (r1 >= r2) goto Lfe
            org.json.JSONObject r2 = r9.getJSONObject(r1)
            r7.m(r8, r2)
            int r1 = r1 + r0
            goto L24
        L33:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "The Android SDK only supports composite filters of type 'AND'"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.String r2 = "fieldFilter"
            boolean r3 = r9.has(r2)
            java.lang.String r5 = "fieldPath"
            java.lang.String r6 = "field"
            if (r3 == 0) goto L72
            org.json.JSONObject r9 = r9.getJSONObject(r2)
            org.json.JSONObject r0 = r9.getJSONObject(r6)
            java.lang.String r0 = r0.getString(r5)
            Z0.j r0 = Z0.j.l(r0)
            java.lang.String r1 = r9.getString(r4)
            W0.j r1 = W0.EnumC0137j.valueOf(r1)
            java.lang.String r2 = "value"
            org.json.JSONObject r9 = r9.getJSONObject(r2)
            n1.H0 r9 = r7.r(r9)
            W0.k r9 = W0.C0138k.e(r0, r1, r9)
            r8.add(r9)
            goto Lfe
        L72:
            java.lang.String r2 = "unaryFilter"
            boolean r3 = r9.has(r2)
            if (r3 == 0) goto Lfe
            org.json.JSONObject r9 = r9.getJSONObject(r2)
            org.json.JSONObject r2 = r9.getJSONObject(r6)
            java.lang.String r2 = r2.getString(r5)
            Z0.j r2 = Z0.j.l(r2)
            java.lang.String r9 = r9.getString(r4)
            r9.getClass()
            W0.j r3 = W0.EnumC0137j.EQUAL
            W0.j r4 = W0.EnumC0137j.NOT_EQUAL
            r5 = -1
            int r6 = r9.hashCode()
            switch(r6) {
                case -2125479834: goto Lbe;
                case -1465346180: goto Lb5;
                case -244195494: goto Laa;
                case 1019893512: goto L9f;
                default: goto L9d;
            }
        L9d:
            r0 = r5
            goto Lc8
        L9f:
            java.lang.String r0 = "IS_NOT_NULL"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto La8
            goto L9d
        La8:
            r0 = 3
            goto Lc8
        Laa:
            java.lang.String r0 = "IS_NOT_NAN"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto Lb3
            goto L9d
        Lb3:
            r0 = 2
            goto Lc8
        Lb5:
            java.lang.String r1 = "IS_NULL"
            boolean r1 = r9.equals(r1)
            if (r1 != 0) goto Lc8
            goto L9d
        Lbe:
            java.lang.String r0 = "IS_NAN"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto Lc7
            goto L9d
        Lc7:
            r0 = r1
        Lc8:
            switch(r0) {
                case 0: goto Lf5;
                case 1: goto Leb;
                case 2: goto Le1;
                case 3: goto Ld7;
                default: goto Lcb;
            }
        Lcb:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unexpected unary filter: "
            java.lang.String r9 = r0.concat(r9)
            r8.<init>(r9)
            throw r8
        Ld7:
            n1.H0 r9 = Z0.o.f2664b
            W0.k r9 = W0.C0138k.e(r2, r4, r9)
            r8.add(r9)
            goto Lfe
        Le1:
            n1.H0 r9 = Z0.o.f2663a
            W0.k r9 = W0.C0138k.e(r2, r4, r9)
            r8.add(r9)
            goto Lfe
        Leb:
            n1.H0 r9 = Z0.o.f2664b
            W0.k r9 = W0.C0138k.e(r2, r3, r9)
            r8.add(r9)
            goto Lfe
        Lf5:
            n1.H0 r9 = Z0.o.f2663a
            W0.k r9 = W0.C0138k.e(r2, r3, r9)
            r8.add(r9)
        Lfe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B.d.m(java.util.ArrayList, org.json.JSONObject):void");
    }

    public void n(G0 g02, JSONObject jSONObject) {
        n1.H B3 = J.B();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                B3.f(next, r(jSONObject.getJSONObject(next)));
            }
        }
        g02.i(B3);
    }

    public Z0.m o(String str) {
        Z0.m l3 = Z0.m.l(str);
        C0173z c0173z = (C0173z) this.f60c;
        if (C0173z.Y(l3)) {
            String g3 = l3.g(1);
            Z0.f fVar = (Z0.f) c0173z.f2207b;
            if (g3.equals(fVar.f2643a) && l3.g(3).equals(fVar.f2644b)) {
                return (Z0.m) l3.j();
            }
        }
        throw new IllegalArgumentException("Resource name is not valid for current instance: ".concat(str));
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f58a) {
            case 1:
                C0.d dVar = (C0.d) this.f59b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f60c;
                synchronized (dVar.f215f) {
                    dVar.f214e.remove(taskCompletionSource);
                }
                return;
            case 20:
                B b3 = GenericIdpActivity.f4378y;
                Intent intent = new Intent("android.intent.action.VIEW");
                GenericIdpActivity genericIdpActivity = (GenericIdpActivity) this.f59b;
                ResolveInfo resolveActivity = genericIdpActivity.getPackageManager().resolveActivity(intent, 0);
                String str = (String) this.f60c;
                if (resolveActivity != null) {
                    List<ResolveInfo> queryIntentServices = genericIdpActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                    if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        if (!intent2.hasExtra("android.support.customtabs.extra.SESSION")) {
                            Bundle bundle = new Bundle();
                            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                            intent2.putExtras(bundle);
                        }
                        intent2.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                        intent2.putExtras(new Bundle());
                        intent2.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                        Log.i("GenericIdpActivity", "Opening IDP Sign In link in a custom chrome tab.");
                        intent2.setData((Uri) task.getResult());
                        m.h.startActivity(genericIdpActivity, intent2, null);
                        return;
                    }
                    Intent intent3 = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                    intent3.putExtra("com.android.browser.application_id", str);
                    Log.i("GenericIdpActivity", "Opening IDP Sign In link in a browser window.");
                    intent3.addFlags(1073741824);
                    intent3.addFlags(268435456);
                    genericIdpActivity.startActivity(intent3);
                    return;
                }
                Log.e("GenericIdpActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
                zzadv.zzb(genericIdpActivity, str);
                return;
            default:
                B b4 = RecaptchaActivity.f4381y;
                Intent intent4 = new Intent("android.intent.action.VIEW");
                RecaptchaActivity recaptchaActivity = (RecaptchaActivity) this.f59b;
                ResolveInfo resolveActivity2 = recaptchaActivity.getPackageManager().resolveActivity(intent4, 0);
                String str2 = (String) this.f60c;
                if (resolveActivity2 != null) {
                    List<ResolveInfo> queryIntentServices2 = recaptchaActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                    if (queryIntentServices2 != null && !queryIntentServices2.isEmpty()) {
                        Intent intent5 = new Intent("android.intent.action.VIEW");
                        if (!intent5.hasExtra("android.support.customtabs.extra.SESSION")) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putBinder("android.support.customtabs.extra.SESSION", null);
                            intent5.putExtras(bundle2);
                        }
                        intent5.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                        intent5.putExtras(new Bundle());
                        intent5.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                        intent5.addFlags(1073741824);
                        intent5.addFlags(268435456);
                        intent5.setData((Uri) task.getResult());
                        m.h.startActivity(recaptchaActivity, intent5, null);
                        return;
                    }
                    Intent intent6 = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                    intent6.putExtra("com.android.browser.application_id", str2);
                    intent6.addFlags(1073741824);
                    intent6.addFlags(268435456);
                    recaptchaActivity.startActivity(intent6);
                    return;
                }
                Log.e("RecaptchaActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
                zzadv.zzb(recaptchaActivity, str2);
                return;
        }
    }

    public ArrayList p(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("values");
        if (optJSONArray != null) {
            for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                arrayList.add(r(optJSONArray.getJSONObject(i3)));
            }
        }
        return arrayList;
    }

    public q q(Object obj) {
        int i3;
        if (obj instanceof String) {
            String str = (String) obj;
            try {
                int indexOf = str.indexOf(84);
                if (indexOf != -1) {
                    int indexOf2 = str.indexOf(90, indexOf);
                    if (indexOf2 == -1) {
                        indexOf2 = str.indexOf(43, indexOf);
                    }
                    if (indexOf2 == -1) {
                        indexOf2 = str.indexOf(45, indexOf);
                    }
                    if (indexOf2 != -1) {
                        String substring = str.substring(0, indexOf2);
                        String str2 = "";
                        int indexOf3 = substring.indexOf(46);
                        if (indexOf3 != -1) {
                            String substring2 = substring.substring(0, indexOf3);
                            str2 = substring.substring(indexOf3 + 1);
                            substring = substring2;
                        }
                        long time = ((SimpleDateFormat) this.f59b).parse(substring).getTime() / 1000;
                        if (str2.isEmpty()) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                            for (int i4 = 0; i4 < 9; i4++) {
                                i3 *= 10;
                                if (i4 < str2.length()) {
                                    if (str2.charAt(i4) >= '0' && str2.charAt(i4) <= '9') {
                                        i3 = (str2.charAt(i4) - '0') + i3;
                                    } else {
                                        throw new IllegalArgumentException("Invalid nanoseconds: ".concat(str2));
                                    }
                                }
                            }
                        }
                        if (str.charAt(indexOf2) == 'Z') {
                            if (str.length() != indexOf2 + 1) {
                                throw new IllegalArgumentException("Invalid timestamp: Invalid trailing data \"" + str.substring(indexOf2) + "\"");
                            }
                        } else {
                            String substring3 = str.substring(indexOf2 + 1);
                            int indexOf4 = substring3.indexOf(58);
                            if (indexOf4 != -1) {
                                long parseLong = (Long.parseLong(substring3.substring(indexOf4 + 1)) + (Long.parseLong(substring3.substring(0, indexOf4)) * 60)) * 60;
                                if (str.charAt(indexOf2) == '+') {
                                    time -= parseLong;
                                } else {
                                    time += parseLong;
                                }
                            } else {
                                throw new IllegalArgumentException("Invalid offset value: ".concat(substring3));
                            }
                        }
                        return new q(i3, time);
                    }
                    throw new IllegalArgumentException("Invalid timestamp: Missing valid timezone offset: ".concat(str));
                }
                throw new IllegalArgumentException("Invalid timestamp: ".concat(str));
            } catch (ParseException e3) {
                throw new IllegalArgumentException("Failed to parse timestamp", e3);
            }
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            return new q(jSONObject.optInt("nanos"), jSONObject.optLong("seconds"));
        } else {
            throw new IllegalArgumentException("Timestamps must be either ISO 8601-formatted strings or JSON objects");
        }
    }

    public H0 r(JSONObject jSONObject) {
        G0 S = H0.S();
        if (jSONObject.has("nullValue")) {
            S.d();
            H0.C((H0) S.f4420b);
        } else {
            if (jSONObject.has("booleanValue")) {
                boolean optBoolean = jSONObject.optBoolean("booleanValue", false);
                S.d();
                H0.D((H0) S.f4420b, optBoolean);
            } else if (jSONObject.has("integerValue")) {
                S.h(jSONObject.optLong("integerValue"));
            } else if (jSONObject.has("doubleValue")) {
                S.g(jSONObject.optDouble("doubleValue"));
            } else if (jSONObject.has("timestampValue")) {
                q q3 = q(jSONObject.get("timestampValue"));
                E0 A3 = F0.A();
                A3.f(q3.f780a);
                A3.d();
                F0.w((F0) A3.f4420b, q3.f781b);
                S.l(A3);
            } else if (jSONObject.has("stringValue")) {
                S.k(jSONObject.optString("stringValue", ""));
            } else if (jSONObject.has("bytesValue")) {
                byte[] decode = Base64.decode(jSONObject.getString("bytesValue"), 0);
                C0480l c0480l = AbstractC0482m.f4525b;
                C0480l k3 = AbstractC0482m.k(decode, 0, decode.length);
                S.d();
                H0.x((H0) S.f4420b, k3);
            } else if (jSONObject.has("referenceValue")) {
                String string = jSONObject.getString("referenceValue");
                S.d();
                H0.y(string, (H0) S.f4420b);
            } else if (jSONObject.has("geoPointValue")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("geoPointValue");
                C0900a A4 = C0901b.A();
                double optDouble = jSONObject2.optDouble("latitude");
                A4.d();
                C0901b.v((C0901b) A4.f4420b, optDouble);
                double optDouble2 = jSONObject2.optDouble("longitude");
                A4.d();
                C0901b.w((C0901b) A4.f4420b, optDouble2);
                S.d();
                H0.z((H0) S.f4420b, (C0901b) A4.b());
            } else if (jSONObject.has("arrayValue")) {
                JSONArray optJSONArray = jSONObject.getJSONObject("arrayValue").optJSONArray("values");
                C0651c B3 = C0653d.B();
                if (optJSONArray != null) {
                    for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                        H0 r3 = r(optJSONArray.getJSONObject(i3));
                        B3.d();
                        C0653d.v((C0653d) B3.f4420b, r3);
                    }
                }
                S.f(B3);
            } else if (jSONObject.has("mapValue")) {
                n(S, jSONObject.getJSONObject("mapValue").optJSONObject("fields"));
            } else {
                throw new IllegalArgumentException("Unexpected value type: " + jSONObject);
            }
        }
        return (H0) S.b();
    }

    public void s(String str, PrintWriter printWriter) {
        boolean z3;
        c cVar = (c) this.f60c;
        if (cVar.f56c.f4937c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            int i3 = 0;
            while (true) {
                i.l lVar = cVar.f56c;
                if (i3 < lVar.f4937c) {
                    a aVar = (a) lVar.f4936b[i3];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(cVar.f56c.f4935a[i3]);
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    printWriter.print(str2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(str2);
                    printWriter.print("mLoader=");
                    printWriter.println(aVar.f49l);
                    d0.e eVar = aVar.f49l;
                    String str3 = str2 + "  ";
                    eVar.getClass();
                    printWriter.print(str3);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(eVar.f4611a);
                    if (eVar.f4612b || eVar.f4614e) {
                        printWriter.print(str3);
                        printWriter.print("mStarted=");
                        printWriter.print(eVar.f4612b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(eVar.f4614e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (eVar.f4613c || eVar.d) {
                        printWriter.print(str3);
                        printWriter.print("mAbandoned=");
                        printWriter.print(eVar.f4613c);
                        printWriter.print(" mReset=");
                        printWriter.println(eVar.d);
                    }
                    if (eVar.f4616g != null) {
                        printWriter.print(str3);
                        printWriter.print("mTask=");
                        printWriter.print(eVar.f4616g);
                        printWriter.print(" waiting=");
                        eVar.f4616g.getClass();
                        printWriter.println(false);
                    }
                    if (eVar.f4617h != null) {
                        printWriter.print(str3);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(eVar.f4617h);
                        printWriter.print(" waiting=");
                        eVar.f4617h.getClass();
                        printWriter.println(false);
                    }
                    if (aVar.f51n != null) {
                        printWriter.print(str2);
                        printWriter.print("mCallbacks=");
                        printWriter.println(aVar.f51n);
                        b bVar = aVar.f51n;
                        bVar.getClass();
                        printWriter.print(str2 + "  ");
                        printWriter.print("mDeliveredData=");
                        printWriter.println(bVar.f54b);
                    }
                    printWriter.print(str2);
                    printWriter.print("mData=");
                    d0.e eVar2 = aVar.f49l;
                    Object obj2 = aVar.f3425e;
                    if (obj2 != y.f3421k) {
                        obj = obj2;
                    }
                    eVar2.getClass();
                    StringBuilder sb = new StringBuilder(64);
                    n1.C.f(obj, sb);
                    sb.append("}");
                    printWriter.println(sb.toString());
                    printWriter.print(str2);
                    printWriter.print("mStarted=");
                    if (aVar.f3424c > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    printWriter.println(z3);
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public C0073e t(JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        InterfaceC0558b interfaceC0558b;
        C0074f a3;
        try {
            String string = jSONObject.getString("cachedTokenState");
            String string2 = jSONObject.getString("applicationName");
            boolean z3 = jSONObject.getBoolean("anonymous");
            String str = "2";
            String string3 = jSONObject.getString("version");
            if (string3 != null) {
                str = string3;
            }
            JSONArray jSONArray3 = jSONObject.getJSONArray("userInfos");
            int length = jSONArray3.length();
            if (length == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i3 = 0; i3 < length; i3++) {
                arrayList.add(C0071c.h(jSONArray3.getString(i3)));
            }
            C0073e c0073e = new C0073e(J0.h.e(string2), arrayList);
            if (!TextUtils.isEmpty(string)) {
                zzagw zzb = zzagw.zzb(string);
                com.google.android.gms.common.internal.F.h(zzb);
                c0073e.f1142a = zzb;
            }
            if (!z3) {
                c0073e.f1148j = Boolean.FALSE;
            }
            c0073e.f1147i = str;
            if (jSONObject.has("userMetadata") && (a3 = C0074f.a(jSONObject.getJSONObject("userMetadata"))) != null) {
                c0073e.f1149k = a3;
            }
            if (jSONObject.has("userMultiFactorInfo") && (jSONArray2 = jSONObject.getJSONArray("userMultiFactorInfo")) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
                    JSONObject jSONObject2 = new JSONObject(jSONArray2.getString(i4));
                    String optString = jSONObject2.optString("factorIdKey");
                    if ("phone".equals(optString)) {
                        interfaceC0558b = M0.z.k(jSONObject2);
                    } else if (Objects.equals(optString, "totp")) {
                        interfaceC0558b = M0.C.k(jSONObject2);
                    } else {
                        interfaceC0558b = null;
                    }
                    arrayList2.add(interfaceC0558b);
                }
                c0073e.l(arrayList2);
            }
            if (jSONObject.has("passkeyInfo") && (jSONArray = jSONObject.getJSONArray("passkeyInfo")) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    arrayList3.add(M0.J.h(new JSONObject(jSONArray.getString(i5))));
                }
                c0073e.f1153o = arrayList3;
            }
            return c0073e;
        } catch (zzzp e3) {
            e = e3;
            Log.wtf(((C0573a) this.f60c).f4820a, e);
            return null;
        } catch (ArrayIndexOutOfBoundsException e4) {
            e = e4;
            Log.wtf(((C0573a) this.f60c).f4820a, e);
            return null;
        } catch (IllegalArgumentException e5) {
            e = e5;
            Log.wtf(((C0573a) this.f60c).f4820a, e);
            return null;
        } catch (JSONException e6) {
            e = e6;
            Log.wtf(((C0573a) this.f60c).f4820a, e);
            return null;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        String str;
        switch (this.f58a) {
            case 15:
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(J0.h.e(((C0073e) ((AbstractC0065o) this.f60c)).f1144c));
                String str2 = ((C0066p) task.getResult()).f1021a;
                com.google.android.gms.common.internal.F.h(str2);
                C0052b c0052b = (C0052b) this.f59b;
                firebaseAuth.getClass();
                com.google.android.gms.common.internal.F.e(str2);
                String str3 = firebaseAuth.f4360i;
                if (str3 != null) {
                    c0052b.f1001j = str3;
                }
                return firebaseAuth.f4356e.zza(firebaseAuth.f4353a, c0052b, str2);
            default:
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    com.google.android.gms.common.internal.F.h(exception);
                    String message = exception.getMessage();
                    com.google.android.gms.common.internal.F.h(message);
                    return Tasks.forException(new Exception(message));
                }
                zzagt zzagtVar = (zzagt) task.getResult();
                String zza = zzagtVar.zza();
                if (zzae.zzc(zza)) {
                    return Tasks.forException(new Exception(V.e("No Recaptcha Enterprise siteKey configured for tenant/project ", (String) this.f59b)));
                }
                List<String> zza2 = zzv.zza('/').zza((CharSequence) zza);
                if (zza2.size() != 4) {
                    str = null;
                } else {
                    str = zza2.get(3);
                }
                if (TextUtils.isEmpty(str)) {
                    return Tasks.forException(new Exception(V.e("Invalid siteKey format ", zza)));
                }
                if (Log.isLoggable("RecaptchaHandler", 4)) {
                    Log.i("RecaptchaHandler", "Successfully obtained site key for tenant " + ((String) this.f59b));
                }
                w wVar = (w) this.f60c;
                J0.h hVar = (J0.h) wVar.d;
                hVar.a();
                ((N0.H) wVar.f1195f).getClass();
                Task<RecaptchaTasksClient> fetchTaskClient = Recaptcha.fetchTaskClient((Application) hVar.f762a, str);
                w wVar2 = (w) this.f60c;
                String str4 = (String) this.f59b;
                synchronized (wVar2.f1191a) {
                    wVar2.f1193c = zzagtVar;
                    ((HashMap) wVar2.f1192b).put(str4, fetchTaskClient);
                }
                return fetchTaskClient;
        }
    }

    public String toString() {
        switch (this.f58a) {
            case 0:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                n1.C.f((r) this.f59b, sb);
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // M1.d
    public void y(ByteBuffer byteBuffer, f fVar) {
        switch (this.f58a) {
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                A1.b bVar = (A1.b) this.f60c;
                try {
                    ((M1.b) this.f59b).e(((l) bVar.f7c).b(byteBuffer), new d(this, fVar, 16, false));
                    return;
                } catch (RuntimeException e3) {
                    Log.e("BasicMessageChannel#" + ((String) bVar.f6b), "Failed to handle message", e3);
                    fVar.a(null);
                    return;
                }
            default:
                A1.b bVar2 = (A1.b) this.f60c;
                try {
                    ((m) this.f59b).i(((n) bVar2.f7c).e(byteBuffer), new i(1, this, fVar));
                    return;
                } catch (RuntimeException e4) {
                    Log.e("MethodChannel#" + ((String) bVar2.f6b), "Failed to handle method call", e4);
                    fVar.a(((n) bVar2.f7c).g(e4.getMessage(), Log.getStackTraceString(e4)));
                    return;
                }
        }
    }

    public /* synthetic */ d(int i3, boolean z3) {
        this.f58a = i3;
    }

    public /* synthetic */ d(Object obj, Object obj2, int i3, boolean z3) {
        this.f58a = i3;
        this.f60c = obj;
        this.f59b = obj2;
    }

    public d(String str, FirebaseAuth firebaseAuth) {
        this.f58a = 14;
        Bundle bundle = new Bundle();
        this.f59b = bundle;
        Bundle bundle2 = new Bundle();
        this.f60c = bundle2;
        J0.h hVar = firebaseAuth.f4353a;
        hVar.a();
        bundle.putString("com.google.firebase.auth.KEY_API_KEY", hVar.f764c.f772a);
        bundle.putString("com.google.firebase.auth.KEY_PROVIDER_ID", str);
        bundle.putBundle("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS", bundle2);
        bundle.putString("com.google.firebase.auth.internal.CLIENT_VERSION", zzaed.zza().zzb());
        bundle.putString("com.google.firebase.auth.KEY_TENANT_ID", firebaseAuth.b());
        J0.h hVar2 = firebaseAuth.f4353a;
        hVar2.a();
        bundle.putString("com.google.firebase.auth.KEY_FIREBASE_APP_NAME", hVar2.f763b);
        bundle.putString("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN", firebaseAuth.f4352B);
    }

    public d(O1.a aVar, j jVar) {
        this.f58a = 24;
        this.f59b = aVar;
        this.f60c = jVar;
        jVar.f4627b = new D1.i(this, 10);
    }

    public d(j jVar) {
        this.f58a = 2;
        this.f60c = new D();
        this.f59b = jVar;
    }

    public d(C0545i c0545i) {
        this.f58a = 6;
        this.f60c = c0545i;
        this.f59b = new HashMap();
    }

    public d(N.b bVar) {
        this.f58a = 13;
        d dVar = new d(5);
        this.f59b = bVar;
        this.f60c = dVar;
    }

    public d(r rVar, M store) {
        c cVar;
        this.f58a = 0;
        this.f59b = rVar;
        kotlin.jvm.internal.i.e(store, "store");
        A.a defaultCreationExtras = A.a.f0b;
        kotlin.jvm.internal.i.e(defaultCreationExtras, "defaultCreationExtras");
        String canonicalName = c.class.getCanonicalName();
        if (canonicalName != null) {
            String key = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
            kotlin.jvm.internal.i.e(key, "key");
            LinkedHashMap linkedHashMap = store.f3385a;
            K k3 = (K) linkedHashMap.get(key);
            if (c.class.isInstance(k3)) {
                kotlin.jvm.internal.i.c(k3, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            } else {
                A.c cVar2 = new A.c(defaultCreationExtras);
                ((LinkedHashMap) cVar2.f1a).put(androidx.lifecycle.L.f3384b, key);
                try {
                    cVar = new c();
                } catch (AbstractMethodError unused) {
                    cVar = new c();
                }
                k3 = cVar;
                K k4 = (K) linkedHashMap.put(key, k3);
                if (k4 != null) {
                    k4.a();
                }
            }
            this.f60c = (c) k3;
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public d(int i3) {
        this.f58a = i3;
        switch (i3) {
            case 5:
                this.f59b = new ReentrantLock();
                this.f60c = new LinkedHashMap();
                return;
            default:
                this.f59b = new LongSparseArray();
                this.f60c = new PriorityQueue();
                return;
        }
    }

    public d(C0173z c0173z) {
        this.f58a = 27;
        this.f60c = c0173z;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
        this.f59b = simpleDateFormat;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        simpleDateFormat.setCalendar(gregorianCalendar);
    }

    public d(E1.b bVar, int i3) {
        this.f58a = i3;
        switch (i3) {
            case 8:
                j1.c cVar = new j1.c(this, 6);
                A1.b bVar2 = new A1.b((Object) bVar, (Object) "flutter/platform", (Object) M1.k.f1055b);
                this.f59b = bVar2;
                bVar2.j0(cVar);
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                D1.i iVar = new D1.i(this, 7);
                A1.b bVar3 = new A1.b((Object) bVar, (Object) "flutter/platform_views", (Object) s.f1059b);
                this.f59b = bVar3;
                bVar3.j0(iVar);
                return;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
            case 11:
            default:
                j1.c cVar2 = new j1.c(this, 5);
                A1.b bVar4 = new A1.b((Object) bVar, (Object) "flutter/localization", (Object) M1.k.f1055b);
                this.f59b = bVar4;
                bVar4.j0(cVar2);
                return;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                D1.i iVar2 = new D1.i(this, 9);
                A1.b bVar5 = new A1.b((Object) bVar, (Object) "flutter/textinput", (Object) M1.k.f1055b);
                this.f59b = bVar5;
                bVar5.j0(iVar2);
                return;
        }
    }

    public d(E1.b bVar, PackageManager packageManager) {
        this.f58a = 10;
        j jVar = new j(this, 5);
        this.f59b = packageManager;
        new A1.b((Object) bVar, (Object) "flutter/processtext", (Object) s.f1059b).j0(jVar);
    }
}
