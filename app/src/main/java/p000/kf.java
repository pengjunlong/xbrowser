package p000;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class kf extends ye implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public BrowserActivity f2012a;

    /* renamed from: b */
    public String f2013b;

    /* renamed from: c */
    public ArrayList<C0427b> f2014c;

    /* renamed from: kf$a */
    public class C0426a implements RadioGroup.OnCheckedChangeListener {
        public C0426a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            CharSequence charSequence = kf.this.f2014c.get(i).f2017b;
            kf.this.m1923d(charSequence.toString());
            rd.m2851M().A0("user_search_url", charSequence.toString());
            rd.m2851M().x0 = null;
            zi.m3821k().m3825m("syncable_setting").m2133p();
            kf.this.dismiss();
        }
    }

    /* renamed from: kf$b */
    public class C0427b {

        /* renamed from: a */
        public CharSequence f2016a;

        /* renamed from: b */
        public CharSequence f2017b;

        public C0427b(kf kfVar) {
        }
    }

    public kf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f2012a = null;
        this.f2013b = null;
        this.f2014c = new ArrayList<>();
        this.f2012a = browserActivity;
        setOnDismissListener(this);
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_choose_default_search);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.radioGroup);
        int dimension = (int) this.f2012a.getResources().getDimension(R.dimen.std_margin);
        Resources resources = getContext().getResources();
        CharSequence[] textArray = resources.getTextArray(R.array.settings_default_search_choices);
        CharSequence[] textArray2 = resources.getTextArray(R.array.settings_default_search_values);
        for (int i = 0; i < textArray.length; i++) {
            C0427b c0427b = new C0427b(this);
            c0427b.f2016a = textArray[i];
            c0427b.f2017b = textArray2[i];
            this.f2014c.add(c0427b);
        }
        try {
            JSONArray jSONArray = new JSONArray(rd.m2851M().m2879T("custom_search_urls", "[]"));
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                C0427b c0427b2 = new C0427b(this);
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                String m3093i = tc.m3093i(jSONObject, "title", "");
                String m3093i2 = tc.m3093i(jSONObject, "url", "");
                c0427b2.f2016a = m3093i;
                c0427b2.f2017b = m3093i2;
                this.f2014c.add(c0427b2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (Build.VERSION.SDK_INT >= 19 && (nc.m2298A().m2310M() || nc.m2298A().m2324i().equals("CN"))) {
            C0427b c0427b3 = new C0427b(this);
            c0427b3.f2016a = this.f2012a.getString(R.string.search_name_google);
            c0427b3.f2017b = "https://www.google.com.hk/search?q=%keywords%";
            this.f2014c.add(c0427b3);
            C0427b c0427b4 = new C0427b(this);
            c0427b4.f2016a = this.f2012a.getString(R.string.search_name_duckduckgo);
            c0427b4.f2017b = "https://duckduckgo.com/?q=%keywords%";
            this.f2014c.add(c0427b4);
        }
        String m2879T = rd.m2851M().m2879T("custom_search_url", "");
        this.f2013b = m2879T;
        if (!TextUtils.isEmpty(m2879T) && !m1922c(this.f2013b)) {
            C0427b c0427b5 = new C0427b(this);
            c0427b5.f2016a = this.f2012a.getString(R.string.search_name_custom);
            c0427b5.f2017b = this.f2013b;
            this.f2014c.add(c0427b5);
        }
        int m1924e = m1924e(rd.m2851M().a0());
        for (int i3 = 0; i3 < this.f2014c.size(); i3++) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            RadioButton radioButton = new RadioButton(getContext());
            radioButton.setTextColor(-16777216);
            radioButton.setText(this.f2014c.get(i3).f2016a);
            radioButton.setId(i3);
            layoutParams.topMargin = dimension;
            layoutParams.bottomMargin = dimension;
            radioButton.setLayoutParams(layoutParams);
            radioGroup.addView(radioButton);
        }
        radioGroup.check(m1924e);
        radioGroup.setOnCheckedChangeListener(new C0426a());
    }

    /* renamed from: c */
    public final boolean m1922c(String str) {
        for (int i = 0; i < this.f2014c.size(); i++) {
            if (this.f2014c.get(i).f2017b.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m1923d(String str) {
        return (str.indexOf("google") >= 0 || str.indexOf("duckduckgo") >= 0) && nc.m2298A().m2310M();
    }

    /* renamed from: e */
    public final int m1924e(String str) {
        int i = 0;
        while (i < this.f2014c.size()) {
            CharSequence charSequence = this.f2014c.get(i).f2017b;
            if (str.equals(charSequence) || rd.m2851M().s0(str)) {
                return i;
            }
            if (str.indexOf("sogou.com") > 0 && ((str.indexOf("bid=") > 0 || str.indexOf("pid=") > 0) && charSequence.toString().indexOf("sogou.com") > 0)) {
                return i;
            }
            i++;
        }
        return str.indexOf("search.yahoo.com") >= 0 ? 1 : -1;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
    }
}
