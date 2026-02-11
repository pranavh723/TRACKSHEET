package p1;

import B2.V0;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import c5.C0690g;
import com.google.android.gms.internal.ads.C0920b;
import java.util.concurrent.Executors;
import q2.C2597b;
import q2.C2598c;
import s3.C2644a;
import w1.C2765b;

/* renamed from: p1.c  reason: case insensitive filesystem */
public final class C2572c implements C2598c, C2644a, C2765b, C0690g {
    public C0920b b(Context context, String str, C2597b bVar) {
        C0920b bVar2 = new C0920b();
        int d6 = bVar.d(context, str);
        bVar2.f13333a = d6;
        if (d6 != 0) {
            bVar2.f13335c = -1;
            return bVar2;
        }
        int e4 = bVar.e(context, str, true);
        bVar2.f13334b = e4;
        if (e4 != 0) {
            bVar2.f13335c = 1;
        }
        return bVar2;
    }

    public Object get() {
        return new V0(4, Executors.newSingleThreadExecutor());
    }

    public void w(Bundle bundle) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", (Throwable) null);
        }
    }
}
