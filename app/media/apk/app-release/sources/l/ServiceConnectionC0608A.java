package l;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import b.AbstractBinderC0340b;
import b.InterfaceC0341c;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* renamed from: l.A  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC0608A implements Handler.Callback, ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5352a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f5353b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f5354c = new HashMap();
    public HashSet d = new HashSet();

    public ServiceConnectionC0608A(Context context) {
        this.f5352a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f5353b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(z zVar) {
        boolean z3;
        ArrayDeque arrayDeque;
        boolean isLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = zVar.f5393a;
        if (isLoggable) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + zVar.d.size() + " queued tasks");
        }
        if (zVar.d.isEmpty()) {
            return;
        }
        if (zVar.f5394b) {
            z3 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f5352a;
            boolean bindService = context.bindService(component, this, 33);
            zVar.f5394b = bindService;
            if (bindService) {
                zVar.f5396e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z3 = zVar.f5394b;
        }
        if (z3 && zVar.f5395c != null) {
            while (true) {
                arrayDeque = zVar.d;
                x xVar = (x) arrayDeque.peek();
                if (xVar == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + xVar);
                    }
                    xVar.a(zVar.f5395c);
                    arrayDeque.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + componentName);
                    }
                } catch (RemoteException e3) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e3);
                }
            }
            if (!arrayDeque.isEmpty()) {
                b(zVar);
                return;
            }
            return;
        }
        b(zVar);
    }

    public final void b(z zVar) {
        Handler handler = this.f5353b;
        ComponentName componentName = zVar.f5393a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i3 = zVar.f5396e;
        int i4 = i3 + 1;
        zVar.f5396e = i4;
        if (i4 > 6) {
            StringBuilder sb = new StringBuilder("Giving up on delivering ");
            ArrayDeque arrayDeque = zVar.d;
            sb.append(arrayDeque.size());
            sb.append(" tasks to ");
            sb.append(componentName);
            sb.append(" after ");
            sb.append(zVar.f5396e);
            sb.append(" retries");
            Log.w("NotifManCompat", sb.toString());
            arrayDeque.clear();
            return;
        }
        int i5 = (1 << i3) * 1000;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Scheduling retry for " + i5 + " ms");
        }
        handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i5);
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [b.a, java.lang.Object] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i3 = message.what;
        InterfaceC0341c interfaceC0341c = null;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        return false;
                    }
                    z zVar = (z) this.f5354c.get((ComponentName) message.obj);
                    if (zVar != null) {
                        a(zVar);
                    }
                    return true;
                }
                z zVar2 = (z) this.f5354c.get((ComponentName) message.obj);
                if (zVar2 != null) {
                    if (zVar2.f5394b) {
                        this.f5352a.unbindService(this);
                        zVar2.f5394b = false;
                    }
                    zVar2.f5395c = null;
                }
                return true;
            }
            y yVar = (y) message.obj;
            ComponentName componentName = yVar.f5391a;
            IBinder iBinder = yVar.f5392b;
            z zVar3 = (z) this.f5354c.get(componentName);
            if (zVar3 != null) {
                int i4 = AbstractBinderC0340b.f3438a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC0341c.f3439g);
                    if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0341c)) {
                        interfaceC0341c = (InterfaceC0341c) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.f3437a = iBinder;
                        interfaceC0341c = obj;
                    }
                }
                zVar3.f5395c = interfaceC0341c;
                zVar3.f5396e = 0;
                a(zVar3);
            }
            return true;
        }
        x xVar = (x) message.obj;
        String string = Settings.Secure.getString(this.f5352a.getContentResolver(), "enabled_notification_listeners");
        synchronized (B.f5355b) {
            if (string != null) {
                try {
                    if (!string.equals(B.f5356c)) {
                        String[] split = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(split.length);
                        for (String str : split) {
                            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                            if (unflattenFromString != null) {
                                hashSet2.add(unflattenFromString.getPackageName());
                            }
                        }
                        B.d = hashSet2;
                        B.f5356c = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hashSet = B.d;
        }
        if (!hashSet.equals(this.d)) {
            this.d = hashSet;
            List<ResolveInfo> queryIntentServices = this.f5352a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet hashSet3 = new HashSet();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName2 + ", not adding listener record.");
                    } else {
                        hashSet3.add(componentName2);
                    }
                }
            }
            Iterator it = hashSet3.iterator();
            while (it.hasNext()) {
                ComponentName componentName3 = (ComponentName) it.next();
                if (!this.f5354c.containsKey(componentName3)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName3);
                    }
                    this.f5354c.put(componentName3, new z(componentName3));
                }
            }
            Iterator it2 = this.f5354c.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet3.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                    }
                    z zVar4 = (z) entry.getValue();
                    if (zVar4.f5394b) {
                        this.f5352a.unbindService(this);
                        zVar4.f5394b = false;
                    }
                    zVar4.f5395c = null;
                    it2.remove();
                }
            }
        }
        for (z zVar5 : this.f5354c.values()) {
            zVar5.d.add(xVar);
            a(zVar5);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f5353b.obtainMessage(1, new y(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f5353b.obtainMessage(2, componentName).sendToTarget();
    }
}
