package com.example.nguyen_ngoc_phu_n22dccn159.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.nguyen_ngoc_phu_n22dccn159.R;
import com.example.nguyen_ngoc_phu_n22dccn159.models.Book;

import java.util.List;

public class CartListAdapter extends BaseAdapter {
    private Context context;
    private List<Book> cartItems;

    public CartListAdapter(Context context, List<Book> cartItems) {
        this.context = context;
        this.cartItems = cartItems;
    }

    @Override
    public int getCount() {
        return cartItems.size();
    }

    @Override
    public Object getItem(int position) {
        return cartItems.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_cart_list, parent, false);
        }

        Book book = cartItems.get(position);

        ImageView imgCartBook = convertView.findViewById(R.id.imgCartBook);
        TextView tvCartTitle = convertView.findViewById(R.id.tvCartTitle);
        TextView tvCartCategory = convertView.findViewById(R.id.tvCartCategory);
        TextView tvCartPrice = convertView.findViewById(R.id.tvCartPrice);
        CheckBox cbSelected = convertView.findViewById(R.id.cbSelected);

        imgCartBook.setImageResource(book.getImageResId());
        tvCartTitle.setText(book.getTitle());
        tvCartCategory.setText(book.getCategory());
        tvCartPrice.setText(String.format("$%.2f", book.getPrice()));
        cbSelected.setChecked(book.isSelected());

        cbSelected.setOnClickListener(v -> book.setSelected(cbSelected.isChecked()));

        return convertView;
    }
}
