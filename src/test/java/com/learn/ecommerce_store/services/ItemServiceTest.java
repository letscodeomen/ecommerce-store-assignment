package com.learn.ecommerce_store.services;

import com.learn.ecommerce_store.dao.ItemDAO;
import com.learn.ecommerce_store.dto.ItemFetchResponseDTO;
import com.learn.ecommerce_store.exception.InvalidUserInputException;
import com.learn.ecommerce_store.models.Item;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ItemServiceTest {

    @Mock
    ItemDAO itemRepositoryDAO;

    @InjectMocks
    ItemService itemService;

    @Test
    void testFetchItems_Success() {
        Mockito.when(itemRepositoryDAO.fetchAllItems(Mockito.anyInt(), Mockito.anyInt())).thenReturn(List.of(new Item(1, "Item 1", 10.00, "This is first Item1"), new Item(1, "Item 1", 10.00, "This is first Item1"), new Item(1, "Item 1", 10.00, "This is first Item1")));

        ItemFetchResponseDTO itemFetchResponseDTO = itemService.fetchItems(Optional.of(2), Optional.of(3));

        assertNotNull(itemFetchResponseDTO);
        assertEquals(3, itemFetchResponseDTO.getCount());
        assertEquals(3, itemFetchResponseDTO.getItems().size());
    }

    @Test
    void testFetchItems_Fail() {
        assertThrows(InvalidUserInputException.class, () -> itemService.fetchItems(Optional.of(-1), Optional.of(-1)));
    }
}
