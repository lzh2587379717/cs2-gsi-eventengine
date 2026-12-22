/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AuthenticationErrorEntry implements ErrorEntry {

	AUTH_TOKEN_MISSING("GSI_ERROR_AUTH_000", "gsi.error.auth.token-missing"),
	AUTH_TOKEN_INVALID("GSI_ERROR_AUTH_001", "gsi.error.auth.token-invalid");

	private final String errorCode;
	private final String i18nKey;

}
