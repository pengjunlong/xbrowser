package p000;

import android.text.TextUtils;
import com.mmbox.xbrowser.BrowserActivity;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xi extends li {

    /* renamed from: xi$a */
    public class RunnableC0715a implements Runnable {
        public RunnableC0715a(xi xiVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            zh.m3761K().o0();
            BrowserActivity.M0().K1();
        }
    }

    public xi(String str) {
        super(str, false);
    }

    @Override // p000.li
    /* renamed from: d */
    public String mo99d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("accept_cookies", rd.m2851M().m2880U("accept_cookies", true));
            jSONObject.put("disable-third-cookies", rd.m2851M().m2880U("disable-third-cookies", false));
            jSONObject.put("active-ad-block", rd.m2851M().m2880U("active-ad-block", false));
            jSONObject.put("support-volume-page-down", rd.m2851M().m2880U("support-volume-page-down", false));
            jSONObject.put("auto-sniff-media", rd.m2851M().m2880U("auto-sniff-media", false));
            jSONObject.put("deep-sniff-media", rd.m2851M().m2880U("deep-sniff-media", false));
            jSONObject.put("disable-read-mode", rd.m2851M().m2880U("disable-read-mode", false));
            jSONObject.put("accept-eula", rd.m2851M().m2880U("accept-eula", true));
            jSONObject.put("save-user-password", rd.m2851M().m2880U("save-user-password", true));
            jSONObject.put("unlock-to-view-his", rd.m2851M().m2880U("unlock-to-view-his", false));
            jSONObject.put("browser_theme", rd.m2851M().m2879T("browser_theme", zh.m3761K().m3768E()));
            jSONObject.put("clean_history_checked", rd.m2851M().m2880U("clean_history_checked", false));
            jSONObject.put("show_security_warnings", rd.m2851M().m2880U("show_security_warnings", false));
            jSONObject.put("dont-upload-user-exp-data", rd.m2851M().m2880U("dont-upload-user-exp-data", false));
            jSONObject.put("enable_geolocation", rd.m2851M().m2880U("enable_geolocation", false));
            jSONObject.put("clean_web_cookies_checked", rd.m2851M().m2880U("clean_web_cookies_checked", false));
            jSONObject.put("clean_history_checked", rd.m2851M().m2880U("clean_history_checked", false));
            jSONObject.put("clean_web_app_cache_checked", rd.m2851M().m2880U("clean_web_app_cache_checked", false));
            jSONObject.put("clean-web-cache-on-exit", rd.m2851M().m2880U("clean-web-cache-on-exit", false));
            jSONObject.put("force-user-scalable", rd.m2851M().m2880U("force-user-scalable", false));
            jSONObject.put("auto-wrap-when-scaled", rd.m2851M().m2880U("auto-wrap-when-scaled", false));
            jSONObject.put("toolbar_layout_type", rd.m2851M().m2878S("toolbar_layout_type", 0));
            jSONObject.put("browser_layout_type", rd.m2851M().m2878S("browser_layout_type", 32772));
            jSONObject.put("ad_rule_update_circle", rd.m2851M().m2878S("ad_rule_update_circle", 0));
            jSONObject.put("recovery_tab_type", rd.m2851M().m2878S("recovery_tab_type", 0));
            jSONObject.put("custom_search_urls", rd.m2851M().m2879T("custom_search_urls", ""));
            jSONObject.put("trans_engine_url", rd.m2851M().m2879T("trans_engine_url", ""));
            jSONObject.put("custom_ua", rd.m2851M().m2879T("custom_ua", ""));
            jSONObject.put("rule_file_info", rd.m2851M().m2879T("rule_file_info", ""));
            jSONObject.put("unlock-password", rd.m2851M().m2879T("unlock-password", "{}"));
            jSONObject.put("default_brightness", rd.m2851M().m2878S("default_brightness", -1));
            jSONObject.put("support-switch-tab-gesture", rd.m2851M().m2880U("support-switch-tab-gesture", false));
            jSONObject.put("disable-pull-to-refresh-gesture", rd.m2851M().m2880U("disable-pull-to-refresh-gesture", false));
            jSONObject.put("disable-search-bar-hotword", rd.m2851M().m2880U("disable-search-bar-hotword", false));
            jSONObject.put("disable-search-suggestion", rd.m2851M().m2880U("disable-search-suggestion", false));
            jSONObject.put("do-not-show-browser-his", rd.m2851M().m2880U("do-not-show-browser-his", false));
            jSONObject.put("do-not-show-clipboard-content", rd.m2851M().m2880U("do-not-show-clipboard-content", false));
            jSONObject.put("do-not-show-search-his", rd.m2851M().m2880U("do-not-show-search-his", false));
            jSONObject.put("user_download_dir", rd.m2851M().m2871J());
            jSONObject.put("enable_javascript", rd.m2851M().m2880U("enable_javascript", true));
            jSONObject.put("enable-smart-adb", rd.m2851M().m2880U("enable-smart-adb", false));
            jSONObject.put("block-pop-window", rd.m2851M().m2880U("block-pop-window", false));
            jSONObject.put("enter_fullscreen_mode", rd.m2851M().m2880U("enter_fullscreen_mode", false));
            jSONObject.put("enter-night-mode", rd.m2851M().m2880U("enter-night-mode", false));
            jSONObject.put("follow-sys-dark-mode", rd.m2851M().m2880U("follow-sys-dark-mode", false));
            jSONObject.put("enter-private-mode", rd.m2851M().m2880U("enter-private-mode", false));
            jSONObject.put("use-public-download-dir", rd.m2851M().m2880U("use-public-download-dir", false));
            jSONObject.put("hide-add-qa-btn", rd.m2851M().m2880U("hide-add-qa-btn", false));
            jSONObject.put("enable_call_app", rd.m2851M().m2880U("enable_call_app", true));
            jSONObject.put("enable-dnt", rd.m2851M().m2880U("enable-dnt", false));
            jSONObject.put("enable-remote-debug", rd.m2851M().m2880U("enable-remote-debug", false));
            jSONObject.put("home_page", rd.m2851M().m2879T("home_page", "x:home"));
            jSONObject.put("user_search_url", rd.m2851M().m2879T("user_search_url", null));
            jSONObject.put("home_page_bg", rd.m2851M().m2879T("home_page_bg", null));
            jSONObject.put("home_icon_alpha", rd.m2851M().m2878S("home_icon_alpha", 255));
            jSONObject.put("keep-screen-on", rd.m2851M().m2880U("keep-screen-on", false));
            jSONObject.put("load_images", rd.m2851M().m2880U("load_images", true));
            jSONObject.put("night_brightness", rd.m2851M().m2878S("night_brightness", 15));
            jSONObject.put("open-search-in-new-tab", rd.m2851M().m2880U("open-search-in-new-tab", false));
            jSONObject.put("confirm-when-close-tabs", rd.m2851M().m2880U("confirm-when-close-tabs", false));
            jSONObject.put("close-tab-in-order", rd.m2851M().m2880U("close-tab-in-order", false));
            jSONObject.put("force-open-in-new-tab", rd.m2851M().m2880U("force-open-in-new-tab", false));
            jSONObject.put("open-unclose-tab", rd.m2851M().m2880U("open-unclose-tab", true));
            jSONObject.put("limit_xproxy_flow", rd.m2851M().m2880U("limit_xproxy_flow", true));
            jSONObject.put("play-video-with-fullscreen", rd.m2851M().m2880U("play-video-with-fullscreen", false));
            jSONObject.put("PLS_RANK_MESSAGE_SHOWED", rd.m2851M().m2880U("PLS_RANK_MESSAGE_SHOWED", false));
            jSONObject.put("PLS_SHARE_MESSAGE_SHOWED", rd.m2851M().m2880U("PLS_SHARE_MESSAGE_SHOWED", false));
            jSONObject.put("ranking_message_bar_showed", rd.m2851M().m2880U("ranking_message_bar_showed", false));
            jSONObject.put("show-ad-block-toast", rd.m2851M().m2880U("show-ad-block-toast", false));
            jSONObject.put("showed_tips", rd.m2851M().m2879T("showed_tips", ""));
            jSONObject.put("support_adjust_brightness", rd.m2851M().m2880U("support_adjust_brightness", true));
            jSONObject.put("strong_block_hits", rd.m2851M().m2878S("strong_block_hits", 0));
            jSONObject.put("support_proxy", rd.m2851M().m2880U("support_proxy", false));
            jSONObject.put("support-cookies-in-priv", rd.m2851M().m2880U("support-cookies-in-priv", true));
            jSONObject.put("status_bar_style_new", rd.m2851M().m2879T("status_bar_style_new", "-1"));
            jSONObject.put("support-instant-tran", rd.m2851M().m2880U("support-instant-tran", false));
            jSONObject.put("support-lookup-words", rd.m2851M().m2880U("support-lookup-words", false));
            jSONObject.put("support-quick-gesture", rd.m2851M().m2880U("support-quick-gesture", false));
            jSONObject.put("support-multi-win", rd.m2851M().m2880U("support-multi-win", false));
            jSONObject.put("support-touch-page-down", rd.m2851M().m2880U("support-touch-page-down", false));
            jSONObject.put("support-super-cache", rd.m2851M().m2880U("support-super-cache", false));
            jSONObject.put("auto-clean-web-cache", rd.m2851M().m2880U("auto-clean-web-cache", false));
            jSONObject.put("text_zoom", rd.m2851M().m2878S("text_zoom", 10));
            jSONObject.put("show-confirm-dlg-on-exit", rd.m2851M().m2880U("show-confirm-dlg-on-exit", false));
            for (int i = 0; i < rd.I0.length; i++) {
                jSONObject.put(rd.I0[i], rd.m2851M().m2872K(rd.I0[i]));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // p000.li
    /* renamed from: e */
    public void mo100e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            rd.m2851M().w0("accept_cookies", tc.m3085a(jSONObject, "accept_cookies"));
            rd.m2851M().w0("disable-third-cookies", tc.m3085a(jSONObject, "disable-third-cookies"));
            rd.m2851M().w0("active-ad-block", tc.m3085a(jSONObject, "active-ad-block"));
            rd.m2851M().w0("support-volume-page-down", tc.m3085a(jSONObject, "support-volume-page-down"));
            rd.m2851M().w0("auto-sniff-media", tc.m3085a(jSONObject, "auto-sniff-media"));
            rd.m2851M().w0("deep-sniff-media", tc.m3085a(jSONObject, "deep-sniff-media"));
            rd.m2851M().w0("disable-read-mode", tc.m3085a(jSONObject, "disable-read-mode"));
            rd.m2851M().w0("accept-eula", true);
            rd.m2851M().w0("save-user-password", tc.m3085a(jSONObject, "save-user-password"));
            rd.m2851M().w0("unlock-to-view-his", tc.m3085a(jSONObject, "unlock-to-view-his"));
            rd.m2851M().A0("browser_theme", tc.m3092h(jSONObject, "browser_theme"));
            rd.m2851M().w0("clean_history_checked", tc.m3085a(jSONObject, "clean_history_checked"));
            rd.m2851M().w0("show_security_warnings", tc.m3085a(jSONObject, "show_security_warnings"));
            rd.m2851M().w0("dont-upload-user-exp-data", tc.m3085a(jSONObject, "dont-upload-user-exp-data"));
            rd.m2851M().w0("enable_geolocation", tc.m3085a(jSONObject, "enable_geolocation"));
            rd.m2851M().w0("clean_web_cookies_checked", tc.m3085a(jSONObject, "clean_web_cookies_checked"));
            rd.m2851M().w0("clean_history_checked", tc.m3085a(jSONObject, "clean_history_checked"));
            rd.m2851M().w0("clean_web_app_cache_checked", tc.m3085a(jSONObject, "clean_web_app_cache_checked"));
            rd.m2851M().w0("force-user-scalable", tc.m3085a(jSONObject, "force-user-scalable"));
            rd.m2851M().w0("auto-wrap-when-scaled", tc.m3085a(jSONObject, "auto-wrap-when-scaled"));
            rd.m2851M().w0("clean-web-cache-on-exit", tc.m3085a(jSONObject, "clean-web-cache-on-exit"));
            rd.m2851M().x0("toolbar_layout_type", tc.m3087c(jSONObject, "toolbar_layout_type"));
            rd.m2851M().x0("browser_layout_type", tc.m3087c(jSONObject, "browser_layout_type"));
            rd.m2851M().x0("ad_rule_update_circle", tc.m3088d(jSONObject, "ad_rule_update_circle", 0));
            rd.m2851M().x0("recovery_tab_type", tc.m3088d(jSONObject, "recovery_tab_type", 0));
            rd.m2851M().A0("custom_search_urls", tc.m3092h(jSONObject, "custom_search_urls"));
            rd.m2851M().A0("trans_engine_url", tc.m3092h(jSONObject, "trans_engine_url"));
            rd.m2851M().A0("custom_ua", tc.m3092h(jSONObject, "custom_ua"));
            rd.m2851M().A0("rule_file_info", tc.m3092h(jSONObject, "rule_file_info"));
            rd.m2851M().A0("unlock-password", tc.m3092h(jSONObject, "unlock-password"));
            rd.m2851M().x0("default_brightness", tc.m3087c(jSONObject, "default_brightness"));
            rd.m2851M().w0("support-switch-tab-gesture", tc.m3085a(jSONObject, "support-switch-tab-gesture"));
            rd.m2851M().w0("disable-pull-to-refresh-gesture", tc.m3085a(jSONObject, "disable-pull-to-refresh-gesture"));
            rd.m2851M().w0("disable-search-bar-hotword", tc.m3085a(jSONObject, "disable-search-bar-hotword"));
            rd.m2851M().w0("disable-search-suggestion", tc.m3085a(jSONObject, "disable-search-suggestion"));
            rd.m2851M().w0("do-not-show-browser-his", tc.m3085a(jSONObject, "do-not-show-browser-his"));
            rd.m2851M().w0("do-not-show-clipboard-content", tc.m3085a(jSONObject, "do-not-show-clipboard-content"));
            rd.m2851M().w0("do-not-show-search-his", tc.m3085a(jSONObject, "do-not-show-search-his"));
            rd.m2851M().A0("user_download_dir", tc.m3092h(jSONObject, "user_download_dir"));
            rd.m2851M().w0("enable_javascript", tc.m3085a(jSONObject, "enable_javascript"));
            rd.m2851M().w0("enable-smart-adb", tc.m3085a(jSONObject, "enable-smart-adb"));
            rd.m2851M().w0("block-pop-window", tc.m3085a(jSONObject, "block-pop-window"));
            rd.m2851M().w0("enter_fullscreen_mode", tc.m3085a(jSONObject, "enter_fullscreen_mode"));
            rd.m2851M().w0("enter-night-mode", tc.m3085a(jSONObject, "enter-night-mode"));
            rd.m2851M().w0("follow-sys-dark-mode", tc.m3085a(jSONObject, "follow-sys-dark-mode"));
            rd.m2851M().w0("enter-private-mode", tc.m3085a(jSONObject, "enter-private-mode"));
            rd.m2851M().w0("use-public-download-dir", tc.m3085a(jSONObject, "use-public-download-dir"));
            rd.m2851M().w0("hide-add-qa-btn", tc.m3085a(jSONObject, "hide-add-qa-btn"));
            rd.m2851M().w0("enable_call_app", tc.m3085a(jSONObject, "enable_call_app"));
            rd.m2851M().w0("enable-dnt", tc.m3085a(jSONObject, "enable-dnt"));
            rd.m2851M().w0("enable-remote-debug", tc.m3085a(jSONObject, "enable-remote-debug"));
            rd.m2851M().A0("home_page", tc.m3092h(jSONObject, "home_page"));
            String m3092h = tc.m3092h(jSONObject, "user_search_url");
            rd.m2851M().A0("user_search_url", m3092h);
            if (!TextUtils.isEmpty(m3092h)) {
                rd.m2851M().x0 = null;
            }
            try {
                rd.m2851M().A0("home_page_bg", tc.m3092h(jSONObject, "home_page_bg"));
            } catch (Exception unused) {
            }
            rd.m2851M().x0("home_icon_alpha", tc.m3087c(jSONObject, "home_icon_alpha"));
            rd.m2851M().w0("keep-screen-on", tc.m3085a(jSONObject, "keep-screen-on"));
            rd.m2851M().w0("load_images", tc.m3085a(jSONObject, "load_images"));
            rd.m2851M().x0("night_brightness", tc.m3087c(jSONObject, "night_brightness"));
            rd.m2851M().w0("open-search-in-new-tab", tc.m3085a(jSONObject, "open-search-in-new-tab"));
            rd.m2851M().w0("confirm-when-close-tabs", tc.m3085a(jSONObject, "confirm-when-close-tabs"));
            rd.m2851M().w0("close-tab-in-order", tc.m3085a(jSONObject, "close-tab-in-order"));
            rd.m2851M().w0("force-open-in-new-tab", tc.m3085a(jSONObject, "force-open-in-new-tab"));
            rd.m2851M().w0("open-unclose-tab", tc.m3085a(jSONObject, "open-unclose-tab"));
            rd.m2851M().w0("limit_xproxy_flow", tc.m3085a(jSONObject, "limit_xproxy_flow"));
            rd.m2851M().w0("play-video-with-fullscreen", tc.m3085a(jSONObject, "play-video-with-fullscreen"));
            rd.m2851M().w0("PLS_RANK_MESSAGE_SHOWED", tc.m3085a(jSONObject, "PLS_RANK_MESSAGE_SHOWED"));
            rd.m2851M().w0("PLS_SHARE_MESSAGE_SHOWED", tc.m3085a(jSONObject, "PLS_SHARE_MESSAGE_SHOWED"));
            rd.m2851M().w0("ranking_message_bar_showed", tc.m3085a(jSONObject, "ranking_message_bar_showed"));
            rd.m2851M().w0("show-ad-block-toast", tc.m3085a(jSONObject, "show-ad-block-toast"));
            rd.m2851M().A0("showed_tips", tc.m3092h(jSONObject, "showed_tips"));
            rd.m2851M().w0("support_adjust_brightness", tc.m3085a(jSONObject, "support_adjust_brightness"));
            rd.m2851M().x0("strong_block_hits", tc.m3087c(jSONObject, "strong_block_hits"));
            rd.m2851M().w0("support_proxy", tc.m3085a(jSONObject, "support_proxy"));
            rd.m2851M().w0("support-cookies-in-priv", tc.m3085a(jSONObject, "support-cookies-in-priv"));
            rd.m2851M().A0("status_bar_style_new", tc.m3092h(jSONObject, "status_bar_style_new"));
            rd.m2851M().w0("support-instant-tran", tc.m3085a(jSONObject, "support-instant-tran"));
            rd.m2851M().w0("support-lookup-words", tc.m3085a(jSONObject, "support-lookup-words"));
            rd.m2851M().w0("support-multi-win", tc.m3085a(jSONObject, "support-multi-win"));
            rd.m2851M().w0("support-quick-gesture", tc.m3085a(jSONObject, "support-quick-gesture"));
            rd.m2851M().w0("support-touch-page-down", tc.m3085a(jSONObject, "support-touch-page-down"));
            rd.m2851M().w0("support-super-cache", tc.m3085a(jSONObject, "support-super-cache"));
            rd.m2851M().w0("auto-clean-web-cache", tc.m3085a(jSONObject, "auto-clean-web-cache"));
            rd.m2851M().x0("text_zoom", tc.m3087c(jSONObject, "text_zoom"));
            rd.m2851M().w0("show-confirm-dlg-on-exit", tc.m3085a(jSONObject, "show-confirm-dlg-on-exit"));
            for (int i = 0; i < rd.I0.length; i++) {
                rd.m2851M().A0(rd.I0[i], tc.m3092h(jSONObject, rd.I0[i]));
            }
            rd.m2851M().X0();
            zh.m3761K().j0();
        } catch (Exception e) {
            e = e;
        }
        try {
            BrowserActivity.M0().runOnUiThread(new RunnableC0715a(this));
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
        }
    }
}
