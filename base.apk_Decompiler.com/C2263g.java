package f0;

import Y4.g;
import Z4.x;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StrictMode;
import d0.C2228a;
import d0.C2229b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import n5.h;

/* renamed from: f0.g  reason: case insensitive filesystem */
public abstract class C2263g {

    /* renamed from: a  reason: collision with root package name */
    public static final C2228a f19388a = new C2228a("android.widget.extra.CHECKED");

    public static C2229b a(Bundle bundle) {
        LinkedHashMap linkedHashMap;
        Bundle bundle2 = bundle.getBundle("ActionCallbackBroadcastReceiver:parameters");
        if (bundle2 != null) {
            g[] gVarArr = (g[]) new ArrayList(0).toArray(new g[0]);
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length);
            h.e("pairs", gVarArr2);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(x.Z(gVarArr2.length));
            x.b0(linkedHashMap2, gVarArr2);
            C2229b bVar = new C2229b(linkedHashMap2);
            Iterator<T> it = bundle2.keySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                linkedHashMap = bVar.f19151a;
                if (!hasNext) {
                    break;
                }
                String str = (String) it.next();
                C2228a aVar = new C2228a(str);
                Object obj = bundle2.get(str);
                linkedHashMap.get(aVar);
                if (obj == null) {
                    linkedHashMap.remove(aVar);
                } else {
                    linkedHashMap.put(aVar, obj);
                }
            }
            if (bundle.containsKey("android.widget.extra.CHECKED")) {
                C2228a aVar2 = f19388a;
                Boolean valueOf = Boolean.valueOf(bundle.getBoolean("android.widget.extra.CHECKED"));
                linkedHashMap.get(aVar2);
                linkedHashMap.put(aVar2, valueOf);
            }
            return bVar;
        }
        throw new IllegalArgumentException("The intent must contain a parameters bundle using extra: ActionCallbackBroadcastReceiver:parameters");
    }

    public static final void b(Activity activity, Intent intent) {
        StrictMode.VmPolicy vmPolicy;
        Parcelable parcelableExtra = intent.getParcelableExtra("ACTION_INTENT");
        if (parcelableExtra != null) {
            Intent intent2 = (Intent) parcelableExtra;
            if (intent.hasExtra("android.widget.extra.CHECKED")) {
                intent2.putExtra("android.widget.extra.CHECKED", intent.getBooleanExtra("android.widget.extra.CHECKED", false));
            }
            String stringExtra = intent.getStringExtra("ACTION_TYPE");
            if (stringExtra != null) {
                Bundle bundleExtra = intent.getBundleExtra("ACTIVITY_OPTIONS");
                StrictMode.VmPolicy vmPolicy2 = StrictMode.getVmPolicy();
                if (Build.VERSION.SDK_INT >= 31) {
                    vmPolicy = C2262f.a(new StrictMode.VmPolicy.Builder(vmPolicy2)).build();
                } else {
                    vmPolicy = new StrictMode.VmPolicy.Builder().build();
                }
                StrictMode.setVmPolicy(vmPolicy);
                int ordinal = C2260d.valueOf(stringExtra).ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal == 2) {
                            activity.startService(intent2);
                        } else if (ordinal != 3) {
                            if (ordinal != 4) {
                                throw new RuntimeException();
                            }
                        } else if (Build.VERSION.SDK_INT >= 26) {
                            C2261e.a(activity, intent2);
                        } else {
                            activity.startService(intent2);
                        }
                    }
                    activity.sendBroadcast(intent2);
                } else {
                    activity.startActivity(intent2, bundleExtra);
                }
                StrictMode.setVmPolicy(vmPolicy2);
                activity.finish();
                return;
            }
            throw new IllegalArgumentException("List adapter activity trampoline invoked without trampoline type");
        }
        throw new IllegalArgumentException("List adapter activity trampoline invoked without specifying target intent.");
    }
}
