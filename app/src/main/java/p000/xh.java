package p000;

import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.mmbox.widget.IndicatorImageButton;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.PhoneTooBarContainer;
import com.mmbox.xbrowser.searchbox.SuggestionInputView;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public abstract class xh implements hi {

    /* renamed from: a */
    public BrowserActivity f3520a;

    /* renamed from: b */
    public int f3521b = -855310;

    /* renamed from: c */
    public int f3522c = -8947849;

    /* renamed from: d */
    public int f3523d = -1;

    /* renamed from: e */
    public int f3524e = -1;

    /* renamed from: f */
    public int f3525f = -7829368;

    /* renamed from: g */
    public int f3526g = -1;

    /* renamed from: h */
    public int f3527h = -14211289;

    /* renamed from: i */
    public int f3528i = -1;

    /* renamed from: j */
    public int f3529j = -14211289;

    /* renamed from: k */
    public int f3530k = -788553968;

    /* renamed from: l */
    public int f3531l = 1614001637;

    /* renamed from: m */
    public int f3532m = -5522986;

    /* renamed from: n */
    public int f3533n = -5522986;

    /* renamed from: o */
    public int f3534o = -4334611;

    /* renamed from: p */
    public int f3535p = -16777216;

    /* renamed from: q */
    public int f3536q = -8816263;

    /* renamed from: r */
    public int f3537r = -3355444;

    /* renamed from: s */
    public int f3538s = -2012607990;

    /* renamed from: t */
    public int f3539t = -1;

    /* renamed from: u */
    public int f3540u = -14211289;

    /* renamed from: v */
    public int f3541v = -11034895;

    /* renamed from: w */
    public int f3542w = -1;

    /* renamed from: x */
    public int f3543x = -1;

    /* renamed from: y */
    public int f3544y = -2130768885;

    /* renamed from: z */
    public int f3545z = -986896;

    /* renamed from: A */
    public int f3512A = -14211289;

    /* renamed from: B */
    public int f3513B = -4210753;

    /* renamed from: C */
    public int f3514C = -11034895;

    /* renamed from: D */
    public float f3515D = 0.5f;

    /* renamed from: E */
    public boolean f3516E = true;

    /* renamed from: F */
    public boolean f3517F = false;

    /* renamed from: G */
    public boolean f3518G = true;

    /* renamed from: H */
    public boolean f3519H = false;

    public xh(BrowserActivity browserActivity) {
        this.f3520a = null;
        this.f3520a = browserActivity;
        mo1507h();
        Color.parseColor("#6033B5E5");
    }

    /* renamed from: t */
    public static ColorMatrixColorFilter m3542t(int i) {
        return new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(i), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(i), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(i), 0.0f, 0.0f, 0.0f, Color.alpha(i) / 255.0f, 0.0f});
    }

    /* renamed from: u */
    public static int m3543u(int i, int i2) {
        Color.alpha(i);
        int red = Color.red(i);
        int green = Color.green(i);
        int green2 = Color.green(i);
        return Color.rgb(red > 200 ? red - i2 : red + i2, green > 200 ? green - i2 : green + i2, green2 > 200 ? green2 - i2 : green2 + i2);
    }

    /* renamed from: A */
    public Drawable mo1811A() {
        return m3546J(R.drawable.default_message_box_bg);
    }

    /* renamed from: B */
    public Drawable mo1356B() {
        return m3546J(R.drawable.default_muti_window_item_bg);
    }

    /* renamed from: C */
    public Drawable mo1812C() {
        return m3546J(R.drawable.default_pop_menu_bg);
    }

    /* renamed from: D */
    public Drawable mo485D() {
        return m3546J(R.drawable.light_search_box_bg);
    }

    /* renamed from: E */
    public Drawable mo1813E() {
        if (zh.m3761K().m3776N() && zh.m3761K().m3781S()) {
            return m3546J(R.color.transparent);
        }
        GradientDrawable gradientDrawable = (GradientDrawable) m3546J(rd.m2851M().f2823X == 0 ? R.drawable.light_search_box_input_bg : R.drawable.default_search_box_input_bg);
        gradientDrawable.setColor(zh.m3761K().m3784V(this.f3523d) ? -986896 : oc.m2538o(this.f3523d));
        return gradientDrawable;
    }

    /* renamed from: F */
    public Drawable m3544F(int i) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed, android.R.attr.state_pressed}, new ColorDrawable(m3543u(i, 30)));
        return stateListDrawable;
    }

    /* renamed from: G */
    public Drawable mo1814G() {
        return m3546J(R.drawable.default_suggest_popwinow_bg);
    }

    /* renamed from: H */
    public Drawable mo1357H() {
        return m3546J(R.drawable.default_tool_bar_bg);
    }

    /* renamed from: I */
    public int m3545I(int i) {
        return Build.VERSION.SDK_INT >= 23 ? this.f3520a.getColor(i) : this.f3520a.getResources().getColor(i);
    }

    /* renamed from: J */
    public Drawable m3546J(int i) {
        return Build.VERSION.SDK_INT >= 21 ? this.f3520a.getDrawable(i) : this.f3520a.getResources().getDrawable(i);
    }

    /* renamed from: K */
    public void m3547K(int i) {
        this.f3523d = i;
    }

    /* renamed from: L */
    public void m3548L(Drawable drawable, int i) {
        if (drawable != null) {
            drawable.clearColorFilter();
            drawable.setColorFilter(m3542t(i));
        }
    }

    /* renamed from: M */
    public void mo1815M(View view) {
        if (zh.m3761K().m3777O()) {
            Drawable m3771H = zh.m3761K().m3771H();
            if (m3771H != null) {
                view.setBackgroundColor(0);
                this.f3520a.getWindow().getDecorView().setBackgroundColor(0);
                this.f3520a.getWindow().getDecorView().setBackgroundDrawable(m3771H);
                view.setBackgroundColor(0);
                return;
            }
        } else {
            view.setBackgroundColor(0);
        }
        this.f3520a.getWindow().getDecorView().setBackgroundColor(this.f3543x);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0053, code lost:
    
        if (p000.zh.m3761K().m3777O() != false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006f A[RETURN] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3549N(View view) {
        SuggestionInputView suggestionInputView;
        Drawable drawable;
        int i = 0;
        if (!zh.m3761K().m3781S()) {
            this.f3520a.v0().m780Z();
            view.setAlpha(1.0f);
        } else {
            if (!this.f3520a.k0().m732z().m3330N()) {
                if (zh.m3761K().m3787Y()) {
                    this.f3520a.v0().m760F();
                    if (!zh.m3761K().m3777O()) {
                        i = this.f3543x;
                    }
                }
                suggestionInputView = (SuggestionInputView) view.findViewById(R.id.search_box);
                if (suggestionInputView != null) {
                    return;
                }
                ((ImageView) view.findViewById(R.id.fav_icon)).getDrawable().clearColorFilter();
                ((ImageView) view.findViewById(R.id.search_holder_ctrl_btn)).getDrawable().clearColorFilter();
                Drawable drawable2 = ((ImageView) view.findViewById(R.id.search_holder_ctrl_btn)).getDrawable();
                Drawable drawable3 = ((ImageView) view.findViewById(R.id.search_ctrl_btn)).getDrawable();
                Drawable drawable4 = ((ImageView) view.findViewById(R.id.fav_icon)).getDrawable();
                if (this.f3519H) {
                    if (i == -1) {
                        m3550O(view, mo485D());
                    } else {
                        view.setBackgroundColor(i);
                    }
                    view.findViewById(R.id.search_box_view_holder).setBackgroundColor(i);
                } else {
                    m3550O(view, mo485D());
                }
                Drawable mo1813E = mo1813E();
                if (mo1813E != null) {
                    m3550O(view.findViewById(R.id.search_box_view_holder), mo1813E);
                }
                suggestionInputView.setDropDownBackgroundDrawable(mo1814G());
                suggestionInputView.setHighlightColor(this.f3534o);
                if (zh.m3761K().p0(i)) {
                    suggestionInputView.setTextColor(this.f3527h);
                    suggestionInputView.setTitleTextColor(this.f3529j);
                    suggestionInputView.setHintTextColor(this.f3533n);
                    suggestionInputView.setSuggestTextColor(this.f3531l);
                    if (drawable2 != null) {
                        drawable2.setColorFilter(m3542t(this.f3512A));
                    }
                    if (drawable3 != null) {
                        drawable3.setColorFilter(m3542t(this.f3512A));
                    }
                    if (drawable4 != null && (drawable4 instanceof InsetDrawable)) {
                        drawable3.setColorFilter(m3542t(this.f3512A));
                    }
                } else {
                    suggestionInputView.setTextColor(this.f3526g);
                    suggestionInputView.setTitleTextColor(this.f3528i);
                    suggestionInputView.setHintTextColor(this.f3532m);
                    suggestionInputView.setSuggestTextColor(this.f3530k);
                    if (drawable2 != null) {
                        drawable2.setColorFilter(m3542t(this.f3545z));
                    }
                    if (drawable3 != null) {
                        drawable3.setColorFilter(m3542t(this.f3545z));
                    }
                    if (drawable4 != null && (drawable4 instanceof InsetDrawable)) {
                        drawable4.setColorFilter(m3542t(this.f3545z));
                    }
                }
                zh.m3761K().k0(i);
                ImageView imageView = (ImageView) this.f3520a.findViewById(R.id.fake_search_icon);
                if (imageView != null && (drawable = imageView.getDrawable()) != null) {
                    drawable.clearColorFilter();
                    drawable.setColorFilter(m3542t(this.f3512A));
                }
                if (zh.m3761K().m3776N() && zh.m3761K().m3781S()) {
                    View m3765B = zh.m3761K().m3765B(R.id.toolbar_container);
                    m3765B.setTag(Integer.valueOf(i));
                    mo1508k(m3765B);
                    return;
                }
                return;
            }
            view.setAlpha(1.0f);
            this.f3520a.v0().m780Z();
        }
        i = this.f3523d;
        suggestionInputView = (SuggestionInputView) view.findViewById(R.id.search_box);
        if (suggestionInputView != null) {
        }
    }

    /* renamed from: O */
    public final void m3550O(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    @Override // p000.hi
    /* renamed from: a */
    public String mo96a() {
        return mo97p();
    }

    @Override // p000.hi
    /* renamed from: b */
    public View mo486b() {
        BrowserActivity browserActivity;
        int i;
        if (this.f3518G) {
            browserActivity = this.f3520a;
            i = R.layout.home_view2;
        } else {
            browserActivity = this.f3520a;
            i = R.layout.home_view;
        }
        return View.inflate(browserActivity, i, null);
    }

    @Override // p000.hi
    /* renamed from: c */
    public int mo1502c() {
        return this.f3526g;
    }

    @Override // p000.hi
    /* renamed from: d */
    public int mo1503d() {
        return m3545I(R.color.default_search_box_input_hint_color);
    }

    @Override // p000.hi
    /* renamed from: e */
    public void mo1504e(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3520a.getWindow().setNavigationBarColor(i);
        }
    }

    @Override // p000.hi
    /* renamed from: f */
    public int mo1505f() {
        return this.f3524e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        if (p000.zh.m3761K().m3784V(r1.f3539t) != false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (p000.zh.m3761K().m3784V(r1.f3523d) != false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        r3 = r1.f3529j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r3 = r1.f3528i;
     */
    @Override // p000.hi
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Drawable mo1506g(int i, int i2) {
        int i3;
        Drawable m3546J = m3546J(i);
        if (m3546J != null) {
            if (i2 != 0) {
                if (i2 == 1) {
                }
            }
            m3548L(m3546J, i3);
        }
        return m3546J;
    }

    @Override // p000.hi
    /* renamed from: h */
    public int mo1507h() {
        if (!zh.m3761K().m3781S()) {
            return this.f3523d;
        }
        if (zh.m3761K().m3777O()) {
            return 0;
        }
        return this.f3543x;
    }

    @Override // p000.hi
    /* renamed from: i */
    public View mo1359i() {
        BrowserActivity browserActivity;
        int i;
        if (this.f3518G) {
            browserActivity = this.f3520a;
            i = R.layout.home_view_item2;
        } else {
            browserActivity = this.f3520a;
            i = R.layout.home_view_item;
        }
        ViewGroup viewGroup = (ViewGroup) View.inflate(browserActivity, i, null);
        TextView textView = (TextView) viewGroup.findViewById(R.id.item_text);
        if (textView != null) {
            int i2 = this.f3522c;
            if (zh.m3761K().m3777O()) {
                i2 = zh.m3761K().m3783U() ? -15066598 : -1;
            }
            textView.setTextColor(i2);
        }
        return viewGroup;
    }

    @Override // p000.hi
    /* renamed from: j */
    public String mo326j() {
        return mo97p() + "_home_bg.png";
    }

    @Override // p000.hi
    /* renamed from: k */
    public void mo1508k(View view) {
        Drawable drawable;
        int i;
        int i2;
        ImageView imageView;
        Drawable mo1812C;
        int i3;
        TextView textView;
        int i4;
        Drawable drawable2;
        int i5;
        Drawable drawable3;
        int i6;
        Drawable drawable4;
        int i7;
        Drawable drawable5;
        int i8;
        Drawable drawable6;
        int i9;
        Paint paint;
        int i10;
        Drawable drawable7;
        int i11;
        Drawable drawable8;
        int i12;
        int i13;
        Drawable drawable9;
        int i14;
        int id = view.getId();
        if (id == R.id.main_root) {
            mo1815M(view);
            return;
        }
        boolean z = false;
        if (id == R.id.home_view_container) {
            View findViewById = view.findViewById(R.id.fake_search_bar);
            ImageView imageView2 = (ImageView) view.findViewById(R.id.slogan);
            GridView gridView = (GridView) view.findViewById(R.id.gridview);
            View findViewById2 = view.findViewById(R.id.home_header_container);
            if (findViewById2 != null) {
                if (zh.m3761K().m3777O()) {
                    findViewById2.setBackgroundColor(0);
                } else {
                    m3550O(findViewById2, mo487x());
                }
            }
            int childCount = gridView.getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = gridView.getChildAt(i15);
                ((TextView) childAt.findViewById(R.id.item_text)).setTextColor(this.f3522c);
                Drawable drawable10 = ((ImageView) childAt.findViewById(R.id.item_icon)).getDrawable();
                if (drawable10 != null) {
                    drawable10.clearColorFilter();
                }
            }
            if (zh.m3761K().m3777O()) {
                if (findViewById != null) {
                    m3550O(findViewById, m3551w());
                    if (zh.m3761K().m3776N()) {
                        findViewById.setAlpha(this.f3515D);
                    } else {
                        findViewById.setAlpha(1.0f);
                    }
                }
                view.setBackgroundColor(0);
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                }
            } else {
                if (findViewById != null) {
                    m3550O(findViewById, m3551w());
                    findViewById.setAlpha(1.0f);
                }
                view.setBackgroundColor(this.f3521b);
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            }
            gridView.setAlpha(zh.m3761K().m3770G() / 255.0f);
            return;
        }
        if (id == R.id.home_view_item) {
            Drawable drawable11 = ((ImageView) view.findViewById(R.id.item_icon)).getDrawable();
            if (drawable11 != null) {
                drawable11.clearColorFilter();
                return;
            }
            return;
        }
        if (id == R.id.back_indicator || id == R.id.forward_indicator) {
            drawable = ((ImageView) view).getDrawable();
            i2 = this.f3544y;
        } else {
            if (id == R.id.search_box_container) {
                if (this.f3520a.v0() != null) {
                    m3549N(view);
                    return;
                }
                return;
            }
            if (id != R.id.sug_hot_words_container) {
                if (id == R.id.sug_search_his_container) {
                    TextView textView2 = (TextView) view.findViewById(R.id.title_search_his);
                    if (textView2 != null) {
                        textView2.setTextColor(this.f3537r);
                    }
                    ImageView imageView3 = (ImageView) view.findViewById(R.id.btn_clean_search_his);
                    if (imageView3 != null) {
                        drawable9 = imageView3.getDrawable();
                        i14 = this.f3537r;
                        m3548L(drawable9, i14);
                    }
                    mo1812C = mo1357H();
                } else {
                    if (id == R.id.suggest_item_current_url_view) {
                        TextView textView3 = (TextView) view.findViewById(R.id.sug_item_title);
                        if (textView3 != null) {
                            textView3.setTextColor(this.f3535p);
                        }
                        TextView textView4 = (TextView) view.findViewById(R.id.sug_item_data);
                        if (textView4 != null) {
                            textView4.setTextColor(this.f3536q);
                        }
                        ImageView imageView4 = (ImageView) view.findViewById(R.id.copy_url);
                        ImageView imageView5 = (ImageView) view.findViewById(R.id.site_setting);
                        if (imageView4 != null) {
                            m3548L(imageView4.getDrawable(), this.f3512A);
                        }
                        if (imageView5 != null) {
                            drawable9 = imageView5.getDrawable();
                            i14 = this.f3512A;
                            m3548L(drawable9, i14);
                        }
                    } else {
                        if (id != R.id.suggest_item_view) {
                            if (id == R.id.hot_word_item_view) {
                                textView = (TextView) view;
                                m3550O(textView, mo1817y());
                                i13 = this.f3538s;
                            } else {
                                if (id == R.id.message_box_view) {
                                    View findViewById3 = view.findViewById(R.id.message_bar);
                                    if (findViewById3 != null) {
                                        m3550O(findViewById3, mo1357H());
                                    }
                                    textView = (TextView) view.findViewById(R.id.message);
                                    if (textView == null) {
                                        return;
                                    }
                                } else if (id == R.id.mark_ad_toolbar) {
                                    m3550O(view, mo1357H());
                                    Button button = (Button) view.findViewById(R.id.toolbar_btn_mark);
                                    if (button != null) {
                                        button.setTextColor(this.f3540u);
                                    }
                                    Button button2 = (Button) view.findViewById(R.id.toolbar_btn_cancel);
                                    if (button2 != null) {
                                        button2.setTextColor(this.f3540u);
                                    }
                                    Button button3 = (Button) view.findViewById(R.id.btn_adj_area);
                                    if (button3 != null) {
                                        button3.setTextColor(this.f3540u);
                                    }
                                    view = view.findViewById(R.id.mark_ad_button_div);
                                    if (view == null) {
                                        return;
                                    } else {
                                        mo1812C = mo1817y();
                                    }
                                } else {
                                    if (id == R.id.adjust_order_toolbar) {
                                        m3550O(view, mo1357H());
                                        Button button4 = (Button) view.findViewById(R.id.toolbar_btn_ok);
                                        if (button4 != null) {
                                            button4.setTextColor(this.f3540u);
                                            return;
                                        }
                                        return;
                                    }
                                    if (id == R.id.toolbar_container) {
                                        int i16 = this.f3523d;
                                        if (view.getTag() instanceof Integer) {
                                            i16 = ((Integer) view.getTag()).intValue();
                                            view.setTag(null);
                                        }
                                        if (zh.m3761K().m3776N() && zh.m3761K().m3781S()) {
                                            view.setBackgroundColor(0);
                                            z = true;
                                        } else {
                                            if (zh.m3761K().m3766C().equals("4")) {
                                                mo1504e(this.f3523d);
                                                i16 = this.f3523d;
                                                if (i16 != -1) {
                                                    view.setBackgroundColor(i16);
                                                }
                                            }
                                            m3550O(view, mo1357H());
                                        }
                                        ImageButton imageButton = (ImageButton) view.findViewById(R.id.toolbar_btn_back);
                                        ImageButton imageButton2 = (ImageButton) view.findViewById(R.id.toolbar_btn_forward);
                                        ImageButton imageButton3 = (ImageButton) view.findViewById(R.id.toolbar_btn_home);
                                        IndicatorImageButton indicatorImageButton = (IndicatorImageButton) view.findViewById(R.id.toolbar_btn_muti_window);
                                        ImageButton imageButton4 = (ImageButton) view.findViewById(R.id.toolbar_btn_menu);
                                        PhoneTooBarContainer phoneTooBarContainer = (PhoneTooBarContainer) view;
                                        if (rd.m2851M().f2821V == 0) {
                                            phoneTooBarContainer.removeView(imageButton3);
                                            phoneTooBarContainer.removeView(imageButton4);
                                            phoneTooBarContainer.addView(imageButton3, 2);
                                            phoneTooBarContainer.addView(imageButton4);
                                        } else if (rd.m2851M().f2821V == 1) {
                                            phoneTooBarContainer.removeView(imageButton3);
                                            phoneTooBarContainer.removeView(imageButton4);
                                            phoneTooBarContainer.addView(imageButton4, 2);
                                            phoneTooBarContainer.addView(imageButton3);
                                        }
                                        if (!zh.m3761K().p0(i16) || z) {
                                            zh m3761K = zh.m3761K();
                                            if (!z) {
                                                if (!m3761K.m3766C().equals("4")) {
                                                    if (imageButton.isEnabled()) {
                                                        drawable2 = imageButton.getDrawable();
                                                        i5 = this.f3512A;
                                                    } else {
                                                        drawable2 = imageButton.getDrawable();
                                                        i5 = this.f3513B;
                                                    }
                                                    m3548L(drawable2, i5);
                                                    if (imageButton2.isEnabled()) {
                                                        drawable3 = imageButton2.getDrawable();
                                                        i6 = this.f3512A;
                                                    } else {
                                                        drawable3 = imageButton2.getDrawable();
                                                        i6 = this.f3513B;
                                                    }
                                                } else if (zh.m3761K().m3784V(mo1507h())) {
                                                    if (imageButton.isEnabled()) {
                                                        drawable6 = imageButton.getDrawable();
                                                        i9 = this.f3512A;
                                                    } else {
                                                        drawable6 = imageButton.getDrawable();
                                                        i9 = this.f3513B;
                                                    }
                                                    m3548L(drawable6, i9);
                                                    if (imageButton2.isEnabled()) {
                                                        drawable3 = imageButton2.getDrawable();
                                                        i6 = this.f3512A;
                                                    } else {
                                                        drawable3 = imageButton2.getDrawable();
                                                        i6 = this.f3513B;
                                                    }
                                                } else {
                                                    if (imageButton.isEnabled()) {
                                                        drawable4 = imageButton.getDrawable();
                                                        i7 = this.f3545z;
                                                    } else {
                                                        drawable4 = imageButton.getDrawable();
                                                        i7 = this.f3513B;
                                                    }
                                                    m3548L(drawable4, i7);
                                                    if (imageButton2.isEnabled()) {
                                                        drawable5 = imageButton2.getDrawable();
                                                        i8 = this.f3545z;
                                                    } else {
                                                        drawable5 = imageButton2.getDrawable();
                                                        i8 = this.f3513B;
                                                    }
                                                }
                                                m3548L(drawable3, i6);
                                                m3548L(imageButton3.getDrawable(), this.f3512A);
                                                m3548L(indicatorImageButton.getDrawable(), this.f3512A);
                                                indicatorImageButton.getPaint().setColor(this.f3512A);
                                                drawable = imageButton4.getDrawable();
                                            } else if (m3761K.m3783U()) {
                                                m3548L(imageButton.getDrawable(), this.f3512A);
                                                drawable7 = imageButton2.getDrawable();
                                                i11 = this.f3512A;
                                            } else {
                                                m3548L(imageButton.getDrawable(), this.f3545z);
                                                drawable5 = imageButton2.getDrawable();
                                                i8 = this.f3545z;
                                            }
                                            m3548L(drawable5, i8);
                                            m3548L(imageButton3.getDrawable(), this.f3545z);
                                            m3548L(imageButton4.getDrawable(), this.f3545z);
                                            m3548L(indicatorImageButton.getDrawable(), this.f3545z);
                                            paint = indicatorImageButton.getPaint();
                                            i10 = this.f3545z;
                                            paint.setColor(i10);
                                            return;
                                        }
                                        if (imageButton.isEnabled()) {
                                            drawable8 = imageButton.getDrawable();
                                            i12 = this.f3512A;
                                        } else {
                                            drawable8 = imageButton.getDrawable();
                                            i12 = this.f3513B;
                                        }
                                        m3548L(drawable8, i12);
                                        if (imageButton2.isEnabled()) {
                                            drawable7 = imageButton2.getDrawable();
                                            i11 = this.f3512A;
                                        } else {
                                            drawable7 = imageButton2.getDrawable();
                                            i11 = this.f3513B;
                                        }
                                        m3548L(drawable7, i11);
                                        m3548L(imageButton3.getDrawable(), this.f3512A);
                                        m3548L(imageButton4.getDrawable(), this.f3512A);
                                        m3548L(indicatorImageButton.getDrawable(), this.f3512A);
                                        paint = indicatorImageButton.getPaint();
                                        i10 = this.f3512A;
                                        paint.setColor(i10);
                                        return;
                                    }
                                    if (id == R.id.main_menu_container) {
                                        view.setBackgroundColor(this.f3539t);
                                        TextView textView5 = (TextView) view.findViewById(R.id.user_center_title);
                                        if (textView5 != null) {
                                            textView5.setTextColor(this.f3540u);
                                        }
                                        View findViewById4 = view.findViewById(R.id.menu_bottom_bar);
                                        ImageView imageView6 = (ImageView) view.findViewById(R.id.menu_bottom_setting);
                                        ImageView imageView7 = (ImageView) view.findViewById(R.id.menu_bottom_close_menu);
                                        imageView = (ImageView) view.findViewById(R.id.menu_bottom_exit);
                                        if (findViewById4 == null) {
                                            return;
                                        }
                                        m3550O(findViewById4, mo1361z());
                                        m3548L(imageView6.getDrawable(), this.f3540u);
                                        m3548L(imageView7.getDrawable(), this.f3540u);
                                    } else {
                                        if (id == R.id.main_menu_item) {
                                            m3550O(view, m3544F(this.f3539t));
                                            TextView textView6 = (TextView) view.findViewById(R.id.menu_item_title);
                                            Drawable drawable12 = ((ImageView) view.findViewById(R.id.menu_item_icon)).getDrawable();
                                            ob obVar = (ob) view.getTag();
                                            if (obVar == null || !obVar.mo2499m()) {
                                                textView6.setTextColor(this.f3540u);
                                                if (obVar == null || obVar.mo2498l()) {
                                                    return;
                                                } else {
                                                    i4 = this.f3540u;
                                                }
                                            } else {
                                                textView6.setTextColor(this.f3541v);
                                                i4 = this.f3541v;
                                            }
                                            m3548L(drawable12, i4);
                                            return;
                                        }
                                        if (id == R.id.ply_setting_container) {
                                            m3550O(view, mo1357H());
                                            i3 = R.id.ply_setting_title;
                                        } else if (id == R.id.player_setting_item) {
                                            m3550O(view, m3544F(this.f3539t));
                                            ((TextView) view.findViewById(R.id.menu_item_title)).setTextColor(this.f3540u);
                                            i3 = R.id.check_flag;
                                        } else if (id == R.id.context_menu_container) {
                                            mo1812C = mo1816v();
                                        } else if (id == R.id.context_menu_item) {
                                            ob obVar2 = (ob) view.getTag();
                                            m3550O(view, m3544F(this.f3539t));
                                            ((TextView) view.findViewById(R.id.menu_item_title)).setTextColor(this.f3540u);
                                            imageView = (ImageView) view.findViewById(R.id.menu_item_icon);
                                            if (obVar2 == null || obVar2.mo2498l()) {
                                                return;
                                            }
                                        } else if (id == R.id.pop_menu_container) {
                                            mo1812C = mo1812C();
                                        } else if (id == R.id.pop_menu_item) {
                                            ob obVar3 = (ob) view.getTag();
                                            m3550O(view, m3544F(this.f3539t));
                                            TextView textView7 = (TextView) view.findViewById(R.id.menu_item_title);
                                            textView7.setTextColor(this.f3540u);
                                            drawable = ((ImageView) view.findViewById(R.id.menu_item_icon)).getDrawable();
                                            if (obVar3 == null || !obVar3.mo2499m()) {
                                                textView7.setTextColor(this.f3540u);
                                                if (obVar3 == null || obVar3.mo2498l()) {
                                                    return;
                                                }
                                                i2 = this.f3540u;
                                            } else {
                                                textView7.setTextColor(this.f3541v);
                                                i2 = this.f3541v;
                                            }
                                        } else {
                                            if (id == R.id.muti_window_container) {
                                                view.setBackgroundColor(this.f3539t);
                                                ImageButton imageButton5 = (ImageButton) view.findViewById(R.id.btn_clean_all_tab);
                                                if (imageButton5 != null) {
                                                    m3548L(imageButton5.getDrawable(), this.f3540u);
                                                }
                                                ImageButton imageButton6 = (ImageButton) view.findViewById(R.id.btn_crete_incognito_tab);
                                                if (imageButton5 != null) {
                                                    m3548L(imageButton6.getDrawable(), this.f3540u);
                                                }
                                                if (zh.m3761K().m3777O() && zh.m3761K().m3781S()) {
                                                    view.setAlpha(0.85f);
                                                    return;
                                                } else {
                                                    view.setAlpha(1.0f);
                                                    return;
                                                }
                                            }
                                            if (id == R.id.muti_window_item_container) {
                                                TextView textView8 = (TextView) view.findViewById(R.id.menu_item_title);
                                                if (textView8 != null) {
                                                    textView8.setTextColor(this.f3540u);
                                                }
                                                m3550O(view.findViewById(R.id.muti_window_item), mo1356B());
                                                imageView = (ImageView) view.findViewById(R.id.muti_win_item_close);
                                                if (imageView == null) {
                                                    return;
                                                }
                                            } else {
                                                if (id == 4663) {
                                                    ((WebView) view).setBackgroundColor(this.f3542w);
                                                    return;
                                                }
                                                if (id != 4672) {
                                                    if (id == 4664) {
                                                        if (zh.m3761K().m3777O() && zh.m3761K().m3781S()) {
                                                            view.setVisibility(4);
                                                        } else {
                                                            view.setVisibility(0);
                                                        }
                                                        i = this.f3523d;
                                                    } else if (id == R.id.message_box_view) {
                                                        View findViewById5 = view.findViewById(R.id.message_bar);
                                                        findViewById5.setBackgroundResource(R.drawable.default_message_box_bg);
                                                        m3550O(findViewById5, mo1811A());
                                                    } else if (id == R.id.find_in_page_box) {
                                                        i = this.f3539t;
                                                    } else {
                                                        if (id != R.id.float_control_box) {
                                                            return;
                                                        }
                                                        m3550O(view, mo1357H());
                                                        m3548L(((ImageButton) view.findViewById(R.id.btn_play)).getDrawable(), this.f3512A);
                                                        m3548L(((ImageButton) view.findViewById(R.id.btn_down)).getDrawable(), this.f3512A);
                                                        m3548L(((ImageButton) view.findViewById(R.id.btn_cast)).getDrawable(), this.f3512A);
                                                        drawable = ((ImageButton) view.findViewById(R.id.btn_copy_link)).getDrawable();
                                                    }
                                                    view.setBackgroundColor(i);
                                                    return;
                                                }
                                                drawable = ((ImageView) view.findViewById(R.id.msg_icon)).getDrawable();
                                                i2 = this.f3514C;
                                            }
                                        }
                                        textView = (TextView) view.findViewById(i3);
                                    }
                                    drawable = imageView.getDrawable();
                                    i2 = this.f3540u;
                                    i2 = this.f3512A;
                                }
                                i13 = this.f3540u;
                            }
                            textView.setTextColor(i13);
                            return;
                        }
                        TextView textView9 = (TextView) view.findViewById(R.id.sug_item_title);
                        if (textView9 != null) {
                            textView9.setTextColor(this.f3535p);
                        }
                        TextView textView10 = (TextView) view.findViewById(R.id.sug_item_data);
                        if (textView10 != null) {
                            textView10.setTextColor(this.f3536q);
                        }
                    }
                    mo1812C = mo1357H();
                }
                m3550O(view, mo1812C);
                return;
            }
            TextView textView11 = (TextView) view.findViewById(R.id.title_hot_words);
            if (textView11 != null) {
                textView11.setTextColor(this.f3537r);
            }
            ImageView imageView8 = (ImageView) view.findViewById(R.id.btn_next_hot_words);
            if (imageView8 == null) {
                return;
            }
            drawable = imageView8.getDrawable();
            i2 = this.f3537r;
        }
        m3548L(drawable, i2);
    }

    @Override // p000.hi
    /* renamed from: l */
    public int mo327l() {
        return zh.m3761K().f3843m;
    }

    @Override // p000.hi
    /* renamed from: m */
    public void mo328m(int i) {
        mo1508k(this.f3520a.findViewById(R.id.search_box_container));
    }

    @Override // p000.hi
    /* renamed from: n */
    public boolean mo1509n() {
        return this.f3517F;
    }

    @Override // p000.hi
    /* renamed from: o */
    public String mo1181o() {
        return rd.m2851M().f2820U ? "2" : "4";
    }

    @Override // p000.hi
    /* renamed from: q */
    public String mo98q() {
        return "";
    }

    @Override // p000.hi
    /* renamed from: r */
    public boolean mo1360r() {
        return this.f3516E || this.f3518G;
    }

    @Override // p000.hi
    /* renamed from: s */
    public void mo1510s(Drawable drawable) {
        m3548L(drawable, zh.m3761K().m3784V(this.f3523d) ? this.f3512A : this.f3545z);
    }

    /* renamed from: v */
    public Drawable mo1816v() {
        return m3546J(R.drawable.default_context_menu_bg);
    }

    /* renamed from: w */
    public Drawable m3551w() {
        GradientDrawable gradientDrawable = (GradientDrawable) m3546J(rd.m2851M().f2823X == 0 ? R.drawable.fake_circle_search_bar_bg : R.drawable.fake_square_search_bar_bg);
        gradientDrawable.setColor(this.f3525f);
        return gradientDrawable;
    }

    /* renamed from: x */
    public Drawable mo487x() {
        return m3546J(R.drawable.home_header_bg_blue);
    }

    /* renamed from: y */
    public Drawable mo1817y() {
        return m3546J(R.drawable.default_sugguest_hotwrod_bg);
    }

    /* renamed from: z */
    public Drawable mo1361z() {
        return m3546J(R.drawable.default_tool_bar_bg);
    }
}
