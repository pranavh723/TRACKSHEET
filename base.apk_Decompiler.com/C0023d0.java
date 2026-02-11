package B2;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.C0564w;
import com.google.android.gms.internal.measurement.A0;
import com.google.android.gms.internal.measurement.C2023b;
import com.google.android.gms.internal.measurement.C2025b1;
import com.google.android.gms.internal.measurement.C2030c1;
import com.google.android.gms.internal.measurement.C2031c2;
import com.google.android.gms.internal.measurement.C2040e1;
import com.google.android.gms.internal.measurement.C2045f1;
import com.google.android.gms.internal.measurement.C2050g1;
import com.google.android.gms.internal.measurement.C2051g2;
import com.google.android.gms.internal.measurement.C2060i1;
import com.google.android.gms.internal.measurement.C2061i2;
import com.google.android.gms.internal.measurement.C2065j1;
import com.google.android.gms.internal.measurement.C2080m1;
import com.google.android.gms.internal.measurement.C2085n1;
import com.google.android.gms.internal.measurement.C2090o1;
import com.google.android.gms.internal.measurement.C2091o2;
import com.google.android.gms.internal.measurement.C2096p2;
import com.google.android.gms.internal.measurement.C2104r1;
import com.google.android.gms.internal.measurement.C2114t1;
import com.google.android.gms.internal.measurement.C2118u0;
import com.google.android.gms.internal.measurement.C2124v1;
import com.google.android.gms.internal.measurement.C2125v2;
import com.google.android.gms.internal.measurement.C2129w1;
import com.google.android.gms.internal.measurement.C2133x0;
import com.google.android.gms.internal.measurement.C2134x1;
import com.google.android.gms.internal.measurement.C2143z0;
import com.google.android.gms.internal.measurement.H2;
import com.google.android.gms.internal.measurement.O3;
import com.google.android.gms.internal.measurement.T0;
import com.google.android.gms.internal.measurement.W0;
import com.google.android.gms.internal.measurement.X3;
import com.google.android.gms.internal.measurement.Y0;
import com.google.android.gms.internal.measurement.Y3;
import i2.y;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import v.C2717e;

/* renamed from: B2.d0  reason: case insensitive filesystem */
public final class C0023d0 extends U1 {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f1016v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0023d0(Z1 z12, int i6) {
        super(z12);
        this.f1016v = i6;
    }

    public static final Serializable A(C2050g1 g1Var, String str) {
        C2065j1 z3 = z(g1Var, str);
        if (z3 == null) {
            return null;
        }
        return G(z3);
    }

    public static final void D(int i6, StringBuilder sb) {
        for (int i7 = 0; i7 < i6; i7++) {
            sb.append("  ");
        }
    }

    public static final void E(Uri.Builder builder, String str, String str2, Set set) {
        if (!set.contains(str) && !TextUtils.isEmpty(str2)) {
            builder.appendQueryParameter(str, str2);
        }
    }

    public static final String F(boolean z3, boolean z6, boolean z7) {
        StringBuilder sb = new StringBuilder();
        if (z3) {
            sb.append("Dynamic ");
        }
        if (z6) {
            sb.append("Sequence ");
        }
        if (z7) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX WARNING: type inference failed for: r2v4, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable G(C2065j1 j1Var) {
        if (j1Var.r()) {
            return j1Var.s();
        }
        if (j1Var.t()) {
            return Long.valueOf(j1Var.u());
        }
        if (j1Var.x()) {
            return Double.valueOf(j1Var.y());
        }
        if (j1Var.A() > 0) {
            return g0((C2096p2) j1Var.z());
        }
        return null;
    }

    public static final void H(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String split : strArr) {
            String[] split2 = split.split(",");
            String str = split2[0];
            String str2 = split2[split2.length - 1];
            String string = bundle.getString(str);
            if (string != null) {
                E(builder, str2, string, set);
            }
        }
    }

    public static final void I(StringBuilder sb, String str, C2104r1 r1Var) {
        Integer num;
        Integer num2;
        Long l5;
        if (r1Var != null) {
            D(3, sb);
            sb.append(str);
            sb.append(" {\n");
            if (r1Var.s() != 0) {
                D(4, sb);
                sb.append("results: ");
                int i6 = 0;
                for (Long l6 : r1Var.r()) {
                    int i7 = i6 + 1;
                    if (i6 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l6);
                    i6 = i7;
                }
                sb.append(10);
            }
            if (r1Var.q() != 0) {
                D(4, sb);
                sb.append("status: ");
                int i8 = 0;
                for (Long l7 : r1Var.p()) {
                    int i9 = i8 + 1;
                    if (i8 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l7);
                    i8 = i9;
                }
                sb.append(10);
            }
            if (r1Var.u() != 0) {
                D(4, sb);
                sb.append("dynamic_filter_timestamps: {");
                int i10 = 0;
                for (C2040e1 e1Var : r1Var.t()) {
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    if (e1Var.p()) {
                        num2 = Integer.valueOf(e1Var.q());
                    } else {
                        num2 = null;
                    }
                    sb.append(num2);
                    sb.append(":");
                    if (e1Var.r()) {
                        l5 = Long.valueOf(e1Var.s());
                    } else {
                        l5 = null;
                    }
                    sb.append(l5);
                    i10 = i11;
                }
                sb.append("}\n");
            }
            if (r1Var.w() != 0) {
                D(4, sb);
                sb.append("sequence_filter_timestamps: {");
                int i12 = 0;
                for (C2114t1 t1Var : r1Var.v()) {
                    int i13 = i12 + 1;
                    if (i12 != 0) {
                        sb.append(", ");
                    }
                    if (t1Var.p()) {
                        num = Integer.valueOf(t1Var.q());
                    } else {
                        num = null;
                    }
                    sb.append(num);
                    sb.append(": [");
                    int i14 = 0;
                    for (Long longValue : t1Var.r()) {
                        long longValue2 = longValue.longValue();
                        int i15 = i14 + 1;
                        if (i14 != 0) {
                            sb.append(", ");
                        }
                        sb.append(longValue2);
                        i14 = i15;
                    }
                    sb.append("]");
                    i12 = i13;
                }
                sb.append("}\n");
            }
            D(3, sb);
            sb.append("}\n");
        }
    }

