package com.appsflyer.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.appsflyer.AFLogger;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
@Deprecated
/* loaded from: classes4.dex */
public final class AFa1jSDK implements AFa1fSDK {
    private final AFb1bSDK AFInAppEventType;

    AFa1jSDK() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AFa1wSDK AFInAppEventType(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        AFa1xSDK aFa1xSDK = new AFa1xSDK((byte) 0);
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        try {
            if (!context.bindService(intent, aFa1xSDK, 1)) {
                if (context != null) {
                    context.unbindService(aFa1xSDK);
                }
                throw new IOException("Google Play connection failed");
            } else if (aFa1xSDK.AFInAppEventParameterName) {
                throw new IllegalStateException("Cannot call get on this connection more than once");
            } else {
                aFa1xSDK.AFInAppEventParameterName = true;
                IBinder poll = aFa1xSDK.valueOf.poll(10L, TimeUnit.SECONDS);
                if (poll != null) {
                    AFa1zSDK aFa1zSDK = new AFa1zSDK(poll);
                    return new AFa1wSDK(aFa1zSDK.valueOf(), aFa1zSDK.AFInAppEventType());
                }
                throw new TimeoutException("Timed out waiting for the service connection");
            }
        } finally {
            if (context != null) {
                context.unbindService(aFa1xSDK);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static final class AFa1wSDK {
        final String AFInAppEventParameterName;
        private final boolean values;

        AFa1wSDK(String str, boolean z) {
            this.AFInAppEventParameterName = str;
            this.values = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final boolean AFKeystoreWrapper() {
            return this.values;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static final class AFa1xSDK implements ServiceConnection {
        boolean AFInAppEventParameterName;
        final LinkedBlockingQueue<IBinder> valueOf;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        private AFa1xSDK() {
            this.valueOf = new LinkedBlockingQueue<>(1);
            this.AFInAppEventParameterName = false;
        }

        /* synthetic */ AFa1xSDK(byte b) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.valueOf.put(iBinder);
            } catch (InterruptedException e) {
                AFLogger.afErrorLogForExcManagerOnly("onServiceConnected Interrupted", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static final class AFa1zSDK implements IInterface {
        private final IBinder AFKeystoreWrapper;

        AFa1zSDK(IBinder iBinder) {
            this.AFKeystoreWrapper = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.AFKeystoreWrapper;
        }

        public final String valueOf() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.AFKeystoreWrapper.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        final boolean AFInAppEventType() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                obtain.writeInt(1);
                this.AFKeystoreWrapper.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readInt() != 0;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public AFa1jSDK(AFb1bSDK aFb1bSDK) {
        this.AFInAppEventType = aFb1bSDK;
    }

    @Override // com.appsflyer.internal.AFa1fSDK
    public final void AFInAppEventParameterName() {
        try {
            if (new File(this.AFInAppEventType.AFInAppEventParameterName.getFilesDir(), "AFRequestCache").exists()) {
                return;
            }
            new File(this.AFInAppEventType.AFInAppEventParameterName.getFilesDir(), "AFRequestCache").mkdir();
        } catch (Exception e) {
            AFLogger.afErrorLog("CACHE: Could not create cache directory", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.appsflyer.internal.AFa1fSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String valueOf(com.appsflyer.internal.AFa1rSDK r8) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1jSDK.valueOf(com.appsflyer.internal.AFa1rSDK):java.lang.String");
    }

    @Override // com.appsflyer.internal.AFa1fSDK
    public final List<AFa1rSDK> AFKeystoreWrapper() {
        File[] listFiles;
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(this.AFInAppEventType.AFInAppEventParameterName.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
            }
            listFiles = file.listFiles();
        } catch (Exception e) {
            AFLogger.afErrorLog("CACHE: Could not get cached requests", e);
        }
        if (listFiles == null) {
            return arrayList;
        }
        for (File file2 : listFiles) {
            StringBuilder sb = new StringBuilder("CACHE: Found cached request");
            sb.append(file2.getName());
            AFLogger.afInfoLog(sb.toString());
            arrayList.add(AFInAppEventType(file2));
        }
        return arrayList;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x004a: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:24:0x004a */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.appsflyer.internal.AFa1rSDK AFInAppEventType(java.io.File r5) {
        /*
            java.lang.String r0 = "could not close load reader"
            r1 = 0
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.io.FileInputStream r3 = io.sentry.instrumentation.file.SentryFileInputStream.Factory.create(r3, r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.nio.charset.Charset r4 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            long r3 = r5.length()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L49
            int r3 = (int) r3     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L49
            char[] r3 = new char[r3]     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L49
            r2.read(r3)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L49
            com.appsflyer.internal.AFa1rSDK r4 = new com.appsflyer.internal.AFa1rSDK     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L49
            r4.<init>(r3)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L49
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L49
            r4.AFKeystoreWrapper = r5     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L49
            r2.close()     // Catch: java.io.IOException -> L2e
            goto L32
        L2e:
            r5 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r5)
        L32:
            return r4
        L33:
            r5 = move-exception
            goto L39
        L35:
            r5 = move-exception
            goto L4b
        L37:
            r5 = move-exception
            r2 = r1
        L39:
            java.lang.String r3 = "error while loading request from cache"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r3, r5)     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L48
            r2.close()     // Catch: java.io.IOException -> L44
            goto L48
        L44:
            r5 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r5)
        L48:
            return r1
        L49:
            r5 = move-exception
            r1 = r2
        L4b:
            if (r1 == 0) goto L55
            r1.close()     // Catch: java.io.IOException -> L51
            goto L55
        L51:
            r1 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r1)
        L55:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1jSDK.AFInAppEventType(java.io.File):com.appsflyer.internal.AFa1rSDK");
    }

    @Override // com.appsflyer.internal.AFa1fSDK
    public final boolean valueOf(String str) {
        File file = new File(new File(this.AFInAppEventType.AFInAppEventParameterName.getFilesDir(), "AFRequestCache"), str);
        StringBuilder sb = new StringBuilder("CACHE: Deleting ");
        sb.append(str);
        sb.append(" from cache");
        AFLogger.afInfoLog(sb.toString());
        if (file.exists()) {
            try {
                return file.delete();
            } catch (Exception e) {
                StringBuilder sb2 = new StringBuilder("CACHE: Could not delete ");
                sb2.append(str);
                sb2.append(" from cache");
                AFLogger.afErrorLog(sb2.toString(), e);
                return false;
            }
        }
        return true;
    }

    @Override // com.appsflyer.internal.AFa1fSDK
    public final void valueOf() {
        try {
            File file = new File(this.AFInAppEventType.AFInAppEventParameterName.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return;
            }
            for (File file2 : listFiles) {
                StringBuilder sb = new StringBuilder("CACHE: Found cached request");
                sb.append(file2.getName());
                AFLogger.afInfoLog(sb.toString());
                StringBuilder sb2 = new StringBuilder("CACHE: Deleting ");
                sb2.append(file2.getName());
                sb2.append(" from cache");
                AFLogger.afInfoLog(sb2.toString());
                file2.delete();
            }
        } catch (Exception e) {
            AFLogger.afErrorLog("CACHE: Could not cache request", e);
        }
    }
}
