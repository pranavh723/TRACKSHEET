package androidx.fragment.app;

import D.c;
import W5.b;
import Y4.g;
import Z4.j;
import Z4.l;
import Z4.m;
import Z4.t;
import Z4.u;
import Z4.x;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import android.util.Log;
import g.C2282a;
import g.C2291j;
import g.C2292k;
import h.C2315a;
import h.C2316b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import n5.h;

/* renamed from: androidx.fragment.app.c0  reason: case insensitive filesystem */
public final class C0541c0 extends C2316b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7895a;

    public /* synthetic */ C0541c0(int i6) {
        this.f7895a = i6;
    }

    public final Intent a(M m6, Object obj) {
        Bundle bundleExtra;
        switch (this.f7895a) {
            case 0:
                C2291j jVar = (C2291j) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = jVar.f19514s;
                if (!(intent2 == null || (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) == null)) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        jVar = new C2291j(jVar.f19513r, (Intent) null, jVar.f19515t, jVar.f19516u);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", jVar);
                if (h0.J(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                return d(m6, (C2292k) obj);
            case 2:
                String[] strArr = (String[]) obj;
                h.e("input", strArr);
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                h.d("putExtra(...)", putExtra);
                return putExtra;
            default:
                Intent intent3 = (Intent) obj;
                h.e("input", intent3);
                return intent3;
        }
    }

    public C2315a b(M m6, Object obj) {
        switch (this.f7895a) {
            case 1:
                h.e("input", (C2292k) obj);
                return null;
            case 2:
                String[] strArr = (String[]) obj;
                h.e("input", strArr);
                if (strArr.length == 0) {
                    return new C2315a(u.f7151r);
                }
                for (String a6 : strArr) {
                    if (c.a(m6, a6) != 0) {
                        return null;
                    }
                }
                int Z5 = x.Z(strArr.length);
                if (Z5 < 16) {
                    Z5 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(Z5);
                for (String put : strArr) {
                    linkedHashMap.put(put, Boolean.TRUE);
                }
                return new C2315a(linkedHashMap);
            default:
                return super.b(m6, obj);
        }
    }

    public final Object c(int i6, Intent intent) {
        List list;
        boolean z3;
        switch (this.f7895a) {
            case 0:
                return new C2282a(i6, intent);
            case 1:
                if (i6 != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data = intent.getData();
                if (data != null) {
                    return data;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data2 = intent.getData();
                if (data2 != null) {
                    linkedHashSet.add(data2);
                }
                ClipData clipData = intent.getClipData();
                if (clipData != null || !linkedHashSet.isEmpty()) {
                    if (clipData != null) {
                        int itemCount = clipData.getItemCount();
                        for (int i7 = 0; i7 < itemCount; i7++) {
                            Uri uri = clipData.getItemAt(i7).getUri();
                            if (uri != null) {
                                linkedHashSet.add(uri);
                            }
                        }
                    }
                    list = new ArrayList(linkedHashSet);
                } else {
                    list = t.f7150r;
                }
                return (Uri) l.Z(list);
            case 2:
                u uVar = u.f7151r;
                if (i6 != -1 || intent == null) {
                    return uVar;
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return uVar;
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i8 : intArrayExtra) {
                    if (i8 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList.add(Boolean.valueOf(z3));
                }
                ArrayList G6 = j.G(stringArrayExtra);
                Iterator it = G6.iterator();
                Iterator it2 = arrayList.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(m.T(G6), m.T(arrayList)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList2.add(new g(it.next(), it2.next()));
                }
                return x.c0(arrayList2);
            default:
                return new C2282a(i6, intent);
        }
    }

    public Intent d(Context context, C2292k kVar) {
        boolean z3;
        h.e("context", context);
        h.e("input", kVar);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 33 && (i6 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(b.r(kVar.f19517a));
            kVar.f19519c.getClass();
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
            return intent;
        } else if (b.q(context) != null) {
            ResolveInfo q6 = b.q(context);
            if (q6 != null) {
                ActivityInfo activityInfo = q6.activityInfo;
                Intent intent2 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                intent2.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                intent2.setType(b.r(kVar.f19517a));
                kVar.f19519c.getClass();
                intent2.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
                return intent2;
            }
            throw new IllegalStateException("Required value was null.");
        } else {
            Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent3.setType(b.r(kVar.f19517a));
            if (intent3.getType() == null) {
                intent3.setType("*/*");
                intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent3;
        }
    }
}
