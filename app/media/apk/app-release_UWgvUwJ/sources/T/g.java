package t;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.example.ubicacion_amigos.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public final class g {
    public static final ArrayList d = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public WeakHashMap f5669a;

    /* renamed from: b  reason: collision with root package name */
    public SparseArray f5670b;

    /* renamed from: c  reason: collision with root package name */
    public WeakReference f5671c;

    public final View a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f5669a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View a3 = a(viewGroup.getChildAt(childCount));
                    if (a3 != null) {
                        return a3;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                arrayList.get(size).getClass();
                throw new ClassCastException();
            }
        }
        return null;
    }
}
