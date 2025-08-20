package Y0;

import android.database.sqlite.SQLiteTransactionListener;
/* loaded from: classes.dex */
public final class L implements SQLiteTransactionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ O f2293a;

    public L(O o3) {
        this.f2293a = o3;
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onBegin() {
        this.f2293a.f2301i.w();
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onCommit() {
        this.f2293a.f2301i.r();
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onRollback() {
    }
}
