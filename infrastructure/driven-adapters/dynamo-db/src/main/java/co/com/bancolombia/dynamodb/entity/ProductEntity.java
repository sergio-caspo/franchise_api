package co.com.bancolombia.dynamodb.entity;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

@DynamoDbBean
@AllArgsConstructor
@NoArgsConstructor
public class ProductEntity {

    private String id;
    private String name;
    private Integer stock;

    @DynamoDbPartitionKey
    @DynamoDbAttribute("ID")
    public String getId(){return id;}

    public void setId(String id){this.id = id;}

    @DynamoDbAttribute("name")
    public String getName(){return name;}

    public void setName(String name){this.name = name;}

    @DynamoDbAttribute("stock")
    public Integer getStock(){return stock;}

    public void setStock(Integer stock) { this.stock = stock; }
}
