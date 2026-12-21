/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.listener;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import io.github.lzh2587379717.cs2.gsi.domain.event.grenade.*;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class GrenadeEventListener extends AbstractGsiEventListener {

	public GrenadeEventListener(I18nMessageResolver messageResolver) {
		super(messageResolver);
	}

	@EventListener
	public void onFragGrenadeThrow(FragGrenadeThrowEvent event) {
		logInfo("gsi.listener.grenade.frag-throw", event.getOwner(), event.getGrenadeId(), event.getId());
	}

	@EventListener
	public void onFragGrenadeDetonate(FragGrenadeDetonateEvent event) {
		logInfo("gsi.listener.grenade.frag-detonate", event.getOwner(), event.getGrenadeId(), event.getId());
	}

	@EventListener
	public void onSmokeGrenadeThrow(SmokeGrenadeThrowEvent event) {
		logInfo("gsi.listener.grenade.smoke-throw", event.getOwner(), event.getGrenadeId(), event.getId());
	}

	@EventListener
	public void onSmokeGrenadeDetonate(SmokeGrenadeDetonateEvent event) {
		logInfo("gsi.listener.grenade.smoke-detonate", event.getOwner(), event.getGrenadeId(), event.getId());
	}

	@EventListener
	public void onFlashbangThrow(FlashbangThrowEvent event) {
		logInfo("gsi.listener.grenade.flashbang-throw", event.getOwner(), event.getGrenadeId(), event.getId());
	}

	@EventListener
	public void onFlashbangDetonate(FlashbangDetonateEvent event) {
		logInfo("gsi.listener.grenade.flashbang-detonate", event.getOwner(), event.getGrenadeId(), event.getId());
	}

	@EventListener
	public void onDecoyGrenadeThrow(DecoyGrenadeThrowEvent event) {
		logInfo("gsi.listener.grenade.decoy-throw", event.getOwner(), event.getGrenadeId(), event.getId());
	}

	@EventListener
	public void onDecoyGrenadeDetonate(DecoyGrenadeDetonateEvent event) {
		logInfo("gsi.listener.grenade.decoy-detonate", event.getOwner(), event.getGrenadeId(), event.getId());
	}

	@EventListener
	public void onFirebombGrenadeThrow(FirebombGrenadeThrowEvent event) {
		logInfo("gsi.listener.grenade.firebomb-throw", event.getOwner(), event.getGrenadeId(), event.getId());
	}

	@EventListener
	public void onFirebombDetonate(FirebombDetonateEvent event) {
		logInfo("gsi.listener.grenade.firebomb-detonate", event.getOwner(), event.getGrenadeId(), event.getId());
	}

	@EventListener
	public void onInfernoSpread(InfernoSpreadEvent event) {
		logInfo("gsi.listener.grenade.inferno-spread", event.getOwner(), event.getGrenadeId(), event.getId());
	}

}
