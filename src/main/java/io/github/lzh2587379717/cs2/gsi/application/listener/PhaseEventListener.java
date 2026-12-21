/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.listener;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import io.github.lzh2587379717.cs2.gsi.domain.event.phase.*;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class PhaseEventListener extends AbstractGsiEventListener {

	public PhaseEventListener(I18nMessageResolver messageResolver) {
		super(messageResolver);
	}

	@EventListener
	public void onPhaseCountdownChange(PhaseCountdownChangeEvent event) {
		logInfo("gsi.listener.phase.countdown-change",
				event.getPreviousPhase(),
				event.getCurrentPhase(),
				event.getId()
		);
	}

	@EventListener
	public void onWarmupPhaseStart(WarmupPhaseStartEvent event) {
		logInfo("gsi.listener.phase.warmup-start", event.getId());
	}

	@EventListener
	public void onBombPhaseStart(BombPhaseStartEvent event) {
		logInfo("gsi.listener.phase.bomb-start", event.getId());
	}

	@EventListener
	public void onDefusePhaseStart(DefusePhaseStartEvent event) {
		logInfo("gsi.listener.phase.defuse-start", event.getId());
	}

	@EventListener
	public void onPauseStart(PauseStartEvent event) {
		logInfo("gsi.listener.phase.pause-start", event.getId());
	}

	@EventListener
	public void onPauseEnd(PauseEndEvent event) {
		logInfo("gsi.listener.phase.pause-end", event.getId());
	}

	@EventListener
	public void onTimeoutCtStart(TimeoutCtStartEvent event) {
		logInfo("gsi.listener.phase.timeout-ct-start", event.getId());
	}

	@EventListener
	public void onTimeoutTStart(TimeoutTStartEvent event) {
		logInfo("gsi.listener.phase.timeout-t-start", event.getId());
	}

	@EventListener
	public void onTimeoutEnd(TimeoutEndEvent event) {
		logInfo("gsi.listener.phase.timeout-end", event.getId());
	}

}
