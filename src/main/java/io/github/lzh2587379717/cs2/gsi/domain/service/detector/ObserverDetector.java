/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.service.detector;

import io.github.lzh2587379717.cs2.gsi.domain.event.GsiEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.observer.PlayerActivityChangeEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.observer.SpectateTargetChangeEvent;
import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import io.github.lzh2587379717.cs2.gsi.domain.model.PlayerObserved;
import io.github.lzh2587379717.cs2.gsi.domain.service.ChangeDetector;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ObserverDetector implements ChangeDetector {

	@Override
	public List<GsiEvent> detect(GameState previous, GameState current) {
		PlayerObserved curr = current.getPlayer();
		if (curr == null) {
			return List.of();
		}

		PlayerObserved prev = previous.getPlayer();
		if (prev == null) {
			prev = new PlayerObserved();
		}

		List<GsiEvent> events = new ArrayList<>();
		if (prev.getActivity() != curr.getActivity()) {
			events.add(new PlayerActivityChangeEvent(prev.getActivity(), curr.getActivity()));
		}
		if (!Objects.equals(prev.getSpectarget(), curr.getSpectarget())) {
			events.add(new SpectateTargetChangeEvent(prev.getSpectarget(), curr.getSpectarget()));
		}
		return events;
	}

}
