// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import forestry.apiculture.items.ItemBlockHoneyComb;
import forestry.apiculture.items.ItemBlockCandle;
import forestry.api.core.Tabs;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import java.util.Map;
import forestry.core.blocks.BlockBase;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryApiculture extends BlockRegistry
{
    public final BlockApiculture apiary;
    public final BlockApiculture beeHouse;
    public final BlockBase<BlockTypeApicultureTesr> beeChest;
    public final BlockBeeHives beehives;
    public final BlockCandle candle;
    public final BlockStump stump;
    public final BlockHoneyComb[] beeCombs;
    private final Map<BlockAlvearyType, BlockAlveary> alvearyBlockMap;
    
    public BlockRegistryApiculture() {
        this.registerBlock(this.apiary = new BlockApiculture(BlockTypeApiculture.APIARY), new ItemBlockForestry<Object>(this.apiary), "apiary");
        this.registerBlock(this.beeHouse = new BlockApiculture(BlockTypeApiculture.BEE_HOUSE), new ItemBlockForestry<Object>(this.beeHouse), "bee_house");
        this.registerBlock(this.beeChest = new BlockBase<BlockTypeApicultureTesr>(BlockTypeApicultureTesr.APIARIST_CHEST, Material.field_151575_d), new ItemBlockForestry<Object>(this.beeChest), "bee_chest");
        this.beeChest.func_149647_a(Tabs.tabApiculture);
        this.beeChest.setHarvestLevel("axe", 0);
        this.registerBlock(this.beehives = new BlockBeeHives(), new ItemBlockForestry<Object>(this.beehives), "beehives");
        this.registerBlock(this.candle = new BlockCandle(), new ItemBlockCandle(this.candle), "candle");
        this.registerBlock(this.stump = new BlockStump(), new ItemBlockForestry<Object>(this.stump), "stump");
        this.beeCombs = BlockHoneyComb.create();
        for (int i = 0; i < this.beeCombs.length; ++i) {
            final BlockHoneyComb block = this.beeCombs[i];
            this.registerBlock(block, new ItemBlockHoneyComb(block), "bee_combs_" + i);
        }
        this.alvearyBlockMap = BlockAlveary.create();
        for (final BlockAlveary block2 : this.alvearyBlockMap.values()) {
            this.registerBlock(block2, new ItemBlockForestry<Object>(block2), "alveary." + block2.getAlvearyType());
        }
    }
    
    public BlockAlveary getAlvearyBlock(final BlockAlvearyType type) {
        final BlockAlveary alvearyBlock = this.alvearyBlockMap.get(type);
        return alvearyBlock;
    }
    
    public ItemStack getAlvearyBlockStack(final BlockAlvearyType type) {
        final BlockAlveary alvearyBlock = this.alvearyBlockMap.get(type);
        return new ItemStack((Block)alvearyBlock);
    }
}
