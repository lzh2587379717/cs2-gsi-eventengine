/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter;

import io.github.lzh2587379717.cs2.gsi.application.service.GsiService;
import io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.dto.GameStateDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class GsiController {

	private final GsiService gsiService;

	public GsiController(GsiService gsiService) {
		this.gsiService = Objects.requireNonNull(gsiService, "gsiService must not be null");
	}

	@PostMapping
	public ResponseEntity<Void> handleGsiData(@RequestBody GameStateDTO dto) {
		gsiService.applyGameState(dto);
		return ResponseEntity.ok().build();
	}

}
