/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.listener;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import io.github.lzh2587379717.cs2.gsi.domain.event.observer.PlayerActivityChangeEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.observer.SpectateTargetChangeEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ObserverEventListener extends AbstractGsiEventListener {

	public ObserverEventListener(I18nMessageResolver messageResolver) {
		super(messageResolver);
	}

	@EventListener
	public void onPlayerActivityChange(PlayerActivityChangeEvent event) {
		logInfo("gsi.listener.observer.activity-change",
				event.getPreviousActivity(),
				event.getCurrentActivity(),
				event.getId()
		);
	}

	@EventListener
	public void onSpectateTargetChange(SpectateTargetChangeEvent event) {
		logInfo("gsi.listener.observer.spectate-target-change",
				event.getPreviousTarget(),
				event.getCurrentTarget(),
				event.getId()
		);
	}

}
