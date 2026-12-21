/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.listener;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

abstract class AbstractGsiEventListener {

	private final Logger log = LoggerFactory.getLogger(getClass());
	private final I18nMessageResolver messageResolver;

	protected AbstractGsiEventListener(I18nMessageResolver messageResolver) {
		this.messageResolver = Objects.requireNonNull(messageResolver, "messageResolver must not be null");
	}

	protected void logInfo(String messageKey, Object... args) {
		log.info(messageResolver.resolve(messageKey, args));
	}

}
