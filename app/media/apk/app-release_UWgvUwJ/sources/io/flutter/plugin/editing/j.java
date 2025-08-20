package io.flutter.plugin.editing;

import L1.m;
import L1.n;
import L1.p;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import e1.AbstractC0553g;
/* loaded from: classes.dex */
public final class j implements e {

    /* renamed from: a  reason: collision with root package name */
    public final View f5040a;

    /* renamed from: b  reason: collision with root package name */
    public final InputMethodManager f5041b;

    /* renamed from: c  reason: collision with root package name */
    public final AutofillManager f5042c;
    public final B.d d;

    /* renamed from: e  reason: collision with root package name */
    public i f5043e = new i(1, 0);

    /* renamed from: f  reason: collision with root package name */
    public n f5044f;

    /* renamed from: g  reason: collision with root package name */
    public SparseArray f5045g;

    /* renamed from: h  reason: collision with root package name */
    public f f5046h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5047i;

    /* renamed from: j  reason: collision with root package name */
    public InputConnection f5048j;

    /* renamed from: k  reason: collision with root package name */
    public final io.flutter.plugin.platform.n f5049k;

    /* renamed from: l  reason: collision with root package name */
    public Rect f5050l;

    /* renamed from: m  reason: collision with root package name */
    public final ImeSyncDeferringInsetsCallback f5051m;

    /* renamed from: n  reason: collision with root package name */
    public p f5052n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f5053o;

    public j(View view, B.d dVar, D1.i iVar, io.flutter.plugin.platform.n nVar) {
        this.f5040a = view;
        this.f5046h = new f(null, view);
        this.f5041b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            this.f5042c = AbstractC0553g.a(view.getContext().getSystemService(AbstractC0553g.g()));
        } else {
            this.f5042c = null;
        }
        if (i3 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.f5051m = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
        }
        this.d = dVar;
        dVar.f60c = new D1.i(this, 19);
        ((A1.b) dVar.f59b).W("TextInputClient.requestExistingInputState", null, null);
        this.f5049k = nVar;
        nVar.f5088f = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
        if (r10 == r0.f901e) goto L42;
     */
    @Override // io.flutter.plugin.editing.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r17) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.editing.j.a(boolean):void");
    }

    public final void b(int i3) {
        i iVar = this.f5043e;
        int i4 = iVar.f5038a;
        if ((i4 == 3 || i4 == 4) && iVar.f5039b == i3) {
            this.f5043e = new i(1, 0);
            d();
            View view = this.f5040a;
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            InputMethodManager inputMethodManager = this.f5041b;
            inputMethodManager.hideSoftInputFromWindow(applicationWindowToken, 0);
            inputMethodManager.restartInput(view);
            this.f5047i = false;
        }
    }

    public final void c() {
        this.f5049k.f5088f = null;
        this.d.f60c = null;
        d();
        this.f5046h.e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f5051m;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public final void d() {
        AutofillManager autofillManager;
        n nVar;
        m mVar;
        if (Build.VERSION.SDK_INT >= 26 && (autofillManager = this.f5042c) != null && (nVar = this.f5044f) != null && (mVar = nVar.f892j) != null && this.f5045g != null) {
            autofillManager.notifyViewExited(this.f5040a, ((String) mVar.f881b).hashCode());
        }
    }

    public final void e(n nVar) {
        m mVar;
        AutofillValue forText;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (nVar != null && (mVar = nVar.f892j) != null) {
            SparseArray sparseArray = new SparseArray();
            this.f5045g = sparseArray;
            n[] nVarArr = nVar.f894l;
            if (nVarArr == null) {
                sparseArray.put(((String) mVar.f881b).hashCode(), nVar);
                return;
            }
            for (n nVar2 : nVarArr) {
                m mVar2 = nVar2.f892j;
                if (mVar2 != null) {
                    SparseArray sparseArray2 = this.f5045g;
                    String str = (String) mVar2.f881b;
                    sparseArray2.put(str.hashCode(), nVar2);
                    AutofillManager autofillManager = this.f5042c;
                    int hashCode = str.hashCode();
                    forText = AutofillValue.forText(((p) mVar2.f883g).f898a);
                    autofillManager.notifyValueChanged(this.f5040a, hashCode, forText);
                }
            }
            return;
        }
        this.f5045g = null;
    }
}
