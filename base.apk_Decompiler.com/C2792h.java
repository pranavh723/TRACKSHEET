package w3;

import A.d;
import A3.e;
import N0.h;
import android.util.Log;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u3.C2691f;

/* renamed from: w3.h  reason: case insensitive filesystem */
public final class C2792h {

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f22281b = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final e f22282a;

    public C2792h(e eVar) {
        this.f22282a = eVar;
    }

    public static HashMap a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String str2 = null;
            if (!jSONObject.isNull(next)) {
                str2 = jSONObject.optString(next, (String) null);
            }
            hashMap.put(next, str2);
        }
        return hashMap;
    }

    public static ArrayList b(String str) {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            String string = jSONArray.getString(i6);
            try {
                h hVar = C2798n.f22299a;
                JSONObject jSONObject = new JSONObject(string);
                String string2 = jSONObject.getString("rolloutId");
                String string3 = jSONObject.getString("parameterKey");
                String string4 = jSONObject.getString("parameterValue");
                String string5 = jSONObject.getString("variantId");
                long j = jSONObject.getLong("templateVersion");
                if (string4.length() > 256) {
                    string4 = string4.substring(0, 256);
                }
                arrayList.add(new C2786b(string2, string3, string4, string5, j));
            } catch (Exception e4) {
                Log.w("FirebaseCrashlytics", "Failed de-serializing rollouts state. " + string, e4);
            }
        }
        return arrayList;
    }

    public static String e(List list) {
        HashMap hashMap = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i6 = 0; i6 < list.size(); i6++) {
            try {
                jSONArray.put(new JSONObject(C2798n.f22299a.g(list.get(i6))));
            } catch (JSONException e4) {
                Log.w("FirebaseCrashlytics", "Exception parsing rollout assignment!", e4);
            }
        }
        hashMap.put("rolloutsState", jSONArray);
        return new JSONObject(hashMap).toString();
    }

    public static void f(File file) {
        if (file.exists() && file.delete()) {
            Log.i("FirebaseCrashlytics", "Deleted corrupt file: " + file.getAbsolutePath(), (Throwable) null);
        }
    }

    public static void g(File file, String str) {
        if (file.exists() && file.delete()) {
            String absolutePath = file.getAbsolutePath();
            Log.i("FirebaseCrashlytics", "Deleted corrupt file: " + absolutePath + "\nReason: " + str, (Throwable) null);
        }
    }

    public final Map c(String str, boolean z3) {
        File file;
        FileInputStream fileInputStream;
        Exception e4;
        e eVar = this.f22282a;
        if (z3) {
            file = eVar.f(str, "internal-keys");
        } else {
            file = eVar.f(str, "keys");
        }
        if (!file.exists() || file.length() == 0) {
            g(file, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_MAP;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                HashMap a6 = a(C2691f.i(fileInputStream));
                C2691f.b(fileInputStream, "Failed to close user metadata file.");
                return a6;
            } catch (Exception e6) {
                e4 = e6;
                try {
                    Log.w("FirebaseCrashlytics", "Error deserializing user metadata.", e4);
                    f(file);
                    C2691f.b(fileInputStream, "Failed to close user metadata file.");
                    return Collections.EMPTY_MAP;
                } catch (Throwable th) {
                    th = th;
                    C2691f.b(fileInputStream, "Failed to close user metadata file.");
                    throw th;
                }
            }
        } catch (Exception e7) {
            Exception exc = e7;
            fileInputStream = null;
            e4 = exc;
            Log.w("FirebaseCrashlytics", "Error deserializing user metadata.", e4);
            f(file);
            C2691f.b(fileInputStream, "Failed to close user metadata file.");
            return Collections.EMPTY_MAP;
        } catch (Throwable th2) {
            fileInputStream = null;
            th = th2;
            C2691f.b(fileInputStream, "Failed to close user metadata file.");
            throw th;
        }
    }

    public final String d(String str) {
        FileInputStream fileInputStream;
        String str2;
        File f6 = this.f22282a.f(str, "user-data");
        FileInputStream fileInputStream2 = null;
        if (!f6.exists() || f6.length() == 0) {
            String j = d.j("No userId set for session ", str);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", j, (Throwable) null);
            }
            f(f6);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(f6);
            try {
                JSONObject jSONObject = new JSONObject(C2691f.i(fileInputStream));
                if (!jSONObject.isNull(Constants.USER_ID)) {
                    str2 = jSONObject.optString(Constants.USER_ID, (String) null);
                } else {
                    str2 = null;
                }
                String str3 = "Loaded userId " + str2 + " for session " + str;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str3, (Throwable) null);
                }
                C2691f.b(fileInputStream, "Failed to close user metadata file.");
                return str2;
            } catch (Exception e4) {
                e = e4;
                try {
                    Log.w("FirebaseCrashlytics", "Error deserializing user metadata.", e);
                    f(f6);
                    C2691f.b(fileInputStream, "Failed to close user metadata file.");
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    C2691f.b(fileInputStream2, "Failed to close user metadata file.");
                    throw th;
                }
            }
        } catch (Exception e6) {
            e = e6;
            fileInputStream = null;
            Log.w("FirebaseCrashlytics", "Error deserializing user metadata.", e);
            f(f6);
            C2691f.b(fileInputStream, "Failed to close user metadata file.");
            return null;
        } catch (Throwable th2) {
            th = th2;
            C2691f.b(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    public final void h(String str, Map map, boolean z3) {
        File file;
        e eVar = this.f22282a;
        if (z3) {
            file = eVar.f(str, "internal-keys");
        } else {
            file = eVar.f(str, "keys");
        }
        BufferedWriter bufferedWriter = null;
        try {
            String jSONObject = new JSONObject(map).toString();
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), f22281b));
            try {
                bufferedWriter2.write(jSONObject);
                bufferedWriter2.flush();
                C2691f.b(bufferedWriter2, "Failed to close key/value metadata file.");
            } catch (Exception e4) {
                e = e4;
                bufferedWriter = bufferedWriter2;
                try {
                    Log.w("FirebaseCrashlytics", "Error serializing key/value metadata.", e);
                    f(file);
                    C2691f.b(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th) {
                    th = th;
                    C2691f.b(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = bufferedWriter2;
                C2691f.b(bufferedWriter, "Failed to close key/value metadata file.");
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            Log.w("FirebaseCrashlytics", "Error serializing key/value metadata.", e);
            f(file);
            C2691f.b(bufferedWriter, "Failed to close key/value metadata file.");
        }
    }

    public final void i(String str, List list) {
        BufferedWriter bufferedWriter;
        Exception e4;
        File f6 = this.f22282a.f(str, "rollouts-state");
        if (list.isEmpty()) {
            g(f6, "Rollout state is empty for session: " + str);
            return;
        }
        try {
            String e6 = e(list);
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f6), f22281b));
            try {
                bufferedWriter.write(e6);
                bufferedWriter.flush();
                C2691f.b(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e7) {
                e4 = e7;
                try {
                    Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e4);
                    f(f6);
                    C2691f.b(bufferedWriter, "Failed to close rollouts state file.");
                } catch (Throwable th) {
                    th = th;
                    C2691f.b(bufferedWriter, "Failed to close rollouts state file.");
                    throw th;
                }
            }
        } catch (Exception e8) {
            bufferedWriter = null;
            e4 = e8;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e4);
            f(f6);
            C2691f.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            bufferedWriter = null;
            th = th2;
            C2691f.b(bufferedWriter, "Failed to close rollouts state file.");
            throw th;
        }
    }

    public final void j(String str, String str2) {
        File f6 = this.f22282a.f(str, "user-data");
        BufferedWriter bufferedWriter = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.USER_ID, str2);
            String obj = jSONObject.toString();
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f6), f22281b));
            try {
                bufferedWriter2.write(obj);
                bufferedWriter2.flush();
                C2691f.b(bufferedWriter2, "Failed to close user metadata file.");
            } catch (Exception e4) {
                e = e4;
                bufferedWriter = bufferedWriter2;
                try {
                    Log.w("FirebaseCrashlytics", "Error serializing user metadata.", e);
                    C2691f.b(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th) {
                    th = th;
                    C2691f.b(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = bufferedWriter2;
                C2691f.b(bufferedWriter, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            Log.w("FirebaseCrashlytics", "Error serializing user metadata.", e);
            C2691f.b(bufferedWriter, "Failed to close user metadata file.");
        }
    }
}
