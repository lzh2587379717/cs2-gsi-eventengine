/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Map;

@Data
@EqualsAndHashCode(callSuper = true)
public class PlayerDTO extends PlayerBaseDTO {

	@JsonProperty("match_stats")
	private PlayerMatchStatsDTO matchStats;

	private Map<String, WeaponDTO> weapons;

}
