package d0;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC0418e;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.s;
import com.google.android.gms.internal.p001authapi.zbc;
/* loaded from: classes.dex */
public final class h extends AbstractC0418e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4623a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, int i3) {
        super(W.b.f1762b, oVar);
        this.f4623a = i3;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ s createFailedResult(Status status) {
        int i3 = this.f4623a;
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final void doExecute(com.google.android.gms.common.api.b bVar) {
        switch (this.f4623a) {
            case 0:
                f fVar = (f) bVar;
                l lVar = (l) fVar.getService();
                g gVar = new g(this, 0);
                Parcel zba = lVar.zba();
                zbc.zbd(zba, gVar);
                zbc.zbc(zba, fVar.f4620a);
                lVar.zbb(102, zba);
                return;
            default:
                f fVar2 = (f) bVar;
                l lVar2 = (l) fVar2.getService();
                g gVar2 = new g(this, 1);
                Parcel zba2 = lVar2.zba();
                zbc.zbd(zba2, gVar2);
                zbc.zbc(zba2, fVar2.f4620a);
                lVar2.zbb(103, zba2);
                return;
        }
    }
}
