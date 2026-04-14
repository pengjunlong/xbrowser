package p000;

import android.content.ClipboardManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.searchbox.SuggestionInputView;
import com.xbrowser.play.R;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* loaded from: classes.dex */
public class vh implements nb, View.OnClickListener, SuggestionInputView.InterfaceC0218d {

    /* renamed from: k */
    public static HashMap<String, String> f3254k;

    /* renamed from: a */
    public SuggestionInputView f3255a;

    /* renamed from: c */
    public ImageView f3257c;

    /* renamed from: d */
    public ImageView f3258d;

    /* renamed from: e */
    public BrowserActivity f3259e;

    /* renamed from: f */
    public Drawable f3260f;

    /* renamed from: g */
    public Drawable f3261g;

    /* renamed from: h */
    public ImageView f3262h;

    /* renamed from: i */
    public TextView f3263i;

    /* renamed from: b */
    public String f3256b = null;

    /* renamed from: j */
    public int f3264j = 3;

    /* renamed from: vh$a */
    public class ViewOnClickListenerC0647a implements View.OnClickListener {
        public ViewOnClickListenerC0647a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String mo810b = vh.this.f3259e.l0().m2075p().mo810b();
            vh.this.f3263i.setVisibility(8);
            try {
                String str = "x:adb-log?filter=" + Base64.encodeToString(mo810b.getBytes("utf8"), 2);
                Log.i("ad-block", "show hit ad origin url:" + str);
                vh.this.f3259e.i1(str, true, 0);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: vh$b */
    public class ViewOnClickListenerC0648b implements View.OnClickListener {
        public ViewOnClickListenerC0648b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            vh.this.f3259e.e1();
        }
    }

    /* renamed from: vh$c */
    public class RunnableC0649c implements Runnable {
        public RunnableC0649c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            vh.this.f3259e.v0().requestFocus();
        }
    }

    /* renamed from: vh$d */
    public class RunnableC0650d implements Runnable {
        public RunnableC0650d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (rd.m2851M().f2818S) {
                    vh.this.m3335U((ClipboardManager) BrowserActivity.M0().getSystemService("clipboard"));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: vh$e */
    public class ClipboardManagerOnPrimaryClipChangedListenerC0651e implements ClipboardManager.OnPrimaryClipChangedListener {

        /* renamed from: a */
        public final /* synthetic */ ClipboardManager f3269a;

        public ClipboardManagerOnPrimaryClipChangedListenerC0651e(ClipboardManager clipboardManager) {
            this.f3269a = clipboardManager;
        }

        @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
        public void onPrimaryClipChanged() {
            try {
                vh.this.m3335U(this.f3269a);
            } catch (Exception unused) {
            }
        }
    }

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        f3254k = hashMap;
        hashMap.put("http://baidu.com", "http://m.baidu.com");
    }

    public vh(BrowserActivity browserActivity) {
        this.f3255a = null;
        this.f3257c = null;
        this.f3258d = null;
        this.f3259e = null;
        this.f3260f = null;
        this.f3261g = null;
        this.f3262h = null;
        this.f3263i = null;
        this.f3259e = browserActivity;
        this.f3255a = (SuggestionInputView) browserActivity.findViewById(R.id.search_box);
        this.f3257c = (ImageView) browserActivity.findViewById(R.id.search_ctrl_btn);
        this.f3258d = (ImageView) browserActivity.findViewById(R.id.search_holder_ctrl_btn);
        this.f3262h = (ImageView) browserActivity.findViewById(R.id.fav_icon);
        TextView textView = (TextView) browserActivity.findViewById(R.id.blocking_indicator);
        this.f3263i = textView;
        if (textView != null) {
            textView.setOnClickListener(new ViewOnClickListenerC0647a());
        }
        Drawable drawable = this.f3262h.getDrawable();
        this.f3260f = drawable;
        this.f3261g = drawable;
        this.f3262h.setOnClickListener(new ViewOnClickListenerC0648b());
        this.f3257c.setOnClickListener(this);
        this.f3258d.setOnClickListener(this);
        this.f3255a.setListener(this);
        m3325I(3);
        if (rd.m2851M().f2818S) {
            a0();
        }
    }

    /* renamed from: O */
    public static boolean m3323O(String str) {
        if (m3324R(str)) {
            return false;
        }
        if (str.startsWith("com.") || str.startsWith("org.") || str.startsWith("java.") || str.endsWith(".png") || str.endsWith(".zip") || str.endsWith(".exe") || str.endsWith(".rar") || str.endsWith(".jpg") || str.endsWith(".avi") || str.endsWith(".mp4") || str.endsWith(".apk") || str.endsWith(".pdf") || str.endsWith(".zip") || str.endsWith(".mp3") || str.endsWith(".exe") || str.endsWith(".efi")) {
            return true;
        }
        return (Patterns.WEB_URL.matcher(str).matches() || sc.f2950b.matcher(str).matches()) ? false : true;
    }

