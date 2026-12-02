/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.service.detector;

import io.github.lzh2587379717.cs2.gsi.domain.enumeration.PhasePhase;
import io.github.lzh2587379717.cs2.gsi.domain.event.GsiEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.phase.*;
import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import io.github.lzh2587379717.cs2.gsi.domain.service.ChangeDetector;

import java.util.ArrayList;
import java.util.List;

public class PhaseCountdownDetector implements ChangeDetector {

	@Override
	public List<GsiEvent> detect(GameState previous, GameState current) {
		if (current.getPhaseCountdowns() == null || previous.getPhaseCountdowns() == null) {
			return List.of();
		}

		PhasePhase prev = previous.getPhaseCountdowns().getPhase();
		PhasePhase curr = current.getPhaseCountdowns().getPhase();
		if (prev == null || curr == null || prev == curr) {
			return List.of();
		}

		List<GsiEvent> events = new ArrayList<>();
		events.add(new PhaseCountdownChangeEvent(prev, curr));
		events.addAll(detectPhaseStart(curr));
		events.addAll(detectPhaseEnd(prev));

		return events;
	}

	private List<GsiEvent> detectPhaseStart(PhasePhase curr) {
		return switch (curr) {
			case BOMB -> List.of(new BombPhaseStartEvent());
			case DEFUSE -> List.of(new DefusePhaseStartEvent());
			case WARMUP -> List.of(new WarmupPhaseStartEvent());
			case TIMEOUT_CT -> List.of(new TimeoutCtStartEvent());
			case TIMEOUT_T -> List.of(new TimeoutTStartEvent());
			case PAUSED -> List.of(new PauseStartEvent());
			default -> List.of();
		};
	}

	private List<GsiEvent> detectPhaseEnd(PhasePhase prev) {
		List<GsiEvent> events = new ArrayList<>();
		if (prev == PhasePhase.TIMEOUT_CT || prev == PhasePhase.TIMEOUT_T) {
			events.add(new TimeoutEndEvent());
		}
		if (prev == PhasePhase.PAUSED) {
			events.add(new PauseEndEvent());
		}
		return events;
	}

}
