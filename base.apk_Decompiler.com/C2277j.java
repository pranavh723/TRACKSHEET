package f3;

import V4.i;
import android.content.Context;
import android.text.TextUtils;
import i2.y;
import java.util.Arrays;
import m2.c;

/* renamed from: f3.j  reason: case insensitive filesystem */
public final class C2277j {

    /* renamed from: a  reason: collision with root package name */
    public final String f19477a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19478b;

    /* renamed from: c  reason: collision with root package name */
    public final String f19479c;

    /* renamed from: d  reason: collision with root package name */
    public final String f19480d;

    /* renamed from: e  reason: collision with root package name */
    public final String f19481e;

    /* renamed from: f  reason: collision with root package name */
    public final String f19482f;

    /* renamed from: g  reason: collision with root package name */
    public final String f19483g;

    public C2277j(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        y.j("ApplicationId must be set.", !c.a(str));
        this.f19478b = str;
        this.f19477a = str2;
        this.f19479c = str3;
        this.f19480d = str4;
        this.f19481e = str5;
        this.f19482f = str6;
        this.f19483g = str7;
    }

    public static C2277j a(Context context) {
        i iVar = new i(context, 18);
        String y2 = iVar.y("google_app_id");
        if (TextUtils.isEmpty(y2)) {
            return null;
        }
        return new C2277j(y2, iVar.y("google_api_key"), iVar.y("firebase_database_url"), iVar.y("ga_trackingId"), iVar.y("gcm_defaultSenderId"), iVar.y("google_storage_bucket"), iVar.y("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2277j)) {
            return false;
        }
        C2277j jVar = (C2277j) obj;
        if (!y.l(this.f19478b, jVar.f19478b) || !y.l(this.f19477a, jVar.f19477a) || !y.l(this.f19479c, jVar.f19479c) || !y.l(this.f19480d, jVar.f19480d) || !y.l(this.f19481e, jVar.f19481e) || !y.l(this.f19482f, jVar.f19482f) || !y.l(this.f19483g, jVar.f19483g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19478b, this.f19477a, this.f19479c, this.f19480d, this.f19481e, this.f19482f, this.f19483g});
    }

    public final String toString() {
        i iVar = new i((Object) this);
        iVar.c("applicationId", this.f19478b);
        iVar.c("apiKey", this.f19477a);
        iVar.c("databaseUrl", this.f19479c);
        iVar.c("gcmSenderId", this.f19481e);
        iVar.c("storageBucket", this.f19482f);
        iVar.c("projectId", this.f19483g);
        return iVar.toString();
    }
}
