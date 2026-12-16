/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.infrastructure.adapter.converter;

import io.github.lzh2587379717.cs2.gsi.domain.enumeration.*;
import org.jspecify.annotations.Nullable;

public final class EnumConverter {

	private EnumConverter() {
	}

	public static @Nullable MapPhase toMapPhase(@Nullable String value) {
		return MapPhase.fromWire(value);
	}

	public static @Nullable RoundPhase toRoundPhase(@Nullable String value) {
		return RoundPhase.fromWire(value);
	}

	public static @Nullable PhasePhase toPhasePhase(@Nullable String value) {
		return PhasePhase.fromWire(value);
	}

	public static @Nullable Side toSide(@Nullable String value) {
		return Side.fromWire(value);
	}

	public static @Nullable BombState toBombState(@Nullable String value) {
		return BombState.fromWire(value);
	}

	public static @Nullable RoundBomb toRoundBomb(@Nullable String value) {
		return RoundBomb.fromWire(value);
	}

	public static @Nullable RoundOutcome toRoundOutcome(@Nullable String value) {
		return RoundOutcome.fromWire(value);
	}

	public static @Nullable WeaponType toWeaponType(@Nullable String value) {
		return WeaponType.fromWire(value);
	}

	public static @Nullable WeaponState toWeaponState(@Nullable String value) {
		return WeaponState.fromWire(value);
	}

	public static @Nullable PlayerActivity toPlayerActivity(@Nullable String value) {
		return PlayerActivity.fromWire(value);
	}

	public static @Nullable GrenadeType toGrenadeType(@Nullable String value) {
		return GrenadeType.fromWire(value);
	}

}
