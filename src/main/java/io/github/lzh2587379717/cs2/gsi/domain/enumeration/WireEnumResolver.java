/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.enumeration;

import org.jspecify.annotations.Nullable;

public final class WireEnumResolver {

	private WireEnumResolver() {
	}

	public static <E extends Enum<E> & WireEnum> @Nullable E fromWire(Class<E> type, @Nullable String value) {
		if (value == null) {
			return null;
		}
		for (E constant : type.getEnumConstants()) {
			if (value.equalsIgnoreCase(constant.wire())) {
				return constant;
			}
		}
		return null;
	}

}
