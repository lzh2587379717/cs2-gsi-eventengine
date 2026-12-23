/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.service;

import io.github.lzh2587379717.cs2.gsi.domain.exception.GameStateErrorEntry;
import io.github.lzh2587379717.cs2.gsi.domain.exception.GsiException;
import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter.GameStateConverter;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.GameStateDTO;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class GsiService {

	private final GsiStateService gsiStateService;
	private final GsiEventPublisher eventPublisher;
	private final GameStateConverter converter;
	private final GsiTokenValidator tokenValidator;

	public GsiService(GsiStateService gsiStateService,
					  GsiEventPublisher eventPublisher,
					  GameStateConverter converter,
					  GsiTokenValidator tokenValidator) {
		this.gsiStateService = Objects.requireNonNull(gsiStateService, "gsiStateService must not be null");
		this.eventPublisher = Objects.requireNonNull(eventPublisher, "eventPublisher must not be null");
		this.converter = Objects.requireNonNull(converter, "converter must not be null");
		this.tokenValidator = Objects.requireNonNull(tokenValidator, "tokenValidator must not be null");
	}

	public void applyGameState(GameStateDTO dto) {
		tokenValidator.validate(dto.getAuth());
		GameState currentState;
		try {
			currentState = converter.toDomain(dto);
		} catch (RuntimeException e) {
			throw GsiException.builder(GameStateErrorEntry.GAME_STATE_CONVERT_ERROR)
					.cause(e)
					.build();
		}
		GameState previousState = gsiStateService.getCurrentState();
		eventPublisher.publishChanges(previousState, currentState);
		gsiStateService.updateCurrentState(currentState);
	}

}
