package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.StrictMode;
import java.util.concurrent.TimeUnit;

public abstract class H7 {

    /* renamed from: A  reason: collision with root package name */
    public static final D7 f9823A = D7.c(1073741823, "gads:preload_ad_retry_max:times", 1073741823);

    /* renamed from: A0  reason: collision with root package name */
    public static final D7 f9824A0;

    /* renamed from: A1  reason: collision with root package name */
    public static final D7 f9825A1;
    public static final J3 A2 = C1412m8.f15178b;

    /* renamed from: A3  reason: collision with root package name */
    public static final D7 f9826A3;

    /* renamed from: A4  reason: collision with root package name */
    public static final D7 f9827A4;

    /* renamed from: A5  reason: collision with root package name */
    public static final D7 f9828A5;
    public static final D7 A6 = new D7("gads:csi:error_parsing:regex", "^(\\d+)", "^(\\d+)");
    public static final D7 A7;
    public static final D7 A8 = new D7("gads:plugin_regex", "^Flutter-GMA-.*|^unity-.*", "^Flutter-GMA-.*|^unity-.*");
    public static final D7 A9;
    public static final D7 Aa;
    public static final D7 Ab;
    public static final D7 Ac;

    /* renamed from: B  reason: collision with root package name */
    public static final D7 f9829B = D7.c(13, "gads:preload_ad_max_backoff:times", 13);

    /* renamed from: B0  reason: collision with root package name */
    public static final D7 f9830B0;

    /* renamed from: B1  reason: collision with root package name */
    public static final D7 f9831B1;

    /* renamed from: B2  reason: collision with root package name */
    public static final D7 f9832B2;

    /* renamed from: B3  reason: collision with root package name */
    public static final D7 f9833B3;

    /* renamed from: B4  reason: collision with root package name */
    public static final D7 f9834B4;

    /* renamed from: B5  reason: collision with root package name */
    public static final D7 f9835B5;
    public static final D7 B6;
    public static final D7 B7;
    public static final D7 B8;
    public static final D7 B9 = D7.c(60000, "gads:pact_polling_duration_ms", 60000);
    public static final D7 Ba;
    public static final D7 Bb;
    public static final D7 Bc;

    /* renamed from: C  reason: collision with root package name */
    public static final D7 f9836C = D7.d(3600, 3600, "gads:preload_ad:ttl_sec");

    /* renamed from: C0  reason: collision with root package name */
    public static final D7 f9837C0;

    /* renamed from: C1  reason: collision with root package name */
    public static final D7 f9838C1;

    /* renamed from: C2  reason: collision with root package name */
    public static final D7 f9839C2 = D7.d(2000, 2000, "gads:gestures:task_timeout");

    /* renamed from: C3  reason: collision with root package name */
    public static final D7 f9840C3;

    /* renamed from: C4  reason: collision with root package name */
    public static final D7 f9841C4;

    /* renamed from: C5  reason: collision with root package name */
    public static final D7 f9842C5;
    public static final D7 C6;
    public static final D7 C7;
    public static final D7 C8;
    public static final D7 C9;
    public static final D7 Ca;
    public static final D7 Cb;
    public static final D7 Cc;

    /* renamed from: D  reason: collision with root package name */
    public static final D7 f9843D = D7.d(300, 300, "gads:video_stream_cache:limit_time_sec");

    /* renamed from: D0  reason: collision with root package name */
    public static final D7 f9844D0;

    /* renamed from: D1  reason: collision with root package name */
    public static final D7 f9845D1;

    /* renamed from: D2  reason: collision with root package name */
    public static final D7 f9846D2;

    /* renamed from: D3  reason: collision with root package name */
    public static final D7 f9847D3;

    /* renamed from: D4  reason: collision with root package name */
    public static final D7 f9848D4;
    public static final D7 D5;
    public static final D7 D6 = D7.c(200, "gads:maximum_query_json_cache_size", 200);
    public static final D7 D7;
    public static final D7 D8 = D7.c(20, "gads:app_event_queue_size", 20);
    public static final D7 D9 = D7.d(100, 100, "gads:pact_polling_interval_ms");
    public static final D7 Da;
    public static final D7 Db;
    public static final D7 Dc = D7.c(60, "gads:ad_overlay_objects_map_retain_duration_seconds", 60);
    public static final D7 E = D7.d(125, 125, "gads:video_stream_cache:notify_interval_millis");

    /* renamed from: E0  reason: collision with root package name */
    public static final D7 f9849E0 = new D7("gads:idless:cookie_modification", "=; Max-Age=-1; path=/; domain=.doubleclick.net", "=; Max-Age=-1; path=/; domain=.doubleclick.net");

    /* renamed from: E1  reason: collision with root package name */
    public static final D7 f9850E1;

    /* renamed from: E2  reason: collision with root package name */
    public static final D7 f9851E2;

    /* renamed from: E3  reason: collision with root package name */
    public static final D7 f9852E3;

    /* renamed from: E4  reason: collision with root package name */
    public static final D7 f9853E4;

    /* renamed from: E5  reason: collision with root package name */
    public static final D7 f9854E5;
    public static final D7 E6 = D7.d(3600000, 3600000, "gads:timeout_query_json_cache:millis");
    public static final D7 E7;
    public static final D7 E8;
    public static final D7 E9 = new D7("gads:pact_navigation_event_to_request_channel", "1", "1");
    public static final D7 Ea;
    public static final D7 Eb;
    public static final D7 Ec;

    /* renamed from: F  reason: collision with root package name */
    public static final D7 f9855F = D7.c(10000, "gads:video_stream_cache:connect_timeout_millis", 10000);

    /* renamed from: F0  reason: collision with root package name */
    public static final D7 f9856F0;

    /* renamed from: F1  reason: collision with root package name */
    public static final D7 f9857F1;

    /* renamed from: F2  reason: collision with root package name */
    public static final D7 f9858F2;

    /* renamed from: F3  reason: collision with root package name */
    public static final D7 f9859F3;

    /* renamed from: F4  reason: collision with root package name */
    public static final D7 f9860F4 = D7.d(2000, 2000, "gads:debug_hold_gesture:time_millis");

    /* renamed from: F5  reason: collision with root package name */
    public static final D7 f9861F5;
    public static final D7 F6;
    public static final D7 F7;
    public static final D7 F8;
    public static final D7 F9 = new D7("gads:pact_active_exp_id:enabled", "[]", "[]");
    public static final D7 Fa;
    public static final D7 Fb;
    public static final D7 Fc;

    /* renamed from: G  reason: collision with root package name */
    public static final D7 f9862G = new D7("gads:video:metric_frame_hash_times", "", "");

    /* renamed from: G0  reason: collision with root package name */
    public static final D7 f9863G0;

    /* renamed from: G1  reason: collision with root package name */
    public static final D7 f9864G1;

    /* renamed from: G2  reason: collision with root package name */
    public static final D7 f9865G2;

    /* renamed from: G3  reason: collision with root package name */
    public static final D7 f9866G3;

    /* renamed from: G4  reason: collision with root package name */
    public static final D7 f9867G4 = new D7("gads:drx_debug:debug_device_linking_url", "https://www.google.com/dfp/linkDevice", "https://www.google.com/dfp/linkDevice");

    /* renamed from: G5  reason: collision with root package name */
    public static final D7 f9868G5;
    public static final D7 G6;
    public static final D7 G7;
    public static final D7 G8;
    public static final D7 G9;
    public static final D7 Ga;
    public static final D7 Gb;
    public static final D7 Gc;

    /* renamed from: H  reason: collision with root package name */
    public static final D7 f9869H = D7.d(500, 500, "gads:video:metric_frame_hash_time_leniency");

    /* renamed from: H0  reason: collision with root package name */
    public static final D7 f9870H0;

    /* renamed from: H1  reason: collision with root package name */
    public static final D7 f9871H1;

    /* renamed from: H2  reason: collision with root package name */
    public static final D7 f9872H2;
    public static final D7 H3;

    /* renamed from: H4  reason: collision with root package name */
    public static final D7 f9873H4 = new D7("gads:drx_debug:in_app_preview_status_url", "https://www.google.com/dfp/inAppPreview", "https://www.google.com/dfp/inAppPreview");

    /* renamed from: H5  reason: collision with root package name */
    public static final D7 f9874H5;
    public static final D7 H6;
    public static final D7 H7;
    public static final D7 H8 = new D7("gads:inspector:ui_url", "https://admob-gmats.uc.r.appspot.com/", "https://admob-gmats.uc.r.appspot.com/");
    public static final D7 H9 = D7.c(10, "gads:h5ads:max_num_ad_objects", 10);
    public static final D7 Ha;
    public static final D7 Hb;
    public static final D7 Hc;
    public static final D7 I;

    /* renamed from: I0  reason: collision with root package name */
    public static final D7 f9875I0;

    /* renamed from: I1  reason: collision with root package name */
    public static final D7 f9876I1;
    public static final D7 I2;

    /* renamed from: I3  reason: collision with root package name */
    public static final D7 f9877I3;

    /* renamed from: I4  reason: collision with root package name */
    public static final D7 f9878I4 = new D7("gads:drx_debug:debug_signal_status_url", "https://www.google.com/dfp/debugSignals", "https://www.google.com/dfp/debugSignals");

    /* renamed from: I5  reason: collision with root package name */
    public static final D7 f9879I5 = D7.d(3600000, 3600000, "gads:mobius_linking:sdk_side_cooldown_time_threshold:ms");
    public static final D7 I6;
    public static final D7 I7;
    public static final D7 I8 = D7.c(1000, "gads:inspector:max_ad_life_cycles", 1000);
    public static final D7 I9 = new D7("gads:h5ads:afma_prefix", "(window.AFMA_ReceiveMessage||function(msg,params){window.h5_iframe.contentWindow.postMessage({messageName:'receive_message_action',parameters:{messageName:msg,parameters:params}},'*');})", "(window.AFMA_ReceiveMessage||function(msg,params){window.h5_iframe.contentWindow.postMessage({messageName:'receive_message_action',parameters:{messageName:msg,parameters:params}},'*');})");
    public static final D7 Ia;
    public static final D7 Ib;
    public static final D7 Ic;

    /* renamed from: J  reason: collision with root package name */
    public static final D7 f9880J = D7.d(1000, 1000, "gads:video:surface_update_min_spacing_ms");

    /* renamed from: J0  reason: collision with root package name */
    public static final D7 f9881J0;

    /* renamed from: J1  reason: collision with root package name */
    public static final D7 f9882J1 = D7.c(204890000, "gads:native_ad_options_rtb:min_version", 204890000);

    /* renamed from: J2  reason: collision with root package name */
    public static final D7 f9883J2 = D7.c(-2, "gads:gestures:qst:enabled", -2);

    /* renamed from: J3  reason: collision with root package name */
    public static final D7 f9884J3 = D7.c(0, "gads:gass:impression_retry:count", 0);

    /* renamed from: J4  reason: collision with root package name */
    public static final D7 f9885J4 = new D7("gads:drx_debug:send_debug_data_url", "https://www.google.com/dfp/sendDebugData", "https://www.google.com/dfp/sendDebugData");

    /* renamed from: J5  reason: collision with root package name */
    public static final D7 f9886J5 = D7.c(26, "gads:adoverlay:b68684796:targeting_sdk:lower_bound", 26);
    public static final D7 J6;
    public static final D7 J7;
    public static final D7 J8 = D7.c(2000, "gads:inspector:ui_invocation_millis", 2000);
    public static final D7 J9;
    public static final D7 Ja;
    public static final D7 Jb;
    public static final D7 Jc;

    /* renamed from: K  reason: collision with root package name */
    public static final D7 f9887K;

    /* renamed from: K0  reason: collision with root package name */
    public static final D7 f9888K0;

    /* renamed from: K1  reason: collision with root package name */
    public static final D7 f9889K1;

    /* renamed from: K2  reason: collision with root package name */
    public static final D7 f9890K2 = D7.c(100, "gads:gestures:qst:to", 100);

    /* renamed from: K3  reason: collision with root package name */
    public static final D7 f9891K3 = D7.c(400, "gads:gass:impression_retry:delay_ms", 400);
    public static final D7 K4 = D7.c(5000, "gads:drx_debug:timeout_ms", 5000);

    /* renamed from: K5  reason: collision with root package name */
    public static final D7 f9892K5 = D7.c(999, "gads:adoverlay:b68684796:targeting_sdk:upper_bound", 999);
    public static final D7 K6;
    public static final D7 K7;
    public static final D7 K8;
    public static final D7 K9;
    public static final D7 Ka;
    public static final D7 Kb = D7.c(5000, "gads:telephony_signal_timeout_duration_in_ms", 5000);
    public static final D7 Kc;

    /* renamed from: L  reason: collision with root package name */
    public static final D7 f9893L;

    /* renamed from: L0  reason: collision with root package name */
    public static final D7 f9894L0;

    /* renamed from: L1  reason: collision with root package name */
    public static final D7 f9895L1;

    /* renamed from: L2  reason: collision with root package name */
    public static final D7 f9896L2 = D7.c(1000, "gads:signal:app_start:tw", 1000);

    /* renamed from: L3  reason: collision with root package name */
    public static final D7 f9897L3;

    /* renamed from: L4  reason: collision with root package name */
    public static final D7 f9898L4 = D7.c(1, "gad:pixel_dp_comparision_multiplier", 1);

    /* renamed from: L5  reason: collision with root package name */
    public static final D7 f9899L5 = D7.c(26, "gads:adoverlay:b68684796:sdk_int:lower_bound", 26);
    public static final D7 L6;
    public static final D7 L7;
    public static final D7 L8 = new D7(1, "gads:inspector:shake_strength", Float.valueOf(2.0f), Float.valueOf(2.0f), 3);
    public static final D7 L9;
    public static final D7 La;
    public static final D7 Lb = D7.c(5000, "gads:static_device_signal_timeout_duration_in_ms", 5000);
    public static final D7 Lc;

    /* renamed from: M  reason: collision with root package name */
    public static final D7 f9900M = D7.c(4, "gads:video:spinner:scale", 4);

    /* renamed from: M0  reason: collision with root package name */
    public static final D7 f9901M0 = D7.c(204890000, "gads:show_interstitial_with_context:min_version", 204890000);

    /* renamed from: M1  reason: collision with root package name */
    public static final D7 f9902M1;

    /* renamed from: M2  reason: collision with root package name */
    public static final D7 f9903M2;

