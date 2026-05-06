package com.ameda.kev.saasmultitenantapp.services;

import com.ameda.kev.saasmultitenantapp.common.PageResponse;

import java.util.List;

/**
 * Author: kev.Ameda
 */
public interface BasicService<I,O> {

    void create(final I request);

    void update(final String id, final I request);

    O findById(final String id);

    void delete(final String id);

    PageResponse<O> findAll(final int page, final int size);
}
