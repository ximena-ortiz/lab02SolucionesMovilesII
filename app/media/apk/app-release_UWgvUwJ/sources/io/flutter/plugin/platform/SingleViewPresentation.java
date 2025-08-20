package io.flutter.plugin.platform;

import W1.C0157i;
import android.app.Presentation;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import w0.C0821f;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class SingleViewPresentation extends Presentation {
    private static final String TAG = "PlatformViewsController";
    private final a accessibilityEventsDelegate;
    private FrameLayout container;
    private final View.OnFocusChangeListener focusChangeListener;
    private final Context outerContext;
    private p rootView;
    private boolean startFocused;
    private final s state;
    private int viewId;

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, io.flutter.plugin.platform.s] */
    public SingleViewPresentation(Context context, Display display, g gVar, a aVar, int i3, View.OnFocusChangeListener onFocusChangeListener) {
        super(new q(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = aVar;
        this.viewId = i3;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        ?? obj = new Object();
        this.state = obj;
        obj.f5112a = gVar;
        getWindow().setFlags(8, 8);
        getWindow().setType(2030);
    }

    public s detachState() {
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        p pVar = this.rootView;
        if (pVar != null) {
            pVar.removeAllViews();
        }
        return this.state;
    }

    public g getView() {
        return this.state.f5112a;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        s sVar = this.state;
        if (sVar.f5114c == null) {
            sVar.f5114c = new o(getContext());
        }
        if (this.state.f5113b == null) {
            s sVar2 = this.state;
            sVar2.f5113b = new y((WindowManager) getContext().getSystemService("window"), sVar2.f5114c);
        }
        this.container = new FrameLayout(getContext());
        r rVar = new r(getContext(), this.state.f5113b, this.outerContext);
        C0821f c0821f = ((C0157i) this.state.f5112a).f2060g;
        if (c0821f.getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) c0821f.getContext()).setBaseContext(rVar);
        } else {
            Log.w(TAG, "Unexpected platform view context for view ID " + this.viewId + "; some functionality may not work correctly. When constructing a platform view in the factory, ensure that the view returned from PlatformViewFactory#create returns the provided context from getContext(). If you are unable to associate the view with that context, consider using Hybrid Composition instead.");
        }
        this.container.addView(c0821f);
        p pVar = new p(getContext(), this.accessibilityEventsDelegate, c0821f);
        this.rootView = pVar;
        pVar.addView(this.container);
        this.rootView.addView(this.state.f5114c);
        c0821f.setOnFocusChangeListener(this.focusChangeListener);
        this.rootView.setFocusableInTouchMode(true);
        if (this.startFocused) {
            c0821f.requestFocus();
        } else {
            this.rootView.requestFocus();
        }
        setContentView(this.rootView);
    }

    public SingleViewPresentation(Context context, Display display, a aVar, s sVar, View.OnFocusChangeListener onFocusChangeListener, boolean z3) {
        super(new q(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = aVar;
        this.state = sVar;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        getWindow().setFlags(8, 8);
        this.startFocused = z3;
    }
}
