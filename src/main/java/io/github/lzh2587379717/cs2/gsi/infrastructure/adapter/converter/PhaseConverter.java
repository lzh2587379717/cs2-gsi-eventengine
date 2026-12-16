/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter;

import io.github.lzh2587379717.cs2.gsi.application.converter.DtoConverter;
import io.github.lzh2587379717.cs2.gsi.domain.model.Phase;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.PhaseDTO;
import org.mapstruct.Mapper;

@Mapper(config = GsiMapperConfig.class)
public interface PhaseConverter extends DtoConverter<PhaseDTO, Phase> {

	@Override
	Phase toDomain(PhaseDTO dto);

}
