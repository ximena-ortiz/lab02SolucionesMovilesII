package A1;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Insets;
import android.hardware.HardwareBuffer;
import android.location.Location;
import android.media.ImageReader;
import android.view.WindowInsets;
/* loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static /* bridge */ /* synthetic */ double a(Location location) {
        return location.getElapsedRealtimeUncertaintyNanos();
    }

    public static /* bridge */ /* synthetic */ int b(Insets insets) {
        return insets.left;
    }

    public static /* bridge */ /* synthetic */ Bitmap c(HardwareBuffer hardwareBuffer, ColorSpace colorSpace) {
        return Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
    }

    public static /* bridge */ /* synthetic */ Insets e(WindowInsets windowInsets) {
        return windowInsets.getSystemGestureInsets();
    }

    public static /* bridge */ /* synthetic */ ImageReader f(int i3, int i4) {
        return ImageReader.newInstance(i3, i4, 1, 3, 768L);
    }

    public static /* synthetic */ WindowInsets.Builder g() {
        return new WindowInsets.Builder();
    }

    public static /* synthetic */ WindowInsets.Builder h(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }

    public static /* synthetic */ void j() {
    }

    public static /* bridge */ /* synthetic */ int n(Insets insets) {
        return insets.top;
    }

    public static /* bridge */ /* synthetic */ ImageReader o(int i3, int i4) {
        return ImageReader.newInstance(i3, i4, 34, 5, 256L);
    }

    public static /* bridge */ /* synthetic */ int q(Insets insets) {
        return insets.right;
    }

    public static /* bridge */ /* synthetic */ int s(Insets insets) {
        return insets.bottom;
    }
}
