/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.jspecify.annotations.Nullable;

public enum PhasePhase implements WireEnum {

	FREEZETIME("freezetime"),
	BOMB("bomb"),
	WARMUP("warmup"),
	LIVE("live"),
	OVER("over"),
	DEFUSE("defuse"),
	PAUSED("paused"),
	TIMEOUT_CT("timeout_ct"),
	TIMEOUT_T("timeout_t");

	private final String wire;

	PhasePhase(String wire) {
		this.wire = wire;
	}

	@JsonCreator
	public static @Nullable PhasePhase fromWire(@Nullable String value) {
		return WireEnumResolver.fromWire(PhasePhase.class, value);
	}

	@Override
	public String wire() {
		return wire;
	}

}
