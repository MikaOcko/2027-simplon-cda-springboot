package fr.simplon.domedespuys.interfaces;

import org.springframework.data.domain.Page;

import java.util.List;

public interface ICollection<T> {

    Page<T> getCollection(int page, int size);

}
