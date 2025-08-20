package r1;

import D1.i;
import L1.m;
import W1.C0153f;
import W1.C0157i;
import W1.C0166s;
import W1.C0173z;
import Y0.C0191s;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.example.ubicacion_amigos.R;
import com.google.maps.android.ui.RotationLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p1.InterfaceC0711a;
import s1.C0739a;
import v1.C0814a;
import w0.AbstractC0822g;
import y0.C0869b;
import y0.C0881n;
import y0.C0882o;
/* renamed from: r1.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0736h {

    /* renamed from: r  reason: collision with root package name */
    public static final int[] f5635r = {10, 20, 50, 100, 200, 500, 1000};

    /* renamed from: s  reason: collision with root package name */
    public static final DecelerateInterpolator f5636s = new DecelerateInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public final C0173z f5637a;

    /* renamed from: b  reason: collision with root package name */
    public final m f5638b;

    /* renamed from: c  reason: collision with root package name */
    public final p1.c f5639c;

    /* renamed from: g  reason: collision with root package name */
    public final ShapeDrawable f5642g;

    /* renamed from: l  reason: collision with root package name */
    public Set f5647l;

    /* renamed from: n  reason: collision with root package name */
    public float f5649n;

    /* renamed from: p  reason: collision with root package name */
    public C0153f f5651p;

    /* renamed from: q  reason: collision with root package name */
    public C0157i f5652q;

    /* renamed from: f  reason: collision with root package name */
    public final ExecutorService f5641f = Executors.newSingleThreadExecutor();

    /* renamed from: h  reason: collision with root package name */
    public Set f5643h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: i  reason: collision with root package name */
    public final SparseArray f5644i = new SparseArray();

    /* renamed from: j  reason: collision with root package name */
    public final C0191s f5645j = new C0191s(1);

    /* renamed from: k  reason: collision with root package name */
    public final int f5646k = 4;

    /* renamed from: m  reason: collision with root package name */
    public final C0191s f5648m = new C0191s(1);

    /* renamed from: o  reason: collision with root package name */
    public final HandlerC0735g f5650o = new HandlerC0735g(this);
    public final boolean d = true;

    /* renamed from: e  reason: collision with root package name */
    public final long f5640e = 300;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.widget.TextView, android.view.View, x1.b] */
    public C0736h(Context context, C0173z c0173z, p1.c cVar) {
        TextView textView;
        this.f5637a = c0173z;
        float f3 = context.getResources().getDisplayMetrics().density;
        m mVar = new m(context, 11);
        this.f5638b = mVar;
        ?? textView2 = new TextView(context);
        textView2.f5947a = 0;
        textView2.f5948b = 0;
        textView2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView2.setId(R.id.amu_text);
        int i3 = (int) (12.0f * f3);
        textView2.setPadding(i3, i3, i3, i3);
        RotationLayout rotationLayout = (RotationLayout) mVar.d;
        rotationLayout.removeAllViews();
        rotationLayout.addView(textView2);
        View findViewById = rotationLayout.findViewById(R.id.amu_text);
        if (findViewById instanceof TextView) {
            textView = (TextView) findViewById;
        } else {
            textView = null;
        }
        mVar.f883g = textView;
        if (textView != null) {
            textView.setTextAppearance(context, 2131558413);
        }
        this.f5642g = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.f5642g});
        int i4 = (int) (f3 * 3.0f);
        layerDrawable.setLayerInset(1, i4, i4, i4, i4);
        mVar.w(layerDrawable);
        this.f5639c = cVar;
    }

    public static C0814a a(C0736h c0736h, ArrayList arrayList, C0814a c0814a) {
        c0736h.getClass();
        C0814a c0814a2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i3 = c0736h.f5639c.d.f5602b.f5599b.f5597b;
            double d = i3 * i3;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C0814a c0814a3 = (C0814a) it.next();
                double d3 = c0814a3.f5908a - c0814a.f5908a;
                double d4 = c0814a3.f5909b - c0814a.f5909b;
                double d5 = (d4 * d4) + (d3 * d3);
                if (d5 < d) {
                    c0814a2 = c0814a3;
                    d = d5;
                }
            }
        }
        return c0814a2;
    }

    public final C0869b b(InterfaceC0711a interfaceC0711a) {
        String str;
        int c3 = interfaceC0711a.c();
        int[] iArr = f5635r;
        if (c3 > iArr[0]) {
            int i3 = 0;
            while (true) {
                if (i3 < 6) {
                    int i4 = i3 + 1;
                    if (c3 < iArr[i4]) {
                        c3 = iArr[i3];
                        break;
                    }
                    i3 = i4;
                } else {
                    c3 = iArr[6];
                    break;
                }
            }
        }
        SparseArray sparseArray = this.f5644i;
        C0869b c0869b = (C0869b) sparseArray.get(c3);
        if (c0869b == null) {
            Paint paint = this.f5642g.getPaint();
            float min = 300.0f - Math.min(c3, 300.0f);
            paint.setColor(Color.HSVToColor(new float[]{((min * min) / 90000.0f) * 220.0f, 1.0f, 0.6f}));
            m mVar = this.f5638b;
            TextView textView = (TextView) mVar.f883g;
            if (textView != null) {
                textView.setTextAppearance((Context) mVar.f881b, 2131558413);
            }
            if (c3 < iArr[0]) {
                str = String.valueOf(c3);
            } else {
                str = c3 + "+";
            }
            TextView textView2 = (TextView) mVar.f883g;
            if (textView2 != null) {
                textView2.setText(str);
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            ViewGroup viewGroup = (ViewGroup) mVar.f882c;
            viewGroup.measure(makeMeasureSpec, makeMeasureSpec);
            int measuredWidth = viewGroup.getMeasuredWidth();
            int measuredHeight = viewGroup.getMeasuredHeight();
            viewGroup.layout(0, 0, measuredWidth, measuredHeight);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(0);
            viewGroup.draw(new Canvas(createBitmap));
            C0869b g3 = AbstractC0822g.g(createBitmap);
            sparseArray.put(c3, g3);
            return g3;
        }
        return c0869b;
    }

    public final void c() {
        p1.c cVar = this.f5639c;
        C0739a c0739a = cVar.f5574b;
        c0739a.f5659e = new j1.c(this, 19);
        c0739a.f5658c = new i(this, 20);
        c0739a.d = new C0729a(this);
        C0729a c0729a = new C0729a(this);
        C0739a c0739a2 = cVar.f5575c;
        c0739a2.f5659e = c0729a;
        c0739a2.f5658c = new C0729a(this);
        c0739a2.d = new C0729a(this);
    }

    public void d(C0166s c0166s, C0882o c0882o) {
        String str;
        C0882o c0882o2 = c0166s.f2167a;
        String str2 = c0882o2.f6239b;
        if (str2 != null && (str = c0882o2.f6240c) != null) {
            c0882o.f6239b = str2;
            c0882o.f6240c = str;
        } else if (str2 != null) {
            c0882o.f6239b = str2;
        } else {
            String str3 = c0882o2.f6240c;
            if (str3 != null) {
                c0882o.f6239b = str3;
            }
        }
    }

    public void e(C0166s c0166s, C0881n c0881n) {
    }
}
