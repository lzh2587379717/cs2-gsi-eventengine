/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class WeaponDTO {

	private String name;
	private String paintkit;
	private String type;
	private String state;

	@JsonProperty("ammo_clip")
	private Integer ammoClip;

	@JsonProperty("ammo_clip_max")
	private Integer ammoClipMax;

	@JsonProperty("ammo_reserve")
	private Integer ammoReserve;

}
