package x1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.example.ubicacion_amigos.R;
import m.h;
/* renamed from: x1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0834a extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable f5944a;

    /* renamed from: b  reason: collision with root package name */
    public final Drawable f5945b;

    /* renamed from: c  reason: collision with root package name */
    public int f5946c = -1;

    public C0834a(Context context) {
        this.f5945b = h.getDrawable(context, R.drawable.amu_bubble_mask);
        this.f5944a = h.getDrawable(context, R.drawable.amu_bubble_shadow);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f5945b.draw(canvas);
        canvas.drawColor(this.f5946c, PorterDuff.Mode.SRC_IN);
        this.f5944a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.f5945b.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i3, int i4, int i5, int i6) {
        this.f5945b.setBounds(i3, i4, i5, i6);
        this.f5944a.setBounds(i3, i4, i5, i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        this.f5945b.setBounds(rect);
        this.f5944a.setBounds(rect);
    }
}
