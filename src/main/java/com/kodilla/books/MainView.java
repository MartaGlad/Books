package com.kodilla.books;

import com.kodilla.books.domain.Book;
import com.kodilla.books.domain.BookService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.Route;


@Route
public class MainView extends VerticalLayout {

    private final BookService bookService = BookService.getInstance();
    private final Grid<Book> grid = new Grid<>(Book.class);
    private final TextField filter = new TextField();

    private final BookForm form = new BookForm(this);

    public MainView() {
        //add(new Button("Click me", e -> Notification.show("Hello World!")));
       /* add(grid);
        setSizeFull();
        refresh();*/

        filter.setPlaceholder("Filter by title");
        filter.setClearButtonVisible(true);
        filter.setValueChangeMode(ValueChangeMode.EAGER);
        filter.addValueChangeListener(e -> update());

        grid.setColumns("title", "author", "publicationYear", "type");

        Button addNewBook = new Button("Add new book");
        addNewBook.addClickListener(e -> {
            grid.asSingleSelect().clear();
            form.setBook(new Book());
        });

        HorizontalLayout toolbar = new HorizontalLayout(filter, addNewBook);

        HorizontalLayout mainContent = new HorizontalLayout(grid, form);
        mainContent.setSizeFull();
        grid.setSizeFull();

        add(toolbar, mainContent);
        form.setBook(null);
        setSizeFull();
        refresh();

        grid.asSingleSelect().addValueChangeListener (
       event -> form.setBook(grid.asSingleSelect().getValue()));
    }


    public void refresh() {

        grid.setItems(bookService.getBooks());
    }


    private void update() {

        grid.setItems(bookService.findByTitle(filter.getValue()));
    }
}
