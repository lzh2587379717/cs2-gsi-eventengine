/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter;

import io.github.lzh2587379717.cs2.gsi.application.converter.DtoConverter;
import io.github.lzh2587379717.cs2.gsi.domain.model.Player;
import io.github.lzh2587379717.cs2.gsi.domain.model.PlayerObserved;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.PlayerDTO;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.PlayerObservedDTO;
import org.jspecify.annotations.Nullable;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.HashMap;
import java.util.Map;

@Mapper(config = GsiMapperConfig.class, uses = {PlayerStateConverter.class, WeaponConverter.class})
public interface PlayerConverter extends DtoConverter<PlayerDTO, Player> {

	@Override
	@Mapping(target = "weapons", qualifiedByName = "toWeaponMap")
	Player toDomain(PlayerDTO dto);

	@InheritConfiguration(name = "toDomain")
	@Nullable PlayerObserved toObserved(@Nullable PlayerObservedDTO dto);

	@Named("toPlayerMap")
	default Map<String, Player> toPlayerMap(@Nullable Map<String, PlayerDTO> dto) {
		if (dto == null) {
			return Map.of();
		}
		Map<String, Player> players = new HashMap<>(dto.size());
		for (Map.Entry<String, PlayerDTO> entry : dto.entrySet()) {
			players.put(entry.getKey(), toDomain(entry.getValue()));
		}
		return players;
	}

}
