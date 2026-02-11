package com.google.android.gms.internal.ads;

import B2.V;
import J1.a;
import L1.m;
import M1.e1;
import M1.r;
import P1.F;
import P1.H;
import P1.K;
import Q1.j;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C2051g2;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.to  reason: case insensitive filesystem */
public final class C1742to implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16786a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f16787b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f16788c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f16789d;

    public /* synthetic */ C1742to(Object obj, Object obj2, Object obj3, int i6) {
        this.f16786a = i6;
        this.f16787b = obj;
        this.f16788c = obj2;
        this.f16789d = obj3;
    }

    public final void k(Object obj) {
        int i6;
        switch (this.f16786a) {
            case 0:
            case 1:
                return;
            case 2:
                Dq dq = (Dq) this.f16787b;
                ArrayList arrayList = dq.f9377g;
                C1384lh lhVar = (C1384lh) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Bundle bundle = lhVar.f15078b;
                    D8 d8 = dq.f9379i;
                    if (d8 != null && (i6 = d8.f9311z) != 0) {
                        bundle.putBoolean("sccg_tap", d8.f9301A);
                        bundle.putInt("sccg_dir", i6);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void p(Object obj) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        int i6;
        JSONObject jSONObject;
        D8 d8;
        String str;
        JSONArray optJSONArray;
        String str2;
        String str3;
        boolean z3;
        switch (this.f16786a) {
            case 0:
                C1384lh lhVar = (C1384lh) obj;
                if (((Boolean) C1412m8.f15177a.p()).booleanValue()) {
                    Bundle bundle = new Bundle();
                    K k5 = m.f2706B.f2710c;
                    String str4 = null;
                    try {
                        ActivityManager activityManager = (ActivityManager) ((Context) this.f16787b).getSystemService("activity");
                        if (activityManager != null) {
                            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
                            if (!(runningTasks == null || runningTasks.isEmpty() || (runningTaskInfo = runningTasks.get(0)) == null || runningTaskInfo.topActivity == null)) {
                                str4 = runningTaskInfo.topActivity.getClassName();
                            }
                        }
                    } catch (Exception unused) {
                    }
                    bundle.putString("activity", str4);
                    Bundle bundle2 = new Bundle();
                    e1 e1Var = (e1) this.f16788c;
                    bundle2.putInt("width", e1Var.f2972v);
                    bundle2.putInt("height", e1Var.f2969s);
                    bundle.putBundle("size", bundle2);
                    ArrayList arrayList = (ArrayList) this.f16789d;
                    if (!arrayList.isEmpty()) {
                        bundle.putParcelableArray("parents", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
                    }
                    lhVar.f15077a.putBundle("view_hierarchy", bundle);
                    return;
                }
                return;
            case 1:
                Bundle bundle3 = ((C1384lh) obj).f15077a;
                bundle3.putString("consent_string", (String) this.f16787b);
                bundle3.putString("fc_consent", (String) this.f16788c);
                Bundle bundle4 = (Bundle) this.f16789d;
                if (bundle4 != null) {
                    bundle3.putBundle("iab_consent_info", bundle4);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList2 = ((Dq) this.f16787b).f9377g;
                C1384lh lhVar2 = (C1384lh) obj;
                if (arrayList2 != null) {
                    int i7 = 0;
                    if (arrayList2.isEmpty()) {
                        lhVar2.f15077a.putInt("native_version", 0);
                        return;
                    }
                    Bundle bundle5 = lhVar2.f15077a;
                    bundle5.putInt("native_version", 3);
                    bundle5.putStringArrayList("native_templates", arrayList2);
                    bundle5.putStringArrayList("native_custom_templates", ((Dq) this.f16787b).f9378h);
                    D8 d82 = ((Dq) this.f16787b).f9379i;
                    if (d82 != null) {
                        if (d82.f9303r > 3) {
                            bundle5.putBoolean("enable_native_media_orientation", true);
                            int i8 = ((Dq) this.f16787b).f9379i.f9310y;
                            if (i8 == 1) {
                                str3 = "any";
                            } else if (i8 == 2) {
                                str3 = "landscape";
                            } else if (i8 == 3) {
                                str3 = "portrait";
                            } else if (i8 != 4) {
                                str3 = "unknown";
                            } else {
                                str3 = "square";
                            }
                            if (!"unknown".equals(str3)) {
                                bundle5.putString("native_media_orientation", str3);
                            }
                        }
                        int i9 = ((Dq) this.f16787b).f9379i.f9305t;
                        if (i9 == 0) {
                            str2 = "any";
                        } else if (i9 == 1) {
                            str2 = "portrait";
                        } else if (i9 != 2) {
                            str2 = "unknown";
                        } else {
                            str2 = "landscape";
                        }
                        if (!"unknown".equals(str2)) {
                            bundle5.putString("native_image_orientation", str2);
                        }
                        bundle5.putBoolean("native_multiple_images", ((Dq) this.f16787b).f9379i.f9306u);
                        bundle5.putBoolean("use_custom_mute", ((Dq) this.f16787b).f9379i.f9309x);
                        Bundle bundle6 = lhVar2.f15077a;
                        D8 d83 = ((Dq) this.f16787b).f9379i;
                        if (!(d83 == null || d83.f9311z == 0)) {
                            bundle6.putBoolean("sccg_tap", d83.f9301A);
                            bundle6.putInt("sccg_dir", d83.f9311z);
                        }
                    }
                    PackageInfo packageInfo = (PackageInfo) this.f16788c;
                    if (packageInfo != null) {
                        i7 = packageInfo.versionCode;
                    }
                    H h6 = (H) this.f16789d;
                    h6.l();
                    synchronized (h6.f4491a) {
                        i6 = h6.f4507r;
                    }
                    if (i7 > i6) {
                        H h7 = (H) this.f16789d;
                        h7.l();
                        synchronized (h7.f4491a) {
                            try {
                                h7.f4509t = new JSONObject();
                                SharedPreferences.Editor editor = h7.f4497g;
                                if (editor != null) {
                                    editor.remove("native_advanced_settings");
                                    h7.f4497g.apply();
                                }
                                h7.m();
                            } finally {
                                while (true) {
                                    break;
                                }
                            }
                        }
                        H h8 = (H) this.f16789d;
                        h8.l();
                        synchronized (h8.f4491a) {
                            try {
                                if (h8.f4507r != i7) {
                                    h8.f4507r = i7;
                                    SharedPreferences.Editor editor2 = h8.f4497g;
                                    if (editor2 != null) {
                                        editor2.putInt("version_code", i7);
                                        h8.f4497g.apply();
                                    }
                                    h8.m();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    H h9 = (H) this.f16789d;
                    h9.l();
                    synchronized (h9.f4491a) {
                        jSONObject = h9.f4509t;
                    }
                    String str5 = null;
                    if (!(jSONObject == null || (optJSONArray = jSONObject.optJSONArray(((Dq) this.f16787b).f9376f)) == null)) {
                        str5 = optJSONArray.toString();
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        bundle5.putString("native_advanced_settings", str5);
                    }
                    int i10 = ((Dq) this.f16787b).f9380k;
                    if (i10 > 1) {
                        bundle5.putInt("max_num_ads", i10);
                    }
                    W9 w9 = ((Dq) this.f16787b).f9372b;
                    if (w9 != null) {
                        if (TextUtils.isEmpty(w9.f12516t)) {
                            if (w9.f12514r >= 2) {
                                int i11 = w9.f12517u;
                                if (i11 == 2) {
                                    str = "l";
                                } else if (i11 != 3) {
                                    str = "l";
                                } else {
                                    str = "p";
                                }
                            } else {
                                int i12 = w9.f12515s;
                                if (i12 != 1) {
                                    if (i12 != 2) {
                                        j.f("Instream ad video aspect ratio " + i12 + " is wrong.");
                                    } else {
                                        str = "p";
                                    }
                                }
                                str = "l";
                            }
                            bundle5.putString("ia_var", str);
                        } else {
                            bundle5.putString("ad_tag", w9.f12516t);
                        }
                        bundle5.putBoolean("instr", true);
                    }
                    if (((Boolean) r.f3035d.f3038c.a(H7.Bb)).booleanValue() && (d8 = ((Dq) this.f16787b).f9379i) != null) {
                        if (d8.f9308w != null) {
                            Bundle bundle7 = new Bundle();
                            bundle7.putBoolean("startMuted", ((Dq) this.f16787b).f9379i.f9308w.f2922r);
                            bundle7.putBoolean("clickToExpandRequested", ((Dq) this.f16787b).f9379i.f9308w.f2924t);
                            bundle7.putBoolean("customControlsRequested", ((Dq) this.f16787b).f9379i.f9308w.f2923s);
                            bundle5.putBundle("video", bundle7);
                        }
                        bundle5.putBoolean("disable_image_loading", ((Dq) this.f16787b).f9379i.f9304s);
                        bundle5.putInt("preferred_ad_choices_position", ((Dq) this.f16787b).f9379i.f9307v);
                        return;
                    }
                    return;
                }
                return;
            default:
                V v6 = (V) this.f16789d;
                try {
                    JSONObject B6 = C2051g2.B("pii", (JSONObject) obj);
                    a aVar = (a) this.f16787b;
                    if (aVar != null) {
                        String str6 = aVar.f2485a;
                        if (!TextUtils.isEmpty(str6)) {
                            B6.put("rdid", str6);
                            B6.put("is_lat", aVar.f2486b);
                            B6.put("idtype", "adid");
                            String str7 = (String) v6.f866t;
                            long j = v6.f865s;
                            if (str7 == null || j <= 0) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (z3) {
                                B6.put("paidv1_id_android_3p", str7);
                                B6.put("paidv1_creation_time_android_3p", j);
                                return;
                            }
                            return;
                        }
                    }
                    String str8 = (String) this.f16788c;
                    if (str8 != null) {
                        B6.put("pdid", str8);
                        B6.put("pdidtype", "ssaid");
                        return;
                    }
                    return;
                } catch (JSONException e4) {
                    F.n("Failed putting Ad ID.", e4);
                    return;
                }
        }
    }

    private final /* synthetic */ void a(Object obj) {
    }

    private final /* synthetic */ void b(Object obj) {
    }

    private final /* synthetic */ void c(Object obj) {
    }
}
