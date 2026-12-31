package com.back.domain.search.document;

import com.back.domain.product.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;

@Setting(settingPath = "elasticsearch/products-settings.json")
@Document(indexName = "products")
@Getter
@AllArgsConstructor
public class SearchProduct {
    @Id
    private String id;

    //낱말로 쪼개서 비교한다.
    //korean_index_analyzer => 상품을 저장할 때
    //korean_search_analyzer => 손님이 상품을 검색할 때
    @Field(type=FieldType.Text, analyzer = "korean_index_analyzer",
            searchAnalyzer = "korean_search_analyzer")
    private String name;

    //통째로 비교함. 정확한 처리.
    @Field(type=FieldType.Keyword)
    private String category;

    public static SearchProduct from(Product product) {
        return new SearchProduct(
                String.valueOf(product.getId()),
                product.getName(),
                product.getCategory()
        );
    }
}
