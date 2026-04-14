package p000;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class mf extends ye {

    /* renamed from: a */
    public BrowserActivity f2245a;

    /* renamed from: b */
    public boolean f2246b;

    /* renamed from: c */
    public boolean f2247c;

    /* renamed from: d */
    public boolean f2248d;

    /* renamed from: e */
    public boolean f2249e;

    /* renamed from: f */
    public boolean f2250f;

    /* renamed from: g */
    public boolean f2251g;

    /* renamed from: h */
    public boolean f2252h;

    /* renamed from: i */
    public boolean f2253i;

    /* renamed from: j */
    public boolean f2254j;

    /* renamed from: mf$a */
    public class ViewOnClickListenerC0461a implements View.OnClickListener {
        public ViewOnClickListenerC0461a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            mf.this.m2257p();
            mf.this.dismiss();
        }
    }

    /* renamed from: mf$b */
    public class RunnableC0462b implements Runnable {
        public RunnableC0462b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i("cache", "execute clean cache ....");
            if (mf.this.f2246b) {
                uh.s0().m3223X();
            }
            if (mf.this.f2247c) {
                uh.s0().m3225Z();
            }
            if (mf.this.f2248d) {
                rd.m2851M().m2892o(true);
            }
            if (mf.this.f2249e) {
                rd.m2851M().m2889l();
            }
            if (mf.this.f2250f) {
                rd.m2851M().m2894q();
            }
            if (mf.this.f2251g) {
                rd.m2851M().m2890m();
            }
            rd.m2851M().x0("home_load_times", 0);
        }
    }

    /* renamed from: mf$c */
    public class C0463c implements CompoundButton.OnCheckedChangeListener {
        public C0463c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            mf.this.f2246b = z;
        }
    }

    /* renamed from: mf$d */
    public class C0464d implements CompoundButton.OnCheckedChangeListener {
        public C0464d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            mf.this.f2247c = z;
        }
    }

    /* renamed from: mf$e */
    public class C0465e implements CompoundButton.OnCheckedChangeListener {
        public C0465e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            mf.this.f2248d = z;
        }
    }

    /* renamed from: mf$f */
    public class C0466f implements CompoundButton.OnCheckedChangeListener {
        public C0466f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            mf.this.f2249e = z;
        }
    }

    /* renamed from: mf$g */
    public class C0467g implements CompoundButton.OnCheckedChangeListener {
        public C0467g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            mf.this.f2251g = z;
        }
    }

    /* renamed from: mf$h */
    public class C0468h implements CompoundButton.OnCheckedChangeListener {
        public C0468h() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            mf.this.f2250f = z;
        }
    }

    /* renamed from: mf$i */
    public class C0469i implements CompoundButton.OnCheckedChangeListener {
        public C0469i() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            mf.this.f2252h = z;
        }
    }

    /* renamed from: mf$j */
    public class C0470j implements CompoundButton.OnCheckedChangeListener {
        public C0470j() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            mf.this.f2253i = z;
        }
    }

    /* renamed from: mf$k */
    public class ViewOnClickListenerC0471k implements View.OnClickListener {
        public ViewOnClickListenerC0471k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            mf.this.m2258q();
            mf.this.dismiss();
        }
    }

    public mf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f2245a = null;
        this.f2246b = false;
        this.f2247c = false;
        this.f2248d = false;
        this.f2249e = false;
        this.f2250f = false;
        this.f2251g = false;
        this.f2252h = false;
        this.f2253i = false;
        this.f2254j = true;
        this.f2245a = browserActivity;
    }

    public mf(BrowserActivity browserActivity, boolean z) {
        super(browserActivity);
        this.f2245a = null;
        this.f2246b = false;
        this.f2247c = false;
        this.f2248d = false;
        this.f2249e = false;
        this.f2250f = false;
        this.f2251g = false;
        this.f2252h = false;
        this.f2253i = false;
        this.f2254j = true;
        this.f2245a = browserActivity;
        this.f2254j = z;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_clean_data);
        CheckBox checkBox = (CheckBox) findViewById(R.id.clean_his);
        boolean m2880U = rd.m2851M().m2880U("clean_history_checked", true);
        this.f2246b = m2880U;
        checkBox.setChecked(m2880U);
        checkBox.setOnCheckedChangeListener(new C0463c());
        CheckBox checkBox2 = (CheckBox) findViewById(R.id.clean_search_his);
        boolean m2880U2 = rd.m2851M().m2880U("clean_search_his_checked", true);
        this.f2247c = m2880U2;
        checkBox2.setChecked(m2880U2);
        checkBox2.setOnCheckedChangeListener(new C0464d());
        CheckBox checkBox3 = (CheckBox) findViewById(R.id.clean_web_cache);
        boolean m2880U3 = rd.m2851M().m2880U("clean_web_cache_checked", true);
        this.f2248d = m2880U3;
        checkBox3.setChecked(m2880U3);
        checkBox3.setOnCheckedChangeListener(new C0465e());
        CheckBox checkBox4 = (CheckBox) findViewById(R.id.clean_app_cache);
        boolean m2880U4 = rd.m2851M().m2880U("clean_web_app_cache_checked", true);
        this.f2249e = m2880U4;
        checkBox4.setChecked(m2880U4);
        checkBox4.setOnCheckedChangeListener(new C0466f());
        CheckBox checkBox5 = (CheckBox) findViewById(R.id.clean_form_data);
        boolean m2880U5 = rd.m2851M().m2880U("clean_form_data_checked", true);
        this.f2251g = m2880U5;
        checkBox5.setChecked(m2880U5);
        checkBox5.setOnCheckedChangeListener(new C0467g());
        CheckBox checkBox6 = (CheckBox) findViewById(R.id.clean_cookies);
        boolean m2880U6 = rd.m2851M().m2880U("clean_web_cookies_checked", true);
        this.f2250f = m2880U6;
        checkBox6.setChecked(m2880U6);
        checkBox6.setOnCheckedChangeListener(new C0468h());
        CheckBox checkBox7 = (CheckBox) findViewById(R.id.clean_local_storage);
        boolean m2880U7 = rd.m2851M().m2880U("clean_storage_checked", false);
        this.f2252h = m2880U7;
        checkBox7.setChecked(m2880U7);
        checkBox7.setOnCheckedChangeListener(new C0469i());
        CheckBox checkBox8 = (CheckBox) findViewById(R.id.clean_web_data);
        boolean m2880U8 = rd.m2851M().m2880U("clean_web_data_checked", false);
        this.f2253i = m2880U8;
        checkBox8.setChecked(m2880U8);
        checkBox8.setOnCheckedChangeListener(new C0470j());
        ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new ViewOnClickListenerC0471k());
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0461a());
    }

    /* renamed from: p */
    public void m2257p() {
    }

    /* renamed from: q */
    public void m2258q() {
        rd.m2851M().w0("clean_web_cache_checked", this.f2248d);
        rd.m2851M().w0("clean_web_app_cache_checked", this.f2249e);
        rd.m2851M().w0("clean_web_cookies_checked", this.f2250f);
        rd.m2851M().w0("clean_history_checked", this.f2246b);
        rd.m2851M().w0("clean_search_his_checked", this.f2247c);
        rd.m2851M().w0("clean_form_data_checked", this.f2251g);
        rd.m2851M().w0("clean_storage_checked", this.f2252h);
        rd.m2851M().w0("clean_web_data_checked", this.f2253i);
        if (this.f2254j) {
            this.f2245a.runOnUiThread(new RunnableC0462b());
            Toast.makeText(this.f2245a, R.string.toast_data_clean, 0).show();
        }
    }
}
