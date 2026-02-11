package P1;

import L1.m;
import M1.r;
import Q1.j;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.D7;
import com.google.android.gms.internal.ads.H7;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: P1.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0333b implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4534r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0341j f4535s;

    public /* synthetic */ C0333b(C0341j jVar, int i6) {
        this.f4534r = i6;
        this.f4535s = jVar;
    }

    public final void run() {
        boolean z3;
        String str;
        switch (this.f4534r) {
            case 0:
                C0341j jVar = this.f4535s;
                jVar.c(jVar.f4555a);
                return;
            case 1:
                C0341j jVar2 = this.f4535s;
                jVar2.f4561g = 4;
                jVar2.b();
                return;
            case 2:
                C0341j jVar3 = this.f4535s;
                m mVar = m.f2706B;
                C0344m mVar2 = mVar.f2720n;
                Context context = jVar3.f4555a;
                String str2 = jVar3.f4558d;
                String str3 = jVar3.f4559e;
                mVar2.getClass();
                D7 d7 = H7.f9873H4;
                r rVar = r.f3035d;
                String q6 = C0344m.q(context, mVar2.r(context, (String) rVar.f3038c.a(d7), str2, str3).toString(), str3);
                if (TextUtils.isEmpty(q6)) {
                    j.d("Not linked for in app preview.");
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(q6.trim());
                        String optString = jSONObject.optString("gct");
                        mVar2.f4577f = jSONObject.optString("status");
                        if (((Boolean) rVar.f3038c.a(H7.V8)).booleanValue()) {
                            if ("0".equals((String) mVar2.f4577f) || "2".equals((String) mVar2.f4577f)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            mVar2.k(z3);
                            H d6 = mVar.f2714g.d();
                            if (!z3) {
                                str = "";
                            } else {
                                str = str2;
                            }
                            d6.q(str);
                        }
                        synchronized (mVar2.f4574c) {
                            mVar2.f4576e = optString;
                        }
                        if ("2".equals((String) mVar2.f4577f)) {
                            j.d("Creative is not pushed for this device.");
                            C0344m.l(context, "There was no creative pushed from DFP to the device.", false, false);
                            return;
                        } else if ("1".equals((String) mVar2.f4577f)) {
                            j.d("The app is not linked for creative preview.");
                            mVar2.i(context, str2, str3);
                            return;
                        } else if ("0".equals((String) mVar2.f4577f)) {
                            j.d("Device is linked for in app preview.");
                            C0344m.l(context, "The device is successfully linked for creative preview.", false, true);
                            return;
                        } else {
                            return;
                        }
                    } catch (JSONException e4) {
                        j.j("Fail to get in app preview response json.", e4);
                    }
                }
                C0344m.l(context, "In-app preview failed to load because of a system error. Please try again later.", true, true);
                return;
            case 3:
                m.f2706B.f2720n.h(this.f4535s.f4555a);
                return;
            case 4:
                C0341j jVar4 = this.f4535s;
                jVar4.c(jVar4.f4555a);
                return;
            case 5:
                m.f2706B.f2720n.h(this.f4535s.f4555a);
                return;
            default:
                C0341j jVar5 = this.f4535s;
                C0344m mVar3 = m.f2706B.f2720n;
                String str4 = jVar5.f4558d;
                String str5 = jVar5.f4559e;
                String str6 = jVar5.f4560f;
                boolean o6 = mVar3.o();
                Context context2 = jVar5.f4555a;
                boolean m6 = mVar3.m(context2, str4, str5);
                synchronized (mVar3.f4574c) {
                    mVar3.f4572a = m6;
                }
                if (mVar3.o()) {
                    if (!o6 && !TextUtils.isEmpty(str6)) {
                        mVar3.j(context2, str5, str6, str4);
                    }
                    j.d("Device is linked for debug signals.");
                    C0344m.l(context2, "The device is successfully linked for troubleshooting.", false, true);
                    return;
                }
                mVar3.i(context2, str4, str5);
                return;
        }
    }
}
