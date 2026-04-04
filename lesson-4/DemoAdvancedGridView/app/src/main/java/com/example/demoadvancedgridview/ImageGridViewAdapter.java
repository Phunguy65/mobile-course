package com.example.demoadvancedgridview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;

import java.util.List;

public class ImageGridViewAdapter extends BaseAdapter {
    private Context context;
    private int layout;
    
    private List<ImageItem> imageItems;
    
    public ImageGridViewAdapter(Context context, int layout, List<ImageItem> imageItems) {
        super();
        this.context = context;
        this.layout = layout;
        this.imageItems = imageItems;
    }
    
    @Override
    public int getCount() {
        return imageItems.size();
    }

    @Override
    public Object getItem(int position) {
        return imageItems.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater)
                context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        convertView = inflater.inflate(layout, null);

        ImageView img = convertView.findViewById(R.id.imageView);
        ImageItem item = imageItems.get(position);
        img.setImageResource(item.getImg());
        return convertView;
    }


}
