/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter;

import org.mapstruct.MapperConfig;
import org.mapstruct.MappingConstants;

@MapperConfig(
		componentModel = MappingConstants.ComponentModel.SPRING,
		uses = EnumConverter.class
)
interface GsiMapperConfig {

}
