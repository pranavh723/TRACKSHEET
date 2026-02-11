package com.google.android.gms.internal.ads;

import M1.C0153n;
import M1.C0159q;
import M1.r;
import P1.D;
import P1.F;
import Q1.e;
import Q1.j;
import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import i2.y;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import n.C2477s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ge  reason: case insensitive filesystem */
public final class C1163ge implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public boolean f14282r;

    public static int a(Context context, Map map, String str, int i6) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            try {
                e eVar = C0159q.f3029f.f3030a;
                i6 = e.o(context, Integer.parseInt(str2));
            } catch (NumberFormatException unused) {
                j.i("Could not parse " + str + " in a video GMSG: " + str2);
            }
        }
        if (F.o()) {
            F.m("Parse pixels for " + str + ", got string " + str2 + ", int " + i6 + ".");
        }
        return i6;
    }

    public static void c(C0808Qd qd, Map map) {
        String str = (String) map.get("minBufferMs");
        String str2 = (String) map.get("maxBufferMs");
        String str3 = (String) map.get("bufferForPlaybackMs");
        String str4 = (String) map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = (String) map.get("socketReceiveBufferSize");
        C0787Nd nd = qd.f11514x;
        if (str != null) {
            try {
                int parseInt = Integer.parseInt(str);
                if (nd != null) {
                    nd.e(parseInt);
                }
            } catch (NumberFormatException unused) {
                j.i("Could not parse buffer parameters in loadControl video GMSG: (" + str + ", " + str2 + ")");
                return;
            }
        }
        if (str2 != null) {
            int parseInt2 = Integer.parseInt(str2);
            if (nd != null) {
                nd.D(parseInt2);
            }
        }
        if (str3 != null) {
            int parseInt3 = Integer.parseInt(str3);
            if (nd != null) {
                nd.B(parseInt3);
            }
        }
        if (str4 != null) {
            int parseInt4 = Integer.parseInt(str4);
            if (nd != null) {
                nd.C(parseInt4);
            }
        }
        if (str5 != null) {
            int parseInt5 = Integer.parseInt(str5);
            if (nd != null) {
                nd.g(parseInt5);
            }
        }
    }

    public final void b(Object obj, Map map) {
        Integer num;
        Integer num2;
        int i6;
        int i7;
        int i8;
        boolean z3;
        int i9;
        C0808Qd qd;
        C0787Nd nd;
        Map map2 = map;
        C0767Ke ke = (C0767Ke) obj;
        String str = (String) map2.get("action");
        if (str == null) {
            j.i("Action missing from video GMSG.");
            return;
        }
        if (map2.containsKey("playerId")) {
            num = Integer.valueOf(Integer.parseInt((String) map2.get("playerId")));
        } else {
            num = null;
        }
        if (ke.n() == null || (qd = (C0808Qd) ke.n().f3026w) == null || (nd = qd.f11514x) == null) {
            num2 = null;
        } else {
            num2 = nd.A();
        }
        if (num == null || num2 == null || num.equals(num2) || str.equals("load")) {
            Integer num3 = null;
            if (j.l(3)) {
                JSONObject jSONObject = new JSONObject(map2);
                jSONObject.remove("google.afma.Notify_dt");
                j.d("Video GMSG: " + str + " " + jSONObject.toString());
            }
            if (str.equals("background")) {
                String str2 = (String) map2.get("color");
                if (TextUtils.isEmpty(str2)) {
                    j.i("Color parameter missing from background video GMSG.");
                    return;
                }
                try {
                    ke.setBackgroundColor(Color.parseColor(str2));
                } catch (IllegalArgumentException unused) {
                    j.i("Invalid color parameter in background video GMSG.");
                }
            } else if (str.equals("playerBackground")) {
                String str3 = (String) map2.get("color");
                if (TextUtils.isEmpty(str3)) {
                    j.i("Color parameter missing from playerBackground video GMSG.");
                    return;
                }
                try {
                    ke.w(Color.parseColor(str3));
                } catch (IllegalArgumentException unused2) {
                    j.i("Invalid color parameter in playerBackground video GMSG.");
                }
            } else {
                if (str.equals("decoderProps")) {
                    String str4 = (String) map2.get("mimeTypes");
                    if (str4 == null) {
                        j.i("No MIME types specified for decoder properties inspection.");
                        HashMap hashMap = new HashMap();
                        hashMap.put("event", "decoderProps");
                        hashMap.put("error", "missingMimeTypes");
                        ke.a("onVideoEvent", hashMap);
                        return;
                    }
                    HashMap hashMap2 = new HashMap();
                    for (String str5 : str4.split(",")) {
                        hashMap2.put(str5, D.a(str5.trim()));
                    }
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("event", "decoderProps");
                    hashMap3.put("mimeTypes", hashMap2);
                    ke.a("onVideoEvent", hashMap3);
                    return;
                }
                C0153n n6 = ke.n();
                if (n6 == null) {
                    j.i("Could not get underlay container for a video GMSG.");
                    return;
                }
                boolean equals = str.equals("new");
                boolean equals2 = str.equals("position");
                if (equals || equals2) {
                    C0767Ke ke2 = ke;
                    Context context = ke2.getContext();
                    int a6 = a(context, map2, "x", 0);
                    int a7 = a(context, map2, "y", 0);
                    int a8 = a(context, map2, "w", -1);
                    D7 d7 = H7.f9945S3;
                    r rVar = r.f3035d;
                    if (!((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                        if (F.o()) {
                            StringBuilder k5 = C2477s.k("Calculate width with original width ", a8, ", videoHost.getVideoBoundingWidth() ", ke2.g(), ", x ");
                            k5.append(a6);
                            k5.append(".");
                            F.m(k5.toString());
                        }
                        i6 = Math.min(a8, ke2.g() - a6);
                    } else if (a8 == -1) {
                        i6 = ke2.g();
                    } else {
                        i6 = Math.min(a8, ke2.g());
                    }
                    int a9 = a(context, map2, "h", -1);
                    if (!((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                        if (F.o()) {
                            StringBuilder k6 = C2477s.k("Calculate height with original height ", a9, ", videoHost.getVideoBoundingHeight() ", ke2.f(), ", y ");
                            k6.append(a7);
                            k6.append(".");
                            F.m(k6.toString());
                        }
                        i7 = Math.min(a9, ke2.f() - a7);
                    } else if (a9 == -1) {
                        i7 = ke2.f();
                    } else {
                        i7 = Math.min(a9, ke2.f());
                    }
                    try {
                        i8 = Integer.parseInt((String) map2.get("player"));
                    } catch (NumberFormatException unused3) {
                        i8 = 0;
                    }
                    boolean parseBoolean = Boolean.parseBoolean((String) map2.get("spherical"));
                    if (!equals || ((C0808Qd) n6.f3026w) != null) {
                        y.d("The underlay may only be modified from the UI thread.");
                        C0808Qd qd2 = (C0808Qd) n6.f3026w;
                        if (qd2 != null) {
                            qd2.a(a6, a7, i6, i7);
                            return;
                        }
                        return;
                    }
                    C0843Vd vd = new C0843Vd((String) map2.get("flags"));
                    if (((C0808Qd) n6.f3026w) == null) {
                        C0816Re re = (C0816Re) n6.f3023t;
                        C0837Ue ue = re.f11636r;
                        C7.p((N7) ue.f12236f0.f12734t, ue.f12234d0, "vpr2");
                        C0808Qd qd3 = new C0808Qd((Context) n6.f3022s, re, i8, parseBoolean, (N7) re.f11636r.f12236f0.f12734t, vd, (Yk) n6.f3025v);
                        n6.f3026w = qd3;
                        ((C0816Re) n6.f3024u).addView(qd3, 0, new ViewGroup.LayoutParams(-1, -1));
                        ((C0808Qd) n6.f3026w).a(a6, a7, i6, i7);
                        re.f11636r.E.f12893C = false;
                    }
                    C0808Qd qd4 = (C0808Qd) n6.f3026w;
                    if (qd4 != null) {
                        c(qd4, map2);
                        return;
                    }
                    return;
                }
                C0767Ke ke3 = ke;
                C0851We o6 = ke3.o();
                if (o6 != null) {
                    if (str.equals("timeupdate")) {
                        String str6 = (String) map2.get("currentTime");
                        if (str6 == null) {
                            j.i("currentTime parameter missing from timeupdate video GMSG.");
                            return;
                        }
                        try {
                            float parseFloat = Float.parseFloat(str6);
                            synchronized (o6.f12594s) {
                                o6.f12589A = parseFloat;
                            }
                            return;
                        } catch (NumberFormatException unused4) {
                            j.i("Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str6));
                            return;
                        }
                    } else if (str.equals("skip")) {
                        synchronized (o6.f12594s) {
                            z3 = o6.f12600y;
                            i9 = o6.f12597v;
                            o6.f12597v = 3;
                        }
                        C0724Ed.f9486f.execute(new C0844Ve(o6, i9, 3, z3, z3));
                        return;
                    }
                }
                C0808Qd qd5 = (C0808Qd) n6.f3026w;
                if (qd5 == null) {
                    HashMap hashMap4 = new HashMap();
                    hashMap4.put("event", "no_video_view");
                    ke3.a("onVideoEvent", hashMap4);
                } else if (str.equals("click")) {
                    Context context2 = ke3.getContext();
                    int a10 = a(context2, map2, "x", 0);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, (float) a10, (float) a(context2, map2, "y", 0), 0);
                    C0787Nd nd2 = qd5.f11514x;
                    if (nd2 != null) {
                        nd2.dispatchTouchEvent(obtain);
                    }
                    obtain.recycle();
                } else if (str.equals("currentTime")) {
                    String str7 = (String) map2.get("time");
                    if (str7 == null) {
                        j.i("Time parameter missing from currentTime video GMSG.");
                        return;
                    }
                    try {
                        int parseFloat2 = (int) (Float.parseFloat(str7) * 1000.0f);
                        C0787Nd nd3 = qd5.f11514x;
                        if (nd3 != null) {
                            nd3.u(parseFloat2);
                        }
                    } catch (NumberFormatException unused5) {
                        j.i("Could not parse time parameter from currentTime video GMSG: ".concat(str7));
                    }
                } else if (str.equals("hide")) {
                    qd5.setVisibility(4);
                } else if (str.equals("remove")) {
                    qd5.setVisibility(8);
                } else if (str.equals("load")) {
                    C0787Nd nd4 = qd5.f11514x;
                    if (nd4 != null) {
                        if (!TextUtils.isEmpty(qd5.E)) {
                            nd4.h(qd5.E, qd5.f11505F, num);
                        } else {
                            qd5.c("no_src", new String[0]);
                        }
                    }
                } else if (str.equals("loadControl")) {
                    c(qd5, map2);
                } else if (str.equals("muted")) {
                    if (Boolean.parseBoolean((String) map2.get("muted"))) {
                        C0787Nd nd5 = qd5.f11514x;
                        if (nd5 != null) {
                            C0864Yd yd = nd5.f11122s;
                            yd.f12888e = true;
                            yd.a();
                            nd5.n();
                            return;
                        }
                        return;
                    }
                    C0787Nd nd6 = qd5.f11514x;
                    if (nd6 != null) {
                        C0864Yd yd2 = nd6.f11122s;
                        yd2.f12888e = false;
                        yd2.a();
                        nd6.n();
                    }
                } else if (str.equals("pause")) {
                    C0787Nd nd7 = qd5.f11514x;
                    if (nd7 != null) {
                        nd7.s();
                    }
                } else if (str.equals("play")) {
                    C0787Nd nd8 = qd5.f11514x;
                    if (nd8 != null) {
                        nd8.t();
                    }
                } else if (str.equals("show")) {
                    qd5.setVisibility(0);
                } else if (str.equals("src")) {
                    String str8 = (String) map2.get("src");
                    if (map2.containsKey("periodicReportIntervalMs")) {
                        try {
                            num3 = Integer.valueOf(Integer.parseInt((String) map2.get("periodicReportIntervalMs")));
                        } catch (NumberFormatException unused6) {
                            j.i("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ".concat(String.valueOf((String) map2.get("periodicReportIntervalMs"))));
                        }
                    }
                    String[] strArr = {str8};
                    String str9 = (String) map2.get("demuxed");
                    if (str9 != null) {
                        try {
                            JSONArray jSONArray = new JSONArray(str9);
                            String[] strArr2 = new String[jSONArray.length()];
                            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                                strArr2[i10] = jSONArray.getString(i10);
                            }
                            strArr = strArr2;
                        } catch (JSONException unused7) {
                            j.i("Malformed demuxed URL list for playback: ".concat(str9));
                            strArr = new String[]{str8};
                        }
                    }
                    if (num3 != null) {
                        ke3.H0(num3.intValue());
                    }
                    qd5.E = str8;
                    qd5.f11505F = strArr;
                } else if (str.equals("touchMove")) {
                    Context context3 = ke3.getContext();
                    int a11 = a(context3, map2, "dx", 0);
                    int a12 = a(context3, map2, "dy", 0);
                    float f6 = (float) a11;
                    float f7 = (float) a12;
                    C0787Nd nd9 = qd5.f11514x;
                    if (nd9 != null) {
                        nd9.y(f6, f7);
                    }
                    if (!this.f14282r) {
                        ke3.P0();
                        this.f14282r = true;
                    }
                } else if (str.equals("volume")) {
                    String str10 = (String) map2.get("volume");
                    if (str10 == null) {
                        j.i("Level parameter missing from volume video GMSG.");
                        return;
                    }
                    try {
                        float parseFloat3 = Float.parseFloat(str10);
                        C0787Nd nd10 = qd5.f11514x;
                        if (nd10 != null) {
                            C0864Yd yd3 = nd10.f11122s;
                            yd3.f12889f = parseFloat3;
                            yd3.a();
                            nd10.n();
                        }
                    } catch (NumberFormatException unused8) {
                        j.i("Could not parse volume parameter from volume video GMSG: ".concat(str10));
                    }
                } else if (str.equals("watermark")) {
                    qd5.k();
                } else {
                    j.i("Unknown video action: ".concat(str));
                }
            }
        } else {
            Locale locale = Locale.US;
            j.h("Event intended for player " + num + ", but sent to player " + num2 + " - event ignored");
        }
    }
}
