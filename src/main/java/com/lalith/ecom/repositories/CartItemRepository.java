package com.lalith.ecom.repositories;

import com.lalith.ecom.model.Cartitem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CartItemRepository extends JpaRepository<Cartitem, Long> {

    @Query("SELECT ci FROM Cartitem ci WHERE ci.product.id = :productId AND ci.cart.id = :cartId")
    Cartitem findCartItemByProductIdAndCartId(@Param("productId") Long productId, @Param("cartId") Long cartId);

    @Modifying
    @Query("DELETE FROM Cartitem ci WHERE ci.cart.cartId = ?1 AND ci.product.id = ?2 ")
    void deleteCartItemByProductIdAndCartId(Long cartId, Long productId);
}