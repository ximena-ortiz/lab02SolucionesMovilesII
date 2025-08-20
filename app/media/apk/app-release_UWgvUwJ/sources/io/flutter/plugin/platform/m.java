package io.flutter.plugin.platform;

import C1.AbstractActivityC0042e;
import W1.C0157i;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.AssetFileDescriptor;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import n0.AbstractC0644a;
import w0.C0821f;
import y.V;
/* loaded from: classes.dex */
public final class m implements h {

    /* renamed from: a  reason: collision with root package name */
    public Object f5082a;

    public /* synthetic */ m(Object obj) {
        this.f5082a = obj;
    }

    @Override // io.flutter.plugin.platform.h
    public long a() {
        return ((TextureRegistry$SurfaceProducer) this.f5082a).id();
    }

    @Override // io.flutter.plugin.platform.h
    public void b(int i3, int i4) {
        ((TextureRegistry$SurfaceProducer) this.f5082a).setSize(i3, i4);
    }

    public void c(int i3) {
        C0821f c0821f;
        n nVar = (n) this.f5082a;
        if (nVar.m(i3)) {
            c0821f = ((x) nVar.f5091i.get(Integer.valueOf(i3))).a();
        } else {
            g gVar = (g) nVar.f5093k.get(i3);
            if (gVar == null) {
                Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i3);
                return;
            }
            c0821f = ((C0157i) gVar).f2060g;
        }
        if (c0821f == null) {
            Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i3);
            return;
        }
        c0821f.clearFocus();
    }

    /* JADX WARN: Type inference failed for: r12v5, types: [io.flutter.plugin.platform.k] */
    public long d(final L1.f fVar) {
        i iVar;
        long j3;
        final n nVar = (n) this.f5082a;
        n.a(nVar, fVar);
        SparseArray sparseArray = nVar.f5096n;
        int i3 = fVar.f841a;
        if (sparseArray.get(i3) == null) {
            if (nVar.f5087e != null) {
                if (nVar.d != null) {
                    C0157i b3 = nVar.b(fVar, true);
                    C0821f c0821f = b3.f2060g;
                    if (c0821f.getParent() == null) {
                        boolean N2 = AbstractC0644a.N(c0821f, new R1.d(n.f5083w, 10));
                        double d = fVar.d;
                        double d3 = fVar.f843c;
                        if (N2) {
                            if (fVar.f847h == 2) {
                                n.d(19);
                                return -2L;
                            } else if (!nVar.u) {
                                n.d(20);
                                h i4 = n.i(nVar.f5087e);
                                int l3 = nVar.l(d3);
                                int l4 = nVar.l(d);
                                Activity activity = nVar.f5086c;
                                ?? r12 = new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.k
                                    @Override // android.view.View.OnFocusChangeListener
                                    public final void onFocusChange(View view, boolean z3) {
                                        switch (r3) {
                                            case 0:
                                                L1.f fVar2 = fVar;
                                                n nVar2 = nVar;
                                                int i5 = fVar2.f841a;
                                                if (z3) {
                                                    A1.b bVar = (A1.b) nVar2.f5089g.f59b;
                                                    if (bVar != null) {
                                                        bVar.W("viewFocused", Integer.valueOf(i5), null);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                io.flutter.plugin.editing.j jVar = nVar2.f5088f;
                                                if (jVar != null) {
                                                    jVar.b(i5);
                                                    return;
                                                }
                                                return;
                                            default:
                                                n nVar3 = nVar;
                                                if (z3) {
                                                    B.d dVar = nVar3.f5089g;
                                                    L1.f fVar3 = fVar;
                                                    A1.b bVar2 = (A1.b) dVar.f59b;
                                                    if (bVar2 != null) {
                                                        bVar2.W("viewFocused", Integer.valueOf(fVar3.f841a), null);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                nVar3.getClass();
                                                return;
                                        }
                                    }
                                };
                                u uVar = x.f5120i;
                                x xVar = null;
                                if (l3 != 0 && l4 != 0) {
                                    DisplayManager displayManager = (DisplayManager) activity.getSystemService("display");
                                    DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
                                    i4.b(l3, l4);
                                    StringBuilder sb = new StringBuilder("flutter-vd#");
                                    int i5 = fVar.f841a;
                                    sb.append(i5);
                                    VirtualDisplay createVirtualDisplay = displayManager.createVirtualDisplay(sb.toString(), l3, l4, displayMetrics.densityDpi, i4.getSurface(), 0, x.f5120i, null);
                                    if (createVirtualDisplay != null) {
                                        xVar = new x(activity, nVar.f5090h, createVirtualDisplay, b3, i4, r12, i5);
                                    }
                                }
                                if (xVar != null) {
                                    nVar.f5091i.put(Integer.valueOf(i3), xVar);
                                    C0821f c0821f2 = b3.f2060g;
                                    nVar.f5092j.put(c0821f2.getContext(), c0821f2);
                                    return i4.a();
                                }
                                throw new IllegalStateException("Failed creating virtual display for a " + fVar.f842b + " with id: " + i3);
                            }
                        }
                        n.d(23);
                        int l5 = nVar.l(d3);
                        int l6 = nVar.l(d);
                        if (nVar.u) {
                            iVar = new i(nVar.f5086c);
                            j3 = -1;
                        } else {
                            h i6 = n.i(nVar.f5087e);
                            i iVar2 = new i(nVar.f5086c);
                            iVar2.f5072f = i6;
                            Surface surface = i6.getSurface();
                            if (surface != null) {
                                Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
                                try {
                                    lockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                                } finally {
                                    surface.unlockCanvasAndPost(lockHardwareCanvas);
                                }
                            }
                            long a3 = i6.a();
                            iVar = iVar2;
                            j3 = a3;
                        }
                        iVar.setTouchProcessor(nVar.f5085b);
                        h hVar = iVar.f5072f;
                        if (hVar != null) {
                            hVar.b(l5, l6);
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(l5, l6);
                        int l7 = nVar.l(fVar.f844e);
                        int l8 = nVar.l(fVar.f845f);
                        layoutParams.topMargin = l7;
                        layoutParams.leftMargin = l8;
                        iVar.setLayoutParams(layoutParams);
                        C0821f c0821f3 = b3.f2060g;
                        c0821f3.setLayoutParams(new FrameLayout.LayoutParams(l5, l6));
                        c0821f3.setImportantForAccessibility(4);
                        iVar.addView(c0821f3);
                        iVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.k
                            @Override // android.view.View.OnFocusChangeListener
                            public final void onFocusChange(View view, boolean z3) {
                                switch (r3) {
                                    case 0:
                                        L1.f fVar2 = fVar;
                                        n nVar2 = nVar;
                                        int i52 = fVar2.f841a;
                                        if (z3) {
                                            A1.b bVar = (A1.b) nVar2.f5089g.f59b;
                                            if (bVar != null) {
                                                bVar.W("viewFocused", Integer.valueOf(i52), null);
                                                return;
                                            }
                                            return;
                                        }
                                        io.flutter.plugin.editing.j jVar = nVar2.f5088f;
                                        if (jVar != null) {
                                            jVar.b(i52);
                                            return;
                                        }
                                        return;
                                    default:
                                        n nVar3 = nVar;
                                        if (z3) {
                                            B.d dVar = nVar3.f5089g;
                                            L1.f fVar3 = fVar;
                                            A1.b bVar2 = (A1.b) dVar.f59b;
                                            if (bVar2 != null) {
                                                bVar2.W("viewFocused", Integer.valueOf(fVar3.f841a), null);
                                                return;
                                            }
                                            return;
                                        }
                                        nVar3.getClass();
                                        return;
                                }
                            }
                        });
                        nVar.d.addView(iVar);
                        sparseArray.append(i3, iVar);
                        return j3;
                    }
                    throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
                }
                throw new IllegalStateException(V.d(i3, "Flutter view is null. This means the platform views controller doesn't have an attached view, view id: "));
            }
            throw new IllegalStateException(V.d(i3, "Texture registry is null. This means that platform views controller was detached, view id: "));
        }
        throw new IllegalStateException(V.d(i3, "Trying to create an already created platform view, view id: "));
    }

    public void e(int i3) {
        H1.a aVar;
        H1.a aVar2;
        ViewGroup viewGroup;
        n nVar = (n) this.f5082a;
        g gVar = (g) nVar.f5093k.get(i3);
        if (gVar == null) {
            Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i3);
            return;
        }
        C0821f c0821f = ((C0157i) gVar).f2060g;
        if (c0821f != null && (viewGroup = (ViewGroup) c0821f.getParent()) != null) {
            viewGroup.removeView(c0821f);
        }
        nVar.f5093k.remove(i3);
        try {
            ((C0157i) gVar).I();
        } catch (RuntimeException e3) {
            Log.e("PlatformViewsController", "Disposing platform view threw an exception", e3);
        }
        if (nVar.m(i3)) {
            HashMap hashMap = nVar.f5091i;
            x xVar = (x) hashMap.get(Integer.valueOf(i3));
            C0821f a3 = xVar.a();
            if (a3 != null) {
                nVar.f5092j.remove(a3.getContext());
            }
            xVar.f5121a.cancel();
            xVar.f5121a.detachState();
            xVar.f5127h.release();
            xVar.f5125f.release();
            hashMap.remove(Integer.valueOf(i3));
            return;
        }
        SparseArray sparseArray = nVar.f5096n;
        i iVar = (i) sparseArray.get(i3);
        if (iVar != null) {
            iVar.removeAllViews();
            h hVar = iVar.f5072f;
            if (hVar != null) {
                hVar.release();
                iVar.f5072f = null;
            }
            ViewTreeObserver viewTreeObserver = iVar.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (aVar2 = iVar.f5073g) != null) {
                iVar.f5073g = null;
                viewTreeObserver.removeOnGlobalFocusChangeListener(aVar2);
            }
            ViewGroup viewGroup2 = (ViewGroup) iVar.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(iVar);
            }
            sparseArray.remove(i3);
            return;
        }
        SparseArray sparseArray2 = nVar.f5094l;
        H1.b bVar = (H1.b) sparseArray2.get(i3);
        if (bVar != null) {
            bVar.removeAllViews();
            ViewTreeObserver viewTreeObserver2 = bVar.getViewTreeObserver();
            if (viewTreeObserver2.isAlive() && (aVar = bVar.f692h) != null) {
                bVar.f692h = null;
                viewTreeObserver2.removeOnGlobalFocusChangeListener(aVar);
            }
            ViewGroup viewGroup3 = (ViewGroup) bVar.getParent();
            if (viewGroup3 != null) {
                viewGroup3.removeView(bVar);
            }
            sparseArray2.remove(i3);
        }
    }

    public CharSequence f(L1.c cVar) {
        AbstractActivityC0042e abstractActivityC0042e = ((f) this.f5082a).f5064a;
        ClipboardManager clipboardManager = (ClipboardManager) abstractActivityC0042e.getSystemService("clipboard");
        CharSequence charSequence = null;
        if (!clipboardManager.hasPrimaryClip()) {
            return null;
        }
        try {
            try {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip == null) {
                    return null;
                }
                if (cVar != null && cVar != L1.c.f830a) {
                    return null;
                }
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt.getText();
                if (text == null) {
                    try {
                        Uri uri = itemAt.getUri();
                        if (uri == null) {
                            Log.w("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                        } else {
                            String scheme = uri.getScheme();
                            if (!scheme.equals("content")) {
                                Log.w("PlatformPlugin", "Clipboard item contains a Uri with scheme '" + scheme + "'that is unhandled.");
                            } else {
                                AssetFileDescriptor openTypedAssetFileDescriptor = abstractActivityC0042e.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                                CharSequence coerceToText = itemAt.coerceToText(abstractActivityC0042e);
                                if (openTypedAssetFileDescriptor != null) {
                                    try {
                                        openTypedAssetFileDescriptor.close();
                                    } catch (IOException e3) {
                                        charSequence = coerceToText;
                                        e = e3;
                                        Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", e);
                                        return charSequence;
                                    }
                                }
                                charSequence = coerceToText;
                            }
                        }
                        return charSequence;
                    } catch (IOException e4) {
                        e = e4;
                        charSequence = text;
                    }
                } else {
                    return text;
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (FileNotFoundException unused) {
            Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
            return null;
        } catch (SecurityException e6) {
            Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e6);
            return null;
        }
    }

    public void g(int i3, double d, double d3) {
        n nVar = (n) this.f5082a;
        if (nVar.m(i3)) {
            return;
        }
        i iVar = (i) nVar.f5096n.get(i3);
        if (iVar == null) {
            Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i3);
            return;
        }
        int l3 = nVar.l(d);
        int l4 = nVar.l(d3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iVar.getLayoutParams();
        layoutParams.topMargin = l3;
        layoutParams.leftMargin = l4;
        iVar.setLayoutParams(layoutParams);
    }

    @Override // io.flutter.plugin.platform.h
    public int getHeight() {
        return ((TextureRegistry$SurfaceProducer) this.f5082a).getHeight();
    }

    @Override // io.flutter.plugin.platform.h
    public Surface getSurface() {
        return ((TextureRegistry$SurfaceProducer) this.f5082a).getSurface();
    }

    @Override // io.flutter.plugin.platform.h
    public int getWidth() {
        return ((TextureRegistry$SurfaceProducer) this.f5082a).getWidth();
    }

    public void h(L1.h hVar) {
        n nVar = (n) this.f5082a;
        float f3 = nVar.f5086c.getResources().getDisplayMetrics().density;
        int i3 = hVar.f852a;
        if (nVar.m(i3)) {
            MotionEvent k3 = nVar.k(f3, hVar, true);
            SingleViewPresentation singleViewPresentation = ((x) nVar.f5091i.get(Integer.valueOf(i3))).f5121a;
            if (singleViewPresentation != null) {
                singleViewPresentation.dispatchTouchEvent(k3);
                return;
            }
            return;
        }
        g gVar = (g) nVar.f5093k.get(i3);
        if (gVar == null) {
            Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i3);
            return;
        }
        C0821f c0821f = ((C0157i) gVar).f2060g;
        if (c0821f == null) {
            Log.e("PlatformViewsController", "Sending touch to a null view with id: " + i3);
            return;
        }
        c0821f.dispatchTouchEvent(nVar.k(f3, hVar, false));
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [io.flutter.plugin.platform.l, java.lang.Runnable] */
    public void i(L1.g gVar, final C1.x xVar) {
        h hVar;
        n nVar = (n) this.f5082a;
        int l3 = nVar.l(gVar.f850b);
        int l4 = nVar.l(gVar.f851c);
        int i3 = gVar.f849a;
        if (nVar.m(i3)) {
            final float f3 = nVar.f();
            final x xVar2 = (x) nVar.f5091i.get(Integer.valueOf(i3));
            io.flutter.plugin.editing.j jVar = nVar.f5088f;
            if (jVar != null) {
                if (jVar.f5043e.f5038a == 3) {
                    jVar.f5053o = true;
                }
                SingleViewPresentation singleViewPresentation = xVar2.f5121a;
                if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                    xVar2.f5121a.getView().getClass();
                }
            }
            ?? r3 = new Runnable() { // from class: io.flutter.plugin.platform.l
                @Override // java.lang.Runnable
                public final void run() {
                    float f4;
                    n nVar2 = (n) m.this.f5082a;
                    io.flutter.plugin.editing.j jVar2 = nVar2.f5088f;
                    x xVar3 = xVar2;
                    if (jVar2 != null) {
                        if (jVar2.f5043e.f5038a == 3) {
                            jVar2.f5053o = false;
                        }
                        SingleViewPresentation singleViewPresentation2 = xVar3.f5121a;
                        if (singleViewPresentation2 != null && singleViewPresentation2.getView() != null) {
                            xVar3.f5121a.getView().getClass();
                        }
                    }
                    if (nVar2.f5086c == null) {
                        f4 = f3;
                    } else {
                        f4 = nVar2.f();
                    }
                    double d = f4;
                    HashMap hashMap = new HashMap();
                    hashMap.put("width", Double.valueOf((int) Math.round(xVar3.f5125f.getWidth() / d)));
                    hashMap.put("height", Double.valueOf((int) Math.round(xVar3.f5125f.getHeight() / d)));
                    ((L1.i) xVar.f328b).c(hashMap);
                }
            };
            int width = xVar2.f5125f.getWidth();
            h hVar2 = xVar2.f5125f;
            if (l3 == width && l4 == hVar2.getHeight()) {
                xVar2.a().postDelayed(r3, 0L);
                return;
            } else if (Build.VERSION.SDK_INT >= 31) {
                C0821f a3 = xVar2.a();
                hVar2.b(l3, l4);
                xVar2.f5127h.resize(l3, l4, xVar2.d);
                xVar2.f5127h.setSurface(hVar2.getSurface());
                a3.postDelayed(r3, 0L);
                return;
            } else {
                boolean isFocused = xVar2.a().isFocused();
                s detachState = xVar2.f5121a.detachState();
                xVar2.f5127h.setSurface(null);
                xVar2.f5127h.release();
                DisplayManager displayManager = (DisplayManager) xVar2.f5122b.getSystemService("display");
                hVar2.b(l3, l4);
                xVar2.f5127h = displayManager.createVirtualDisplay("flutter-vd#" + xVar2.f5124e, l3, l4, xVar2.d, hVar2.getSurface(), 0, x.f5120i, null);
                C0821f a4 = xVar2.a();
                a4.addOnAttachStateChangeListener(new Q.i(a4, (l) r3));
                SingleViewPresentation singleViewPresentation2 = new SingleViewPresentation(xVar2.f5122b, xVar2.f5127h.getDisplay(), xVar2.f5123c, detachState, xVar2.f5126g, isFocused);
                singleViewPresentation2.show();
                xVar2.f5121a.cancel();
                xVar2.f5121a = singleViewPresentation2;
                return;
            }
        }
        g gVar2 = (g) nVar.f5093k.get(i3);
        i iVar = (i) nVar.f5096n.get(i3);
        if (gVar2 != null && iVar != null) {
            if ((l3 > iVar.getRenderTargetWidth() || l4 > iVar.getRenderTargetHeight()) && (hVar = iVar.f5072f) != null) {
                hVar.b(l3, l4);
            }
            ViewGroup.LayoutParams layoutParams = iVar.getLayoutParams();
            layoutParams.width = l3;
            layoutParams.height = l4;
            iVar.setLayoutParams(layoutParams);
            C0821f c0821f = ((C0157i) gVar2).f2060g;
            if (c0821f != null) {
                ViewGroup.LayoutParams layoutParams2 = c0821f.getLayoutParams();
                layoutParams2.width = l3;
                layoutParams2.height = l4;
                c0821f.setLayoutParams(layoutParams2);
            }
            int round = (int) Math.round(iVar.getRenderTargetWidth() / nVar.f());
            HashMap hashMap = new HashMap();
            hashMap.put("width", Double.valueOf(round));
            hashMap.put("height", Double.valueOf((int) Math.round(iVar.getRenderTargetHeight() / nVar.f())));
            ((L1.i) xVar.f328b).c(hashMap);
            return;
        }
        Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i3);
    }

    public void j(int i3, int i4) {
        C0821f c0821f;
        if (i4 != 0 && i4 != 1) {
            throw new IllegalStateException("Trying to set unknown direction value: " + i4 + "(view id: " + i3 + ")");
        }
        n nVar = (n) this.f5082a;
        if (nVar.m(i3)) {
            c0821f = ((x) nVar.f5091i.get(Integer.valueOf(i3))).a();
        } else {
            g gVar = (g) nVar.f5093k.get(i3);
            if (gVar == null) {
                Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i3);
                return;
            }
            c0821f = ((C0157i) gVar).f2060g;
        }
        if (c0821f == null) {
            Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i3);
            return;
        }
        c0821f.setLayoutDirection(i4);
    }

    public void k(ArrayList arrayList) {
        int i3;
        f fVar = (f) this.f5082a;
        fVar.getClass();
        if (arrayList.size() == 0) {
            i3 = 5894;
        } else {
            i3 = 1798;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            int ordinal = ((L1.e) arrayList.get(i4)).ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    i3 &= -515;
                }
            } else {
                i3 &= -5;
            }
        }
        fVar.f5067e = i3;
        fVar.b();
    }

    public void l(int i3) {
        View decorView = ((f) this.f5082a).f5064a.getWindow().getDecorView();
        int g3 = V.g(i3);
        if (g3 != 0) {
            if (g3 != 1) {
                if (g3 != 2) {
                    if (g3 != 3) {
                        if (g3 == 4) {
                            decorView.performHapticFeedback(4);
                            return;
                        }
                        return;
                    }
                    decorView.performHapticFeedback(6);
                    return;
                }
                decorView.performHapticFeedback(3);
                return;
            }
            decorView.performHapticFeedback(1);
            return;
        }
        decorView.performHapticFeedback(0);
    }

    @Override // io.flutter.plugin.platform.h
    public void release() {
        ((TextureRegistry$SurfaceProducer) this.f5082a).release();
        this.f5082a = null;
    }

    @Override // io.flutter.plugin.platform.h
    public void scheduleFrame() {
        ((TextureRegistry$SurfaceProducer) this.f5082a).scheduleFrame();
    }
}
