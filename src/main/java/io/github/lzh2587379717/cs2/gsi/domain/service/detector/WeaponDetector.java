/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.service.detector;

import io.github.lzh2587379717.cs2.gsi.domain.enumeration.WeaponState;
import io.github.lzh2587379717.cs2.gsi.domain.event.GsiEvent;
import io.github.lzh2587379717.cs2.gsi.domain.event.weapon.*;
import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import io.github.lzh2587379717.cs2.gsi.domain.model.Player;
import io.github.lzh2587379717.cs2.gsi.domain.model.Weapon;
import io.github.lzh2587379717.cs2.gsi.domain.service.ChangeDetector;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class WeaponDetector implements ChangeDetector {

	@Override
	public List<GsiEvent> detect(GameState previous, GameState current) {
		Map<String, Player> currentPlayers = current.getAllPlayers();
		Map<String, Player> previousPlayers = previous.getAllPlayers();
		if (currentPlayers == null || previousPlayers == null) {
			return List.of();
		}

		List<GsiEvent> events = new ArrayList<>();
		for (String steamId : currentPlayers.keySet()) {
			Player currPlayer = currentPlayers.get(steamId);
			Player prevPlayer = previousPlayers.get(steamId);
			if (prevPlayer == null || currPlayer == null) {
				continue;
			}
			Map<String, Weapon> currWeapons = currPlayer.getWeapons();
			Map<String, Weapon> prevWeapons = prevPlayer.getWeapons();
			if (currWeapons == null || prevWeapons == null) {
				continue;
			}

			detectWeaponChanges(steamId, prevWeapons, currWeapons, events);
		}
		return events;
	}

	private void detectWeaponChanges(String steamId, Map<String, Weapon> previous,
									 Map<String, Weapon> current, List<GsiEvent> events) {
		for (String weaponId : current.keySet()) {
			Weapon cw = current.get(weaponId);
			Weapon pw = previous.get(weaponId);
			if (cw == null) {
				continue;
			}
			String weaponName = cw.getName();

			if (pw == null) {
				events.add(new WeaponAcquiredEvent(steamId, weaponName));
				continue;
			}

			detectStateChanges(steamId, weaponName, pw, cw, events);
			detectAmmoChanges(steamId, weaponName, pw, cw, events);
		}

		for (String weaponId : previous.keySet()) {
			if (!current.containsKey(weaponId)) {
				Weapon pw = previous.get(weaponId);
				if (pw != null) {
					events.add(new WeaponLostEvent(steamId, pw.getName()));
				}
			}
		}
	}

	private void detectStateChanges(String steamId, String weaponName, Weapon pw, Weapon cw,
									List<GsiEvent> events) {
		if (pw.getState() == cw.getState()) {
			return;
		}
		if (cw.getState() == WeaponState.RELOADING) {
			events.add(new WeaponReloadStartEvent(steamId, weaponName));
		}
		if (pw.getState() == WeaponState.RELOADING) {
			events.add(new WeaponReloadEndEvent(steamId, weaponName));
		}
		if (pw.getState() == WeaponState.HOLSTERED && cw.getState() == WeaponState.ACTIVE) {
			events.add(new WeaponSwitchEvent(steamId, weaponName));
		}
	}

	private void detectAmmoChanges(String steamId, String weaponName, Weapon pw, Weapon cw,
								   List<GsiEvent> events) {
		if (!Objects.equals(pw.getAmmoClip(), cw.getAmmoClip())) {
			events.add(new AmmoClipChangeEvent(steamId, weaponName, pw.getAmmoClip(), cw.getAmmoClip()));
		}
		if (!Objects.equals(pw.getAmmoReserve(), cw.getAmmoReserve())) {
			events.add(new AmmoReserveChangeEvent(steamId, weaponName, pw.getAmmoReserve(), cw.getAmmoReserve()));
		}
	}

}
