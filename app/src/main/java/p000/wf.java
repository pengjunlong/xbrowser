package p000;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Filter;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.provider.BrowserProvider;
import com.xbrowser.play.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class wf extends ye implements View.OnClickListener {

    /* renamed from: a */
    public BrowserActivity f3351a;

    /* renamed from: b */
    public String f3352b;

    /* renamed from: c */
    public String f3353c;

    /* renamed from: d */
    public String f3354d;

    /* renamed from: e */
    public boolean f3355e;

    /* renamed from: f */
    public String f3356f;

    /* renamed from: g */
    public int f3357g;

    /* renamed from: h */
    public AutoCompleteTextView f3358h;

    /* renamed from: i */
    public ArrayList<String> f3359i;

    /* renamed from: wf$a */
    public class ViewOnFocusChangeListenerC0668a implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC0668a() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (z) {
                wf.this.f3358h.showDropDown();
            }
        }
    }

    /* renamed from: wf$b */
    public class C0669b extends ArrayAdapter<String> {

        /* renamed from: wf$b$a */
        public class a extends Filter {
            public a() {
            }

            @Override // android.widget.Filter
            public Filter.FilterResults performFiltering(CharSequence charSequence) {
                String lowerCase = String.valueOf(charSequence).toLowerCase();
                Filter.FilterResults filterResults = new Filter.FilterResults();
                ArrayList m3412i = wf.this.m3412i(lowerCase);
                if (!wf.this.f3358h.hasFocus()) {
                    m3412i = wf.this.m3412i("");
                }
                filterResults.count = m3412i.size();
                filterResults.values = m3412i;
                return filterResults;
            }

            @Override // android.widget.Filter
            public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
                if (filterResults == null || filterResults.count <= 0) {
                    C0669b.this.notifyDataSetInvalidated();
                    return;
                }
                C0669b.this.clear();
                C0669b.this.addAll((List) filterResults.values);
                C0669b.this.notifyDataSetChanged();
            }
        }

        public C0669b(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Filterable
        public Filter getFilter() {
            return new a();
        }
    }

    /* renamed from: wf$c */
    public class ViewOnClickListenerC0670c implements View.OnClickListener {
        public ViewOnClickListenerC0670c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            wf.this.f3358h.showDropDown();
        }
    }

    /* renamed from: wf$d */
    public class ViewOnClickListenerC0671d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f3364a;

        /* renamed from: b */
        public final /* synthetic */ EditText f3365b;

        public ViewOnClickListenerC0671d(EditText editText, EditText editText2) {
            this.f3364a = editText;
            this.f3365b = editText2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            String mo810b;
            Toast toast;
            String obj = wf.this.f3358h.getText().toString();
            if (!obj.startsWith("/")) {
                obj = "/" + obj;
            }
            if (!wf.this.m3411h(obj)) {
                wf.this.m3410g(obj);
            }
            if (wf.this.f3357g != 0) {
                if (wf.this.f3357g == 1) {
                    String trim = this.f3364a.getText().toString().trim();
                    if (obj.equals("/")) {
                        str = obj + trim;
                    } else {
                        str = obj + "/" + trim;
                    }
                    if (!TextUtils.isEmpty(trim)) {
                        wf wfVar = wf.this;
                        if (wfVar.f3355e) {
                            wfVar.f3351a.L1(wfVar.f3353c, str, trim, obj);
                        } else {
                            wfVar.f3351a.m671q(trim, str, obj, true);
                        }
                    }
                    toast = Toast.makeText(wf.this.f3351a, "title not allow empty", 0);
                }
                wf.this.dismiss();
                rd.m2851M().A0("last_bm_dir", obj);
                mo810b = wf.this.f3351a.l0().m2075p().mo810b();
                if (TextUtils.isEmpty(mo810b)) {
                    return;
                } else {
                    return;
                }
            }
            String trim2 = this.f3364a.getText().toString().trim();
            String trim3 = this.f3365b.getText().toString().trim();
            if (!TextUtils.isEmpty(trim2)) {
                if (!TextUtils.isEmpty(trim3)) {
                    if (!TextUtils.isEmpty(trim3) && trim3.indexOf("baidu.com") > 0 && trim3.indexOf(rd.m2851M().f2825Z) > 0 && !TextUtils.isEmpty(wf.this.f3354d)) {
                        trim3 = trim3.replaceAll("from=[a-z0-9_]{1,20}", "from=" + wf.this.f3354d);
                    }
                    wf wfVar2 = wf.this;
                    if (wfVar2.f3355e) {
                        wfVar2.f3351a.L1(wfVar2.f3353c, trim3, trim2, obj);
                    } else {
                        wfVar2.f3351a.m671q(trim2, trim3, obj, false);
                    }
                    wf.this.dismiss();
                    rd.m2851M().A0("last_bm_dir", obj);
                    mo810b = wf.this.f3351a.l0().m2075p().mo810b();
                    if (TextUtils.isEmpty(mo810b) || mo810b.indexOf("x:bm") < 0) {
                        return;
                    }
                    wf.this.f3351a.l1();
                    return;
                }
                toast = Toast.makeText(wf.this.f3351a, "url not allow empty", 0);
            }
            toast = Toast.makeText(wf.this.f3351a, "title not allow empty", 0);
            toast.show();
        }
    }

    /* renamed from: wf$e */
    public class ViewOnClickListenerC0672e implements View.OnClickListener {
        public ViewOnClickListenerC0672e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            wf.this.dismiss();
        }
    }

    public wf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3351a = null;
        this.f3352b = null;
        this.f3353c = null;
        this.f3354d = null;
        this.f3355e = false;
        this.f3356f = "/";
        this.f3357g = 0;
        this.f3359i = new ArrayList<>(3);
        this.f3351a = browserActivity;
        this.f3356f = rd.m2851M().m2879T("last_bm_dir", "/");
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        String str;
        setContentView(R.layout.dlg_bookmark_add);
        EditText editText = (EditText) findViewById(R.id.title);
        EditText editText2 = (EditText) findViewById(R.id.url);
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) findViewById(R.id.select_dir);
        this.f3358h = autoCompleteTextView;
        autoCompleteTextView.setOnFocusChangeListener(new ViewOnFocusChangeListenerC0668a());
        m3413j();
        this.f3358h.setAdapter(new C0669b(getContext(), R.layout.bookmark_dir_item, m3412i("")));
        if (this.f3357g == 1) {
            editText.setHint(R.string.dlg_bm_dir_hit);
            editText2.setVisibility(8);
        }
        if (!this.f3356f.equals("/")) {
            this.f3358h.setText(this.f3356f);
        }
        this.f3358h.setClickable(true);
        this.f3358h.setOnClickListener(new ViewOnClickListenerC0670c());
        editText.setText(this.f3352b);
        String str2 = this.f3353c;
        if (TextUtils.isEmpty(str2) || str2.indexOf("baidu.com") <= 0) {
            str = this.f3353c;
        } else {
            this.f3354d = sc.m2986c(this.f3353c, sc.f2952d);
            str = str2.replaceAll("from=[a-z0-9_]{1,20}", "from=" + rd.m2851M().f2825Z);
        }
        editText2.setText(str);
        ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new ViewOnClickListenerC0671d(editText, editText2));
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0672e());
    }

    /* renamed from: g */
    public final void m3410g(String str) {
        StringBuilder sb;
        if (str.equals("/")) {
            return;
        }
        str.indexOf(47);
        String[] split = str.split("/");
        int i = 0;
        String str2 = "";
        while (i < split.length) {
            String str3 = split[i];
            if (str2.equals("/")) {
                sb = new StringBuilder();
                sb.append(str2);
            } else {
                sb = new StringBuilder();
                sb.append(str2);
                sb.append("/");
            }
            sb.append(str3);
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(str3)) {
                this.f3351a.m671q(str3, sb2, str2, true);
            }
            i++;
            str2 = sb2;
        }
    }

    /* renamed from: h */
    public final boolean m3411h(String str) {
        for (int i = 0; i < this.f3359i.size(); i++) {
            if (str.equals(this.f3359i.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final ArrayList<String> m3412i(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < this.f3359i.size(); i++) {
            String str2 = this.f3359i.get(i);
            if (str2.toLowerCase().indexOf(str) >= 0 || TextUtils.isEmpty(str)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public final void m3413j() {
        String[] strArr = {"1"};
        this.f3359i.add("/");
        try {
            Cursor query = this.f3351a.getContentResolver().query(BrowserProvider.f885d, th.f3087b, "type = ?", strArr, "url");
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        this.f3359i.add(query.getString(query.getColumnIndex("url")));
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: k */
    public void m3414k(String str) {
        this.f3356f = str;
    }

    /* renamed from: l */
    public void m3415l(int i) {
        this.f3357g = i;
        show();
    }

    /* renamed from: m */
    public void m3416m(String str) {
        Cursor query = uh.s0().getReadableDatabase().query("bookmark", th.f3087b, "url= ?", new String[]{str}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    this.f3357g = query.getInt(query.getColumnIndexOrThrow("type"));
                    this.f3356f = query.getString(query.getColumnIndexOrThrow("parent"));
                    this.f3352b = query.getString(query.getColumnIndexOrThrow("title"));
                    this.f3353c = str;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f3355e = true;
        show();
    }

    /* renamed from: n */
    public void m3417n(String str, String str2) {
        this.f3352b = str;
        this.f3353c = str2;
        m3415l(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
