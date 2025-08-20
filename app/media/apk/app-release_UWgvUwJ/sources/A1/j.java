package A1;

import android.location.Location;
import android.os.Build;
import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.location.LocationResult;
import java.util.HashMap;
import java.util.List;
import v0.AbstractC0813i;
/* loaded from: classes.dex */
public final class j extends AbstractC0813i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f13a;

    public j(k kVar) {
        this.f13a = kVar;
    }

    @Override // v0.AbstractC0813i
    public final void onLocationResult(LocationResult locationResult) {
        Location location;
        float speedAccuracyMetersPerSecond;
        float verticalAccuracyMeters;
        float bearingAccuracyDegrees;
        List list = locationResult.f4204a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("latitude", Double.valueOf(location.getLatitude()));
        hashMap.put("longitude", Double.valueOf(location.getLongitude()));
        hashMap.put("accuracy", Double.valueOf(location.getAccuracy()));
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            verticalAccuracyMeters = location.getVerticalAccuracyMeters();
            hashMap.put("verticalAccuracy", Double.valueOf(verticalAccuracyMeters));
            bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
            hashMap.put("headingAccuracy", Double.valueOf(bearingAccuracyDegrees));
        }
        if (i3 >= 29) {
            hashMap.put("elapsedRealtimeUncertaintyNanos", Double.valueOf(i.a(location)));
        }
        hashMap.put("provider", location.getProvider());
        if (location.getExtras() != null) {
            hashMap.put("satelliteNumber", Integer.valueOf(location.getExtras().getInt("satellites")));
        }
        hashMap.put("elapsedRealtimeNanos", Double.valueOf(location.getElapsedRealtimeNanos()));
        if (location.isFromMockProvider()) {
            hashMap.put("isMock", Double.valueOf(1.0d));
        }
        k kVar = this.f13a;
        Double d = kVar.f20h;
        if (d != null && i3 >= 24) {
            hashMap.put("altitude", d);
        } else {
            hashMap.put("altitude", Double.valueOf(location.getAltitude()));
        }
        hashMap.put("speed", Double.valueOf(location.getSpeed()));
        if (i3 >= 26) {
            speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
            hashMap.put("speed_accuracy", Double.valueOf(speedAccuracyMetersPerSecond));
        }
        hashMap.put("heading", Double.valueOf(location.getBearing()));
        hashMap.put("time", Double.valueOf(location.getTime()));
        L1.i iVar = kVar.f28p;
        if (iVar != null) {
            iVar.c(hashMap);
            kVar.f28p = null;
        }
        M1.g gVar = kVar.f25m;
        if (gVar != null) {
            gVar.c(hashMap);
            return;
        }
        zzbp zzbpVar = kVar.f15b;
        if (zzbpVar != null) {
            zzbpVar.removeLocationUpdates(kVar.f18f);
        }
    }
}
