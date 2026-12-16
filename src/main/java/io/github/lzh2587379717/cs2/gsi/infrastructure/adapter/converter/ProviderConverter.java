/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter;

import io.github.lzh2587379717.cs2.gsi.application.converter.DtoConverter;
import io.github.lzh2587379717.cs2.gsi.domain.model.Provider;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.ProviderDTO;
import org.mapstruct.Mapper;

@Mapper(config = GsiMapperConfig.class)
public interface ProviderConverter extends DtoConverter<ProviderDTO, Provider> {

	@Override
	Provider toDomain(ProviderDTO dto);

}
