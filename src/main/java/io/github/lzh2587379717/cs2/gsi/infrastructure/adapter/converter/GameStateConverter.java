/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter;

import io.github.lzh2587379717.cs2.gsi.application.converter.DtoConverter;
import io.github.lzh2587379717.cs2.gsi.domain.model.GameState;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.GameStateDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = GsiMapperConfig.class,
		uses = {
				ProviderConverter.class,
				AuthConverter.class,
				MapConverter.class,
				RoundConverter.class,
				PhaseConverter.class,
				PlayerConverter.class,
				BombConverter.class,
				GrenadeConverter.class
		})
public interface GameStateConverter extends DtoConverter<GameStateDTO, GameState> {

	@Override
	@Mapping(target = "allPlayers", qualifiedByName = "toPlayerMap")
	@Mapping(target = "grenades", qualifiedByName = "toGrenadeMap")
	GameState toDomain(GameStateDTO dto);

}
