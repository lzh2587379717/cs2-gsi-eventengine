/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.config;

import io.github.lzh2587379717.cs2.gsi.domain.service.ChangeDetector;
import io.github.lzh2587379717.cs2.gsi.domain.service.GsiChangeDetector;
import io.github.lzh2587379717.cs2.gsi.domain.service.detector.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class GsiChangeDetectorConfig {

	@Bean
	public GsiChangeDetector gsiChangeDetector() {
		List<ChangeDetector> detectors = List.of(
				new MapPhaseDetector(),
				new RoundPhaseDetector(),
				new RoundWinDetector(),
				new TeamScoreDetector(),
				new PhaseCountdownDetector(),
				new TimeWarningDetector(),
				new BombStateDetector(),
				new PlayerStateDetector(),
				new ObserverDetector(),
				new WeaponDetector(),
				new GrenadeDetector()
		);
		return new GsiChangeDetector(detectors);
	}

}
