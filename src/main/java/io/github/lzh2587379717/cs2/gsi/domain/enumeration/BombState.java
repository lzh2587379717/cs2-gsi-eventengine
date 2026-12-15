/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.jspecify.annotations.Nullable;

public enum BombState implements WireEnum {

	CARRIED("carried"),
	DROPPED("dropped"),
	PLANTING("planting"),
	PLANTED("planted"),
	DEFUSING("defusing"),
	DEFUSED("defused"),
	EXPLODED("exploded");

	private final String wire;

	BombState(String wire) {
		this.wire = wire;
	}

	@JsonCreator
	public static @Nullable BombState fromWire(@Nullable String value) {
		return WireEnumResolver.fromWire(BombState.class, value);
	}

	@Override
	public String wire() {
		return wire;
	}

}
