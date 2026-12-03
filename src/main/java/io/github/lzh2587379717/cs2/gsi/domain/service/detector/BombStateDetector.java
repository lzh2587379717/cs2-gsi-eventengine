/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.service.detector;

import io.github.lzh2587379717.cs2.gsi.domain.enumeration.BombState;
import io.github.lzh2587379717.cs2.gsi.domain.event.GsiEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.bomb.*;
import io.github.lzh2587379717.cs2.gsi.domain.model.Bomb;
import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import io.github.lzh2587379717.cs2.gsi.domain.service.ChangeDetector;

import java.util.ArrayList;
import java.util.List;

public class BombStateDetector implements ChangeDetector {

	@Override
	public List<GsiEvent> detect(GameState previous, GameState current) {
		Bomb currentBomb = current.getBomb();
		Bomb previousBomb = previous.getBomb();
		if (currentBomb == null || previousBomb == null) {
			return List.of();
		}

		BombState prev = previousBomb.getState();
		BombState curr = currentBomb.getState();
		if (prev == null || curr == null || prev == curr) {
			return List.of();
		}

		List<GsiEvent> events = new ArrayList<>();
		events.add(new BombStateChangeEvent(prev, curr));
		events.addAll(detectTransition(prev, curr));
		return events;
	}

	private List<GsiEvent> detectTransition(BombState prev, BombState curr) {
		return switch (curr) {
			case PLANTING -> List.of(new BombPlantStartEvent());
			case PLANTED -> plantedEvents(prev);
			case DEFUSING -> List.of(new BombDefuseStartEvent());
			case DEFUSED -> List.of(new BombDefusedEvent());
			case EXPLODED -> List.of(new BombExplodedEvent());
			case DROPPED -> droppedEvents(prev);
			case CARRIED -> pickupEvents(prev);
		};
	}

	private List<GsiEvent> plantedEvents(BombState prev) {
		if (prev == BombState.PLANTING) {
			return List.of(new BombPlantedEvent());
		}
		if (prev == BombState.DEFUSING) {
			return List.of(new BombDefuseStopEvent());
		}
		return List.of();
	}

	private List<GsiEvent> droppedEvents(BombState prev) {
		if (prev == BombState.PLANTING) {
			return List.of(new BombPlantStopEvent(), new BombDroppedEvent());
		}
		return List.of(new BombDroppedEvent());
	}

	private List<GsiEvent> pickupEvents(BombState prev) {
		if (prev == BombState.DROPPED) {
			return List.of(new BombPickupEvent());
		}
		return List.of();
	}

}
