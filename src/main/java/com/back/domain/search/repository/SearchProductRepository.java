package com.back.domain.search.repository;
import com.back.domain.search.document.SearchProduct;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
//jpa 아님!
public interface SearchProductRepository extends ElasticsearchRepository<SearchProduct, String> {
}
