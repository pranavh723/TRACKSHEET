package com.google.android.gms.internal.ads;

import L1.a;
import L1.m;
import M1.C0127a;
import M1.C0153n;
import M1.e1;
import M1.r;
import Q1.j;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.lc  reason: case insensitive filesystem */
public final /* synthetic */ class C1379lc implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15054a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f15055b;

    public /* synthetic */ C1379lc(int i6, Object obj) {
        this.f15054a = i6;
        this.f15055b = obj;
    }

    public final Object apply(Object obj) {
        boolean z3;
        String str;
        String str2;
        int i6;
        int i7;
        float f6;
        int i8;
        DisplayMetrics displayMetrics;
        boolean z6 = true;
        Object obj2 = this.f15055b;
        switch (this.f15054a) {
            case 0:
                int i9 = 1;
                JSONObject jSONObject = (JSONObject) obj;
                D7 d7 = H7.f9990a;
                r rVar = r.f3035d;
                C1712t1 t1Var = rVar.f3037b;
                C0153n nVar = (C0153n) obj2;
                SharedPreferences n6 = C1712t1.n((Context) nVar.f3023t);
                if (n6 != null) {
                    SharedPreferences.Editor edit = n6.edit();
                    Iterator it = ((ArrayList) rVar.f3036a.f10598s).iterator();
                    while (it.hasNext()) {
                        D7 d72 = (D7) it.next();
                        int i10 = i9;
                        if (d72.f9296a == i10) {
                            Object a6 = d72.a(jSONObject);
                            switch (d72.f9300e) {
                                case 0:
                                    edit.putBoolean(d72.f9297b, ((Boolean) a6).booleanValue());
                                    break;
                                case 1:
                                    edit.putInt(d72.f9297b, ((Integer) a6).intValue());
                                    break;
                                case 2:
                                    edit.putLong(d72.f9297b, ((Long) a6).longValue());
                                    break;
                                case 3:
                                    edit.putFloat(d72.f9297b, ((Float) a6).floatValue());
                                    break;
                                default:
                                    edit.putString(d72.f9297b, (String) a6);
                                    break;
                            }
                        }
                        i9 = i10;
                    }
                    if (jSONObject != null) {
                        edit.putString("flag_configuration", jSONObject.toString());
                    } else {
                        j.f("Flag Json is null.");
                    }
                    C1712t1 t1Var2 = r.f3035d.f3037b;
                    edit.commit();
                    SharedPreferences sharedPreferences = (SharedPreferences) nVar.f3024u;
                    if (sharedPreferences != null) {
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        m.f2706B.j.getClass();
                        edit2.putLong("js_last_update", System.currentTimeMillis()).apply();
                    }
                }
                return null;
            case 1:
                C0767Ke ke = (C0767Ke) obj;
                C1563pk pkVar = (C1563pk) obj2;
                ke.l0("/result", pkVar.f15962h);
                C0865Ye I = ke.I();
                a aVar = new a(pkVar.f15957c, (C0849Wc) null);
                C1299jk jkVar = pkVar.f15955a;
                I.k((C0127a) null, jkVar, jkVar, jkVar, jkVar, false, (C1940y9) null, aVar, (X4) null, (C0849Wc) null, pkVar.f15963i, pkVar.j, pkVar.f15958d, (C1896x9) null, (Ci) null, (C1457n9) null, (C1457n9) null, (C1896x9) null, (C0852Wf) null);
                return ke;
            case 2:
                return ((C1733tf) obj2).U();
            case 3:
                C1831vp vpVar = (C1831vp) obj;
                C1698so soVar = (C1698so) obj2;
                e1 e1Var = ((Dq) soVar.f16563b).f9375e;
                e1[] e1VarArr = e1Var.f2974x;
                if (e1VarArr == null) {
                    str = e1Var.f2968r;
                    z3 = e1Var.f2976z;
                } else {
                    boolean z7 = false;
                    int i11 = 0;
                    boolean z8 = false;
                    boolean z9 = false;
                    String str3 = null;
                    while (i11 < e1VarArr.length) {
                        e1 e1Var2 = e1VarArr[i11];
                        boolean z10 = e1Var2.f2976z;
                        if (!z10 && !z8) {
                            str3 = e1Var2.f2968r;
                            z8 = true;
                        }
                        if (z10) {
                            if (!z9) {
                                z7 = true;
                                z9 = true;
                            } else {
                                z9 = true;
                            }
                        }
                        if (!z8 || !z9) {
                            i11++;
                        } else {
                            z3 = z7;
                            str = str3;
                        }
                    }
                    z3 = z7;
                    str = str3;
                }
                Resources resources = ((Context) soVar.f16564c).getResources();
                if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                    i7 = 0;
                    i6 = 0;
                    str2 = null;
                    f6 = 0.0f;
                } else {
                    float f7 = displayMetrics.density;
                    int i12 = displayMetrics.widthPixels;
                    i6 = displayMetrics.heightPixels;
                    i7 = i12;
                    str2 = ((C1907xd) soVar.f16566e).d().o();
                    f6 = f7;
                }
                StringBuilder sb = new StringBuilder();
                e1[] e1VarArr2 = e1Var.f2974x;
                if (e1VarArr2 != null) {
                    int i13 = 0;
                    boolean z11 = false;
                    while (true) {
                        boolean z12 = z6;
                        if (i13 < e1VarArr2.length) {
                            e1 e1Var3 = e1VarArr2[i13];
                            if (e1Var3.f2976z) {
                                z11 = z12;
                            } else {
                                if (sb.length() != 0) {
                                    sb.append("|");
                                }
                                int i14 = e1Var3.f2972v;
                                if (i14 == -1) {
                                    if (f6 != 0.0f) {
                                        i14 = (int) (((float) e1Var3.f2973w) / f6);
                                    } else {
                                        i14 = -1;
                                    }
                                }
                                sb.append(i14);
                                sb.append("x");
                                int i15 = -2;
                                int i16 = e1Var3.f2969s;
                                if (i16 != -2) {
                                    i15 = i16;
                                } else if (f6 != 0.0f) {
                                    i15 = (int) (((float) e1Var3.f2970t) / f6);
                                }
                                sb.append(i15);
                            }
                            i13++;
                            z6 = z12;
                        } else if (z11) {
                            if (sb.length() != 0) {
                                i8 = 0;
                                sb.insert(0, "|");
                            } else {
                                i8 = 0;
                            }
                            sb.insert(i8, "320x50");
                        }
                    }
                }
                return new C2006zo(e1Var, str, z3, sb.toString(), f6, i7, i6, str2, ((Dq) soVar.f16563b).f9386q);
            case 4:
                ((Ho) obj2).f10205a.h("AppSetIdInfoSignal", (Exception) obj);
                return new Io((String) null, -1, 0);
            case 5:
                ((C1907xd) ((C1962yo) obj2).f17890b).h("AppSetIdInfoGmscoreSignal", (Exception) obj);
                return new Io((String) null, -1, 3);
            case 6:
                ((Hp) obj2).f10210a.h("TrustlessTokenSignal", (Exception) obj);
                return new C1918xo((String) null, 5);
            default:
                Uq uq = (Uq) obj2;
                uq.f12303c = (C0776Lg) obj;
                return uq;
        }
    }
}
