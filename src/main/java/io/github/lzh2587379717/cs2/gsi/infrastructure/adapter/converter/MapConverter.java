/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter;

import io.github.lzh2587379717.cs2.gsi.application.converter.DtoConverter;
import io.github.lzh2587379717.cs2.gsi.domain.enumeration.RoundOutcome;
import io.github.lzh2587379717.cs2.gsi.domain.model.Map;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.MapDTO;
import org.jspecify.annotations.Nullable;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.HashMap;

@Mapper(config = GsiMapperConfig.class, uses = TeamConverter.class)
public interface MapConverter extends DtoConverter<MapDTO, Map> {

	@Override
	@Mapping(target = "roundWins", qualifiedByName = "toRoundWins")
	Map toDomain(MapDTO dto);

	@Named("toRoundWins")
	default java.util.Map<String, RoundOutcome> toRoundWins(java.util.@Nullable Map<String, String> raw) {
		if (raw == null) {
			return java.util.Map.of();
		}
		java.util.Map<String, RoundOutcome> roundWins = new HashMap<>(raw.size());
		for (java.util.Map.Entry<String, String> entry : raw.entrySet()) {
			RoundOutcome outcome = EnumConverter.toRoundOutcome(entry.getValue());
			if (outcome != null) {
				roundWins.put(entry.getKey(), outcome);
			}
		}
		return roundWins;
	}

}
