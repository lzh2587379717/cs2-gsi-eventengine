/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
public class GameStateDTO {

	private ProviderDTO provider;
	private AuthDTO auth;

	private MapDTO map;
	private RoundDTO round;

	@JsonProperty("phase_countdowns")
	private PhaseDTO phaseCountdowns;

	private PlayerObservedDTO player;
	private BombDTO bomb;

	@JsonProperty("allplayers")
	private Map<String, PlayerDTO> allPlayers;

	private Map<String, GrenadeDTO> grenades;

	private Map<String, Object> previously;

}
