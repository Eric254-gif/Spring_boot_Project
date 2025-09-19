package com.Champion.MysqlConn.controller;

import com.Champion.MysqlConn.service.CloudVendorService;
import org.springframework.web.bind.annotation.*;
import com.Champion.MysqlConn.Model.CloudVendor;

import java.util.List;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorController
{
    CloudVendorService cloudVendorService;

    public CloudVendorController(CloudVendorService cloudVendorService) {
        this.cloudVendorService = cloudVendorService;
    }

// specific details from Db
    @GetMapping("{vendorId}")
    public CloudVendor  getCloudVendorDetails(@PathVariable("vendorId") String vendorId){
        return   cloudVendorService.getCloudVendor(vendorId);
    }

    //ALL Details from Db
    @GetMapping()
    public List<CloudVendor> getAllCloudVendorDetails(){
        return   cloudVendorService.getAllCloudVendors();
    }

    //create
    @PostMapping
    public String createCloudVendorDetails(@RequestBody CloudVendor cloudvendor){
        cloudVendorService.createCloudVendor(cloudvendor);
        return "Cloud Vendor Created Successfully";
    }

    @PutMapping
    public String updateCloudVendorDetails(@RequestBody CloudVendor cloudvendor){
        cloudVendorService.updateCloudVendor(cloudvendor);
        return "Cloud Vendor updated Successfully";
    }

    @DeleteMapping("{vendorId}")
    public String deleteCloudVendorDetails(@PathVariable("vendorId") String vendorId){
        cloudVendorService.deleteCloudVendor(vendorId);
        return "Cloud Vendor deleted Successfully";
    }
}

