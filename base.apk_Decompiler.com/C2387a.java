package l1;

import C.C0092b;
import D.c;
import D.f;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import io.flutter.Build;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import n.C2477s;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: l1.a  reason: case insensitive filesystem */
public class C2387a implements MethodChannel.MethodCallHandler, FlutterPlugin, ActivityAware, PluginRegistry.RequestPermissionsResultListener, PluginRegistry.ActivityResultListener {

    /* renamed from: r  reason: collision with root package name */
    public FlutterPlugin.FlutterPluginBinding f20392r;

    /* renamed from: s  reason: collision with root package name */
    public Context f20393s;

    /* renamed from: t  reason: collision with root package name */
    public Activity f20394t;

    /* renamed from: u  reason: collision with root package name */
    public MethodChannel f20395u;

    /* renamed from: v  reason: collision with root package name */
    public MethodChannel.Result f20396v;

    /* renamed from: w  reason: collision with root package name */
    public String f20397w;

    /* renamed from: x  reason: collision with root package name */
    public String f20398x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f20399y = false;

    public final boolean a(String str) {
        if (c.a(this.f20394t, str) == 0) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        if (this.f20397w == null) {
            c(-4, "the file path cannot be null");
            return false;
        } else if (new File(this.f20397w).exists()) {
            return true;
        } else {
            c(-2, "the " + this.f20397w + " file does not exists");
            return false;
        }
    }

    public final void c(int i6, String str) {
        if (this.f20396v != null && !this.f20399y) {
            HashMap hashMap = new HashMap();
            hashMap.put("type", Integer.valueOf(i6));
            hashMap.put(Constants.MESSAGE, str);
            MethodChannel.Result result = this.f20396v;
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry entry : hashMap.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (JSONException e4) {
                e4.printStackTrace();
            }
            result.success(jSONObject.toString());
            this.f20399y = true;
        }
    }

    public final void d() {
        String str;
        int i6;
        if (b()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            if ("application/vnd.android.package-archive".equals(this.f20398x)) {
                intent.setFlags(268435456);
            } else {
                intent.setFlags(536870912);
            }
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addFlags(1);
            intent.setDataAndType(f.getUriForFile(this.f20393s, C2477s.d(this.f20393s.getPackageName(), ".fileProvider.com.crazecoder.openfile"), new File(this.f20397w)), this.f20398x);
            try {
                this.f20394t.startActivity(intent);
                i6 = 0;
                str = "done";
            } catch (ActivityNotFoundException unused) {
                i6 = -1;
                str = "No APP found to open this file。";
            } catch (Exception unused2) {
                i6 = -4;
                str = "File opened incorrectly。";
            }
            c(i6, str);
        }
    }

