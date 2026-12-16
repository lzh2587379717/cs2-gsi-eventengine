/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.service;

import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class GsiStateService {

	private @Nullable GameState currentState;

	public @Nullable GameState getCurrentState() {
		return currentState;
	}

	public void updateCurrentState(GameState state) {
		this.currentState = state;
	}

}
