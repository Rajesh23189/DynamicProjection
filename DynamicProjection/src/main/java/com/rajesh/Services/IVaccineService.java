package com.rajesh.Services;

import com.rajesh.View.View;

import java.util.List;


public interface IVaccineService
{
    public <T extends View>List<T> fetchByCostLessThan(Double cost,Class<T> cls);
}