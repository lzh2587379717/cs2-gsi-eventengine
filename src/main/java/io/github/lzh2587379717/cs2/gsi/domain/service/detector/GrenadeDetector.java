/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.service.detector;

import io.github.lzh2587379717.cs2.gsi.domain.enumeration.GrenadeType;
import io.github.lzh2587379717.cs2.gsi.domain.event.GsiEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.grenade.*;
import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import io.github.lzh2587379717.cs2.gsi.domain.model.Grenade;
import io.github.lzh2587379717.cs2.gsi.domain.service.ChangeDetector;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GrenadeDetector implements ChangeDetector {

	@Override
	public List<GsiEvent> detect(GameState previous, GameState current) {
		Map<String, Grenade> currGrenades = current.getGrenades();
		Map<String, Grenade> prevGrenades = previous.getGrenades();
		if (currGrenades == null) {
			currGrenades = Map.of();
		}
		if (prevGrenades == null) {
			prevGrenades = Map.of();
		}

		List<GsiEvent> events = new ArrayList<>();
		for (String grenadeId : currGrenades.keySet()) {
			Grenade grenade = currGrenades.get(grenadeId);
			if (grenade == null || prevGrenades.containsKey(grenadeId)) {
				continue;
			}
			String owner = grenade.getOwner();
			GrenadeType type = grenade.getType();
			if (owner == null || type == null) {
				continue;
			}
			events.add(detectDeployEvent(owner, grenadeId, type));
		}

		for (String grenadeId : prevGrenades.keySet()) {
			Grenade grenade = prevGrenades.get(grenadeId);
			if (grenade == null || currGrenades.containsKey(grenadeId)) {
				continue;
			}
			String owner = grenade.getOwner();
			GrenadeType type = grenade.getType();
			if (owner == null || type == null) {
				continue;
			}
			events.addAll(detectDetonateEvents(owner, grenadeId, type));
		}

		return events;
	}

	private GsiEvent detectDeployEvent(String owner, String grenadeId, GrenadeType type) {
		return switch (type) {
			case FLASHBANG -> new FlashbangThrowEvent(owner, grenadeId);
			case SMOKE -> new SmokeGrenadeThrowEvent(owner, grenadeId);
			case FRAG -> new FragGrenadeThrowEvent(owner, grenadeId);
			case DECOY -> new DecoyGrenadeThrowEvent(owner, grenadeId);
			case FIREBOMB -> new FirebombGrenadeThrowEvent(owner, grenadeId);
			case INFERNO -> new InfernoSpreadEvent(owner, grenadeId);
		};
	}

	private List<GsiEvent> detectDetonateEvents(String owner, String grenadeId, GrenadeType type) {
		return switch (type) {
			case FLASHBANG -> List.of(new FlashbangDetonateEvent(owner, grenadeId));
			case SMOKE -> List.of(new SmokeGrenadeDetonateEvent(owner, grenadeId));
			case FRAG -> List.of(new FragGrenadeDetonateEvent(owner, grenadeId));
			case DECOY -> List.of(new DecoyGrenadeDetonateEvent(owner, grenadeId));
			case FIREBOMB -> List.of(new FirebombDetonateEvent(owner, grenadeId));
			case INFERNO -> List.of();
		};
	}

}
