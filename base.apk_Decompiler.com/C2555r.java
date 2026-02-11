package o4;

import T.C0403b;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import m2.b;
import m5.l;
import n5.h;
import n5.i;

/* renamed from: o4.r  reason: case insensitive filesystem */
public final class C2555r extends i implements l {

    /* renamed from: t  reason: collision with root package name */
    public static final C2555r f21080t = new C2555r(1, 0);

    /* renamed from: u  reason: collision with root package name */
    public static final C2555r f21081u = new C2555r(1, 1);

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f21082s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2555r(int i6, int i7) {
        super(i6);
        this.f21082s = i7;
    }

    public final Object d(Object obj) {
        String str;
        String str2;
        switch (this.f21082s) {
            case 0:
                C0403b bVar = (C0403b) obj;
                h.e("ex", bVar);
                StringBuilder sb = new StringBuilder("CorruptionException in settings DataStore in ");
                int i6 = Build.VERSION.SDK_INT;
                if (i6 > 33) {
                    str = Process.myProcessName();
                    h.d("myProcessName()", str);
                } else if ((i6 < 28 || (str = Application.getProcessName()) == null) && (str = b.f()) == null) {
                    str = "";
                }
                sb.append(str);
                sb.append('.');
                Log.w(FirebaseSessionsRegistrar.TAG, sb.toString(), bVar);
                return new W.b(true);
            default:
                C0403b bVar2 = (C0403b) obj;
                h.e("ex", bVar2);
                StringBuilder sb2 = new StringBuilder("CorruptionException in sessions DataStore in ");
                int i7 = Build.VERSION.SDK_INT;
                if (i7 > 33) {
                    str2 = Process.myProcessName();
                    h.d("myProcessName()", str2);
                } else if ((i7 < 28 || (str2 = Application.getProcessName()) == null) && (str2 = b.f()) == null) {
                    str2 = "";
                }
                sb2.append(str2);
                sb2.append('.');
                Log.w(FirebaseSessionsRegistrar.TAG, sb2.toString(), bVar2);
                return new W.b(true);
        }
    }
}
