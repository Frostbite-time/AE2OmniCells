package com.wintercogs.ae2omnicells.common.me;

import appeng.api.storage.cells.ICellHandler;
import appeng.api.storage.cells.ISaveProvider;
import appeng.api.storage.cells.StorageCell;
import com.wintercogs.ae2omnicells.common.me.util.MECellUtils;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.util.thread.EffectiveSide;
import org.jetbrains.annotations.Nullable;

/**
 * 决定如何从ItemStack构建一个 {@link AEUniversalCellInventory}
 *
 * @author Frostbite
 */
public class AEUniversalCellHandler implements ICellHandler
{
    public static final AEUniversalCellHandler INSTANCE = new AEUniversalCellHandler();

    private AEUniversalCellHandler()
    {
    }

    @Override
    public boolean isCell(ItemStack itemStack)
    {
        // 只允许堆叠为1的创建为元件，以防止极端情况下可能存在的刷物品bug
        return itemStack.getItem() instanceof IAEUniversalCell && itemStack.getCount() == 1;
    }

    @Override
    public @Nullable StorageCell getCellInventory(ItemStack itemStack, @Nullable ISaveProvider iSaveProvider)
    {
        if (!(itemStack.getItem() instanceof IAEUniversalCell cellItem)) return null;
        if (itemStack.getCount() != 1) return null;

        if (!EffectiveSide.get().isServer())
        {
            return MECellUtils.CLIENT_PORTABLE_EMPTY_CELL;
        }

        AEUniversalCellData cellData = AEUniversalCellData.computeIfAbsentCellDataForItemStack(itemStack);
        if (cellData == null) return null;

        return new AEUniversalCellInventory(cellData, itemStack, cellItem, iSaveProvider);
    }
}