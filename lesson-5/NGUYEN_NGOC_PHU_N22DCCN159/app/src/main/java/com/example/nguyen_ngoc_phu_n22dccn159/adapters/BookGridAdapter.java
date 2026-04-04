package com.example.nguyen_ngoc_phu_n22dccn159.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.nguyen_ngoc_phu_n22dccn159.R;
import com.example.nguyen_ngoc_phu_n22dccn159.models.Book;

import java.util.List;

public class BookGridAdapter extends BaseAdapter {
    private Context context;
    private List<Book> bookList;

    public BookGridAdapter(Context context, List<Book> bookList) {
        this.context = context;
        this.bookList = bookList;
    }

    @Override
    public int getCount() {
        return bookList.size();
    }

    @Override
    public Object getItem(int position) {
        return bookList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_book_grid, parent, false);
        }

        Book book = bookList.get(position);

        ImageView imgBook = convertView.findViewById(R.id.imgBook);
        TextView tvTitle = convertView.findViewById(R.id.tvTitle);
        TextView tvAuthor = convertView.findViewById(R.id.tvAuthor);
        TextView tvPrice = convertView.findViewById(R.id.tvPrice);

        imgBook.setImageResource(book.getImageResId());
        tvTitle.setText(book.getTitle());
        tvAuthor.setText(book.getAuthor());
        tvPrice.setText(String.format("$%.2f", book.getPrice()));

        return convertView;
    }
}
