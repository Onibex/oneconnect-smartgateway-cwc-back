/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - CWC Back.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.oneconnect.connectwconfluentback;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Sin base de datos real: Hibernate no consulta metadata JDBC al arrancar
@SpringBootTest(properties = {
		"spring.jpa.database-platform=org.hibernate.dialect.MariaDBDialect",
		"spring.jpa.properties.hibernate.boot.allow_jdbc_metadata_access=false",
		"spring.jpa.hibernate.ddl-auto=none"
})
class ConnectwconfluentbackApplicationTests {

	@Test
	void contextLoads() {
	}

}
