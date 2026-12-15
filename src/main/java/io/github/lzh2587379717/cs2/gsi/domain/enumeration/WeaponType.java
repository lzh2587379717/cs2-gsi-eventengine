/*
 * Copyright (c) 2026 LZH
 *
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package io.github.lzh2587379717.cs2.gsi.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.jspecify.annotations.Nullable;

public enum WeaponType implements WireEnum {

	KNIFE("Knife"),
	PISTOL("Pistol"),
	RIFLE("Rifle"),
	SNIPER_RIFLE("SniperRifle"),
	SUBMACHINE_GUN("Submachine Gun"),
	SHOTGUN("Shotgun"),
	MACHINE_GUN("Machine Gun"),
	GRENADE("Grenade"),
	STACKABLE_ITEM("StackableItem"),
	C4("C4");

	private final String wire;

	WeaponType(String wire) {
		this.wire = wire;
	}

	@JsonCreator
	public static @Nullable WeaponType fromWire(@Nullable String value) {
		return WireEnumResolver.fromWire(WeaponType.class, value);
	}

	@Override
	public String wire() {
		return wire;
	}

}