    /* renamed from: M3  reason: collision with root package name */
    public static final D7 f9904M3 = new D7("gads:native:engine_url_with_protocol", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html");

    /* renamed from: M4  reason: collision with root package name */
    public static final D7 f9905M4;

    /* renamed from: M5  reason: collision with root package name */
    public static final D7 f9906M5 = D7.c(27, "gads:adoverlay:b68684796:sdk_int:upper_bound", 27);
    public static final D7 M6 = new D7("gad:scar_gks:enabled_list", "2", "2");
    public static final D7 M7 = D7.c(808, "gads:policy_validator_layoutparam:flags", 808);
    public static final D7 M8 = D7.c(500, "gads:inspector:shake_interval", 500);
    public static final D7 M9;
    public static final D7 Ma;
    public static final D7 Mb = D7.c(5000, "gads:shared_pref_signal_timeout_duration_in_ms", 5000);
    public static final D7 Mc = new D7("gads:hsdp_intent_url_pattern", "(https?:\\/\\/play\\.google\\.com\\/d\\/?).*", "(https?:\\/\\/play\\.google\\.com\\/d\\/?).*");

    /* renamed from: N  reason: collision with root package name */
    public static final D7 f9907N = D7.d(50, 50, "gads:video:spinner:jank_threshold_ms");

    /* renamed from: N0  reason: collision with root package name */
    public static final D7 f9908N0;

    /* renamed from: N1  reason: collision with root package name */
    public static final D7 f9909N1;

    /* renamed from: N2  reason: collision with root package name */
    public static final D7 f9910N2 = D7.c(5000, "gads:msa:ait:to", 5000);

    /* renamed from: N3  reason: collision with root package name */
    public static final D7 f9911N3 = new D7("gads:native:video_url_with_protocol", "https://imasdk.googleapis.com/admob/sdkloader/native_video.html", "https://imasdk.googleapis.com/admob/sdkloader/native_video.html");

    /* renamed from: N4  reason: collision with root package name */
    public static final D7 f9912N4;

    /* renamed from: N5  reason: collision with root package name */
    public static final D7 f9913N5;
    public static final D7 N6;
    public static final D7 N7;
    public static final D7 N8 = D7.c(3000, "gads:inspector:shake_reset_time_ms", 3000);
    public static final D7 N9 = D7.c(233012000, "gads:minimum_ara_api_granular_version", 233012000);
    public static final D7 Na;
    public static final D7 Nb = D7.c(5000, "gads:sdk_environment_signal_timeout_duration_in_ms", 5000);
    public static final D7 Nc;

    /* renamed from: O  reason: collision with root package name */
    public static final D7 f9914O;
    public static final D7 O0;

    /* renamed from: O1  reason: collision with root package name */
    public static final D7 f9915O1;

    /* renamed from: O2  reason: collision with root package name */
    public static final D7 f9916O2;

    /* renamed from: O3  reason: collision with root package name */
    public static final D7 f9917O3 = D7.c(10, "gads:native_video_load_timeout", 10);

    /* renamed from: O4  reason: collision with root package name */
    public static final D7 f9918O4;

    /* renamed from: O5  reason: collision with root package name */
    public static final D7 f9919O5;
    public static final D7 O6;
    public static final D7 O7 = D7.c(350, "gads:policy_validator_overlay_width:dp", 350);
    public static final D7 O8 = D7.c(3, "gads:inspector:shake_count", 3);
    public static final D7 O9;
    public static final D7 Oa;
    public static final D7 Ob = D7.c(5000, "gads:scion_signal_timeout_duration_in_ms", 5000);
    public static final D7 Oc;

    /* renamed from: P  reason: collision with root package name */
    public static final D7 f9920P = new D7("gads:video:codec_query_mime_types", "", "");

    /* renamed from: P0  reason: collision with root package name */
    public static final D7 f9921P0;

    /* renamed from: P1  reason: collision with root package name */
    public static final D7 f9922P1 = D7.c(15301000, "gads:adapter_initialization:min_sdk_version", 15301000);

    /* renamed from: P2  reason: collision with root package name */
    public static final D7 f9923P2;

    /* renamed from: P3  reason: collision with root package name */
    public static final D7 f9924P3 = new D7("gads:ad_choices_content_description", "Ad Choices Icon", "Ad Choices Icon");

    /* renamed from: P4  reason: collision with root package name */
    public static final D7 f9925P4;

    /* renamed from: P5  reason: collision with root package name */
    public static final D7 f9926P5;
    public static final D7 P6;
    public static final D7 P7 = D7.c(140, "gads:policy_validator_overlay_height:dp", 140);
    public static final D7 P8;
    public static final D7 P9;
    public static final D7 Pa;
    public static final D7 Pb = D7.c(5000, "gads:per_app_id_signal_timeout_duration_in_ms", 5000);
    public static final D7 Pc;

    /* renamed from: Q  reason: collision with root package name */
    public static final D7 f9927Q = D7.c(16, "gads:video:codec_query_minimum_version", 16);

    /* renamed from: Q0  reason: collision with root package name */
    public static final D7 f9928Q0;

    /* renamed from: Q1  reason: collision with root package name */
    public static final D7 f9929Q1 = D7.d(30, 30, "gads:adapter_initialization:timeout");

    /* renamed from: Q2  reason: collision with root package name */
    public static final D7 f9930Q2;

    /* renamed from: Q3  reason: collision with root package name */
    public static final D7 f9931Q3;

    /* renamed from: Q4  reason: collision with root package name */
    public static final D7 f9932Q4;

    /* renamed from: Q5  reason: collision with root package name */
    public static final D7 f9933Q5 = new D7("gads:sp:json_string", "[{\"sk\":\"personalized_ad_status\",\"type\":0,\"bk\":\"personalized_ad_status\"},{\"sk\":\"IABConsent_CMPPresent\",\"type\":2,\"bk\":\"IABConsent_CMPPresent\"},{\"sk\":\"IABConsent_SubjectToGDPR\",\"type\":0,\"bk\":\"IABConsent_SubjectToGDPR\"},{\"sk\":\"IABConsent_ConsentString\",\"type\":0,\"bk\":\"IABConsent_ConsentString\"},{\"sk\":\"IABConsent_ParsedPurposeConsents\",\"type\":0,\"bk\":\"IABConsent_ParsedPurposeConsents\"},{\"sk\":\"IABConsent_ParsedVendorConsents\",\"type\":0,\"bk\":\"IABConsent_ParsedVendorConsents\"},{\"sk\":\"IABTCF_TCString\",\"type\":0,\"bk\":\"IABTCF_TCString\"},{\"sk\":\"IABTCF_CmpSdkID\",\"type\":1,\"bk\":\"IABTCF_CmpSdkID\"},{\"sk\":\"IABTCF_gdprApplies\",\"type\":1,\"bk\":\"IABTCF_gdprApplies\"},{\"sk\":\"IABTCF_PolicyVersion\",\"type\":1,\"bk\":\"IABTCF_PolicyVersion\"},{\"sk\":\"IABTCF_PurposeConsents\",\"type\":0,\"bk\":\"IABTCF_PurposeConsents\"},{\"sk\":\"IABUSPrivacy_String\",\"type\":0,\"bk\":\"IABUSPrivacy_String\"},{\"sk\":\"IABTCF_AddtlConsent\",\"type\":0,\"bk\":\"IABTCF_AddtlConsent\"},{\"sk\":\"IABGPP_HDR_GppString\",\"type\":0,\"bk\":\"IABGPP_HDR_GppString\"},{\"sk\":\"IABGPP_GppSID\",\"type\":0,\"bk\":\"IABGPP_GppSID\"},{\"sk\":\"UPTC_UptcString\",\"type\":0,\"bk\":\"UPTC_UptcString\"},{\"sk\":\"gad_rdp\",\"type\":1,\"bk\":\"gad_rdp\"},{\"sk\":\"gad_has_consent_for_cookies\",\"type\":1,\"bk\":\"gad_has_consent_for_cookies\"}]", "[{\"sk\":\"personalized_ad_status\",\"type\":0,\"bk\":\"personalized_ad_status\"},{\"sk\":\"IABConsent_CMPPresent\",\"type\":2,\"bk\":\"IABConsent_CMPPresent\"},{\"sk\":\"IABConsent_SubjectToGDPR\",\"type\":0,\"bk\":\"IABConsent_SubjectToGDPR\"},{\"sk\":\"IABConsent_ConsentString\",\"type\":0,\"bk\":\"IABConsent_ConsentString\"},{\"sk\":\"IABConsent_ParsedPurposeConsents\",\"type\":0,\"bk\":\"IABConsent_ParsedPurposeConsents\"},{\"sk\":\"IABConsent_ParsedVendorConsents\",\"type\":0,\"bk\":\"IABConsent_ParsedVendorConsents\"},{\"sk\":\"IABTCF_TCString\",\"type\":0,\"bk\":\"IABTCF_TCString\"},{\"sk\":\"IABTCF_CmpSdkID\",\"type\":1,\"bk\":\"IABTCF_CmpSdkID\"},{\"sk\":\"IABTCF_gdprApplies\",\"type\":1,\"bk\":\"IABTCF_gdprApplies\"},{\"sk\":\"IABTCF_PolicyVersion\",\"type\":1,\"bk\":\"IABTCF_PolicyVersion\"},{\"sk\":\"IABTCF_PurposeConsents\",\"type\":0,\"bk\":\"IABTCF_PurposeConsents\"},{\"sk\":\"IABUSPrivacy_String\",\"type\":0,\"bk\":\"IABUSPrivacy_String\"},{\"sk\":\"IABTCF_AddtlConsent\",\"type\":0,\"bk\":\"IABTCF_AddtlConsent\"},{\"sk\":\"IABGPP_HDR_GppString\",\"type\":0,\"bk\":\"IABGPP_HDR_GppString\"},{\"sk\":\"IABGPP_GppSID\",\"type\":0,\"bk\":\"IABGPP_GppSID\"},{\"sk\":\"UPTC_UptcString\",\"type\":0,\"bk\":\"UPTC_UptcString\"},{\"sk\":\"gad_rdp\",\"type\":1,\"bk\":\"gad_rdp\"},{\"sk\":\"gad_has_consent_for_cookies\",\"type\":1,\"bk\":\"gad_has_consent_for_cookies\"}]");
    public static final D7 Q6 = D7.c(60000, "gads:gbid_type_two_serving_fetch_timeout:millis", 60000);
    public static final D7 Q7;
    public static final D7 Q8 = new D7(1, "gads:inspector:flick_rotation_threshold", Float.valueOf(45.0f), Float.valueOf(45.0f), 3);
    public static final D7 Q9;
    public static final D7 Qa;
    public static final D7 Qb = D7.c(5000, "gads:app_permissions_signal_timeout_duration_in_ms", 5000);
    public static final D7 Qc;

    /* renamed from: R  reason: collision with root package name */
    public static final D7 f9934R = new D7("gad:mraid:url_banner", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_banner.js", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_banner.js");

    /* renamed from: R0  reason: collision with root package name */
    public static final D7 f9935R0;

    /* renamed from: R1  reason: collision with root package name */
    public static final D7 f9936R1 = D7.d(10, 10, "gads:adapter_initialization:cld_timeout");

    /* renamed from: R2  reason: collision with root package name */
    public static final D7 f9937R2;

    /* renamed from: R3  reason: collision with root package name */
    public static final D7 f9938R3;

    /* renamed from: R4  reason: collision with root package name */
    public static final D7 f9939R4 = D7.c(20, "gad:interstitial:close_button_padding_dip", 20);

    /* renamed from: R5  reason: collision with root package name */
    public static final D7 f9940R5;
    public static final D7 R6 = D7.c(3, "gads:gbid_type_two_serving_fetch_retries", 3);
    public static final D7 R7;
    public static final D7 R8 = D7.c(3000, "gads:inspector:flick_reset_time_ms", 3000);
    public static final D7 R9;
    public static final D7 Ra;
    public static final D7 Rb = D7.c(5000, "gads:omid_signal_timeout_duration_in_ms", 5000);
    public static final D7 Rc;

    /* renamed from: S  reason: collision with root package name */
    public static final D7 f9941S = new D7("gad:mraid:url_expanded_banner", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_expanded_banner.js", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_expanded_banner.js");

    /* renamed from: S0  reason: collision with root package name */
    public static final D7 f9942S0 = new D7("gads:webview_cookie_url", "https://googleads.g.doubleclick.net", "https://googleads.g.doubleclick.net");

    /* renamed from: S1  reason: collision with root package name */
    public static final D7 f9943S1;

    /* renamed from: S2  reason: collision with root package name */
    public static final D7 f9944S2;

    /* renamed from: S3  reason: collision with root package name */
    public static final D7 f9945S3;

    /* renamed from: S4  reason: collision with root package name */
    public static final D7 f9946S4;
    public static final D7 S5 = D7.c(1048576, "gads:nativeads:image:sample:pixels", 1048576);
    public static final D7 S6;
    public static final D7 S7;
    public static final D7 S8 = D7.c(2, "gads:inspector:flick_count", 2);
    public static final D7 S9 = new D7("gads:attr_reporting_supported", "ase=3", "ase=3");
    public static final D7 Sa;
    public static final D7 Sb = D7.c(5000, "gads:memory_signal_timeout_duration_in_ms", 5000);
    public static final D7 Sc;

    /* renamed from: T  reason: collision with root package name */
    public static final D7 f9947T = new D7("gad:mraid:url_interstitial", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_interstitial.js", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_interstitial.js");

    /* renamed from: T0  reason: collision with root package name */
    public static final D7 f9948T0;

    /* renamed from: T1  reason: collision with root package name */
    public static final D7 f9949T1;

    /* renamed from: T2  reason: collision with root package name */
    public static final D7 f9950T2;

    /* renamed from: T3  reason: collision with root package name */
    public static final D7 f9951T3;

    /* renamed from: T4  reason: collision with root package name */
    public static final D7 f9952T4;

    /* renamed from: T5  reason: collision with root package name */
    public static final D7 f9953T5;
    public static final D7 T6;
    public static final D7 T7;
    public static final D7 T8 = D7.c(256, "gads:inspector:icon_width_px", 256);
    public static final D7 T9 = new D7("gads:attr_reporting_debug_key", "uk", "uk");
    public static final D7 Ta = D7.c(221080000, "gads:v46_granular_version", 221080000);
    public static final D7 Tb = D7.c(5000, "gads:inspector_signal_timeout_duration_in_ms", 5000);
    public static final D7 Tc;
    public static final D7 U = new D7("gad:mraid:version", "3.0", "3.0");

    /* renamed from: U0  reason: collision with root package name */
    public static final D7 f9954U0;

    /* renamed from: U1  reason: collision with root package name */
    public static final D7 f9955U1;

    /* renamed from: U2  reason: collision with root package name */
    public static final D7 f9956U2;

    /* renamed from: U3  reason: collision with root package name */
    public static final D7 f9957U3;

    /* renamed from: U4  reason: collision with root package name */
    public static final D7 f9958U4;

    /* renamed from: U5  reason: collision with root package name */
    public static final D7 f9959U5;
    public static final D7 U6;
    public static final D7 U7;
    public static final D7 U8 = D7.c(256, "gads:inspector:icon_height_px", 256);
    public static final D7 U9 = new D7("gads:attr_reporting_nis", "nis", "nis");
    public static final D7 Ua = D7.c(221909000, "gads:v48_granular_version", 221909000);
    public static final D7 Ub = D7.c(5000, "gads:debug_signal_timeout_duration_in_ms", 5000);

    /* renamed from: V  reason: collision with root package name */
    public static final D7 f9960V;

    /* renamed from: V0  reason: collision with root package name */
    public static final D7 f9961V0;

    /* renamed from: V1  reason: collision with root package name */
    public static final D7 f9962V1;

    /* renamed from: V2  reason: collision with root package name */
    public static final D7 f9963V2;

    /* renamed from: V3  reason: collision with root package name */
    public static final D7 f9964V3;

    /* renamed from: V4  reason: collision with root package name */
    public static final D7 f9965V4;

    /* renamed from: V5  reason: collision with root package name */
    public static final D7 f9966V5 = D7.c(100, "gads:offline_signaling:log_maximum", 100);
    public static final D7 V6;
    public static final D7 V7 = new D7("gads:server_transaction_source:list", "Network", "Network");
    public static final D7 V8;
    public static final D7 V9 = new D7("gads:attr_reporting_source_registered_platform", "asr", "asr");
    public static final D7 Va;
    public static final D7 Vb = D7.c(5000, "gads:consent_signal_timeout_duration_in_ms", 5000);

    /* renamed from: W  reason: collision with root package name */
    public static final D7 f9967W;

    /* renamed from: W0  reason: collision with root package name */
    public static final D7 f9968W0 = D7.d(500, 500, "gads:app_activity_tracker:notify_background_listeners_delay_ms");

    /* renamed from: W1  reason: collision with root package name */
    public static final D7 f9969W1 = D7.d(614400, 614400, "gads:video:range_http_data_source_high_water_mark");

    /* renamed from: W2  reason: collision with root package name */
    public static final D7 f9970W2 = D7.d(2000, 2000, "gads:app_set_id_info_signal:timeout:millis");

    /* renamed from: W3  reason: collision with root package name */
    public static final D7 f9971W3;

    /* renamed from: W4  reason: collision with root package name */
    public static final D7 f9972W4;

    /* renamed from: W5  reason: collision with root package name */
    public static final D7 f9973W5;
    public static final D7 W6;
    public static final D7 W7;
    public static final D7 W8;
    public static final D7 W9 = new D7("gads:attr_reporting_domain_overwrite", "asrd=1", "asrd=1");
    public static final D7 Wa;
    public static final D7 Wb = D7.c(5000, "gads:cache_key_generation_signal_timeout_duration_in_ms", 5000);

    /* renamed from: X  reason: collision with root package name */
    public static final D7 f9974X;
    public static final D7 X0;
    public static final D7 X1 = D7.d(102400, 102400, "gads:video:range_http_data_source_low_water_mark");

    /* renamed from: X2  reason: collision with root package name */
    public static final D7 f9975X2;

    /* renamed from: X3  reason: collision with root package name */
    public static final D7 f9976X3;

    /* renamed from: X4  reason: collision with root package name */
    public static final D7 f9977X4 = D7.c(8, "gad:http_redirect_max_count:times", 8);
    public static final D7 X5;
    public static final D7 X6;
    public static final D7 X7;
    public static final D7 X8;
    public static final D7 X9 = new D7("gads:attr_reporting_redirect_url", "www.googleadservices.com", "www.googleadservices.com");
    public static final D7 Xa;
    public static final D7 Xb = D7.c(5000, "gads:battery_signal_timeout_duration_in_ms", 5000);

    /* renamed from: Y  reason: collision with root package name */
    public static final D7 f9978Y = D7.c(100, "gads:content_vertical_fingerprint_number", 100);

    /* renamed from: Y0  reason: collision with root package name */
    public static final D7 f9979Y0 = D7.d(2000, 2000, "gads:adid_values_in_adrequest:timeout");

    /* renamed from: Y1  reason: collision with root package name */
    public static final D7 f9980Y1;

    /* renamed from: Y2  reason: collision with root package name */
    public static final D7 f9981Y2;

    /* renamed from: Y3  reason: collision with root package name */
    public static final D7 f9982Y3;

    /* renamed from: Y4  reason: collision with root package name */
    public static final D7 f9983Y4;
    public static final D7 Y5;
    public static final D7 Y6 = new D7("gads:scar_v2:user_agent:key", "ua", "ua");
    public static final D7 Y7 = D7.c(202006000, "gads:ad_error_api:min_version", 202006000);
    public static final D7 Y8;
    public static final D7 Y9 = D7.c(1000, "gads:attr_reporting_timeout_duration_millis", 1000);
    public static final D7 Ya = D7.c(16, "gads:core_bg_thread_pool_size", 16);
    public static final D7 Yb = D7.c(5000, "gads:audio_signal_timeout_duration_in_ms", 5000);

    /* renamed from: Z  reason: collision with root package name */
    public static final D7 f9984Z = D7.c(23, "gads:content_vertical_fingerprint_bits", 23);

    /* renamed from: Z0  reason: collision with root package name */
    public static final D7 f9985Z0;

    /* renamed from: Z1  reason: collision with root package name */
    public static final D7 f9986Z1;

    /* renamed from: Z2  reason: collision with root package name */
    public static final D7 f9987Z2;

    /* renamed from: Z3  reason: collision with root package name */
    public static final D7 f9988Z3;

    /* renamed from: Z4  reason: collision with root package name */
    public static final D7 f9989Z4 = D7.c(1000, "gads:omid:destroy_webview_delay", 1000);
    public static final D7 Z5;
    public static final D7 Z6;
    public static final D7 Z7;
    public static final D7 Z8;
    public static final D7 Z9;
    public static final D7 Za;
    public static final D7 Zb = D7.c(5000, "gads:attribution_reporting_supported_signal_timeout_duration_in_ms", 5000);

    /* renamed from: a  reason: collision with root package name */
    public static final D7 f9990a = new D7("gads:sdk_core_location:client:html", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/sdk-core-v40-impl.html", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/sdk-core-v40-impl.html");

    /* renamed from: a0  reason: collision with root package name */
    public static final D7 f9991a0 = D7.c(3, "gads:content_vertical_fingerprint_ngram", 3);

    /* renamed from: a1  reason: collision with root package name */
    public static final D7 f9992a1 = D7.d(5000, 5000, "gads:ad_overlay:delay_page_close_timeout_ms");

    /* renamed from: a2  reason: collision with root package name */
    public static final D7 f9993a2;

    /* renamed from: a3  reason: collision with root package name */
    public static final D7 f9994a3;

    /* renamed from: a4  reason: collision with root package name */
    public static final D7 f9995a4;

    /* renamed from: a5  reason: collision with root package name */
    public static final D7 f9996a5;
    public static final D7 a6;
    public static final D7 a7 = new D7("gads:scar_v2:prior_click_count:key", "pcc", "pcc");
    public static final D7 a8;
    public static final D7 a9;
    public static final D7 aa;
    public static final D7 ab;
    public static final D7 ac = D7.c(5000, "gads:ad_size_parcel_signal_timeout_duration_in_ms", 5000);

    /* renamed from: b  reason: collision with root package name */
    public static final D7 f9997b = D7.c(10000, "gads:js_eng_load_gmsg:timeout_millis", 10000);

    /* renamed from: b0  reason: collision with root package name */
    public static final D7 f9998b0 = new D7("gads:content_fetch_view_tag_id", "googlebot", "googlebot");

    /* renamed from: b1  reason: collision with root package name */
    public static final D7 f9999b1;

    /* renamed from: b2  reason: collision with root package name */
    public static final D7 f10000b2;

    /* renamed from: b3  reason: collision with root package name */
    public static final D7 f10001b3;

    /* renamed from: b4  reason: collision with root package name */
    public static final D7 f10002b4;

    /* renamed from: b5  reason: collision with root package name */
    public static final D7 f10003b5;
    public static final D7 b6 = D7.c(0, "gads:rewarded_precache_pool:count", 0);
    public static final D7 b7 = new D7("gads:scar_v2:pings_from_gma:key", "is_gma", "is_gma");
    public static final D7 b8 = D7.c(202510000, "gads:mediation_no_fill_error:min_version", 202510000);
    public static final D7 b9 = D7.d(20971520, 20971520, "gads:inspector:max_ad_response_logs_bytes");
    public static final D7 ba;
    public static final D7 bb;
    public static final D7 bc = D7.c(5000, "gads:ad_response_key_signal_timeout_duration_in_ms", 5000);

    /* renamed from: c  reason: collision with root package name */
    public static final D7 f10004c = D7.c(60000, "gads:js_eng_full_load:timeout_millis", 60000);

    /* renamed from: c0  reason: collision with root package name */
    public static final D7 f10005c0 = new D7("gads:content_fetch_exclude_view_tag", "none", "none");

    /* renamed from: c1  reason: collision with root package name */
    public static final D7 f10006c1;
    public static final D7 c2;

    /* renamed from: c3  reason: collision with root package name */
    public static final D7 f10007c3;

    /* renamed from: c4  reason: collision with root package name */
    public static final D7 f10008c4;

    /* renamed from: c5  reason: collision with root package name */
    public static final D7 f10009c5;
    public static final D7 c6 = D7.c(0, "gads:interstitial_precache_pool:count", 0);
    public static final D7 c7;
    public static final D7 c8;
    public static final D7 c9;
    public static final D7 ca = D7.c(233012000, "gads:minimum_topics_api_granular_version", 233012000);
    public static final D7 cb;
    public static final D7 cc = D7.c(5000, "gads:adapter_versions_signal_timeout_duration_in_ms", 5000);

    /* renamed from: d  reason: collision with root package name */
    public static final D7 f10010d = new D7("gads:video_exo_player:version", "3", "3");

    /* renamed from: d0  reason: collision with root package name */
    public static final D7 f10011d0;

    /* renamed from: d1  reason: collision with root package name */
    public static final D7 f10012d1;

    /* renamed from: d2  reason: collision with root package name */
    public static final D7 f10013d2;

    /* renamed from: d3  reason: collision with root package name */
    public static final D7 f10014d3;

    /* renamed from: d4  reason: collision with root package name */
    public static final D7 f10015d4 = D7.c(500, "gads:include_time_since_last_cld_update_timeout:ms", 500);

    /* renamed from: d5  reason: collision with root package name */
    public static final D7 f10016d5 = new D7("gads:omid_settings_js_session_service_override_key", "javascript_session_service_enabled", "javascript_session_service_enabled");
    public static final D7 d6 = new D7("gads:rewarded_precache_pool:discard_strategy", "lru", "lru");
    public static final D7 d7 = new D7("gads:scar:google_click_paths", "/aclk,/pcs/click,/dbm/clk", "/aclk,/pcs/click,/dbm/clk");
    public static final D7 d8 = D7.c(1, "gads:offline_database_version:version", 1);
    public static final D7 d9;
    public static final D7 da = D7.c(33, "gads:minimum_topics_api_android_version", 33);
    public static final D7 db;
    public static final D7 dc = D7.c(5000, "gads:cld_signal_timeout_duration_in_ms", 5000);

    /* renamed from: e  reason: collision with root package name */
    public static final D7 f10017e = D7.c(8000, "gads:video_exo_player:connect_timeout", 8000);

    /* renamed from: e0  reason: collision with root package name */
    public static final D7 f10018e0;

    /* renamed from: e1  reason: collision with root package name */
    public static final D7 f10019e1 = new D7("gads:close_button_asset_name", "white", "white");

    /* renamed from: e2  reason: collision with root package name */
    public static final D7 f10020e2;

    /* renamed from: e3  reason: collision with root package name */
    public static final D7 f10021e3;
    public static final D7 e4;

    /* renamed from: e5  reason: collision with root package name */
    public static final D7 f10022e5;
    public static final D7 e6 = new D7("gads:interstitial_precache_pool:discard_strategy", "lru", "lru");
    public static final D7 e7 = new D7("gads:scar:google_click_domain_suffixes", ".doubleclick.net,.googleadservices.com", ".doubleclick.net,.googleadservices.com");
    public static final D7 e8;
    public static final D7 e9;
    public static final D7 ea;
    public static final D7 eb;
    public static final D7 ec = D7.c(5000, "gads:ad_key_signal_timeout_duration_in_ms", 5000);

    /* renamed from: f  reason: collision with root package name */
    public static final D7 f10023f = D7.c(8000, "gads:video_exo_player:read_timeout", 8000);

    /* renamed from: f0  reason: collision with root package name */
    public static final D7 f10024f0;

    /* renamed from: f1  reason: collision with root package name */
    public static final D7 f10025f1 = D7.d(0, 0, "gads:close_button_fade_in_duration_ms");

    /* renamed from: f2  reason: collision with root package name */
    public static final D7 f10026f2;

    /* renamed from: f3  reason: collision with root package name */
    public static final D7 f10027f3;

    /* renamed from: f4  reason: collision with root package name */
    public static final D7 f10028f4 = D7.d(7200000, 7200000, "gads:fetch_app_settings_using_cld:refresh_interval_ms");

    /* renamed from: f5  reason: collision with root package name */
    public static final D7 f10029f5;
    public static final D7 f6 = new D7("gads:rewarded_precache_pool:cache_start_trigger", "onAdClosed", "onAdClosed");
    public static final D7 f7 = new D7("gads:scar:google_view_paths", "/pagead/adview,/pcs/view,/pagead/conversion,/dbm/ad", "/pagead/adview,/pcs/view,/pagead/conversion,/dbm/ad");
    public static final D7 f8;
    public static final D7 f9;
    public static final D7 fa;
    public static final D7 fb;
    public static final D7 fc = D7.c(5000, "gads:hardware_acceleration_signal_timeout_duration_in_ms", 5000);

    /* renamed from: g  reason: collision with root package name */
    public static final D7 f10030g = D7.c(1048576, "gads:video_exo_player:loading_check_interval", 1048576);

    /* renamed from: g0  reason: collision with root package name */
    public static final D7 f10031g0;

    /* renamed from: g1  reason: collision with root package name */
    public static final D7 f10032g1;

    /* renamed from: g2  reason: collision with root package name */
    public static final D7 f10033g2;

    /* renamed from: g3  reason: collision with root package name */
    public static final D7 f10034g3;

    /* renamed from: g4  reason: collision with root package name */
    public static final D7 f10035g4 = D7.d(2000, 2000, "gads:parental_controls:timeout");

    /* renamed from: g5  reason: collision with root package name */
    public static final D7 f10036g5;
    public static final D7 g6 = new D7("gads:interstitial_precache_pool:cache_start_trigger", "onAdClosed", "onAdClosed");
    public static final D7 g7 = new D7("gads:scar:google_view_domain_suffixes", ".doubleclick.net,.googleadservices.com,.googlesyndication.com", ".doubleclick.net,.googleadservices.com,.googlesyndication.com");
    public static final D7 g8;
    public static final D7 g9;
    public static final D7 ga = D7.c(500, "gads:topics_signal_timeout_duration_in_ms", 500);
    public static final D7 gb;
    public static final D7 gc = D7.c(5000, "gads:ad_shield_signal_timeout_duration_in_ms", 5000);

    /* renamed from: h  reason: collision with root package name */
    public static final D7 f10037h = D7.c(Integer.MAX_VALUE, "gads:video_exo_player:exo_player_precache_limit", Integer.MAX_VALUE);

    /* renamed from: h0  reason: collision with root package name */
    public static final D7 f10038h0;

    /* renamed from: h1  reason: collision with root package name */
    public static final D7 f10039h1;

    /* renamed from: h2  reason: collision with root package name */
    public static final D7 f10040h2;

    /* renamed from: h3  reason: collision with root package name */
    public static final D7 f10041h3 = D7.c(223712000, "gads:signal:paid_v2_min_client_jar_version", 223712000);

    /* renamed from: h4  reason: collision with root package name */
    public static final D7 f10042h4;

    /* renamed from: h5  reason: collision with root package name */
    public static final D7 f10043h5;
    public static final D7 h6 = D7.c(1, "gads:rewarded_precache_pool:size", 1);
    public static final D7 h7;
    public static final D7 h8;
    public static final D7 h9;
    public static final D7 ha;
    public static final D7 hb;
    public static final D7 hc = D7.c(5000, "gads:gbid_signal_timeout_duration_in_ms", 5000);

    /* renamed from: i  reason: collision with root package name */
    public static final D7 f10044i = D7.c(Integer.MAX_VALUE, "gads:video_exo_player:byte_buffer_precache_limit", Integer.MAX_VALUE);

    /* renamed from: i0  reason: collision with root package name */
    public static final D7 f10045i0 = new D7("gads:sai:click_ping_schema_v2", "^[^?]*(/aclk\\?|/pcs/click\\?).*", "^[^?]*(/aclk\\?|/pcs/click\\?).*");

    /* renamed from: i1  reason: collision with root package name */
    public static final D7 f10046i1;

    /* renamed from: i2  reason: collision with root package name */
    public static final D7 f10047i2;

    /* renamed from: i3  reason: collision with root package name */
    public static final D7 f10048i3;

    /* renamed from: i4  reason: collision with root package name */
    public static final D7 f10049i4;

    /* renamed from: i5  reason: collision with root package name */
    public static final D7 f10050i5;
    public static final D7 i6 = D7.c(1, "gads:interstitial_precache_pool:size", 1);
    public static final D7 i7;
    public static final D7 i8;
    public static final D7 i9;
    public static final D7 ia;
    public static final D7 ib;
    public static final D7 ic = D7.c(5000, "gads:mobius_signal_timeout_duration_in_ms", 5000);
    public static final D7 j = D7.c(0, "gads:video_exo_player_socket_receive_buffer_size", 0);

    /* renamed from: j0  reason: collision with root package name */
    public static final D7 f10051j0 = new D7("gads:sai:impression_ping_schema_v2", "^[^?]*(/adview|/pcs/view).*", "^[^?]*(/adview|/pcs/view).*");

    /* renamed from: j1  reason: collision with root package name */
    public static final D7 f10052j1 = D7.c(60, "gads:banner_refresh_time:seconds", 60);

    /* renamed from: j2  reason: collision with root package name */
    public static final D7 f10053j2;

    /* renamed from: j3  reason: collision with root package name */
    public static final D7 f10054j3 = new D7("gads:ad_manager_ad_unit_pattern", "^\\/[0-9]*\\/.*|^\\/[0-9]*,[0-9]*\\/.*", "^\\/[0-9]*\\/.*|^\\/[0-9]*,[0-9]*\\/.*");

    /* renamed from: j4  reason: collision with root package name */
    public static final D7 f10055j4;
    public static final D7 j5;
    public static final D7 j6 = D7.c(1200, "gads:rewarded_precache_pool:ad_time_limit", 1200);
    public static final D7 j7;
    public static final D7 j8 = D7.c(0, "gads:notification_priority:level", 0);
    public static final D7 j9 = new D7("gads:inspector:user_shared_preference_keys_csv", "IABTCF_AddtlConsent,IABTCF_gdprApplies,IABTCF_TCString", "IABTCF_AddtlConsent,IABTCF_gdprApplies,IABTCF_TCString");
    public static final D7 ja = new D7("gads:topics_consent:shared_preference_key_list", "{  \"__default__\": [    \"IABTCF_TCString\",    \"gad_has_consent_for_cookies\",    \"gad_rdp\",    \"personalized_ad_status\",    \"IABUSPrivacy_String\",    \"UPTC_UptcString\",  ]}", "{  \"__default__\": [    \"IABTCF_TCString\",    \"gad_has_consent_for_cookies\",    \"gad_rdp\",    \"personalized_ad_status\",    \"IABUSPrivacy_String\",    \"UPTC_UptcString\",  ]}");
    public static final D7 jb;
    public static final D7 jc = D7.c(5000, "gads:banner_refresh_signal_timeout_duration_in_ms", 5000);

    /* renamed from: k  reason: collision with root package name */
    public static final D7 f10056k = D7.c(-1, "gads:video_exo_player:min_retry_count", -1);
    public static final D7 k0;

    /* renamed from: k1  reason: collision with root package name */
    public static final D7 f10057k1;

    /* renamed from: k2  reason: collision with root package name */
    public static final D7 f10058k2;

    /* renamed from: k3  reason: collision with root package name */
    public static final D7 f10059k3 = new D7("gads:ad_mob_ad_unit_pattern", "^(ca-app-pub-[a-zA-Z0-9\\-]+)\\/([a-zA-Z0-9_\\-]+)(\\/.*)?$", "^(ca-app-pub-[a-zA-Z0-9\\-]+)\\/([a-zA-Z0-9_\\-]+)(\\/.*)?$");

    /* renamed from: k4  reason: collision with root package name */
    public static final D7 f10060k4;
    public static final D7 k5;
    public static final D7 k6 = D7.c(1200, "gads:interstitial_precache_pool:ad_time_limit", 1200);
    public static final D7 k7;
    public static final D7 k8 = D7.c(3, "gads:notification_importance:level", 3);
    public static final D7 k9;
    public static final D7 ka;
    public static final D7 kb;
    public static final D7 kc = D7.c(5000, "gads:afai_signal_timeout_duration_in_ms", 5000);

    /* renamed from: l  reason: collision with root package name */
    public static final D7 f10061l;

    /* renamed from: l0  reason: collision with root package name */
    public static final D7 f10062l0;

    /* renamed from: l1  reason: collision with root package name */
    public static final D7 f10063l1;

    /* renamed from: l2  reason: collision with root package name */
    public static final D7 f10064l2;

    /* renamed from: l3  reason: collision with root package name */
    public static final D7 f10065l3;

    /* renamed from: l4  reason: collision with root package name */
    public static final D7 f10066l4;
    public static final D7 l5;
    public static final D7 l6 = new D7("gads:rewarded_precache_pool:schema", "customTargeting,npa,tagForChildDirectedTreatment,tagForUnderAgeOfConsent,maxAdContentRating", "customTargeting,npa,tagForChildDirectedTreatment,tagForUnderAgeOfConsent,maxAdContentRating");
    public static final D7 l7;
    public static final D7 l8;
    public static final D7 l9;
    public static final D7 la;
    public static final D7 lb;
    public static final D7 lc;

    /* renamed from: m  reason: collision with root package name */
    public static final D7 f10067m;

    /* renamed from: m0  reason: collision with root package name */
    public static final D7 f10068m0 = new D7("gads:sai:ad_event_id_macro_name", "%5Bgw_fbsaeid%5D", "%5Bgw_fbsaeid%5D");
    public static final D7 m1;

    /* renamed from: m2  reason: collision with root package name */
    public static final D7 f10069m2;

    /* renamed from: m3  reason: collision with root package name */
    public static final D7 f10070m3;

    /* renamed from: m4  reason: collision with root package name */
    public static final D7 f10071m4;

    /* renamed from: m5  reason: collision with root package name */
    public static final D7 f10072m5;
    public static final D7 m6 = new D7("gads:interstitial_precache_pool:schema", "customTargeting,npa,tagForChildDirectedTreatment,tagForUnderAgeOfConsent,maxAdContentRating", "customTargeting,npa,tagForChildDirectedTreatment,tagForUnderAgeOfConsent,maxAdContentRating");
    public static final D7 m7 = D7.d(60000, 60000, "gads:app_start_optimization_time:timeout_ms");
    public static final D7 m8;
    public static final D7 m9;
    public static final D7 ma;
    public static final D7 mb;
    public static final D7 mc;

    /* renamed from: n  reason: collision with root package name */
    public static final D7 f10073n;
    public static final D7 n0 = D7.d(-1, -1, "gads:sai:timeout_ms");

    /* renamed from: n1  reason: collision with root package name */
    public static final D7 f10074n1;

    /* renamed from: n2  reason: collision with root package name */
    public static final D7 f10075n2;

    /* renamed from: n3  reason: collision with root package name */
    public static final D7 f10076n3;

    /* renamed from: n4  reason: collision with root package name */
    public static final D7 f10077n4 = D7.d(5000, 5000, "gads:cache:connection_timeout");

    /* renamed from: n5  reason: collision with root package name */
    public static final D7 f10078n5;
    public static final D7 n6 = new D7("gads:app_open_precache_pool:schema", "orientation,npa,tagForChildDirectedTreatment,tagForUnderAgeOfConsent,maxAdContentRating", "orientation,npa,tagForChildDirectedTreatment,tagForUnderAgeOfConsent,maxAdContentRating");
    public static final D7 n7 = new D7("gads:extras_signal_on_disk_allowlist", "tfcd,tag_for_child_directed_treatment,tfua,tag_for_under_age_of_consent,is_offline_request,accept_3p_cookie,_mts,_inspector,_ad,npa,rdp", "tfcd,tag_for_child_directed_treatment,tfua,tag_for_under_age_of_consent,is_offline_request,accept_3p_cookie,_mts,_inspector,_ad,npa,rdp");
    public static final D7 n8;
    public static final D7 n9;
    public static final D7 na;
    public static final D7 nb;
    public static final D7 nc;

    /* renamed from: o  reason: collision with root package name */
    public static final D7 f10079o;

    /* renamed from: o0  reason: collision with root package name */
    public static final D7 f10080o0 = D7.c(5, "gads:sai:scion_thread_pool_size", 5);
    public static final D7 o1;

    /* renamed from: o2  reason: collision with root package name */
    public static final D7 f10081o2;

    /* renamed from: o3  reason: collision with root package name */
    public static final D7 f10082o3;

    /* renamed from: o4  reason: collision with root package name */
    public static final D7 f10083o4 = D7.d(5000, 5000, "gads:cache:read_only_connection_timeout");

    /* renamed from: o5  reason: collision with root package name */
    public static final D7 f10084o5;
    public static final D7 o6 = new D7("gads:app_open_precache_pool:discard_strategy", "oldest", "oldest");
    public static final D7 o7 = D7.d(60000, 60000, "gads:schedule_generate_next_signals:timewindow_ms");
    public static final D7 o8;
    public static final D7 o9 = D7.c(1000, "gads:max_timeout_view_click_ms", 1000);
    public static final D7 oa;
    public static final D7 ob;
    public static final D7 oc;

    /* renamed from: p  reason: collision with root package name */
    public static final D7 f10085p;

    /* renamed from: p0  reason: collision with root package name */
    public static final D7 f10086p0;

    /* renamed from: p1  reason: collision with root package name */
    public static final D7 f10087p1 = D7.d(200, 200, "gads:position_watcher:throttle_ms");

    /* renamed from: p2  reason: collision with root package name */
    public static final D7 f10088p2;

    /* renamed from: p3  reason: collision with root package name */
    public static final D7 f10089p3;

    /* renamed from: p4  reason: collision with root package name */
    public static final D7 f10090p4;

    /* renamed from: p5  reason: collision with root package name */
    public static final D7 f10091p5;
    public static final D7 p6 = D7.c(0, "gads:app_open_precache_pool:count", 0);
    public static final D7 p7 = D7.d(172800000, 172800000, "gads:query_info_on_disk:ttl_ms");
    public static final D7 p8;
    public static final D7 p9;
    public static final D7 pa = D7.c(0, "gads:msa:visminalpha", 0);
    public static final D7 pb;
    public static final D7 pc;

    /* renamed from: q  reason: collision with root package name */
    public static final D7 f10092q = D7.c(5, "gads:video_stream_cache:limit_count", 5);

    /* renamed from: q0  reason: collision with root package name */
    public static final D7 f10093q0 = D7.c(20290, "gads:sai:app_measurement_min_client_dynamite_version", 20290);

    /* renamed from: q1  reason: collision with root package name */
    public static final D7 f10094q1 = D7.d(33, 33, "gads:position_watcher:scroll_aware_throttle_ms");

    /* renamed from: q2  reason: collision with root package name */
    public static final D7 f10095q2;

    /* renamed from: q3  reason: collision with root package name */
    public static final D7 f10096q3;

    /* renamed from: q4  reason: collision with root package name */
    public static final D7 f10097q4;

    /* renamed from: q5  reason: collision with root package name */
    public static final D7 f10098q5;
    public static final D7 q6 = new D7("gads:app_open_precache_pool:cache_start_trigger", "onAdClosed", "onAdClosed");
    public static final D7 q7 = D7.c(10, "gads:query_info_on_disk:max_num", 10);
    public static final D7 q8;
    public static final D7 q9;
    public static final D7 qa;
    public static final D7 qb;
    public static final D7 qc;

    /* renamed from: r  reason: collision with root package name */
    public static final D7 f10099r = D7.c(8388608, "gads:video_stream_cache:limit_space", 8388608);

    /* renamed from: r0  reason: collision with root package name */
    public static final D7 f10100r0;

    /* renamed from: r1  reason: collision with root package name */
    public static final D7 f10101r1;

    /* renamed from: r2  reason: collision with root package name */
    public static final D7 f10102r2;

    /* renamed from: r3  reason: collision with root package name */
    public static final D7 f10103r3;

    /* renamed from: r4  reason: collision with root package name */
    public static final D7 f10104r4;

    /* renamed from: r5  reason: collision with root package name */
    public static final D7 f10105r5 = D7.c(60, "gads:nonagon:request_timeout:seconds", 60);
    public static final D7 r6 = D7.c(1, "gads:app_open_precache_pool:size", 1);
    public static final D7 r7;
    public static final D7 r8;
    public static final D7 r9;
    public static final D7 ra;
    public static final D7 rb;
    public static final D7 rc = D7.c(5, "gads:video_metric_reporting_sample_rate", 5);

    /* renamed from: s  reason: collision with root package name */
    public static final D7 f10106s = D7.c(8388608, "gads:video_stream_exo_cache:buffer_size", 8388608);

    /* renamed from: s0  reason: collision with root package name */
    public static final D7 f10107s0;

    /* renamed from: s1  reason: collision with root package name */
    public static final D7 f10108s1;

    /* renamed from: s2  reason: collision with root package name */
    public static final D7 f10109s2;

    /* renamed from: s3  reason: collision with root package name */
    public static final D7 f10110s3;

    /* renamed from: s4  reason: collision with root package name */
    public static final D7 f10111s4;

    /* renamed from: s5  reason: collision with root package name */
    public static final D7 f10112s5;
    public static final D7 s6 = D7.c(14400, "gads:app_open_precache_pool:ad_time_limit", 14400);
    public static final D7 s7;
    public static final D7 s8;
    public static final D7 s9;
    public static final D7 sa;
    public static final D7 sb;
    public static final D7 sc = D7.c(5, "gads:exception_reporting_sample_rate", 5);

    /* renamed from: t  reason: collision with root package name */
    public static final D7 f10113t;

    /* renamed from: t0  reason: collision with root package name */
    public static final D7 f10114t0;

    /* renamed from: t1  reason: collision with root package name */
    public static final D7 f10115t1;

    /* renamed from: t2  reason: collision with root package name */
    public static final D7 f10116t2;

    /* renamed from: t3  reason: collision with root package name */
    public static final D7 f10117t3;
    public static final D7 t4 = new D7("gads:http_assets_cache:regex", "(?i)https:\\/\\/(tpc\\.googlesyndication\\.com\\/(.*)|lh\\d+\\.googleusercontent\\.com\\/(.*))", "(?i)https:\\/\\/(tpc\\.googlesyndication\\.com\\/(.*)|lh\\d+\\.googleusercontent\\.com\\/(.*))");

    /* renamed from: t5  reason: collision with root package name */
    public static final D7 f10118t5;
    public static final D7 t6;
    public static final D7 t7 = D7.c(1000, "gads:native_ads_signal:timeout", 1000);
    public static final D7 t8;
    public static final D7 t9;
    public static final D7 ta = D7.c(3000, "gads:timeout_for_show_call_succeed:ms", 3000);
    public static final D7 tb = D7.d(-1, -1, "gads:sdk_defined_cld_ttl_secs");
    public static final D7 tc;

    /* renamed from: u  reason: collision with root package name */
    public static final D7 f10119u;

    /* renamed from: u0  reason: collision with root package name */
    public static final D7 f10120u0;

    /* renamed from: u1  reason: collision with root package name */
    public static final D7 f10121u1 = D7.d(1000, 1000, "gads:rtb_v1_1:signal_timeout_ms");

    /* renamed from: u2  reason: collision with root package name */
    public static final D7 f10122u2;

    /* renamed from: u3  reason: collision with root package name */
    public static final D7 f10123u3;

    /* renamed from: u4  reason: collision with root package name */
    public static final D7 f10124u4 = D7.c(100, "gads:http_assets_cache:time_out", 100);

    /* renamed from: u5  reason: collision with root package name */
    public static final D7 f10125u5;
    public static final D7 u6;
    public static final D7 u7;
    public static final D7 u8;
    public static final D7 u9;
    public static final D7 ua;
    public static final D7 ub;
    public static final D7 uc;

    /* renamed from: v  reason: collision with root package name */
    public static final D7 f10126v;

    /* renamed from: v0  reason: collision with root package name */
    public static final D7 f10127v0;

    /* renamed from: v1  reason: collision with root package name */
    public static final D7 f10128v1 = new D7("gads:rtb_logging:regex", "(?!)", "(?!)");

    /* renamed from: v2  reason: collision with root package name */
    public static final D7 f10129v2;

    /* renamed from: v3  reason: collision with root package name */
    public static final D7 f10130v3;

    /* renamed from: v4  reason: collision with root package name */
    public static final D7 f10131v4;

    /* renamed from: v5  reason: collision with root package name */
    public static final D7 f10132v5 = new D7("gads:uri_query_to_map_bg_thread:types", "/result", "/result");
    public static final D7 v6;
    public static final D7 v7;
    public static final D7 v8;
    public static final D7 v9 = D7.c(0, "gads:max_init_sdk_retries_for_paw:enabled", 0);
    public static final D7 va;
    public static final D7 vb;
    public static final D7 vc;

    /* renamed from: w  reason: collision with root package name */
    public static final D7 f10133w;

    /* renamed from: w0  reason: collision with root package name */
    public static final D7 f10134w0;

    /* renamed from: w1  reason: collision with root package name */
    public static final D7 f10135w1;

    /* renamed from: w2  reason: collision with root package name */
    public static final D7 f10136w2;

    /* renamed from: w3  reason: collision with root package name */
    public static final D7 f10137w3;

    /* renamed from: w4  reason: collision with root package name */
    public static final D7 f10138w4;

    /* renamed from: w5  reason: collision with root package name */
    public static final D7 f10139w5 = D7.c(1000, "gads:uri_query_to_map_bg_thread:min_length", 1000);
    public static final D7 w6;
    public static final D7 w7;
    public static final D7 w8 = new D7("gads:remote_capture_service_url", "https://pagead2.googlesyndication.com/pagead/ping?e=2&f=1", "https://pagead2.googlesyndication.com/pagead/ping?e=2&f=1");
    public static final D7 w9;
    public static final D7 wa;
    public static final D7 wb;
    public static final D7 wc;

    /* renamed from: x  reason: collision with root package name */
    public static final D7 f10140x = D7.d(100, 100, "gads:preload_ad:refill_buffer_time_millis");

    /* renamed from: x0  reason: collision with root package name */
    public static final D7 f10141x0;

    /* renamed from: x1  reason: collision with root package name */
    public static final D7 f10142x1;

    /* renamed from: x2  reason: collision with root package name */
    public static final D7 f10143x2 = new D7("gads:msa:experiments:incapi:trusted_cert", "308204433082032ba003020102020900c2e08746644a308d300d06092a864886f70d01010405003074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964301e170d3038303832313233313333345a170d3336303130373233313333345a3074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f696430820120300d06092a864886f70d01010105000382010d00308201080282010100ab562e00d83ba208ae0a966f124e29da11f2ab56d08f58e2cca91303e9b754d372f640a71b1dcb130967624e4656a7776a92193db2e5bfb724a91e77188b0e6a47a43b33d9609b77183145ccdf7b2e586674c9e1565b1f4c6a5955bff251a63dabf9c55c27222252e875e4f8154a645f897168c0b1bfc612eabf785769bb34aa7984dc7e2ea2764cae8307d8c17154d7ee5f64a51a44a602c249054157dc02cd5f5c0e55fbef8519fbe327f0b1511692c5a06f19d18385f5c4dbc2d6b93f68cc2979c70e18ab93866b3bd5db8999552a0e3b4c99df58fb918bedc182ba35e003c1b4b10dd244a8ee24fffd333872ab5221985edab0fc0d0b145b6aa192858e79020103a381d93081d6301d0603551d0e04160414c77d8cc2211756259a7fd382df6be398e4d786a53081a60603551d2304819e30819b8014c77d8cc2211756259a7fd382df6be398e4d786a5a178a4763074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964820900c2e08746644a308d300c0603551d13040530030101ff300d06092a864886f70d010104050003820101006dd252ceef85302c360aaace939bcff2cca904bb5d7a1661f8ae46b2994204d0ff4a68c7ed1a531ec4595a623ce60763b167297a7ae35712c407f208f0cb109429124d7b106219c084ca3eb3f9ad5fb871ef92269a8be28bf16d44c8d9a08e6cb2f005bb3fe2cb96447e868e731076ad45b33f6009ea19c161e62641aa99271dfd5228c5c587875ddb7f452758d661f6cc0cccb7352e424cc4365c523532f7325137593c4ae341f4db41edda0d0b1071a7c440f0fe9ea01cb627ca674369d084bd2fd911ff06cdbf2cfa10dc0f893ae35762919048c7efc64c7144178342f70581c9de573af55b390dd7fdb9418631895d5f759f30112687ff621410c069308a", "308204433082032ba003020102020900c2e08746644a308d300d06092a864886f70d01010405003074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964301e170d3038303832313233313333345a170d3336303130373233313333345a3074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f696430820120300d06092a864886f70d01010105000382010d00308201080282010100ab562e00d83ba208ae0a966f124e29da11f2ab56d08f58e2cca91303e9b754d372f640a71b1dcb130967624e4656a7776a92193db2e5bfb724a91e77188b0e6a47a43b33d9609b77183145ccdf7b2e586674c9e1565b1f4c6a5955bff251a63dabf9c55c27222252e875e4f8154a645f897168c0b1bfc612eabf785769bb34aa7984dc7e2ea2764cae8307d8c17154d7ee5f64a51a44a602c249054157dc02cd5f5c0e55fbef8519fbe327f0b1511692c5a06f19d18385f5c4dbc2d6b93f68cc2979c70e18ab93866b3bd5db8999552a0e3b4c99df58fb918bedc182ba35e003c1b4b10dd244a8ee24fffd333872ab5221985edab0fc0d0b145b6aa192858e79020103a381d93081d6301d0603551d0e04160414c77d8cc2211756259a7fd382df6be398e4d786a53081a60603551d2304819e30819b8014c77d8cc2211756259a7fd382df6be398e4d786a5a178a4763074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964820900c2e08746644a308d300c0603551d13040530030101ff300d06092a864886f70d010104050003820101006dd252ceef85302c360aaace939bcff2cca904bb5d7a1661f8ae46b2994204d0ff4a68c7ed1a531ec4595a623ce60763b167297a7ae35712c407f208f0cb109429124d7b106219c084ca3eb3f9ad5fb871ef92269a8be28bf16d44c8d9a08e6cb2f005bb3fe2cb96447e868e731076ad45b33f6009ea19c161e62641aa99271dfd5228c5c587875ddb7f452758d661f6cc0cccb7352e424cc4365c523532f7325137593c4ae341f4db41edda0d0b1071a7c440f0fe9ea01cb627ca674369d084bd2fd911ff06cdbf2cfa10dc0f893ae35762919048c7efc64c7144178342f70581c9de573af55b390dd7fdb9418631895d5f759f30112687ff621410c069308a");

    /* renamed from: x3  reason: collision with root package name */
    public static final D7 f10144x3;

    /* renamed from: x4  reason: collision with root package name */
    public static final D7 f10145x4;

    /* renamed from: x5  reason: collision with root package name */
    public static final D7 f10146x5;
    public static final D7 x6;
    public static final D7 x7;
    public static final D7 x8 = D7.c(300000, "gads:cui_monitoring_interval_ms", 300000);
    public static final D7 x9 = D7.c(60000, "gads:paw_delegate_web_view_client_refresh_interval_ms", 60000);
    public static final D7 xa;
    public static final D7 xb;
    public static final D7 xc = D7.c(5000, "gads:hsdp_migration_timeout_duration_in_ms", 5000);

    /* renamed from: y  reason: collision with root package name */
    public static final D7 f10147y = D7.d(1000, 1000, "gads:preload_ad_default_refresh_interval:millis");

    /* renamed from: y0  reason: collision with root package name */
    public static final D7 f10148y0;
    public static final D7 y1;
    public static final D7 y2 = new D7("gads:msa:experiments:incapi:debug_cert", "308204a830820390a003020102020900d585b86c7dd34ef5300d06092a864886f70d0101040500308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d301e170d3038303431353233333635365a170d3335303930313233333635365a308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d30820120300d06092a864886f70d01010105000382010d00308201080282010100d6ce2e080abfe2314dd18db3cfd3185cb43d33fa0c74e1bdb6d1db8913f62c5c39df56f846813d65bec0f3ca426b07c5a8ed5a3990c167e76bc999b927894b8f0b22001994a92915e572c56d2a301ba36fc5fc113ad6cb9e7435a16d23ab7dfaeee165e4df1f0a8dbda70a869d516c4e9d051196ca7c0c557f175bc375f948c56aae86089ba44f8aa6a4dd9a7dbf2c0a352282ad06b8cc185eb15579eef86d080b1d6189c0f9af98b1c2ebd107ea45abdb68a3c7838a5e5488c76c53d40b121de7bbd30e620c188ae1aa61dbbc87dd3c645f2f55f3d4c375ec4070a93f7151d83670c16a971abe5ef2d11890e1b8aef3298cf066bf9e6ce144ac9ae86d1c1b0f020103a381fc3081f9301d0603551d0e041604148d1cc5be954c433c61863a15b04cbc03f24fe0b23081c90603551d230481c13081be80148d1cc5be954c433c61863a15b04cbc03f24fe0b2a1819aa48197308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d820900d585b86c7dd34ef5300c0603551d13040530030101ff300d06092a864886f70d0101040500038201010019d30cf105fb78923f4c0d7dd223233d40967acfce00081d5bd7c6e9d6ed206b0e11209506416ca244939913d26b4aa0e0f524cad2bb5c6e4ca1016a15916ea1ec5dc95a5e3a010036f49248d5109bbf2e1e618186673a3be56daf0b77b1c229e3c255e3e84c905d2387efba09cbf13b202b4e5a22c93263484a23d2fc29fa9f1939759733afd8aa160f4296c2d0163e8182859c6643e9c1962fa0c18333335bc090ff9a6b22ded1ad444229a539a94eefadabd065ced24b3e51e5dd7b66787bef12fe97fba484c423fb4ff8cc494c02f0f5051612ff6529393e8e46eac5bb21f277c151aa5f2aa627d1e89da70ab6033569de3b9897bfff7ca9da3e1243f60b", "308204a830820390a003020102020900d585b86c7dd34ef5300d06092a864886f70d0101040500308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d301e170d3038303431353233333635365a170d3335303930313233333635365a308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d30820120300d06092a864886f70d01010105000382010d00308201080282010100d6ce2e080abfe2314dd18db3cfd3185cb43d33fa0c74e1bdb6d1db8913f62c5c39df56f846813d65bec0f3ca426b07c5a8ed5a3990c167e76bc999b927894b8f0b22001994a92915e572c56d2a301ba36fc5fc113ad6cb9e7435a16d23ab7dfaeee165e4df1f0a8dbda70a869d516c4e9d051196ca7c0c557f175bc375f948c56aae86089ba44f8aa6a4dd9a7dbf2c0a352282ad06b8cc185eb15579eef86d080b1d6189c0f9af98b1c2ebd107ea45abdb68a3c7838a5e5488c76c53d40b121de7bbd30e620c188ae1aa61dbbc87dd3c645f2f55f3d4c375ec4070a93f7151d83670c16a971abe5ef2d11890e1b8aef3298cf066bf9e6ce144ac9ae86d1c1b0f020103a381fc3081f9301d0603551d0e041604148d1cc5be954c433c61863a15b04cbc03f24fe0b23081c90603551d230481c13081be80148d1cc5be954c433c61863a15b04cbc03f24fe0b2a1819aa48197308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d820900d585b86c7dd34ef5300c0603551d13040530030101ff300d06092a864886f70d0101040500038201010019d30cf105fb78923f4c0d7dd223233d40967acfce00081d5bd7c6e9d6ed206b0e11209506416ca244939913d26b4aa0e0f524cad2bb5c6e4ca1016a15916ea1ec5dc95a5e3a010036f49248d5109bbf2e1e618186673a3be56daf0b77b1c229e3c255e3e84c905d2387efba09cbf13b202b4e5a22c93263484a23d2fc29fa9f1939759733afd8aa160f4296c2d0163e8182859c6643e9c1962fa0c18333335bc090ff9a6b22ded1ad444229a539a94eefadabd065ced24b3e51e5dd7b66787bef12fe97fba484c423fb4ff8cc494c02f0f5051612ff6529393e8e46eac5bb21f277c151aa5f2aa627d1e89da70ab6033569de3b9897bfff7ca9da3e1243f60b");

    /* renamed from: y3  reason: collision with root package name */
    public static final D7 f10149y3;

    /* renamed from: y4  reason: collision with root package name */
    public static final D7 f10150y4;

    /* renamed from: y5  reason: collision with root package name */
    public static final D7 f10151y5;
    public static final D7 y6;
    public static final D7 y7;
    public static final D7 y8 = D7.c(1000, "gads:cui_buffer_size", 1000);
    public static final D7 y9 = new D7("gads:paw_app_signals_javascript", "window.gmaSdk.as=%1$s", "window.gmaSdk.as=%1$s");
    public static final D7 ya;
    public static final D7 yb;
    public static final D7 yc = D7.c(30, "gads:sdk_banner_refresh_ad_load_delay_seconds", 30);

    /* renamed from: z  reason: collision with root package name */
    public static final D7 f10152z = D7.d(300000, 300000, "gads:preload_ad_default_refresh_max_interval:millis");

    /* renamed from: z0  reason: collision with root package name */
    public static final D7 f10153z0 = new D7("gads:sai:server_side_npa:shared_preference_key_list", "{  \"__default__\": [    \"IABTCF_TCString\"  ],  \"mobileads_consent\": [    \"consent_string\"  ]}", "{  \"__default__\": [    \"IABTCF_TCString\"  ],  \"mobileads_consent\": [    \"consent_string\"  ]}");

    /* renamed from: z1  reason: collision with root package name */
    public static final D7 f10154z1;

    /* renamed from: z2  reason: collision with root package name */
    public static final D7 f10155z2;
    public static final D7 z3;

    /* renamed from: z4  reason: collision with root package name */
    public static final D7 f10156z4;

    /* renamed from: z5  reason: collision with root package name */
    public static final D7 f10157z5;
    public static final D7 z6;
    public static final D7 z7;
    public static final D7 z8 = D7.c(30000, "gads:cuj_automatic_flush_delay_ms", 30000);
    public static final D7 z9;
    public static final D7 za;
    public static final D7 zb;
    public static final D7 zc;

    static {
        J3 j32 = C1544p8.f15759a;
        D7.c(10000, "gads:http_url_connection_factory:timeout_millis", 10000);
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = bool;
        f10061l = new D7(1, "gads:video_exo_player:fmp4_extractor_enabled", bool, bool2, 0);
        new D7(1, "gads:video_exo_player:use_play_back_info_for_should_start_play_back", bool, bool2, 0);
        f10067m = new D7(1, "gads:video_exo_player:treat_load_exception_as_non_fatal", bool, bool2, 0);
        new D7(1, "gads:video_exo_player:wait_with_timeout", bool, bool2, 0);
        D7.c(500, "gads:video_exo_player:wait_timeout_ms", 500);
        f10073n = new D7(1, "gads:video_exo_player:byte_buffer_count_enabled", bool, bool2, 0);
        Boolean bool3 = Boolean.FALSE;
        Boolean bool4 = bool3;
        f10079o = new D7(1, "gads:null_key_bundle_to_json:enabled", bool3, bool4, 0);
        f10085p = new D7(1, "gads:uri_query_to_map:enabled", bool3, bool4, 0);
        f10113t = new D7(1, "gads:zenith:prune_on_buffer_size_change", bool3, bool4, 0);
        f10119u = new D7(1, "gads:preload:bind_to_online:enabled", bool3, bool4, 0);
        f10126v = new D7(1, "gads:preload:bind_on_foreground", bool3, bool4, 0);
        f10133w = new D7(1, "gads:preload:wipe_out_previous_ad_queue:enabled", bool3, bool4, 0);
        Boolean bool5 = bool;
        D7.c(15, "gads:preload_app_open_queue_size:upper_bound", 15);
        D7.c(15, "gads:preload_interstitial_queue_size:upper_bound", 15);
        D7.c(15, "gads:preload_rewarded_queue_size:upper_bound", 15);
        D7.c(1, "gads:preload_app_open_default_buffer_size", 1);
        D7.c(1, "gads:preload_interstitial_default_buffer_size", 1);
        D7.c(1, "gads:preload_rewarded_default_buffer_size", 1);
        D7.c(1, "gads:preload_app_open_buffer_size:lower_bound", 1);
        D7.c(1, "gads:preload_interstitial_buffer_size:lower_bound", 1);
        D7.c(1, "gads:preload_rewarded_buffer_size:lower_bound", 1);
        Boolean bool6 = bool3;
        I = new D7(1, "gads:video:force_watermark", bool3, bool6, 0);
        f9887K = new D7(1, "gads:video:spinner:enabled", bool3, bool6, 0);
        f9893L = new D7(1, "gads:video:shutter:enabled", bool3, bool6, 0);
        f9914O = new D7(1, "gads:video:aggressive_media_codec_release", bool3, bool6, 0);
        f9960V = new D7(1, "gads:mraid:expanded_interstitial_fix", bool3, bool6, 0);
        f9967W = new D7(1, "gads:mraid:initial_size_fallback", bool3, bool6, 0);
        Boolean bool7 = bool5;
        f9974X = new D7(1, "gads:mraid:orientation_bug_fix", bool7, bool5, 0);
        Boolean bool8 = bool3;
        f10011d0 = new D7(1, "gads:content_fetch_disable_get_title_from_webview", bool3, bool8, 0);
        f10018e0 = new D7(1, "gads:content_fetch_enable_new_content_score", bool3, bool8, 0);
        f10024f0 = new D7(1, "gads:content_fetch_enable_serve_once", bool3, bool8, 0);
        Boolean bool9 = bool7;
        f10031g0 = new D7(1, "gads:parse_analytics_event_map", bool7, bool9, 0);
        f10038h0 = new D7(1, "gads:sai:enabled", bool7, bool9, 0);
        k0 = new D7(1, "gads:sai:logging_disabled_without_macro", bool3, bool3, 0);
        f10062l0 = new D7(1, "gads:sai:using_macro:enabled", bool7, bool7, 0);
        Boolean bool10 = bool7;
        f10086p0 = new D7(1, "gads:sai:app_measurement_enabled3", bool7, bool10, 0);
        f10100r0 = new D7(1, "gads:sai:force_through_reflection", bool7, bool10, 0);
        f10107s0 = new D7(1, "gads:sai:gmscore_availability_check_disabled", bool3, bool3, 0);
        f10114t0 = new D7(1, "gads:sai:logging_disabled_for_drx", bool7, bool7, 0);
        f10120u0 = new D7(1, "gads:sai:app_measurement_npa_enabled", bool3, bool3, 0);
        Boolean bool11 = bool7;
        f10127v0 = new D7(1, "gads:idless:idless_disables_attestation", bool7, bool11, 0);
        f10134w0 = new D7(1, "gads:idless:app_measurement_idless_enabled", bool7, bool11, 0);
        f10141x0 = new D7(1, "gads:sai:server_side_npa:disable_writing", bool3, bool3, 0);
        String str = "";
        f10148y0 = new D7(1, "gads:sai:server_side_npa:enabled", bool7, bool7, 0);
        TimeUnit timeUnit = TimeUnit.DAYS;
        D7.d(timeUnit.toMillis(90), timeUnit.toMillis(90), "gads:sai:server_side_npa:ttl");
        f9824A0 = new D7(1, "gads:disables_app_measurement_sdk_init", bool3, bool3, 0);
        Boolean bool12 = bool7;
        f9830B0 = new D7(1, "gads:idless:internal_state_enabled", bool7, bool12, 0);
        f9837C0 = new D7(1, "gads:idless:idless_disables_offline_ads_signalling", bool7, bool12, 0);
        f9844D0 = new D7(1, "gads:custom_idless:enabled", bool7, bool12, 0);
        f9856F0 = new D7(1, "gads:idless_sdk_core_only:enabled", bool3, bool3, 0);
        Boolean bool13 = bool7;
        new D7(1, "gads:tfcd_deny_ad_storage:enabled", bool7, bool13, 0);
        new D7(1, "gads:tfua_deny_ad_storage:enabled", bool7, bool13, 0);
        Boolean bool14 = bool3;
        f9863G0 = new D7(1, "gads:interstitial:app_must_be_foreground:enabled", bool3, bool14, 0);
        f9870H0 = new D7(1, "gads:interstitial:foreground_report:enabled", bool3, bool14, 0);
        f9875I0 = new D7(1, "gads:interstitial:default_immersive", bool3, bool14, 0);
        Boolean bool15 = bool7;
        f9881J0 = new D7(1, "gads:interstitial:hide_status_bar_multiwindow", bool7, bool15, 0);
        f9888K0 = new D7(1, "gads:interstitial:hide_status_bar_transparent_background", bool7, bool15, 0);
        f9894L0 = new D7(1, "gads:appopen:default_immersive", bool3, bool3, 0);
        TimeUnit timeUnit2 = timeUnit;
        f9908N0 = new D7(1, "gads:interstitial:ad_overlay_omit_ad_html", bool7, bool7, 0);
        O0 = new D7(1, "gads:webview:error_web_response:enabled", bool3, bool3, 0);
        f9921P0 = new D7(1, "gads:webview:set_fixed_text_zoom", bool7, bool7, 0);
        Boolean bool16 = bool3;
        f9928Q0 = new D7(1, "gads:webviewgone:kill_process:enabled", bool3, bool16, 0);
        f9935R0 = new D7(1, "gads:webviewgone:new_onshow:enabled", bool3, bool16, 0);
        Boolean bool17 = bool7;
        f9948T0 = new D7(1, "gads:webview_cookie_filter:enabled", bool7, bool17, 0);
        new D7(1, "gads:new_rewarded_ad:enabled", bool7, bool17, 0);
        f9954U0 = new D7(1, "gads:rewarded:adapter_initialization_enabled", bool3, bool3, 0);
        f9961V0 = new D7(1, "gads:rewarded:ad_metadata_enabled", bool7, bool7, 0);
        TimeUnit timeUnit3 = TimeUnit.MINUTES;
        X0 = D7.d(timeUnit3.toMillis(5), timeUnit3.toMillis(5), "gads:app_activity_tracker:app_session_timeout_ms");
        f9985Z0 = new D7(1, "gads:disable_adid_values_in_ms", bool7, bool7, 0);
        Boolean bool18 = bool7;
        f9999b1 = new D7(1, "gads:custom_close_blocking:enabled", bool7, bool18, 0);
        f10006c1 = new D7(1, "gads:disabling_closable_area:enabled", bool7, bool18, 0);
        f10012d1 = new D7(1, "gads:force_top_right_close_button:enabled", bool7, bool18, 0);
        Boolean bool19 = bool3;
        String str2 = str;
        f10032g1 = new D7(1, "gads:disable_click_during_fade_in", bool3, bool19, 0);
        f10039h1 = new D7(1, "gads:use_system_ui_for_fullscreen:enabled", bool3, bool19, 0);
        f10046i1 = new D7(1, "gads:ad_overlay:collect_cutout_info:enabled", bool3, bool19, 0);
        Boolean bool20 = bool3;
        f10057k1 = new D7(1, "gads:server_transaction_for_banner_refresh:enabled", bool3, bool20, 0);
        f10063l1 = new D7(1, "gads:pause_banner_webview_on_load:enabled", bool3, bool20, 0);
        m1 = new D7("gads:spherical_video:vertex_shader", str2, str2);
        f10074n1 = new D7("gads:spherical_video:fragment_shader", str2, str2);
        o1 = new D7(1, "gads:include_local_global_rectangles", bool3, bool20, 0);
        Boolean bool21 = bool3;
        f10101r1 = new D7(1, "gads:position_watcher:enable_scroll_aware_ads", bool3, bool21, 0);
        f10108s1 = new D7(1, "gads:position_watcher:send_scroll_data", bool3, bool21, 0);
        new D7(1, "gads:gen204_signals:enabled", bool3, bool21, 0);
        f10115t1 = new D7("gads:logged_adapter_version_classes", str2, str2);
        Boolean bool22 = bool7;
        f10135w1 = new D7(1, "gads:include_failure_to_instantiate_adapter:enabled", bool7, bool22, 0);
        f10142x1 = new D7(1, "gads:presentation_error:urls_enabled", bool7, bool22, 0);
        y1 = new D7(1, "gads:rtb_interstitial:use_fullscreen_monitor", bool7, bool22, 0);
        f10154z1 = new D7(1, "gads:native_required_assets:enabled", bool7, bool22, 0);
        f9825A1 = new D7(1, "gads:native_required_assets:check_inner_mediaview:enabled", bool7, bool22, 0);
        f9831B1 = new D7(1, "gads:include_timeout_in_rtb_signals:enabled", bool7, bool22, 0);
        f9838C1 = new D7(1, "gads:include_signal_error_code_in_rtb_signals:enabled", bool7, bool22, 0);
        f9845D1 = new D7(1, "gads:include_latency_in_rtb_signals:enabled", bool3, bool3, 0);
        String str3 = str2;
        f9850E1 = new D7(1, "gads:include_adapter_error_code_in_ans:enabled", bool7, bool7, 0);
        f9857F1 = new D7(1, "gads:include_adapter_initialization_status_in_rtb_signals:enabled", bool3, bool3, 0);
        String str4 = str3;
        f9864G1 = new D7(1, "gads:remove_rtb_adapter_cache:enabled", bool7, bool7, 0);
        f9871H1 = new D7("gad:scar_rtb_signal:enabled_list", str4, str4);
        Boolean bool23 = bool3;
        f9876I1 = new D7(1, "gads:call_rtb_adapters:separate_background_thread:enabled", bool3, bool23, 0);
        f9889K1 = new D7(1, "gads:track_view_next_runloop:enabled", bool3, bool23, 0);
        f9895L1 = new D7(1, "gads:synchronize_measurement_listener:enabled", bool3, bool23, 0);
        f9902M1 = new D7(1, "gads:native_required_assets:viewability:enabled", bool3, bool23, 0);
        Boolean bool24 = bool7;
        String str5 = str4;
        f9909N1 = new D7(1, "gads:signal_adapters:enabled", bool7, bool24, 0);
        f9915O1 = new D7(1, "gads:read_from_adapter_settings:enabled", bool7, bool24, 0);
        Boolean bool25 = bool7;
        f9943S1 = new D7(1, "gads:additional_video_csi:enabled", bool7, bool25, 0);
        f9949T1 = new D7(1, "gads:multiple_video_playback:enabled", bool7, bool25, 0);
        Boolean bool26 = bool3;
        f9955U1 = new D7(1, "gads:pause_time_update_when_video_completed:enabled", bool3, bool26, 0);
        f9962V1 = new D7(1, "gads:video:use_range_http_data_source", bool3, bool26, 0);
        f9980Y1 = new D7(1, "gads:run_exoplayer_video_stream_task_in_ui_thread:enabled", bool7, bool7, 0);
        Boolean bool27 = bool3;
        f9986Z1 = new D7(1, "gads:csi:enabled_per_sampling", bool3, bool27, 0);
        f9993a2 = new D7(1, "gads:always_set_transfer_listener:enabled", bool3, bool27, 0);
        f10000b2 = new D7(1, "gads:initialization_csi:enabled", bool3, bool27, 0);
        c2 = new D7(1, "gads:csi_gmsg_parameter_validation:enabled", bool3, bool27, 0);
        f10013d2 = new D7(1, "gads:csi:enable_csi_latency_reporting", bool3, bool27, 0);
        f10020e2 = new D7(1, "gads:csi:enable_csi_latency_reporting_v2", bool3, bool27, 0);
        f10026f2 = new D7(1, "gads:csi:enable_csi_latency_reporting_v3", bool3, bool27, 0);
        f10033g2 = new D7(1, "gads:csi:enable_csi_latency_reporting_v4", bool3, bool27, 0);
        Boolean bool28 = bool7;
        f10040h2 = new D7(1, "gads:csi:enable_csi_latency_reporting_for_rendering", bool7, bool28, 0);
        f10047i2 = new D7(1, "gads:csi:enable_is_native_sra_for_rendering_latency", bool7, bool28, 0);
        f10053j2 = new D7(1, "gads:csi:enable_csi_latency_individual_signals", bool3, bool3, 0);
        f10058k2 = new D7(1, "gads:csi:enable_memory_info", bool7, bool7, 0);
        Boolean bool29 = bool3;
        new D7(1, "gads:csi:enable_app_version", bool3, bool29, 0);
        f10064l2 = new D7(1, "gads:optional_signal_timeout_exception:enabled", bool3, bool29, 0);
        f10069m2 = new D7(1, "gads:optional_signal_timeout_micros:enabled", bool3, bool29, 0);
        Boolean bool30 = bool7;
        f10075n2 = new D7(1, "gads:empty_stacktrace_exception_reporting:enabled", bool7, bool30, 0);
        f10081o2 = new D7(1, "gads:plugin_info_csi:enabled", bool7, bool30, 0);
        new D7(1, "gads:msa:experiments:enabled", bool3, bool3, 0);
        Boolean bool31 = bool7;
        f10088p2 = new D7(1, "gads:msa:experiments:ps:enabled", bool7, bool31, 0);
        f10095q2 = new D7(1, "gads:msa:experiments:fb:enabled", bool7, bool31, 0);
        f10102r2 = new D7(1, "gads:msa:experiments:ps:er", bool7, bool31, 0);
        D7.c(0, "gads:gestures:a2:enabled", 0);
        f10109s2 = new D7(1, "gads:msa:experiments:a2", bool7, bool31, 0);
        f10116t2 = new D7(1, "gads:msa:experiments:log", bool3, bool3, 0);
        Boolean bool32 = bool7;
        f10122u2 = new D7(1, "gads:msa:experiments:vfb", bool7, bool32, 0);
        f10129v2 = new D7(1, "gads:msa:experiments:incapi:enabled", bool7, bool32, 0);
        f10136w2 = new D7(1, "gads:msa:experiments:incapigass:enabled", bool3, bool3, 0);
        f10155z2 = new D7(1, "gads:gestures:clearTd:enabled", bool7, bool7, 0);
        f9832B2 = new D7(1, "gads:gestures:errorlogging:enabled", bool3, bool3, 0);
        f9846D2 = new D7(1, "gads:gestures:asig:enabled", bool7, bool7, 0);
        Boolean bool33 = bool3;
        f9851E2 = new D7(1, "gads:gestures:ans:enabled", bool3, bool33, 0);
        f9858F2 = new D7(1, "gads:gestures:tos:enabled", bool3, bool33, 0);
        Boolean bool34 = bool7;
        f9865G2 = new D7(1, "gads:gestures:imd:enabled", bool7, bool34, 0);
        f9872H2 = new D7(1, "gads:msa:tt:enabled", bool7, bool34, 0);
        Boolean bool35 = bool3;
        I2 = new D7(1, "gads:msa:ait:enabled", bool3, bool35, 0);
        f9903M2 = new D7(1, "gads:msa:gct:enabled", bool3, bool35, 0);
        D7.c(5000, "gads:msa:gct:to", 5000);
        f9916O2 = new D7(1, "gads:msa:evcs:enabled", bool3, bool35, 0);
        Boolean bool36 = bool7;
        new D7(1, "gads:gestures:brt:enabled", bool7, bool36, 0);
        f9923P2 = new D7(1, "gads:gestures:pvst:enabled", bool7, bool36, 0);
        Boolean bool37 = bool3;
        f9930Q2 = new D7(1, "gads:gestures:pvstnw:enabled", bool3, bool37, 0);
        f9937R2 = new D7(1, "gads:gestures:fpi:enabled", bool3, bool37, 0);
        f9944S2 = new D7(1, "gads:signal:app_permissions:disabled", bool3, bool37, 0);
        Boolean bool38 = bool7;
        f9950T2 = new D7(1, "gads:signal:app_set_id_info_in_ad_request:enabled", bool7, bool38, 0);
        f9956U2 = new D7(1, "gads:signal:app_set_id_info_signal_latency_fix:enabled", bool7, bool38, 0);
        f9963V2 = new D7(1, "gads:app_set_id_info_signal:timeout:enabled", bool7, bool38, 0);
        f9975X2 = new D7(1, "gads:caching_app_set_id_info:enabled", bool7, bool38, 0);
        f9981Y2 = new D7(1, "gads:signal:app_set_id_info_under_gmscore:enabled", bool3, bool3, 0);
        Boolean bool39 = bool7;
        f9987Z2 = new D7(1, "gads:signal:app_set_id_info_for_scar:enabled", bool7, bool39, 0);
        f9994a3 = new D7(1, "gads:signal:paid_v1_in_ad_request:enabled", bool7, bool39, 0);
        f10001b3 = new D7(1, "gads:signal:paid_v2_in_ad_request:enabled", bool7, bool39, 0);
        f10007c3 = new D7(1, "gads:signal:paid_v1_in_gam_ad_request:enabled", bool7, bool39, 0);
        f10014d3 = new D7(1, "gads:signal:paid_v2_in_gam_ad_request:enabled", bool7, bool39, 0);
        f10021e3 = new D7(1, "gads:signal:paid_on_gam:enabled", bool7, bool39, 0);
        Boolean bool40 = bool3;
        f10027f3 = new D7(1, "gads:signal:paid_v1_3p_on_admob:enabled", bool3, bool40, 0);
        f10034g3 = new D7(1, "gads:signal:paid_v1_3p_on_gam:enabled", bool3, bool40, 0);
        new D7(1, "gads:signal:clear_paid_v1_for_3p:enabled", bool3, bool40, 0);
        f10048i3 = new D7(1, "gads:signal:clear_paid_v2_on_lower_than_v50", bool7, bool7, 0);
        TimeUnit timeUnit4 = TimeUnit.HOURS;
        f10065l3 = D7.d(timeUnit4.toMillis(4383), timeUnit4.toMillis(4383), "gads:signal:paid_v1_ttl");
        f10070m3 = D7.d(timeUnit2.toMillis(390), timeUnit2.toMillis(390), "gads:signal:paid_v2_ttl");
        Boolean bool41 = bool7;
        f10076n3 = new D7(1, "gads:paidv2:user_option_gmsg_handlers:enabled", bool7, bool41, 0);
        f10082o3 = new D7(1, "gads:gestures:hpk:enabled", bool7, bool41, 0);
        new D7("gads:gestures:pk", str5, str5);
        new D7(1, "gads:gestures:bs:enabled", bool7, bool41, 0);
        f10089p3 = new D7(1, "gads:gestures:check_initialization_thread:enabled", bool3, bool3, 0);
        Boolean bool42 = bool7;
        f10096q3 = new D7(1, "gads:gestures:init_new_thread:enabled", bool7, bool42, 0);
        f10103r3 = new D7(1, "gads:gestures:pds:enabled", bool7, bool42, 0);
        D7.c(0, "gads:gestures:as2percentage", 0);
        f10110s3 = new D7(1, "gads:gestures:ns:enabled", bool7, bool42, 0);
        f10117t3 = new D7(1, "gads:gestures:vtm:enabled", bool7, bool42, 0);
        f10123u3 = new D7(1, "gads:gestures:vdd:enabled", bool3, bool3, 0);
        Boolean bool43 = bool7;
        f10130v3 = new D7(1, "gads:gestures:asvs:enabled", bool7, bool43, 0);
        f10137w3 = new D7(1, "gads:gadsignalsdelegate_ui_thread_fix:enabled", bool7, bool43, 0);
        f10144x3 = new D7(1, "gads:native:asset_view_touch_events", bool3, bool3, 0);
        f10149y3 = new D7(1, "gads:native:set_touch_listener_on_asset_views", bool7, bool7, 0);
        z3 = new D7(1, "gads:update_touch_native_image_webview", bool3, bool3, 0);
        Boolean bool44 = bool7;
        f9826A3 = new D7(1, "gads:ais:enabled", bool7, bool44, 0);
        f9833B3 = new D7(1, "gads:rewarded:ssv_options_holder_holder:enabled", bool7, bool44, 0);
        f9840C3 = new D7(1, "gads:rewarded:pass_ssv_options_holder_recursively:enabled", bool7, bool44, 0);
        f9847D3 = new D7(1, "gads:recursive:adapter_response_info:enabled", bool7, bool44, 0);
        f9852E3 = new D7(1, "gads:preqs:increment_recursively:enabled", bool7, bool44, 0);
        f9859F3 = new D7(1, "gads:send_fill_urls_recursively:enabled", bool7, bool44, 0);
        f9866G3 = new D7(1, "gads:native_plus_banner:result_accumulator:enabled", bool7, bool44, 0);
        H3 = new D7(1, "gads:stav:enabled", bool7, bool44, 0);
        f9877I3 = new D7(1, "gads:spam:impression_ui_idle:enable", bool7, bool44, 0);
        D7.e();
        f9897L3 = new D7("gads:sdk_core_constants:caps", str5, str5);
        new D7(1, "gads:js_flags:disable_phenotype", bool3, bool3, 0);
        Boolean bool45 = bool7;
        f9931Q3 = new D7(1, "gads:enable_singleton_broadcast_receiver", bool7, bool45, 0);
        f9938R3 = new D7(1, "gads:native:media_view_match_parent:enabled", bool7, bool45, 0);
        Boolean bool46 = bool3;
        f9945S3 = new D7(1, "gads:video:restrict_inside_web_view:enabled", bool3, bool46, 0);
        f9951T3 = new D7(1, "gads:native:count_impression_for_assets", bool3, bool46, 0);
        Boolean bool47 = bool7;
        f9957U3 = new D7(1, "gads:native:enable_enigma_watermarking", bool7, bool47, 0);
        f9964V3 = new D7(1, "gads:native:handle_video_ftl", bool7, bool47, 0);
        f9971W3 = new D7(1, "gads:fluid_ad:use_wrap_content_height", bool3, bool3, 0);
        f9976X3 = new D7(1, "gads:rtb_v1_1:fetch_app_settings_using_cld:enabled", bool7, bool7, 0);
        f9982Y3 = new D7(1, "gads:refresh_cld_for_scar:enabled", bool3, bool3, 0);
        f9988Z3 = new D7(1, "gads:get_request_signals_cld:enabled", bool7, bool7, 0);
        f9995a4 = new D7(1, "gads:set_cld_runnable_get_signals:enabled", bool3, bool3, 0);
        f10002b4 = new D7(1, "gads:get_request_signals_common_cld:enabled", bool7, bool7, 0);
        f10008c4 = new D7(1, "gads:include_time_since_last_cld_update:enabled", bool3, bool3, 0);
        e4 = new D7(1, "gads:rtb_v1_1:use_manifest_appid_cld:enabled", bool7, bool7, 0);
        D7.c(250, "gads:cache:ad_request_timeout_millis", 250);
        D7.c(10, "gads:cache:max_concurrent_downloads", 10);
        new D7(1, "gads:cache:downloader_use_high_priority", bool3, bool3, 0);
        D7.d(5000, 5000, "gads:cache:javascript_timeout_millis");
        Boolean bool48 = bool3;
        f10042h4 = new D7(1, "gads:cache:bind_on_foreground", bool3, bool48, 0);
        f10049i4 = new D7(1, "gads:cache:bind_on_init", bool3, bool48, 0);
        f10055j4 = new D7(1, "gads:cache:bind_on_request", bool3, bool48, 0);
        TimeUnit timeUnit5 = TimeUnit.SECONDS;
        f10060k4 = D7.d(timeUnit5.toMillis(30), timeUnit5.toMillis(30), "gads:cache:bind_on_request_keep_alive");
        f10066l4 = new D7(1, "gads:cache:use_cache_data_source", bool3, bool3, 0);
        f10071m4 = new D7(1, "gads:cache:connection_per_read", bool7, bool7, 0);
        Boolean bool49 = bool3;
        f10090p4 = new D7(1, "gads:cache:read_inner_data_source_if_gcache_miss", bool3, bool49, 0);
        f10097q4 = new D7(1, "gads:cache:read_inner_data_source_if_gcache_not_downloaded", bool3, bool49, 0);
        new D7(1, "gads:cache:function_call_timeout_v1:enabled", bool3, bool49, 0);
        D7.d(5000, 5000, "gads:cache:function_call_timeout");
        String str6 = "(?!)";
        new D7(1, "gads:cache:add_itag_to_cache_key:enabled", bool7, bool7, 0);
        Boolean bool50 = bool3;
        f10104r4 = new D7(1, "gads:cache:report_web_intercept_gcache_exceptions:enabled", bool3, bool50, 0);
        f10111s4 = new D7(1, "gads:http_assets_cache:enabled", bool3, bool50, 0);
        D7.c(10, "gads:max_preload_interstitial_entries:count", 10);
        D7.c(10, "gads:max_preload_rewarded_entries:count", 10);
        D7.c(10, "gads:max_preload_app_open_entries:count", 10);
        f10131v4 = new D7(1, "gads:chrome_custom_tabs_browser:enabled", bool3, bool50, 0);
        f10138w4 = new D7(1, "gads:chrome_custom_tabs:disabled", bool3, bool50, 0);
        f10145x4 = new D7(1, "gads:cct_v2_connection:enabled", bool3, bool50, 0);
        f10150y4 = new D7(1, "gads:cct_v2_csi:enabled", bool3, bool50, 0);
        f10156z4 = new D7(1, "gads:cct_v2_optimization:enabled", bool3, bool50, 0);
        f9827A4 = new D7(1, "gads:cct_v2_prewarm_at_init:enabled", bool3, bool50, 0);
        f9834B4 = new D7(1, "gads:cct_v2_prewarm_on_ad_request:enabled", bool3, bool50, 0);
        f9841C4 = new D7(1, "gads:cct_v2_prewarm_on_signal_generated:enabled", bool3, bool50, 0);
        f9848D4 = new D7(1, "gads:cct_v2_prewarm_on_ad_loaded:enabled", bool3, bool50, 0);
        Boolean bool51 = bool3;
        Boolean bool52 = bool51;
        f9853E4 = new D7(2, "CHROME_CUSTOM_TAB_OPT_OUT", bool51, bool51, 0);
        Boolean bool53 = bool52;
        f9905M4 = new D7(1, "gad:interstitial_notify_publisher_without_delay", bool52, bool53, 0);
        Boolean bool54 = bool7;
        f9912N4 = new D7(1, "gad:interstitial_for_multi_window", bool7, bool54, 0);
        f9918O4 = new D7(1, "gad:interstitial_ad_stay_active_in_multi_window", bool7, bool54, 0);
        f9925P4 = new D7(1, "gad:interstitial_multi_window_method", bool52, bool53, 0);
        f9932Q4 = new D7(1, "gads:display_cutouts:enabled", bool52, bool53, 0);
        f9946S4 = new D7(1, "gads:clearcut_logging:enabled", bool52, bool53, 0);
        f9952T4 = new D7(1, "gads:clearcut_logging:write_to_file", bool52, bool53, 0);
        Boolean bool55 = bool7;
        f9958U4 = new D7(1, "gad:publisher_testing:force_local_request:enabled", bool7, bool55, 0);
        f9965V4 = new D7("gad:publisher_testing:force_local_request:enabled_list", str5, str5);
        f9972W4 = new D7("gad:publisher_testing:force_local_request:disabled_list", str5, str5);
        f9983Y4 = new D7(1, "gads:omid:enabled", bool7, bool55, 0);
        f9996a5 = new D7(1, "gads:omid_html_sessions_measure_webview:enabled", bool52, bool53, 0);
        f10003b5 = new D7(1, "gads:omid_javascript_session_service:enabled", bool52, bool53, 0);
        f10009c5 = new D7(1, "gads:omid_javascript_session_service_log_success:enabled", bool52, bool53, 0);
        new D7(1, "gads:omid_use_media_type_for_native:enabled", bool7, bool7, 0);
        f10022e5 = new D7(1, "gads:omid_use_impression_listener_full_screen:enabled", bool52, bool53, 0);
        f10029f5 = new D7(1, "gads:omid_native_display_webview_does_not_block:enabled", bool52, bool53, 0);
        f10036g5 = new D7(1, "gads:omid_native_display_webview_exp_report_exception", bool52, bool53, 0);
        f10043h5 = new D7(1, "gads:omid_cache_version_string:enabled", bool52, bool53, 0);
        Boolean bool56 = bool7;
        new D7(1, "gads:nonagon:banner:enabled", bool7, bool56, 0);
        new D7("gads:nonagon:banner:ad_unit_exclusions", str6, str6);
        new D7(1, "gads:nonagon:app_open:enabled", bool7, bool56, 0);
        f10050i5 = new D7(1, "gads:nonagon:app_open_app_switch_signal:enabled", bool7, bool56, 0);
        new D7("gads:nonagon:app_open:ad_unit_exclusions", str6, str6);
        j5 = new D7(1, "gads:nonagon:app_open_ad_show_emitter:enabled", bool7, bool56, 0);
        new D7(1, "gads:nonagon:interstitial:enabled", bool7, bool56, 0);
        new D7("gads:nonagon:interstitial:ad_unit_exclusions", str6, str6);
        new D7(1, "gads:nonagon:rewardedvideo:enabled", bool7, bool56, 0);
        new D7(1, "gads:nonagon:mobile_ads_setting_manager:enabled", bool7, bool56, 0);
        k5 = new D7("gads:nonagon:rewardedvideo:ad_unit_exclusions", str6, str6);
        l5 = new D7(1, "gads:nonagon:banner:check_dp_size", bool7, bool56, 0);
        f10072m5 = new D7(1, "gads:nonagon:rewarded:load_multiple_ads", bool7, bool56, 0);
        f10078n5 = new D7(1, "gads:nonagon:return_no_fill_error_code", bool7, bool56, 0);
        f10084o5 = new D7(1, "gads:nonagon:continue_on_no_fill", bool7, bool56, 0);
        f10091p5 = new D7(1, "gads:nonagon:replace_no_ad_config_with_no_fill", bool7, bool56, 0);
        f10098q5 = new D7(1, "gads:nonagon:separate_timeout:enabled", bool7, bool56, 0);
        D7.c(-1, "gads:nonagon:parallel_renderer:count", -1);
        f10112s5 = new D7(1, "gads:nonagon:banner_recursive_renderer", bool7, bool56, 0);
        new D7(1, "gads:nonagon:app_stats_lock:enabled", bool52, bool53, 0);
        f10118t5 = new D7(1, "gads:get_app_id_from_manifest_for_app_stats_signal:enabled", bool52, bool53, 0);
        f10125u5 = new D7(1, "gads:uri_query_to_map_bg_thread:enabled", bool52, bool53, 0);
        Boolean bool57 = bool7;
        f10146x5 = new D7(1, "gads:nonagon:active_view_gmsg_background_thread:enabled", bool7, bool57, 0);
        f10151y5 = new D7(1, "gads:active_view_gmsg_separate_pool:enabled", bool7, bool57, 0);
        new D7(1, "gads:skip_init_for_app_open_ad_request:enabled", bool52, bool53, 0);
        Boolean bool58 = bool7;
        f10157z5 = new D7(1, "gads:nonagon:ad_load_on_failure_stack_trace:enabled", bool7, bool58, 0);
        f9828A5 = new D7(1, "gads:signals:ad_id_info:enabled", bool7, bool58, 0);
        f9835B5 = new D7(1, "gads:signals:cache:enabled", bool7, bool58, 0);
        new D7(1, "gads:signals:doritos:enabled", bool52, bool53, 0);
        f9842C5 = new D7(1, "gads:signals:doritos:v1:enabled", bool7, bool7, 0);
        new D7(1, "gads:signals:doritos:v2:immediate:enabled", bool52, bool53, 0);
        Boolean bool59 = bool7;
        D5 = new D7(1, "gads:signals:parental_control:enabled", bool7, bool59, 0);
        f9854E5 = new D7(1, "gads:signals:video_decoder:enabled", bool7, bool59, 0);
        f9861F5 = new D7(1, "gads:signals:banner_hardware_acceleration:enabled", bool52, bool53, 0);
        f9868G5 = new D7(1, "gads:signals:native_hardware_acceleration:enabled", bool52, bool53, 0);
        f9874H5 = new D7(1, "gads:signals:external_version:enabled", bool7, bool7, 0);
        new D7(1, "gads:attestation_token:enabled", bool52, bool53, 0);
        Boolean bool60 = bool7;
        f9913N5 = new D7(1, "gads:consent:shared_preference_reading:enabled", bool7, bool60, 0);
        f9919O5 = new D7(1, "gads:consent:iab_consent_info:enabled", bool7, bool60, 0);
        f9926P5 = new D7(1, "gads:fc_consent:shared_preference_reading:enabled", bool7, bool60, 0);
        Boolean bool61 = bool7;
        f9940R5 = new D7(1, "gads:nativeads:image:sample:enabled", bool7, bool61, 0);
        f9953T5 = new D7(1, "gads:nativeads:pub_image_scale_type:enabled", bool7, bool61, 0);
        Boolean bool62 = bool52;
        f9959U5 = new D7(1, "gads:offline_signaling:enabled", bool52, bool62, 0);
        f9973W5 = new D7(1, "gads:buffer_click_url_as_ready_to_ping:enabled", bool7, bool7, 0);
        X5 = new D7(1, "gads:predictive_prefetch_from_cld:enabled", bool52, bool62, 0);
        Y5 = new D7(1, "gads:cache_layer_from_cld:enabled", bool52, bool62, 0);
        Z5 = new D7(1, "gads:cache_layer_wait_for_app_settings:enabled", bool52, bool62, 0);
        a6 = new D7(1, "gads:precache_pool:verbose_logging", bool52, bool62, 0);
        t6 = new D7(1, "gads:memory_leak:b129558083", bool7, bool7, 0);
        u6 = new D7(1, "gads:unhandled_event_reporting:enabled", bool52, bool62, 0);
        Boolean bool63 = bool7;
        v6 = new D7(1, "gads:response_info:enabled", bool7, bool63, 0);
        w6 = new D7(1, "gads:loaded_adapter_response_response_info:enabled", bool7, bool63, 0);
        x6 = new D7(1, "gads:response_info_extras:enabled", bool7, bool63, 0);
        y6 = new D7(1, "gads:csi:interstitial_failed_to_show:enabled", bool7, bool63, 0);
        z6 = new D7(1, "gads:csi:mediation_failure:enabled", bool7, bool63, 0);
        Boolean bool64 = bool7;
        B6 = new D7(1, "gads:csi:eids_from_cld:enabled", bool7, bool64, 0);
        C6 = new D7(1, "gads:request_id_check:enabled", bool7, bool64, 0);
        F6 = new D7(1, "gads:scar_csi:enabled", bool7, bool7, 0);
        G6 = new D7(1, "gads:scar_csi_sampling:enabled", bool52, bool62, 0);
        H6 = new D7(1, "gads:query_map_eviction_fullinfo:enabled", bool52, bool62, 0);
        new D7(1, "gads:query_map_update_bg_thread:enabled", bool52, bool62, 0);
        I6 = new D7(1, "gads:query_map_eviction_ping:enabled", bool52, bool62, 0);
        new D7(1, "gads:scar_signal_comparison_experiment:enabled", bool52, bool62, 0);
        D7.d(1000, 1000, "gads:timeout_signal_collection_in_exp:millis");
        Boolean bool65 = bool7;
        J6 = new D7(1, "gads:disable_token_under_idless:enabled", bool7, bool65, 0);
        K6 = new D7(1, "gads:scar_encryption_key_for_gbid:enabled", bool7, bool65, 0);
        new D7(1, "gads:scar_decrypt_csi_for_gbid:enabled", bool52, bool62, 0);
        L6 = new D7(1, "gad:scar_token_allowlist:enabled", bool52, bool62, 0);
        N6 = new D7(1, "gads:gbid_type_two_serving:enabled", bool52, bool62, 0);
        O6 = new D7(1, "gads:gbid_type_two_serving_post:enabled", bool7, bool7, 0);
        P6 = new D7("gads:gbid_type_two_serving_content_type", str5, str5);
        Boolean bool66 = bool52;
        S6 = new D7(1, "gads:gbid_type_two_csi:enabled", bool52, bool66, 0);
        T6 = new D7(1, "gads:load_ad_error_msg_csi:enabled", bool52, bool66, 0);
        U6 = new D7(1, "gads:scar_v2:send_click_ping:enabled", bool52, bool66, 0);
        V6 = new D7(1, "gads:scar_v2:send_impression_pings:enabled", bool52, bool66, 0);
        Boolean bool67 = bool7;
        W6 = new D7(1, "gads:scar:request_id_override:enabled", bool7, bool67, 0);
        X6 = new D7(1, "gads:scar_v2:user_agent:enabled", bool7, bool67, 0);
        Z6 = new D7(1, "gads:scar_v2:prior_click_count:enabled", bool7, bool7, 0);
        c7 = new D7(1, "gads:scar:use_flag_regexes:enabled", bool7, bool7, 0);
        h7 = new D7(1, "gads:scar:ping_non_google_urls:enabled", bool52, bool66, 0);
        i7 = new D7(1, "gads:limit_scar_service_thread:enabled", bool52, bool66, 0);
        j7 = new D7(1, "gads:init_web_view_for_signal_collection_last:enabled", bool52, bool66, 0);
        k7 = new D7("gads:discontinue_unknown_fmt_list", str5, str5);
        l7 = new D7(1, "gads:optimize_query_info_for_app_start:enabled", bool52, bool66, 0);
        r7 = new D7(1, "gads:detailed_sod_latency_logging:enabled", bool52, bool66, 0);
        s7 = new D7(1, "gads:signal_collection_without_rendering:enabled", bool7, bool7, 0);
        Boolean bool68 = bool52;
        Boolean bool69 = bool68;
        u7 = new D7(2, "DISABLE_CRASH_REPORTING", bool68, bool68, 0);
        Boolean bool70 = bool69;
        v7 = new D7(1, "gads:unsampled_crash_reporting:enabled", bool69, bool70, 0);
        w7 = new D7(1, "gads:simple_promise_exception_reporting:enabled", bool69, bool70, 0);
        x7 = new D7(1, "gads:sample_javascript_engine_exceptions:enabled", bool69, bool70, 0);
        y7 = new D7(1, "gads:sample_webview_initialization_failed_exceptions:enabled", bool69, bool70, 0);
        z7 = new D7(1, "gads:exception_with_additional_slices:enabled", bool7, bool7, 0);
        A7 = new D7(1, "gads:exception_with_memory_info:enabled", bool69, bool70, 0);
        B7 = new D7(1, "gads:exception_with_app_version:enabled", bool7, bool7, 0);
        C7 = new D7(1, "gads:use_uri_to_construct_url:enabled", bool69, bool70, 0);
        Boolean bool71 = bool7;
        D7 = new D7(1, "gads:paid_event_listener:enabled", bool7, bool71, 0);
        E7 = new D7(1, "gads:interscroller_ad:enabled", bool7, bool71, 0);
        F7 = new D7(1, "gads:interscroller_ad:refresh:enabled", bool69, bool70, 0);
        D7.c(300, "gads:interscroller:min_width", 300);
        D7.c(250, "gads:interscroller:min_height", 250);
        Boolean bool72 = bool7;
        G7 = new D7(1, "gads:is_in_scroll_view_new_api:enabled", bool7, bool72, 0);
        H7 = new D7(1, "gads:nas_collect_mediaview_matrix:enabled", bool7, bool72, 0);
        I7 = new D7(1, "gads:nas_collect_layout_params:enabled", bool69, bool70, 0);
        J7 = new D7(1, "gads:nas_collect_view_path:enabled", bool69, bool70, 0);
        Boolean bool73 = bool7;
        K7 = new D7(1, "gads:policy_validator_for_all_pubs:enabled", bool7, bool73, 0);
        L7 = new D7("gad:publisher_testing:policy_validator:enabled_list", str5, str5);
        N7 = new D7(2, "NATIVE_AD_DEBUGGER_ENABLED", bool7, bool73, 0);
        Q7 = new D7(1, "gads:use_wide_viewport:enabled", bool69, bool70, 0);
        R7 = new D7(1, "gads:load_with_overview_mode:enabled", bool69, bool70, 0);
        S7 = new D7(1, "gads:wire_banner_listener_after_request:enabled", bool69, bool70, 0);
        T7 = new D7(1, "gads:wire_app_open_listener_after_request:enabled", bool69, bool70, 0);
        U7 = new D7(1, "gads:wire_interstitial_listener_after_request:enabled", bool69, bool70, 0);
        W7 = new D7(1, "gads:can_open_app_and_open_app_action:enabled", bool69, bool70, 0);
        Boolean bool74 = bool7;
        X7 = new D7(1, "gads:open_gmsg:set_uri_data_and_type:enabled", bool7, bool74, 0);
        Z7 = new D7(1, "gads:forward_bow_error_string:enabled", bool7, bool74, 0);
        a8 = new D7(1, "gads:continue_on_process_response:enabled", bool7, bool74, 0);
        c8 = new D7(1, "gads:line_item_no_fill_conversion:enabled", bool7, bool74, 0);
        e8 = new D7(1, "gads:offline_ads_notification:enabled", bool7, bool74, 0);
        f8 = new D7(1, "gads:use_new_network_api:enabled", bool7, bool74, 0);
        Boolean bool75 = bool69;
        g8 = new D7(1, "gads:request_notifications_permission:enabled", bool69, bool75, 0);
        h8 = new D7(1, "gads:redirect_users_to_notifications_settings:enabled", bool69, bool75, 0);
        Boolean bool76 = bool7;
        i8 = new D7(1, "gads:skip_opt_in_dialog:enabled", bool7, bool76, 0);
        l8 = new D7(1, "gads:show_native_ad_assets_in_offline_notification:enabled", bool7, bool76, 0);
        Boolean bool77 = bool69;
        m8 = new D7(1, "gads:skip_offline_notification_flow:enabled", bool69, bool77, 0);
        n8 = new D7(1, "gads:use_retry_strategy:enabled", bool69, bool77, 0);
        o8 = new D7(1, "gads:include_ping_attempts:enabled", bool69, bool77, 0);
        p8 = new D7(1, "gads:offline_ads:enabled", bool69, bool77, 0);
        Boolean bool78 = bool7;
        q8 = new D7(1, "gads:handle_click_recorded_event:enabled", bool7, bool78, 0);
        r8 = new D7(1, "gads:default_network_type_fine_to_unknown:enabled", bool7, bool78, 0);
        s8 = new D7(1, "gads:handle_intent_async:enabled", bool7, bool78, 0);
        t8 = new D7(1, "gads:skip_deep_link_validation_native_ads:enabled", bool7, bool78, 0);
        u8 = new D7(1, "gads:try_deep_link_fallback_native_ads:enabled", bool7, bool78, 0);
        v8 = new D7(1, "gads:in_app_link_handling_for_android_11_enabled:enabled", bool7, bool78, 0);
        Boolean bool79 = bool7;
        B8 = new D7(1, "gads:cui_monitoring_exception_enabled", bool7, bool79, 0);
        C8 = new D7(1, "gads:include_experiment_ids_in_cui_pings", bool7, bool79, 0);
        Boolean bool80 = bool69;
        E8 = new D7(1, "gads:hide_grey_title_bar:enabled", bool69, bool69, 0);
        Boolean bool81 = bool7;
        F8 = new D7(1, "gads:interstitial_ad_parameter_handler:enabled", bool7, bool81, 0);
        G8 = new D7(1, "gads:inspector:enabled", bool7, bool81, 0);
        K8 = new D7(1, "gads:inspector:shake_enabled", bool7, bool7, 0);
        P8 = new D7(1, "gads:inspector:flick_enabled", bool7, bool7, 0);
        Boolean bool82 = bool7;
        V8 = new D7(1, "gads:inspector:ad_manager_enabled", bool7, bool82, 0);
        W8 = new D7(1, "gads:inspector:server_data_enabled", bool7, bool82, 0);
        X8 = new D7(1, "gads:inspector:bidding_data_enabled", bool7, bool82, 0);
        Y8 = new D7(1, "gads:inspector:credentials_enabled", bool7, bool82, 0);
        Z8 = new D7(1, "gads:inspector:export_request_logs_enabled", bool7, bool82, 0);
        a9 = new D7(1, "gads:inspector:export_response_logs_enabled", bool7, bool82, 0);
        Boolean bool83 = bool7;
        c9 = new D7(1, "gads:inspector:sdk_version_enabled", bool7, bool83, 0);
        d9 = new D7(1, "gads:inspector:adapter_supports_init_enabled", bool7, bool83, 0);
        e9 = new D7(1, "gads:inspector:out_of_context_testing_enabled", bool7, bool83, 0);
        f9 = new D7(1, "gads:inspector:out_of_context_testing_v2_enabled", bool7, bool83, 0);
        g9 = new D7(1, "gads:inspector:plugin_enabled", bool7, bool83, 0);
        h9 = new D7(1, "gads:inspector:ad_transaction_extras_enabled", bool7, bool83, 0);
        i9 = new D7(1, "gads:inspector:ui_storage_enabled", bool7, bool83, 0);
        k9 = new D7("gads:inspector:gma_shared_preference_keys_csv", str5, str5);
        Boolean bool84 = bool80;
        l9 = new D7(1, "gads:ad_shield_version_csi:enabled", bool84, bool80, 0);
        Boolean bool85 = bool7;
        m9 = new D7(1, "gads:paw_register_webview:enabled", bool7, bool85, 0);
        n9 = new D7(1, "gads:paw_webview_early_initialization:enabled", bool7, bool85, 0);
        p9 = new D7(1, "gads:as_view_click_latency_logging:enabled", bool84, bool84, 0);
        Boolean bool86 = bool80;
        q9 = new D7(2, "DISABLE_EARLY_INITIALIZATION", bool80, bool80, 0);
        r9 = new D7(1, "gads:third_party_cookie_status_for_paw:enabled", bool7, bool7, 0);
        Boolean bool87 = bool86;
        s9 = new D7(1, "gads:csi_on_orions_belt_for_paw:enabled", bool86, bool87, 0);
        t9 = new D7(1, "gads:recording_click_for_paw:enabled", bool7, bool7, 0);
        u9 = new D7(1, "gads:init_sdk_once_for_paw:enabled", bool86, bool87, 0);
        w9 = new D7(1, "gads:num_registered_web_views_param:enabled", bool7, bool7, 0);
        z9 = new D7("gads:paw_signals_eid_allowlist", str5, str5);
        A9 = new D7(1, "gads:pact_enabled:enabled", bool7, bool7, 0);
        C9 = new D7(1, "gads:pact_polling_forever:enabled", bool86, bool87, 0);
        G9 = new D7(1, "gads:h5ads:enabled", bool7, bool7, 0);
        D7.c(5000, "gads:h5ads:max_gmsg_length", 5000);
        Boolean bool88 = bool7;
        J9 = new D7(1, "gads:native_html_video_asset:enabled", bool7, bool88, 0);
        K9 = new D7(1, "gads:native_html_image_asset:enabled", bool7, bool88, 0);
        L9 = new D7(1, "gads:rubidium_attribution_reporting:enabled", bool7, bool88, 0);
        M9 = new D7(1, "gads:open_system_browser_with_ara_param:enabled", bool7, bool88, 0);
        O9 = new D7(1, "gads:attribution_reporting_android_s:enabled", bool86, bool87, 0);
        P9 = new D7(1, "gads:ara_for_native_js_executor:enabled", bool86, bool87, 0);
        Q9 = new D7(1, "gads:ara_for_native_video:enabled", bool86, bool87, 0);
        R9 = new D7(1, "gads:ara_for_native_image:enabled", bool86, bool87, 0);
        Z9 = new D7(1, "gads:ara_unsampled_crash_reporting:enabled", bool86, bool87, 0);
        aa = new D7(1, "gads:topics_app_allowlist:enabled", bool7, bool7, 0);
        ba = new D7("gads:topics_app_allowlist_comma_separated", str5, str5);
        ea = new D7(1, "gads:topics_signal:enabled", bool86, bool87, 0);
        fa = new D7(1, "gads:topics_unsampled_exception_reporting:enabled", bool86, bool87, 0);
        ha = D7.d(timeUnit2.toMillis(1), timeUnit2.toMillis(1), "gads:topics_api_consent_in_millis");
        ia = new D7(1, "gads:ppt_check_for_topics_signal", bool7, bool7, 0);
        ka = new D7("gads:csi_log_consent:shared_preference_key_list", str5, str5);
        la = new D7("gads:gen204_log_consent:shared_preference_key_list", str5, str5);
        Boolean bool89 = bool86;
        new D7(1, "gads:leibniz:events:enabled", bool86, bool89, 0);
        ma = new D7(1, "gads:msa:alphavis_enabled", bool86, bool89, 0);
        na = new D7(1, "gads:msa:adutilalphavis_enabled", bool86, bool89, 0);
        oa = new D7(1, "gads:msa:nativealphavis_enabled", bool86, bool89, 0);
        qa = new D7(1, "gads:msa:vswfl", bool7, bool7, 0);
        ra = new D7(1, "gads:msa:poslogger", bool86, bool89, 0);
        sa = new D7(1, "gads:new_dynamite_module_method:enabled", bool86, bool89, 0);
        Boolean bool90 = bool7;
        ua = new D7(1, "gads:read_pub_callback_param_open_gmsg:enabled", bool7, bool90, 0);
        va = new D7(1, "gads:read_pub_callback_param_click_gmsg:enabled", bool7, bool90, 0);
        wa = new D7(1, "gads:forward_physical_click_to_ad_listener:enabled", bool7, bool90, 0);
        xa = new D7(1, "gads:webview_destroy_workaround:enabled", bool7, bool90, 0);
        ya = new D7(1, "gads:evaluate_js_on_ui_thread:enabled", bool86, bool89, 0);
        za = new D7(1, "gads:mraid_collapse_on_ui_thread:enabled", bool7, bool7, 0);
        Aa = new D7(1, "gads:mraid_collapse_remove_view_before_dismiss:enabled", bool86, bool89, 0);
        Ba = new D7(1, "gads:mraid_collapse_remove_parent:enabled", bool86, bool89, 0);
        Ca = new D7(1, "gads:mraid_collapse_catch_exception:enabled", bool86, bool89, 0);
        Da = new D7(1, "gads:appstate_getresource_fix:enabled", bool7, bool7, 0);
        Ea = new D7(1, "gads:convert_ad_unit_lower_case_rtb:enabled", bool86, bool89, 0);
        Fa = new D7(1, "gads:drx_ad_unit_regex_case_insensitive:enabled", bool86, bool89, 0);
        Ga = new D7(1, "gads:csi_ping_for_invalid_dynamite_flags_access:enabled", bool86, bool89, 0);
        Ha = new D7(1, "gads:gestures:paos:enabled", bool7, bool7, 0);
        Ia = new D7(1, "gads:normalized_device_volume:enabled", bool86, bool89, 0);
        Boolean bool91 = bool7;
        Ja = new D7(1, "gads:register_receiver_options:enabled", bool7, bool91, 0);
        Ka = new D7(1, "gads:catching_security_exception_on_intent:enabled", bool7, bool91, 0);
        La = new D7(1, "gads:drop_is_sidewinder:enabled", bool7, bool91, 0);
        Ma = new D7(1, "gads:explicit_intent_on_download:enabled", bool7, bool91, 0);
        Na = new D7(1, "gads:queryInfo_generate_bg:enabled", bool86, bool89, 0);
        Oa = new D7(1, "gads:bg_banner_resume:enabled", bool86, bool89, 0);
        Pa = new D7(1, "gads:bg_banner_destroy:enabled", bool86, bool89, 0);
        Qa = new D7(1, "gads:bg_banner_pause:enabled", bool86, bool89, 0);
        Boolean bool92 = bool7;
        Ra = new D7(2, "OPTIMIZE_INITIALIZATION", bool7, bool92, 0);
        Sa = new D7(2, "OPTIMIZE_AD_LOADING", bool7, bool92, 0);
        Va = new D7(1, "gads:manifest_flag_collection:enabled", bool86, bool86, 0);
        Boolean bool93 = bool7;
        Wa = new D7(1, "gads:remove_ua_lock:enabled", bool7, bool93, 0);
        Xa = new D7(1, "gads:fixed_size_bg_thread_pool:enabled", bool7, bool93, 0);
        Za = new D7(1, "gads:allow_core_thread_timeout:enabled", bool7, bool93, 0);
        ab = new D7(1, "gads:bstar_csi:enabled", bool7, bool93, 0);
        bb = new D7(1, "gads:bstar_signals:enabled", bool7, bool93, 0);
        Boolean bool94 = bool86;
        cb = new D7(1, "gads:bstar_display_count_signal:enabled", bool86, bool94, 0);
        db = new D7(1, "gads:bstar_display_count_impression_url_param:enabled", bool86, bool94, 0);
        Boolean bool95 = bool7;
        eb = new D7(1, "gads:emulator:ranchu_check_enabled", bool7, bool95, 0);
        fb = new D7(1, "gads:unity_signals:enabled", bool7, bool95, 0);
        gb = new D7(1, "gads:unity_view_spam_signals:enabled", bool7, bool95, 0);
        hb = new D7(1, "gads:full_screen_1px_open:enabled", bool7, bool95, 0);
        ib = new D7(1, "gads:app_id_as_session_token:enabled", bool86, bool94, 0);
        new D7(1, "gads:lmd_overlay:enabled", bool7, bool7, 0);
        jb = new D7(1, "gads:lmd_overlay_v56_plus:enabled", bool86, bool94, 0);
        Boolean bool96 = bool7;
        kb = new D7(1, "gads:custom_click_gesture_v2:enabled", bool7, bool96, 0);
        lb = new D7(1, "gads:iltv_adloader_banner:enabled", bool7, bool96, 0);
        mb = new D7(1, "gads:mixed_content_never_allow:enabled", bool86, bool94, 0);
        nb = new D7(1, "gads:webview_sound_effects:disabled", bool86, bool94, 0);
        ob = new D7(1, "gads:csi_ping_for_paid_event_callback:enabled", bool86, bool94, 0);
        pb = new D7(1, "gads:adapter_versions_in_every_ad_request:enabled", bool7, bool7, 0);
        qb = new D7(1, "gads:app_settings_expiry_check_on_init:enabled", bool86, bool94, 0);
        rb = new D7(1, "gads:app_settings_expiry_check_in_getter:enabled", bool86, bool94, 0);
        sb = new D7(1, "gads:use_server_defined_cld_ttl:enabled", bool86, bool94, 0);
        ub = new D7("gads:disabled_signals_list", str5, str5);
        vb = new D7("gads:cached_signals_list", str5, str5);
        wb = new D7(1, "gads:auto_refresh_cached_signals:enabled", bool86, bool94, 0);
        xb = new D7(1, "gads:caching_signals_source_refactor:enabled", bool86, bool94, 0);
        yb = new D7(1, "gads:use_stale_cached_signals:enabled", bool86, bool94, 0);
        zb = new D7(1, "gads:csi_for_stale_cached_signals:enabled", bool86, bool94, 0);
        Boolean bool97 = bool7;
        Ab = new D7(1, "gads:use_app_open_ad_for_cld:enabled", bool7, bool97, 0);
        Bb = new D7(1, "gads:populate_additional_native_ad_options:enabled", bool7, bool97, 0);
        Cb = new D7(1, "gads:migrate_call_from_schedule_at_fixed_rate:enabled", bool86, bool94, 0);
        Boolean bool98 = bool7;
        Db = new D7(1, "gads:in_ad_unit:enabled", bool7, bool98, 0);
        Eb = new D7(1, "gads:lock_screen_webviews:enabled", bool7, bool98, 0);
        Fb = new D7(1, "gads:skip_mobius_signal:enabled", bool7, bool98, 0);
        Gb = new D7(1, "gads:skip_constants_signal:enabled", bool7, bool98, 0);
        Hb = new D7(1, "gads:msa:cxyun:enabled", bool86, bool94, 0);
        Ib = new D7(1, "gads:use_local_ad_shield_utils:enabled", bool86, bool94, 0);
        Jb = new D7(1, "gads:maybe_use_new_api_for_battery_signal:enabled", bool86, bool94, 0);
        lc = new D7(1, "gads:mute_webview_audio_when_paused:enabled", bool7, bool7, 0);
        mc = new D7(1, "gads:pause_resume_banner_webview_on_visibility_change", bool86, bool94, 0);
        nc = new D7(1, "gads:log_webview_audio_mute_supported:enabled", bool86, bool94, 0);
        oc = new D7(1, "gads:log_webview_pause_resume_exceptions:enabled", bool86, bool94, 0);
        pc = new D7(1, "gads:csi_for_initialization_latency_metrics:enabled", bool86, bool94, 0);
        qc = new D7(1, "gads:maybe_invoke_remove_view_call_in_close_overlay", bool86, bool94, 0);
        tc = new D7(1, "gads:read_ignore_click_action_param_open_gmsg:enabled", bool86, bool94, 0);
        uc = new D7(1, "gads:install_source_info_signal:enabled", bool7, bool7, 0);
        vc = new D7(1, "gads:native_video_get_current_time_fix:enabled", bool86, bool94, 0);
        Boolean bool99 = bool7;
        wc = new D7(1, "gads:enable_hsdp_migration_signal", bool7, bool99, 0);
        zc = new D7(1, "gads:enable_afai_signal", bool7, bool99, 0);
        Ac = new D7(1, "gads:enable_compose_csi_logging", bool86, bool94, 0);
        Bc = new D7(1, "gads:ad_overlay_info_parcel_memory_leak_fix", bool86, bool94, 0);
        Cc = new D7(1, "gads:remote_service_memory_leak_fix", bool86, bool94, 0);
        Ec = new D7(1, "gads:immersive_video_ads:enabled", bool7, bool7, 0);
        Fc = new D7(1, "gads:add_exception_to_failed_adapter_init_cui:enabled", bool86, bool94, 0);
        Gc = new D7(1, "gads:enable_log_scion_event_gmsg_for_native_js:enabled", bool86, bool94, 0);
        Hc = new D7(1, "gads:should_sample_fetch_rtb_info_exception:enabled", bool7, bool7, 0);
        Ic = new D7(1, "gads:ping_mobius_linking:enabled", bool86, bool94, 0);
        Jc = new D7(1, "gads:ping_custom_tab_renderer:enabled", bool86, bool94, 0);
        Kc = new D7(1, "gads:should_use_start_activity_for_result:enabled", bool86, bool94, 0);
        Lc = new D7(1, "gads:should_send_csi_pings_for_hsdp:enabled", bool86, bool94, 0);
        Nc = new D7(1, "gads:csi:enable_unsampled_csi_ping", bool86, bool94, 0);
        Oc = new D7(1, "gads:disable_webview_settings_location", bool86, bool94, 0);
        Pc = new D7(1, "gads:disable_web_chrome_client_location", bool86, bool94, 0);
        Qc = new D7(1, "gads:log_webview_location_requested", bool86, bool94, 0);
        Rc = new D7(1, "gads:new_condition_for_refresh_timers", bool86, bool94, 0);
        Sc = new D7(1, "gads:ping_spherical_video_processor:enabled", bool86, bool94, 0);
        Tc = new D7(1, "gads:new_csi_param_for_banner_refresh", bool7, bool7, 0);
    }

    /* JADX INFO: finally extract failed */
    public static void a(Context context) {
        G7 g72 = new G7(context, 0);
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
            g72.a();
            StrictMode.setThreadPolicy(threadPolicy);
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicy);
            throw th;
        }
    }
}
