package y;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import x.AbstractC0828a;
import z.AbstractC0898d;
import z.C0895a;
import z.C0897c;
/* loaded from: classes.dex */
public final class z implements LayoutInflater.Factory2 {

    /* renamed from: a  reason: collision with root package name */
    public final J f6192a;

    public z(J j3) {
        this.f6192a = j3;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z3;
        O g3;
        boolean equals = y.class.getName().equals(str);
        J j3 = this.f6192a;
        if (equals) {
            return new y(context, attributeSet, j3);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0828a.f5939a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z3 = AbstractComponentCallbacksC0856t.class.isAssignableFrom(D.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z3 = false;
                }
                if (z3) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    AbstractComponentCallbacksC0856t C3 = resourceId != -1 ? j3.C(resourceId) : null;
                    if (C3 == null && string != null) {
                        C3 = j3.D(string);
                    }
                    if (C3 == null && id != -1) {
                        C3 = j3.C(id);
                    }
                    if (C3 == null) {
                        D H2 = j3.H();
                        context.getClassLoader();
                        C3 = H2.a(attributeValue);
                        C3.f6163n = true;
                        C3.f6171w = resourceId != 0 ? resourceId : id;
                        C3.f6172x = id;
                        C3.f6173y = string;
                        C3.f6164o = true;
                        C3.f6168s = j3;
                        C0858v c0858v = j3.f6008v;
                        C3.f6169t = c0858v;
                        AbstractActivityC0859w abstractActivityC0859w = c0858v.f6178h;
                        C3.f6138D = true;
                        if ((c0858v != null ? c0858v.f6177g : null) != null) {
                            C3.f6138D = true;
                        }
                        g3 = j3.a(C3);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "Fragment " + C3 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!C3.f6164o) {
                        C3.f6164o = true;
                        C3.f6168s = j3;
                        C0858v c0858v2 = j3.f6008v;
                        C3.f6169t = c0858v2;
                        AbstractActivityC0859w abstractActivityC0859w2 = c0858v2.f6178h;
                        C3.f6138D = true;
                        if ((c0858v2 != null ? c0858v2.f6177g : null) != null) {
                            C3.f6138D = true;
                        }
                        g3 = j3.g(C3);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C3 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    C0897c c0897c = AbstractC0898d.f6302a;
                    AbstractC0898d.b(new C0895a(C3, "Attempting to use <fragment> tag to add fragment " + C3 + " to container " + viewGroup));
                    AbstractC0898d.a(C3).getClass();
                    C3.f6139E = viewGroup;
                    g3.j();
                    g3.i();
                    throw new IllegalStateException(W0.z.l("Fragment ", attributeValue, " did not create a view."));
                }
            }
            return null;
        }
        return null;
    }
}
