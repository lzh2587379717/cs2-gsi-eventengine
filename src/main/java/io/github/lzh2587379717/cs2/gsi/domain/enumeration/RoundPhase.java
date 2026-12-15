/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.jspecify.annotations.Nullable;

public enum RoundPhase implements WireEnum {

	FREEZETIME("freezetime"),
	LIVE("live"),
	OVER("over");

	private final String wire;

	RoundPhase(String wire) {
		this.wire = wire;
	}

	@JsonCreator
	public static @Nullable RoundPhase fromWire(@Nullable String value) {
		return WireEnumResolver.fromWire(RoundPhase.class, value);
	}

	@Override
	public String wire() {
		return wire;
	}

}
