
package com.rajesh.Services;


import com.rajesh.Repo.IVaccineRepo;
import com.rajesh.View.View;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VaccineService implements IVaccineService {
    private IVaccineRepo repo;

    @Autowired
    public void setRepo(IVaccineRepo repo)
    {

        this.repo = repo;
    }

    @Override
    public <T extends View>List<T> fetchByCostLessThan(Double cost,Class<T> cls)
    {

        return repo.findByCostLessThan(cost,cls);
    }

    @Override
    public String toString() {
        return "VaccineService{" +
                "repo=" + repo +
                '}';
    }
}
