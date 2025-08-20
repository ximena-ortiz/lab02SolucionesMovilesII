package c;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0335k;
import com.example.ubicacion_amigos.R;
/* loaded from: classes.dex */
public final class o extends Dialog implements androidx.lifecycle.r, y, F.g {

    /* renamed from: a  reason: collision with root package name */
    public androidx.lifecycle.t f3645a;

    /* renamed from: b  reason: collision with root package name */
    public final F.f f3646b;

    /* renamed from: c  reason: collision with root package name */
    public final x f3647c;

    public o(Context context, int i3) {
        super(context, i3);
        this.f3646b = new F.f((F.g) this);
        this.f3647c = new x(new G1.b(this, 13));
    }

    public static void a(o this$0) {
        kotlin.jvm.internal.i.e(this$0, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.i.e(view, "view");
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // c.y
    public final x b() {
        return this.f3647c;
    }

    @Override // F.g
    public final F.e c() {
        return (F.e) this.f3646b.f558c;
    }

    public final androidx.lifecycle.t d() {
        androidx.lifecycle.t tVar = this.f3645a;
        if (tVar == null) {
            androidx.lifecycle.t tVar2 = new androidx.lifecycle.t(this);
            this.f3645a = tVar2;
            return tVar2;
        }
        return tVar;
    }

    public final void e() {
        Window window = getWindow();
        kotlin.jvm.internal.i.b(window);
        View decorView = window.getDecorView();
        kotlin.jvm.internal.i.d(decorView, "window!!.decorView");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        kotlin.jvm.internal.i.b(window2);
        View decorView2 = window2.getDecorView();
        kotlin.jvm.internal.i.d(decorView2, "window!!.decorView");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        kotlin.jvm.internal.i.b(window3);
        View decorView3 = window3.getDecorView();
        kotlin.jvm.internal.i.d(decorView3, "window!!.decorView");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.t i() {
        return d();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f3647c.a();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            kotlin.jvm.internal.i.d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            x xVar = this.f3647c;
            xVar.getClass();
            xVar.f3666e = onBackInvokedDispatcher;
            xVar.b(xVar.f3668g);
        }
        this.f3646b.i(bundle);
        d().e(EnumC0335k.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        kotlin.jvm.internal.i.d(onSaveInstanceState, "super.onSaveInstanceState()");
        this.f3646b.j(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        d().e(EnumC0335k.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        d().e(EnumC0335k.ON_DESTROY);
        this.f3645a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i3) {
        e();
        super.setContentView(i3);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        kotlin.jvm.internal.i.e(view, "view");
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.i.e(view, "view");
        e();
        super.setContentView(view, layoutParams);
    }
}
