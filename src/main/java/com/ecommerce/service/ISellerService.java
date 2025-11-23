package com.ecommerce.service;


import com.ecommerce.model.SellerModel;

import java.util.List;
import java.util.UUID;

public interface ISellerService {

    SellerModel addSeller(SellerModel sellerModel);

    SellerModel updateSeller(Long sellerID , SellerModel sellerModel);
    void deleteSeller(Long dellerId);

    SellerModel getSeller(Long sellerID);

    List<SellerModel> allSellers();


}
