package F1;

import M1.C0171w0;
import android.os.IBinder;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: F1.b  reason: case insensitive filesystem */
public class C0117b {

    /* renamed from: a  reason: collision with root package name */
    public final int f1913a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1914b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1915c;

    /* renamed from: d  reason: collision with root package name */
    public final C0117b f1916d;

    public C0117b(int i6, String str, String str2, C0117b bVar) {
        this.f1913a = i6;
        this.f1914b = str;
        this.f1915c = str2;
        this.f1916d = bVar;
    }

    public int a() {
        return this.f1913a;
    }

    public final C0171w0 b() {
        C0171w0 w0Var;
        C0117b bVar = this.f1916d;
        if (bVar == null) {
            w0Var = null;
        } else {
            w0Var = new C0171w0(bVar.f1913a, bVar.f1914b, bVar.f1915c, (C0171w0) null, (IBinder) null);
        }
        return new C0171w0(this.f1913a, this.f1914b, this.f1915c, w0Var, (IBinder) null);
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Code", this.f1913a);
        jSONObject.put("Message", this.f1914b);
        jSONObject.put("Domain", this.f1915c);
        C0117b bVar = this.f1916d;
        if (bVar == null) {
            jSONObject.put("Cause", "null");
            return jSONObject;
        }
        jSONObject.put("Cause", bVar.c());
        return jSONObject;
    }

    public String toString() {
        try {
            return c().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
