package H1;

import C1.C0038a;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
/* loaded from: classes.dex */
public final class b extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public FlutterMutatorsStack f686a;

    /* renamed from: b  reason: collision with root package name */
    public final float f687b;

    /* renamed from: c  reason: collision with root package name */
    public int f688c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public int f689e;

    /* renamed from: f  reason: collision with root package name */
    public int f690f;

    /* renamed from: g  reason: collision with root package name */
    public final C0038a f691g;

    /* renamed from: h  reason: collision with root package name */
    public a f692h;

    public b(Activity activity, float f3, C0038a c0038a) {
        super(activity, null);
        this.f687b = f3;
        this.f691g = c0038a;
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.f686a.getFinalMatrix());
        float f3 = this.f687b;
        matrix.preScale(1.0f / f3, 1.0f / f3);
        matrix.postTranslate(-this.f688c, -this.d);
        return matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(getPlatformViewMatrix());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        for (Path path : this.f686a.getFinalClippingPaths()) {
            Path path2 = new Path(path);
            path2.offset(-this.f688c, -this.d);
            canvas.clipPath(path2);
        }
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0038a c0038a = this.f691g;
        if (c0038a == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 2) {
                matrix.postTranslate(this.f688c, this.d);
            } else {
                matrix.postTranslate(this.f689e, this.f690f);
                this.f689e = this.f688c;
                this.f690f = this.d;
            }
        } else {
            int i3 = this.f688c;
            this.f689e = i3;
            int i4 = this.d;
            this.f690f = i4;
            matrix.postTranslate(i3, i4);
        }
        c0038a.d(motionEvent, matrix);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt != null && childAt.getImportantForAccessibility() == 4) {
            return false;
        }
        return super.requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        a aVar;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && (aVar = this.f692h) != null) {
            this.f692h = null;
            viewTreeObserver.removeOnGlobalFocusChangeListener(aVar);
        }
        ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
        if (viewTreeObserver2.isAlive() && this.f692h == null) {
            a aVar2 = new a(onFocusChangeListener, this);
            this.f692h = aVar2;
            viewTreeObserver2.addOnGlobalFocusChangeListener(aVar2);
        }
    }
}
