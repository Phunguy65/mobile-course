package com.example.nguyen_ngoc_phu_n22dccn159.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.nguyen_ngoc_phu_n22dccn159.R;
import com.example.nguyen_ngoc_phu_n22dccn159.adapters.BookGridAdapter;
import com.example.nguyen_ngoc_phu_n22dccn159.models.Book;

import java.util.ArrayList;
import java.util.List;

public class BookGridFragment extends Fragment {

    private GridView gridView;
    private BookGridAdapter adapter;
    private List<Book> bookList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_book_grid, container, false);
        gridView = view.findViewById(R.id.gridViewBooks);

        bookList = new ArrayList<>();
        bookList.add(new Book(R.drawable.book1, "The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 12.99));
        bookList.add(new Book(R.drawable.book2, "To Kill a Mockingbird", "Harper Lee", "Fiction", 14.50));
        bookList.add(new Book(R.drawable.book3, "1984", "George Orwell", "Dystopian", 11.99));
        bookList.add(new Book(R.drawable.book4, "Pride and Prejudice", "Jane Austen", "Romance", 9.99));
        bookList.add(new Book(R.drawable.book5, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 15.99));
        bookList.add(new Book(R.drawable.book6, "Harry Potter", "J.K. Rowling", "Fantasy", 18.50));

        adapter = new BookGridAdapter(getContext(), bookList);
        gridView.setAdapter(adapter);

        return view;
    }
}