    /* renamed from: R */
    public static boolean m3324R(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http:") || str.startsWith("https:") || str.startsWith("tel:") || str.startsWith("about:") || str.startsWith("data:") || str.startsWith("content:") || str.startsWith("x:") || str.startsWith("magnet:") || str.startsWith("javascript:") || str.startsWith("inline:") || str.startsWith("market:") || str.startsWith("filefast:") || str.startsWith("inline:") || str.startsWith("bilibli:");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r5 != false) goto L8;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3325I(int i) {
        this.f3264j = i;
        this.f3258d.setVisibility(0);
        if (i == 0) {
            this.f3258d.setImageLevel(3);
            this.f3257c.getDrawable().setLevel(1);
            return;
        }
        if (i != 3) {
            if (i == 2) {
                boolean m3781S = zh.m3761K().m3781S();
                ImageView imageView = this.f3258d;
                if (m3781S) {
                    imageView.setImageLevel(2);
                } else {
                    imageView.setImageLevel(0);
                }
            } else if (i == 1) {
                this.f3258d.setImageLevel(1);
            } else {
                if (i == 5) {
                    this.f3258d.setImageLevel(1);
                    this.f3258d.setVisibility(8);
                    return;
                }
                this.f3258d.setImageLevel(0);
            }
            this.f3257c.setImageLevel(0);
            return;
        }
        this.f3258d.setImageLevel(3);
        this.f3257c.setImageLevel(2);
    }

    /* renamed from: J */
    public String m3326J() {
        return this.f3255a.getFinalText();
    }

    /* renamed from: K */
    public final String m3327K(String str) {
        String string = this.f3259e.getString(R.string.search_preffix);
        return str.startsWith(string) ? str.substring(string.length()) : str;
    }

    /* renamed from: L */
    public int m3328L() {
        return this.f3264j;
    }

    /* renamed from: M */
    public void m3329M() {
        this.f3255a.m894l();
    }

    /* renamed from: N */
    public boolean m3330N() {
        return this.f3255a.isFocused();
    }

    /* renamed from: P */
    public boolean m3331P(String str) {
        int indexOf;
        int indexOf2;
        String host = Uri.parse(rd.m2851M().a0()).getHost();
        if (host != null && ((indexOf2 = str.indexOf(host)) == 7 || indexOf2 == 8)) {
            return true;
        }
        for (CharSequence charSequence : this.f3259e.getResources().getTextArray(R.array.settings_default_search_values)) {
            String host2 = Uri.parse(charSequence.toString()).getHost();
            if (host2 != null && ((indexOf = str.indexOf(host2)) == 7 || indexOf == 8)) {
                return true;
            }
        }
        return str.indexOf("3g.baidu.com") > 0 || str.indexOf("wap.baidu.com") > 0 || str.indexOf("www.baidu.com") > 0;
    }

    /* renamed from: Q */
    public final boolean m3332Q(String str) {
        return str != null && str.startsWith(this.f3259e.getString(R.string.search_preffix));
    }

    /* renamed from: S */
    public void m3333S() {
        if (this.f3255a.isFocused()) {
            SuggestionInputView suggestionInputView = this.f3255a;
            suggestionInputView.setSelection(0, suggestionInputView.getEditableText().length());
        } else {
            ge.m1328e().m1343p();
        }
        this.f3259e.r0().postDelayed(new RunnableC0650d(), 200L);
    }

    /* renamed from: T */
    public final void m3334T(String str) {
        m3329M();
        this.f3259e.v0().requestFocus();
        if (TextUtils.isEmpty(str)) {
            Toast.makeText(this.f3259e, R.string.toast_input_key_or_url, 0).show();
            return;
        }
        if (m3323O(str)) {
            String trim = m3327K(str).trim();
            this.f3256b = trim;
            this.f3259e.m655O(trim);
            return;
        }
        this.f3256b = null;
        if (!m3324R(str)) {
            str = "http://" + str;
        }
        if (f3254k.containsKey(str)) {
            str = f3254k.get(str);
        }
        this.f3259e.f1(str);
    }

    /* renamed from: U */
    public final void m3335U(ClipboardManager clipboardManager) {
        if (clipboardManager == null || !clipboardManager.hasPrimaryClip() || clipboardManager.getPrimaryClip().getItemCount() <= 0) {
            return;
        }
        this.f3255a.getAdapter().f3372e = clipboardManager.getPrimaryClip().getItemAt(0).getText();
    }

    /* renamed from: V */
    public final void m3336V() {
        String charSequence = this.f3255a.getHint().toString();
        String obj = this.f3255a.getEditableText().toString();
        String titleText = this.f3255a.getTitleText();
        if ((titleText != null && titleText.equals(charSequence)) || TextUtils.isEmpty(obj) || m3332Q(titleText)) {
            String str = null;
            if (m3332Q(titleText) || m3332Q(titleText)) {
                str = m3327K(titleText);
            } else if (obj.equals(charSequence)) {
                str = "";
            }
            this.f3255a.setText(str);
        }
    }

