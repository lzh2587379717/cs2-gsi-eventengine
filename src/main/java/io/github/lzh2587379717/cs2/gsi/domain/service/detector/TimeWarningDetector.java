/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.service.detector;

import io.github.lzh2587379717.cs2.gsi.domain.enumeration.BombState;
import io.github.lzh2587379717.cs2.gsi.domain.enumeration.PhasePhase;
import io.github.lzh2587379717.cs2.gsi.domain.event.GsiEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.bomb.BombTimeWarningEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.round.RoundTimeWarningEvent;
import io.github.lzh2587379717.cs2.gsi.domain.model.Bomb;
import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import io.github.lzh2587379717.cs2.gsi.domain.model.Phase;
import io.github.lzh2587379717.cs2.gsi.domain.service.ChangeDetector;

import java.util.ArrayList;
import java.util.List;

public class TimeWarningDetector implements ChangeDetector {

	private static final float ROUND_WARNING_THRESHOLD = 30f;
	private static final float BOMB_WARNING_THRESHOLD = 10f;

	@Override
	public List<GsiEvent> detect(GameState previous, GameState current) {
		List<GsiEvent> events = new ArrayList<>();

		Phase currentCountdown = current.getPhaseCountdowns();
		if (currentCountdown != null && currentCountdown.getPhase() == PhasePhase.LIVE) {
			Phase previousCountdown = previous.getPhaseCountdowns();
			float prevSeconds = previousCountdown == null ? Float.NaN
					: parseSeconds(previousCountdown.getPhaseEndsIn());
			float currSeconds = parseSeconds(currentCountdown.getPhaseEndsIn());
			if (entersWarningWindow(prevSeconds, currSeconds, ROUND_WARNING_THRESHOLD)) {
				events.add(new RoundTimeWarningEvent((int) currSeconds));
			}
		}

		Bomb currentBomb = current.getBomb();
		if (currentBomb != null && isBombTicking(currentBomb)) {
			Bomb previousBomb = previous.getBomb();
			float prevSeconds = previousBomb == null ? Float.NaN
					: parseSeconds(previousBomb.getCountdown());
			float currSeconds = parseSeconds(currentBomb.getCountdown());
			if (entersWarningWindow(prevSeconds, currSeconds, BOMB_WARNING_THRESHOLD)) {
				events.add(new BombTimeWarningEvent((int) currSeconds));
			}
		}

		return events;
	}

	private boolean entersWarningWindow(float previousSeconds, float currentSeconds, float threshold) {
		if (Float.isNaN(currentSeconds) || currentSeconds <= 0 || currentSeconds > threshold) {
			return false;
		}
		return Float.isNaN(previousSeconds) || previousSeconds <= 0 || previousSeconds > threshold;
	}

	private boolean isBombTicking(Bomb bomb) {
		BombState state = bomb.getState();
		return state == BombState.PLANTED || state == BombState.DEFUSING;
	}

	private float parseSeconds(String value) {
		try {
			return Float.parseFloat(value);
		} catch (NumberFormatException | NullPointerException e) {
			return Float.NaN;
		}
	}

}
