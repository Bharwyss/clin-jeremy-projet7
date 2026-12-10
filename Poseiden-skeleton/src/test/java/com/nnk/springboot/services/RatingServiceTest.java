package com.nnk.springboot.services;

import com.nnk.springboot.domain.Rating;
import com.nnk.springboot.repositories.RatingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RatingServiceTest {

    @Mock
    private RatingRepository ratingRepository;

    @InjectMocks
    private RatingService ratingService;

    @Test
    void findAll_shouldReturnAllRatings() {
        when(ratingRepository.findAll())
                .thenReturn(List.of(new Rating("Aaa", "AAA", "AAA", 1)));

        List<Rating> result = ratingService.findAll();

        assertEquals(1, result.size());
        verify(ratingRepository).findAll();
    }

    @Test
    void save_shouldDelegateToRepository() {
        Rating rating = new Rating("Aaa", "AAA", "AAA", 1);
        when(ratingRepository.save(rating)).thenReturn(rating);

        Rating result = ratingService.save(rating);

        assertEquals("Aaa", result.getMoodysRating());
        verify(ratingRepository).save(rating);
    }
}