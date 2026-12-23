/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.service;

import io.github.lzh2587379717.cs2.gsi.domain.exception.AuthenticationErrorEntry;
import io.github.lzh2587379717.cs2.gsi.domain.exception.GsiException;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.AuthDTO;
import io.github.lzh2587379717.cs2.gsi.infrastructure.config.GsiProperties;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Objects;

@Component
public class GsiTokenValidator {

	private final GsiProperties gsiProperties;

	public GsiTokenValidator(GsiProperties gsiProperties) {
		this.gsiProperties = Objects.requireNonNull(gsiProperties, "gsiProperties must not be null");
	}

	public void validate(@Nullable AuthDTO auth) {
		String expected = gsiProperties.getToken();
		if (!StringUtils.hasText(expected)) {
			return;
		}
		String actual = auth != null ? auth.getToken() : null;
		if (!StringUtils.hasText(actual)) {
			throw GsiException.builder(AuthenticationErrorEntry.AUTH_TOKEN_MISSING).build();
		}
		if (!expected.equals(actual)) {
			throw GsiException.builder(AuthenticationErrorEntry.AUTH_TOKEN_INVALID).build();
		}
	}

}
