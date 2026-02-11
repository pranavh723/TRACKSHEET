package o4;

import Z4.l;
import Z4.m;
import Z4.t;
import android.app.ActivityManager;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n5.h;

/* renamed from: o4.v  reason: case insensitive filesystem */
public abstract class C2559v {

    /* renamed from: a  reason: collision with root package name */
    public static final C2560w f21087a = new C2560w(0);

    /* renamed from: b  reason: collision with root package name */
    public static final C2560w f21088b = new C2560w(1);

    public static ArrayList a(Context context) {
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
            String str2 = runningAppProcessInfo.processName;
            h.d("runningAppProcessInfo.processName", str2);
            arrayList2.add(new C2510D(runningAppProcessInfo.pid, runningAppProcessInfo.importance, str2, h.a(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }
}
