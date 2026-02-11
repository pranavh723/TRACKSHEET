package u3;

import A3.a;
import A3.b;
import A3.e;
import android.util.Log;
import java.io.IOException;

/* renamed from: u3.g  reason: case insensitive filesystem */
public final class C2692g {

    /* renamed from: d  reason: collision with root package name */
    public static final b f21736d = new b(2);

    /* renamed from: e  reason: collision with root package name */
    public static final a f21737e = new a(14);

    /* renamed from: a  reason: collision with root package name */
    public final e f21738a;

    /* renamed from: b  reason: collision with root package name */
    public String f21739b = null;

    /* renamed from: c  reason: collision with root package name */
    public String f21740c = null;

    public C2692g(e eVar) {
        this.f21738a = eVar;
    }

    public static void a(e eVar, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                eVar.f(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e4) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e4);
            }
        }
    }
}
