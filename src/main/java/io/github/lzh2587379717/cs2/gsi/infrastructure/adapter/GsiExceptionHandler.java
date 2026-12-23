/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import io.github.lzh2587379717.cs2.gsi.domain.exception.AuthenticationErrorEntry;
import io.github.lzh2587379717.cs2.gsi.domain.exception.ErrorEntry;
import io.github.lzh2587379717.cs2.gsi.domain.exception.GameStateErrorEntry;
import io.github.lzh2587379717.cs2.gsi.domain.exception.GsiException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

@Slf4j
@RestControllerAdvice
public class GsiExceptionHandler {

	private static final ResponseEntity<Void> EMPTY_OK_RESPONSE = ResponseEntity.ok().build();

	private final I18nMessageResolver messageResolver;

	public GsiExceptionHandler(I18nMessageResolver messageResolver) {
		this.messageResolver = Objects.requireNonNull(messageResolver, "messageResolver must not be null");
	}

	@ExceptionHandler(GsiException.class)
	public ResponseEntity<Void> handleGsiException(GsiException e) {
		log.error(resolveMessage(e.getErrorEntry(), e.getArgs()), e);
		if (e.getErrorEntry() instanceof AuthenticationErrorEntry) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}
		return EMPTY_OK_RESPONSE;
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Void> handleNotReadable(HttpMessageNotReadableException e) {
		log.warn(resolveMessage(
				GameStateErrorEntry.GAME_STATE_PAYLOAD_INVALID,
				e.getMostSpecificCause().getClass().getSimpleName()
		), e);
		return EMPTY_OK_RESPONSE;
	}

	private String resolveMessage(ErrorEntry entry, Object... args) {
		try {
			return messageResolver.resolve(entry.getI18nKey(), args);
		} catch (RuntimeException ex) {
			log.warn("Failed to resolve i18n message [{}]", entry.getI18nKey(), ex);
			return GsiException.defaultMessage(entry);
		}
	}

}
