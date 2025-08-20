package C1;

import B2.InterfaceC0011e0;
import B2.Z;
import B2.s0;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import e0.C0545i;
import e1.AbstractC0553g;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import l2.C0631j;
import l2.InterfaceC0630i;
import n0.AbstractC0644a;
import y.V;
/* loaded from: classes.dex */
public final class u extends FrameLayout implements O1.a, G {

    /* renamed from: a  reason: collision with root package name */
    public final C0049l f305a;

    /* renamed from: b  reason: collision with root package name */
    public final n f306b;

    /* renamed from: c  reason: collision with root package name */
    public C0047j f307c;
    public View d;

    /* renamed from: e  reason: collision with root package name */
    public View f308e;

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f309f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f310g;

    /* renamed from: h  reason: collision with root package name */
    public D1.c f311h;

    /* renamed from: i  reason: collision with root package name */
    public final HashSet f312i;

    /* renamed from: j  reason: collision with root package name */
    public B.d f313j;

    /* renamed from: k  reason: collision with root package name */
    public io.flutter.plugin.editing.j f314k;

    /* renamed from: l  reason: collision with root package name */
    public io.flutter.plugin.editing.g f315l;

    /* renamed from: m  reason: collision with root package name */
    public N1.a f316m;

    /* renamed from: n  reason: collision with root package name */
    public A1.b f317n;

    /* renamed from: o  reason: collision with root package name */
    public C0038a f318o;

    /* renamed from: p  reason: collision with root package name */
    public io.flutter.view.j f319p;

    /* renamed from: q  reason: collision with root package name */
    public TextServicesManager f320q;

    /* renamed from: r  reason: collision with root package name */
    public C0545i f321r;

    /* renamed from: s  reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.j f322s;

    /* renamed from: t  reason: collision with root package name */
    public final d0.j f323t;
    public final s u;

    /* renamed from: v  reason: collision with root package name */
    public final C0043f f324v;

    /* renamed from: w  reason: collision with root package name */
    public r f325w;

    /* renamed from: x  reason: collision with root package name */
    public w f326x;

