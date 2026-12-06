package com.sirsquidly.enchanter_tools.compat;

import com.sirsquidly.enchanter_tools.init.EnchanterToolsBlocks;
import com.sirsquidly.enchanter_tools.init.EnchanterToolsItems;
import mezz.jei.api.*;
import mezz.jei.api.ingredients.VanillaTypes;
import net.minecraft.item.ItemStack;

import java.util.List;
import java.util.stream.Collectors;

@JEIPlugin
public class CompatJEI implements IModPlugin
{
    @Override
    public void register(IModRegistry registry)
    {
        IJeiHelpers helpers = registry.getJeiHelpers();

        addInformation(registry);
    }

    /** Attaches JEI Descriptions to the items which it is helpful for. */
    public void addInformation(IModRegistry registry)
    {
        addItemStackJEIInfo(registry, new ItemStack(EnchanterToolsBlocks.ARCANE_BRAZIER), "jei.enchanter_tools.arcane_brazier.desc");
        addItemStackJEIInfo(registry, new ItemStack(EnchanterToolsItems.ENCHANTED_EIGHT_BALL), "jei.enchanter_tools.enchanted_eight_ball.desc");
        addItemStackJEIInfo(registry, new ItemStack(EnchanterToolsItems.ENCHANTED_INKWELL), "jei.enchanter_tools.enchanted_inkwell.desc");
        addItemStackJEIInfo(registry, new ItemStack(EnchanterToolsItems.EXTRACTING_BOOK), "jei.enchanter_tools.extracting_book.desc");
        addItemStackJEIInfo(registry, new ItemStack(EnchanterToolsBlocks.PONDERING_ORB), "jei.enchanter_tools.pondering_orb.desc");
        /* Holy shit I expected this to be WAY worse! */
        List<ItemStack> runeStacks = EnchanterToolsItems.LAPIS_RUNES.stream().map(ItemStack::new).collect(Collectors.toList());
        if(!runeStacks.isEmpty()) {
            registry.addIngredientInfo(runeStacks, VanillaTypes.ITEM, "jei.enchanter_tools.lapis_rune.desc");
        }
    }

    private void addItemStackJEIInfo(IModRegistry registry, ItemStack stack, String languageKey) {
        if(!stack.isEmpty()) {
            registry.addIngredientInfo(stack, VanillaTypes.ITEM, languageKey);
        }
    }
}