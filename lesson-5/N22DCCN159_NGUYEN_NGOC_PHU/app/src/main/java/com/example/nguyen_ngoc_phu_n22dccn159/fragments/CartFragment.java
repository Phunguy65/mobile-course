package com.example.nguyen_ngoc_phu_n22dccn159.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.nguyen_ngoc_phu_n22dccn159.R;
import com.example.nguyen_ngoc_phu_n22dccn159.adapters.CartListAdapter;
import com.example.nguyen_ngoc_phu_n22dccn159.models.Book;

import java.util.ArrayList;
import java.util.List;

public class CartFragment extends Fragment {

    private ListView listView;
    private CartListAdapter adapter;
    private List<Book> cartItems;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cart, container, false);
        listView = view.findViewById(R.id.listViewCart);

        cartItems = new ArrayList<>();
        cartItems.add(new Book(R.drawable.book1, "The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 12.99));
        cartItems.add(new Book(R.drawable.book3, "1984", "George Orwell", "Dystopian", 11.99));
        cartItems.add(new Book(R.drawable.book5, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 15.99));
        cartItems.add(new Book(R.drawable.book1, "Harry Potter", "J.K. Rowling", "Fantasy", 18.50));

        cartItems.get(1).setSelected(true);
        cartItems.get(2).setSelected(true);

        adapter = new CartListAdapter(getContext(), cartItems);
        listView.setAdapter(adapter);

        return view;
    }
}
