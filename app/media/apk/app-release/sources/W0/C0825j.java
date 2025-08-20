package w0;

import W1.C0157i;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.x;
import com.google.android.gms.maps.GoogleMapOptions;
import e0.C0540d;
import e0.C0541e;
import e0.C0542f;
import e0.C0545i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import o0.BinderC0690b;
import o0.InterfaceC0694f;
import o0.View$OnClickListenerC0692d;
/* renamed from: w0.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0825j {

    /* renamed from: a  reason: collision with root package name */
    public t.c f5928a;

    /* renamed from: b  reason: collision with root package name */
    public Bundle f5929b;

    /* renamed from: c  reason: collision with root package name */
    public LinkedList f5930c;

    /* renamed from: e  reason: collision with root package name */
    public final C0821f f5931e;

    /* renamed from: f  reason: collision with root package name */
    public final Context f5932f;

    /* renamed from: g  reason: collision with root package name */
    public C0545i f5933g;

    /* renamed from: h  reason: collision with root package name */
    public final GoogleMapOptions f5934h;
    public final C0545i d = new C0545i(this, 19);

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f5935i = new ArrayList();

    public C0825j(C0821f c0821f, Context context, GoogleMapOptions googleMapOptions) {
        this.f5931e = c0821f;
        this.f5932f = context;
        this.f5934h = googleMapOptions;
    }

    public static void a(C0821f c0821f) {
        C0540d c0540d = C0540d.d;
        Context context = c0821f.getContext();
        int c3 = c0540d.c(context, C0541e.f4750a);
        String c4 = x.c(context, c3);
        String b3 = x.b(context, c3);
        LinearLayout linearLayout = new LinearLayout(c0821f.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        c0821f.addView(linearLayout);
        TextView textView = new TextView(c0821f.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(c4);
        linearLayout.addView(textView);
        Intent a3 = c0540d.a(context, c3, null);
        if (a3 != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(b3);
            linearLayout.addView(button);
            button.setOnClickListener(new View$OnClickListenerC0692d(context, a3));
        }
    }

    public final void b(Bundle bundle, InterfaceC0694f interfaceC0694f) {
        if (this.f5928a != null) {
            interfaceC0694f.b();
            return;
        }
        if (this.f5930c == null) {
            this.f5930c = new LinkedList();
        }
        this.f5930c.add(interfaceC0694f);
        if (bundle != null) {
            Bundle bundle2 = this.f5929b;
            if (bundle2 == null) {
                this.f5929b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        this.f5933g = this.d;
        if (this.f5928a == null) {
            try {
                Context context = this.f5932f;
                synchronized (AbstractC0822g.class) {
                    AbstractC0822g.k(context, 0, null);
                }
                x0.g b3 = AbstractC0822g.K(this.f5932f, 0).b(new BinderC0690b(this.f5932f), this.f5934h);
                if (b3 != null) {
                    this.f5933g.A(new t.c(this.f5931e, b3));
                    Iterator it = this.f5935i.iterator();
                    while (it.hasNext()) {
                        this.f5928a.a((C0157i) it.next());
                    }
                    this.f5935i.clear();
                }
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            } catch (C0542f unused) {
            }
        }
    }
}
