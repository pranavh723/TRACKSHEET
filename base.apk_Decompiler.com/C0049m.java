package B2;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.C2045f1;
import com.google.android.gms.internal.measurement.C2050g1;
import i2.y;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import n5.h;

/* renamed from: B2.m  reason: case insensitive filesystem */
public final class C0049m {

    /* renamed from: a  reason: collision with root package name */
    public final String f1228a;

    /* renamed from: b  reason: collision with root package name */
    public long f1229b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1230c;

    public C0049m(C0055o oVar, String str) {
        Objects.requireNonNull(oVar);
        this.f1230c = oVar;
        y.e(str);
        this.f1228a = str;
        this.f1229b = -1;
    }

    public List a() {
        List list;
        C0055o oVar = (C0055o) this.f1230c;
        ArrayList arrayList = new ArrayList();
        String valueOf = String.valueOf(this.f1229b);
        String str = this.f1228a;
        Cursor cursor = null;
        try {
            cursor = oVar.i0().query("raw_events", new String[]{"rowid", Constants.NAME, io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str, valueOf}, (String) null, (String) null, "rowid", "1000");
            if (cursor.moveToFirst()) {
                do {
                    boolean z3 = false;
                    long j = cursor.getLong(0);
                    long j5 = cursor.getLong(3);
                    if (cursor.getLong(5) == 1) {
                        z3 = true;
                    }
                    byte[] blob = cursor.getBlob(4);
                    if (j > this.f1229b) {
                        this.f1229b = j;
                    }
                    try {
                        C2045f1 f1Var = (C2045f1) C0023d0.e0(C2050g1.z(), blob);
                        String string = cursor.getString(1);
                        if (string == null) {
                            string = "";
                        }
                        f1Var.b();
                        ((C2050g1) f1Var.f18457s).F(string);
                        long j6 = cursor.getLong(2);
                        f1Var.b();
                        ((C2050g1) f1Var.f18457s).G(j6);
                        arrayList.add(new C0046l(j, j5, z3, (C2050g1) f1Var.e()));
                    } catch (IOException e4) {
                        Z z6 = ((C0088z0) oVar.f768s).f1414w;
                        C0088z0.l(z6);
                        z6.f910x.h(Z.z(str), e4, "Data loss. Failed to merge raw event. appId");
                    }
                } while (cursor.moveToNext());
                list = arrayList;
            } else {
                list = Collections.EMPTY_LIST;
            }
        } catch (SQLiteException e6) {
            Z z7 = ((C0088z0) oVar.f768s).f1414w;
            C0088z0.l(z7);
            z7.f910x.h(Z.z(str), e6, "Data loss. Error querying raw events batch. appId");
            list = arrayList;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
        return list;
    }

    public C0049m(C0055o oVar, String str, long j) {
        Objects.requireNonNull(oVar);
        this.f1230c = oVar;
        y.e(str);
        this.f1228a = str;
        this.f1229b = oVar.O("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j)}, -1);
    }

    public C0049m(Parcel parcel) {
        h.e("parcel", parcel);
        byte[] bArr = new byte[parcel.readInt()];
        this.f1230c = bArr;
        parcel.readByteArray(bArr);
        String readString = parcel.readString();
        h.b(readString);
        this.f1228a = readString;
        this.f1229b = parcel.readLong();
    }
}
