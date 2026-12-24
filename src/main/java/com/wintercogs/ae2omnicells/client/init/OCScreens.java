package com.wintercogs.ae2omnicells.client.init;

import appeng.client.InitScreens;
import appeng.client.gui.me.common.MEStorageScreen;
import appeng.menu.me.common.MEStorageMenu;
import com.wintercogs.ae2omnicells.AE2OmniCells;
import com.wintercogs.ae2omnicells.common.init.OCMenus;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Objects;

@EventBusSubscriber(modid = AE2OmniCells.MODID, value = Dist.CLIENT)
public class OCScreens
{
    @SubscribeEvent
    public static void registerScreens(RegisterEvent event)
    {
        event.register(ClientRegistries.MENU_SCREEN, helper ->
                InitScreens.<MEStorageMenu, MEStorageScreen<MEStorageMenu>>register(
                        (type, constructor) -> helper.register(Objects.requireNonNull(BuiltInRegistries.MENU.getKey(type)), constructor),
                        OCMenus.PORTABLE_UNIVERSAL_CELL_MENU,
                        MEStorageScreen::new,
                        "/screens/terminals/portable_universal_cell.json"
                )
        );
    }
}
