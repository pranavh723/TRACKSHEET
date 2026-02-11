package r3;

import Z4.l;
import Z4.m;
import Z4.t;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n5.h;
import x3.C2871a0;
import x3.D0;

/* renamed from: r3.c  reason: case insensitive filesystem */
public final class C2624c {

    /* renamed from: a  reason: collision with root package name */
    public static final C2624c f21269a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C2624c f21270b = new Object();

    /* JADX WARNING: type inference failed for: r1v2, types: [x3.Z, java.lang.Object] */
    public static C2871a0 a(C2624c cVar, String str, int i6, int i7, int i8) {
        if ((i8 & 4) != 0) {
            i7 = 0;
        }
        cVar.getClass();
        h.e("processName", str);
        ? obj = new Object();
        obj.f22771a = str;
        obj.f22772b = i6;
        obj.f22773c = i7;
        obj.f22774d = false;
        obj.f22775e = (byte) (((byte) (((byte) (obj.f22775e | 1)) | 2)) | 4);
        return obj.a();
    }

    /* JADX WARNING: type inference failed for: r3v4, types: [x3.Z, java.lang.Object] */
    public static ArrayList d(Context context) {
        ActivityManager activityManager;
        h.e("context", context);
        int i6 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> list = null;
        if (systemService instanceof ActivityManager) {
            activityManager = (ActivityManager) systemService;
        } else {
            activityManager = null;
        }
        if (activityManager != null) {
            list = activityManager.getRunningAppProcesses();
        }
        if (list == null) {
            list = t.f7150r;
        }
        ArrayList Y5 = l.Y(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = Y5.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((ActivityManager.RunningAppProcessInfo) next).uid == i6) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(m.T(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) it2.next();
            ? obj = new Object();
            String str2 = runningAppProcessInfo.processName;
            if (str2 != null) {
                obj.f22771a = str2;
                obj.f22772b = runningAppProcessInfo.pid;
                obj.f22773c = runningAppProcessInfo.importance;
                obj.f22775e = (byte) (((byte) (obj.f22775e | 1)) | 2);
                obj.f22774d = h.a(str2, str);
                obj.f22775e = (byte) (obj.f22775e | 4);
                arrayList2.add(obj.a());
            } else {
                throw new NullPointerException("Null processName");
            }
        }
        return arrayList2;
    }

    public boolean b(int i6) {
        if (4 <= i6 || Log.isLoggable("FirebaseCrashlytics", i6)) {
            return true;
        }
        return false;
    }

    public void c(String str) {
        if (b(3)) {
            Log.d("FirebaseCrashlytics", str, (Throwable) null);
        }
    }

    public D0 e(Context context) {
        Object obj;
        String str;
        h.e("context", context);
        int myPid = Process.myPid();
        Iterator it = d(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C2871a0) ((D0) obj)).f22781b == myPid) {
                break;
            }
        }
        D0 d02 = (D0) obj;
        if (d02 != null) {
            return d02;
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 > 33) {
            str = Process.myProcessName();
            h.d("{\n      Process.myProcessName()\n    }", str);
        } else if (i6 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        return a(this, str, myPid, 0, 12);
    }

    public void f(String str) {
        if (b(2)) {
            Log.v("FirebaseCrashlytics", str, (Throwable) null);
        }
    }

    public void g(String str, Exception exc) {
        if (b(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }
}
