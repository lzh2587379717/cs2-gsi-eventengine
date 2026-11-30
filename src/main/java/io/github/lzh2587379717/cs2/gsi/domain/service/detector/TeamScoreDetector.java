/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.service.detector;

import io.github.lzh2587379717.cs2.gsi.domain.event.GsiEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.map.CtScoreEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.map.TScoreEvent;
import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import io.github.lzh2587379717.cs2.gsi.domain.model.Team;
import io.github.lzh2587379717.cs2.gsi.domain.service.ChangeDetector;

import java.util.ArrayList;
import java.util.List;

public class TeamScoreDetector implements ChangeDetector {

	@Override
	public List<GsiEvent> detect(GameState previous, GameState current) {
		if (current.getMap() == null || previous.getMap() == null) {
			return List.of();
		}

		List<GsiEvent> events = new ArrayList<>();

		Team previousCt = previous.getMap().getTeamCt();
		Team currentCt = current.getMap().getTeamCt();
		if (previousCt != null && currentCt != null) {
			int prevScore = previousCt.getScore();
			int currScore = currentCt.getScore();
			if (currScore != prevScore) {
				events.add(new CtScoreEvent(prevScore, currScore));
			}
		}

		Team previousT = previous.getMap().getTeamT();
		Team currentT = current.getMap().getTeamT();
		if (previousT != null && currentT != null) {
			int prevScore = previousT.getScore();
			int currScore = currentT.getScore();
			if (currScore != prevScore) {
				events.add(new TScoreEvent(prevScore, currScore));
			}
		}

		return events;
	}

}
