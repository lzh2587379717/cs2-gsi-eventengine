/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto;

import lombok.Data;

@Data
public class PlayerMatchStatsDTO {

	private int kills;
	private int assists;
	private int deaths;
	private int mvps;
	private int score;

}
