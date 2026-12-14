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
public class MapDTO {

	private String mode;
	private String name;
	private String phase;
	private int round;

	@JsonProperty("team_ct")
	private TeamDTO teamCt;

	@JsonProperty("team_t")
	private TeamDTO teamT;

	@JsonProperty("num_matches_to_win_series")
	private int numMatchesToWinSeries;

	@JsonProperty("current_spectators")
	private int currentSpectators;

	@JsonProperty("souvenirs_total")
	private int souvenirsTotal;

	@JsonProperty("round_wins")
	private Map<String, String> roundWins;

}
