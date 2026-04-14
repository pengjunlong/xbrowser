package p000;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.xbrowser.play.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class bg implements AdapterView.OnItemClickListener, DialogInterface.OnClickListener {

    /* renamed from: a */
    public List<File> f230a = new ArrayList();

    /* renamed from: b */
    public File f231b;

    /* renamed from: c */
    public Context f232c;

    /* renamed from: d */
    public AlertDialog f233d;

    /* renamed from: e */
    public ListView f234e;

    /* renamed from: f */
    public InterfaceC0057e f235f;

    /* renamed from: g */
    public String f236g;

    /* renamed from: bg$a */
    public class C0053a implements Comparator<File> {
        public C0053a(bg bgVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return file.getName().toLowerCase().compareTo(file2.getName().toLowerCase());
        }
    }

    /* renamed from: bg$b */
    public class DialogInterfaceOnClickListenerC0054b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC0054b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            bg bgVar = bg.this;
            InterfaceC0057e interfaceC0057e = bgVar.f235f;
            if (interfaceC0057e != null) {
                interfaceC0057e.mo323a(bgVar.f231b.getAbsolutePath());
            }
            dialogInterface.dismiss();
        }
    }

    /* renamed from: bg$c */
    public class DialogInterfaceOnClickListenerC0055c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC0055c(bg bgVar) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.cancel();
        }
    }

    /* renamed from: bg$d */
    public class C0056d extends ArrayAdapter<File> {
        public C0056d(int i) {
            super(bg.this.f232c, i, bg.this.f230a);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            TextView textView = (TextView) super.getView(i, view, viewGroup);
            textView.setText("  " + bg.this.f230a.get(i).getName());
            textView.setCompoundDrawablesWithIntrinsicBounds(bg.this.f232c.getResources().getDrawable(R.drawable.ic_dir), (Drawable) null, (Drawable) null, (Drawable) null);
            return textView;
        }
    }

    /* renamed from: bg$e */
    public interface InterfaceC0057e {
        /* renamed from: a */
        void mo323a(String str);
    }

    public bg(Context context, InterfaceC0057e interfaceC0057e, String str) {
        this.f235f = null;
        this.f236g = null;
        this.f232c = context;
        this.f235f = interfaceC0057e;
        this.f236g = str;
        this.f231b = str != null ? new File(str) : Environment.getExternalStorageDirectory();
        m321a();
        C0056d c0056d = new C0056d(R.layout.simple_list_item);
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.dlg_title_select_dir);
        builder.setAdapter(c0056d, this);
        builder.setPositiveButton(R.string.btn_text_ok, new DialogInterfaceOnClickListenerC0054b());
        builder.setNegativeButton(R.string.btn_text_cancel, new DialogInterfaceOnClickListenerC0055c(this));
        AlertDialog create = builder.create();
        this.f233d = create;
        ListView listView = create.getListView();
        this.f234e = listView;
        listView.setOnItemClickListener(this);
        this.f233d.show();
    }

    /* renamed from: a */
    public final void m321a() {
        this.f230a.clear();
        File[] listFiles = this.f231b.listFiles();
        if (this.f231b.getParent() != null) {
            if (this.f231b.getAbsolutePath().equals(this.f236g)) {
                AlertDialog alertDialog = this.f233d;
                if (alertDialog != null) {
                    alertDialog.setTitle(R.string.dlg_title_select_dir);
                }
            } else {
                this.f230a.add(new File(".."));
                if (this.f233d != null) {
                    this.f233d.setTitle(this.f232c.getString(R.string.dlg_title_select_dir) + " | " + this.f231b.getName());
                }
            }
        }
        if (listFiles != null) {
            for (File file : listFiles) {
                if (file.isDirectory() && !file.isHidden()) {
                    this.f230a.add(file);
                }
            }
        }
        Collections.sort(this.f230a, new C0053a(this));
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (i < 0 || i >= this.f230a.size()) {
            return;
        }
        this.f231b = this.f230a.get(i).getName().equals("..") ? this.f231b.getParentFile() : this.f230a.get(i);
        m321a();
        this.f234e.setAdapter((ListAdapter) new C0056d(R.layout.simple_list_item));
    }
}