    public static final void J(StringBuilder sb, int i6, String str, Object obj) {
        if (obj != null) {
            D(i6 + 1, sb);
            sb.append(str);
            sb.append(": ");
            sb.append(obj);
            sb.append(10);
        }
    }

    public static final void K(StringBuilder sb, int i6, String str, C2133x0 x0Var) {
        String str2;
        if (x0Var != null) {
            D(i6, sb);
            sb.append(str);
            sb.append(" {\n");
            if (x0Var.p()) {
                int z3 = x0Var.z();
                if (z3 == 1) {
                    str2 = "UNKNOWN_COMPARISON_TYPE";
                } else if (z3 == 2) {
                    str2 = "LESS_THAN";
                } else if (z3 == 3) {
                    str2 = "GREATER_THAN";
                } else if (z3 != 4) {
                    str2 = "BETWEEN";
                } else {
                    str2 = "EQUAL";
                }
                J(sb, i6, "comparison_type", str2);
            }
            if (x0Var.q()) {
                J(sb, i6, "match_as_float", Boolean.valueOf(x0Var.r()));
            }
            if (x0Var.s()) {
                J(sb, i6, "comparison_value", x0Var.t());
            }
            if (x0Var.u()) {
                J(sb, i6, "min_comparison_value", x0Var.v());
            }
            if (x0Var.w()) {
                J(sb, i6, "max_comparison_value", x0Var.x());
            }
            D(i6, sb);
            sb.append("}\n");
        }
    }

    public static boolean X(String str) {
        if (str == null || !str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") || str.length() > 310) {
            return false;
        }
        return true;
    }

    public static boolean Y(C2091o2 o2Var, int i6) {
        if (i6 >= ((C2125v2) o2Var).f18552t * 64) {
            return false;
        }
        if (((1 << (i6 % 64)) & ((Long) ((C2125v2) o2Var).get(i6 / 64)).longValue()) != 0) {
            return true;
        }
        return false;
    }

