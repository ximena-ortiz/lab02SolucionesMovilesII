package D1;

import C1.u;
import C1.x;
import J0.q;
import L1.p;
import M1.m;
import W0.C;
import W0.I;
import W0.s;
import W1.C0173z;
import Y0.A;
import Y0.W;
import Y1.b0;
import a1.C0231i;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.PointerIcon;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import androidx.profileinstaller.ProfileInstallReceiver;
import b2.C0353i;
import b2.C0354j;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.F0;
import e.C0532a;
import e.InterfaceC0533b;
import e1.C0550d;
import i2.AbstractC0582b;
import io.flutter.plugin.platform.n;
import java.io.Serializable;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l1.C0619e;
import l1.C0621g;
import l1.EnumC0618d;
import n1.C0687z;
import n1.H0;
import n1.I0;
import n1.K0;
import n1.r;
import n1.x0;
import n1.z0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p0.AbstractC0708h;
import r1.C0736h;
import w0.InterfaceC0817b;
import y.AbstractComponentCallbacksC0856t;
import y.F;
import y.J;
import y.V;
import y0.C0881n;
/* loaded from: classes.dex */
public final class i implements C0.h, E.e, m, InterfaceC0817b, InterfaceC0533b {

    /* renamed from: c  reason: collision with root package name */
    public static volatile i f391c;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f392a;

    /* renamed from: b  reason: collision with root package name */
    public Object f393b;

    public /* synthetic */ i(Object obj, int i3) {
        this.f392a = i3;
        this.f393b = obj;
    }

    public static ArrayList h(C0621g c0621g) {
        ArrayList arrayList = new ArrayList();
        for (C0619e c0619e : c0621g.x()) {
            Z0.j l3 = Z0.j.l(c0619e.y());
            int i3 = 2;
            if (V.c(c0619e.A(), 2)) {
                i3 = 3;
            } else if (c0619e.z().equals(EnumC0618d.ASCENDING)) {
                i3 = 1;
            }
            arrayList.add(new Z0.d(i3, l3));
        }
        return arrayList;
    }

    @Override // C0.i
    public Object a() {
        return (Context) this.f393b;
    }

    @Override // w0.InterfaceC0817b
    public void b(C0881n c0881n) {
        ((C0736h) this.f393b).getClass();
    }

    @Override // E.e
    public void c(int i3, Serializable serializable) {
        String str;
        switch (i3) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            default:
                str = "";
                break;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i3 != 6 && i3 != 7 && i3 != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
        ((ProfileInstallReceiver) this.f393b).setResultCode(i3);
    }

