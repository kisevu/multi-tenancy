package com.ameda.kev.saasmultitenantapp.services.stock.impl;

import com.ameda.kev.saasmultitenantapp.common.PageResponse;
import com.ameda.kev.saasmultitenantapp.entities.Product;
import com.ameda.kev.saasmultitenantapp.entities.StockMvt;
import com.ameda.kev.saasmultitenantapp.mappers.StockMvtMapper;
import com.ameda.kev.saasmultitenantapp.repository.ProductRepository;
import com.ameda.kev.saasmultitenantapp.repository.StockMvtRepository;
import com.ameda.kev.saasmultitenantapp.requests.StockMvtRequest;
import com.ameda.kev.saasmultitenantapp.responses.StockMvtResponse;
import com.ameda.kev.saasmultitenantapp.services.stock.StockMvtService;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Author: kev.Ameda
 */
@Service
@Slf4j
@Transactional
public class StockMvtServiceImpl implements StockMvtService {

    private final StockMvtRepository stockMvtRepository;

    private final ProductRepository productRepository;
    private final StockMvtMapper stockMvtMapper;

    public StockMvtServiceImpl(StockMvtRepository stockMvtRepository,
                               ProductRepository productRepository,
                               StockMvtMapper stockMvtMapper) {
        this.stockMvtRepository = stockMvtRepository;
        this.productRepository = productRepository;
        this.stockMvtMapper = stockMvtMapper;
    }

    @Override
    public void create(final StockMvtRequest request) {
        checkIfProductExistsByReference(request.getProductId());
        final  StockMvt stockMvt =  this.stockMvtMapper.toStockMvt(request);
        this.stockMvtRepository.save(stockMvt);
    }

    @Override
    public void update(final String id, final StockMvtRequest request) {
        final Optional<StockMvt> stockMvt = this.stockMvtRepository.findById(id);
        if (stockMvt.isEmpty()){
            log.debug("StockMvt does not exist.");
            throw new EntityNotFoundException("StockMvt does not exist.");
        }

        checkIfProductExistsByReference(request.getProductId());

        final  StockMvt stockToBeUpdated = this.stockMvtMapper.toStockMvt(request);
        stockToBeUpdated.setId(id);
        this.stockMvtRepository.save(stockToBeUpdated);
    }

    @Override
    public PageResponse<StockMvtResponse> findAll(final int page, final int size) {
        final PageRequest pageRequest = PageRequest.of(page,size);
        final Page<StockMvt> stockMvts = this.stockMvtRepository.findAll(pageRequest);
        final Page<StockMvtResponse> stockMvtResponses = stockMvts.map(this.stockMvtMapper::toResponse);
        return PageResponse.of(stockMvtResponses);
    }

    @Override
    public StockMvtResponse findById(final String id) {
        return stockMvtRepository.findById(id)
                .map(this.stockMvtMapper::toResponse)
                .orElseThrow(()-> new EntityNotFoundException("StockMvt does not exist."));
    }

    @Override
    public void delete(final String id) {
        final StockMvt stockMvt =  this.stockMvtRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Stock movement with passed id is not found."));
    }

    private void checkIfProductExistsByReference(final String id){
        final Optional<Product> product = this.productRepository.findById(id);
        if (product.isPresent()){
            log.debug(" Product already exists.");
            throw new RuntimeException("Product already exists");
        }

    }
}
