/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter;

import io.github.lzh2587379717.cs2.gsi.domain.enumeration.GrenadeType;
import io.github.lzh2587379717.cs2.gsi.domain.model.*;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.GrenadeDTO;
import org.jspecify.annotations.Nullable;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.util.HashMap;
import java.util.Map;

@Mapper(config = GsiMapperConfig.class)
public interface GrenadeConverter {

	DecoyGrenade toDecoy(GrenadeDTO dto);

	SmokeGrenade toSmoke(GrenadeDTO dto);

	FragGrenade toFrag(GrenadeDTO dto);

	FirebombGrenade toFirebomb(GrenadeDTO dto);

	FlashbangGrenade toFlashbang(GrenadeDTO dto);

	InfernoGrenade toInferno(GrenadeDTO dto);

	@Named("toGrenadeMap")
	default Map<String, Grenade> toGrenadeMap(@Nullable Map<String, GrenadeDTO> dto) {
		if (dto == null) {
			return Map.of();
		}
		Map<String, Grenade> grenades = new HashMap<>(dto.size());
		for (Map.Entry<String, GrenadeDTO> entry : dto.entrySet()) {
			Grenade grenade = toGrenade(entry.getValue());
			if (grenade != null) {
				grenades.put(entry.getKey(), grenade);
			}
		}
		return grenades;
	}

	default @Nullable Grenade toGrenade(GrenadeDTO dto) {
		GrenadeType type = EnumConverter.toGrenadeType(dto.getType());
		if (type == null) {
			return null;
		}
		return switch (type) {
			case DECOY -> toDecoy(dto);
			case SMOKE -> toSmoke(dto);
			case FRAG -> toFrag(dto);
			case FIREBOMB -> toFirebomb(dto);
			case FLASHBANG -> toFlashbang(dto);
			case INFERNO -> toInferno(dto);
		};
	}

}
