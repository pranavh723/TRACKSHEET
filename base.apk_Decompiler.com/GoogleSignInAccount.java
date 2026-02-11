package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.E1;
import i2.y;
import j2.C2371a;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

@Deprecated
public class GoogleSignInAccount extends C2371a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a(9);

    /* renamed from: A  reason: collision with root package name */
    public final ArrayList f8668A;

    /* renamed from: B  reason: collision with root package name */
    public final String f8669B;

    /* renamed from: C  reason: collision with root package name */
    public final String f8670C;

    /* renamed from: D  reason: collision with root package name */
    public final HashSet f8671D = new HashSet();

    /* renamed from: r  reason: collision with root package name */
    public final int f8672r;

    /* renamed from: s  reason: collision with root package name */
    public final String f8673s;

    /* renamed from: t  reason: collision with root package name */
    public final String f8674t;

    /* renamed from: u  reason: collision with root package name */
    public final String f8675u;

    /* renamed from: v  reason: collision with root package name */
    public final String f8676v;

    /* renamed from: w  reason: collision with root package name */
    public final Uri f8677w;

    /* renamed from: x  reason: collision with root package name */
    public String f8678x;

    /* renamed from: y  reason: collision with root package name */
    public final long f8679y;

    /* renamed from: z  reason: collision with root package name */
    public final String f8680z;

    public GoogleSignInAccount(int i6, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.f8672r = i6;
        this.f8673s = str;
        this.f8674t = str2;
        this.f8675u = str3;
        this.f8676v = str4;
        this.f8677w = uri;
        this.f8678x = str5;
        this.f8679y = j;
        this.f8680z = str6;
        this.f8668A = arrayList;
        this.f8669B = str7;
        this.f8670C = str8;
    }

    public static GoogleSignInAccount b(String str) {
        Uri uri;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        if (!TextUtils.isEmpty(optString)) {
            uri = Uri.parse(optString);
        } else {
            uri = null;
        }
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            hashSet.add(new Scope(1, jSONArray.getString(i6)));
        }
        String optString2 = jSONObject.optString("id");
        if (jSONObject.has("tokenId")) {
            str2 = jSONObject.optString("tokenId");
        } else {
            str2 = null;
        }
        if (jSONObject.has("email")) {
            str3 = jSONObject.optString("email");
        } else {
            str3 = null;
        }
        if (jSONObject.has("displayName")) {
            str4 = jSONObject.optString("displayName");
        } else {
            str4 = null;
        }
        if (jSONObject.has("givenName")) {
            str5 = jSONObject.optString("givenName");
        } else {
            str5 = null;
        }
        if (jSONObject.has("familyName")) {
            str6 = jSONObject.optString("familyName");
        } else {
            str6 = null;
        }
        String string = jSONObject.getString("obfuscatedIdentifier");
        y.e(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, optString2, str2, str3, str4, uri, (String) null, parseLong, string, new ArrayList(hashSet), str5, str6);
        if (jSONObject.has("serverAuthCode")) {
            str7 = jSONObject.optString("serverAuthCode");
        }
        googleSignInAccount.f8678x = str7;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f8680z.equals(this.f8680z)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f8668A);
        hashSet.addAll(googleSignInAccount.f8671D);
        HashSet hashSet2 = new HashSet(this.f8668A);
        hashSet2.addAll(this.f8671D);
        if (hashSet.equals(hashSet2)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        HashSet hashSet = new HashSet(this.f8668A);
        hashSet.addAll(this.f8671D);
        return ((this.f8680z.hashCode() + 527) * 31) + hashSet.hashCode();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f8672r);
        E1.L(parcel, 2, this.f8673s);
        E1.L(parcel, 3, this.f8674t);
        E1.L(parcel, 4, this.f8675u);
        E1.L(parcel, 5, this.f8676v);
        E1.K(parcel, 6, this.f8677w, i6);
        E1.L(parcel, 7, this.f8678x);
        E1.V(parcel, 8, 8);
        parcel.writeLong(this.f8679y);
        E1.L(parcel, 9, this.f8680z);
        E1.P(parcel, 10, this.f8668A);
        E1.L(parcel, 11, this.f8669B);
        E1.L(parcel, 12, this.f8670C);
        E1.T(parcel, R6);
    }
}
