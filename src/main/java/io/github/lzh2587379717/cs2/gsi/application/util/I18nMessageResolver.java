/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.util;

import io.github.lzh2587379717.cs2.gsi.domain.exception.GsiException;
import io.github.lzh2587379717.cs2.gsi.domain.exception.SystemErrorEntry;
import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.Objects;

@Component
public class I18nMessageResolver {

	private static final Object[] EMPTY_ARGS = new Object[0];

	private final MessageSource messageSource;

	public I18nMessageResolver(MessageSource messageSource) {
		this.messageSource = Objects.requireNonNull(messageSource, "messageSource must not be null");
	}

	public String resolve(String messageKey, Object... args) {
		if (!StringUtils.hasText(messageKey)) {
			throw GsiException.builder(SystemErrorEntry.I18N_KEY_INVALID)
					.args(messageKey)
					.build();
		}

		Locale locale = LocaleContextHolder.getLocale();
		String pattern = lookupPattern(messageKey, locale);
		MessageFormat messageFormat = createMessageFormat(messageKey, pattern, locale);

		Object[] renderArgs = args != null ? args : EMPTY_ARGS;
		int requiredCount = messageFormat.getFormatsByArgumentIndex().length;
		if (requiredCount > renderArgs.length) {
			throw GsiException.builder(SystemErrorEntry.I18N_PLACEHOLDER_UNFILLED)
					.args(messageKey, renderArgs.length, requiredCount)
					.build();
		}

		return messageFormat.format(renderArgs);
	}

	private String lookupPattern(String messageKey, Locale locale) {
		try {
			return messageSource.getMessage(messageKey, null, locale);
		} catch (NoSuchMessageException e) {
			throw GsiException.builder(SystemErrorEntry.I18N_KEY_NOT_CONFIGURED)
					.args(messageKey)
					.cause(e)
					.build();
		}
	}

	private MessageFormat createMessageFormat(String messageKey, String pattern, Locale locale) {
		try {
			return new MessageFormat(pattern, locale);
		} catch (IllegalArgumentException e) {
			throw GsiException.builder(SystemErrorEntry.I18N_TEMPLATE_INVALID)
					.args(messageKey)
					.cause(e)
					.build();
		}
	}

}
