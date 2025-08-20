package com.google.android.material.color;

import android.content.Context;
import android.content.res.loader.ResourcesLoader;
import android.content.res.loader.ResourcesProvider;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.util.Log;
import io.sentry.SentryInstantDate$$ExternalSyntheticApiModelOutline0;
import io.sentry.android.core.SentryLogcatAdapter;
import io.sentry.instrumentation.file.SentryFileOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public final class ColorResourcesLoaderCreator {
    private static final String TAG = "ColorResourcesLoaderCreator";

    private ColorResourcesLoaderCreator() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ResourcesLoader create(Context context, Map<Integer, Integer> map) {
        FileDescriptor fileDescriptor;
        ResourcesProvider loadFromTable;
        try {
            byte[] create = ColorResourcesTableCreator.create(context, map);
            Log.i(TAG, "Table created, length: " + create.length);
            if (create.length == 0) {
                return null;
            }
            try {
                fileDescriptor = Os.memfd_create("temp.arsc", 0);
            } catch (Throwable th) {
                th = th;
                fileDescriptor = null;
            }
            try {
                FileOutputStream create2 = SentryFileOutputStream.Factory.create(new FileOutputStream(fileDescriptor), fileDescriptor);
                create2.write(create);
                ParcelFileDescriptor dup = ParcelFileDescriptor.dup(fileDescriptor);
                try {
                    SentryInstantDate$$ExternalSyntheticApiModelOutline0.m$2();
                    ResourcesLoader m = SentryInstantDate$$ExternalSyntheticApiModelOutline0.m();
                    loadFromTable = ResourcesProvider.loadFromTable(dup, null);
                    m.addProvider(loadFromTable);
                    if (dup != null) {
                        dup.close();
                    }
                    create2.close();
                    if (fileDescriptor != null) {
                        Os.close(fileDescriptor);
                    }
                    return m;
                } catch (Throwable th2) {
                    if (dup != null) {
                        try {
                            dup.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                if (fileDescriptor != null) {
                    Os.close(fileDescriptor);
                }
                throw th;
            }
        } catch (Exception e) {
            SentryLogcatAdapter.e(TAG, "Failed to create the ColorResourcesTableCreator.", e);
            return null;
        }
    }
}
