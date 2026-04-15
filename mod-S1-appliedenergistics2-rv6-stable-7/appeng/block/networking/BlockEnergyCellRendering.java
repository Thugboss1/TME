// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.networking;

import appeng.block.AEBaseItemBlockChargeable;
import appeng.api.implementations.items.IAEItemPowerStorage;
import appeng.tile.networking.TileEnergyCell;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import net.minecraft.util.ResourceLocation;
import appeng.bootstrap.BlockRenderingCustomizer;

public class BlockEnergyCellRendering extends BlockRenderingCustomizer
{
    private final ResourceLocation baseModel;
    
    public BlockEnergyCellRendering(final ResourceLocation baseModel) {
        this.baseModel = baseModel;
    }
    
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        itemRendering.meshDefinition(this::getItemModel);
    }
    
    private ModelResourceLocation getItemModel(final ItemStack is) {
        final double fillFactor = getFillFactor(is);
        final int storageLevel = TileEnergyCell.getStorageLevelFromFillFactor(fillFactor);
        return new ModelResourceLocation(this.baseModel, "fullness=" + storageLevel);
    }
    
    private static double getFillFactor(final ItemStack is) {
        if (!(is.func_77973_b() instanceof IAEItemPowerStorage)) {
            return 0.0;
        }
        final AEBaseItemBlockChargeable itemChargeable = (AEBaseItemBlockChargeable)is.func_77973_b();
        final double curPower = itemChargeable.getAECurrentPower(is);
        final double maxPower = itemChargeable.getAEMaxPower(is);
        return curPower / maxPower;
    }
}
