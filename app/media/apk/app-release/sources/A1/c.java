package A1;

import android.content.Context;
import com.lyokone.location.FlutterLocationService;
import java.io.File;
/* loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ File g(Context context) {
        return context.getDataDir();
    }

    public static /* bridge */ /* synthetic */ void t(FlutterLocationService flutterLocationService) {
        flutterLocationService.stopForeground(1);
    }
}
