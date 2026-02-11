package io.flutter.plugin.text;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.embedding.engine.systemchannels.ProcessTextChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProcessTextPlugin implements FlutterPlugin, ActivityAware, PluginRegistry.ActivityResultListener, ProcessTextChannel.ProcessTextMethodHandler {
    private static final String TAG = "ProcessTextPlugin";
    private ActivityPluginBinding activityBinding;
    private final PackageManager packageManager;
    private final ProcessTextChannel processTextChannel;
    private Map<Integer, MethodChannel.Result> requestsByCode = new HashMap();
    private Map<String, ResolveInfo> resolveInfosById;

    public ProcessTextPlugin(ProcessTextChannel processTextChannel2) {
        this.processTextChannel = processTextChannel2;
        this.packageManager = processTextChannel2.packageManager;
        processTextChannel2.setMethodHandler(this);
    }

    private void cacheResolveInfos() {
        List<ResolveInfo> list;
        this.resolveInfosById = new HashMap();
        int i6 = Build.VERSION.SDK_INT;
        Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        if (i6 >= 33) {
            list = this.packageManager.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(0));
        } else {
            list = this.packageManager.queryIntentActivities(type, 0);
        }
        for (ResolveInfo next : list) {
            String str = next.activityInfo.name;
            next.loadLabel(this.packageManager).toString();
            this.resolveInfosById.put(str, next);
        }
    }

    public void destroy() {
        this.processTextChannel.setMethodHandler((ProcessTextChannel.ProcessTextMethodHandler) null);
    }

    public boolean onActivityResult(int i6, int i7, Intent intent) {
        String str;
        if (!this.requestsByCode.containsKey(Integer.valueOf(i6))) {
            return false;
        }
        if (i7 == -1) {
            str = intent.getStringExtra("android.intent.extra.PROCESS_TEXT");
        } else {
            str = null;
        }
        this.requestsByCode.remove(Integer.valueOf(i6)).success(str);
        return true;
    }

    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.activityBinding = activityPluginBinding;
        activityPluginBinding.addActivityResultListener(this);
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
    }

    public void onDetachedFromActivity() {
        this.activityBinding.removeActivityResultListener(this);
        this.activityBinding = null;
    }

    public void onDetachedFromActivityForConfigChanges() {
        this.activityBinding.removeActivityResultListener(this);
        this.activityBinding = null;
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.activityBinding = activityPluginBinding;
        activityPluginBinding.addActivityResultListener(this);
    }

    public void processTextAction(String str, String str2, boolean z3, MethodChannel.Result result) {
        if (this.activityBinding == null) {
            result.error("error", "Plugin not bound to an Activity", (Object) null);
            return;
        }
        Map<String, ResolveInfo> map = this.resolveInfosById;
        if (map == null) {
            result.error("error", "Can not process text actions before calling queryTextActions", (Object) null);
            return;
        }
        ResolveInfo resolveInfo = map.get(str);
        if (resolveInfo == null) {
            result.error("error", "Text processing activity not found", (Object) null);
            return;
        }
        int hashCode = result.hashCode();
        this.requestsByCode.put(Integer.valueOf(hashCode), result);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z3);
        this.activityBinding.getActivity().startActivityForResult(intent, hashCode);
    }

    public Map<String, String> queryTextActions() {
        if (this.resolveInfosById == null) {
            cacheResolveInfos();
        }
        HashMap hashMap = new HashMap();
        for (String next : this.resolveInfosById.keySet()) {
            hashMap.put(next, this.resolveInfosById.get(next).loadLabel(this.packageManager).toString());
        }
        return hashMap;
    }
}
