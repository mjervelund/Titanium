/*
 * This file is part of Titanium
 * Copyright (C) 2026, Horizon Studio <contact@hrznstudio.com>.
 *
 * This code is licensed under GNU Lesser General Public License v3.0, the full license text can be found in LICENSE.txt
 */

package com.hrznstudio.titanium.util;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class RecipeUtil {

    public static <T extends Recipe<?>> List<T> getRecipes(Level world, RecipeType<T> recipeType) {
        if (world.recipeAccess() instanceof RecipeManager recipeManager) {
            // The recipe map is already indexed by type: looking the type up costs O(recipes of that type), where
            // streaming getRecipes() and filtering walked every recipe in the game on each call (IF laser bases call
            // this once per operation).
            Collection<? extends RecipeHolder<?>> holders = recipeManager.recipeMap().byType((RecipeType) recipeType);
            List<T> recipes = new ArrayList<>(holders.size());
            for (RecipeHolder<?> holder : holders) {
                recipes.add((T) holder.value());
            }
            return recipes;
        }
        return new ArrayList<>();
    }

    public static Collection<SmeltingRecipe> getCookingRecipes(Level world) {
        return getRecipes(world, RecipeType.SMELTING);
    }

    @Nullable
    public static SmeltingRecipe getSmelingRecipeFor(Level world, ItemStack stack) {
        return getCookingRecipes(world).stream().filter(furnaceRecipe -> furnaceRecipe.input().test(stack)).findFirst().orElse(null);
    }

}
