package com.wintercogs.ae2omnicells.client.me;

import appeng.client.renderer.blockentity.CraftingMonitorRenderer;
import com.wintercogs.ae2omnicells.client.render.OmniCraftingCubeModel;
import com.wintercogs.ae2omnicells.client.tint.UniversalCellStateTintSource;
import com.wintercogs.ae2omnicells.common.init.OCBlockEntities;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Objects;

public class AE2ClientPlugin
{
    /**
     * 运行在Client入口点
     */
    public static void onInit()
    {

    }

    /**
     * init后立刻运行此段代码，在这里进行注册相关内容
     */
    public static void onRegister(IEventBus modEventBus, IEventBus gameEventBus)
    {
        // 注册合成监控器渲染、合成存储器自定义 blockstate 模型以及元件染色源
        modEventBus.addListener(AE2ClientPlugin::registerClientRegistryEntries);
    }

    /**
     * 允许在CommonSetup
     */
    public static void onCommonSetup()
    {
        // 注册存储元件模型
        AE2StorageModels.registerStorageModels();
    }

    private static void registerClientRegistryEntries(RegisterEvent event)
    {
        // 注册合成监控器渲染
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, helper ->
                registerBlockEntityRenderer(helper, OCBlockEntities.OMNI_CRAFTING_MONITOR_BLOCK_ENTITY.get(), CraftingMonitorRenderer::new));
        // 注册合成存储器已成型状态的自定义 blockstate 模型
        event.register(NeoForgeClientRegistries.Keys.BLOCK_STATE_MODEL_TYPE, helper ->
                helper.register(OmniCraftingCubeModel.Unbaked.ID, OmniCraftingCubeModel.Unbaked.MAP_CODEC));
        // 注册元件led和便携元件screen颜色
        event.register(ClientRegistries.ITEM_TINT_SOURCE_TYPE, helper ->
                helper.register(UniversalCellStateTintSource.ID, UniversalCellStateTintSource.MAP_CODEC));
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntityRenderer(
            RegisterEvent.RegisterHelper<BlockEntityRendererProvider<?, ?>> helper,
            BlockEntityType<? extends T> type,
            BlockEntityRendererProvider<T, S> provider)
    {
        helper.register(Objects.requireNonNull(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type)), provider);
    }
}
