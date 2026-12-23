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
public enum SystemErrorEntry implements ErrorEntry {

	I18N_KEY_NOT_CONFIGURED("GSI_ERROR_SYSTEM_000", "gsi.error.system.i18n-key-not-configured"),
	I18N_KEY_INVALID("GSI_ERROR_SYSTEM_001", "gsi.error.system.i18n-key-invalid"),
	I18N_TEMPLATE_INVALID("GSI_ERROR_SYSTEM_002", "gsi.error.system.i18n-template-invalid"),
	I18N_PLACEHOLDER_UNFILLED("GSI_ERROR_SYSTEM_003", "gsi.error.system.i18n-placeholder-unfilled"),
	UNEXPECTED_EXCEPTION("GSI_ERROR_SYSTEM_004", "gsi.error.system.unexpected-exception");

	private final String errorCode;
	private final String i18nKey;

}
