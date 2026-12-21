/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.listener;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import io.github.lzh2587379717.cs2.gsi.domain.event.round.*;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class RoundEventListener extends AbstractGsiEventListener {

	public RoundEventListener(I18nMessageResolver messageResolver) {
		super(messageResolver);
	}

	@EventListener
	public void onFreezeTimeStart(FreezeTimeStartEvent event) {
		logInfo("gsi.listener.round.freeze-time-start", event.getId());
	}

	@EventListener
	public void onRoundStart(RoundStartEvent event) {
		logInfo("gsi.listener.round.start", event.getId());
	}

	@EventListener
	public void onRoundPhaseChange(RoundPhaseChangeEvent event) {
		logInfo("gsi.listener.round.phase-change", event.getPreviousPhase(), event.getCurrentPhase(), event.getId());
	}

	@EventListener
	public void onRoundTimeWarning(RoundTimeWarningEvent event) {
		logInfo("gsi.listener.round.time-warning", event.getRemainingSeconds(), event.getId());
	}

	@EventListener
	public void onRoundEnd(RoundEndEvent event) {
		logInfo("gsi.listener.round.end", event.getId());
	}

	@EventListener
	public void onCtWinDefuse(CtWinDefuseEvent event) {
		logInfo("gsi.listener.round.ct-win-defuse", event.getId());
	}

	@EventListener
	public void onCtWinElimination(CtWinEliminationEvent event) {
		logInfo("gsi.listener.round.ct-win-elimination", event.getId());
	}

	@EventListener
	public void onCtWinTime(CtWinTimeEvent event) {
		logInfo("gsi.listener.round.ct-win-time", event.getId());
	}

	@EventListener
	public void onTWinBomb(TWinBombEvent event) {
		logInfo("gsi.listener.round.t-win-bomb", event.getId());
	}

	@EventListener
	public void onTWinElimination(TWinEliminationEvent event) {
		logInfo("gsi.listener.round.t-win-elimination", event.getId());
	}

}
