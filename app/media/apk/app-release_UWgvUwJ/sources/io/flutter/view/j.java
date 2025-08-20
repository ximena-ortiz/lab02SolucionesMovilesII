package io.flutter.view;

import android.content.ContentResolver;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import w0.C0821f;
/* loaded from: classes.dex */
public final class j extends AccessibilityNodeProvider {

    /* renamed from: z  reason: collision with root package name */
    public static final /* synthetic */ int f5210z = 0;

    /* renamed from: a  reason: collision with root package name */
    public final View f5211a;

    /* renamed from: b  reason: collision with root package name */
    public final A1.b f5212b;

    /* renamed from: c  reason: collision with root package name */
    public final AccessibilityManager f5213c;
    public final AccessibilityViewEmbedder d;

    /* renamed from: e  reason: collision with root package name */
    public final io.flutter.plugin.platform.n f5214e;

    /* renamed from: f  reason: collision with root package name */
    public final ContentResolver f5215f;

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f5216g;

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f5217h;

    /* renamed from: i  reason: collision with root package name */
    public g f5218i;

    /* renamed from: j  reason: collision with root package name */
    public Integer f5219j;

    /* renamed from: k  reason: collision with root package name */
    public Integer f5220k;

    /* renamed from: l  reason: collision with root package name */
    public int f5221l;

    /* renamed from: m  reason: collision with root package name */
    public g f5222m;

    /* renamed from: n  reason: collision with root package name */
    public g f5223n;

    /* renamed from: o  reason: collision with root package name */
    public g f5224o;

    /* renamed from: p  reason: collision with root package name */
    public final ArrayList f5225p;

    /* renamed from: q  reason: collision with root package name */
    public int f5226q;

    /* renamed from: r  reason: collision with root package name */
    public Integer f5227r;

    /* renamed from: s  reason: collision with root package name */
    public d0.j f5228s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f5229t;
    public boolean u;

    /* renamed from: v  reason: collision with root package name */
    public final a f5230v;

    /* renamed from: w  reason: collision with root package name */
    public final b f5231w;

    /* renamed from: x  reason: collision with root package name */
    public final c f5232x;

    /* renamed from: y  reason: collision with root package name */
    public final C1.s f5233y;

