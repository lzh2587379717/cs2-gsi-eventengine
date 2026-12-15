/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.jspecify.annotations.Nullable;

public enum GrenadeType implements WireEnum {

	DECOY("decoy"),
	SMOKE("smoke"),
	FRAG("frag"),
	FIREBOMB("firebomb"),
	FLASHBANG("flashbang"),
	INFERNO("inferno");

	private final String wire;

	GrenadeType(String wire) {
		this.wire = wire;
	}

	@JsonCreator
	public static @Nullable GrenadeType fromWire(@Nullable String value) {
		return WireEnumResolver.fromWire(GrenadeType.class, value);
	}

	@Override
	public String wire() {
		return wire;
	}

}
