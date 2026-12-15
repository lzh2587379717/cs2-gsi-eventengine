/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.jspecify.annotations.Nullable;

public enum PlayerActivity implements WireEnum {

	PLAYING("playing"),
	MENU("menu"),
	TEXTINPUT("textinput");

	private final String wire;

	PlayerActivity(String wire) {
		this.wire = wire;
	}

	@JsonCreator
	public static @Nullable PlayerActivity fromWire(@Nullable String value) {
		return WireEnumResolver.fromWire(PlayerActivity.class, value);
	}

	@Override
	public String wire() {
		return wire;
	}

}
