package o0;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzb;
import java.lang.reflect.Field;
import y.V;
/* renamed from: o0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0690b extends zzb implements InterfaceC0689a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5532a;

    public BinderC0690b(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper");
        this.f5532a = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.common.zza, o0.a] */
    public static InterfaceC0689a a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        if (queryLocalInterface instanceof InterfaceC0689a) {
            return (InterfaceC0689a) queryLocalInterface;
        }
        return new zza(iBinder, "com.google.android.gms.dynamic.IObjectWrapper");
    }

    public static Object b(InterfaceC0689a interfaceC0689a) {
        if (interfaceC0689a instanceof BinderC0690b) {
            return ((BinderC0690b) interfaceC0689a).f5532a;
        }
        IBinder asBinder = interfaceC0689a.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i3 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i3++;
                field = field2;
            }
        }
        if (i3 == 1) {
            F.h(field);
            if (!field.isAccessible()) {
                field.setAccessible(true);
                try {
                    return field.get(asBinder);
                } catch (IllegalAccessException e3) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e3);
                } catch (NullPointerException e4) {
                    throw new IllegalArgumentException("Binder object is null.", e4);
                }
            }
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        throw new IllegalArgumentException(V.d(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
    }
}
