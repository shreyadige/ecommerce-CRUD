package com.ecommerce.serviceImpl;
import com.ecommerce.model.SellerModel;
import com.ecommerce.repository.SellerRepository;
import com.ecommerce.service.ISellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SellerServiceImpl implements ISellerService {

    @Autowired
    SellerRepository sellerRepository;
    @Override
    public SellerModel addSeller(SellerModel sellerModel) {
       return sellerRepository.save(sellerModel);
    }

    @Override
    public SellerModel updateSeller(Long sellerID, SellerModel sellerModel) {
        Optional<SellerModel> dbSellerModdel = sellerRepository.findById(sellerID);
        SellerModel updatedSellerModel = null;
        if (dbSellerModdel.isPresent()) {
            updatedSellerModel = dbSellerModdel.get();
            updatedSellerModel.setSellerId(sellerModel.getSellerId());
            updatedSellerModel.setName(sellerModel.getName());
            return sellerRepository.save(updatedSellerModel);
        } else
            return sellerRepository.save(sellerModel);

    }

    @Override
    public void deleteSeller(Long sellerId) {
        sellerRepository.deleteById(sellerId);
    }

    @Override
    public SellerModel getSeller(Long sellerID) {
        sellerRepository.findById(sellerID);
        return null;
    }

    @Override
    public List<SellerModel> allSellers() {
        return sellerRepository.findAll();
    }
}
