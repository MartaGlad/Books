package com.kodilla.books;

import com.kodilla.books.domain.Book;
import com.kodilla.books.domain.BookService;
import com.kodilla.books.domain.BookType;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;


public class BookForm extends FormLayout {

    private final TextField title = new TextField("Title");
    private final TextField author = new TextField("Author");
    private final TextField publicationYear = new TextField("Publication year");
    private final ComboBox<BookType> type = new ComboBox<>("Book type");

    private Button save =  new Button("Save");
    private Button delete = new Button("Delete");

    private final Binder<Book> binder = new Binder<>(Book.class);//mapuje zmienne z formularza ze zmiennymi obiektu typu Book

    private final MainView mainView;

    private BookService bookService = BookService.getInstance();


    public BookForm(MainView mainView) {

        type.setItems(BookType.values());
        HorizontalLayout buttons = new HorizontalLayout(save, delete);
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        save.addClickListener(event -> save());
        delete.addClickListener(event -> delete());
        add(title, author, publicationYear, type, buttons);
        binder.bindInstanceFields(this);
        this.mainView = mainView;

    }


    private void save() {

        Book book = binder.getBean();
        bookService.save(book);
        mainView.refresh();
        setBook(null);
    }


    private void delete() {

        Book book = binder.getBean();
        bookService.delete(book);
        mainView.refresh();
        setBook(null);
    }


    public void setBook(Book book) {
        
        binder.setBean(book);

        if (book == null) {
            setVisible(false);
        }
        else {
            setVisible(true);
            title.focus();
        }
    }
}
