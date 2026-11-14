package org.info.splab.observer;

import org.info.splab.models.Book;

public interface Observer {
    void update(Book book);
}