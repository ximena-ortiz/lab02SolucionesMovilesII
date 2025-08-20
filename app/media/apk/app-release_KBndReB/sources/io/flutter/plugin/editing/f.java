package io.flutter.plugin.editing;

import L1.p;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class f extends SpannableStringBuilder {

    /* renamed from: a  reason: collision with root package name */
    public int f5017a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f5018b = 0;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f5019c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f5020e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public String f5021f;

    /* renamed from: i  reason: collision with root package name */
    public String f5022i;

    /* renamed from: j  reason: collision with root package name */
    public int f5023j;

    /* renamed from: k  reason: collision with root package name */
    public int f5024k;

    /* renamed from: l  reason: collision with root package name */
    public int f5025l;

    /* renamed from: m  reason: collision with root package name */
    public int f5026m;

    /* renamed from: n  reason: collision with root package name */
    public final d f5027n;

    public f(p pVar, View view) {
        this.f5027n = new d(view, this);
        if (pVar != null) {
            f(pVar);
        }
    }

    public final void a(e eVar) {
        if (this.f5018b > 0) {
            Log.e("ListenableEditingState", "adding a listener " + eVar.toString() + " in a listener callback");
        }
        if (this.f5017a > 0) {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.d.add(eVar);
            return;
        }
        this.f5019c.add(eVar);
    }

    public final void b() {
        this.f5017a++;
        if (this.f5018b > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f5017a == 1 && !this.f5019c.isEmpty()) {
            this.f5022i = toString();
            this.f5023j = Selection.getSelectionStart(this);
            this.f5024k = Selection.getSelectionEnd(this);
            this.f5025l = BaseInputConnection.getComposingSpanStart(this);
            this.f5026m = BaseInputConnection.getComposingSpanEnd(this);
        }
    }

    public final void c() {
        boolean z3;
        int i3 = this.f5017a;
        if (i3 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f5019c;
        ArrayList arrayList2 = this.d;
        if (i3 == 1) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                this.f5018b++;
                ((e) it.next()).a(true);
                this.f5018b--;
            }
            if (!arrayList.isEmpty()) {
                String.valueOf(arrayList.size());
                boolean z4 = !toString().equals(this.f5022i);
                boolean z5 = false;
                if (this.f5023j == Selection.getSelectionStart(this) && this.f5024k == Selection.getSelectionEnd(this)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (this.f5025l != BaseInputConnection.getComposingSpanStart(this) || this.f5026m != BaseInputConnection.getComposingSpanEnd(this)) {
                    z5 = true;
                }
                d(z4, z3, z5);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.f5017a--;
    }

    public final void d(boolean z3, boolean z4, boolean z5) {
        if (z3 || z4 || z5) {
            Iterator it = this.f5019c.iterator();
            while (it.hasNext()) {
                this.f5018b++;
                ((e) it.next()).a(z3);
                this.f5018b--;
            }
        }
    }

    public final void e(e eVar) {
        if (this.f5018b > 0) {
            Log.e("ListenableEditingState", "removing a listener " + eVar.toString() + " in a listener callback");
        }
        this.f5019c.remove(eVar);
        if (this.f5017a > 0) {
            this.d.remove(eVar);
        }
    }

    public final void f(p pVar) {
        int i3;
        b();
        replace(0, length(), (CharSequence) pVar.f898a);
        int i4 = pVar.f899b;
        if (i4 >= 0) {
            Selection.setSelection(this, i4, pVar.f900c);
        } else {
            Selection.removeSelection(this);
        }
        int i5 = pVar.d;
        if (i5 >= 0 && i5 < (i3 = pVar.f901e)) {
            this.f5027n.setComposingRegion(i5, i3);
        } else {
            BaseInputConnection.removeComposingSpans(this);
        }
        this.f5020e.clear();
        c();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [io.flutter.plugin.editing.h, java.lang.Object] */
    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i3, int i4, int i5) {
        super.setSpan(obj, i3, i4, i5);
        ArrayList arrayList = this.f5020e;
        String fVar = toString();
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        ?? obj2 = new Object();
        obj2.f5034e = selectionStart;
        obj2.f5035f = selectionEnd;
        obj2.f5036g = composingSpanStart;
        obj2.f5037h = composingSpanEnd;
        obj2.f5031a = fVar;
        obj2.f5032b = "";
        obj2.f5033c = -1;
        obj2.d = -1;
        arrayList.add(obj2);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f5021f;
        if (str == null) {
            String spannableStringBuilder = super.toString();
            this.f5021f = spannableStringBuilder;
            return spannableStringBuilder;
        }
        return str;
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [io.flutter.plugin.editing.h, java.lang.Object] */
    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i3, int i4, CharSequence charSequence, int i5, int i6) {
        if (this.f5018b > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String fVar = toString();
        int i7 = i4 - i3;
        boolean z3 = i7 != i6 - i5;
        for (int i8 = 0; i8 < i7 && !z3; i8++) {
            z3 |= charAt(i3 + i8) != charSequence.charAt(i5 + i8);
        }
        if (z3) {
            this.f5021f = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder replace = super.replace(i3, i4, charSequence, i5, i6);
        ArrayList arrayList = this.f5020e;
        int selectionStart2 = Selection.getSelectionStart(this);
        int selectionEnd2 = Selection.getSelectionEnd(this);
        int composingSpanStart2 = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd2 = BaseInputConnection.getComposingSpanEnd(this);
        ?? obj = new Object();
        obj.f5034e = selectionStart2;
        obj.f5035f = selectionEnd2;
        obj.f5036g = composingSpanStart2;
        obj.f5037h = composingSpanEnd2;
        String charSequence2 = charSequence.toString();
        obj.f5031a = fVar;
        obj.f5032b = charSequence2;
        obj.f5033c = i3;
        obj.d = i4;
        arrayList.add(obj);
        if (this.f5017a > 0) {
            return replace;
        }
        d(z3, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return replace;
    }
}
