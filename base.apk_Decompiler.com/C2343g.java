package i2;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.session.a;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.ads.D5;
import f2.d;
import j2.C2371a;
import v2.C2752a;

/* renamed from: i2.g  reason: case insensitive filesystem */
public final class C2343g extends C2371a {
    public static final Parcelable.Creator<C2343g> CREATOR = new a(26);

    /* renamed from: F  reason: collision with root package name */
    public static final Scope[] f19867F = new Scope[0];

    /* renamed from: G  reason: collision with root package name */
    public static final d[] f19868G = new d[0];

    /* renamed from: A  reason: collision with root package name */
    public d[] f19869A;

    /* renamed from: B  reason: collision with root package name */
    public final boolean f19870B;

    /* renamed from: C  reason: collision with root package name */
    public final int f19871C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f19872D;
    public final String E;

    /* renamed from: r  reason: collision with root package name */
    public final int f19873r;

    /* renamed from: s  reason: collision with root package name */
    public final int f19874s;

    /* renamed from: t  reason: collision with root package name */
    public final int f19875t;

    /* renamed from: u  reason: collision with root package name */
    public String f19876u;

    /* renamed from: v  reason: collision with root package name */
    public IBinder f19877v;

    /* renamed from: w  reason: collision with root package name */
    public Scope[] f19878w;

    /* renamed from: x  reason: collision with root package name */
    public Bundle f19879x;

    /* renamed from: y  reason: collision with root package name */
    public Account f19880y;

    /* renamed from: z  reason: collision with root package name */
    public d[] f19881z;

    public C2343g(int i6, int i7, int i8, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, d[] dVarArr, d[] dVarArr2, boolean z3, int i9, boolean z6, String str2) {
        Scope[] scopeArr2;
        Bundle bundle2;
        d[] dVarArr3;
        Object obj;
        if (scopeArr == null) {
            scopeArr2 = f19867F;
        } else {
            scopeArr2 = scopeArr;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        d[] dVarArr4 = f19868G;
        if (dVarArr == null) {
            dVarArr3 = dVarArr4;
        } else {
            dVarArr3 = dVarArr;
        }
        dVarArr4 = dVarArr2 != null ? dVarArr2 : dVarArr4;
        this.f19873r = i6;
        this.f19874s = i7;
        this.f19875t = i8;
        if ("com.google.android.gms".equals(str)) {
            this.f19876u = "com.google.android.gms";
        } else {
            this.f19876u = str;
        }
        if (i6 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i10 = C2337a.f19838s;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof C2345i) {
                    obj = (C2345i) queryLocalInterface;
                } else {
                    obj = new D5(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 3);
                }
                if (obj != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        M m6 = (M) obj;
                        Parcel N6 = m6.N(m6.R(), 2);
                        Account account3 = (Account) C2752a.a(N6, Account.CREATOR);
                        N6.recycle();
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th2;
                    }
                }
            }
            this.f19880y = account2;
        } else {
            this.f19877v = iBinder;
            this.f19880y = account;
        }
        this.f19878w = scopeArr2;
        this.f19879x = bundle2;
        this.f19881z = dVarArr3;
        this.f19869A = dVarArr4;
        this.f19870B = z3;
        this.f19871C = i9;
        this.f19872D = z6;
        this.E = str2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        a.a(this, parcel, i6);
    }
}
