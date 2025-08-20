package c0;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import n1.A0;
import n1.H0;
import p0.AbstractC0708h;
/* renamed from: c0.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0377d implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3680a;

    public /* synthetic */ C0377d(int i3) {
        this.f3680a = i3;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f3680a) {
            case 0:
                int Y2 = AbstractC0708h.Y(parcel);
                int i3 = 0;
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                Uri uri = null;
                String str5 = null;
                String str6 = null;
                ArrayList arrayList = null;
                String str7 = null;
                String str8 = null;
                long j3 = 0;
                while (parcel.dataPosition() < Y2) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 1:
                            i3 = AbstractC0708h.M(readInt, parcel);
                            break;
                        case 2:
                            str = AbstractC0708h.l(readInt, parcel);
                            break;
                        case 3:
                            str2 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case 4:
                            str3 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case 5:
                            str4 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case 6:
                            uri = (Uri) AbstractC0708h.k(parcel, readInt, Uri.CREATOR);
                            break;
                        case 7:
                            str5 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case '\b':
                            j3 = AbstractC0708h.O(readInt, parcel);
                            break;
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            str6 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            arrayList = AbstractC0708h.p(parcel, readInt, Scope.CREATOR);
                            break;
                        case 11:
                            str7 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            str8 = AbstractC0708h.l(readInt, parcel);
                            break;
                        default:
                            AbstractC0708h.U(readInt, parcel);
                            break;
                    }
                }
                AbstractC0708h.q(Y2, parcel);
                return new GoogleSignInAccount(i3, str, str2, str3, str4, uri, str5, j3, str6, arrayList, str7, str8);
            case 1:
                int Y3 = AbstractC0708h.Y(parcel);
                ArrayList arrayList2 = null;
                int i4 = 0;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                ArrayList arrayList3 = null;
                Account account = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < Y3) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 1:
                            i4 = AbstractC0708h.M(readInt2, parcel);
                            break;
                        case 2:
                            arrayList3 = AbstractC0708h.p(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) AbstractC0708h.k(parcel, readInt2, Account.CREATOR);
                            break;
                        case 4:
                            z3 = AbstractC0708h.F(readInt2, parcel);
                            break;
                        case 5:
                            z4 = AbstractC0708h.F(readInt2, parcel);
                            break;
                        case 6:
                            z5 = AbstractC0708h.F(readInt2, parcel);
                            break;
                        case 7:
                            str9 = AbstractC0708h.l(readInt2, parcel);
                            break;
                        case '\b':
                            str10 = AbstractC0708h.l(readInt2, parcel);
                            break;
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            arrayList2 = AbstractC0708h.p(parcel, readInt2, d0.a.CREATOR);
                            break;
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            str11 = AbstractC0708h.l(readInt2, parcel);
                            break;
                        default:
                            AbstractC0708h.U(readInt2, parcel);
                            break;
                    }
                }
                AbstractC0708h.q(Y3, parcel);
                return new GoogleSignInOptions(i4, arrayList3, account, z3, z4, z5, str9, str10, GoogleSignInOptions.i(arrayList2), str11);
            default:
                int Y4 = AbstractC0708h.Y(parcel);
                String str12 = "";
                GoogleSignInAccount googleSignInAccount = null;
                String str13 = "";
                while (parcel.dataPosition() < Y4) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 != 4) {
                        if (c3 != 7) {
                            if (c3 != '\b') {
                                AbstractC0708h.U(readInt3, parcel);
                            } else {
                                str13 = AbstractC0708h.l(readInt3, parcel);
                            }
                        } else {
                            googleSignInAccount = (GoogleSignInAccount) AbstractC0708h.k(parcel, readInt3, GoogleSignInAccount.CREATOR);
                        }
                    } else {
                        str12 = AbstractC0708h.l(readInt3, parcel);
                    }
                }
                AbstractC0708h.q(Y4, parcel);
                return new SignInAccount(str12, googleSignInAccount, str13);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        switch (this.f3680a) {
            case 0:
                return new GoogleSignInAccount[i3];
            case 1:
                return new GoogleSignInOptions[i3];
            default:
                return new SignInAccount[i3];
        }
    }
}
