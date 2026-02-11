package io.flutter.embedding.engine.systemchannels;

import A.d;
import android.os.Bundle;
import androidx.fragment.app.C0564w;
import io.flutter.Log;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.JSONMethodCodec;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.editing.TextEditingDelta;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class TextInputChannel {
    private static final String TAG = "TextInputChannel";
    public final MethodChannel channel;
    final MethodChannel.MethodCallHandler parsingMethodHandler;
    /* access modifiers changed from: private */
    public TextInputMethodHandler textInputMethodHandler;

    public static class Configuration {
        public final String actionLabel;
        public final boolean autocorrect;
        public final Autofill autofill;
        public final String[] contentCommitMimeTypes;
        public final boolean enableDeltaModel;
        public final boolean enableIMEPersonalizedLearning;
        public final boolean enableSuggestions;
        public final Configuration[] fields;
        public final Locale[] hintLocales;
        public final Integer inputAction;
        public final InputType inputType;
        public final boolean obscureText;
        public final TextCapitalization textCapitalization;

        public static class Autofill {
            public final TextEditState editState;
            public final String hintText;
            public final String[] hints;
            public final String uniqueIdentifier;

            public Autofill(String str, String[] strArr, String str2, TextEditState textEditState) {
                this.uniqueIdentifier = str;
                this.hints = strArr;
                this.hintText = str2;
                this.editState = textEditState;
            }

            public static Autofill fromJson(JSONObject jSONObject) {
                String str;
                String string = jSONObject.getString("uniqueIdentifier");
                JSONArray jSONArray = jSONObject.getJSONArray("hints");
                if (jSONObject.isNull("hintText")) {
                    str = null;
                } else {
                    str = jSONObject.getString("hintText");
                }
                JSONObject jSONObject2 = jSONObject.getJSONObject("editingValue");
                String[] strArr = new String[jSONArray.length()];
                for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                    strArr[i6] = translateAutofillHint(jSONArray.getString(i6));
                }
                return new Autofill(string, strArr, str, TextEditState.fromJson(jSONObject2));
            }

            /* JADX WARNING: Can't fix incorrect switch cases order */
            /* JADX WARNING: Code restructure failed: missing block: B:34:0x00a3, code lost:
                if (r0.equals("familyName") == false) goto L_0x002d;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String translateAutofillHint(java.lang.String r17) {
                /*
                    r0 = r17
                    java.lang.String r1 = "postalCode"
                    java.lang.String r2 = "postalAddress"
                    java.lang.String r3 = "password"
                    java.lang.String r4 = "newUsername"
                    java.lang.String r5 = "username"
                    java.lang.String r6 = "creditCardExpirationYear"
                    java.lang.String r7 = "creditCardExpirationDate"
                    java.lang.String r8 = "creditCardNumber"
                    java.lang.String r9 = "gender"
                    java.lang.String r10 = "creditCardExpirationDay"
                    java.lang.String r11 = "creditCardSecurityCode"
                    java.lang.String r12 = "newPassword"
                    java.lang.String r13 = "creditCardExpirationMonth"
                    int r14 = android.os.Build.VERSION.SDK_INT
                    r15 = 26
                    if (r14 >= r15) goto L_0x0023
                    return r0
                L_0x0023:
                    r0.getClass()
                    int r16 = r0.hashCode()
                    switch(r16) {
                        case -2058889126: goto L_0x01e3;
                        case -1917283616: goto L_0x01d7;
                        case -1844815832: goto L_0x01cd;
                        case -1825589953: goto L_0x01c1;
                        case -1821235109: goto L_0x01b7;
                        case -1757573738: goto L_0x01ad;
                        case -1682373820: goto L_0x01a3;
                        case -1658955742: goto L_0x0197;
                        case -1567118045: goto L_0x018a;
                        case -1476752575: goto L_0x017c;
                        case -1413737489: goto L_0x016e;
                        case -1377792129: goto L_0x0160;
                        case -1249512767: goto L_0x0154;
                        case -1186060294: goto L_0x0146;
                        case -1151034798: goto L_0x013a;
                        case -835992323: goto L_0x012c;
                        case -818219584: goto L_0x011e;
                        case -747304516: goto L_0x0110;
                        case -613980922: goto L_0x0104;
                        case -613352043: goto L_0x00f8;
                        case -549230602: goto L_0x00ea;
                        case -265713450: goto L_0x00de;
                        case 3373707: goto L_0x00d0;
                        case 96619420: goto L_0x00c2;
                        case 253202685: goto L_0x00b4;
                        case 588174851: goto L_0x00a6;
                        case 798554127: goto L_0x009d;
                        case 892233837: goto L_0x0090;
                        case 991032982: goto L_0x0085;
                        case 1069376125: goto L_0x0078;
                        case 1216985755: goto L_0x006d;
                        case 1469046696: goto L_0x0060;
                        case 1662667945: goto L_0x0055;
                        case 1921869058: goto L_0x0048;
                        case 2011152728: goto L_0x003d;
                        case 2011773919: goto L_0x0030;
                        default: goto L_0x002d;
                    }
                L_0x002d:
                    r15 = -1
                    goto L_0x01ee
                L_0x0030:
                    java.lang.String r15 = "birthdayDay"
                    boolean r15 = r0.equals(r15)
                    if (r15 != 0) goto L_0x0039
                    goto L_0x002d
                L_0x0039:
                    r15 = 35
                    goto L_0x01ee
                L_0x003d:
                    boolean r15 = r0.equals(r1)
                    if (r15 != 0) goto L_0x0044
                    goto L_0x002d
                L_0x0044:
                    r15 = 34
                    goto L_0x01ee
                L_0x0048:
                    java.lang.String r15 = "postalAddressExtended"
                    boolean r15 = r0.equals(r15)
                    if (r15 != 0) goto L_0x0051
                    goto L_0x002d
                L_0x0051:
                    r15 = 33
                    goto L_0x01ee
                L_0x0055:
                    boolean r15 = r0.equals(r2)
                    if (r15 != 0) goto L_0x005c
                    goto L_0x002d
                L_0x005c:
                    r15 = 32
                    goto L_0x01ee
                L_0x0060:
                    java.lang.String r15 = "givenName"
                    boolean r15 = r0.equals(r15)
                    if (r15 != 0) goto L_0x0069
                    goto L_0x002d
                L_0x0069:
                    r15 = 31
                    goto L_0x01ee
                L_0x006d:
                    boolean r15 = r0.equals(r3)
                    if (r15 != 0) goto L_0x0074
                    goto L_0x002d
                L_0x0074:
                    r15 = 30
                    goto L_0x01ee
                L_0x0078:
                    java.lang.String r15 = "birthday"
                    boolean r15 = r0.equals(r15)
                    if (r15 != 0) goto L_0x0081
                    goto L_0x002d
                L_0x0081:
                    r15 = 29
                    goto L_0x01ee
                L_0x0085:
                    boolean r15 = r0.equals(r4)
                    if (r15 != 0) goto L_0x008c
                    goto L_0x002d
                L_0x008c:
                    r15 = 28
                    goto L_0x01ee
                L_0x0090:
                    java.lang.String r15 = "telephoneNumber"
                    boolean r15 = r0.equals(r15)
                    if (r15 != 0) goto L_0x0099
                    goto L_0x002d
                L_0x0099:
                    r15 = 27
                    goto L_0x01ee
                L_0x009d:
                    java.lang.String r14 = "familyName"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x01ee
                    goto L_0x002d
                L_0x00a6:
                    java.lang.String r14 = "birthdayMonth"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x00b0
                    goto L_0x002d
                L_0x00b0:
                    r15 = 25
                    goto L_0x01ee
                L_0x00b4:
                    java.lang.String r14 = "addressState"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x00be
                    goto L_0x002d
                L_0x00be:
                    r15 = 24
                    goto L_0x01ee
                L_0x00c2:
                    java.lang.String r14 = "email"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x00cc
                    goto L_0x002d
                L_0x00cc:
                    r15 = 23
                    goto L_0x01ee
                L_0x00d0:
                    java.lang.String r14 = "name"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x00da
                    goto L_0x002d
                L_0x00da:
                    r15 = 22
                    goto L_0x01ee
                L_0x00de:
                    boolean r14 = r0.equals(r5)
                    if (r14 != 0) goto L_0x00e6
                    goto L_0x002d
                L_0x00e6:
                    r15 = 21
                    goto L_0x01ee
                L_0x00ea:
                    java.lang.String r14 = "telephoneNumberCountryCode"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x00f4
                    goto L_0x002d
                L_0x00f4:
                    r15 = 20
                    goto L_0x01ee
                L_0x00f8:
                    boolean r14 = r0.equals(r6)
                    if (r14 != 0) goto L_0x0100
                    goto L_0x002d
                L_0x0100:
                    r15 = 19
                    goto L_0x01ee
                L_0x0104:
                    boolean r14 = r0.equals(r7)
                    if (r14 != 0) goto L_0x010c
                    goto L_0x002d
                L_0x010c:
                    r15 = 18
                    goto L_0x01ee
                L_0x0110:
                    java.lang.String r14 = "nameSuffix"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x011a
                    goto L_0x002d
                L_0x011a:
                    r15 = 17
                    goto L_0x01ee
                L_0x011e:
                    java.lang.String r14 = "middleName"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x0128
                    goto L_0x002d
                L_0x0128:
                    r15 = 16
                    goto L_0x01ee
                L_0x012c:
                    java.lang.String r14 = "namePrefix"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x0136
                    goto L_0x002d
                L_0x0136:
                    r15 = 15
                    goto L_0x01ee
                L_0x013a:
                    boolean r14 = r0.equals(r8)
                    if (r14 != 0) goto L_0x0142
                    goto L_0x002d
                L_0x0142:
                    r15 = 14
                    goto L_0x01ee
                L_0x0146:
                    java.lang.String r14 = "postalAddressExtendedPostalCode"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x0150
                    goto L_0x002d
                L_0x0150:
                    r15 = 13
                    goto L_0x01ee
                L_0x0154:
                    boolean r14 = r0.equals(r9)
                    if (r14 != 0) goto L_0x015c
                    goto L_0x002d
                L_0x015c:
                    r15 = 12
                    goto L_0x01ee
                L_0x0160:
                    java.lang.String r14 = "addressCity"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x016a
                    goto L_0x002d
                L_0x016a:
                    r15 = 11
                    goto L_0x01ee
                L_0x016e:
                    java.lang.String r14 = "middleInitial"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x0178
                    goto L_0x002d
                L_0x0178:
                    r15 = 10
                    goto L_0x01ee
                L_0x017c:
                    java.lang.String r14 = "countryName"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x0186
                    goto L_0x002d
                L_0x0186:
                    r15 = 9
                    goto L_0x01ee
                L_0x018a:
                    java.lang.String r14 = "telephoneNumberDevice"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x0194
                    goto L_0x002d
                L_0x0194:
                    r15 = 8
                    goto L_0x01ee
                L_0x0197:
                    java.lang.String r14 = "fullStreetAddress"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x01a1
                    goto L_0x002d
                L_0x01a1:
                    r15 = 7
                    goto L_0x01ee
                L_0x01a3:
                    boolean r14 = r0.equals(r10)
                    if (r14 != 0) goto L_0x01ab
                    goto L_0x002d
                L_0x01ab:
                    r15 = 6
                    goto L_0x01ee
                L_0x01ad:
                    boolean r14 = r0.equals(r11)
                    if (r14 != 0) goto L_0x01b5
                    goto L_0x002d
                L_0x01b5:
                    r15 = 5
                    goto L_0x01ee
                L_0x01b7:
                    boolean r14 = r0.equals(r12)
                    if (r14 != 0) goto L_0x01bf
                    goto L_0x002d
                L_0x01bf:
                    r15 = 4
                    goto L_0x01ee
                L_0x01c1:
                    java.lang.String r14 = "telephoneNumberNational"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x01cb
                    goto L_0x002d
                L_0x01cb:
                    r15 = 3
                    goto L_0x01ee
                L_0x01cd:
                    boolean r14 = r0.equals(r13)
                    if (r14 != 0) goto L_0x01d5
                    goto L_0x002d
                L_0x01d5:
                    r15 = 2
                    goto L_0x01ee
                L_0x01d7:
                    java.lang.String r14 = "oneTimeCode"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x01e1
                    goto L_0x002d
                L_0x01e1:
                    r15 = 1
                    goto L_0x01ee
                L_0x01e3:
                    java.lang.String r14 = "birthdayYear"
                    boolean r14 = r0.equals(r14)
                    if (r14 != 0) goto L_0x01ed
                    goto L_0x002d
                L_0x01ed:
                    r15 = 0
                L_0x01ee:
                    switch(r15) {
                        case 0: goto L_0x0241;
                        case 1: goto L_0x023e;
                        case 2: goto L_0x023d;
                        case 3: goto L_0x023a;
                        case 4: goto L_0x0239;
                        case 5: goto L_0x0238;
                        case 6: goto L_0x0237;
                        case 7: goto L_0x0234;
                        case 8: goto L_0x0231;
                        case 9: goto L_0x022e;
                        case 10: goto L_0x022b;
                        case 11: goto L_0x0228;
                        case 12: goto L_0x0227;
                        case 13: goto L_0x0224;
                        case 14: goto L_0x0223;
                        case 15: goto L_0x0220;
                        case 16: goto L_0x021d;
                        case 17: goto L_0x021a;
                        case 18: goto L_0x0219;
                        case 19: goto L_0x0218;
                        case 20: goto L_0x0215;
                        case 21: goto L_0x0214;
                        case 22: goto L_0x0211;
                        case 23: goto L_0x020e;
                        case 24: goto L_0x020b;
                        case 25: goto L_0x0208;
                        case 26: goto L_0x0205;
                        case 27: goto L_0x0202;
                        case 28: goto L_0x0201;
                        case 29: goto L_0x01fe;
                        case 30: goto L_0x01fd;
                        case 31: goto L_0x01fa;
                        case 32: goto L_0x01f9;
                        case 33: goto L_0x01f6;
                        case 34: goto L_0x01f5;
                        case 35: goto L_0x01f2;
                        default: goto L_0x01f1;
                    }
                L_0x01f1:
                    return r0
                L_0x01f2:
                    java.lang.String r0 = "birthDateDay"
                    return r0
                L_0x01f5:
                    return r1
                L_0x01f6:
                    java.lang.String r0 = "extendedAddress"
                    return r0
                L_0x01f9:
                    return r2
                L_0x01fa:
                    java.lang.String r0 = "personGivenName"
                    return r0
                L_0x01fd:
                    return r3
                L_0x01fe:
                    java.lang.String r0 = "birthDateFull"
                    return r0
                L_0x0201:
                    return r4
                L_0x0202:
                    java.lang.String r0 = "phoneNumber"
                    return r0
                L_0x0205:
                    java.lang.String r0 = "personFamilyName"
                    return r0
                L_0x0208:
                    java.lang.String r0 = "birthDateMonth"
                    return r0
                L_0x020b:
                    java.lang.String r0 = "addressRegion"
                    return r0
                L_0x020e:
                    java.lang.String r0 = "emailAddress"
                    return r0
                L_0x0211:
                    java.lang.String r0 = "personName"
                    return r0
                L_0x0214:
                    return r5
                L_0x0215:
                    java.lang.String r0 = "phoneCountryCode"
                    return r0
                L_0x0218:
                    return r6
                L_0x0219:
                    return r7
                L_0x021a:
                    java.lang.String r0 = "personNameSuffix"
                    return r0
                L_0x021d:
                    java.lang.String r0 = "personMiddleName"
                    return r0
                L_0x0220:
                    java.lang.String r0 = "personNamePrefix"
                    return r0
                L_0x0223:
                    return r8
                L_0x0224:
                    java.lang.String r0 = "extendedPostalCode"
                    return r0
                L_0x0227:
                    return r9
                L_0x0228:
                    java.lang.String r0 = "addressLocality"
                    return r0
                L_0x022b:
                    java.lang.String r0 = "personMiddleInitial"
                    return r0
                L_0x022e:
                    java.lang.String r0 = "addressCountry"
                    return r0
                L_0x0231:
                    java.lang.String r0 = "phoneNumberDevice"
                    return r0
                L_0x0234:
                    java.lang.String r0 = "streetAddress"
                    return r0
                L_0x0237:
                    return r10
                L_0x0238:
                    return r11
                L_0x0239:
                    return r12
                L_0x023a:
                    java.lang.String r0 = "phoneNational"
                    return r0
                L_0x023d:
                    return r13
                L_0x023e:
                    java.lang.String r0 = "smsOTPCode"
                    return r0
                L_0x0241:
                    java.lang.String r0 = "birthDateYear"
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.systemchannels.TextInputChannel.Configuration.Autofill.translateAutofillHint(java.lang.String):java.lang.String");
            }
        }

        public Configuration(boolean z3, boolean z6, boolean z7, boolean z8, boolean z9, TextCapitalization textCapitalization2, InputType inputType2, Integer num, String str, Autofill autofill2, String[] strArr, Configuration[] configurationArr, Locale[] localeArr) {
            this.obscureText = z3;
            this.autocorrect = z6;
            this.enableSuggestions = z7;
            this.enableIMEPersonalizedLearning = z8;
            this.enableDeltaModel = z9;
            this.textCapitalization = textCapitalization2;
            this.inputType = inputType2;
            this.inputAction = num;
            this.actionLabel = str;
            this.autofill = autofill2;
            this.contentCommitMimeTypes = strArr;
            this.fields = configurationArr;
            this.hintLocales = localeArr;
        }

        public static Configuration fromJson(JSONObject jSONObject) {
            Configuration[] configurationArr;
            JSONArray jSONArray;
            Locale[] localeArr;
            String str;
            JSONObject jSONObject2 = jSONObject;
            String string = jSONObject2.getString("inputAction");
            if (string != null) {
                Autofill autofill2 = null;
                if (!jSONObject2.isNull("fields")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("fields");
                    int length = jSONArray2.length();
                    Configuration[] configurationArr2 = new Configuration[length];
                    for (int i6 = 0; i6 < length; i6++) {
                        configurationArr2[i6] = fromJson(jSONArray2.getJSONObject(i6));
                    }
                    configurationArr = configurationArr2;
                } else {
                    configurationArr = null;
                }
                Integer inputActionFromTextInputAction = inputActionFromTextInputAction(string);
                ArrayList arrayList = new ArrayList();
                if (jSONObject2.isNull("contentCommitMimeTypes")) {
                    jSONArray = null;
                } else {
                    jSONArray = jSONObject2.getJSONArray("contentCommitMimeTypes");
                }
                if (jSONArray != null) {
                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                        arrayList.add(jSONArray.optString(i7));
                    }
                }
                if (!jSONObject2.isNull("hintLocales")) {
                    JSONArray jSONArray3 = jSONObject2.getJSONArray("hintLocales");
                    Locale[] localeArr2 = new Locale[jSONArray3.length()];
                    for (int i8 = 0; i8 < jSONArray3.length(); i8++) {
                        localeArr2[i8] = Locale.forLanguageTag(jSONArray3.optString(i8));
                    }
                    localeArr = localeArr2;
                } else {
                    localeArr = null;
                }
                boolean optBoolean = jSONObject2.optBoolean("obscureText");
                boolean optBoolean2 = jSONObject2.optBoolean("autocorrect", true);
                boolean optBoolean3 = jSONObject2.optBoolean("enableSuggestions");
                boolean optBoolean4 = jSONObject2.optBoolean("enableIMEPersonalizedLearning");
                boolean optBoolean5 = jSONObject2.optBoolean("enableDeltaModel");
                TextCapitalization fromValue = TextCapitalization.fromValue(jSONObject2.getString("textCapitalization"));
                InputType fromJson = InputType.fromJson(jSONObject2.getJSONObject("inputType"));
                if (jSONObject2.isNull("actionLabel")) {
                    str = null;
                } else {
                    str = jSONObject2.getString("actionLabel");
                }
                if (!jSONObject2.isNull("autofill")) {
                    autofill2 = Autofill.fromJson(jSONObject2.getJSONObject("autofill"));
                }
                return new Configuration(optBoolean, optBoolean2, optBoolean3, optBoolean4, optBoolean5, fromValue, fromJson, inputActionFromTextInputAction, str, autofill2, (String[]) arrayList.toArray(new String[arrayList.size()]), configurationArr, localeArr);
            }
            throw new JSONException("Configuration JSON missing 'inputAction' property.");
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0073, code lost:
            if (r12.equals("TextInputAction.done") == false) goto L_0x001b;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.Integer inputActionFromTextInputAction(java.lang.String r12) {
            /*
                r0 = 7
                r1 = 6
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r12.getClass()
                r6 = 1
                java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
                r8 = 0
                java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
                r10 = -1
                int r11 = r12.hashCode()
                switch(r11) {
                    case -810971940: goto L_0x0076;
                    case -737377923: goto L_0x006d;
                    case -737089298: goto L_0x0062;
                    case -737080013: goto L_0x0057;
                    case -736940669: goto L_0x004c;
                    case 469250275: goto L_0x0041;
                    case 1241689507: goto L_0x0036;
                    case 1539450297: goto L_0x002b;
                    case 2110497650: goto L_0x001e;
                    default: goto L_0x001b;
                }
            L_0x001b:
                r6 = r10
                goto L_0x0080
            L_0x001e:
                java.lang.String r6 = "TextInputAction.previous"
                boolean r12 = r12.equals(r6)
                if (r12 != 0) goto L_0x0027
                goto L_0x001b
            L_0x0027:
                r6 = 8
                goto L_0x0080
            L_0x002b:
                java.lang.String r6 = "TextInputAction.newline"
                boolean r12 = r12.equals(r6)
                if (r12 != 0) goto L_0x0034
                goto L_0x001b
            L_0x0034:
                r6 = r0
                goto L_0x0080
            L_0x0036:
                java.lang.String r6 = "TextInputAction.go"
                boolean r12 = r12.equals(r6)
                if (r12 != 0) goto L_0x003f
                goto L_0x001b
            L_0x003f:
                r6 = r1
                goto L_0x0080
            L_0x0041:
                java.lang.String r6 = "TextInputAction.search"
                boolean r12 = r12.equals(r6)
                if (r12 != 0) goto L_0x004a
                goto L_0x001b
            L_0x004a:
                r6 = r2
                goto L_0x0080
            L_0x004c:
                java.lang.String r6 = "TextInputAction.send"
                boolean r12 = r12.equals(r6)
                if (r12 != 0) goto L_0x0055
                goto L_0x001b
            L_0x0055:
                r6 = r3
                goto L_0x0080
            L_0x0057:
                java.lang.String r6 = "TextInputAction.none"
                boolean r12 = r12.equals(r6)
                if (r12 != 0) goto L_0x0060
                goto L_0x001b
            L_0x0060:
                r6 = r4
                goto L_0x0080
            L_0x0062:
                java.lang.String r6 = "TextInputAction.next"
                boolean r12 = r12.equals(r6)
                if (r12 != 0) goto L_0x006b
                goto L_0x001b
            L_0x006b:
                r6 = r5
                goto L_0x0080
            L_0x006d:
                java.lang.String r8 = "TextInputAction.done"
                boolean r12 = r12.equals(r8)
                if (r12 != 0) goto L_0x0080
                goto L_0x001b
            L_0x0076:
                java.lang.String r6 = "TextInputAction.unspecified"
                boolean r12 = r12.equals(r6)
                if (r12 != 0) goto L_0x007f
                goto L_0x001b
            L_0x007f:
                r6 = r8
            L_0x0080:
                switch(r6) {
                    case 0: goto L_0x00a4;
                    case 1: goto L_0x009f;
                    case 2: goto L_0x009a;
                    case 3: goto L_0x0099;
                    case 4: goto L_0x0094;
                    case 5: goto L_0x008f;
                    case 6: goto L_0x008a;
                    case 7: goto L_0x0089;
                    case 8: goto L_0x0084;
                    default: goto L_0x0083;
                }
            L_0x0083:
                return r9
            L_0x0084:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
                return r12
            L_0x0089:
                return r7
            L_0x008a:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r5)
                return r12
            L_0x008f:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
                return r12
            L_0x0094:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
                return r12
            L_0x0099:
                return r7
            L_0x009a:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
                return r12
            L_0x009f:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
                return r12
            L_0x00a4:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.systemchannels.TextInputChannel.Configuration.inputActionFromTextInputAction(java.lang.String):java.lang.Integer");
        }
    }

    public static class InputType {
        public final boolean isDecimal;
        public final boolean isSigned;
        public final TextInputType type;

        public InputType(TextInputType textInputType, boolean z3, boolean z6) {
            this.type = textInputType;
            this.isSigned = z3;
            this.isDecimal = z6;
        }

        public static InputType fromJson(JSONObject jSONObject) {
            return new InputType(TextInputType.fromValue(jSONObject.getString(Constants.NAME)), jSONObject.optBoolean("signed", false), jSONObject.optBoolean("decimal", false));
        }
    }

    public enum TextCapitalization {
        CHARACTERS("TextCapitalization.characters"),
        WORDS("TextCapitalization.words"),
        SENTENCES("TextCapitalization.sentences"),
        NONE("TextCapitalization.none");
        
        private final String encodedName;

        private TextCapitalization(String str) {
            this.encodedName = str;
        }

        public static TextCapitalization fromValue(String str) {
            for (TextCapitalization textCapitalization : values()) {
                if (textCapitalization.encodedName.equals(str)) {
                    return textCapitalization;
                }
            }
            throw new NoSuchFieldException(d.j("No such TextCapitalization: ", str));
        }
    }

    public static class TextEditState {
        public final int composingEnd;
        public final int composingStart;
        public final int selectionEnd;
        public final int selectionStart;
        public final String text;

        public TextEditState(String str, int i6, int i7, int i8, int i9) {
            if (!(i6 == -1 && i7 == -1) && (i6 < 0 || i7 < 0)) {
                throw new IndexOutOfBoundsException("invalid selection: (" + String.valueOf(i6) + ", " + String.valueOf(i7) + ")");
            } else if (!(i8 == -1 && i9 == -1) && (i8 < 0 || i8 > i9)) {
                throw new IndexOutOfBoundsException("invalid composing range: (" + String.valueOf(i8) + ", " + String.valueOf(i9) + ")");
            } else if (i9 > str.length()) {
                throw new IndexOutOfBoundsException("invalid composing start: " + String.valueOf(i8));
            } else if (i6 > str.length()) {
                throw new IndexOutOfBoundsException("invalid selection start: " + String.valueOf(i6));
            } else if (i7 <= str.length()) {
                this.text = str;
                this.selectionStart = i6;
                this.selectionEnd = i7;
                this.composingStart = i8;
                this.composingEnd = i9;
            } else {
                throw new IndexOutOfBoundsException("invalid selection end: " + String.valueOf(i7));
            }
        }

        public static TextEditState fromJson(JSONObject jSONObject) {
            return new TextEditState(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
        }

        public boolean hasComposing() {
            int i6 = this.composingStart;
            if (i6 < 0 || this.composingEnd <= i6) {
                return false;
            }
            return true;
        }

        public boolean hasSelection() {
            if (this.selectionStart >= 0) {
                return true;
            }
            return false;
        }
    }

    public interface TextInputMethodHandler {
        void clearClient();

        void finishAutofillContext(boolean z3);

        void hide();

        void requestAutofill();

        void sendAppPrivateCommand(String str, Bundle bundle);

        void setClient(int i6, Configuration configuration);

        void setEditableSizeAndTransform(double d6, double d7, double[] dArr);

        void setEditingState(TextEditState textEditState);

        void setPlatformViewClient(int i6, boolean z3);

        void show();
    }

    public enum TextInputType {
        TEXT("TextInputType.text"),
        DATETIME("TextInputType.datetime"),
        NAME("TextInputType.name"),
        POSTAL_ADDRESS("TextInputType.address"),
        NUMBER("TextInputType.number"),
        PHONE("TextInputType.phone"),
        MULTILINE("TextInputType.multiline"),
        EMAIL_ADDRESS("TextInputType.emailAddress"),
        URL("TextInputType.url"),
        VISIBLE_PASSWORD("TextInputType.visiblePassword"),
        NONE("TextInputType.none"),
        WEB_SEARCH("TextInputType.webSearch"),
        TWITTER("TextInputType.twitter");
        
        private final String encodedName;

        private TextInputType(String str) {
            this.encodedName = str;
        }

        public static TextInputType fromValue(String str) {
            for (TextInputType textInputType : values()) {
                if (textInputType.encodedName.equals(str)) {
                    return textInputType;
                }
            }
            throw new NoSuchFieldException(d.j("No such TextInputType: ", str));
        }
    }

    public TextInputChannel(DartExecutor dartExecutor) {
        AnonymousClass1 r02 = new MethodChannel.MethodCallHandler() {
            public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                Bundle bundle;
                MethodCall methodCall2 = methodCall;
                MethodChannel.Result result2 = result;
                if (TextInputChannel.this.textInputMethodHandler != null) {
                    String str = methodCall2.method;
                    Object obj = methodCall2.arguments;
                    Log.v(TextInputChannel.TAG, "Received '" + str + "' message.");
                    str.getClass();
                    char c2 = 65535;
                    switch (str.hashCode()) {
                        case -1779068172:
                            if (str.equals("TextInput.setPlatformViewClient")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case -1015421462:
                            if (str.equals("TextInput.setEditingState")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case -37561188:
                            if (str.equals("TextInput.setClient")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 270476819:
                            if (str.equals("TextInput.hide")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 270803918:
                            if (str.equals("TextInput.show")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 649192816:
                            if (str.equals("TextInput.sendAppPrivateCommand")) {
                                c2 = 5;
                                break;
                            }
                            break;
                        case 1204752139:
                            if (str.equals("TextInput.setEditableSizeAndTransform")) {
                                c2 = 6;
                                break;
                            }
                            break;
                        case 1727570905:
                            if (str.equals("TextInput.finishAutofillContext")) {
                                c2 = 7;
                                break;
                            }
                            break;
                        case 1904427655:
                            if (str.equals("TextInput.clearClient")) {
                                c2 = 8;
                                break;
                            }
                            break;
                        case 2113369584:
                            if (str.equals("TextInput.requestAutofill")) {
                                c2 = 9;
                                break;
                            }
                            break;
                    }
                    switch (c2) {
                        case 0:
                            try {
                                JSONObject jSONObject = (JSONObject) obj;
                                TextInputChannel.this.textInputMethodHandler.setPlatformViewClient(jSONObject.getInt("platformViewId"), jSONObject.optBoolean("usesVirtualDisplay", false));
                                result2.success((Object) null);
                                return;
                            } catch (JSONException e4) {
                                result2.error("error", e4.getMessage(), (Object) null);
                                return;
                            }
                        case 1:
                            try {
                                TextInputChannel.this.textInputMethodHandler.setEditingState(TextEditState.fromJson((JSONObject) obj));
                                result2.success((Object) null);
                                return;
                            } catch (JSONException e6) {
                                result2.error("error", e6.getMessage(), (Object) null);
                                return;
                            }
                        case 2:
                            try {
                                JSONArray jSONArray = (JSONArray) obj;
                                TextInputChannel.this.textInputMethodHandler.setClient(jSONArray.getInt(0), Configuration.fromJson(jSONArray.getJSONObject(1)));
                                result2.success((Object) null);
                                return;
                            } catch (NoSuchFieldException | JSONException e7) {
                                result2.error("error", e7.getMessage(), (Object) null);
                                return;
                            }
                        case 3:
                            TextInputChannel.this.textInputMethodHandler.hide();
                            result2.success((Object) null);
                            return;
                        case 4:
                            TextInputChannel.this.textInputMethodHandler.show();
                            result2.success((Object) null);
                            return;
                        case 5:
                            try {
                                JSONObject jSONObject2 = (JSONObject) obj;
                                String string = jSONObject2.getString("action");
                                String string2 = jSONObject2.getString("data");
                                if (string2 == null || string2.isEmpty()) {
                                    bundle = null;
                                } else {
                                    bundle = new Bundle();
                                    bundle.putString("data", string2);
                                }
                                TextInputChannel.this.textInputMethodHandler.sendAppPrivateCommand(string, bundle);
                                result2.success((Object) null);
                                return;
                            } catch (JSONException e8) {
                                result2.error("error", e8.getMessage(), (Object) null);
                                return;
                            }
                        case 6:
                            try {
                                JSONObject jSONObject3 = (JSONObject) obj;
                                double d6 = jSONObject3.getDouble("width");
                                double d7 = jSONObject3.getDouble("height");
                                JSONArray jSONArray2 = jSONObject3.getJSONArray("transform");
                                double[] dArr = new double[16];
                                for (int i6 = 0; i6 < 16; i6++) {
                                    dArr[i6] = jSONArray2.getDouble(i6);
                                }
                                TextInputChannel.this.textInputMethodHandler.setEditableSizeAndTransform(d6, d7, dArr);
                                result2.success((Object) null);
                                return;
                            } catch (JSONException e9) {
                                result2.error("error", e9.getMessage(), (Object) null);
                                return;
                            }
                        case 7:
                            TextInputChannel.this.textInputMethodHandler.finishAutofillContext(((Boolean) obj).booleanValue());
                            result2.success((Object) null);
                            return;
                        case 8:
                            TextInputChannel.this.textInputMethodHandler.clearClient();
                            result2.success((Object) null);
                            return;
                        case 9:
                            TextInputChannel.this.textInputMethodHandler.requestAutofill();
                            result2.success((Object) null);
                            return;
                        default:
                            result2.notImplemented();
                            return;
                    }
                }
            }
        };
        this.parsingMethodHandler = r02;
        MethodChannel methodChannel = new MethodChannel(dartExecutor, "flutter/textinput", JSONMethodCodec.INSTANCE);
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(r02);
    }

    private static HashMap<Object, Object> createEditingDeltaJSON(ArrayList<TextEditingDelta> arrayList) {
        HashMap<Object, Object> hashMap = new HashMap<>();
        JSONArray jSONArray = new JSONArray();
        Iterator<TextEditingDelta> it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().toJSON());
        }
        hashMap.put("deltas", jSONArray);
        return hashMap;
    }

    private static HashMap<Object, Object> createEditingStateJSON(String str, int i6, int i7, int i8, int i9) {
        HashMap<Object, Object> hashMap = new HashMap<>();
        hashMap.put("text", str);
        C0564w.p(i6, hashMap, "selectionBase", i7, "selectionExtent");
        C0564w.p(i8, hashMap, "composingBase", i9, "composingExtent");
        return hashMap;
    }

    public void commitContent(int i6, Map<String, Object> map) {
        Log.v(TAG, "Sending 'commitContent' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(new Object[]{Integer.valueOf(i6), "TextInputAction.commitContent", map}));
    }

    public void done(int i6) {
        Log.v(TAG, "Sending 'done' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(new Serializable[]{Integer.valueOf(i6), "TextInputAction.done"}));
    }

    public void go(int i6) {
        Log.v(TAG, "Sending 'go' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(new Serializable[]{Integer.valueOf(i6), "TextInputAction.go"}));
    }

    public void newline(int i6) {
        Log.v(TAG, "Sending 'newline' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(new Serializable[]{Integer.valueOf(i6), "TextInputAction.newline"}));
    }

    public void next(int i6) {
        Log.v(TAG, "Sending 'next' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(new Serializable[]{Integer.valueOf(i6), "TextInputAction.next"}));
    }

    public void performPrivateCommand(int i6, String str, Bundle bundle) {
        HashMap hashMap = new HashMap();
        hashMap.put("action", str);
        if (bundle != null) {
            HashMap hashMap2 = new HashMap();
            for (String next : bundle.keySet()) {
                Object obj = bundle.get(next);
                if (obj instanceof byte[]) {
                    hashMap2.put(next, bundle.getByteArray(next));
                } else if (obj instanceof Byte) {
                    hashMap2.put(next, Byte.valueOf(bundle.getByte(next)));
                } else if (obj instanceof char[]) {
                    hashMap2.put(next, bundle.getCharArray(next));
                } else if (obj instanceof Character) {
                    hashMap2.put(next, Character.valueOf(bundle.getChar(next)));
                } else if (obj instanceof CharSequence[]) {
                    hashMap2.put(next, bundle.getCharSequenceArray(next));
                } else if (obj instanceof CharSequence) {
                    hashMap2.put(next, bundle.getCharSequence(next));
                } else if (obj instanceof float[]) {
                    hashMap2.put(next, bundle.getFloatArray(next));
                } else if (obj instanceof Float) {
                    hashMap2.put(next, Float.valueOf(bundle.getFloat(next)));
                }
            }
            hashMap.put("data", hashMap2);
        }
        this.channel.invokeMethod("TextInputClient.performPrivateCommand", Arrays.asList(new Serializable[]{Integer.valueOf(i6), hashMap}));
    }

    public void previous(int i6) {
        Log.v(TAG, "Sending 'previous' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(new Serializable[]{Integer.valueOf(i6), "TextInputAction.previous"}));
    }

    public void requestExistingInputState() {
        this.channel.invokeMethod("TextInputClient.requestExistingInputState", (Object) null);
    }

    public void search(int i6) {
        Log.v(TAG, "Sending 'search' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(new Serializable[]{Integer.valueOf(i6), "TextInputAction.search"}));
    }

    public void send(int i6) {
        Log.v(TAG, "Sending 'send' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(new Serializable[]{Integer.valueOf(i6), "TextInputAction.send"}));
    }

    public void setTextInputMethodHandler(TextInputMethodHandler textInputMethodHandler2) {
        this.textInputMethodHandler = textInputMethodHandler2;
    }

    public void unspecifiedAction(int i6) {
        Log.v(TAG, "Sending 'unspecified' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(new Serializable[]{Integer.valueOf(i6), "TextInputAction.unspecified"}));
    }

    public void updateEditingState(int i6, String str, int i7, int i8, int i9, int i10) {
        Log.v(TAG, "Sending message to update editing state: \nText: " + str + "\nSelection start: " + i7 + "\nSelection end: " + i8 + "\nComposing start: " + i9 + "\nComposing end: " + i10);
        HashMap<Object, Object> createEditingStateJSON = createEditingStateJSON(str, i7, i8, i9, i10);
        this.channel.invokeMethod("TextInputClient.updateEditingState", Arrays.asList(new Serializable[]{Integer.valueOf(i6), createEditingStateJSON}));
    }

    public void updateEditingStateWithDeltas(int i6, ArrayList<TextEditingDelta> arrayList) {
        Log.v(TAG, "Sending message to update editing state with deltas: \nNumber of deltas: " + arrayList.size());
        HashMap<Object, Object> createEditingDeltaJSON = createEditingDeltaJSON(arrayList);
        this.channel.invokeMethod("TextInputClient.updateEditingStateWithDeltas", Arrays.asList(new Serializable[]{Integer.valueOf(i6), createEditingDeltaJSON}));
    }

    public void updateEditingStateWithTag(int i6, HashMap<String, TextEditState> hashMap) {
        Log.v(TAG, "Sending message to update editing state for " + String.valueOf(hashMap.size()) + " field(s).");
        HashMap hashMap2 = new HashMap();
        for (Map.Entry next : hashMap.entrySet()) {
            TextEditState textEditState = (TextEditState) next.getValue();
            hashMap2.put((String) next.getKey(), createEditingStateJSON(textEditState.text, textEditState.selectionStart, textEditState.selectionEnd, -1, -1));
        }
        this.channel.invokeMethod("TextInputClient.updateEditingStateWithTag", Arrays.asList(new Serializable[]{Integer.valueOf(i6), hashMap2}));
    }
}
