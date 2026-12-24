package com.wintercogs.ae2omnicells.common.me.util;

import appeng.api.storage.cells.CellState;
import appeng.api.storage.cells.StorageCell;
import net.minecraft.network.chat.Component;

/**
 * ME 存储元件相关工具类
 */
public final class MECellUtils
{
    /**
     * 客户端便携元件的只读空占位库存：
     * <p>
     * 在 AE2 1.20.1 中，{@code PortableCellMenuHost} 构造函数会在客户端渲染线程上直接调用
     * {@code StorageCells.getCellInventory(itemStack, null)} 并执行 {@code Objects.requireNonNull}；
     * 若此处返回 {@code null}，客户端打开便携元件菜单时会抛出 NPE（且会被 Forge 1.20.1
     * {@code PlayMessages.OpenContainer#handle} 的 {@code enqueueWork} 静默吞掉，无任何报错日志）。
     * <p>
     * 该问题仅存在于 1.20.1。
     */
    public static final StorageCell CLIENT_PORTABLE_EMPTY_CELL = new StorageCell()
    {
        @Override
        public CellState getStatus()
        {
            return CellState.EMPTY;
        }

        @Override
        public double getIdleDrain()
        {
            return 0;
        }

        @Override
        public void persist()
        {
        }

        @Override
        public Component getDescription()
        {
            return Component.empty();
        }
    };

    private MECellUtils()
    {
    }
}