    /* renamed from: W */
    public void m3337W(Drawable drawable) {
        if (drawable != null) {
            this.f3261g = drawable;
        }
        m3338X(drawable);
    }

    /* renamed from: X */
    public void m3338X(Drawable drawable) {
        if (drawable != null) {
            this.f3262h.setImageDrawable(drawable);
        }
        b0();
    }

    /* renamed from: Y */
    public void m3339Y(String str) {
        if (this.f3255a.isFocused()) {
            return;
        }
        this.f3255a.m896n(str);
    }

    /* renamed from: Z */
    public void m3340Z(String str) {
        this.f3255a.setTitleText(str);
    }

    public final void a0() {
        ClipboardManager clipboardManager = (ClipboardManager) BrowserActivity.M0().getSystemService("clipboard");
        if (rd.m2851M().f2802C || clipboardManager == null) {
            return;
        }
        clipboardManager.addPrimaryClipChangedListener(new ClipboardManagerOnPrimaryClipChangedListenerC0651e(clipboardManager));
    }

    @Override // com.mmbox.xbrowser.searchbox.SuggestionInputView.InterfaceC0218d
    public void afterTextChanged(Editable editable) {
        c0();
    }

    public final void b0() {
        zh.m3761K().n0(this.f3259e.findViewById(R.id.search_box_container));
    }

    @Override // com.mmbox.xbrowser.searchbox.SuggestionInputView.InterfaceC0218d
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void c0() {
        SuggestionInputView suggestionInputView;
        int mo1503d;
        String finalText = this.f3255a.getFinalText();
        if (this.f3255a.isFocused()) {
            m3325I(TextUtils.isEmpty(finalText) ? 5 : m3323O(finalText) ? 3 : 0);
            TextUtils.isEmpty(finalText);
        } else {
            if (this.f3264j != 1) {
                m3325I(2);
            }
            String string = this.f3259e.getString(R.string.search_preffix);
            String titleText = this.f3255a.getTitleText();
            String string2 = this.f3259e.getString(R.string.search_box_hit);
            if (titleText != null) {
                if (titleText.equals(string2) || titleText.startsWith(string)) {
                    suggestionInputView = this.f3255a;
                    mo1503d = zh.m3761K().m3764A().mo1503d();
                } else {
                    suggestionInputView = this.f3255a;
                    mo1503d = zh.m3761K().m3764A().mo1502c();
                }
                suggestionInputView.setTextColor(mo1503d);
            }
        }
        BrowserActivity browserActivity = this.f3259e;
        browserActivity.J1(browserActivity.o0());
    }

    @Override // p000.nb
    /* renamed from: d */
    public View mo840d() {
        return this.f3255a;
    }

    @Override // com.mmbox.xbrowser.searchbox.SuggestionInputView.InterfaceC0218d
    /* renamed from: i */
    public void mo897i() {
        this.f3259e.r0().postDelayed(new RunnableC0649c(), 500L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.search_holder_ctrl_btn) {
            if (view.getId() == R.id.search_ctrl_btn) {
                int i = this.f3264j;
                if (i == 3 || i == 0 || zh.m3761K().m3781S()) {
                    m3334T(m3326J());
                    return;
                } else {
                    this.f3259e.k0().mo711U();
                    return;
                }
            }
            return;
        }
        int i2 = this.f3264j;
        if (i2 == 1) {
            Log.i("browser_status", "==== state:" + this.f3264j);
            this.f3259e.D1();
            Toast.makeText(this.f3259e, "stop loading ...", 0).show();
            return;
        }
        if (i2 == 2) {
            if (zh.m3761K().m3781S()) {
                oe.m2550g().m2563n();
                return;
            } else {
                this.f3259e.l1();
                return;
            }
        }
        if (i2 == 0 || i2 == 3) {
            this.f3255a.setText("");
            this.f3255a.setTitleText("");
        }
    }

    @Override // com.mmbox.xbrowser.searchbox.SuggestionInputView.InterfaceC0218d
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.mmbox.xbrowser.searchbox.SuggestionInputView.InterfaceC0218d
    /* renamed from: q */
    public void mo898q(boolean z) {
        b0();
        if (z) {
            this.f3260f = this.f3262h.getDrawable();
            m3336V();
            m3338X(this.f3261g);
        } else {
            m3338X(this.f3260f);
            this.f3262h.setVisibility(0);
            this.f3255a.getAdapter().f3372e = null;
            m3329M();
        }
        c0();
    }

    @Override // com.mmbox.xbrowser.searchbox.SuggestionInputView.InterfaceC0218d
    /* renamed from: v */
    public void mo899v(String str) {
        m3334T(str);
    }

    @Override // com.mmbox.xbrowser.searchbox.SuggestionInputView.InterfaceC0218d
    /* renamed from: z */
    public void mo900z() {
        c0();
    }
}
