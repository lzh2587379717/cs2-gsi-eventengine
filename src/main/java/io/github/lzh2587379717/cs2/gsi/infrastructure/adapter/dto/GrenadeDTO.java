/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto;

import lombok.Data;

import java.util.Map;

@Data
public class GrenadeDTO {

	private String owner;
	private String lifetime;
	private String type;
	private String position;
	private String velocity;
	private String effecttime;
	private Map<String, String> flames;

}
