package io.flutter.plugins.googlemobileads;

import A.d;
import F1.j;
import F1.r;
import F1.u;
import F1.v;
import K1.b;
import K1.c;
import M1.C0132c0;
import M1.I0;
import M1.W0;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import io.flutter.Build;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import io.flutter.plugins.googlemobileads.FlutterAd;
import io.flutter.plugins.googlemobileads.FlutterAdSize;
import io.flutter.plugins.googlemobileads.FlutterNativeAd;
import io.flutter.plugins.googlemobileads.nativetemplates.FlutterNativeTemplateStyle;
import io.flutter.plugins.googlemobileads.usermessagingplatform.UserMessagingPlatformManager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GoogleMobileAdsPlugin implements FlutterPlugin, ActivityAware, MethodChannel.MethodCallHandler {
    private static final String TAG = "GoogleMobileAdsPlugin";
    private AdMessageCodec adMessageCodec;
    private AppStateNotifier appStateNotifier;
    private final FlutterMobileAdsWrapper flutterMobileAds;
    private AdInstanceManager instanceManager;
    private MediationNetworkExtrasProvider mediationNetworkExtrasProvider;
    private final Map<String, NativeAdFactory> nativeAdFactories;
    private FlutterPlugin.FlutterPluginBinding pluginBinding;
    private UserMessagingPlatformManager userMessagingPlatformManager;

    public static final class FlutterInitializationListener implements c {
        private boolean isInitializationCompleted;
        private final MethodChannel.Result result;

        public void onInitializationComplete(b bVar) {
            if (!this.isInitializationCompleted) {
                try {
                    Method declaredMethod = MobileAds.class.getDeclaredMethod("setPlugin", new Class[]{String.class});
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke((Object) null, new Object[]{Constants.REQUEST_AGENT_PREFIX_VERSIONED});
                } catch (Exception unused) {
                }
                this.result.success(new FlutterInitializationStatus(bVar));
                this.isInitializationCompleted = true;
            }
        }

        private FlutterInitializationListener(MethodChannel.Result result2) {
            this.result = result2;
            this.isInitializationCompleted = false;
        }
    }

    public interface NativeAdFactory {
        NativeAdView createNativeAd(NativeAd nativeAd, Map<String, Object> map);
    }

    public GoogleMobileAdsPlugin() {
        this.nativeAdFactories = new HashMap();
        this.flutterMobileAds = new FlutterMobileAdsWrapper();
    }

    private boolean addNativeAdFactory(String str, NativeAdFactory nativeAdFactory) {
        if (this.nativeAdFactories.containsKey(str)) {
            Log.e(TAG, "A NativeAdFactory with the following factoryId already exists: " + str);
            return false;
        }
        this.nativeAdFactories.put(str, nativeAdFactory);
        return true;
    }

    @Deprecated
    public static boolean registerMediationNetworkExtrasProvider(FlutterEngine flutterEngine, MediationNetworkExtrasProvider mediationNetworkExtrasProvider2) {
        GoogleMobileAdsPlugin googleMobileAdsPlugin = (GoogleMobileAdsPlugin) flutterEngine.getPlugins().get(GoogleMobileAdsPlugin.class);
        if (googleMobileAdsPlugin == null) {
            return false;
        }
        googleMobileAdsPlugin.mediationNetworkExtrasProvider = mediationNetworkExtrasProvider2;
        AdMessageCodec adMessageCodec2 = googleMobileAdsPlugin.adMessageCodec;
        if (adMessageCodec2 == null) {
            return true;
        }
        adMessageCodec2.setMediationNetworkExtrasProvider(mediationNetworkExtrasProvider2);
        return true;
    }

    public static boolean registerNativeAdFactory(FlutterEngine flutterEngine, String str, NativeAdFactory nativeAdFactory) {
        return registerNativeAdFactory((GoogleMobileAdsPlugin) flutterEngine.getPlugins().get(GoogleMobileAdsPlugin.class), str, nativeAdFactory);
    }

    private NativeAdFactory removeNativeAdFactory(String str) {
        return this.nativeAdFactories.remove(str);
    }

    private static <T> T requireNonNull(T t4) {
        if (t4 != null) {
            return t4;
        }
        throw new IllegalArgumentException();
    }

    @Deprecated
    public static void unregisterMediationNetworkExtrasProvider(FlutterEngine flutterEngine) {
        GoogleMobileAdsPlugin googleMobileAdsPlugin = (GoogleMobileAdsPlugin) flutterEngine.getPlugins().get(GoogleMobileAdsPlugin.class);
        if (googleMobileAdsPlugin != null) {
            AdMessageCodec adMessageCodec2 = googleMobileAdsPlugin.adMessageCodec;
            if (adMessageCodec2 != null) {
                adMessageCodec2.setMediationNetworkExtrasProvider((MediationNetworkExtrasProvider) null);
            }
            googleMobileAdsPlugin.mediationNetworkExtrasProvider = null;
        }
    }

    public static NativeAdFactory unregisterNativeAdFactory(FlutterEngine flutterEngine, String str) {
        FlutterPlugin flutterPlugin = flutterEngine.getPlugins().get(GoogleMobileAdsPlugin.class);
        if (flutterPlugin != null) {
            return ((GoogleMobileAdsPlugin) flutterPlugin).removeNativeAdFactory(str);
        }
        return null;
    }

    public BannerAdCreator getBannerAdCreator(Context context) {
        return new BannerAdCreator(context);
    }

    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        AdInstanceManager adInstanceManager = this.instanceManager;
        if (adInstanceManager != null) {
            adInstanceManager.setActivity(activityPluginBinding.getActivity());
        }
        AdMessageCodec adMessageCodec2 = this.adMessageCodec;
        if (adMessageCodec2 != null) {
            adMessageCodec2.setContext(activityPluginBinding.getActivity());
        }
        UserMessagingPlatformManager userMessagingPlatformManager2 = this.userMessagingPlatformManager;
        if (userMessagingPlatformManager2 != null) {
            userMessagingPlatformManager2.setActivity(activityPluginBinding.getActivity());
        }
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.pluginBinding = flutterPluginBinding;
        AdMessageCodec adMessageCodec2 = new AdMessageCodec(flutterPluginBinding.getApplicationContext(), new FlutterRequestAgentProvider(flutterPluginBinding.getApplicationContext()));
        this.adMessageCodec = adMessageCodec2;
        MediationNetworkExtrasProvider mediationNetworkExtrasProvider2 = this.mediationNetworkExtrasProvider;
        if (mediationNetworkExtrasProvider2 != null) {
            adMessageCodec2.setMediationNetworkExtrasProvider(mediationNetworkExtrasProvider2);
        }
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "plugins.flutter.io/google_mobile_ads", new StandardMethodCodec(this.adMessageCodec));
        methodChannel.setMethodCallHandler(this);
        this.instanceManager = new AdInstanceManager(methodChannel);
        flutterPluginBinding.getPlatformViewRegistry().registerViewFactory("plugins.flutter.io/google_mobile_ads/ad_widget", new GoogleMobileAdsViewFactory(this.instanceManager));
        this.appStateNotifier = new AppStateNotifier(flutterPluginBinding.getBinaryMessenger());
        this.userMessagingPlatformManager = new UserMessagingPlatformManager(flutterPluginBinding.getBinaryMessenger(), flutterPluginBinding.getApplicationContext());
    }

    public void onDetachedFromActivity() {
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding;
        AdMessageCodec adMessageCodec2 = this.adMessageCodec;
        if (!(adMessageCodec2 == null || (flutterPluginBinding = this.pluginBinding) == null)) {
            adMessageCodec2.setContext(flutterPluginBinding.getApplicationContext());
        }
        AdInstanceManager adInstanceManager = this.instanceManager;
        if (adInstanceManager != null) {
            adInstanceManager.setActivity((Activity) null);
        }
        UserMessagingPlatformManager userMessagingPlatformManager2 = this.userMessagingPlatformManager;
        if (userMessagingPlatformManager2 != null) {
            userMessagingPlatformManager2.setActivity((Activity) null);
        }
    }

    public void onDetachedFromActivityForConfigChanges() {
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding;
        AdMessageCodec adMessageCodec2 = this.adMessageCodec;
        if (!(adMessageCodec2 == null || (flutterPluginBinding = this.pluginBinding) == null)) {
            adMessageCodec2.setContext(flutterPluginBinding.getApplicationContext());
        }
        AdInstanceManager adInstanceManager = this.instanceManager;
        if (adInstanceManager != null) {
            adInstanceManager.setActivity((Activity) null);
        }
        UserMessagingPlatformManager userMessagingPlatformManager2 = this.userMessagingPlatformManager;
        if (userMessagingPlatformManager2 != null) {
            userMessagingPlatformManager2.setActivity((Activity) null);
        }
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        AppStateNotifier appStateNotifier2 = this.appStateNotifier;
        if (appStateNotifier2 != null) {
            appStateNotifier2.stop();
            this.appStateNotifier = null;
        }
    }

    public void onMethodCall(MethodCall methodCall, final MethodChannel.Result result) {
        Context context;
        FlutterRewardedAd flutterRewardedAd;
        FlutterRewardedInterstitialAd flutterRewardedInterstitialAd;
        AdInstanceManager adInstanceManager = this.instanceManager;
        if (adInstanceManager == null || this.pluginBinding == null) {
            Log.e(TAG, "method call received before instanceManager initialized: " + methodCall.method);
            return;
        }
        if (adInstanceManager.getActivity() != null) {
            context = this.instanceManager.getActivity();
        } else {
            context = this.pluginBinding.getApplicationContext();
        }
        String str = methodCall.method;
        str.getClass();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1959534605:
                if (str.equals("MobileAds#openDebugMenu")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1941808395:
                if (str.equals("loadInterstitialAd")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1826439721:
                if (str.equals("MobileAds#setAppMuted")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1771320504:
                if (str.equals("loadAppOpenAd")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1557947903:
                if (str.equals("MobileAds#registerWebView")) {
                    c2 = 4;
                    break;
                }
                break;
            case -1548893609:
                if (str.equals("loadRewardedAd")) {
                    c2 = 5;
                    break;
                }
                break;
            case -1395015128:
                if (str.equals("MobileAds#getRequestConfiguration")) {
                    c2 = 6;
                    break;
                }
                break;
            case -1273455673:
                if (str.equals("loadFluidAd")) {
                    c2 = 7;
                    break;
                }
                break;
            case -965504608:
                if (str.equals("loadNativeAd")) {
                    c2 = 8;
                    break;
                }
                break;
            case -918684377:
                if (str.equals("setServerSideVerificationOptions")) {
                    c2 = 9;
                    break;
                }
                break;
            case -768079951:
                if (str.equals("AdSize#getAnchoredAdaptiveBannerAdSize")) {
                    c2 = 10;
                    break;
                }
                break;
            case -676596397:
                if (str.equals("loadAdManagerInterstitialAd")) {
                    c2 = 11;
                    break;
                }
                break;
            case -572043403:
                if (str.equals("loadBannerAd")) {
                    c2 = 12;
                    break;
                }
                break;
            case -533157842:
                if (str.equals("MobileAds#setAppVolume")) {
                    c2 = 13;
                    break;
                }
                break;
            case -436783448:
                if (str.equals("MobileAds#getVersionString")) {
                    c2 = 14;
                    break;
                }
                break;
            case -172783533:
                if (str.equals("loadAdManagerBannerAd")) {
                    c2 = 15;
                    break;
                }
                break;
            case 90971631:
                if (str.equals("_init")) {
                    c2 = 16;
                    break;
                }
                break;
            case 250880674:
                if (str.equals("disposeAd")) {
                    c2 = 17;
                    break;
                }
                break;
            case 273004986:
                if (str.equals("getAdSize")) {
                    c2 = 18;
                    break;
                }
                break;
            case 288452133:
                if (str.equals("MobileAds#updateRequestConfiguration")) {
                    c2 = 19;
                    break;
                }
                break;
            case 316173893:
                if (str.equals("MobileAds#disableMediationInitialization")) {
                    c2 = 20;
                    break;
                }
                break;
            case 1064076149:
                if (str.equals("MobileAds#openAdInspector")) {
                    c2 = 21;
                    break;
                }
                break;
            case 1355848557:
                if (str.equals("showAdWithoutView")) {
                    c2 = 22;
                    break;
                }
                break;
            case 1403601573:
                if (str.equals("MobileAds#initialize")) {
                    c2 = 23;
                    break;
                }
                break;
            case 1661969852:
                if (str.equals("setImmersiveMode")) {
                    c2 = 24;
                    break;
                }
                break;
            case 1882741923:
                if (str.equals("loadRewardedInterstitialAd")) {
                    c2 = 25;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                this.flutterMobileAds.openDebugMenu(context, (String) methodCall.argument("adUnitId"));
                result.success((Object) null);
                return;
            case 1:
                FlutterInterstitialAd flutterInterstitialAd = new FlutterInterstitialAd(((Integer) methodCall.argument("adId")).intValue(), this.instanceManager, (String) methodCall.argument("adUnitId"), (FlutterAdRequest) methodCall.argument("request"), new FlutterAdLoader(context));
                this.instanceManager.trackAd(flutterInterstitialAd, ((Integer) methodCall.argument("adId")).intValue());
                flutterInterstitialAd.load();
                result.success((Object) null);
                return;
            case 2:
                this.flutterMobileAds.setAppMuted(((Boolean) methodCall.argument("muted")).booleanValue());
                result.success((Object) null);
                return;
            case 3:
                FlutterAppOpenAd flutterAppOpenAd = new FlutterAppOpenAd(((Integer) methodCall.argument("adId")).intValue(), (AdInstanceManager) requireNonNull(this.instanceManager), (String) requireNonNull((String) methodCall.argument("adUnitId")), (FlutterAdRequest) methodCall.argument("request"), (FlutterAdManagerAdRequest) methodCall.argument("adManagerRequest"), new FlutterAdLoader(context));
                this.instanceManager.trackAd(flutterAppOpenAd, ((Integer) methodCall.argument("adId")).intValue());
                flutterAppOpenAd.load();
                result.success((Object) null);
                return;
            case 4:
                this.flutterMobileAds.registerWebView(((Integer) methodCall.argument("webViewId")).intValue(), this.pluginBinding.getFlutterEngine());
                result.success((Object) null);
                return;
            case 5:
                String str2 = (String) requireNonNull((String) methodCall.argument("adUnitId"));
                FlutterAdRequest flutterAdRequest = (FlutterAdRequest) methodCall.argument("request");
                FlutterAdManagerAdRequest flutterAdManagerAdRequest = (FlutterAdManagerAdRequest) methodCall.argument("adManagerRequest");
                if (flutterAdRequest != null) {
                    flutterRewardedAd = new FlutterRewardedAd(((Integer) methodCall.argument("adId")).intValue(), (AdInstanceManager) requireNonNull(this.instanceManager), str2, flutterAdRequest, new FlutterAdLoader(context));
                } else if (flutterAdManagerAdRequest != null) {
                    flutterRewardedAd = new FlutterRewardedAd(((Integer) methodCall.argument("adId")).intValue(), (AdInstanceManager) requireNonNull(this.instanceManager), str2, flutterAdManagerAdRequest, new FlutterAdLoader(context));
                } else {
                    result.error("InvalidRequest", "A null or invalid ad request was provided.", (Object) null);
                    return;
                }
                this.instanceManager.trackAd(flutterRewardedAd, ((Integer) requireNonNull((Integer) methodCall.argument("adId"))).intValue());
                flutterRewardedAd.load();
                result.success((Object) null);
                return;
            case 6:
                result.success(this.flutterMobileAds.getRequestConfiguration());
                return;
            case 7:
                FluidAdManagerBannerAd fluidAdManagerBannerAd = new FluidAdManagerBannerAd(((Integer) methodCall.argument("adId")).intValue(), this.instanceManager, (String) methodCall.argument("adUnitId"), (FlutterAdManagerAdRequest) methodCall.argument("request"), getBannerAdCreator(context));
                this.instanceManager.trackAd(fluidAdManagerBannerAd, ((Integer) methodCall.argument("adId")).intValue());
                fluidAdManagerBannerAd.load();
                result.success((Object) null);
                return;
            case 8:
                String str3 = (String) methodCall.argument("factoryId");
                NativeAdFactory nativeAdFactory = this.nativeAdFactories.get(str3);
                FlutterNativeTemplateStyle flutterNativeTemplateStyle = (FlutterNativeTemplateStyle) methodCall.argument("nativeTemplateStyle");
                if (nativeAdFactory == null && flutterNativeTemplateStyle == null) {
                    result.error("NativeAdError", d.k("No NativeAdFactory with id: ", str3, " or nativeTemplateStyle"), (Object) null);
                    return;
                }
                FlutterNativeAd build = new FlutterNativeAd.Builder(context).setManager(this.instanceManager).setAdUnitId((String) methodCall.argument("adUnitId")).setAdFactory(nativeAdFactory).setRequest((FlutterAdRequest) methodCall.argument("request")).setAdManagerRequest((FlutterAdManagerAdRequest) methodCall.argument("adManagerRequest")).setCustomOptions((Map) methodCall.argument("customOptions")).setId(((Integer) methodCall.argument("adId")).intValue()).setNativeAdOptions((FlutterNativeAdOptions) methodCall.argument("nativeAdOptions")).setFlutterAdLoader(new FlutterAdLoader(context)).setNativeTemplateStyle((FlutterNativeTemplateStyle) methodCall.argument("nativeTemplateStyle")).build();
                this.instanceManager.trackAd(build, ((Integer) methodCall.argument("adId")).intValue());
                build.load();
                result.success((Object) null);
                return;
            case 9:
                FlutterAd adForId = this.instanceManager.adForId(((Integer) methodCall.argument("adId")).intValue());
                FlutterServerSideVerificationOptions flutterServerSideVerificationOptions = (FlutterServerSideVerificationOptions) methodCall.argument("serverSideVerificationOptions");
                if (adForId == null) {
                    Log.w(TAG, "Error - null ad in setServerSideVerificationOptions");
                } else if (adForId instanceof FlutterRewardedAd) {
                    ((FlutterRewardedAd) adForId).setServerSideVerificationOptions(flutterServerSideVerificationOptions);
                } else if (adForId instanceof FlutterRewardedInterstitialAd) {
                    ((FlutterRewardedInterstitialAd) adForId).setServerSideVerificationOptions(flutterServerSideVerificationOptions);
                } else {
                    Log.w(TAG, "Error - setServerSideVerificationOptions called on non-rewarded ad");
                }
                result.success((Object) null);
                return;
            case 10:
                FlutterAdSize.AnchoredAdaptiveBannerAdSize anchoredAdaptiveBannerAdSize = new FlutterAdSize.AnchoredAdaptiveBannerAdSize(context, new FlutterAdSize.AdSizeFactory(), (String) methodCall.argument("orientation"), ((Integer) methodCall.argument("width")).intValue());
                if (j.f1932l.equals(anchoredAdaptiveBannerAdSize.size)) {
                    result.success((Object) null);
                    return;
                } else {
                    result.success(Integer.valueOf(anchoredAdaptiveBannerAdSize.height));
                    return;
                }
            case 11:
                FlutterAdManagerInterstitialAd flutterAdManagerInterstitialAd = new FlutterAdManagerInterstitialAd(((Integer) methodCall.argument("adId")).intValue(), (AdInstanceManager) requireNonNull(this.instanceManager), (String) requireNonNull((String) methodCall.argument("adUnitId")), (FlutterAdManagerAdRequest) methodCall.argument("request"), new FlutterAdLoader(context));
                this.instanceManager.trackAd(flutterAdManagerInterstitialAd, ((Integer) requireNonNull((Integer) methodCall.argument("adId"))).intValue());
                flutterAdManagerInterstitialAd.load();
                result.success((Object) null);
                return;
            case 12:
                FlutterBannerAd flutterBannerAd = new FlutterBannerAd(((Integer) methodCall.argument("adId")).intValue(), this.instanceManager, (String) methodCall.argument("adUnitId"), (FlutterAdRequest) methodCall.argument("request"), (FlutterAdSize) methodCall.argument("size"), getBannerAdCreator(context));
                this.instanceManager.trackAd(flutterBannerAd, ((Integer) methodCall.argument("adId")).intValue());
                flutterBannerAd.load();
                result.success((Object) null);
                return;
            case 13:
                this.flutterMobileAds.setAppVolume(((Double) methodCall.argument("volume")).doubleValue());
                result.success((Object) null);
                return;
            case 14:
                result.success(this.flutterMobileAds.getVersionString());
                return;
            case 15:
                FlutterAdManagerBannerAd flutterAdManagerBannerAd = new FlutterAdManagerBannerAd(((Integer) methodCall.argument("adId")).intValue(), this.instanceManager, (String) methodCall.argument("adUnitId"), (List) methodCall.argument("sizes"), (FlutterAdManagerAdRequest) methodCall.argument("request"), getBannerAdCreator(context));
                this.instanceManager.trackAd(flutterAdManagerBannerAd, ((Integer) methodCall.argument("adId")).intValue());
                flutterAdManagerBannerAd.load();
                result.success((Object) null);
                return;
            case 16:
                this.instanceManager.disposeAllAds();
                result.success((Object) null);
                return;
            case 17:
                this.instanceManager.disposeAd(((Integer) methodCall.argument("adId")).intValue());
                result.success((Object) null);
                return;
            case 18:
                FlutterAd adForId2 = this.instanceManager.adForId(((Integer) methodCall.argument("adId")).intValue());
                if (adForId2 == null) {
                    result.success((Object) null);
                    return;
                } else if (adForId2 instanceof FlutterBannerAd) {
                    result.success(((FlutterBannerAd) adForId2).getAdSize());
                    return;
                } else if (adForId2 instanceof FlutterAdManagerBannerAd) {
                    result.success(((FlutterAdManagerBannerAd) adForId2).getAdSize());
                    return;
                } else {
                    result.error("unexpected_ad_type", "Unexpected ad type for getAdSize: " + adForId2, (Object) null);
                    return;
                }
            case 19:
                v vVar = I0.e().f2900h;
                vVar.getClass();
                u uVar = new u();
                uVar.d(vVar.f1954a);
                uVar.e(vVar.f1955b);
                uVar.c(vVar.f1956c);
                ArrayList arrayList = vVar.f1957d;
                ArrayList arrayList2 = (ArrayList) uVar.f1952e;
                arrayList2.clear();
                if (arrayList != null) {
                    arrayList2.addAll(arrayList);
                }
                String str4 = (String) methodCall.argument("maxAdContentRating");
                Integer num = (Integer) methodCall.argument("tagForChildDirectedTreatment");
                Integer num2 = (Integer) methodCall.argument("tagForUnderAgeOfConsent");
                List list = (List) methodCall.argument("testDeviceIds");
                if (str4 != null) {
                    uVar.c(str4);
                }
                if (num != null) {
                    uVar.d(num.intValue());
                }
                if (num2 != null) {
                    uVar.e(num2.intValue());
                }
                if (list != null) {
                    ArrayList arrayList3 = (ArrayList) uVar.f1952e;
                    arrayList3.clear();
                    arrayList3.addAll(list);
                }
                int i6 = uVar.f1948a;
                int i7 = uVar.f1949b;
                v vVar2 = new v(i6, i7, (String) uVar.f1951d, (ArrayList) uVar.f1952e, uVar.f1950c);
                I0 e4 = I0.e();
                e4.getClass();
                synchronized (e4.f2897e) {
                    try {
                        v vVar3 = e4.f2900h;
                        e4.f2900h = vVar2;
                        C0132c0 c0Var = e4.f2898f;
                        if (c0Var != null) {
                            if (!(vVar3.f1954a == i6 && vVar3.f1955b == i7)) {
                                c0Var.D2(new W0(vVar2));
                            }
                        }
                    } catch (RemoteException e6) {
                        Q1.j.g("Unable to set request configuration parcel.", e6);
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                            break;
                        }
                    }
                }
                result.success((Object) null);
                return;
            case 20:
                this.flutterMobileAds.disableMediationInitialization(context);
                result.success((Object) null);
                return;
            case 21:
                this.flutterMobileAds.openAdInspector(context, new r() {
                    public void onAdInspectorClosed(F1.d dVar) {
                        if (dVar != null) {
                            result.error(Integer.toString(dVar.f1913a), dVar.f1914b, dVar.f1915c);
                            return;
                        }
                        result.success((Object) null);
                    }
                });
                return;
            case Build.API_LEVELS.API_22:
                if (!this.instanceManager.showAdWithId(((Integer) methodCall.argument("adId")).intValue())) {
                    result.error("AdShowError", "Ad failed to show.", (Object) null);
                    return;
                } else {
                    result.success((Object) null);
                    return;
                }
            case Build.API_LEVELS.API_23:
                this.flutterMobileAds.initialize(context, new FlutterInitializationListener(result));
                return;
            case 24:
                ((FlutterAd.FlutterOverlayAd) this.instanceManager.adForId(((Integer) methodCall.argument("adId")).intValue())).setImmersiveMode(((Boolean) methodCall.argument("immersiveModeEnabled")).booleanValue());
                result.success((Object) null);
                return;
            case Build.API_LEVELS.API_25:
                String str5 = (String) requireNonNull((String) methodCall.argument("adUnitId"));
                FlutterAdRequest flutterAdRequest2 = (FlutterAdRequest) methodCall.argument("request");
                FlutterAdManagerAdRequest flutterAdManagerAdRequest2 = (FlutterAdManagerAdRequest) methodCall.argument("adManagerRequest");
                if (flutterAdRequest2 != null) {
                    flutterRewardedInterstitialAd = new FlutterRewardedInterstitialAd(((Integer) methodCall.argument("adId")).intValue(), (AdInstanceManager) requireNonNull(this.instanceManager), str5, flutterAdRequest2, new FlutterAdLoader(context));
                } else if (flutterAdManagerAdRequest2 != null) {
                    flutterRewardedInterstitialAd = new FlutterRewardedInterstitialAd(((Integer) methodCall.argument("adId")).intValue(), (AdInstanceManager) requireNonNull(this.instanceManager), str5, flutterAdManagerAdRequest2, new FlutterAdLoader(context));
                } else {
                    result.error("InvalidRequest", "A null or invalid ad request was provided.", (Object) null);
                    return;
                }
                this.instanceManager.trackAd(flutterRewardedInterstitialAd, ((Integer) requireNonNull((Integer) methodCall.argument("adId"))).intValue());
                flutterRewardedInterstitialAd.load();
                result.success((Object) null);
                return;
            default:
                result.notImplemented();
                return;
        }
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        AdInstanceManager adInstanceManager = this.instanceManager;
        if (adInstanceManager != null) {
            adInstanceManager.setActivity(activityPluginBinding.getActivity());
        }
        AdMessageCodec adMessageCodec2 = this.adMessageCodec;
        if (adMessageCodec2 != null) {
            adMessageCodec2.setContext(activityPluginBinding.getActivity());
        }
        UserMessagingPlatformManager userMessagingPlatformManager2 = this.userMessagingPlatformManager;
        if (userMessagingPlatformManager2 != null) {
            userMessagingPlatformManager2.setActivity(activityPluginBinding.getActivity());
        }
    }

    private static boolean registerNativeAdFactory(GoogleMobileAdsPlugin googleMobileAdsPlugin, String str, NativeAdFactory nativeAdFactory) {
        if (googleMobileAdsPlugin != null) {
            return googleMobileAdsPlugin.addNativeAdFactory(str, nativeAdFactory);
        }
        throw new IllegalStateException("Could not find a GoogleMobileAdsPlugin instance. The plugin may have not been registered.");
    }

    public GoogleMobileAdsPlugin(FlutterPlugin.FlutterPluginBinding flutterPluginBinding, AdInstanceManager adInstanceManager, FlutterMobileAdsWrapper flutterMobileAdsWrapper) {
        this.nativeAdFactories = new HashMap();
        this.pluginBinding = flutterPluginBinding;
        this.instanceManager = adInstanceManager;
        this.flutterMobileAds = flutterMobileAdsWrapper;
    }

    public GoogleMobileAdsPlugin(AppStateNotifier appStateNotifier2) {
        this.nativeAdFactories = new HashMap();
        this.appStateNotifier = appStateNotifier2;
        this.flutterMobileAds = new FlutterMobileAdsWrapper();
    }
}