    /* JADX WARN: Type inference failed for: r3v7, types: [C1.w, java.lang.Object] */
    public u(AbstractActivityC0042e abstractActivityC0042e, C0049l c0049l) {
        super(abstractActivityC0042e, null);
        this.f309f = new HashSet();
        this.f312i = new HashSet();
        this.f322s = new io.flutter.embedding.engine.renderer.j();
        this.f323t = new d0.j(this, 1);
        this.u = new s(this, new Handler(Looper.getMainLooper()), 0);
        this.f324v = new C0043f(this, 2);
        this.f326x = new Object();
        this.f305a = c0049l;
        this.d = c0049l;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final void a() {
        SparseArray sparseArray;
        int size;
        Objects.toString(this.f311h);
        if (!c()) {
            return;
        }
        Iterator it = this.f312i.iterator();
        if (!it.hasNext()) {
            getContext().getContentResolver().unregisterContentObserver(this.u);
            io.flutter.plugin.platform.n nVar = this.f311h.f368r;
            int i3 = 0;
            while (true) {
                SparseArray sparseArray2 = nVar.f5096n;
                if (i3 >= sparseArray2.size()) {
                    break;
                }
                nVar.d.removeView((io.flutter.plugin.platform.i) sparseArray2.valueAt(i3));
                i3++;
            }
            int i4 = 0;
            while (true) {
                SparseArray sparseArray3 = nVar.f5094l;
                if (i4 >= sparseArray3.size()) {
                    break;
                }
                nVar.d.removeView((H1.b) sparseArray3.valueAt(i4));
                i4++;
            }
            nVar.c();
            if (nVar.d == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                int i5 = 0;
                while (true) {
                    sparseArray = nVar.f5095m;
                    if (i5 >= sparseArray.size()) {
                        break;
                    }
                    nVar.d.removeView((View) sparseArray.valueAt(i5));
                    i5++;
                }
                sparseArray.clear();
            }
            nVar.d = null;
            nVar.f5098p = false;
            int i6 = 0;
            while (true) {
                SparseArray sparseArray4 = nVar.f5093k;
                if (i6 >= sparseArray4.size()) {
                    break;
                }
                ((io.flutter.plugin.platform.g) sparseArray4.valueAt(i6)).getClass();
                i6++;
            }
            this.f311h.f368r.f5090h.f5054a = null;
            io.flutter.view.j jVar = this.f319p;
            jVar.u = true;
            jVar.f5214e.f5090h.f5054a = null;
            jVar.f5228s = null;
            AccessibilityManager accessibilityManager = jVar.f5213c;
            accessibilityManager.removeAccessibilityStateChangeListener(jVar.f5231w);
            accessibilityManager.removeTouchExplorationStateChangeListener(jVar.f5232x);
            jVar.f5215f.unregisterContentObserver(jVar.f5233y);
            A1.b bVar = jVar.f5212b;
            bVar.f7c = null;
            ((FlutterJNI) bVar.f6b).setAccessibilityDelegate(null);
            this.f319p = null;
            this.f314k.f5041b.restartInput(this);
            this.f314k.c();
            if (((HashSet) this.f317n.f6b).size() > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + String.valueOf(size) + " unhandled redispatch event(s).");
            }
            io.flutter.plugin.editing.g gVar = this.f315l;
            if (gVar != null) {
                gVar.f5028a.f4759b = null;
                SpellCheckerSession spellCheckerSession = gVar.f5030c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            B.d dVar = this.f313j;
            if (dVar != null) {
                ((d0.j) dVar.f60c).f4627b = null;
            }
            io.flutter.embedding.engine.renderer.k kVar = this.f311h.f353b;
            this.f310g = false;
            kVar.f4988a.removeIsDisplayingFlutterUiListener(this.f324v);
            kVar.g();
            kVar.f4988a.setSemanticsEnabled(false);
            View view = this.f308e;
            if (view != null && this.d == this.f307c) {
                this.d = view;
            }
            this.d.c();
            C0047j c0047j = this.f307c;
            if (c0047j != null) {
                c0047j.f285a.close();
                removeView(this.f307c);
                this.f307c = null;
            }
            this.f308e = null;
            this.f311h = null;
            return;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        L1.m mVar;
        L1.m mVar2;
        CharSequence textValue;
        io.flutter.plugin.editing.j jVar = this.f314k;
        if (Build.VERSION.SDK_INT < 26) {
            jVar.getClass();
            return;
        }
        L1.n nVar = jVar.f5044f;
        if (nVar != null && jVar.f5045g != null && (mVar = nVar.f892j) != null) {
            HashMap hashMap = new HashMap();
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                L1.n nVar2 = (L1.n) jVar.f5045g.get(sparseArray.keyAt(i3));
                if (nVar2 != null && (mVar2 = nVar2.f892j) != null) {
                    textValue = AbstractC0553g.c(sparseArray.valueAt(i3)).getTextValue();
                    String charSequence = textValue.toString();
                    L1.p pVar = new L1.p(charSequence, charSequence.length(), charSequence.length(), -1, -1);
                    String str = (String) mVar2.f881b;
                    if (str.equals((String) mVar.f881b)) {
                        jVar.f5046h.f(pVar);
                    } else {
                        hashMap.put(str, pVar);
                    }
                }
            }
            int i4 = jVar.f5043e.f5039b;
            B.d dVar = jVar.d;
            dVar.getClass();
            String.valueOf(hashMap.size());
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry : hashMap.entrySet()) {
                L1.p pVar2 = (L1.p) entry.getValue();
                hashMap2.put((String) entry.getKey(), B.d.l(pVar2.f898a, pVar2.f899b, pVar2.f900c, -1, -1));
            }
            ((A1.b) dVar.f59b).W("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i4), hashMap2), null);
        }
    }

    public final void b() {
        C0049l c0049l = this.f305a;
        if (c0049l != null) {
            addView(c0049l);
        } else {
            n nVar = this.f306b;
            if (nVar != null) {
                addView(nVar);
            } else {
                addView(this.f307c);
            }
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final boolean c() {
        D1.c cVar = this.f311h;
        if (cVar != null) {
            if (cVar.f353b == this.d.getAttachedRenderer()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        D1.c cVar = this.f311h;
        if (cVar != null) {
            io.flutter.plugin.platform.n nVar = cVar.f368r;
            if (view == null) {
                nVar.getClass();
                return false;
            }
            HashMap hashMap = nVar.f5092j;
            if (!hashMap.containsKey(view.getContext())) {
                return false;
            }
            View view2 = (View) hashMap.get(view.getContext());
            if (view2 == view) {
                return true;
            }
            return view2.checkInputConnectionProxy(view);
        }
        return super.checkInputConnectionProxy(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
        if (r1 != false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c7  */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, C1.q] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.u.d():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        if ((c() && this.f317n.T(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public final void e() {
        if (!c()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f3 = getResources().getDisplayMetrics().density;
        io.flutter.embedding.engine.renderer.j jVar = this.f322s;
        jVar.f4971a = f3;
        jVar.f4985p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        io.flutter.embedding.engine.renderer.k kVar = this.f311h.f353b;
        kVar.getClass();
        if (jVar.f4972b > 0 && jVar.f4973c > 0 && jVar.f4971a > 0.0f) {
            ArrayList arrayList = jVar.f4986q;
            arrayList.size();
            ArrayList arrayList2 = jVar.f4987r;
            arrayList2.size();
            int size = arrayList2.size() + arrayList.size();
            int[] iArr = new int[size * 4];
            int[] iArr2 = new int[size];
            int[] iArr3 = new int[size];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                io.flutter.embedding.engine.renderer.c cVar = (io.flutter.embedding.engine.renderer.c) arrayList.get(i3);
                int i4 = i3 * 4;
                Rect rect = cVar.f4955a;
                iArr[i4] = rect.left;
                iArr[i4 + 1] = rect.top;
                iArr[i4 + 2] = rect.right;
                iArr[i4 + 3] = rect.bottom;
                iArr2[i3] = V.g(cVar.f4956b);
                iArr3[i3] = V.g(cVar.f4957c);
            }
            int size2 = arrayList.size() * 4;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                io.flutter.embedding.engine.renderer.c cVar2 = (io.flutter.embedding.engine.renderer.c) arrayList2.get(i5);
                int i6 = (i5 * 4) + size2;
                Rect rect2 = cVar2.f4955a;
                iArr[i6] = rect2.left;
                iArr[i6 + 1] = rect2.top;
                iArr[i6 + 2] = rect2.right;
                iArr[i6 + 3] = rect2.bottom;
                iArr2[arrayList.size() + i5] = V.g(cVar2.f4956b);
                iArr3[arrayList.size() + i5] = V.g(cVar2.f4957c);
            }
            kVar.f4988a.setViewportMetrics(jVar.f4971a, jVar.f4972b, jVar.f4973c, jVar.d, jVar.f4974e, jVar.f4975f, jVar.f4976g, jVar.f4977h, jVar.f4978i, jVar.f4979j, jVar.f4980k, jVar.f4981l, jVar.f4982m, jVar.f4983n, jVar.f4984o, jVar.f4985p, iArr, iArr2, iArr3);
        }
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.j jVar = this.f319p;
        if (jVar != null && jVar.f5213c.isEnabled()) {
            return this.f319p;
        }
        return null;
    }

    public D1.c getAttachedFlutterEngine() {
        return this.f311h;
    }

    public M1.f getBinaryMessenger() {
        return this.f311h.f354c;
    }

    public C0047j getCurrentImageSurface() {
        return this.f307c;
    }

    public io.flutter.embedding.engine.renderer.j getViewportMetrics() {
        return this.f322s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x01b0, code lost:
        r1 = r16.getDisplayCutout();
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.WindowInsets onApplyWindowInsets(android.view.WindowInsets r16) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.u.onApplyWindowInsets(android.view.WindowInsets):android.view.WindowInsets");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C0545i c0545i;
        super.onAttachedToWindow();
        try {
            N.g gVar = N.h.f1086e;
            Context context = getContext();
            gVar.getClass();
            c0545i = new C0545i(new B.d(N.g.a(context)), 1);
        } catch (NoClassDefFoundError unused) {
            c0545i = null;
        }
        this.f321r = c0545i;
        Activity o3 = AbstractC0644a.o(getContext());
        C0545i c0545i2 = this.f321r;
        if (c0545i2 != null && o3 != null) {
            this.f325w = new r(this, 0);
            Executor executor = m.h.getMainExecutor(getContext());
            r consumer = this.f325w;
            B.d dVar = (B.d) c0545i2.f4759b;
            kotlin.jvm.internal.i.e(executor, "executor");
            kotlin.jvm.internal.i.e(consumer, "consumer");
            N.b bVar = (N.b) dVar.f59b;
            bVar.getClass();
            N.j jVar = new N.j(bVar, o3, null);
            C0631j c0631j = C0631j.f5426a;
            E2.b bVar2 = new E2.b(jVar, c0631j, -2, 1);
            I2.d dVar2 = B2.M.f98a;
            s0 s0Var = G2.o.f667a;
            if (s0Var.get(B2.B.f77b) == null) {
                if (!s0Var.equals(c0631j)) {
                    InterfaceC0630i plus = s0Var.plus(c0631j);
                    if (!kotlin.jvm.internal.i.a(plus, c0631j)) {
                        bVar2 = new E2.b(bVar2.f533g, plus, -2, 1);
                    }
                }
                B.d dVar3 = (B.d) dVar.f60c;
                dVar3.getClass();
                ReentrantLock reentrantLock = (ReentrantLock) dVar3.f59b;
                reentrantLock.lock();
                LinkedHashMap linkedHashMap = (LinkedHashMap) dVar3.f60c;
                try {
                    if (linkedHashMap.get(consumer) == null) {
                        linkedHashMap.put(consumer, B2.E.p(B2.E.b(new Z(executor)), new L.a(bVar2, consumer, null)));
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            }
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + s0Var).toString());
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f311h != null) {
            this.f316m.b(configuration);
            d();
            AbstractC0644a.b(getContext(), this.f311h);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r11) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.u.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        r rVar;
        C0545i c0545i = this.f321r;
        if (c0545i != null && (rVar = this.f325w) != null) {
            B.d dVar = (B.d) ((B.d) c0545i.f4759b).f60c;
            dVar.getClass();
            ReentrantLock reentrantLock = (ReentrantLock) dVar.f59b;
            reentrantLock.lock();
            LinkedHashMap linkedHashMap = (LinkedHashMap) dVar.f60c;
            try {
                InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) linkedHashMap.get(rVar);
                if (interfaceC0011e0 != null) {
                    interfaceC0011e0.cancel(null);
                }
                InterfaceC0011e0 interfaceC0011e02 = (InterfaceC0011e0) linkedHashMap.remove(rVar);
            } finally {
                reentrantLock.unlock();
            }
        }
        this.f325w = null;
        this.f321r = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean z3;
        if (c()) {
            C0038a c0038a = this.f318o;
            Context context = getContext();
            c0038a.getClass();
            boolean isFromSource = motionEvent.isFromSource(2);
            if (motionEvent.getActionMasked() != 7 && motionEvent.getActionMasked() != 8) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (isFromSource && z3) {
                int b3 = C0038a.b(motionEvent.getActionMasked());
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                c0038a.a(motionEvent, motionEvent.getActionIndex(), b3, 0, C0038a.f259f, allocateDirect, context);
                if (allocateDirect.position() % 288 == 0) {
                    c0038a.f260a.f4988a.dispatchPointerDataPacket(allocateDirect, allocateDirect.position());
                    return true;
                }
                throw new AssertionError("Packet position is not on field boundary.");
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        if (!c()) {
            return super.onHoverEvent(motionEvent);
        }
        return this.f319p.e(motionEvent, false);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i3) {
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i3);
        io.flutter.plugin.editing.j jVar = this.f314k;
        if (Build.VERSION.SDK_INT >= 26) {
            if (jVar.f5045g != null) {
                String str = (String) jVar.f5044f.f892j.f881b;
                AutofillId autofillId = viewStructure.getAutofillId();
                for (int i4 = 0; i4 < jVar.f5045g.size(); i4++) {
                    int keyAt = jVar.f5045g.keyAt(i4);
                    L1.m mVar = ((L1.n) jVar.f5045g.valueAt(i4)).f892j;
                    if (mVar != null) {
                        viewStructure.addChildCount(1);
                        ViewStructure newChild = viewStructure.newChild(i4);
                        newChild.setAutofillId(autofillId, keyAt);
                        String[] strArr = (String[]) mVar.d;
                        if (strArr.length > 0) {
                            newChild.setAutofillHints(strArr);
                        }
                        newChild.setAutofillType(1);
                        newChild.setVisibility(0);
                        String str2 = (String) mVar.f882c;
                        if (str2 != null) {
                            newChild.setHint(str2);
                        }
                        if (str.hashCode() == keyAt && (rect = jVar.f5050l) != null) {
                            newChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), jVar.f5050l.height());
                            newChild.setAutofillValue(AutofillValue.forText(jVar.f5046h));
                        } else {
                            newChild.setDimens(0, 0, 0, 0, 1, 1);
                            newChild.setAutofillValue(AutofillValue.forText(((L1.p) mVar.f883g).f898a));
                        }
                    }
                }
                return;
            }
            return;
        }
        jVar.getClass();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        io.flutter.embedding.engine.renderer.j jVar = this.f322s;
        jVar.f4972b = i3;
        jVar.f4973c = i4;
        e();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!c()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        this.f318o.d(motionEvent, C0038a.f259f);
        return true;
    }

    public void setDelegate(w wVar) {
        this.f326x = wVar;
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        View view = this.d;
        if (view instanceof C0049l) {
            ((C0049l) view).setVisibility(i3);
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List, java.lang.Object] */
    public void setWindowInfoListenerDisplayFeatures(N.k kVar) {
        N.b bVar;
        int i3;
        ?? r8 = kVar.f1092a;
        ArrayList arrayList = new ArrayList();
        for (N.c cVar : r8) {
            cVar.f1074a.c().toString();
            K.b bVar2 = cVar.f1074a;
            int b3 = bVar2.b();
            N.b bVar3 = N.b.d;
            if (b3 != 0 && bVar2.a() != 0) {
                bVar = bVar3;
            } else {
                bVar = N.b.f1067c;
            }
            int i4 = 2;
            if (bVar == bVar3) {
                i3 = 3;
            } else {
                i3 = 2;
            }
            N.b bVar4 = N.b.f1068g;
            N.b bVar5 = cVar.f1076c;
            if (bVar5 != bVar4) {
                if (bVar5 == N.b.f1069h) {
                    i4 = 3;
                } else {
                    i4 = 1;
                }
            }
            arrayList.add(new io.flutter.embedding.engine.renderer.c(bVar2.c(), i3, i4));
        }
        ArrayList arrayList2 = this.f322s.f4986q;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        e();
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [C1.w, java.lang.Object] */
    public u(AbstractActivityC0042e abstractActivityC0042e, n nVar) {
        super(abstractActivityC0042e, null);
        this.f309f = new HashSet();
        this.f312i = new HashSet();
        this.f322s = new io.flutter.embedding.engine.renderer.j();
        this.f323t = new d0.j(this, 1);
        this.u = new s(this, new Handler(Looper.getMainLooper()), 0);
        this.f324v = new C0043f(this, 2);
        this.f326x = new Object();
        this.f306b = nVar;
        this.d = nVar;
        b();
    }
}