    public j(View view, A1.b bVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, io.flutter.plugin.platform.n nVar) {
        int i3;
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(view, 65536);
        this.f5216g = new HashMap();
        this.f5217h = new HashMap();
        this.f5221l = 0;
        this.f5225p = new ArrayList();
        this.f5226q = 0;
        this.f5227r = 0;
        this.f5229t = false;
        this.u = false;
        this.f5230v = new a(this);
        b bVar2 = new b(this);
        this.f5231w = bVar2;
        C1.s sVar = new C1.s(this, new Handler(), 1);
        this.f5233y = sVar;
        this.f5211a = view;
        this.f5212b = bVar;
        this.f5213c = accessibilityManager;
        this.f5215f = contentResolver;
        this.d = accessibilityViewEmbedder;
        this.f5214e = nVar;
        bVar2.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(bVar2);
        c cVar = new c(this, accessibilityManager);
        this.f5232x = cVar;
        cVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(cVar);
        sVar.onChange(false, null);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, sVar);
        if (Build.VERSION.SDK_INT >= 31 && view != null && view.getResources() != null) {
            i3 = view.getResources().getConfiguration().fontWeightAdjustment;
            if (i3 != Integer.MAX_VALUE && i3 >= 300) {
                this.f5221l |= 8;
            } else {
                this.f5221l &= -9;
            }
            ((FlutterJNI) bVar.f6b).setAccessibilityFeatures(this.f5221l);
        }
        nVar.f5090h.f5054a = this;
    }

    public final boolean a(C0821f c0821f, View view, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.d;
        if (!accessibilityViewEmbedder.requestSendAccessibilityEvent(c0821f, view, accessibilityEvent) || (recordFlutterId = accessibilityViewEmbedder.getRecordFlutterId(c0821f, accessibilityEvent)) == null) {
            return false;
        }
        int eventType = accessibilityEvent.getEventType();
        if (eventType != 8) {
            if (eventType != 128) {
                if (eventType != 32768) {
                    if (eventType == 65536) {
                        this.f5220k = null;
                        this.f5219j = null;
                        return true;
                    }
                    return true;
                }
                this.f5219j = recordFlutterId;
                this.f5218i = null;
                return true;
            }
            this.f5224o = null;
            return true;
        }
        this.f5220k = recordFlutterId;
        this.f5222m = null;
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, io.flutter.view.e] */
    public final e b(int i3) {
        HashMap hashMap = this.f5217h;
        e eVar = (e) hashMap.get(Integer.valueOf(i3));
        if (eVar == null) {
            ?? obj = new Object();
            obj.f5158c = -1;
            obj.f5157b = i3;
            obj.f5156a = 267386881 + i3;
            hashMap.put(Integer.valueOf(i3), obj);
            return obj;
        }
        return eVar;
    }

    public final g c(int i3) {
        HashMap hashMap = this.f5216g;
        g gVar = (g) hashMap.get(Integer.valueOf(i3));
        if (gVar == null) {
            g gVar2 = new g(this);
            gVar2.f5184b = i3;
            hashMap.put(Integer.valueOf(i3), gVar2);
            return gVar2;
        }
        return gVar;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i3) {
        boolean z3;
        boolean z4;
        String str;
        int i4;
        int i5;
        int length;
        int i6;
        boolean z5;
        boolean z6;
        boolean z7;
        i(true);
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.d;
        if (i3 >= 65536) {
            return accessibilityViewEmbedder.createAccessibilityNodeInfo(i3);
        }
        HashMap hashMap = this.f5216g;
        View view = this.f5211a;
        if (i3 == -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
            view.onInitializeAccessibilityNodeInfo(obtain);
            if (hashMap.containsKey(0)) {
                obtain.addChild(view, 0);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                obtain.setImportantForAccessibility(false);
            }
            return obtain;
        }
        g gVar = (g) hashMap.get(Integer.valueOf(i3));
        if (gVar == null) {
            return null;
        }
        int i7 = gVar.f5190i;
        io.flutter.plugin.platform.n nVar = this.f5214e;
        if (i7 != -1 && nVar.m(i7)) {
            C0821f g3 = nVar.g(gVar.f5190i);
            if (g3 == null) {
                return null;
            }
            return accessibilityViewEmbedder.getRootNode(g3, gVar.f5184b, gVar.f5182Y);
        }
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(view, i3);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24) {
            if (gVar.h(12) || (g.b(gVar) == null && gVar.d == 0)) {
                z7 = false;
            } else {
                z7 = true;
            }
            obtain2.setImportantForAccessibility(z7);
        }
        CharSequence charSequence = "";
        obtain2.setViewIdResourceName("");
        String str2 = gVar.f5196o;
        if (str2 != null) {
            obtain2.setViewIdResourceName(str2);
        }
        obtain2.setPackageName(view.getContext().getPackageName());
        obtain2.setClassName("android.view.View");
        obtain2.setSource(view, i3);
        obtain2.setFocusable(gVar.j());
        g gVar2 = this.f5222m;
        if (gVar2 != null) {
            if (gVar2.f5184b == i3) {
                z6 = true;
            } else {
                z6 = false;
            }
            obtain2.setFocused(z6);
        }
        g gVar3 = this.f5218i;
        if (gVar3 != null) {
            if (gVar3.f5184b == i3) {
                z5 = true;
            } else {
                z5 = false;
            }
            obtain2.setAccessibilityFocused(z5);
        }
        if (gVar.h(5)) {
            obtain2.setPassword(gVar.h(11));
            if (!gVar.h(21)) {
                obtain2.setClassName("android.widget.EditText");
            }
            obtain2.setEditable(!gVar.h(21));
            int i9 = gVar.f5188g;
            if (i9 != -1 && (i6 = gVar.f5189h) != -1) {
                obtain2.setTextSelection(i9, i6);
            }
            g gVar4 = this.f5218i;
            if (gVar4 != null && gVar4.f5184b == i3) {
                obtain2.setLiveRegion(1);
            }
            if (g.a(gVar, d.MOVE_CURSOR_FORWARD_BY_CHARACTER)) {
                obtain2.addAction(256);
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (g.a(gVar, d.MOVE_CURSOR_BACKWARD_BY_CHARACTER)) {
                obtain2.addAction(512);
                i5 = 1;
            }
            if (g.a(gVar, d.MOVE_CURSOR_FORWARD_BY_WORD)) {
                obtain2.addAction(256);
                i5 |= 2;
            }
            if (g.a(gVar, d.MOVE_CURSOR_BACKWARD_BY_WORD)) {
                obtain2.addAction(512);
                i5 |= 2;
            }
            obtain2.setMovementGranularities(i5);
            if (gVar.f5186e >= 0) {
                String str3 = gVar.f5199r;
                if (str3 == null) {
                    length = 0;
                } else {
                    length = str3.length();
                }
                obtain2.setMaxTextLength((length - gVar.f5187f) + gVar.f5186e);
            }
        }
        if (g.a(gVar, d.SET_SELECTION)) {
            obtain2.addAction(131072);
        }
        if (g.a(gVar, d.COPY)) {
            obtain2.addAction(16384);
        }
        if (g.a(gVar, d.CUT)) {
            obtain2.addAction(65536);
        }
        if (g.a(gVar, d.PASTE)) {
            obtain2.addAction(32768);
        }
        if (g.a(gVar, d.SET_TEXT)) {
            obtain2.addAction(2097152);
        }
        if (gVar.h(4) || gVar.h(23)) {
            obtain2.setClassName("android.widget.Button");
        }
        if (gVar.h(15)) {
            obtain2.setClassName("android.widget.ImageView");
        }
        if (g.a(gVar, d.DISMISS)) {
            obtain2.setDismissable(true);
            obtain2.addAction(1048576);
        }
        g gVar5 = gVar.f5173O;
        if (gVar5 != null) {
            obtain2.setParent(view, gVar5.f5184b);
        } else {
            obtain2.setParent(view);
        }
        int i10 = gVar.f5160A;
        if (i10 != -1) {
            obtain2.setTraversalAfter(view, i10);
        }
        Rect rect = gVar.f5182Y;
        g gVar6 = gVar.f5173O;
        if (gVar6 != null) {
            Rect rect2 = gVar6.f5182Y;
            Rect rect3 = new Rect(rect);
            rect3.offset(-rect2.left, -rect2.top);
            obtain2.setBoundsInParent(rect3);
        } else {
            obtain2.setBoundsInParent(rect);
        }
        Rect rect4 = new Rect(rect);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect4.offset(iArr[0], iArr[1]);
        obtain2.setBoundsInScreen(rect4);
        obtain2.setVisibleToUser(true);
        if (gVar.h(7) && !gVar.h(8)) {
            z3 = false;
        } else {
            z3 = true;
        }
        obtain2.setEnabled(z3);
        if (g.a(gVar, d.TAP)) {
            if (gVar.S != null) {
                obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, gVar.S.f5159e));
                obtain2.setClickable(true);
            } else {
                obtain2.addAction(16);
                obtain2.setClickable(true);
            }
        } else if (gVar.h(24)) {
            obtain2.addAction(16);
            obtain2.setClickable(true);
        }
        if (g.a(gVar, d.LONG_PRESS)) {
            if (gVar.f5177T != null) {
                obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, gVar.f5177T.f5159e));
                obtain2.setLongClickable(true);
            } else {
                obtain2.addAction(32);
                obtain2.setLongClickable(true);
            }
        }
        d dVar = d.SCROLL_LEFT;
        boolean a3 = g.a(gVar, dVar);
        d dVar2 = d.SCROLL_DOWN;
        d dVar3 = d.SCROLL_UP;
        d dVar4 = d.SCROLL_RIGHT;
        if (a3 || g.a(gVar, dVar3) || g.a(gVar, dVar4) || g.a(gVar, dVar2)) {
            obtain2.setScrollable(true);
            if (gVar.h(19)) {
                if (!g.a(gVar, dVar) && !g.a(gVar, dVar4)) {
                    if (j(gVar)) {
                        obtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(gVar.f5191j, 0, false));
                    } else {
                        obtain2.setClassName("android.widget.ScrollView");
                    }
                } else if (j(gVar)) {
                    obtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(0, gVar.f5191j, false));
                } else {
                    obtain2.setClassName("android.widget.HorizontalScrollView");
                }
            }
            if (g.a(gVar, dVar) || g.a(gVar, dVar3)) {
                obtain2.addAction(4096);
            }
            if (g.a(gVar, dVar4) || g.a(gVar, dVar2)) {
                obtain2.addAction(8192);
            }
        }
        d dVar5 = d.INCREASE;
        boolean a4 = g.a(gVar, dVar5);
        d dVar6 = d.DECREASE;
        if (a4 || g.a(gVar, dVar6)) {
            obtain2.setClassName("android.widget.SeekBar");
            if (g.a(gVar, dVar5)) {
                obtain2.addAction(4096);
            }
            if (g.a(gVar, dVar6)) {
                obtain2.addAction(8192);
            }
        }
        if (gVar.h(16)) {
            obtain2.setLiveRegion(1);
        }
        if (gVar.h(5)) {
            obtain2.setText(g.e(gVar.f5199r, gVar.f5200s));
            if (i8 >= 28) {
                CharSequence[] charSequenceArr = {g.e(gVar.f5197p, gVar.f5198q), g.e(gVar.f5204x, gVar.f5205y)};
                int i11 = 0;
                CharSequence charSequence2 = null;
                for (int i12 = 2; i11 < i12; i12 = 2) {
                    CharSequence charSequence3 = charSequenceArr[i11];
                    if (charSequence3 != null && charSequence3.length() > 0) {
                        if (charSequence2 == null || charSequence2.length() == 0) {
                            i4 = 1;
                        } else {
                            i4 = 1;
                            charSequence3 = TextUtils.concat(charSequence2, ", ", charSequence3);
                        }
                        charSequence2 = charSequence3;
                    } else {
                        i4 = 1;
                    }
                    i11 += i4;
                }
                z4 = false;
                obtain2.setHintText(charSequence2);
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
            if (!gVar.h(12)) {
                CharSequence b3 = g.b(gVar);
                if (i8 < 28 && gVar.f5206z != null) {
                    if (b3 != null) {
                        charSequence = b3;
                    }
                    b3 = ((Object) charSequence) + "\n" + gVar.f5206z;
                }
                if (b3 != null) {
                    obtain2.setContentDescription(b3);
                }
            }
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 28 && (str = gVar.f5206z) != null) {
            obtain2.setTooltipText(str);
        }
        boolean z8 = true;
        boolean h3 = gVar.h(1);
        boolean h4 = gVar.h(17);
        if (!h3 && !h4) {
            z8 = z4;
        }
        obtain2.setCheckable(z8);
        if (h3) {
            obtain2.setChecked(gVar.h(2));
            if (gVar.h(9)) {
                obtain2.setClassName("android.widget.RadioButton");
            } else {
                obtain2.setClassName("android.widget.CheckBox");
            }
        } else if (h4) {
            obtain2.setChecked(gVar.h(18));
            obtain2.setClassName("android.widget.Switch");
        }
        obtain2.setSelected(gVar.h(3));
        if (i13 >= 28) {
            obtain2.setHeading(gVar.h(10));
        }
        g gVar7 = this.f5218i;
        if (gVar7 != null && gVar7.f5184b == i3) {
            obtain2.addAction(128);
        } else {
            obtain2.addAction(64);
        }
        ArrayList arrayList = gVar.f5176R;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(eVar.f5156a, eVar.d));
            }
        }
        Iterator it2 = gVar.f5174P.iterator();
        while (it2.hasNext()) {
            g gVar8 = (g) it2.next();
            if (!gVar8.h(14)) {
                int i14 = gVar8.f5190i;
                if (i14 != -1) {
                    C0821f g4 = nVar.g(i14);
                    if (!nVar.m(gVar8.f5190i)) {
                        obtain2.addChild(g4);
                    }
                }
                obtain2.addChild(view, gVar8.f5184b);
            }
        }
        return obtain2;
    }

    public final AccessibilityEvent d(int i3, int i4) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i4);
        View view = this.f5211a;
        obtain.setPackageName(view.getContext().getPackageName());
        obtain.setSource(view, i3);
        return obtain;
    }

    public final boolean e(MotionEvent motionEvent, boolean z3) {
        g i3;
        if (!this.f5213c.isTouchExplorationEnabled()) {
            return false;
        }
        HashMap hashMap = this.f5216g;
        if (hashMap.isEmpty()) {
            return false;
        }
        g i4 = ((g) hashMap.get(0)).i(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z3);
        if (i4 != null && i4.f5190i != -1) {
            if (z3) {
                return false;
            }
            return this.d.onAccessibilityHoverEvent(i4.f5184b, motionEvent);
        }
        if (motionEvent.getAction() != 9 && motionEvent.getAction() != 7) {
            if (motionEvent.getAction() == 10) {
                g gVar = this.f5224o;
                if (gVar != null) {
                    g(gVar.f5184b, 256);
                    this.f5224o = null;
                }
            } else {
                motionEvent.toString();
                return false;
            }
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            if (!hashMap.isEmpty() && (i3 = ((g) hashMap.get(0)).i(new float[]{x3, y3, 0.0f, 1.0f}, z3)) != this.f5224o) {
                if (i3 != null) {
                    g(i3.f5184b, 128);
                }
                g gVar2 = this.f5224o;
                if (gVar2 != null) {
                    g(gVar2.f5184b, 256);
                }
                this.f5224o = i3;
            }
        }
        return true;
    }

    public final boolean f(g gVar, int i3, Bundle bundle, boolean z3) {
        int i4;
        int i5 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z4 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i6 = gVar.f5188g;
        int i7 = gVar.f5189h;
        if (i7 >= 0 && i6 >= 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 4) {
                        if (i5 == 8 || i5 == 16) {
                            if (z3) {
                                gVar.f5189h = gVar.f5199r.length();
                            } else {
                                gVar.f5189h = 0;
                            }
                        }
                    } else if (z3 && i7 < gVar.f5199r.length()) {
                        Matcher matcher = Pattern.compile("(?!^)(\\n)").matcher(gVar.f5199r.substring(gVar.f5189h));
                        if (matcher.find()) {
                            gVar.f5189h += matcher.start(1);
                        } else {
                            gVar.f5189h = gVar.f5199r.length();
                        }
                    } else if (!z3 && gVar.f5189h > 0) {
                        Matcher matcher2 = Pattern.compile("(?s:.*)(\\n)").matcher(gVar.f5199r.substring(0, gVar.f5189h));
                        if (matcher2.find()) {
                            gVar.f5189h = matcher2.start(1);
                        } else {
                            gVar.f5189h = 0;
                        }
                    }
                } else if (z3 && i7 < gVar.f5199r.length()) {
                    Matcher matcher3 = Pattern.compile("\\p{L}(\\b)").matcher(gVar.f5199r.substring(gVar.f5189h));
                    matcher3.find();
                    if (matcher3.find()) {
                        gVar.f5189h += matcher3.start(1);
                    } else {
                        gVar.f5189h = gVar.f5199r.length();
                    }
                } else if (!z3 && gVar.f5189h > 0) {
                    Matcher matcher4 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(gVar.f5199r.substring(0, gVar.f5189h));
                    if (matcher4.find()) {
                        gVar.f5189h = matcher4.start(1);
                    }
                }
            } else if (z3 && i7 < gVar.f5199r.length()) {
                gVar.f5189h++;
            } else if (!z3 && (i4 = gVar.f5189h) > 0) {
                gVar.f5189h = i4 - 1;
            }
            if (!z4) {
                gVar.f5188g = gVar.f5189h;
            }
        }
        if (i6 != gVar.f5188g || i7 != gVar.f5189h) {
            String str = gVar.f5199r;
            if (str == null) {
                str = "";
            }
            AccessibilityEvent d = d(gVar.f5184b, 8192);
            d.getText().add(str);
            d.setFromIndex(gVar.f5188g);
            d.setToIndex(gVar.f5189h);
            d.setItemCount(str.length());
            h(d);
        }
        A1.b bVar = this.f5212b;
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 4 || i5 == 8 || i5 == 16) {
                    return true;
                }
            } else {
                if (z3) {
                    d dVar = d.MOVE_CURSOR_FORWARD_BY_WORD;
                    if (g.a(gVar, dVar)) {
                        bVar.L(i3, dVar, Boolean.valueOf(z4));
                        return true;
                    }
                }
                if (!z3) {
                    d dVar2 = d.MOVE_CURSOR_BACKWARD_BY_WORD;
                    if (g.a(gVar, dVar2)) {
                        bVar.L(i3, dVar2, Boolean.valueOf(z4));
                        return true;
                    }
                }
            }
        } else {
            if (z3) {
                d dVar3 = d.MOVE_CURSOR_FORWARD_BY_CHARACTER;
                if (g.a(gVar, dVar3)) {
                    bVar.L(i3, dVar3, Boolean.valueOf(z4));
                    return true;
                }
            }
            if (!z3) {
                d dVar4 = d.MOVE_CURSOR_BACKWARD_BY_CHARACTER;
                if (g.a(gVar, dVar4)) {
                    bVar.L(i3, dVar4, Boolean.valueOf(z4));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i3) {
        if (i3 != 1) {
            if (i3 != 2) {
                return null;
            }
        } else {
            g gVar = this.f5222m;
            if (gVar != null) {
                return createAccessibilityNodeInfo(gVar.f5184b);
            }
            Integer num = this.f5220k;
            if (num != null) {
                return createAccessibilityNodeInfo(num.intValue());
            }
        }
        g gVar2 = this.f5218i;
        if (gVar2 != null) {
            return createAccessibilityNodeInfo(gVar2.f5184b);
        }
        Integer num2 = this.f5219j;
        if (num2 != null) {
            return createAccessibilityNodeInfo(num2.intValue());
        }
        return null;
    }

    public final void g(int i3, int i4) {
        if (!this.f5213c.isEnabled()) {
            return;
        }
        h(d(i3, i4));
    }

    public final void h(AccessibilityEvent accessibilityEvent) {
        if (!this.f5213c.isEnabled()) {
            return;
        }
        View view = this.f5211a;
        view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public final void i(boolean z3) {
        if (this.f5229t == z3) {
            return;
        }
        this.f5229t = z3;
        if (z3) {
            this.f5221l |= 1;
        } else {
            this.f5221l &= -2;
        }
        ((FlutterJNI) this.f5212b.f6b).setAccessibilityFeatures(this.f5221l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0014, code lost:
        if (r0 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(io.flutter.view.g r3) {
        /*
            r2 = this;
            int r0 = r3.f5191j
            if (r0 <= 0) goto L31
            io.flutter.view.g r0 = r2.f5218i
            r1 = 0
            if (r0 == 0) goto L17
            io.flutter.view.g r0 = r0.f5173O
        Lb:
            if (r0 == 0) goto L13
            if (r0 != r3) goto L10
            goto L14
        L10:
            io.flutter.view.g r0 = r0.f5173O
            goto Lb
        L13:
            r0 = r1
        L14:
            if (r0 == 0) goto L17
            goto L2f
        L17:
            io.flutter.view.g r3 = r2.f5218i
            if (r3 == 0) goto L2f
            io.flutter.view.g r3 = r3.f5173O
        L1d:
            if (r3 == 0) goto L2c
            r0 = 19
            boolean r0 = r3.h(r0)
            if (r0 == 0) goto L29
            r1 = r3
            goto L2c
        L29:
            io.flutter.view.g r3 = r3.f5173O
            goto L1d
        L2c:
            if (r1 == 0) goto L2f
            goto L31
        L2f:
            r3 = 1
            goto L32
        L31:
            r3 = 0
        L32:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.view.j.j(io.flutter.view.g):boolean");
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i3, int i4, Bundle bundle) {
        String str;
        if (i3 >= 65536) {
            boolean performAction = this.d.performAction(i3, i4, bundle);
            if (performAction && i4 == 128) {
                this.f5219j = null;
            }
            return performAction;
        }
        HashMap hashMap = this.f5216g;
        g gVar = (g) hashMap.get(Integer.valueOf(i3));
        if (gVar == null) {
            return false;
        }
        d dVar = d.INCREASE;
        d dVar2 = d.DECREASE;
        A1.b bVar = this.f5212b;
        switch (i4) {
            case 16:
                bVar.K(i3, d.TAP);
                return true;
            case 32:
                bVar.K(i3, d.LONG_PRESS);
                return true;
            case 64:
                if (this.f5218i == null) {
                    this.f5211a.invalidate();
                }
                this.f5218i = gVar;
                bVar.K(i3, d.DID_GAIN_ACCESSIBILITY_FOCUS);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("type", "didGainFocus");
                hashMap2.put("nodeId", Integer.valueOf(gVar.f5184b));
                ((A1.b) bVar.f5a).h0(hashMap2, null);
                g(i3, 32768);
                if (g.a(gVar, dVar) || g.a(gVar, dVar2)) {
                    g(i3, 4);
                }
                return true;
            case 128:
                g gVar2 = this.f5218i;
                if (gVar2 != null && gVar2.f5184b == i3) {
                    this.f5218i = null;
                }
                Integer num = this.f5219j;
                if (num != null && num.intValue() == i3) {
                    this.f5219j = null;
                }
                bVar.K(i3, d.DID_LOSE_ACCESSIBILITY_FOCUS);
                g(i3, 65536);
                return true;
            case 256:
                return f(gVar, i3, bundle, true);
            case 512:
                return f(gVar, i3, bundle, false);
            case 4096:
                d dVar3 = d.SCROLL_UP;
                if (g.a(gVar, dVar3)) {
                    bVar.K(i3, dVar3);
                } else {
                    d dVar4 = d.SCROLL_LEFT;
                    if (g.a(gVar, dVar4)) {
                        bVar.K(i3, dVar4);
                    } else if (!g.a(gVar, dVar)) {
                        return false;
                    } else {
                        gVar.f5199r = gVar.f5201t;
                        gVar.f5200s = gVar.u;
                        g(i3, 4);
                        bVar.K(i3, dVar);
                    }
                }
                return true;
            case 8192:
                d dVar5 = d.SCROLL_DOWN;
                if (g.a(gVar, dVar5)) {
                    bVar.K(i3, dVar5);
                } else {
                    d dVar6 = d.SCROLL_RIGHT;
                    if (g.a(gVar, dVar6)) {
                        bVar.K(i3, dVar6);
                    } else if (!g.a(gVar, dVar2)) {
                        return false;
                    } else {
                        gVar.f5199r = gVar.f5202v;
                        gVar.f5200s = gVar.f5203w;
                        g(i3, 4);
                        bVar.K(i3, dVar2);
                    }
                }
                return true;
            case 16384:
                bVar.K(i3, d.COPY);
                return true;
            case 32768:
                bVar.K(i3, d.PASTE);
                return true;
            case 65536:
                bVar.K(i3, d.CUT);
                return true;
            case 131072:
                HashMap hashMap3 = new HashMap();
                if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                    hashMap3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                    hashMap3.put("extent", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT")));
                } else {
                    hashMap3.put("base", Integer.valueOf(gVar.f5189h));
                    hashMap3.put("extent", Integer.valueOf(gVar.f5189h));
                }
                bVar.L(i3, d.SET_SELECTION, hashMap3);
                g gVar3 = (g) hashMap.get(Integer.valueOf(i3));
                gVar3.f5188g = ((Integer) hashMap3.get("base")).intValue();
                gVar3.f5189h = ((Integer) hashMap3.get("extent")).intValue();
                return true;
            case 1048576:
                bVar.K(i3, d.DISMISS);
                return true;
            case 2097152:
                if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) {
                    str = bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                } else {
                    str = "";
                }
                bVar.L(i3, d.SET_TEXT, str);
                gVar.f5199r = str;
                gVar.f5200s = null;
                return true;
            case 16908342:
                bVar.K(i3, d.SHOW_ON_SCREEN);
                return true;
            default:
                e eVar = (e) this.f5217h.get(Integer.valueOf(i4 - 267386881));
                if (eVar == null) {
                    return false;
                }
                bVar.L(i3, d.CUSTOM_ACTION, Integer.valueOf(eVar.f5157b));
                return true;
        }
    }
}
