/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.jspecify.annotations.Nullable;

public enum RoundOutcome implements WireEnum {

	CT_WIN_ELIMINATION("ct_win_elimination"),
	T_WIN_ELIMINATION("t_win_elimination"),
	CT_WIN_TIME("ct_win_time"),
	CT_WIN_DEFUSE("ct_win_defuse"),
	T_WIN_BOMB("t_win_bomb");

	private final String wire;

	RoundOutcome(String wire) {
		this.wire = wire;
	}

	@JsonCreator
	public static @Nullable RoundOutcome fromWire(@Nullable String value) {
		return WireEnumResolver.fromWire(RoundOutcome.class, value);
	}

	@Override
	public String wire() {
		return wire;
	}

}