    @Override // E.e
    public void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.AbstractMap, C1.H, java.util.HashMap] */
    public void e(String str) {
        Object orDefault;
        PointerIcon systemIcon;
        B.d dVar = (B.d) this.f393b;
        O1.a aVar = (O1.a) dVar.f59b;
        if (B.d.f57g == null) {
            ?? hashMap = new HashMap();
            hashMap.put("alias", 1010);
            hashMap.put("allScroll", 1013);
            hashMap.put("basic", 1000);
            hashMap.put("cell", 1006);
            hashMap.put("click", 1002);
            hashMap.put("contextMenu", 1001);
            hashMap.put("copy", 1011);
            hashMap.put("forbidden", 1012);
            hashMap.put("grab", 1020);
            hashMap.put("grabbing", 1021);
            hashMap.put("help", 1003);
            hashMap.put("move", 1013);
            hashMap.put("none", 0);
            hashMap.put("noDrop", 1012);
            hashMap.put("precise", 1007);
            hashMap.put("text", 1008);
            hashMap.put("resizeColumn", 1014);
            hashMap.put("resizeDown", 1015);
            hashMap.put("resizeUpLeft", 1016);
            hashMap.put("resizeDownRight", 1017);
            hashMap.put("resizeLeft", 1014);
            hashMap.put("resizeLeftRight", 1014);
            hashMap.put("resizeRight", 1014);
            hashMap.put("resizeRow", 1015);
            hashMap.put("resizeUp", 1015);
            hashMap.put("resizeUpDown", 1015);
            hashMap.put("resizeUpLeft", 1017);
            hashMap.put("resizeUpRight", 1016);
            hashMap.put("resizeUpLeftDownRight", 1017);
            hashMap.put("resizeUpRightDownLeft", 1016);
            hashMap.put("verticalText", 1009);
            hashMap.put("wait", 1004);
            hashMap.put("zoomIn", 1018);
            hashMap.put("zoomOut", 1019);
            B.d.f57g = hashMap;
        }
        orDefault = B.d.f57g.getOrDefault(str, 1000);
        systemIcon = PointerIcon.getSystemIcon(((u) ((O1.a) dVar.f59b)).getContext(), ((Integer) orDefault).intValue());
        aVar.setPointerIcon(systemIcon);
    }

    public K.d f(Object obj, kotlin.jvm.internal.d dVar, Activity activity, P.b bVar) {
        Object newProxyInstance = Proxy.newProxyInstance((ClassLoader) this.f393b, new Class[]{r()}, new K.c(dVar, bVar));
        kotlin.jvm.internal.i.d(newProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, r()).invoke(obj, activity, newProxyInstance);
        return new K.d(obj.getClass().getMethod("removeWindowLayoutInfoListener", r()), obj, newProxyInstance);
    }

    @Override // e.InterfaceC0533b
    public void g(Object obj) {
        C0532a c0532a = (C0532a) obj;
        J j3 = (J) this.f393b;
        F f3 = (F) j3.f5979E.pollLast();
        if (f3 == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        L1.m mVar = j3.f5991c;
        String str = f3.f5970a;
        AbstractComponentCallbacksC0856t g3 = mVar.g(str);
        if (g3 == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        g3.v(f3.f5971b, c0532a.f4732a, c0532a.f4733b);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // M1.m
    public void i(B.d dVar, L1.i iVar) {
        char c3;
        boolean z3;
        ByteBuffer byteBuffer;
        int i3;
        double d;
        double d3;
        char c4;
        Bundle bundle;
        int i4 = 0;
        switch (this.f392a) {
            case 5:
                ((C0550d) this.f393b).getClass();
                return;
            case 6:
                d0.j jVar = (d0.j) this.f393b;
                if (((i) jVar.f4627b) != null) {
                    String str = (String) dVar.f59b;
                    try {
                        if (str.hashCode() == -1307105544 && str.equals("activateSystemCursor")) {
                            try {
                                ((i) jVar.f4627b).e((String) ((HashMap) dVar.f60c).get("kind"));
                                iVar.c(Boolean.TRUE);
                            } catch (Exception e3) {
                                iVar.a(null, "error", "Error when setting cursors: " + e3.getMessage());
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        iVar.a(null, "error", "Unhandled error: " + e4.getMessage());
                        return;
                    }
                }
                return;
            case 7:
                B.d dVar2 = (B.d) this.f393b;
                if (((io.flutter.plugin.platform.m) dVar2.f60c) != null) {
                    String str2 = (String) dVar.f59b;
                    str2.getClass();
                    Object obj = dVar.f60c;
                    switch (str2.hashCode()) {
                        case -1352294148:
                            if (str2.equals("create")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1019779949:
                            if (str2.equals("offset")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -934437708:
                            if (str2.equals("resize")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -756050293:
                            if (str2.equals("clearFocus")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -308988850:
                            if (str2.equals("synchronizeToNativeViewHierarchy")) {
                                c3 = 4;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 110550847:
                            if (str2.equals("touch")) {
                                c3 = 5;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 576796989:
                            if (str2.equals("setDirection")) {
                                c3 = 6;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1671767583:
                            if (str2.equals("dispose")) {
                                c3 = 7;
                                break;
                            }
                            c3 = 65535;
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case 0:
                            Map map = (Map) obj;
                            if (map.containsKey("hybrid") && ((Boolean) map.get("hybrid")).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (map.containsKey("params")) {
                                byteBuffer = ByteBuffer.wrap((byte[]) map.get("params"));
                            } else {
                                byteBuffer = null;
                            }
                            try {
                                if (z3) {
                                    L1.f fVar = new L1.f(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), 3, byteBuffer);
                                    n nVar = (n) ((io.flutter.plugin.platform.m) dVar2.f60c).f5082a;
                                    nVar.getClass();
                                    n.d(19);
                                    n.a(nVar, fVar);
                                    nVar.b(fVar, false);
                                    n.d(19);
                                    iVar.c(null);
                                    return;
                                }
                                if (map.containsKey("hybridFallback") && ((Boolean) map.get("hybridFallback")).booleanValue()) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    i3 = 2;
                                } else {
                                    i3 = 1;
                                }
                                int intValue = ((Integer) map.get("id")).intValue();
                                String str3 = (String) map.get("viewType");
                                if (map.containsKey("top")) {
                                    d = ((Double) map.get("top")).doubleValue();
                                } else {
                                    d = 0.0d;
                                }
                                if (map.containsKey("left")) {
                                    d3 = ((Double) map.get("left")).doubleValue();
                                } else {
                                    d3 = 0.0d;
                                }
                                long d4 = ((io.flutter.plugin.platform.m) dVar2.f60c).d(new L1.f(intValue, str3, d, d3, ((Double) map.get("width")).doubleValue(), ((Double) map.get("height")).doubleValue(), ((Integer) map.get("direction")).intValue(), i3, byteBuffer));
                                if (d4 == -2) {
                                    if (i4 != 0) {
                                        iVar.c(null);
                                        return;
                                    }
                                    throw new AssertionError("Platform view attempted to fall back to hybrid mode when not requested.");
                                }
                                iVar.c(Long.valueOf(d4));
                                return;
                            } catch (IllegalStateException e5) {
                                iVar.a(null, "error", Log.getStackTraceString(e5));
                                return;
                            }
                        case 1:
                            Map map2 = (Map) obj;
                            try {
                                ((io.flutter.plugin.platform.m) dVar2.f60c).g(((Integer) map2.get("id")).intValue(), ((Double) map2.get("top")).doubleValue(), ((Double) map2.get("left")).doubleValue());
                                iVar.c(null);
                                return;
                            } catch (IllegalStateException e6) {
                                iVar.a(null, "error", Log.getStackTraceString(e6));
                                return;
                            }
                        case 2:
                            Map map3 = (Map) obj;
                            try {
                                ((io.flutter.plugin.platform.m) dVar2.f60c).i(new L1.g(((Integer) map3.get("id")).intValue(), ((Double) map3.get("width")).doubleValue(), ((Double) map3.get("height")).doubleValue()), new x(iVar, 2));
                                return;
                            } catch (IllegalStateException e7) {
                                iVar.a(null, "error", Log.getStackTraceString(e7));
                                return;
                            }
                        case 3:
                            try {
                                ((io.flutter.plugin.platform.m) dVar2.f60c).c(((Integer) obj).intValue());
                                iVar.c(null);
                                return;
                            } catch (IllegalStateException e8) {
                                iVar.a(null, "error", Log.getStackTraceString(e8));
                                return;
                            }
                        case 4:
                            try {
                                ((n) ((io.flutter.plugin.platform.m) dVar2.f60c).f5082a).f5099q = ((Boolean) obj).booleanValue();
                                iVar.c(null);
                                return;
                            } catch (IllegalStateException e9) {
                                iVar.a(null, "error", Log.getStackTraceString(e9));
                                return;
                            }
                        case 5:
                            List list = (List) obj;
                            try {
                                ((io.flutter.plugin.platform.m) dVar2.f60c).h(new L1.h(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                                iVar.c(null);
                                return;
                            } catch (IllegalStateException e10) {
                                iVar.a(null, "error", Log.getStackTraceString(e10));
                                return;
                            }
                        case 6:
                            Map map4 = (Map) obj;
                            try {
                                ((io.flutter.plugin.platform.m) dVar2.f60c).j(((Integer) map4.get("id")).intValue(), ((Integer) map4.get("direction")).intValue());
                                iVar.c(null);
                                return;
                            } catch (IllegalStateException e11) {
                                iVar.a(null, "error", Log.getStackTraceString(e11));
                                return;
                            }
                        case 7:
                            try {
                                ((io.flutter.plugin.platform.m) dVar2.f60c).e(((Integer) ((Map) obj).get("id")).intValue());
                                iVar.c(null);
                                return;
                            } catch (IllegalStateException e12) {
                                iVar.a(null, "error", Log.getStackTraceString(e12));
                                return;
                            }
                        default:
                            iVar.b();
                            return;
                    }
                }
                return;
            default:
                B.d dVar3 = (B.d) this.f393b;
                if (((i) dVar3.f60c) != null) {
                    String str4 = (String) dVar.f59b;
                    str4.getClass();
                    Object obj2 = dVar.f60c;
                    switch (str4.hashCode()) {
                        case -1779068172:
                            if (str4.equals("TextInput.setPlatformViewClient")) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1015421462:
                            if (str4.equals("TextInput.setEditingState")) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -37561188:
                            if (str4.equals("TextInput.setClient")) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 270476819:
                            if (str4.equals("TextInput.hide")) {
                                c4 = 3;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 270803918:
                            if (str4.equals("TextInput.show")) {
                                c4 = 4;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 649192816:
                            if (str4.equals("TextInput.sendAppPrivateCommand")) {
                                c4 = 5;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1204752139:
                            if (str4.equals("TextInput.setEditableSizeAndTransform")) {
                                c4 = 6;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1727570905:
                            if (str4.equals("TextInput.finishAutofillContext")) {
                                c4 = 7;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1904427655:
                            if (str4.equals("TextInput.clearClient")) {
                                c4 = '\b';
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 2113369584:
                            if (str4.equals("TextInput.requestAutofill")) {
                                c4 = '\t';
                                break;
                            }
                            c4 = 65535;
                            break;
                        default:
                            c4 = 65535;
                            break;
                    }
                    switch (c4) {
                        case 0:
                            try {
                                JSONObject jSONObject = (JSONObject) obj2;
                                int i5 = jSONObject.getInt("platformViewId");
                                boolean optBoolean = jSONObject.optBoolean("usesVirtualDisplay", false);
                                io.flutter.plugin.editing.j jVar2 = (io.flutter.plugin.editing.j) ((i) dVar3.f60c).f393b;
                                if (optBoolean) {
                                    View view = jVar2.f5040a;
                                    view.requestFocus();
                                    jVar2.f5043e = new io.flutter.plugin.editing.i(3, i5);
                                    jVar2.f5041b.restartInput(view);
                                    jVar2.f5047i = false;
                                } else {
                                    jVar2.getClass();
                                    jVar2.f5043e = new io.flutter.plugin.editing.i(4, i5);
                                    jVar2.f5048j = null;
                                }
                                iVar.c(null);
                                return;
                            } catch (JSONException e13) {
                                iVar.a(null, "error", e13.getMessage());
                                return;
                            }
                        case 1:
                            try {
                                ((i) dVar3.f60c).q(p.a((JSONObject) obj2));
                                iVar.c(null);
                                return;
                            } catch (JSONException e14) {
                                iVar.a(null, "error", e14.getMessage());
                                return;
                            }
                        case 2:
                            try {
                                JSONArray jSONArray = (JSONArray) obj2;
                                ((i) dVar3.f60c).o(jSONArray.getInt(0), L1.n.a(jSONArray.getJSONObject(1)));
                                iVar.c(null);
                                return;
                            } catch (NoSuchFieldException | JSONException e15) {
                                iVar.a(null, "error", e15.getMessage());
                                return;
                            }
                        case 3:
                            io.flutter.plugin.editing.j jVar3 = (io.flutter.plugin.editing.j) ((i) dVar3.f60c).f393b;
                            if (jVar3.f5043e.f5038a == 4) {
                                jVar3.d();
                            } else {
                                jVar3.d();
                                jVar3.f5041b.hideSoftInputFromWindow(jVar3.f5040a.getApplicationWindowToken(), 0);
                            }
                            iVar.c(null);
                            return;
                        case 4:
                            io.flutter.plugin.editing.j jVar4 = (io.flutter.plugin.editing.j) ((i) dVar3.f60c).f393b;
                            View view2 = jVar4.f5040a;
                            L1.n nVar2 = jVar4.f5044f;
                            InputMethodManager inputMethodManager = jVar4.f5041b;
                            if (nVar2 != null && nVar2.f889g.f895a == 11) {
                                jVar4.d();
                                inputMethodManager.hideSoftInputFromWindow(view2.getApplicationWindowToken(), 0);
                            } else {
                                view2.requestFocus();
                                inputMethodManager.showSoftInput(view2, 0);
                            }
                            iVar.c(null);
                            return;
                        case 5:
                            try {
                                JSONObject jSONObject2 = (JSONObject) obj2;
                                String string = jSONObject2.getString("action");
                                String string2 = jSONObject2.getString("data");
                                if (string2 != null && !string2.isEmpty()) {
                                    bundle = new Bundle();
                                    bundle.putString("data", string2);
                                } else {
                                    bundle = null;
                                }
                                io.flutter.plugin.editing.j jVar5 = (io.flutter.plugin.editing.j) ((i) dVar3.f60c).f393b;
                                jVar5.f5041b.sendAppPrivateCommand(jVar5.f5040a, string, bundle);
                                iVar.c(null);
                                return;
                            } catch (JSONException e16) {
                                iVar.a(null, "error", e16.getMessage());
                                return;
                            }
                        case 6:
                            try {
                                JSONObject jSONObject3 = (JSONObject) obj2;
                                double d5 = jSONObject3.getDouble("width");
                                double d6 = jSONObject3.getDouble("height");
                                JSONArray jSONArray2 = jSONObject3.getJSONArray("transform");
                                double[] dArr = new double[16];
                                while (i4 < 16) {
                                    dArr[i4] = jSONArray2.getDouble(i4);
                                    i4++;
                                }
                                ((i) dVar3.f60c).p(d5, d6, dArr);
                                iVar.c(null);
                                return;
                            } catch (JSONException e17) {
                                iVar.a(null, "error", e17.getMessage());
                                return;
                            }
                        case 7:
                            i iVar2 = (i) dVar3.f60c;
                            boolean booleanValue = ((Boolean) obj2).booleanValue();
                            if (Build.VERSION.SDK_INT >= 26) {
                                AutofillManager autofillManager = ((io.flutter.plugin.editing.j) iVar2.f393b).f5042c;
                                if (autofillManager != null) {
                                    if (booleanValue) {
                                        autofillManager.commit();
                                    } else {
                                        autofillManager.cancel();
                                    }
                                }
                            } else {
                                iVar2.getClass();
                            }
                            iVar.c(null);
                            return;
                        case '\b':
                            io.flutter.plugin.editing.j jVar6 = (io.flutter.plugin.editing.j) ((i) dVar3.f60c).f393b;
                            if (jVar6.f5043e.f5038a != 3) {
                                jVar6.f5046h.e(jVar6);
                                jVar6.d();
                                jVar6.f5044f = null;
                                jVar6.e(null);
                                jVar6.f5043e = new io.flutter.plugin.editing.i(1, 0);
                                jVar6.f5050l = null;
                            }
                            iVar.c(null);
                            return;
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            int i6 = Build.VERSION.SDK_INT;
                            io.flutter.plugin.editing.j jVar7 = (io.flutter.plugin.editing.j) ((i) dVar3.f60c).f393b;
                            if (i6 >= 26) {
                                if (jVar7.f5042c != null && jVar7.f5045g != null) {
                                    int[] iArr = new int[2];
                                    View view3 = jVar7.f5040a;
                                    view3.getLocationOnScreen(iArr);
                                    Rect rect = new Rect(jVar7.f5050l);
                                    rect.offset(iArr[0], iArr[1]);
                                    jVar7.f5042c.notifyViewEntered(view3, ((String) jVar7.f5044f.f892j.f881b).hashCode(), rect);
                                }
                            } else {
                                jVar7.getClass();
                            }
                            iVar.c(null);
                            return;
                        default:
                            iVar.b();
                            return;
                    }
                }
                return;
        }
    }

    public Z0.k j(b1.b bVar) {
        int g3 = V.g(bVar.A());
        C0173z c0173z = (C0173z) this.f393b;
        if (g3 != 0) {
            if (g3 != 1) {
                if (g3 == 2) {
                    b1.i D3 = bVar.D();
                    Z0.h p3 = c0173z.p(D3.y());
                    Z0.n u = C0173z.u(D3.z());
                    Z0.k kVar = new Z0.k(p3);
                    kVar.f2655c = u;
                    kVar.f2654b = 4;
                    kVar.f2656e = new Z0.l();
                    kVar.f2657f = 2;
                    return kVar;
                }
                AbstractC0708h.r("Unknown MaybeDocument %s", bVar);
                throw null;
            }
            r z3 = bVar.z();
            boolean B3 = bVar.B();
            Z0.h p4 = c0173z.p(z3.A());
            Z0.n u3 = C0173z.u(z3.B());
            Z0.l e3 = Z0.l.e(z3.z());
            Z0.k kVar2 = new Z0.k(p4);
            kVar2.a(u3, e3);
            if (B3) {
                kVar2.f2657f = 2;
            }
            return kVar2;
        }
        b1.d C3 = bVar.C();
        boolean B4 = bVar.B();
        Z0.k h3 = Z0.k.h(c0173z.p(C3.y()), C0173z.u(C3.z()));
        if (B4) {
            h3.f2657f = 2;
        }
        return h3;
    }

    public C0231i k(b1.k kVar) {
        int B3 = kVar.B();
        F0 C3 = kVar.C();
        C0173z c0173z = (C0173z) this.f393b;
        q qVar = new q(C3.y(), C3.z());
        int A3 = kVar.A();
        ArrayList arrayList = new ArrayList(A3);
        for (int i3 = 0; i3 < A3; i3++) {
            arrayList.add(c0173z.q(kVar.z(i3)));
        }
        ArrayList arrayList2 = new ArrayList(kVar.E());
        int i4 = 0;
        while (i4 < kVar.E()) {
            K0 D3 = kVar.D(i4);
            int i5 = i4 + 1;
            if (i5 < kVar.E() && kVar.D(i5).K()) {
                AbstractC0708h.B("TransformMutation should be preceded by a patch or set mutation", kVar.D(i4).L(), new Object[0]);
                I0 O2 = K0.O(D3);
                for (C0687z c0687z : kVar.D(i5).E().w()) {
                    O2.d();
                    K0.w((K0) O2.f4420b, c0687z);
                }
                arrayList2.add(c0173z.q((K0) O2.b()));
                i4 = i5;
            } else {
                arrayList2.add(c0173z.q(D3));
            }
            i4++;
        }
        return new C0231i(B3, qVar, arrayList, arrayList2);
    }

    public W l(b1.g gVar) {
        I t2;
        boolean z3;
        Z0.m Q2;
        int J3 = gVar.J();
        Z0.n u = C0173z.u(gVar.I());
        Z0.n u3 = C0173z.u(gVar.E());
        AbstractC0482m H2 = gVar.H();
        long F3 = gVar.F();
        int ordinal = gVar.K().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                x0 D3 = gVar.D();
                int y3 = D3.y();
                if (y3 == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("DocumentsTarget contained other than 1 document %d", z3, Integer.valueOf(y3));
                Z0.m l3 = Z0.m.l(D3.x());
                AbstractC0708h.B("Tried to deserialize invalid key %s", C0173z.Y(l3), l3);
                if (l3.f2642a.size() == 4) {
                    Q2 = Z0.m.f2660b;
                } else {
                    Q2 = C0173z.Q(l3);
                }
                t2 = new C(Q2, null).i();
            } else {
                AbstractC0708h.r("Unknown targetType %d", gVar.K());
                throw null;
            }
        } else {
            z0 G3 = gVar.G();
            t2 = C0173z.t(G3.y(), G3.z());
        }
        return new W(t2, J3, F3, A.f2256a, u, u3, H2, null);
    }

    public void m() {
        A1.b bVar = (A1.b) this.f393b;
        synchronized (bVar) {
            bVar.M();
            ((s) bVar.f6b).c(false);
        }
    }

    public void n() {
        A1.b bVar = (A1.b) this.f393b;
        synchronized (bVar) {
            bVar.M();
            ((s) bVar.f6b).c(true);
        }
    }

    public void o(int i3, L1.n nVar) {
        p pVar;
        io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) this.f393b;
        jVar.d();
        jVar.f5044f = nVar;
        jVar.f5043e = new io.flutter.plugin.editing.i(2, i3);
        jVar.f5046h.e(jVar);
        L1.m mVar = nVar.f892j;
        if (mVar != null) {
            pVar = (p) mVar.f883g;
        } else {
            pVar = null;
        }
        jVar.f5046h = new io.flutter.plugin.editing.f(pVar, jVar.f5040a);
        jVar.e(nVar);
        jVar.f5047i = true;
        if (jVar.f5043e.f5038a == 3) {
            jVar.f5053o = false;
        }
        jVar.f5050l = null;
        jVar.f5046h.a(jVar);
    }

    public void p(double d, double d3, double[] dArr) {
        boolean z3;
        io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) this.f393b;
        jVar.getClass();
        double[] dArr2 = new double[4];
        if (dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d) {
            z3 = true;
        } else {
            z3 = false;
        }
        double d4 = dArr[12];
        double d5 = dArr[15];
        double d6 = d4 / d5;
        dArr2[1] = d6;
        dArr2[0] = d6;
        double d7 = dArr[13] / d5;
        dArr2[3] = d7;
        dArr2[2] = d7;
        F.f fVar = new F.f(z3, dArr, dArr2);
        fVar.f(d, 0.0d);
        fVar.f(d, d3);
        fVar.f(0.0d, d3);
        double d8 = jVar.f5040a.getContext().getResources().getDisplayMetrics().density;
        jVar.f5050l = new Rect((int) (dArr2[0] * d8), (int) (dArr2[2] * d8), (int) Math.ceil(dArr2[1] * d8), (int) Math.ceil(dArr2[3] * d8));
    }

    public void q(p pVar) {
        p pVar2;
        int i3;
        int i4;
        io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) this.f393b;
        View view = jVar.f5040a;
        if (!jVar.f5047i && (pVar2 = jVar.f5052n) != null && (i3 = pVar2.d) >= 0 && (i4 = pVar2.f901e) > i3) {
            int i5 = i4 - i3;
            int i6 = pVar.f901e;
            int i7 = pVar.d;
            boolean z3 = true;
            if (i5 == i6 - i7) {
                int i8 = 0;
                while (true) {
                    if (i8 < i5) {
                        if (pVar2.f898a.charAt(i8 + i3) != pVar.f898a.charAt(i8 + i7)) {
                            break;
                        }
                        i8++;
                    } else {
                        z3 = false;
                        break;
                    }
                }
            }
            jVar.f5047i = z3;
        }
        jVar.f5052n = pVar;
        jVar.f5046h.f(pVar);
        if (jVar.f5047i) {
            jVar.f5041b.restartInput(view);
            jVar.f5047i = false;
        }
    }

    public Class r() {
        Class<?> loadClass = ((ClassLoader) this.f393b).loadClass("java.util.function.Consumer");
        kotlin.jvm.internal.i.d(loadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return loadClass;
    }

    public void s(b0 b0Var, byte[] bArr) {
        AbstractC0582b.c();
        try {
            String str = "/" + ((String) ((C0354j) this.f393b).f3521j.d);
            if (bArr != null) {
                ((C0354j) this.f393b).f3528q = true;
                str = str + "?" + G0.e.f617c.c(bArr);
            }
            synchronized (((C0354j) this.f393b).f3525n.f3516w) {
                C0353i.k(((C0354j) this.f393b).f3525n, b0Var, str);
            }
            AbstractC0582b.f4952a.getClass();
        } catch (Throwable th) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public String toString() {
        switch (this.f392a) {
            case 14:
                return (String) this.f393b;
            default:
                return super.toString();
        }
    }

    public i(int i3) {
        Handler handler;
        this.f392a = i3;
        switch (i3) {
            case 3:
                Looper mainLooper = Looper.getMainLooper();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = Handler.createAsync(mainLooper);
                } else {
                    handler = new Handler(mainLooper);
                }
                this.f393b = handler;
                return;
            case 11:
                return;
            default:
                this.f393b = new HashMap();
                return;
        }
    }

    public i(E1.b bVar) {
        this.f392a = 8;
        new A1.b((Object) bVar, (Object) "flutter/scribe", (Object) M1.k.f1055b).j0(new j1.c(this, 7));
    }
}
