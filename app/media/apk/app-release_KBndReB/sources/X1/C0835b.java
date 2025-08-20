package x1;

import android.graphics.Canvas;
import android.widget.TextView;
/* renamed from: x1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0835b extends TextView {

    /* renamed from: a  reason: collision with root package name */
    public int f5947a;

    /* renamed from: b  reason: collision with root package name */
    public int f5948b;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.translate(this.f5948b / 2, this.f5947a / 2);
        super.draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int max = Math.max(measuredWidth, measuredHeight);
        if (measuredWidth > measuredHeight) {
            this.f5947a = measuredWidth - measuredHeight;
            this.f5948b = 0;
        } else {
            this.f5947a = 0;
            this.f5948b = measuredHeight - measuredWidth;
        }
        setMeasuredDimension(max, max);
    }
}
