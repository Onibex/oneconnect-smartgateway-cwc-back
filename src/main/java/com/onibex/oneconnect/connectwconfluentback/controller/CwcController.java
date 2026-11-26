/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - CWC Back.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.oneconnect.connectwconfluentback.controller;

import com.onibex.oneconnect.connectwconfluentback.model.entity.Configuration;
import com.onibex.oneconnect.connectwconfluentback.model.entity.RegionCatalog;
import com.onibex.oneconnect.connectwconfluentback.model.entity.SapEnvCatalog;
import com.onibex.oneconnect.connectwconfluentback.model.repository.ConfigurationRepository;
import com.onibex.oneconnect.connectwconfluentback.model.repository.RegionCatalogRepository;
import com.onibex.oneconnect.connectwconfluentback.model.repository.SapEnvCatalogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(produces = {"application/json"})
public class CwcController {
    Logger log = LoggerFactory.getLogger(CwcController.class);

    private ConfigurationRepository configurationRepository;
    private RegionCatalogRepository regionCatalogRepository;

    private SapEnvCatalogRepository sapEnvCatalogRepository;

    @Autowired
    CwcController(ConfigurationRepository configurationRepository,
                  RegionCatalogRepository regionCatalogRepository,
                  SapEnvCatalogRepository sapEnvCatalogRepository){
        this.configurationRepository = configurationRepository;
        this.regionCatalogRepository = regionCatalogRepository;
        this.sapEnvCatalogRepository = sapEnvCatalogRepository;
    }

    @RequestMapping(method = RequestMethod.GET, value = {"region-catalog"},
            produces = {"application/json"})
    public ResponseEntity<List<RegionCatalog>> getRegionsCatalog(){
        List<RegionCatalog> regionCatalogs = regionCatalogRepository.findAll();
        return ResponseEntity.ok().body(regionCatalogs);
    }

    @RequestMapping(method = RequestMethod.GET, value = {"region-catalog/{regionId}"},
            produces = {"application/json"})
    public ResponseEntity<RegionCatalog> getRegionCatalogById(@PathVariable int regionId){
        Optional<RegionCatalog> optionalRegionCatalog = regionCatalogRepository.findById(regionId);
        return ResponseEntity.of(optionalRegionCatalog);
    }

    @RequestMapping(method = RequestMethod.GET, value = {"sap-env-catalog"},
            produces = {"application/json"})
    public ResponseEntity<List<SapEnvCatalog>> getSapEnvCatalog(){
        List<SapEnvCatalog> sapEnvCatalogs = sapEnvCatalogRepository.findAll();
        return ResponseEntity.ok().body(sapEnvCatalogs);
    }

    @RequestMapping(method = RequestMethod.GET, value = {"configuration/getLastConfigurationItem"},
            produces = {"application/json"})
    public ResponseEntity<Configuration> getLastConfigurationItem(){

        Configuration configuration = configurationRepository.findFirstByOrderByIdDesc();

        return ResponseEntity.ok().body(configuration);
    }

}
