package p000;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class uh extends SQLiteOpenHelper {

    /* renamed from: c */
    public static uh f3192c;

    /* renamed from: a */
    public ArrayList<ContentValues> f3193a;

    /* renamed from: b */
    public long f3194b;

    public uh(Context context) {
        super(context, "mbrowser", (SQLiteDatabase.CursorFactory) null, 36);
        this.f3193a = null;
        f3192c = this;
        this.f3194b = System.currentTimeMillis();
        this.f3193a = new ArrayList<>(5);
    }

    public static uh s0() {
        return f3192c;
    }

    public boolean A0(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor query = sQLiteDatabase.query("quick_access", th.f3090e, "url= ?", new String[]{str}, null, null, null);
        long j = -1;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    j = query.getLong(query.getColumnIndexOrThrow("_id"));
                }
            } catch (Exception unused) {
                return false;
            }
        }
        return j >= 0;
    }

    public boolean B0(String str) {
        Cursor query = getReadableDatabase().query("quick_access", th.f3090e, "url LIKE ? ", new String[]{"%" + str + "%"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void C0(SQLiteDatabase sQLiteDatabase, String str, String str2, boolean z) {
        if (z) {
            try {
                if (A0(sQLiteDatabase, str2)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        sQLiteDatabase.execSQL("INSERT INTO quick_access(title,url,item_type,item_order ) VALUES ('" + str + "', '" + str2 + "', 0,0)");
    }

    public int D0() {
        return this.f3193a.size();
    }

    public void E0() {
        try {
            getWritableDatabase().execSQL("DELETE FROM ad_block_rule WHERE rule_type =3");
        } catch (Exception unused) {
        }
    }

    public final void F0(SQLiteDatabase sQLiteDatabase, boolean z) {
        if (nc.m2298A().m2312O()) {
            C0(sQLiteDatabase, nc.m2298A().m2310M() ? "网梭" : "WebShuttle", "https://www.iwebshuttle.com", z);
        }
    }

    public final void G0(SQLiteDatabase sQLiteDatabase, String str) {
        String v0 = v0();
        String str2 = "https://m.baidu.com/?from=" + v0;
        String str3 = "https://m.baidu.com/?from=" + str;
        String str4 = "https://m.baidu.com/?from=" + str + "&wpo=btmfast";
        String str5 = "https://m.baidu.com/?from=" + str + "&pu=sz%401321_480&wpo=btmfast";
        String str6 = "https://m.baidu.com/?from=" + v0 + "&pu=sz%401321_480&wpo=btmfast";
        String str7 = "UPDATE quick_access SET url='" + str2 + "' WHERE url='" + str3 + "'";
        String str8 = "UPDATE quick_access SET url='" + str2 + "' WHERE url='" + str4 + "'";
        String str9 = "UPDATE quick_access SET url='" + str6 + "' WHERE url='" + str5 + "'";
        try {
            sQLiteDatabase.execSQL(str7);
            sQLiteDatabase.execSQL(str8);
            sQLiteDatabase.execSQL(str9);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void H0() {
        try {
            getWritableDatabase().execSQL("UPDATE bookmark SET item_order=_id");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void I0(String str, int i) {
        try {
            s0().getWritableDatabase().execSQL("UPDATE bookmark SET status='" + i + "' WHERE url='" + str + "'");
        } catch (Exception unused) {
        } catch (Throwable th) {
            zi.m3821k().m3825m("syncable_bookmark").m2133p();
            throw th;
        }
        zi.m3821k().m3825m("syncable_bookmark").m2133p();
    }

    /* renamed from: K */
    public void m3210K(String str, int i) {
        I0(str, i | r0(str));
    }

    /* renamed from: L */
    public void m3211L(ContentValues contentValues) {
        this.f3193a.add(contentValues);
    }

    /* renamed from: M */
    public final void m3212M(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("ALTER TABLE ad_block_rule ADD COLUMN host TEXT ;");
            sQLiteDatabase.execSQL("create index if not exists inx_rule_host on ad_block_rule(host)");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m3213N(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("ALTER TABLE bookmark ADD COLUMN parent TEXT DEFAULT '/' ;");
            sQLiteDatabase.execSQL("ALTER TABLE bookmark ADD COLUMN type INTEGER DEFAULT 0;");
            sQLiteDatabase.execSQL("ALTER TABLE bookmark ADD COLUMN item_order INTEGER DEFAULT 0;");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: O */
    public final void m3214O(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("ALTER TABLE download ADD COLUMN ua TEXT ;");
            sQLiteDatabase.execSQL("ALTER TABLE download ADD COLUMN referer TEXT ;");
            sQLiteDatabase.execSQL("ALTER TABLE download ADD COLUMN dl_so_far LONG DEFAULT -1 ;");
            sQLiteDatabase.execSQL("ALTER TABLE download ADD COLUMN total_size LONG DEFAULT -1 ;");
            sQLiteDatabase.execSQL("ALTER TABLE download ADD COLUMN try_times INTEGER DEFAULT 0 ;");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: P */
    public final void m3215P(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("ALTER TABLE host_list ADD COLUMN extra TEXT ;");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: Q */
    public final void m3216Q(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("ALTER TABLE user_script ADD COLUMN include_script TEXT ;");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m3217R(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("ALTER TABLE user_script ADD COLUMN exclude TEXT ;");
            sQLiteDatabase.execSQL("ALTER TABLE user_script ADD COLUMN auto_run_at INTEGER DEFAULT 0  ;");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: S */
    public final void m3218S(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("ALTER TABLE user_script ADD COLUMN icon_url TEXT ;");
            sQLiteDatabase.execSQL("ALTER TABLE user_script ADD COLUMN source TEXT  ;");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: T */
    public final void m3219T(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("ALTER TABLE user_script ADD COLUMN resources TEXT ;");
            sQLiteDatabase.execSQL("ALTER TABLE user_script ADD COLUMN version TEXT  ;");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: U */
    public boolean m3220U(String str, int i, int i2, String str2) {
        String str3;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        Cursor query = writableDatabase.query("bookmark", th.f3087b, "item_order= ?", new String[]{i + ""}, null, null, null);
        try {
            if (query != null) {
                try {
                    if (query.moveToFirst() && query.getLong(query.getColumnIndexOrThrow("_id")) != -1) {
                        if (i > i2) {
                            writableDatabase.execSQL("UPDATE bookmark SET item_order=item_order+1 WHERE item_order >=" + i2 + " AND item_order<" + i);
                            str3 = "UPDATE bookmark SET item_order=" + i2 + " WHERE url='" + str + "'";
                        } else {
                            if (i >= i2) {
                                if (i == i2) {
                                    str3 = "UPDATE bookmark SET item_order=" + i2 + "1 WHERE url='" + str + "'";
                                }
                                writableDatabase.execSQL("UPDATE bookmark SET last_visit=" + Long.parseLong(str2) + " WHERE url='" + str + "'");
                                return true;
                            }
                            writableDatabase.execSQL("UPDATE bookmark SET item_order=item_order-1 WHERE item_order >" + i + " AND item_order<=" + i2);
                            str3 = "UPDATE bookmark SET item_order=" + i2 + " WHERE url='" + str + "'";
                        }
                        writableDatabase.execSQL(str3);
                        writableDatabase.execSQL("UPDATE bookmark SET last_visit=" + Long.parseLong(str2) + " WHERE url='" + str + "'");
                        return true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return false;
        } finally {
            query.close();
        }
    }

    /* renamed from: V */
    public void m3221V(String str, int i) {
        I0(str, (i ^ (-1)) & r0(str));
    }

    /* renamed from: W */
    public void m3222W() {
        try {
            getWritableDatabase().execSQL("DELETE FROM event_log");
        } catch (Exception unused) {
        }
    }

    /* renamed from: X */
    public void m3223X() {
        try {
            getWritableDatabase().execSQL("DELETE FROM history");
        } catch (Exception unused) {
        }
    }

    /* renamed from: Y */
    public void m3224Y() {
        try {
            getWritableDatabase().execSQL("DELETE FROM history WHERE last_visit>" + this.f3194b);
        } catch (Exception unused) {
        }
    }

    /* renamed from: Z */
    public void m3225Z() {
        try {
            getWritableDatabase().execSQL("DELETE FROM search_his");
        } catch (Exception unused) {
        }
    }

    public final void a0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE ad_block_log (_id INTEGER PRIMARY KEY,rule_hash TEXT UNIQUE,rule_data TEXT,rule_type INTEGER DEFAULT 0,hit_times INTEGER DEFAULT 0,host TEXT,origin_url TEXT,block_url TEXT,last_hit  LONG);");
        sQLiteDatabase.execSQL("create index if not exists inx_rule_hash on ad_block_log(rule_hash)");
        sQLiteDatabase.execSQL("create index if not exists inx_rule_host on ad_block_log(host)");
        sQLiteDatabase.execSQL("create index if not exists inx_origin_url on ad_block_log(origin_url)");
    }

    public final void b0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE ad_block_rule (_id INTEGER PRIMARY KEY,rule_hash TEXT UNIQUE,rule_data TEXT,rule_type INTEGER DEFAULT 0,mark_times INTEGER DEFAULT 0,hit_times INTEGER DEFAULT 0,host TEXT DEFAULT '*',extra TEXT);");
        sQLiteDatabase.execSQL("create index if not exists inx_rule_hash on ad_block_rule(rule_hash)");
        sQLiteDatabase.execSQL("create index if not exists inx_rule_host on ad_block_rule(host)");
        sQLiteDatabase.execSQL("create index if not exists inx_rule_type on ad_block_rule(rule_type)");
    }

    public final void c0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE bookmark (_id INTEGER PRIMARY KEY,title TEXT,url TEXT UNIQUE,parent TEXT DEFAULT '/' ,type INTEGER DEFAULT 0,visits INTEGER,last_visit LONG,item_order INTEGER DEFAULT 0,status INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("create index if not exists inx_url on bookmark(url)");
    }

    public final void d0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE download (_id INTEGER PRIMARY KEY,download_id LONG,file_name TEXT,mime_type TEXT,title TEXT,url TEXT,path TEXT,ua TEXT,referer TEXT,dl_so_far LONG DEFAULT -1,total_size LONG DEFAULT -1,create_at LONG,try_times INTEGER DEFAULT 0,status INTEGER DEFAULT 0);");
    }

    public final void e0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE event_log (_id INTEGER PRIMARY KEY,event_type INTEGER DEFAULT 0,event_id INTEGER DEFAULT 0,event_message TEXT,create_at LONG);");
    }

    public final void f0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE event_queue (_id INTEGER PRIMARY KEY,tran_id LONG DEFAULT 0,event_id INTEGER DEFAULT 0,event_params TEXT,create_at LONG,status INTEGER DEFAULT 0);");
    }

    public final void g0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE h5store (_id INTEGER PRIMARY KEY,cate_id TEXT,cate_name TEXT,title TEXT,intro TEXT,url TEXT,tag TEXT,ctr_flag INTEGER DEFAULT 0,created_at TEXT,score INTEGER DEFAULT 0,status INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("create index if not exists inx_cateid on h5store(cate_id)");
        sQLiteDatabase.execSQL("create index if not exists inx_url on h5store(url)");
    }

    public final void h0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE history (_id INTEGER PRIMARY KEY,title TEXT,url TEXT,host TEXT,visits INTEGER,last_visit LONG,status INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("create index if not exists inx_url on history(url)");
    }

    public final void i0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE host_list (_id INTEGER PRIMARY KEY,host TEXT,host_type INTEGER DEFAULT 0,extra TEXT);");
        sQLiteDatabase.execSQL("create index if not exists inx_host on host_list(host)");
        sQLiteDatabase.execSQL("create UNIQUE index if not exists inx_host_type on host_list(host,host_type)");
    }

    public final void j0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE lanucher (_id INTEGER PRIMARY KEY,package_name TEXT,app_name TEXT,item_order INTEGER DEFAULT 0,visits INTEGER DEFAULT 0,status INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("create index if not exists inx_pkg_name on lanucher(package_name)");
    }

    public final void k0(SQLiteDatabase sQLiteDatabase) {
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        String str2;
        sQLiteDatabase.execSQL("CREATE TABLE quick_access (_id INTEGER PRIMARY KEY,title TEXT,url TEXT UNIQUE,guid TEXT,create_at LONG,item_type INTEGER DEFAULT 0, item_order INTEGER DEFAULT 0,status INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("create index if not exists inx_url on quick_access(url)");
        if (nc.m2298A().m2340y().equals("zh-CN")) {
            sQLiteDatabase.execSQL("INSERT INTO quick_access(title,url,item_type,item_order ) VALUES ('百度', 'https://m.baidu.com/?from=1023722j',0,0)");
            nc.m2298A().m2323h().equals("official");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("INSERT INTO quick_access(");
            sb3.append("title,url,item_type,item_order");
            sb3.append(" ) VALUES ('淘宝', 'https://ai.m.taobao.com?pid=mm_117626150_15986938_60582361', 0,0)");
            sQLiteDatabase.execSQL(sb3.toString());
            sQLiteDatabase.execSQL("INSERT INTO quick_access(title,url,item_type,item_order ) VALUES ('京东', 'https://union.click.jd.com/jdc?e=&p=AyIHVCtaJQMiQwpDBUoyS0IQWlALHE4YDk5ER1xOGWUYLQ9%2BFHAxGDhKWk1MNHkLXVJAHTBNVxkyEA9UG1IWAxoHZRtaFAMTBl0bXRYyImEoKxB7AyIHZRteEQARA10aXxAKFAZlHGtcUVFZE1kPVgETB1EraxQ%3D&t=W1dCFBBFC14NXAAECUteDA%3D%3D', 0,0)");
            sQLiteDatabase.execSQL("INSERT INTO quick_access(title,url,item_type,item_order ) VALUES ('收藏', 'x:bookmark', 0,0)");
            sb = new StringBuilder();
            sb.append("INSERT INTO quick_access(");
            sb.append("title,url,item_type,item_order");
            str = " ) VALUES ('历史', 'x:history', 0,0)";
        } else {
            sQLiteDatabase.execSQL("INSERT INTO quick_access(title,url,item_type,item_order ) VALUES ('Facebook', 'http://m.facebook.com', 0,0)");
            sQLiteDatabase.execSQL("INSERT INTO quick_access(title,url,item_type,item_order ) VALUES ('Youtube', 'http://m.youtube.com', 0,0)");
            sQLiteDatabase.execSQL("INSERT INTO quick_access(title,url,item_type,item_order ) VALUES ('Twitter', 'http://mobile.twitter.com', 0,0)");
            sb = new StringBuilder();
            sb.append("INSERT INTO quick_access(");
            sb.append("title,url,item_type,item_order");
            str = " ) VALUES ('eBay', 'https://rover.ebay.com/rover/1/711-53200-19255-0/1?icep_id=114&ipn=icep&toolid=20004&campid=5338188493&mpre=m.ebay.com', 0,0)";
        }
        sb.append(str);
        sQLiteDatabase.execSQL(sb.toString());
        if (!nc.m2298A().m2323h().equals("huawei")) {
            if (nc.m2298A().m2310M()) {
                sb2 = new StringBuilder();
                sb2.append("INSERT INTO quick_access(");
                sb2.append("title,url,item_type,item_order");
                str2 = " ) VALUES ('在线游戏', 'https://srvcn.xbext.com/mobile/h5_games', 0,0)";
            } else {
                sb2 = new StringBuilder();
                sb2.append("INSERT INTO quick_access(");
                sb2.append("title,url,item_type,item_order");
                str2 = " ) VALUES ('GameZop', 'https://www.gamezop.com/?id=XyliIy87&_xbpm_=game_auto', 0,0)";
            }
            sb2.append(str2);
            sQLiteDatabase.execSQL(sb2.toString());
        }
        if (nc.m2298A().m2312O()) {
            F0(sQLiteDatabase, false);
        }
        sQLiteDatabase.execSQL("INSERT INTO quick_access(title,url,item_type,item_order ) VALUES ('腾讯新闻', 'http://xw.qq.com/', 0,0)");
        sQLiteDatabase.execSQL("INSERT INTO quick_access(title,url,item_type,item_order ) VALUES ( '', 'x:add-qa',3,-1)");
    }

    public final void l0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE readlater (_id INTEGER PRIMARY KEY,title TEXT,url TEXT,visits INTEGER,create_at LONG,status INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("create index if not exists inx_url on readlater(url)");
    }

    public final void m0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE resource_map (_id INTEGER PRIMARY KEY,resource_key TEXT,resource_value TEXT,resource_type INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("create index if not exists inx_key on resource_map(resource_key)");
    }

    public final void n0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE search_his (_id INTEGER PRIMARY KEY,key_words TEXT,search_times INTEGER DEFAULT 0,last_search LONG);");
        sQLiteDatabase.execSQL("create index if not exists inx_last_search on search_his(last_search)");
        sQLiteDatabase.execSQL("create index if not exists inx_keyword on search_his(key_words)");
    }

    public final void o0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE user_script (_id INTEGER PRIMARY KEY,script_id TEXT UNIQUE,title TEXT,script_desc TEXT,script_data TEXT,ex_point TEXT,include_script TEXT,exclude TEXT,auto_run_at INTEGER DEFAULT 0,create_by TEXT,create_at LONG,icon_url TEXT,resources TEXT,version TEXT,source TEXT,type  INTEGER DEFAULT 0,status INTEGER DEFAULT 1);");
        sQLiteDatabase.execSQL("create index if not exists inx_script_id on user_script(script_id)");
        sQLiteDatabase.execSQL("create index if not exists inx_ex_point on user_script(ex_point)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        h0(sQLiteDatabase);
        c0(sQLiteDatabase);
        d0(sQLiteDatabase);
        j0(sQLiteDatabase);
        k0(sQLiteDatabase);
        l0(sQLiteDatabase);
        b0(sQLiteDatabase);
        i0(sQLiteDatabase);
        n0(sQLiteDatabase);
        g0(sQLiteDatabase);
        m0(sQLiteDatabase);
        e0(sQLiteDatabase);
        f0(sQLiteDatabase);
        o0(sQLiteDatabase);
        a0(sQLiteDatabase);
        rd.m2851M().f2850y = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d0, code lost:
    
        if (r4 == 33) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Log.i("provider", "Upgrading database from version " + i + " to " + i2 + ", which will destroy all old data");
        if (i <= 2) {
            j0(sQLiteDatabase);
            b0(sQLiteDatabase);
        } else {
            if (i < 5) {
                b0(sQLiteDatabase);
            } else if (i != 5) {
                if (i != 6) {
                    if (i == 7) {
                        g0(sQLiteDatabase);
                        m0(sQLiteDatabase);
                        e0(sQLiteDatabase);
                        m3213N(sQLiteDatabase);
                        m3214O(sQLiteDatabase);
                        f0(sQLiteDatabase);
                        m3215P(sQLiteDatabase);
                        m3212M(sQLiteDatabase);
                        o0(sQLiteDatabase);
                        a0(sQLiteDatabase);
                        G0(sQLiteDatabase, "1013843a");
                        G0(sQLiteDatabase, "1013843f");
                        G0(sQLiteDatabase, "1013843d");
                        G0(sQLiteDatabase, "1013843i");
                        G0(sQLiteDatabase, "1013843n");
                        G0(sQLiteDatabase, "1013843c");
                        G0(sQLiteDatabase, "1013843e");
                        G0(sQLiteDatabase, "1013843j");
                        G0(sQLiteDatabase, "1013843l");
                        G0(sQLiteDatabase, "1013843m");
                        G0(sQLiteDatabase, "1013843p");
                        G0(sQLiteDatabase, "1023547a");
                        G0(sQLiteDatabase, "1013843r");
                        G0(sQLiteDatabase, "1013843h");
                        G0(sQLiteDatabase, "1013843o");
                        G0(sQLiteDatabase, "1013843q");
                        if (i > 35) {
                            F0(sQLiteDatabase, true);
                            return;
                        }
                        return;
                    }
                    if (i != 8) {
                        if (i != 9) {
                            if (i != 10) {
                                if (i != 11) {
                                    if (i <= 11 || i > 15) {
                                        if (i != 16) {
                                            if (i == 17) {
                                                m3212M(sQLiteDatabase);
                                                a0(sQLiteDatabase);
                                                o0(sQLiteDatabase);
                                            } else {
                                                if (i > 21) {
                                                    if (i == 22) {
                                                        m3216Q(sQLiteDatabase);
                                                    } else if (i == 23) {
                                                        m3217R(sQLiteDatabase);
                                                    } else if (i <= 23 || i > 30) {
                                                        if (i <= 32) {
                                                            m3218S(sQLiteDatabase);
                                                        }
                                                        m3219T(sQLiteDatabase);
                                                    }
                                                    a0(sQLiteDatabase);
                                                }
                                                o0(sQLiteDatabase);
                                                a0(sQLiteDatabase);
                                            }
                                            G0(sQLiteDatabase, "1013843a");
                                            G0(sQLiteDatabase, "1013843f");
                                            G0(sQLiteDatabase, "1013843d");
                                            G0(sQLiteDatabase, "1013843i");
                                            G0(sQLiteDatabase, "1013843n");
                                            G0(sQLiteDatabase, "1013843c");
                                            G0(sQLiteDatabase, "1013843e");
                                            G0(sQLiteDatabase, "1013843j");
                                            G0(sQLiteDatabase, "1013843l");
                                            G0(sQLiteDatabase, "1013843m");
                                            G0(sQLiteDatabase, "1013843p");
                                            G0(sQLiteDatabase, "1023547a");
                                            G0(sQLiteDatabase, "1013843r");
                                            G0(sQLiteDatabase, "1013843h");
                                            G0(sQLiteDatabase, "1013843o");
                                            G0(sQLiteDatabase, "1013843q");
                                            if (i > 35) {
                                            }
                                        }
                                        m3214O(sQLiteDatabase);
                                        m3212M(sQLiteDatabase);
                                        o0(sQLiteDatabase);
                                        a0(sQLiteDatabase);
                                        G0(sQLiteDatabase, "1013843a");
                                        G0(sQLiteDatabase, "1013843f");
                                        G0(sQLiteDatabase, "1013843d");
                                        G0(sQLiteDatabase, "1013843i");
                                        G0(sQLiteDatabase, "1013843n");
                                        G0(sQLiteDatabase, "1013843c");
                                        G0(sQLiteDatabase, "1013843e");
                                        G0(sQLiteDatabase, "1013843j");
                                        G0(sQLiteDatabase, "1013843l");
                                        G0(sQLiteDatabase, "1013843m");
                                        G0(sQLiteDatabase, "1013843p");
                                        G0(sQLiteDatabase, "1023547a");
                                        G0(sQLiteDatabase, "1013843r");
                                        G0(sQLiteDatabase, "1013843h");
                                        G0(sQLiteDatabase, "1013843o");
                                        G0(sQLiteDatabase, "1013843q");
                                        if (i > 35) {
                                        }
                                    }
                                    m3215P(sQLiteDatabase);
                                    m3214O(sQLiteDatabase);
                                    m3212M(sQLiteDatabase);
                                    o0(sQLiteDatabase);
                                    a0(sQLiteDatabase);
                                    G0(sQLiteDatabase, "1013843a");
                                    G0(sQLiteDatabase, "1013843f");
                                    G0(sQLiteDatabase, "1013843d");
                                    G0(sQLiteDatabase, "1013843i");
                                    G0(sQLiteDatabase, "1013843n");
                                    G0(sQLiteDatabase, "1013843c");
                                    G0(sQLiteDatabase, "1013843e");
                                    G0(sQLiteDatabase, "1013843j");
                                    G0(sQLiteDatabase, "1013843l");
                                    G0(sQLiteDatabase, "1013843m");
                                    G0(sQLiteDatabase, "1013843p");
                                    G0(sQLiteDatabase, "1023547a");
                                    G0(sQLiteDatabase, "1013843r");
                                    G0(sQLiteDatabase, "1013843h");
                                    G0(sQLiteDatabase, "1013843o");
                                    G0(sQLiteDatabase, "1013843q");
                                    if (i > 35) {
                                    }
                                }
                                f0(sQLiteDatabase);
                                m3215P(sQLiteDatabase);
                                m3214O(sQLiteDatabase);
                                m3212M(sQLiteDatabase);
                                o0(sQLiteDatabase);
                                a0(sQLiteDatabase);
                                G0(sQLiteDatabase, "1013843a");
                                G0(sQLiteDatabase, "1013843f");
                                G0(sQLiteDatabase, "1013843d");
                                G0(sQLiteDatabase, "1013843i");
                                G0(sQLiteDatabase, "1013843n");
                                G0(sQLiteDatabase, "1013843c");
                                G0(sQLiteDatabase, "1013843e");
                                G0(sQLiteDatabase, "1013843j");
                                G0(sQLiteDatabase, "1013843l");
                                G0(sQLiteDatabase, "1013843m");
                                G0(sQLiteDatabase, "1013843p");
                                G0(sQLiteDatabase, "1023547a");
                                G0(sQLiteDatabase, "1013843r");
                                G0(sQLiteDatabase, "1013843h");
                                G0(sQLiteDatabase, "1013843o");
                                G0(sQLiteDatabase, "1013843q");
                                if (i > 35) {
                                }
                            }
                            m3213N(sQLiteDatabase);
                            f0(sQLiteDatabase);
                            m3215P(sQLiteDatabase);
                            m3214O(sQLiteDatabase);
                            m3212M(sQLiteDatabase);
                            o0(sQLiteDatabase);
                            a0(sQLiteDatabase);
                            G0(sQLiteDatabase, "1013843a");
                            G0(sQLiteDatabase, "1013843f");
                            G0(sQLiteDatabase, "1013843d");
                            G0(sQLiteDatabase, "1013843i");
                            G0(sQLiteDatabase, "1013843n");
                            G0(sQLiteDatabase, "1013843c");
                            G0(sQLiteDatabase, "1013843e");
                            G0(sQLiteDatabase, "1013843j");
                            G0(sQLiteDatabase, "1013843l");
                            G0(sQLiteDatabase, "1013843m");
                            G0(sQLiteDatabase, "1013843p");
                            G0(sQLiteDatabase, "1023547a");
                            G0(sQLiteDatabase, "1013843r");
                            G0(sQLiteDatabase, "1013843h");
                            G0(sQLiteDatabase, "1013843o");
                            G0(sQLiteDatabase, "1013843q");
                            if (i > 35) {
                            }
                        }
                        e0(sQLiteDatabase);
                        m3213N(sQLiteDatabase);
                        f0(sQLiteDatabase);
                        m3215P(sQLiteDatabase);
                        m3214O(sQLiteDatabase);
                        m3212M(sQLiteDatabase);
                        o0(sQLiteDatabase);
                        a0(sQLiteDatabase);
                        G0(sQLiteDatabase, "1013843a");
                        G0(sQLiteDatabase, "1013843f");
                        G0(sQLiteDatabase, "1013843d");
                        G0(sQLiteDatabase, "1013843i");
                        G0(sQLiteDatabase, "1013843n");
                        G0(sQLiteDatabase, "1013843c");
                        G0(sQLiteDatabase, "1013843e");
                        G0(sQLiteDatabase, "1013843j");
                        G0(sQLiteDatabase, "1013843l");
                        G0(sQLiteDatabase, "1013843m");
                        G0(sQLiteDatabase, "1013843p");
                        G0(sQLiteDatabase, "1023547a");
                        G0(sQLiteDatabase, "1013843r");
                        G0(sQLiteDatabase, "1013843h");
                        G0(sQLiteDatabase, "1013843o");
                        G0(sQLiteDatabase, "1013843q");
                        if (i > 35) {
                        }
                    }
                    m0(sQLiteDatabase);
                    e0(sQLiteDatabase);
                    m3213N(sQLiteDatabase);
                    f0(sQLiteDatabase);
                    m3215P(sQLiteDatabase);
                    m3214O(sQLiteDatabase);
                    m3212M(sQLiteDatabase);
                    o0(sQLiteDatabase);
                    a0(sQLiteDatabase);
                    G0(sQLiteDatabase, "1013843a");
                    G0(sQLiteDatabase, "1013843f");
                    G0(sQLiteDatabase, "1013843d");
                    G0(sQLiteDatabase, "1013843i");
                    G0(sQLiteDatabase, "1013843n");
                    G0(sQLiteDatabase, "1013843c");
                    G0(sQLiteDatabase, "1013843e");
                    G0(sQLiteDatabase, "1013843j");
                    G0(sQLiteDatabase, "1013843l");
                    G0(sQLiteDatabase, "1013843m");
                    G0(sQLiteDatabase, "1013843p");
                    G0(sQLiteDatabase, "1023547a");
                    G0(sQLiteDatabase, "1013843r");
                    G0(sQLiteDatabase, "1013843h");
                    G0(sQLiteDatabase, "1013843o");
                    G0(sQLiteDatabase, "1013843q");
                    if (i > 35) {
                    }
                }
            }
            n0(sQLiteDatabase);
            g0(sQLiteDatabase);
            m0(sQLiteDatabase);
            e0(sQLiteDatabase);
            m3213N(sQLiteDatabase);
            f0(sQLiteDatabase);
            m3215P(sQLiteDatabase);
            m3214O(sQLiteDatabase);
            m3212M(sQLiteDatabase);
            o0(sQLiteDatabase);
            a0(sQLiteDatabase);
            G0(sQLiteDatabase, "1013843a");
            G0(sQLiteDatabase, "1013843f");
            G0(sQLiteDatabase, "1013843d");
            G0(sQLiteDatabase, "1013843i");
            G0(sQLiteDatabase, "1013843n");
            G0(sQLiteDatabase, "1013843c");
            G0(sQLiteDatabase, "1013843e");
            G0(sQLiteDatabase, "1013843j");
            G0(sQLiteDatabase, "1013843l");
            G0(sQLiteDatabase, "1013843m");
            G0(sQLiteDatabase, "1013843p");
            G0(sQLiteDatabase, "1023547a");
            G0(sQLiteDatabase, "1013843r");
            G0(sQLiteDatabase, "1013843h");
            G0(sQLiteDatabase, "1013843o");
            G0(sQLiteDatabase, "1013843q");
            if (i > 35) {
            }
        }
        i0(sQLiteDatabase);
        n0(sQLiteDatabase);
        g0(sQLiteDatabase);
        m0(sQLiteDatabase);
        e0(sQLiteDatabase);
        m3213N(sQLiteDatabase);
        f0(sQLiteDatabase);
        m3215P(sQLiteDatabase);
        m3214O(sQLiteDatabase);
        m3212M(sQLiteDatabase);
        o0(sQLiteDatabase);
        a0(sQLiteDatabase);
        G0(sQLiteDatabase, "1013843a");
        G0(sQLiteDatabase, "1013843f");
        G0(sQLiteDatabase, "1013843d");
        G0(sQLiteDatabase, "1013843i");
        G0(sQLiteDatabase, "1013843n");
        G0(sQLiteDatabase, "1013843c");
        G0(sQLiteDatabase, "1013843e");
        G0(sQLiteDatabase, "1013843j");
        G0(sQLiteDatabase, "1013843l");
        G0(sQLiteDatabase, "1013843m");
        G0(sQLiteDatabase, "1013843p");
        G0(sQLiteDatabase, "1023547a");
        G0(sQLiteDatabase, "1013843r");
        G0(sQLiteDatabase, "1013843h");
        G0(sQLiteDatabase, "1013843o");
        G0(sQLiteDatabase, "1013843q");
        if (i > 35) {
        }
    }

    public void p0(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor query = sQLiteDatabase.query("bookmark", th.f3087b, "parent =?", new String[]{str}, null, null, null);
        try {
            if (query != null) {
                try {
                    query.moveToFirst();
                    do {
                        String string = query.getString(query.getColumnIndex("url"));
                        if (query.getInt(query.getColumnIndex("type")) == 1) {
                            p0(sQLiteDatabase, string);
                        }
                    } while (query.moveToNext());
                    query.close();
                } catch (Exception e) {
                    e.printStackTrace();
                    sQLiteDatabase.delete("bookmark", "url= ? or parent= ?", new String[]{str, str});
                }
            }
            sQLiteDatabase.delete("bookmark", "url= ? or parent= ?", new String[]{str, str});
            query.close();
        } catch (Throwable th) {
            sQLiteDatabase.delete("bookmark", "url= ? or parent= ?", new String[]{str, str});
            query.close();
            throw th;
        }
    }

    public int q0(String str, boolean z) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        int i = 0;
        try {
            try {
                writableDatabase.beginTransaction();
                if (z) {
                    writableDatabase.delete(str, null, null);
                }
                int i2 = 0;
                while (i < this.f3193a.size()) {
                    try {
                        try {
                            if (writableDatabase.insert(str, null, this.f3193a.get(i)) > 0) {
                                i2++;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        i++;
                    } catch (Exception e2) {
                        e = e2;
                        i = i2;
                        e.printStackTrace();
                        writableDatabase.endTransaction();
                        this.f3193a.clear();
                        return i;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                return i2;
            } finally {
                writableDatabase.endTransaction();
                this.f3193a.clear();
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public int r0(String str) {
        int i = 0;
        Cursor query = getReadableDatabase().query("bookmark", th.f3087b, "url= ?", new String[]{str}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    i = query.getInt(query.getColumnIndexOrThrow("status"));
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                query.close();
                throw th;
            }
            query.close();
        }
        return i;
    }

    public int t0(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        int i = 0;
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT MAX(" + str2 + ") as max_order  FROM  " + str, null);
            if (rawQuery != null && rawQuery.moveToFirst()) {
                i = rawQuery.getInt(rawQuery.getColumnIndex("max_order"));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return i;
    }

    public String u0() {
        Cursor query = getReadableDatabase().query("bookmark", th.f3087b, "type= ? ", new String[]{"1"}, null, null, null);
        StringBuffer stringBuffer = new StringBuffer();
        if (query != null && query.moveToFirst()) {
            do {
                String string = query.getString(query.getColumnIndex("url"));
                if ((query.getInt(query.getColumnIndex("status")) & 4) == 4) {
                    if (stringBuffer.length() != 0) {
                        stringBuffer.append(",");
                    }
                    stringBuffer.append(string);
                }
            } while (query.moveToNext());
        }
        return stringBuffer.toString();
    }

    public final String v0() {
        String m2323h = nc.m2298A().m2323h();
        if (m2323h.equals("mi") || m2323h.equals("huawei") || m2323h.equals("yyb")) {
            return "1023722j";
        }
        m2323h.equals("official");
        return "1023722j";
    }

    public String w0(String str) {
        Cursor query = getReadableDatabase().query("ad_block_rule", th.f3092g, "rule_hash= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return "";
        }
        try {
            return query.moveToFirst() ? query.getString(query.getColumnIndexOrThrow("rule_data")) : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public int x0(SQLiteDatabase sQLiteDatabase, String str) {
        int i = 0;
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT count(*) as _count  FROM  " + str, null);
            if (rawQuery != null && rawQuery.moveToFirst()) {
                i = rawQuery.getInt(rawQuery.getColumnIndex("_count"));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return i;
    }

    public int y0(int i) {
        String str = i == 1 ? " WHERE rule_type <= 1" : i == 2 ? " WHERE rule_type >= 2" : "";
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT SUM(hit_times) as hit_count  FROM  ad_block_log" + str, null);
            if (rawQuery == null || !rawQuery.moveToFirst()) {
                return 0;
            }
            return rawQuery.getInt(rawQuery.getColumnIndex("hit_count"));
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public boolean z0(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor query = sQLiteDatabase.query("quick_access", th.f3090e, "url= ? AND status > ?", new String[]{str, "0"}, null, null, null);
        long j = -1;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    j = query.getLong(query.getColumnIndexOrThrow("_id"));
                }
            } catch (Exception unused) {
                return false;
            }
        }
        return j >= 0;
    }
}
