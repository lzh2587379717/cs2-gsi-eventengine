/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter;

import io.github.lzh2587379717.cs2.gsi.application.converter.DtoConverter;
import io.github.lzh2587379717.cs2.gsi.domain.model.Weapon;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.WeaponDTO;
import org.jspecify.annotations.Nullable;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.util.HashMap;
import java.util.Map;

@Mapper(config = GsiMapperConfig.class)
public interface WeaponConverter extends DtoConverter<WeaponDTO, Weapon> {

	@Override
	Weapon toDomain(WeaponDTO dto);

	@Named("toWeaponMap")
	default Map<String, Weapon> toWeaponMap(@Nullable Map<String, WeaponDTO> dto) {
		if (dto == null) {
			return Map.of();
		}
		Map<String, Weapon> weapons = new HashMap<>(dto.size());
		for (Map.Entry<String, WeaponDTO> entry : dto.entrySet()) {
			weapons.put(entry.getKey(), toDomain(entry.getValue()));
		}
		return weapons;
	}

}
