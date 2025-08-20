package C1;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.PriorityQueue;
/* renamed from: C1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0038a {

    /* renamed from: f  reason: collision with root package name */
    public static final Matrix f259f = new Matrix();

    /* renamed from: a  reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.k f260a;

    /* renamed from: b  reason: collision with root package name */
    public final B.d f261b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f262c;
    public final HashMap d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public int f263e;

    public C0038a(io.flutter.embedding.engine.renderer.k kVar, boolean z3) {
        this.f260a = kVar;
        if (B.d.d == null) {
            B.d.d = new B.d(3);
        }
        this.f261b = B.d.d;
        this.f262c = z3;
    }

    public static int b(int i3) {
        if (i3 == 0) {
            return 4;
        }
        if (i3 == 1) {
            return 6;
        }
        if (i3 == 5) {
            return 4;
        }
        if (i3 == 6) {
            return 6;
        }
        if (i3 == 2) {
            return 5;
        }
        if (i3 == 7) {
            return 3;
        }
        if (i3 == 3) {
            return 0;
        }
        if (i3 == 8) {
            return 3;
        }
        return -1;
    }

    public final void a(MotionEvent motionEvent, int i3, int i4, int i5, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        int i6;
        int i7;
        long j3;
        int i8;
        long j4;
        int i9;
        float[] fArr;
        double d;
        double d3;
        MotionEvent motionEvent2;
        double d4;
        double d5;
        double d6;
        C0038a c0038a;
        float c3;
        float c4;
        float scaledHorizontalScrollFactor;
        InputDevice.MotionRange motionRange;
        if (i4 == -1) {
            return;
        }
        int pointerId = motionEvent.getPointerId(i3);
        int toolType = motionEvent.getToolType(i3);
        if (toolType != 1) {
            if (toolType != 2) {
                i6 = 3;
                if (toolType != 3) {
                    if (toolType != 4) {
                        i6 = 5;
                    }
                } else {
                    i6 = 1;
                }
            } else {
                i6 = 2;
            }
        } else {
            i6 = 0;
        }
        float[] fArr2 = {motionEvent.getX(i3), motionEvent.getY(i3)};
        matrix.mapPoints(fArr2);
        HashMap hashMap = this.d;
        if (i6 == 1) {
            j3 = motionEvent.getButtonState() & 31;
            if (j3 == 0 && motionEvent.getSource() == 8194) {
                i7 = 4;
                if (i4 == 4) {
                    hashMap.put(Integer.valueOf(pointerId), fArr2);
                }
            } else {
                i7 = 4;
            }
        } else {
            i7 = 4;
            j3 = i6 == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
        }
        boolean containsKey = hashMap.containsKey(Integer.valueOf(pointerId));
        if (containsKey) {
            if (i4 == i7) {
                i8 = 7;
            } else if (i4 == 5) {
                i8 = 8;
            } else if (i4 != 6 && i4 != 0) {
                i8 = -1;
            } else {
                i8 = 9;
            }
            if (i8 == -1) {
                return;
            }
        } else {
            i8 = -1;
        }
        if (this.f262c) {
            B.d dVar = this.f261b;
            dVar.getClass();
            j4 = M.f257b.incrementAndGet();
            ((LongSparseArray) dVar.f59b).put(j4, MotionEvent.obtain(motionEvent));
            ((PriorityQueue) dVar.f60c).add(Long.valueOf(j4));
        } else {
            j4 = 0;
        }
        if (motionEvent.getActionMasked() == 8) {
            i9 = 1;
        } else {
            i9 = 0;
        }
        long j5 = j3;
        byteBuffer.putLong(j4);
        byteBuffer.putLong(motionEvent.getEventTime() * 1000);
        if (containsKey) {
            byteBuffer.putLong(i8);
            byteBuffer.putLong(4L);
        } else {
            byteBuffer.putLong(i4);
            byteBuffer.putLong(i6);
        }
        byteBuffer.putLong(i9);
        byteBuffer.putLong(pointerId);
        byteBuffer.putLong(0L);
        if (containsKey) {
            float[] fArr3 = (float[]) hashMap.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr3[0]);
            byteBuffer.putDouble(fArr3[1]);
        } else {
            byteBuffer.putDouble(fArr2[0]);
            byteBuffer.putDouble(fArr2[1]);
        }
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putLong(j5);
        byteBuffer.putLong(0L);
        byteBuffer.putLong(0L);
        byteBuffer.putDouble(motionEvent.getPressure(i3));
        if (motionEvent.getDevice() != null && (motionRange = motionEvent.getDevice().getMotionRange(2)) != null) {
            d = motionRange.getMin();
            fArr = fArr2;
            d3 = motionRange.getMax();
        } else {
            fArr = fArr2;
            d = 0.0d;
            d3 = 1.0d;
        }
        byteBuffer.putDouble(d);
        byteBuffer.putDouble(d3);
        if (i6 == 2) {
            motionEvent2 = motionEvent;
            byteBuffer.putDouble(motionEvent2.getAxisValue(24, i3));
            byteBuffer.putDouble(0.0d);
        } else {
            motionEvent2 = motionEvent;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(motionEvent.getSize(i3));
        byteBuffer.putDouble(motionEvent.getToolMajor(i3));
        byteBuffer.putDouble(motionEvent.getToolMinor(i3));
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(motionEvent2.getAxisValue(8, i3));
        if (i6 == 2) {
            byteBuffer.putDouble(motionEvent2.getAxisValue(25, i3));
        } else {
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putLong(i5);
        if (i9 == 1) {
            if (context != null) {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 26) {
                    scaledHorizontalScrollFactor = ViewConfiguration.get(context).getScaledHorizontalScrollFactor();
                    c3 = scaledHorizontalScrollFactor;
                    c0038a = this;
                } else {
                    c0038a = this;
                    c3 = c0038a.c(context);
                }
                d5 = c3;
                if (i10 >= 26) {
                    c4 = ViewConfiguration.get(context).getScaledVerticalScrollFactor();
                } else {
                    c4 = c0038a.c(context);
                }
                d6 = c4;
            } else {
                d5 = 48.0d;
                d6 = 48.0d;
            }
            byteBuffer.putDouble(d5 * (-motionEvent2.getAxisValue(10, i3)));
            byteBuffer.putDouble(d6 * (-motionEvent2.getAxisValue(9, i3)));
        } else {
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        if (containsKey) {
            float[] fArr4 = (float[]) hashMap.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr[0] - fArr4[0]);
            byteBuffer.putDouble(fArr[1] - fArr4[1]);
            d4 = 0.0d;
        } else {
            d4 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(d4);
        byteBuffer.putDouble(d4);
        byteBuffer.putDouble(1.0d);
        byteBuffer.putDouble(d4);
        byteBuffer.putLong(0L);
        if (containsKey && i8 == 9) {
            hashMap.remove(Integer.valueOf(pointerId));
        }
    }

    public final int c(Context context) {
        if (this.f263e == 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                return 48;
            }
            this.f263e = (int) typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f263e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
        if (r4 != 4) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.view.MotionEvent r16, android.graphics.Matrix r17) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.C0038a.d(android.view.MotionEvent, android.graphics.Matrix):void");
    }
}
