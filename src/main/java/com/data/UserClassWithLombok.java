package com.data;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class UserClassWithLombok{

    private String name;
    private String isbn;
    private  int aisle;
    private String author;
    private String ID;
}
