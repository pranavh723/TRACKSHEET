package w2;

import Z1.e;
import android.app.Application;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: w2.e  reason: case insensitive filesystem */
public final class C2773e {

    /* renamed from: d  reason: collision with root package name */
    public static final C2767B f22197d = C2767B.j(4, "IABTCF_TCString", "IABGPP_HDR_GppString", "IABGPP_GppSID", "IABUSPrivacy_String");

    /* renamed from: a  reason: collision with root package name */
    public final Application f22198a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f22199b;

    /* renamed from: c  reason: collision with root package name */
    public final HashSet f22200c;

    public C2773e(Application application) {
        this.f22198a = application;
        SharedPreferences sharedPreferences = application.getSharedPreferences("__GOOGLE_FUNDING_CHOICE_SDK_INTERNAL__", 0);
        this.f22199b = sharedPreferences;
        this.f22200c = new HashSet(sharedPreferences.getStringSet("written_values", Collections.EMPTY_SET));
    }

    public final HashMap a() {
        String str;
        Set<String> stringSet = this.f22199b.getStringSet("stored_info", E.f22152z);
        if (stringSet.isEmpty()) {
            stringSet = f22197d;
        }
        HashMap hashMap = new HashMap();
        for (String str2 : stringSet) {
            Application application = this.f22198a;
            e a6 = v.a(application, str2);
            if (a6 == null) {
                Log.d("UserMessagingPlatform", "Fetching request info: failed for key: ".concat(String.valueOf(str2)));
            } else {
                Object obj = application.getSharedPreferences(a6.f7115a, 0).getAll().get(a6.f7116b);
                if (obj == null) {
                    Log.d("UserMessagingPlatform", "Stored info not exists: ".concat(String.valueOf(str2)));
                } else {
                    if (obj instanceof Boolean) {
                        if (true != ((Boolean) obj).booleanValue()) {
                            str = "0";
                        } else {
                            str = "1";
                        }
                    } else if (obj instanceof Number) {
                        str = obj.toString();
                    } else if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        Log.d("UserMessagingPlatform", "Failed to fetch stored info: ".concat(String.valueOf(str2)));
                    }
                    hashMap.put(str2, str);
                }
            }
        }
        return hashMap;
    }
}
