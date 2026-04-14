package p000;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class uf extends ye {

    /* renamed from: a */
    public BrowserActivity f3187a;

    /* renamed from: b */
    public int[] f3188b;

    /* renamed from: c */
    public BaseAdapter f3189c;

    /* renamed from: uf$a */
    public class C0638a extends BaseAdapter {
        public C0638a() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return uf.this.f3188b.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return Integer.valueOf(uf.this.f3188b[i]);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int i2;
            View inflate = View.inflate(uf.this.f3187a, R.layout.choose_color_item, null);
            GradientDrawable gradientDrawable = (GradientDrawable) inflate.findViewById(R.id.color_item).getBackground().mutate();
            if (uf.this.m3207c(i)) {
                gradientDrawable.setStroke(5, -11034895);
                gradientDrawable.setColor(uf.this.f3188b[i]);
            }
            if (i == 0) {
                ((TextView) inflate.findViewById(R.id.item_text)).setText(R.string.default_title);
                i2 = -1184275;
            } else {
                i2 = uf.this.f3188b[i];
            }
            gradientDrawable.setColor(i2);
            return inflate;
        }
    }

    /* renamed from: uf$b */
    public class C0639b implements AdapterView.OnItemClickListener {
        public C0639b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            uf ufVar = uf.this;
            ufVar.f3187a.A0(ufVar.f3188b[i], true);
            uf.this.f3189c.notifyDataSetChanged();
        }
    }

    public uf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3187a = null;
        this.f3188b = new int[]{0, -2891056, -1446914, -3292251, -397354, -727826, -2957338, -3674676, -13882324};
        this.f3189c = new C0638a();
        this.f3187a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_choose_color);
        GridView gridView = (GridView) findViewById(R.id.color_list);
        gridView.setAdapter((ListAdapter) this.f3189c);
        gridView.setOnItemClickListener(new C0639b());
    }

    /* renamed from: c */
    public final boolean m3207c(int i) {
        int i2 = 0;
        while (i2 < this.f3188b.length) {
            if (rd.m2851M().D0 == this.f3188b[i2]) {
                return i2 == i;
            }
            i2++;
        }
        return false;
    }
}
