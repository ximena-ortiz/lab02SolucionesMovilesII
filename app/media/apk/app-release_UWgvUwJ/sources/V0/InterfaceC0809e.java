package v0;

import android.os.Looper;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
/* renamed from: v0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0809e {
    Task removeLocationUpdates(AbstractC0813i abstractC0813i);

    Task requestLocationUpdates(LocationRequest locationRequest, AbstractC0813i abstractC0813i, Looper looper);
}
