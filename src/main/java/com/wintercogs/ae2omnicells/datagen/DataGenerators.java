package com.wintercogs.ae2omnicells.datagen;


import com.mojang.logging.LogUtils;
import com.wintercogs.ae2omnicells.AE2OmniCells;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import org.slf4j.Logger;

import java.util.Collections;
import java.util.List;

@EventBusSubscriber(modid = AE2OmniCells.MODID)
public class DataGenerators
{
    public static final Logger LOGGER = LogUtils.getLogger();

    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event)
    {
        // 生成方块战利品表与配方
        event.add(Registries.LOOT_TABLE, new LootTableProvider(
                        Collections.emptySet(),
                        List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK))))
                .add(RecipeProvider.asBootstrap(ModRecipeProvider::new));
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event)
    {
        LOGGER.info("数据生成启动");

        // 生成物品和方块模型
        event.createProvider(ModModelProvider::new);
        // 生成标签
        event.createProvider(ModBlockTagProvider::new);
        event.createProvider(ModItemTagProvider::new);
        event.createProvider(ModFluidTagsProvider::new);
    }
}