    public static ArrayList Z(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i6 = 0; i6 < length; i6++) {
            long j = 0;
            for (int i7 = 0; i7 < 64; i7++) {
                int i8 = (i6 * 64) + i7;
                if (i8 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i8)) {
                    j |= 1 << i7;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static C2061i2 e0(C2061i2 i2Var, byte[] bArr) {
        C2031c2 c2Var;
        C2031c2 c2Var2 = C2031c2.f18337a;
        if (c2Var2 == null) {
            synchronized (C2031c2.class) {
                try {
                    c2Var = C2031c2.f18337a;
                    if (c2Var == null) {
                        H2 h22 = H2.f18146c;
                        c2Var = C2051g2.x();
                        C2031c2.f18337a = c2Var;
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            c2Var2 = c2Var;
        }
        if (c2Var2 != null) {
            i2Var.getClass();
            i2Var.g(bArr, bArr.length, c2Var2);
            return i2Var;
        }
        i2Var.getClass();
        int length = bArr.length;
        C2031c2 c2Var3 = C2031c2.f18337a;
        H2 h23 = H2.f18146c;
        i2Var.g(bArr, length, C2031c2.f18338b);
        return i2Var;
    }

    public static int f0(C2085n1 n1Var, String str) {
        for (int i6 = 0; i6 < ((C2090o1) n1Var.f18457s).V1(); i6++) {
            if (str.equals(((C2090o1) n1Var.f18457s).W1(i6).r())) {
                return i6;
            }
        }
        return -1;
    }

    public static Bundle[] g0(C2096p2 p2Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = p2Var.iterator();
        while (it.hasNext()) {
            C2065j1 j1Var = (C2065j1) it.next();
            if (j1Var != null) {
                Bundle bundle = new Bundle();
                for (C2065j1 j1Var2 : j1Var.z()) {
                    if (j1Var2.r()) {
                        bundle.putString(j1Var2.q(), j1Var2.s());
                    } else if (j1Var2.t()) {
                        bundle.putLong(j1Var2.q(), j1Var2.u());
                    } else if (j1Var2.x()) {
                        bundle.putDouble(j1Var2.q(), j1Var2.y());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static HashMap h0(Bundle bundle, boolean z3) {
        HashMap hashMap = new HashMap();
        for (String next : bundle.keySet()) {
            Object obj = bundle.get(next);
            boolean z6 = obj instanceof Parcelable[];
            if (z6 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z3) {
                    ArrayList arrayList = new ArrayList();
                    if (z6) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(h0((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            Object obj2 = arrayList2.get(i6);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(h0((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(h0((Bundle) obj, false));
                    }
                    hashMap.put(next, arrayList);
                }
            } else if (obj != null) {
                hashMap.put(next, obj);
            }
        }
        return hashMap;
    }

    public static C0081x v(C2023b bVar) {
        String str;
        Object obj;
        Bundle w6 = w(bVar.f18322c, true);
        if (!w6.containsKey("_o") || (obj = w6.get("_o")) == null) {
            str = "app";
        } else {
            str = obj.toString();
        }
        String str2 = str;
        String g6 = Q0.g(bVar.f18320a, Q0.f825a, Q0.f827c);
        if (g6 == null) {
            g6 = bVar.f18320a;
        }
        return new C0081x(g6, new C0078w(w6), str2, bVar.f18321b);
    }

    public static Bundle w(Map map, boolean z3) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, (String) null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z3) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList2.add(w((Map) arrayList.get(i6), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static final void x(C2045f1 f1Var, String str, Long l5) {
        List h6 = f1Var.h();
        int i6 = 0;
        while (true) {
            if (i6 >= h6.size()) {
                i6 = -1;
                break;
            } else if (str.equals(((C2065j1) h6.get(i6)).q())) {
                break;
            } else {
                i6++;
            }
        }
        C2060i1 B6 = C2065j1.B();
        B6.h(str);
        B6.j(l5.longValue());
        if (i6 >= 0) {
            f1Var.b();
            ((C2050g1) f1Var.f18457s).A(i6, (C2065j1) B6.e());
            return;
        }
        f1Var.k(B6);
    }

    public static final Bundle y(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2065j1 j1Var = (C2065j1) it.next();
            String q6 = j1Var.q();
            if (j1Var.x()) {
                bundle.putDouble(q6, j1Var.y());
            } else if (j1Var.v()) {
                bundle.putFloat(q6, j1Var.w());
            } else if (j1Var.r()) {
                bundle.putString(q6, j1Var.s());
            } else if (j1Var.t()) {
                bundle.putLong(q6, j1Var.u());
            }
        }
        return bundle;
    }

    public static final C2065j1 z(C2050g1 g1Var, String str) {
        for (C2065j1 j1Var : g1Var.p()) {
            if (j1Var.q().equals(str)) {
                return j1Var;
            }
        }
        return null;
    }

    public void B(StringBuilder sb, int i6, C2096p2 p2Var) {
        String str;
        String str2;
        Long l5;
        if (p2Var != null) {
            int i7 = i6 + 1;
            Iterator it = p2Var.iterator();
            while (it.hasNext()) {
                C2065j1 j1Var = (C2065j1) it.next();
                if (j1Var != null) {
                    D(i7, sb);
                    sb.append("param {\n");
                    Double d6 = null;
                    if (j1Var.p()) {
                        str = ((C0088z0) this.f768s).f1391A.b(j1Var.q());
                    } else {
                        str = null;
                    }
                    J(sb, i7, Constants.NAME, str);
                    if (j1Var.r()) {
                        str2 = j1Var.s();
                    } else {
                        str2 = null;
                    }
                    J(sb, i7, "string_value", str2);
                    if (j1Var.t()) {
                        l5 = Long.valueOf(j1Var.u());
                    } else {
                        l5 = null;
                    }
                    J(sb, i7, "int_value", l5);
                    if (j1Var.x()) {
                        d6 = Double.valueOf(j1Var.y());
                    }
                    J(sb, i7, "double_value", d6);
                    if (j1Var.A() > 0) {
                        B(sb, i7, (C2096p2) j1Var.z());
                    }
                    D(i7, sb);
                    sb.append("}\n");
                }
            }
        }
    }

    public void C(StringBuilder sb, int i6, C2118u0 u0Var) {
        String str;
        if (u0Var != null) {
            D(i6, sb);
            sb.append("filter {\n");
            if (u0Var.t()) {
                J(sb, i6, "complement", Boolean.valueOf(u0Var.u()));
            }
            if (u0Var.v()) {
                J(sb, i6, "param_name", ((C0088z0) this.f768s).f1391A.b(u0Var.w()));
            }
            if (u0Var.p()) {
                int i7 = i6 + 1;
                A0 q6 = u0Var.q();
                if (q6 != null) {
                    D(i7, sb);
                    sb.append("string_filter {\n");
                    if (q6.p()) {
                        switch (q6.x()) {
                            case 1:
                                str = "UNKNOWN_MATCH_TYPE";
                                break;
                            case 2:
                                str = "REGEXP";
                                break;
                            case 3:
                                str = "BEGINS_WITH";
                                break;
                            case 4:
                                str = "ENDS_WITH";
                                break;
                            case 5:
                                str = "PARTIAL";
                                break;
                            case 6:
                                str = "EXACT";
                                break;
                            default:
                                str = "IN_LIST";
                                break;
                        }
                        J(sb, i7, "match_type", str);
                    }
                    if (q6.q()) {
                        J(sb, i7, "expression", q6.r());
                    }
                    if (q6.s()) {
                        J(sb, i7, "case_sensitive", Boolean.valueOf(q6.t()));
                    }
                    if (q6.v() > 0) {
                        D(i6 + 2, sb);
                        sb.append("expression_list {\n");
                        for (String append : q6.u()) {
                            D(i6 + 3, sb);
                            sb.append(append);
                            sb.append("\n");
                        }
                        sb.append("}\n");
                    }
                    D(i7, sb);
                    sb.append("}\n");
                }
            }
            if (u0Var.r()) {
                K(sb, i6 + 1, "number_filter", u0Var.s());
            }
            D(i6, sb);
            sb.append("}\n");
        }
    }

    public boolean L() {
        s();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((C0088z0) this.f768s).f1409r.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return false;
        }
        return true;
    }

    public void P(C2129w1 w1Var, Object obj) {
        y.h(obj);
        w1Var.b();
        ((C2134x1) w1Var.f18457s).E();
        w1Var.b();
        ((C2134x1) w1Var.f18457s).G();
        w1Var.b();
        ((C2134x1) w1Var.f18457s).I();
        if (obj instanceof String) {
            w1Var.b();
            ((C2134x1) w1Var.f18457s).D((String) obj);
        } else if (obj instanceof Long) {
            long longValue = ((Long) obj).longValue();
            w1Var.b();
            ((C2134x1) w1Var.f18457s).F(longValue);
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            w1Var.b();
            ((C2134x1) w1Var.f18457s).H(doubleValue);
        } else {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.g("Ignoring invalid (type) user attribute value", obj);
        }
    }

    public void Q(String str, V1 v12, C2080m1 m1Var, C0017b0 b0Var) {
        String str2;
        String str3 = v12.f869a;
        C0088z0 z0Var = (C0088z0) this.f768s;
        r();
        s();
        try {
            URL url = new URI(str3).toURL();
            this.f835t.i0();
            byte[] a6 = m1Var.a();
            C0076v0 v0Var = z0Var.f1415x;
            C0088z0.l(v0Var);
            Map map = v12.f870b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            str2 = str;
            try {
                v0Var.D(new C0020c0(this, str2, url, a6, map, b0Var));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f910x.h(Z.z(str2), str3, "Failed to parse URL. Not uploading MeasurementBatch. appId");
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            str2 = str;
            Z z32 = z0Var.f1414w;
            C0088z0.l(z32);
            z32.f910x.h(Z.z(str2), str3, "Failed to parse URL. Not uploading MeasurementBatch. appId");
        }
    }

    public void R(C2060i1 i1Var, Object obj) {
        i1Var.b();
        ((C2065j1) i1Var.f18457s).E();
        i1Var.b();
        ((C2065j1) i1Var.f18457s).G();
        i1Var.b();
        ((C2065j1) i1Var.f18457s).I();
        i1Var.b();
        ((C2065j1) i1Var.f18457s).L();
        if (obj instanceof String) {
            i1Var.i((String) obj);
        } else if (obj instanceof Long) {
            i1Var.j(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            i1Var.b();
            ((C2065j1) i1Var.f18457s).H(doubleValue);
        } else if (obj instanceof Bundle[]) {
            ArrayList arrayList = new ArrayList();
            for (Bundle bundle : (Bundle[]) obj) {
                if (bundle != null) {
                    C2060i1 B6 = C2065j1.B();
                    for (String next : bundle.keySet()) {
                        C2060i1 B7 = C2065j1.B();
                        B7.h(next);
                        Object obj2 = bundle.get(next);
                        if (obj2 instanceof Long) {
                            B7.j(((Long) obj2).longValue());
                        } else if (obj2 instanceof String) {
                            B7.i((String) obj2);
                        } else if (obj2 instanceof Double) {
                            double doubleValue2 = ((Double) obj2).doubleValue();
                            B7.b();
                            ((C2065j1) B7.f18457s).H(doubleValue2);
                        }
                        B6.b();
                        ((C2065j1) B6.f18457s).J((C2065j1) B7.e());
                    }
                    if (((C2065j1) B6.f18457s).A() > 0) {
                        arrayList.add((C2065j1) B6.e());
                    }
                }
            }
            i1Var.b();
            ((C2065j1) i1Var.f18457s).K(arrayList);
        } else {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.g("Ignoring invalid (type) event param value", obj);
        }
    }

    public O1 S(String str, C2085n1 n1Var, C2045f1 f1Var, String str2) {
        int indexOf;
        String str3 = str;
        C2085n1 n1Var2 = n1Var;
        O3.a();
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (!z0Var.f1412u.B(str3, H.f675P0)) {
            return null;
        }
        z0Var.f1392B.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        G g6 = H.f742u0;
        C0034h hVar = z0Var.f1412u;
        String[] split = hVar.x(str3, g6).split(",");
        HashSet hashSet = new HashSet(split.length);
        int length = split.length;
        int i6 = 0;
        while (i6 < length) {
            String str4 = split[i6];
            Objects.requireNonNull(str4);
            if (hashSet.add(str4)) {
                i6++;
            } else {
                throw new IllegalArgumentException("duplicate element: " + str4);
            }
        }
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        Z1 z12 = this.f835t;
        W1 w12 = z12.f922A;
        C0064r0 r0Var = w12.f835t.f946r;
        Z1.S(r0Var);
        String E = r0Var.E(str3);
        Uri.Builder builder = new Uri.Builder();
        C0088z0 z0Var2 = (C0088z0) w12.f768s;
        builder.scheme(z0Var2.f1412u.x(str3, H.n0));
        boolean isEmpty = TextUtils.isEmpty(E);
        C0034h hVar2 = z0Var2.f1412u;
        if (!isEmpty) {
            String x6 = hVar2.x(str3, H.f730o0);
            StringBuilder sb = new StringBuilder(String.valueOf(E).length() + 1 + String.valueOf(x6).length());
            sb.append(E);
            sb.append(".");
            sb.append(x6);
            builder.authority(sb.toString());
        } else {
            builder.authority(hVar2.x(str3, H.f730o0));
        }
        builder.path(hVar2.x(str3, H.f732p0));
        E(builder, "gmp_app_id", ((C2090o1) n1Var2.f18457s).E(), unmodifiableSet);
        hVar.w();
        E(builder, "gmp_version", String.valueOf(130000), unmodifiableSet);
        String y2 = ((C2090o1) n1Var2.f18457s).y();
        G g7 = H.f681S0;
        boolean B6 = hVar.B(str3, g7);
        C0064r0 r0Var2 = z12.f946r;
        if (B6) {
            Z1.S(r0Var2);
            if (r0Var2.K(str3)) {
                y2 = "";
            }
        }
        E(builder, "app_instance_id", y2, unmodifiableSet);
        E(builder, "rdid", ((C2090o1) n1Var2.f18457s).v(), unmodifiableSet);
        E(builder, "bundle_id", n1Var2.o(), unmodifiableSet);
        String l5 = f1Var.l();
        String g8 = Q0.g(l5, Q0.f827c, Q0.f825a);
        if (true != TextUtils.isEmpty(g8)) {
            l5 = g8;
        }
        E(builder, "app_event_name", l5, unmodifiableSet);
        E(builder, "app_version", String.valueOf(((C2090o1) n1Var2.f18457s).K()), unmodifiableSet);
        String i22 = ((C2090o1) n1Var2.f18457s).i2();
        if (hVar.B(str3, g7)) {
            Z1.S(r0Var2);
            if (r0Var2.J(str3) && !TextUtils.isEmpty(i22) && (indexOf = i22.indexOf(".")) != -1) {
                i22 = i22.substring(0, indexOf);
            }
        }
        E(builder, "os_version", i22, unmodifiableSet);
        E(builder, io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, String.valueOf(f1Var.m()), unmodifiableSet);
        String str5 = "1";
        if (((C2090o1) n1Var2.f18457s).x()) {
            E(builder, "lat", str5, unmodifiableSet);
        }
        E(builder, "privacy_sandbox_version", String.valueOf(((C2090o1) n1Var2.f18457s).G0()), unmodifiableSet);
        E(builder, "trigger_uri_source", str5, unmodifiableSet);
        E(builder, "trigger_uri_timestamp", String.valueOf(currentTimeMillis), unmodifiableSet);
        E(builder, "request_uuid", str2, unmodifiableSet);
        List<C2065j1> h6 = f1Var.h();
        Bundle bundle = new Bundle();
        for (C2065j1 j1Var : h6) {
            String q6 = j1Var.q();
            if (j1Var.x()) {
                bundle.putString(q6, String.valueOf(j1Var.y()));
            } else if (j1Var.v()) {
                bundle.putString(q6, String.valueOf(j1Var.w()));
            } else if (j1Var.r()) {
                bundle.putString(q6, j1Var.s());
            } else if (j1Var.t()) {
                bundle.putString(q6, String.valueOf(j1Var.u()));
            }
        }
        H(builder, hVar.x(str3, H.f740t0).split("\\|"), bundle, unmodifiableSet);
        List<C2134x1> unmodifiableList = Collections.unmodifiableList(((C2090o1) n1Var2.f18457s).U1());
        Bundle bundle2 = new Bundle();
        for (C2134x1 x1Var : unmodifiableList) {
            String r6 = x1Var.r();
            if (x1Var.y()) {
                bundle2.putString(r6, String.valueOf(x1Var.z()));
            } else if (x1Var.w()) {
                bundle2.putString(r6, String.valueOf(x1Var.x()));
            } else if (x1Var.s()) {
                bundle2.putString(r6, x1Var.t());
            } else if (x1Var.u()) {
                bundle2.putString(r6, String.valueOf(x1Var.v()));
            }
        }
        H(builder, hVar.x(str3, H.f738s0).split("\\|"), bundle2, unmodifiableSet);
        if (true != ((C2090o1) n1Var2.f18457s).D0()) {
            str5 = "0";
        }
        E(builder, "dma", str5, unmodifiableSet);
        if (!((C2090o1) n1Var2.f18457s).F0().isEmpty()) {
            E(builder, "dma_cps", ((C2090o1) n1Var2.f18457s).F0(), unmodifiableSet);
        }
        if (((C2090o1) n1Var2.f18457s).L0()) {
            T0 M02 = ((C2090o1) n1Var2.f18457s).M0();
            if (!M02.z().isEmpty()) {
                E(builder, "dl_gclid", M02.z(), unmodifiableSet);
            }
            if (!M02.B().isEmpty()) {
                E(builder, "dl_gbraid", M02.B(), unmodifiableSet);
            }
            if (!M02.D().isEmpty()) {
                E(builder, "dl_gs", M02.D(), unmodifiableSet);
            }
            if (M02.F() > 0) {
                E(builder, "dl_ss_ts", String.valueOf(M02.F()), unmodifiableSet);
            }
            if (!M02.H().isEmpty()) {
                E(builder, "mr_gclid", M02.H(), unmodifiableSet);
            }
            if (!M02.J().isEmpty()) {
                E(builder, "mr_gbraid", M02.J(), unmodifiableSet);
            }
            if (!M02.L().isEmpty()) {
                E(builder, "mr_gs", M02.L(), unmodifiableSet);
            }
            if (M02.N() > 0) {
                E(builder, "mr_click_ts", String.valueOf(M02.N()), unmodifiableSet);
            }
        }
        return new O1(1, builder.build().toString(), currentTimeMillis);
    }

    public C2050g1 T(C0069t tVar) {
        C2045f1 z3 = C2050g1.z();
        z3.b();
        ((C2050g1) z3.f18457s).H(tVar.f1327e);
        C0078w wVar = tVar.f1328f;
        Objects.requireNonNull(wVar);
        Bundle bundle = wVar.f1368r;
        for (String next : bundle.keySet()) {
            C2060i1 B6 = C2065j1.B();
            B6.h(next);
            Object obj = bundle.get(next);
            y.h(obj);
            R(B6, obj);
            z3.k(B6);
        }
        String str = tVar.f1325c;
        if (!TextUtils.isEmpty(str) && bundle.get("_o") == null) {
            C2060i1 B7 = C2065j1.B();
            B7.h("_o");
            B7.i(str);
            z3.j((C2065j1) B7.e());
        }
        return (C2050g1) z3.e();
    }

    public String U(C2080m1 m1Var) {
        Long l5;
        Long l6;
        String str;
        String str2;
        String str3;
        String str4;
        W0 I02;
        StringBuilder c2 = C2717e.c("\nbatch {\n");
        if (m1Var.u()) {
            J(c2, 0, "upload_subdomain", m1Var.v());
        }
        if (m1Var.s()) {
            J(c2, 0, "sgtm_join_id", m1Var.t());
        }
        for (C2090o1 o1Var : m1Var.p()) {
            if (o1Var != null) {
                D(1, c2);
                c2.append("bundle {\n");
                if (o1Var.P()) {
                    J(c2, 1, "protocol_version", Integer.valueOf(o1Var.P0()));
                }
                Y3 y32 = (Y3) X3.f18293s.f18294r.f2518r;
                C0088z0 z0Var = (C0088z0) this.f768s;
                if (z0Var.f1412u.B(o1Var.p(), H.f670M0) && o1Var.v0()) {
                    J(c2, 1, "session_stitching_token", o1Var.w0());
                }
                J(c2, 1, "platform", o1Var.h2());
                if (o1Var.r()) {
                    J(c2, 1, "gmp_version", Long.valueOf(o1Var.s()));
                }
                if (o1Var.t()) {
                    J(c2, 1, "uploading_gmp_version", Long.valueOf(o1Var.u()));
                }
                if (o1Var.r0()) {
                    J(c2, 1, "dynamite_version", Long.valueOf(o1Var.s0()));
                }
                if (o1Var.L()) {
                    J(c2, 1, "config_version", Long.valueOf(o1Var.M()));
                }
                J(c2, 1, "gmp_app_id", o1Var.E());
                J(c2, 1, "app_id", o1Var.p());
                J(c2, 1, "app_version", o1Var.q());
                if (o1Var.J()) {
                    J(c2, 1, "app_version_major", Integer.valueOf(o1Var.K()));
                }
                J(c2, 1, "firebase_instance_id", o1Var.I());
                if (o1Var.z()) {
                    J(c2, 1, "dev_cert_hash", Long.valueOf(o1Var.A()));
                }
                J(c2, 1, "app_store", o1Var.n2());
                if (o1Var.X1()) {
                    J(c2, 1, "upload_timestamp_millis", Long.valueOf(o1Var.Y1()));
                }
                if (o1Var.Z1()) {
                    J(c2, 1, "start_timestamp_millis", Long.valueOf(o1Var.a2()));
                }
                if (o1Var.b2()) {
                    J(c2, 1, "end_timestamp_millis", Long.valueOf(o1Var.c2()));
                }
                if (o1Var.d2()) {
                    J(c2, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(o1Var.e2()));
                }
                if (o1Var.f2()) {
                    J(c2, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(o1Var.g2()));
                }
                J(c2, 1, "app_instance_id", o1Var.y());
                J(c2, 1, "resettable_device_id", o1Var.v());
                J(c2, 1, "ds_id", o1Var.O());
                if (o1Var.w()) {
                    J(c2, 1, "limited_ad_tracking", Boolean.valueOf(o1Var.x()));
                }
                J(c2, 1, "os_version", o1Var.i2());
                J(c2, 1, "device_model", o1Var.j2());
                J(c2, 1, "user_default_language", o1Var.k2());
                if (o1Var.l2()) {
                    J(c2, 1, "time_zone_offset_minutes", Integer.valueOf(o1Var.m2()));
                }
                if (o1Var.B()) {
                    J(c2, 1, "bundle_sequential_index", Integer.valueOf(o1Var.C()));
                }
                if (o1Var.J0()) {
                    J(c2, 1, "delivery_index", Integer.valueOf(o1Var.K0()));
                }
                if (o1Var.F()) {
                    J(c2, 1, "service_upload", Boolean.valueOf(o1Var.G()));
                }
                J(c2, 1, "health_monitor", o1Var.D());
                if (o1Var.p0()) {
                    J(c2, 1, "retry_counter", Integer.valueOf(o1Var.q0()));
                }
                if (o1Var.t0()) {
                    J(c2, 1, "consent_signals", o1Var.u0());
                }
                if (o1Var.C0()) {
                    J(c2, 1, "is_dma_region", Boolean.valueOf(o1Var.D0()));
                }
                if (o1Var.E0()) {
                    J(c2, 1, "core_platform_services", o1Var.F0());
                }
                if (o1Var.A0()) {
                    J(c2, 1, "consent_diagnostics", o1Var.B0());
                }
                if (o1Var.x0()) {
                    J(c2, 1, "target_os_version", Long.valueOf(o1Var.y0()));
                }
                O3.a();
                if (z0Var.f1412u.B(o1Var.p(), H.f675P0)) {
                    J(c2, 1, "ad_services_version", Integer.valueOf(o1Var.G0()));
                    if (o1Var.H0() && (I02 = o1Var.I0()) != null) {
                        D(2, c2);
                        c2.append("attribution_eligibility_status {\n");
                        J(c2, 2, "eligible", Boolean.valueOf(I02.p()));
                        J(c2, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(I02.q()));
                        J(c2, 2, "pre_r", Boolean.valueOf(I02.r()));
                        J(c2, 2, "r_extensions_too_old", Boolean.valueOf(I02.s()));
                        J(c2, 2, "adservices_extension_too_old", Boolean.valueOf(I02.t()));
                        J(c2, 2, "ad_storage_not_allowed", Boolean.valueOf(I02.u()));
                        J(c2, 2, "measurement_manager_disabled", Boolean.valueOf(I02.v()));
                        D(2, c2);
                        c2.append("}\n");
                    }
                }
                if (o1Var.L0()) {
                    T0 M02 = o1Var.M0();
                    D(2, c2);
                    c2.append("ad_campaign_info {\n");
                    if (M02.y()) {
                        J(c2, 2, "deep_link_gclid", M02.z());
                    }
                    if (M02.A()) {
                        J(c2, 2, "deep_link_gbraid", M02.B());
                    }
                    if (M02.C()) {
                        J(c2, 2, "deep_link_gad_source", M02.D());
                    }
                    if (M02.E()) {
                        J(c2, 2, "deep_link_session_millis", Long.valueOf(M02.F()));
                    }
                    if (M02.G()) {
                        J(c2, 2, "market_referrer_gclid", M02.H());
                    }
                    if (M02.I()) {
                        J(c2, 2, "market_referrer_gbraid", M02.J());
                    }
                    if (M02.K()) {
                        J(c2, 2, "market_referrer_gad_source", M02.L());
                    }
                    if (M02.M()) {
                        J(c2, 2, "market_referrer_click_millis", Long.valueOf(M02.N()));
                    }
                    D(2, c2);
                    c2.append("}\n");
                }
                if (o1Var.Q()) {
                    J(c2, 1, "batching_timestamp_millis", Long.valueOf(o1Var.R()));
                }
                if (o1Var.N0()) {
                    C2124v1 O0 = o1Var.O0();
                    D(2, c2);
                    c2.append("sgtm_diagnostics {\n");
                    int t4 = O0.t();
                    if (t4 == 1) {
                        str3 = "UPLOAD_TYPE_UNKNOWN";
                    } else if (t4 == 2) {
                        str3 = "GA_UPLOAD";
                    } else if (t4 == 3) {
                        str3 = "SDK_CLIENT_UPLOAD";
                    } else if (t4 != 4) {
                        str3 = "SDK_SERVICE_UPLOAD";
                    } else {
                        str3 = "PACKAGE_SERVICE_UPLOAD";
                    }
                    J(c2, 2, "upload_type", str3);
                    J(c2, 2, "client_upload_eligibility", C0564w.w(O0.p()));
                    int u6 = O0.u();
                    if (u6 == 1) {
                        str4 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN";
                    } else if (u6 == 2) {
                        str4 = "SERVICE_UPLOAD_ELIGIBLE";
                    } else if (u6 == 3) {
                        str4 = "NOT_IN_ROLLOUT";
                    } else if (u6 == 4) {
                        str4 = "MISSING_SGTM_SETTINGS";
                    } else if (u6 != 5) {
                        str4 = "NON_PLAY_MISSING_SGTM_SERVER_URL";
                    } else {
                        str4 = "MISSING_SGTM_PROXY_INFO";
                    }
                    J(c2, 2, "service_upload_eligibility", str4);
                    D(2, c2);
                    c2.append("}\n");
                }
                if (o1Var.S()) {
                    C2030c1 T6 = o1Var.T();
                    D(2, c2);
                    c2.append("consent_info_extra {\n");
                    for (C2025b1 b1Var : T6.p()) {
                        D(3, c2);
                        c2.append("limited_data_modes {\n");
                        int q6 = b1Var.q();
                        if (q6 == 1) {
                            str = "CONSENT_TYPE_UNSPECIFIED";
                        } else if (q6 == 2) {
                            str = "AD_STORAGE";
                        } else if (q6 == 3) {
                            str = "ANALYTICS_STORAGE";
                        } else if (q6 != 4) {
                            str = "AD_PERSONALIZATION";
                        } else {
                            str = "AD_USER_DATA";
                        }
                        J(c2, 3, "type", str);
                        int r6 = b1Var.r();
                        if (r6 == 1) {
                            str2 = "NOT_LIMITED";
                        } else if (r6 != 2) {
                            str2 = "NO_DATA_MODE";
                        } else {
                            str2 = "LIMITED_MODE";
                        }
                        J(c2, 3, "mode", str2);
                        D(3, c2);
                        c2.append("}\n");
                    }
                    D(2, c2);
                    c2.append("}\n");
                }
                C2096p2<C2134x1> U12 = o1Var.U1();
                T t6 = z0Var.f1391A;
                if (U12 != null) {
                    for (C2134x1 x1Var : U12) {
                        if (x1Var != null) {
                            D(2, c2);
                            c2.append("user_property {\n");
                            Double d6 = null;
                            if (x1Var.p()) {
                                l5 = Long.valueOf(x1Var.q());
                            } else {
                                l5 = null;
                            }
                            J(c2, 2, "set_timestamp_millis", l5);
                            J(c2, 2, Constants.NAME, t6.c(x1Var.r()));
                            J(c2, 2, "string_value", x1Var.t());
                            if (x1Var.u()) {
                                l6 = Long.valueOf(x1Var.v());
                            } else {
                                l6 = null;
                            }
                            J(c2, 2, "int_value", l6);
                            if (x1Var.y()) {
                                d6 = Double.valueOf(x1Var.z());
                            }
                            J(c2, 2, "double_value", d6);
                            D(2, c2);
                            c2.append("}\n");
                        }
                    }
                }
                C2096p2<Y0> H3 = o1Var.H();
                if (H3 != null) {
                    for (Y0 y02 : H3) {
                        if (y02 != null) {
                            D(2, c2);
                            c2.append("audience_membership {\n");
                            if (y02.p()) {
                                J(c2, 2, "audience_id", Integer.valueOf(y02.q()));
                            }
                            if (y02.u()) {
                                J(c2, 2, "new_audience", Boolean.valueOf(y02.v()));
                            }
                            I(c2, "current_data", y02.r());
                            if (y02.s()) {
                                I(c2, "previous_data", y02.t());
                            }
                            D(2, c2);
                            c2.append("}\n");
                        }
                    }
                }
                List<C2050g1> P12 = o1Var.P1();
                if (P12 != null) {
                    for (C2050g1 g1Var : P12) {
                        if (g1Var != null) {
                            D(2, c2);
                            c2.append("event {\n");
                            J(c2, 2, Constants.NAME, t6.a(g1Var.s()));
                            if (g1Var.t()) {
                                J(c2, 2, "timestamp_millis", Long.valueOf(g1Var.u()));
                            }
                            if (g1Var.v()) {
                                J(c2, 2, "previous_timestamp_millis", Long.valueOf(g1Var.w()));
                            }
                            if (g1Var.x()) {
                                J(c2, 2, "count", Integer.valueOf(g1Var.y()));
                            }
                            if (g1Var.q() != 0) {
                                B(c2, 2, (C2096p2) g1Var.p());
                            }
                            D(2, c2);
                            c2.append("}\n");
                        }
                    }
                }
                D(1, c2);
                c2.append("}\n");
            }
        }
        c2.append("} // End-of-batch\n");
        return c2.toString();
    }

    public String V(C2143z0 z0Var) {
        StringBuilder c2 = C2717e.c("\nproperty_filter {\n");
        if (z0Var.p()) {
            J(c2, 0, "filter_id", Integer.valueOf(z0Var.q()));
        }
        J(c2, 0, "property_name", ((C0088z0) this.f768s).f1391A.c(z0Var.r()));
        String F6 = F(z0Var.t(), z0Var.u(), z0Var.w());
        if (!F6.isEmpty()) {
            J(c2, 0, "filter_type", F6);
        }
        C(c2, 1, z0Var.s());
        c2.append("}\n");
        return c2.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002e, code lost:
        r1.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0018, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
        r5 = ((B2.C0088z0) r4.f768s).f1414w;
        B2.C0088z0.l(r5);
        r5.f910x.f("Failed to load parcelable from buffer");
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x001a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.Parcelable W(byte[] r5, android.os.Parcelable.Creator r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L_0x0004
            return r0
        L_0x0004:
            android.os.Parcel r1 = android.os.Parcel.obtain()
            int r2 = r5.length     // Catch:{ b -> 0x001a }
            r3 = 0
            r1.unmarshall(r5, r3, r2)     // Catch:{ b -> 0x001a }
            r1.setDataPosition(r3)     // Catch:{ b -> 0x001a }
            java.lang.Object r5 = r6.createFromParcel(r1)     // Catch:{ b -> 0x001a }
            android.os.Parcelable r5 = (android.os.Parcelable) r5     // Catch:{ b -> 0x001a }
            r0 = r5
            goto L_0x002a
        L_0x0018:
            r5 = move-exception
            goto L_0x002e
        L_0x001a:
            java.lang.Object r5 = r4.f768s     // Catch:{ all -> 0x0018 }
            B2.z0 r5 = (B2.C0088z0) r5     // Catch:{ all -> 0x0018 }
            B2.Z r5 = r5.f1414w     // Catch:{ all -> 0x0018 }
            B2.C0088z0.l(r5)     // Catch:{ all -> 0x0018 }
            B2.X r5 = r5.f910x     // Catch:{ all -> 0x0018 }
            java.lang.String r6 = "Failed to load parcelable from buffer"
            r5.f(r6)     // Catch:{ all -> 0x0018 }
        L_0x002a:
            r1.recycle()
            return r0
        L_0x002e:
            r1.recycle()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0023d0.W(byte[], android.os.Parcelable$Creator):android.os.Parcelable");
    }

    public List a0(C2091o2 o2Var, List list) {
        int i6;
        ArrayList arrayList = new ArrayList(o2Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            C0088z0 z0Var = (C0088z0) this.f768s;
            if (intValue < 0) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f902A.g("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue2 = num.intValue() / 64;
                if (intValue2 >= arrayList.size()) {
                    Z z6 = z0Var.f1414w;
                    C0088z0.l(z6);
                    z6.f902A.h(num, Integer.valueOf(arrayList.size()), "Ignoring bit index greater than bitSet size");
                } else {
                    arrayList.set(intValue2, Long.valueOf(((Long) arrayList.get(intValue2)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i7 = size2;
            i6 = size;
            size = i7;
            if (size >= 0 && ((Long) arrayList.get(size)).longValue() == 0) {
                size2 = size - 1;
            }
        }
        return arrayList.subList(0, i6);
    }

    public boolean b0(long j, long j5) {
        if (j == 0 || j5 <= 0) {
            return true;
        }
        ((C0088z0) this.f768s).f1392B.getClass();
        if (Math.abs(System.currentTimeMillis() - j) > j5) {
            return true;
        }
        return false;
    }

    public long c0(byte[] bArr) {
        y.h(bArr);
        C0088z0 z0Var = (C0088z0) this.f768s;
        f2 f2Var = z0Var.f1417z;
        C0088z0.j(f2Var);
        f2Var.r();
        MessageDigest I = f2.I();
        if (I != null) {
            return f2.J(I.digest(bArr));
        }
        Z z3 = z0Var.f1414w;
        C0088z0.l(z3);
        z3.f910x.f("Failed to get MD5");
        return 0;
    }

    public byte[] d0(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.g("Failed to gzip content", e4);
            throw e4;
        }
    }

    public final void u() {
        int i6 = this.f1016v;
    }

    private final void M() {
    }

    private final void N() {
    }

    private final void O() {
    }
}
