package com.arkalyk.server.service;

import com.arkalyk.server.dto.PlaceDto;
import com.arkalyk.server.model.Favorite;
import com.arkalyk.server.model.Place;
import com.arkalyk.server.model.User;
import com.arkalyk.server.repository.FavoriteRepository;
import com.arkalyk.server.repository.PlaceRepository;
import com.arkalyk.server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final PlaceRepository placeRepository;

    public List<PlaceDto> getUserFavorites(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return favoriteRepository.findByUserId(user.getId()).stream()
                .map(f -> {
                    PlaceDto dto = PlaceDto.from(f.getPlace());
                    dto.setFavorite(true);
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Transactional
    public boolean toggleFavorite(String username, Long placeId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Place place = placeRepository.findById(placeId)
                .orElseThrow(() -> new IllegalArgumentException("Place not found"));

        if (favoriteRepository.existsByUserIdAndPlaceId(user.getId(), placeId)) {
            favoriteRepository.deleteByUserIdAndPlaceId(user.getId(), placeId);
            return false;
        } else {
            favoriteRepository.save(Favorite.builder().user(user).place(place).build());
            return true;
        }
    }
}
