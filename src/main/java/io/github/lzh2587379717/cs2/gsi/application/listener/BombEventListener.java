/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.listener;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import io.github.lzh2587379717.cs2.gsi.domain.event.bomb.*;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class BombEventListener extends AbstractGsiEventListener {

	public BombEventListener(I18nMessageResolver messageResolver) {
		super(messageResolver);
	}

	@EventListener
	public void onBombPickup(BombPickupEvent event) {
		logInfo("gsi.listener.bomb.pickup", event.getId());
	}

	@EventListener
	public void onBombDropped(BombDroppedEvent event) {
		logInfo("gsi.listener.bomb.dropped", event.getId());
	}

	@EventListener
	public void onBombStateChange(BombStateChangeEvent event) {
		logInfo("gsi.listener.bomb.state-change", event.getPreviousState(), event.getCurrentState(), event.getId());
	}

	@EventListener
	public void onBombPlantStart(BombPlantStartEvent event) {
		logInfo("gsi.listener.bomb.plant-start", event.getId());
	}

	@EventListener
	public void onBombPlantStop(BombPlantStopEvent event) {
		logInfo("gsi.listener.bomb.plant-stop", event.getId());
	}

	@EventListener
	public void onBombPlanted(BombPlantedEvent event) {
		logInfo("gsi.listener.bomb.planted", event.getId());
	}

	@EventListener
	public void onBombTimeWarning(BombTimeWarningEvent event) {
		logInfo("gsi.listener.bomb.time-warning", event.getRemainingSeconds(), event.getId());
	}

	@EventListener
	public void onBombDefuseStart(BombDefuseStartEvent event) {
		logInfo("gsi.listener.bomb.defuse-start", event.getId());
	}

	@EventListener
	public void onBombDefuseStop(BombDefuseStopEvent event) {
		logInfo("gsi.listener.bomb.defuse-stop", event.getId());
	}

	@EventListener
	public void onBombDefused(BombDefusedEvent event) {
		logInfo("gsi.listener.bomb.defused", event.getId());
	}

	@EventListener
	public void onBombExploded(BombExplodedEvent event) {
		logInfo("gsi.listener.bomb.exploded", event.getId());
	}

}
