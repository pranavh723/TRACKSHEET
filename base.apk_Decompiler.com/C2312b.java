package g3;

import android.text.TextUtils;
import j3.C2374a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: g3.b  reason: case insensitive filesystem */
public final class C2312b {

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f19621g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* renamed from: h  reason: collision with root package name */
    public static final SimpleDateFormat f19622h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* renamed from: a  reason: collision with root package name */
    public final String f19623a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19624b;

    /* renamed from: c  reason: collision with root package name */
    public final String f19625c;

    /* renamed from: d  reason: collision with root package name */
    public final Date f19626d;

    /* renamed from: e  reason: collision with root package name */
    public final long f19627e;

    /* renamed from: f  reason: collision with root package name */
    public final long f19628f;

    public C2312b(String str, String str2, String str3, Date date, long j, long j5) {
        this.f19623a = str;
        this.f19624b = str2;
        this.f19625c = str3;
        this.f19626d = date;
        this.f19627e = j;
        this.f19628f = j5;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, j3.a] */
    public final C2374a a() {
        ? obj = new Object();
        obj.f20214a = "frc";
        obj.f20225m = this.f19626d.getTime();
        obj.f20215b = this.f19623a;
        obj.f20216c = this.f19624b;
        String str = this.f19625c;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        obj.f20217d = str;
        obj.f20218e = this.f19627e;
        obj.j = this.f19628f;
        return obj;
    }
}
