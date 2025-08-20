package R1;

import C1.B;
import J0.l;
import Q1.x;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0417d;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
/* loaded from: classes.dex */
public final /* synthetic */ class g implements M1.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1483a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f1484b;

    public /* synthetic */ g(e eVar, int i3) {
        this.f1483a = i3;
        this.f1484b = eVar;
    }

    @Override // M1.b
    public final void e(Object obj, B.d dVar) {
        switch (this.f1483a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) obj;
                final String str = (String) arrayList2.get(0);
                final Boolean bool = (Boolean) arrayList2.get(1);
                x xVar = new x(arrayList, dVar, 4);
                this.f1484b.getClass();
                final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: R1.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                        Boolean bool2 = bool;
                        String str2 = str;
                        switch (r4) {
                            case 0:
                                HashMap hashMap = e.f1478c;
                                try {
                                    J0.h.e(str2).l(bool2);
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e3) {
                                    taskCompletionSource2.setException(e3);
                                    return;
                                }
                            default:
                                HashMap hashMap2 = e.f1478c;
                                try {
                                    J0.h e4 = J0.h.e(str2);
                                    boolean booleanValue = bool2.booleanValue();
                                    e4.a();
                                    if (e4.f765e.compareAndSet(!booleanValue, booleanValue)) {
                                        boolean z3 = ComponentCallbacks2C0417d.f4006e.f4007a.get();
                                        if (booleanValue && z3) {
                                            e4.j(true);
                                        } else if (!booleanValue && z3) {
                                            e4.j(false);
                                        }
                                    }
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e5) {
                                    taskCompletionSource2.setException(e5);
                                    return;
                                }
                        }
                    }
                });
                e.c(taskCompletionSource, xVar);
                return;
            case 1:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = (ArrayList) obj;
                final String str2 = (String) arrayList4.get(0);
                final Boolean bool2 = (Boolean) arrayList4.get(1);
                x xVar2 = new x(arrayList3, dVar, 5);
                this.f1484b.getClass();
                final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: R1.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource2;
                        Boolean bool22 = bool2;
                        String str22 = str2;
                        switch (r4) {
                            case 0:
                                HashMap hashMap = e.f1478c;
                                try {
                                    J0.h.e(str22).l(bool22);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e3) {
                                    taskCompletionSource22.setException(e3);
                                    return;
                                }
                            default:
                                HashMap hashMap2 = e.f1478c;
                                try {
                                    J0.h e4 = J0.h.e(str22);
                                    boolean booleanValue = bool22.booleanValue();
                                    e4.a();
                                    if (e4.f765e.compareAndSet(!booleanValue, booleanValue)) {
                                        boolean z3 = ComponentCallbacks2C0417d.f4006e.f4007a.get();
                                        if (booleanValue && z3) {
                                            e4.j(true);
                                        } else if (!booleanValue && z3) {
                                            e4.j(false);
                                        }
                                    }
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e5) {
                                    taskCompletionSource22.setException(e5);
                                    return;
                                }
                        }
                    }
                });
                e.c(taskCompletionSource2, xVar2);
                return;
            case 2:
                x xVar3 = new x(new ArrayList(), dVar, 6);
                this.f1484b.getClass();
                TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new E.g(6, (String) ((ArrayList) obj).get(0), taskCompletionSource3));
                e.c(taskCompletionSource3, xVar3);
                return;
            case 3:
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = (ArrayList) obj;
                i iVar = (i) arrayList6.get(1);
                x xVar4 = new x(arrayList5, dVar, 7);
                e eVar = this.f1484b;
                eVar.getClass();
                TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new c(eVar, iVar, (String) arrayList6.get(0), taskCompletionSource4, 0));
                e.c(taskCompletionSource4, xVar4);
                return;
            case 4:
                x xVar5 = new x(new ArrayList(), dVar, 8);
                final e eVar2 = this.f1484b;
                eVar2.getClass();
                final TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: R1.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList arrayList7;
                        switch (r3) {
                            case 0:
                                TaskCompletionSource taskCompletionSource6 = taskCompletionSource5;
                                HashMap hashMap = e.f1478c;
                                e eVar3 = eVar2;
                                eVar3.getClass();
                                try {
                                    l a3 = l.a(eVar3.f1479a);
                                    if (a3 == null) {
                                        taskCompletionSource6.setException(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                    } else {
                                        taskCompletionSource6.setResult(e.a(a3));
                                    }
                                    return;
                                } catch (Exception e3) {
                                    taskCompletionSource6.setException(e3);
                                    return;
                                }
                            default:
                                e eVar4 = eVar2;
                                TaskCompletionSource taskCompletionSource7 = taskCompletionSource5;
                                HashMap hashMap2 = e.f1478c;
                                eVar4.getClass();
                                try {
                                    if (!eVar4.f1480b) {
                                        eVar4.f1480b = true;
                                    } else {
                                        Tasks.await(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                    }
                                    synchronized (J0.h.f760k) {
                                        arrayList7 = new ArrayList(J0.h.f761l.values());
                                    }
                                    ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                    Iterator it = arrayList7.iterator();
                                    while (it.hasNext()) {
                                        TaskCompletionSource taskCompletionSource8 = new TaskCompletionSource();
                                        FlutterFirebasePlugin.cachedThreadPool.execute(new B(eVar4, (J0.h) it.next(), taskCompletionSource8, 2));
                                        arrayList8.add((j) Tasks.await(taskCompletionSource8.getTask()));
                                    }
                                    taskCompletionSource7.setResult(arrayList8);
                                    return;
                                } catch (Exception e4) {
                                    taskCompletionSource7.setException(e4);
                                    return;
                                }
                        }
                    }
                });
                e.c(taskCompletionSource5, xVar5);
                return;
            default:
                x xVar6 = new x(new ArrayList(), dVar, 9);
                final e eVar3 = this.f1484b;
                eVar3.getClass();
                final TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: R1.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList arrayList7;
                        switch (r3) {
                            case 0:
                                TaskCompletionSource taskCompletionSource62 = taskCompletionSource6;
                                HashMap hashMap = e.f1478c;
                                e eVar32 = eVar3;
                                eVar32.getClass();
                                try {
                                    l a3 = l.a(eVar32.f1479a);
                                    if (a3 == null) {
                                        taskCompletionSource62.setException(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                    } else {
                                        taskCompletionSource62.setResult(e.a(a3));
                                    }
                                    return;
                                } catch (Exception e3) {
                                    taskCompletionSource62.setException(e3);
                                    return;
                                }
                            default:
                                e eVar4 = eVar3;
                                TaskCompletionSource taskCompletionSource7 = taskCompletionSource6;
                                HashMap hashMap2 = e.f1478c;
                                eVar4.getClass();
                                try {
                                    if (!eVar4.f1480b) {
                                        eVar4.f1480b = true;
                                    } else {
                                        Tasks.await(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                    }
                                    synchronized (J0.h.f760k) {
                                        arrayList7 = new ArrayList(J0.h.f761l.values());
                                    }
                                    ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                    Iterator it = arrayList7.iterator();
                                    while (it.hasNext()) {
                                        TaskCompletionSource taskCompletionSource8 = new TaskCompletionSource();
                                        FlutterFirebasePlugin.cachedThreadPool.execute(new B(eVar4, (J0.h) it.next(), taskCompletionSource8, 2));
                                        arrayList8.add((j) Tasks.await(taskCompletionSource8.getTask()));
                                    }
                                    taskCompletionSource7.setResult(arrayList8);
                                    return;
                                } catch (Exception e4) {
                                    taskCompletionSource7.setException(e4);
                                    return;
                                }
                        }
                    }
                });
                e.c(taskCompletionSource6, xVar6);
                return;
        }
    }
}
