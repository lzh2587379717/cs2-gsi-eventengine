/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.service.detector;

import io.github.lzh2587379717.cs2.gsi.domain.enumeration.RoundPhase;
import io.github.lzh2587379717.cs2.gsi.domain.event.GsiEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.player.*;
import io.github.lzh2587379717.cs2.gsi.domain.model.*;
import io.github.lzh2587379717.cs2.gsi.domain.service.ChangeDetector;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PlayerStateDetector implements ChangeDetector {

	@Override
	public List<GsiEvent> detect(GameState previous, GameState current) {
		Map<String, Player> currentPlayers = current.getAllPlayers();
		Map<String, Player> previousPlayers = previous.getAllPlayers();
		if (currentPlayers == null || previousPlayers == null) {
			return List.of();
		}

		List<GsiEvent> events = new ArrayList<>();
		boolean roundReset = isRoundReset(previous, current);
		detectPlayerChanges(previousPlayers, currentPlayers, roundReset, events);
		detectPlayerConnectDisconnect(previousPlayers, currentPlayers, events);
		return events;
	}

	private boolean isRoundReset(GameState previous, GameState current) {
		Round prevRound = previous.getRound();
		Round currRound = current.getRound();
		if (prevRound == null || currRound == null) {
			return false;
		}
		return prevRound.getPhase() == RoundPhase.OVER && currRound.getPhase() != RoundPhase.OVER;
	}

	private void detectPlayerChanges(Map<String, Player> previousPlayers,
									 Map<String, Player> currentPlayers,
									 boolean roundReset, List<GsiEvent> events) {
		for (String steamId : currentPlayers.keySet()) {
			Player currPlayer = currentPlayers.get(steamId);
			Player prevPlayer = previousPlayers.get(steamId);
			if (prevPlayer == null || currPlayer == null) {
				continue;
			}

			detectStateChanges(steamId, prevPlayer, currPlayer, roundReset, events);
			detectTeamChange(steamId, prevPlayer, currPlayer, events);
			detectMvp(steamId, prevPlayer, currPlayer, events);
		}
	}

	private void detectStateChanges(String steamId, Player prevPlayer, Player currPlayer,
									boolean roundReset, List<GsiEvent> events) {
		PlayerState ps = prevPlayer.getState();
		PlayerState cs = currPlayer.getState();
		if (ps == null || cs == null) {
			return;
		}

		if (cs.getHealth() != ps.getHealth()) {
			events.add(new PlayerHealthChangeEvent(steamId, ps.getHealth(), cs.getHealth()));
		}
		if (cs.getRoundKills() != ps.getRoundKills()) {
			events.add(new PlayerRoundKillsChangeEvent(steamId, ps.getRoundKills(), cs.getRoundKills()));
		}
		if (cs.getMoney() != ps.getMoney()) {
			events.add(new PlayerMoneyChangeEvent(steamId, ps.getMoney(), cs.getMoney()));
		}
		if (cs.getArmor() != ps.getArmor()) {
			events.add(new PlayerArmorChangeEvent(steamId, ps.getArmor(), cs.getArmor()));
		}
		if (cs.isHelmet() != ps.isHelmet()) {
			events.add(new PlayerHelmetChangeEvent(steamId, ps.isHelmet(), cs.isHelmet()));
		}

		if (roundReset) {
			return;
		}
		events.addAll(detectKillTransitions(steamId, ps, cs));
		events.addAll(detectHealthTransitions(steamId, ps, cs));
		events.addAll(detectStatusTransitions(steamId, ps, cs));
	}

	private List<GsiEvent> detectKillTransitions(String steamId, PlayerState ps, PlayerState cs) {
		List<GsiEvent> events = new ArrayList<>();
		if (cs.getRoundKills() > ps.getRoundKills()) {
			events.add(new PlayerKillEvent(steamId));
		}
		if (cs.getRoundKillhs() > ps.getRoundKillhs()) {
			events.add(new PlayerHeadshotEvent(steamId));
		}
		return events;
	}

	private List<GsiEvent> detectHealthTransitions(String steamId, PlayerState ps, PlayerState cs) {
		List<GsiEvent> events = new ArrayList<>();
		if (cs.getHealth() < ps.getHealth()) {
			events.add(new PlayerHurtEvent(steamId));
		}
		if (ps.getHealth() > 0 && cs.getHealth() <= 0) {
			events.add(new PlayerDeathEvent(steamId));
		}
		if (cs.getHealth() > ps.getHealth() && ps.getHealth() > 0) {
			events.add(new PlayerHealEvent(steamId));
		}
		return events;
	}

	private List<GsiEvent> detectStatusTransitions(String steamId, PlayerState ps, PlayerState cs) {
		List<GsiEvent> events = new ArrayList<>();
		if (ps.getFlashed() == 0 && cs.getFlashed() > 0) {
			events.add(new PlayerFlashedEvent(steamId));
		}
		if (ps.getBurning() == 0 && cs.getBurning() > 0) {
			events.add(new PlayerBurningEvent(steamId));
		}
		if (ps.getSmoked() == 0 && cs.getSmoked() > 0) {
			events.add(new PlayerSmokedEvent(steamId));
		}
		return events;
	}

	private void detectTeamChange(String steamId, Player prevPlayer, Player currPlayer, List<GsiEvent> events) {
		if (prevPlayer.getTeam() != currPlayer.getTeam()) {
			events.add(new PlayerTeamChangeEvent(steamId, prevPlayer.getTeam(), currPlayer.getTeam()));
		}
	}

	private void detectMvp(String steamId, Player prevPlayer, Player currPlayer, List<GsiEvent> events) {
		PlayerMatchStats ps = prevPlayer.getMatchStats();
		PlayerMatchStats cs = currPlayer.getMatchStats();
		if (ps == null || cs == null) {
			return;
		}
		if (cs.getMvps() > ps.getMvps()) {
			events.add(new MvpEvent(steamId));
		}
	}

	private void detectPlayerConnectDisconnect(Map<String, Player> previousPlayers,
											   Map<String, Player> currentPlayers, List<GsiEvent> events) {
		for (String steamId : currentPlayers.keySet()) {
			if (!previousPlayers.containsKey(steamId)) {
				events.add(new PlayerConnectEvent(steamId));
			}
		}
		for (String steamId : previousPlayers.keySet()) {
			if (!currentPlayers.containsKey(steamId)) {
				events.add(new PlayerDisconnectEvent(steamId));
			}
		}
	}

}
