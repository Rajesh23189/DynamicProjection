package com.rajesh.Repo;


import com.rajesh.Entity.Vaccine;
import com.rajesh.View.View;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface IVaccineRepo extends JpaRepository<Vaccine , Integer>
{
    /**   How You Create Your Own Custom Finder :
        findBy -> property -> Keyword
     **/

    public <T extends View>List<T> findByCostLessThan(Double cost,Class<T> cls);
}
