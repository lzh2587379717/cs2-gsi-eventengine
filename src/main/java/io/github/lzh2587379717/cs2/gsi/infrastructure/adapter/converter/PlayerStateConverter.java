/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter;

import io.github.lzh2587379717.cs2.gsi.application.converter.DtoConverter;
import io.github.lzh2587379717.cs2.gsi.domain.model.PlayerMatchStats;
import io.github.lzh2587379717.cs2.gsi.domain.model.PlayerState;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.PlayerMatchStatsDTO;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.PlayerStateDTO;
import org.mapstruct.Mapper;

@Mapper(config = GsiMapperConfig.class)
public interface PlayerStateConverter extends DtoConverter<PlayerStateDTO, PlayerState> {

	@Override
	PlayerState toDomain(PlayerStateDTO dto);

	PlayerMatchStats toMatchStats(PlayerMatchStatsDTO dto);

}
