/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.listener;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import io.github.lzh2587379717.cs2.gsi.domain.event.weapon.*;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class WeaponEventListener extends AbstractGsiEventListener {

	public WeaponEventListener(I18nMessageResolver messageResolver) {
		super(messageResolver);
	}

	@EventListener
	public void onWeaponAcquired(WeaponAcquiredEvent event) {
		logInfo("gsi.listener.weapon.acquired", event.getSteamId(), event.getWeaponName(), event.getId());
	}

	@EventListener
	public void onWeaponLost(WeaponLostEvent event) {
		logInfo("gsi.listener.weapon.lost", event.getSteamId(), event.getWeaponName(), event.getId());
	}

	@EventListener
	public void onWeaponSwitch(WeaponSwitchEvent event) {
		logInfo("gsi.listener.weapon.switch", event.getSteamId(), event.getWeaponName(), event.getId());
	}

	@EventListener
	public void onWeaponReloadStart(WeaponReloadStartEvent event) {
		logInfo("gsi.listener.weapon.reload-start", event.getSteamId(), event.getWeaponName(), event.getId());
	}

	@EventListener
	public void onWeaponReloadEnd(WeaponReloadEndEvent event) {
		logInfo("gsi.listener.weapon.reload-end", event.getSteamId(), event.getWeaponName(), event.getId());
	}

	@EventListener
	public void onAmmoClipChange(AmmoClipChangeEvent event) {
		logInfo("gsi.listener.weapon.ammo-clip-change",
				event.getSteamId(),
				event.getWeaponName(),
				event.getPreviousAmmoClip(),
				event.getCurrentAmmoClip(),
				event.getId()
		);
	}

	@EventListener
	public void onAmmoReserveChange(AmmoReserveChangeEvent event) {
		logInfo("gsi.listener.weapon.ammo-reserve-change",
				event.getSteamId(),
				event.getWeaponName(),
				event.getPreviousAmmoReserve(),
				event.getCurrentAmmoReserve(),
				event.getId()
		);
	}

}
