package mobilekit.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import java.util.List;

/**
 * Generic list adapter: rows in, view holder out.
 * 2014, pre-RecyclerView.
 */
public abstract class ListAdapter<T> extends BaseAdapter {

    private final Context ctx;
    private final List<T> rows;

    public ListAdapter(Context ctx, List<T> rows) {
        this.ctx = ctx;
        this.rows = rows;
    }

    @Override public int getCount() { return rows.size(); }
    @Override public T getItem(int pos) { return rows.get(pos); }
    @Override public long getItemId(int pos) { return pos; }

    @Override
    public View getView(int pos, View v, ViewGroup parent) {
        if (v == null) {
            v = LayoutInflater.from(ctx).inflate(rowLayout(),
                    parent, false);
            v.setTag(new Holder(v));
        }
        Holder h = (Holder) v.getTag();
        bind(h, rows.get(pos));
        return v;
    }

    protected abstract int rowLayout();
    protected abstract void bind(Holder h, T row);

    /** Simple view holder: find views by id. */
    public static class Holder {
        public final View root;
        public Holder(View root) { this.root = root; }
        public Holder id(int id) {
            return new Holder(root.findViewById(id));
        }
    }
}
