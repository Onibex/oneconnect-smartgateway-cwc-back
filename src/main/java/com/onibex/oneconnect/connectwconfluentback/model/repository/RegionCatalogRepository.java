/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - CWC Back.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.oneconnect.connectwconfluentback.model.repository;

import com.onibex.oneconnect.connectwconfluentback.model.entity.RegionCatalog;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface RegionCatalogRepository extends CrudRepository<RegionCatalog,Integer> {

    List<RegionCatalog> findAll();

    @Query (value = "Select r from RegionCatalog r")
    List<RegionCatalog> getRegionsCatalog();
}