    public final boolean onActivityResult(int i6, int i7, Intent intent) {
        if (i6 != 18) {
            return false;
        }
        d();
        return false;
    }

    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f20394t = activityPluginBinding.getActivity();
        activityPluginBinding.addRequestPermissionsResultListener(this);
        activityPluginBinding.addActivityResultListener(this);
    }

    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f20392r = flutterPluginBinding;
        this.f20393s = flutterPluginBinding.getApplicationContext();
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding2 = this.f20392r;
        if (flutterPluginBinding2 != null) {
            MethodChannel methodChannel = new MethodChannel(flutterPluginBinding2.getBinaryMessenger(), "open_file");
            this.f20395u = methodChannel;
            methodChannel.setMethodCallHandler(this);
        }
    }

    public final void onDetachedFromActivity() {
        MethodChannel methodChannel = this.f20395u;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
            this.f20395u = null;
        }
        this.f20394t = null;
    }

    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = this.f20395u;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
            this.f20395u = null;
        }
        this.f20392r = null;
    }

    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        MethodCall methodCall2 = methodCall;
        this.f20399y = false;
        if (methodCall2.method.equals("open_file")) {
            this.f20396v = result;
            this.f20397w = (String) methodCall2.argument("file_path");
            if (!methodCall2.hasArgument("type") || methodCall2.argument("type") == null) {
                String[] split = this.f20397w.split("\\.");
                String lowerCase = split[split.length - 1].toLowerCase();
                lowerCase.getClass();
                String str = "audio/x-mpeg";
                char c2 = 65535;
                switch (lowerCase.hashCode()) {
                    case -1137141488:
                        if (lowerCase.equals("torrent")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case 99:
                        if (lowerCase.equals("c")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case 104:
                        if (lowerCase.equals("h")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 122:
                        if (lowerCase.equals("z")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 3315:
                        if (lowerCase.equals("gz")) {
                            c2 = 4;
                            break;
                        }
                        break;
                    case 3401:
                        if (lowerCase.equals("js")) {
                            c2 = 5;
                            break;
                        }
                        break;
                    case 3633:
                        if (lowerCase.equals("rc")) {
                            c2 = 6;
                            break;
                        }
                        break;
                    case 3669:
                        if (lowerCase.equals("sh")) {
                            c2 = 7;
                            break;
                        }
                        break;
                    case 52316:
                        if (lowerCase.equals("3gp")) {
                            c2 = 8;
                            break;
                        }
                        break;
                    case 96796:
                        if (lowerCase.equals("apk")) {
                            c2 = 9;
                            break;
                        }
                        break;
                    case 96884:
                        if (lowerCase.equals("asf")) {
                            c2 = 10;
                            break;
                        }
                        break;
                    case 96980:
                        if (lowerCase.equals("avi")) {
                            c2 = 11;
                            break;
                        }
                        break;
                    case 97543:
                        if (lowerCase.equals("bin")) {
                            c2 = 12;
                            break;
                        }
                        break;
                    case 97669:
                        if (lowerCase.equals("bmp")) {
                            c2 = 13;
                            break;
                        }
                        break;
                    case 98723:
                        if (lowerCase.equals("cpp")) {
                            c2 = 14;
                            break;
                        }
                        break;
                    case 98822:
                        if (lowerCase.equals("csv")) {
                            c2 = 15;
                            break;
                        }
                        break;
                    case 99640:
                        if (lowerCase.equals("doc")) {
                            c2 = 16;
                            break;
                        }
                        break;
                    case 100882:
                        if (lowerCase.equals("exe")) {
                            c2 = 17;
                            break;
                        }
                        break;
                    case 102340:
                        if (lowerCase.equals("gif")) {
                            c2 = 18;
                            break;
                        }
                        break;
                    case 102575:
                        if (lowerCase.equals("gpx")) {
                            c2 = 19;
                            break;
                        }
                        break;
                    case 103649:
                        if (lowerCase.equals("htm")) {
                            c2 = 20;
                            break;
                        }
                        break;
                    case 104987:
                        if (lowerCase.equals("jar")) {
                            c2 = 21;
                            break;
                        }
                        break;
                    case 105441:
                        if (lowerCase.equals("jpg")) {
                            c2 = 22;
                            break;
                        }
                        break;
                    case 106314:
                        if (lowerCase.equals("kml")) {
                            c2 = 23;
                            break;
                        }
                        break;
                    case 106447:
                        if (lowerCase.equals("m3u")) {
                            c2 = 24;
                            break;
                        }
                        break;
                    case 106458:
                        if (lowerCase.equals("m4a")) {
                            c2 = 25;
                            break;
                        }
                        break;
                    case 106459:
                        if (lowerCase.equals("m4b")) {
                            c2 = 26;
                            break;
                        }
                        break;
                    case 106473:
                        if (lowerCase.equals("m4p")) {
                            c2 = 27;
                            break;
                        }
                        break;
                    case 106478:
                        if (lowerCase.equals("m4u")) {
                            c2 = 28;
                            break;
                        }
                        break;
                    case 106479:
                        if (lowerCase.equals("m4v")) {
                            c2 = 29;
                            break;
                        }
                        break;
                    case 107332:
                        if (lowerCase.equals("log")) {
                            c2 = 30;
                            break;
                        }
                        break;
                    case 108271:
                        if (lowerCase.equals("mp2")) {
                            c2 = 31;
                            break;
                        }
                        break;
                    case 108272:
                        if (lowerCase.equals("mp3")) {
                            c2 = ' ';
                            break;
                        }
                        break;
                    case 108273:
                        if (lowerCase.equals("mp4")) {
                            c2 = '!';
                            break;
                        }
                        break;
                    case 108308:
                        if (lowerCase.equals("mov")) {
                            c2 = '\"';
                            break;
                        }
                        break;
                    case 108320:
                        if (lowerCase.equals("mpc")) {
                            c2 = '#';
                            break;
                        }
                        break;
                    case 108322:
                        if (lowerCase.equals("mpe")) {
                            c2 = '$';
                            break;
                        }
                        break;
                    case 108324:
                        if (lowerCase.equals("mpg")) {
                            c2 = '%';
                            break;
                        }
                        break;
                    case 108417:
                        if (lowerCase.equals("msg")) {
                            c2 = '&';
                            break;
                        }
                        break;
                    case 109967:
                        if (lowerCase.equals("ogg")) {
                            c2 = '\'';
                            break;
                        }
                        break;
                    case 110834:
                        if (lowerCase.equals("pdf")) {
                            c2 = '(';
                            break;
                        }
                        break;
                    case 111145:
                        if (lowerCase.equals("png")) {
                            c2 = ')';
                            break;
                        }
                        break;
                    case 111219:
                        if (lowerCase.equals("pps")) {
                            c2 = '*';
                            break;
                        }
                        break;
                    case 111220:
                        if (lowerCase.equals("ppt")) {
                            c2 = '+';
                            break;
                        }
                        break;
                    case 113252:
                        if (lowerCase.equals("rtf")) {
                            c2 = ',';
                            break;
                        }
                        break;
                    case 114597:
                        if (lowerCase.equals("tar")) {
                            c2 = '-';
                            break;
                        }
                        break;
                    case 114791:
                        if (lowerCase.equals("tgz")) {
                            c2 = '.';
                            break;
                        }
                        break;
                    case 115312:
                        if (lowerCase.equals("txt")) {
                            c2 = '/';
                            break;
                        }
                        break;
                    case 117484:
                        if (lowerCase.equals("wav")) {
                            c2 = '0';
                            break;
                        }
                        break;
                    case 117835:
                        if (lowerCase.equals("wma")) {
                            c2 = '1';
                            break;
                        }
                        break;
                    case 117856:
                        if (lowerCase.equals("wmv")) {
                            c2 = '2';
                            break;
                        }
                        break;
                    case 117946:
                        if (lowerCase.equals("wps")) {
                            c2 = '3';
                            break;
                        }
                        break;
                    case 118783:
                        if (lowerCase.equals("xls")) {
                            c2 = '4';
                            break;
                        }
                        break;
                    case 118807:
                        if (lowerCase.equals("xml")) {
                            c2 = '5';
                            break;
                        }
                        break;
                    case 120609:
                        if (lowerCase.equals("zip")) {
                            c2 = '6';
                            break;
                        }
                        break;
                    case 3059492:
                        if (lowerCase.equals("conf")) {
                            c2 = '7';
                            break;
                        }
                        break;
                    case 3088960:
                        if (lowerCase.equals("docx")) {
                            c2 = '8';
                            break;
                        }
                        break;
                    case 3183070:
                        if (lowerCase.equals("gtar")) {
                            c2 = '9';
                            break;
                        }
                        break;
                    case 3213227:
                        if (lowerCase.equals("html")) {
                            c2 = ':';
                            break;
                        }
                        break;
                    case 3254818:
                        if (lowerCase.equals("java")) {
                            c2 = ';';
                            break;
                        }
                        break;
                    case 3268712:
                        if (lowerCase.equals("jpeg")) {
                            c2 = '<';
                            break;
                        }
                        break;
                    case 3358085:
                        if (lowerCase.equals("mpeg")) {
                            c2 = '=';
                            break;
                        }
                        break;
                    case 3358096:
                        if (lowerCase.equals("mpg4")) {
                            c2 = '>';
                            break;
                        }
                        break;
                    case 3358141:
                        if (lowerCase.equals("mpga")) {
                            c2 = '?';
                            break;
                        }
                        break;
                    case 3447940:
                        if (lowerCase.equals("pptx")) {
                            c2 = '@';
                            break;
                        }
                        break;
                    case 3449699:
                        if (lowerCase.equals("prop")) {
                            c2 = 'A';
                            break;
                        }
                        break;
                    case 3504679:
                        if (lowerCase.equals("rmvb")) {
                            c2 = 'B';
                            break;
                        }
                        break;
                    case 3682393:
                        if (lowerCase.equals("xlsx")) {
                            c2 = 'C';
                            break;
                        }
                        break;
                    case 94742904:
                        if (lowerCase.equals(Constants.CLASS)) {
                            c2 = 'D';
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                        str = "application/x-bittorrent";
                        break;
                    case 1:
                    case 2:
                    case 6:
                    case 7:
                    case 14:
                    case Build.API_LEVELS.API_30:
                    case '/':
                    case '5':
                    case '7':
                    case ';':
                    case 'A':
                        str = "text/plain";
                        break;
                    case 3:
                        str = "application/x-compress";
                        break;
                    case 4:
                        str = "application/x-gzip";
                        break;
                    case 5:
                        str = "application/x-javascript";
                        break;
                    case 8:
                        str = "video/3gpp";
                        break;
                    case 9:
                        str = "application/vnd.android.package-archive";
                        break;
                    case 10:
                        str = "video/x-ms-asf";
                        break;
                    case 11:
                        str = "video/x-msvideo";
                        break;
                    case 12:
                    case 17:
                    case 'D':
                        str = "application/octet-stream";
                        break;
                    case 13:
                        str = "image/bmp";
                        break;
                    case 15:
                    case '4':
                        str = "application/vnd.ms-excel";
                        break;
                    case 16:
                        str = "application/msword";
                        break;
                    case 18:
                        str = "image/gif";
                        break;
                    case 19:
                        str = "application/gpx+xml";
                        break;
                    case 20:
                    case ':':
                        str = "text/html";
                        break;
                    case 21:
                        str = "application/java-archive";
                        break;
                    case Build.API_LEVELS.API_22:
                    case '<':
                        str = "image/jpeg";
                        break;
                    case Build.API_LEVELS.API_23:
                        str = "application/vnd.google-earth.kml+xml";
                        break;
                    case 24:
                        str = "audio/x-mpegurl";
                        break;
                    case Build.API_LEVELS.API_25:
                    case Build.API_LEVELS.API_26:
                    case Build.API_LEVELS.API_27:
                        str = "audio/mp4a-latm";
                        break;
                    case Build.API_LEVELS.API_28:
                        str = "video/vnd.mpegurl";
                        break;
                    case Build.API_LEVELS.API_29:
                        str = "video/x-m4v";
                        break;
                    case Build.API_LEVELS.API_31:
                    case Build.API_LEVELS.API_32:
                        break;
                    case Build.API_LEVELS.API_33:
                    case '>':
                        str = "video/mp4";
                        break;
                    case Build.API_LEVELS.API_34:
                        str = "video/quicktime";
                        break;
                    case Build.API_LEVELS.API_35:
                        str = "application/vnd.mpohun.certificate";
                        break;
                    case Build.API_LEVELS.API_36:
                    case '%':
                    case '=':
                        str = "video/mpeg";
                        break;
                    case '&':
                        str = "application/vnd.ms-outlook";
                        break;
                    case '\'':
                        str = "audio/ogg";
                        break;
                    case '(':
                        str = "application/pdf";
                        break;
                    case ')':
                        str = "image/png";
                        break;
                    case '*':
                    case '+':
                        str = "application/vnd.ms-powerpoint";
                        break;
                    case ',':
                        str = "application/rtf";
                        break;
                    case '-':
                        str = "application/x-tar";
                        break;
                    case '.':
                        str = "application/x-compressed";
                        break;
                    case '0':
                        str = "audio/x-wav";
                        break;
                    case '1':
                        str = "audio/x-ms-wma";
                        break;
                    case '2':
                        str = "audio/x-ms-wmv";
                        break;
                    case '3':
                        str = "application/vnd.ms-works";
                        break;
                    case '6':
                        str = "application/x-zip-compressed";
                        break;
                    case '8':
                        str = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
                        break;
                    case '9':
                        str = "application/x-gtar";
                        break;
                    case '?':
                        str = "audio/mpeg";
                        break;
                    case '@':
                        str = "application/vnd.openxmlformats-officedocument.presentationml.presentation";
                        break;
                    case 'B':
                        str = "audio/x-pn-realaudio";
                        break;
                    case 'C':
                        str = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                        break;
                    default:
                        str = "*/*";
                        break;
                }
                this.f20398x = str;
            } else {
                this.f20398x = (String) methodCall2.argument("type");
            }
            try {
                String canonicalPath = new File(this.f20393s.getApplicationInfo().dataDir).getCanonicalPath();
                String canonicalPath2 = new File(this.f20397w).getCanonicalPath();
                String canonicalPath3 = this.f20393s.getExternalFilesDir((String) null).getCanonicalPath();
                if (canonicalPath2.startsWith(canonicalPath) || canonicalPath2.startsWith(canonicalPath3)) {
                    d();
                    return;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            if (Build.VERSION.SDK_INT >= 30) {
                if (b()) {
                    String[] strArr = {"/DCIM/", "/Pictures/", "/Movies/", "/Alarms/", "/Audiobooks/", "/Music/", "/Notifications/", "/Podcasts/", "/Ringtones/", "/Download/"};
                    int i6 = 0;
                    while (true) {
                        if (i6 < 10) {
                            if (!this.f20397w.contains(strArr[i6])) {
                                i6++;
                            }
                        } else if (!Environment.isExternalStorageManager()) {
                            c(-3, "Permission denied: android.Manifest.permission.MANAGE_EXTERNAL_STORAGE");
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            int i7 = Build.VERSION.SDK_INT;
            if ((i7 < 33 && a("android.permission.READ_EXTERNAL_STORAGE")) || ((i7 >= 33 && this.f20398x.startsWith("image") && a("android.permission.READ_MEDIA_IMAGES")) || ((i7 >= 33 && this.f20398x.startsWith("video") && a("android.permission.READ_MEDIA_VIDEO")) || ((i7 >= 33 && this.f20398x.startsWith("audio") && a("android.permission.READ_MEDIA_AUDIO")) || (i7 >= 33 && !this.f20398x.startsWith("image") && !this.f20398x.startsWith("video") && !this.f20398x.startsWith("audio")))))) {
                d();
            } else if (i7 < 33) {
                C0092b.d(this.f20394t, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 33432);
            } else if (this.f20398x.startsWith("image")) {
                C0092b.d(this.f20394t, new String[]{"android.permission.READ_MEDIA_IMAGES"}, 33432);
            } else if (this.f20398x.startsWith("video")) {
                C0092b.d(this.f20394t, new String[]{"android.permission.READ_MEDIA_VIDEO"}, 33432);
            } else if (this.f20398x.startsWith("audio")) {
                C0092b.d(this.f20394t, new String[]{"android.permission.READ_MEDIA_AUDIO"}, 33432);
            }
        } else {
            result.notImplemented();
            this.f20399y = true;
        }
    }

    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }

    public final boolean onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        if (i6 != 33432) {
            return false;
        }
        for (String str : strArr) {
            if (!a(str)) {
                c(-3, "Permission denied: ".concat(str));
                return false;
            }
        }
        d();
        return true;
    }
}
