package com.AutoSeller.Project.user.seller.app.inputPort;


import java.util.UUID;

public interface UpdateRatingInputPort {
    void updateRating(UUID sellerId, int newRating);
}
