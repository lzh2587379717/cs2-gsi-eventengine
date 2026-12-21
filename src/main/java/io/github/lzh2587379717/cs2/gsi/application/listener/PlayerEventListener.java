/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.application.listener;

import io.github.lzh2587379717.cs2.gsi.application.util.I18nMessageResolver;
import io.github.lzh2587379717.cs2.gsi.domain.event.player.*;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class PlayerEventListener extends AbstractGsiEventListener {

	public PlayerEventListener(I18nMessageResolver messageResolver) {
		super(messageResolver);
	}

	@EventListener
	public void onPlayerConnect(PlayerConnectEvent event) {
		logInfo("gsi.listener.player.connect", event.getSteamId(), event.getId());
	}

	@EventListener
	public void onPlayerDisconnect(PlayerDisconnectEvent event) {
		logInfo("gsi.listener.player.disconnect", event.getSteamId(), event.getId());
	}

	@EventListener
	public void onPlayerTeamChange(PlayerTeamChangeEvent event) {
		logInfo("gsi.listener.player.team-change",
				event.getSteamId(),
				event.getPreviousTeam(),
				event.getCurrentTeam(),
				event.getId()
		);
	}

	@EventListener
	public void onPlayerKill(PlayerKillEvent event) {
		logInfo("gsi.listener.player.kill", event.getSteamId(), event.getId());
	}

	@EventListener
	public void onPlayerHeadshot(PlayerHeadshotEvent event) {
		logInfo("gsi.listener.player.headshot", event.getSteamId(), event.getId());
	}

	@EventListener
	public void onPlayerDeath(PlayerDeathEvent event) {
		logInfo("gsi.listener.player.death", event.getSteamId(), event.getId());
	}

	@EventListener
	public void onPlayerHurt(PlayerHurtEvent event) {
		logInfo("gsi.listener.player.hurt", event.getSteamId(), event.getId());
	}

	@EventListener
	public void onPlayerHealthChange(PlayerHealthChangeEvent event) {
		logInfo("gsi.listener.player.health-change",
				event.getSteamId(),
				event.getPreviousHealth(),
				event.getCurrentHealth(),
				event.getId()
		);
	}

	@EventListener
	public void onPlayerArmorChange(PlayerArmorChangeEvent event) {
		logInfo("gsi.listener.player.armor-change",
				event.getSteamId(),
				event.getPreviousArmor(),
				event.getCurrentArmor(),
				event.getId()
		);
	}

	@EventListener
	public void onPlayerHelmetChange(PlayerHelmetChangeEvent event) {
		logInfo("gsi.listener.player.helmet-change",
				event.getSteamId(),
				event.isPreviousHelmet(),
				event.isCurrentHelmet(),
				event.getId()
		);
	}

	@EventListener
	public void onPlayerMoneyChange(PlayerMoneyChangeEvent event) {
		logInfo("gsi.listener.player.money-change",
				event.getSteamId(),
				event.getPreviousMoney(),
				event.getCurrentMoney(),
				event.getId()
		);
	}

	@EventListener
	public void onPlayerRoundKillsChange(PlayerRoundKillsChangeEvent event) {
		logInfo("gsi.listener.player.round-kills-change",
				event.getSteamId(),
				event.getPreviousKills(),
				event.getCurrentKills(),
				event.getId()
		);
	}

	@EventListener
	public void onPlayerHeal(PlayerHealEvent event) {
		logInfo("gsi.listener.player.heal", event.getSteamId(), event.getId());
	}

	@EventListener
	public void onPlayerBurning(PlayerBurningEvent event) {
		logInfo("gsi.listener.player.burning", event.getSteamId(), event.getId());
	}

	@EventListener
	public void onPlayerFlashed(PlayerFlashedEvent event) {
		logInfo("gsi.listener.player.flashed", event.getSteamId(), event.getId());
	}

	@EventListener
	public void onPlayerSmoked(PlayerSmokedEvent event) {
		logInfo("gsi.listener.player.smoked", event.getSteamId(), event.getId());
	}

	@EventListener
	public void onMvp(MvpEvent event) {
		logInfo("gsi.listener.player.mvp", event.getSteamId(), event.getId());
	}

}
