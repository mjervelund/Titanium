/*
 * This file is part of Titanium
 * Copyright (C) 2026, Horizon Studio <contact@hrznstudio.com>.
 *
 * This code is licensed under GNU Lesser General Public License v3.0, the full license text can be found in LICENSE.txt
 */

package com.hrznstudio.titanium.util;

import com.mojang.logging.LogUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;

public final class ItemStackSerialization {
    private static final Logger LOGGER = LogUtils.getLogger();

    private ItemStackSerialization() {
    }

    public static CompoundTag save(HolderLookup.Provider provider, ItemStack stack) {
        return (CompoundTag) ItemStack.OPTIONAL_CODEC
            .encodeStart(provider.createSerializationContext(NbtOps.INSTANCE), stack)
            .result()
            .orElseGet(CompoundTag::new);
    }

    public static ItemStack load(HolderLookup.Provider provider, CompoundTag tag) {
        return ItemStack.OPTIONAL_CODEC
            .parse(provider.createSerializationContext(NbtOps.INSTANCE), tag)
            // Whatever can be read, e.g. a shulker box without the one item in it that is unknown
            .resultOrPartial(error -> LOGGER.error("Stored item can't be read, or only in part: {}: {}", tag, error))
            .orElse(ItemStack.EMPTY);
    }
}
