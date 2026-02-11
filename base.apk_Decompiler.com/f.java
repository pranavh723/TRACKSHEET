package P0;

import A.d;
import Z4.j;
import Z4.t;
import android.support.v4.media.session.b;
import android.util.Log;
import com.google.android.gms.internal.measurement.E1;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import m5.l;
import n.C2477s;
import n5.h;
import v.C2717e;

public final class f extends E1 {

    /* renamed from: b  reason: collision with root package name */
    public final Object f4458b;

    /* renamed from: c  reason: collision with root package name */
    public final String f4459c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4460d;

    /* renamed from: e  reason: collision with root package name */
    public final i f4461e;

    /* JADX WARNING: type inference failed for: r6v3, types: [java.lang.Throwable, java.lang.Exception, P0.i] */
    public f(Object obj, String str, a aVar, int i6) {
        Collection collection;
        h.e("value", obj);
        C2477s.o(i6, "verificationMode");
        this.f4458b = obj;
        this.f4459c = str;
        this.f4460d = i6;
        String g6 = E1.g(str, obj);
        h.e(Constants.MESSAGE, g6);
        ? exc = new Exception(g6);
        StackTraceElement[] stackTrace = exc.getStackTrace();
        h.d("stackTrace", stackTrace);
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length >= 0) {
            if (length == 0) {
                collection = t.f7150r;
            } else {
                int length2 = stackTrace.length;
                if (length >= length2) {
                    collection = j.J(stackTrace);
                } else if (length == 1) {
                    collection = b.y(stackTrace[length2 - 1]);
                } else {
                    ArrayList arrayList = new ArrayList(length);
                    for (int i7 = length2 - length; i7 < length2; i7++) {
                        arrayList.add(stackTrace[i7]);
                    }
                    collection = arrayList;
                }
            }
            exc.setStackTrace((StackTraceElement[]) collection.toArray(new StackTraceElement[0]));
            this.f4461e = exc;
            return;
        }
        throw new IllegalArgumentException(d.h(length, "Requested element count ", " is less than zero.").toString());
    }

    public final Object f() {
        int d6 = C2717e.d(this.f4460d);
        if (d6 == 0) {
            throw this.f4461e;
        } else if (d6 == 1) {
            String g6 = E1.g(this.f4459c, this.f4458b);
            h.e(Constants.MESSAGE, g6);
            Log.d("f", g6);
            return null;
        } else if (d6 == 2) {
            return null;
        } else {
            throw new RuntimeException();
        }
    }

    public final E1 F(String str, l lVar) {
        return this;
    }
}
