/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.jspecify.annotations.Nullable;

public enum MapPhase implements WireEnum {

	WARMUP("warmup"),
	LIVE("live"),
	INTERMISSION("intermission"),
	GAMEOVER("gameover");

	private final String wire;

	MapPhase(String wire) {
		this.wire = wire;
	}

	@JsonCreator
	public static @Nullable MapPhase fromWire(@Nullable String value) {
		return WireEnumResolver.fromWire(MapPhase.class, value);
	}

	@Override
	public String wire() {
		return wire;
	}

}
