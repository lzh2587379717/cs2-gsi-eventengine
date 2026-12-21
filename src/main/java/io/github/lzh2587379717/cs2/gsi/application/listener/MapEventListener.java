/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.listener;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import io.github.lzh2587379717.cs2.gsi.domain.event.map.*;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class MapEventListener extends AbstractGsiEventListener {

	public MapEventListener(I18nMessageResolver messageResolver) {
		super(messageResolver);
	}

	@EventListener
	public void onMatchStart(MatchStartEvent event) {
		logInfo("gsi.listener.map.match-start", event.getId());
	}

	@EventListener
	public void onMatchEnd(MatchEndEvent event) {
		logInfo("gsi.listener.map.match-end", event.getId());
	}

	@EventListener
	public void onMapPhaseChange(MapPhaseChangeEvent event) {
		logInfo("gsi.listener.map.phase-change", event.getPreviousPhase(), event.getCurrentPhase(), event.getId());
	}

	@EventListener
	public void onWarmupStart(WarmupStartEvent event) {
		logInfo("gsi.listener.map.warmup-start", event.getId());
	}

	@EventListener
	public void onIntermissionStart(IntermissionStartEvent event) {
		logInfo("gsi.listener.map.intermission-start", event.getId());
	}

	@EventListener
	public void onIntermissionEnd(IntermissionEndEvent event) {
		logInfo("gsi.listener.map.intermission-end", event.getId());
	}

	@EventListener
	public void onCtScore(CtScoreEvent event) {
		logInfo("gsi.listener.map.ct-score", event.getPreviousScore(), event.getCurrentScore(), event.getId());
	}

	@EventListener
	public void onTScore(TScoreEvent event) {
		logInfo("gsi.listener.map.t-score", event.getPreviousScore(), event.getCurrentScore(), event.getId());
	}

}
