// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import forestry.core.items.ItemBlockForestry;
import net.minecraft.block.Block;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryCharcoal extends BlockRegistry
{
    public final BlockCharcoal charcoal;
    public final BlockWoodPile woodPile;
    public final BlockDecorativeWoodPile woodPileDecorative;
    public final BlockAsh[] ash;
    public final Block loam;
    
    public BlockRegistryCharcoal() {
        this.ash = new BlockAsh[4];
        this.charcoal = new BlockCharcoal();
        final ItemBlockForestry itemBlockCharcoal = new ItemBlockForestry<BlockCharcoal>(this.charcoal) {
            public int getItemBurnTime(final ItemStack itemStack) {
                return 16000;
            }
        };
        this.registerBlock(this.charcoal, itemBlockCharcoal, "charcoal");
        OreDictionary.registerOre("blockCharcoal", (Item)itemBlockCharcoal);
        this.woodPile = new BlockWoodPile();
        final ItemBlockForestry itemBlockWoodPile = new ItemBlockForestry<BlockWoodPile>(this.woodPile) {
            public int getItemBurnTime(final ItemStack itemStack) {
                return 1200;
            }
        };
        this.registerBlock(this.woodPile, itemBlockWoodPile, "wood_pile");
        this.woodPileDecorative = new BlockDecorativeWoodPile();
        final ItemBlockForestry itemBlockWoodPileDecorative = new ItemBlockForestry<BlockDecorativeWoodPile>(this.woodPileDecorative) {
            public int getItemBurnTime(final ItemStack itemStack) {
                return 1200;
            }
        };
        this.registerBlock(this.woodPileDecorative, itemBlockWoodPileDecorative, "wood_pile_decorative");
        for (int i = 0; i < 4; ++i) {
            final BlockAsh ashBlock = new BlockAsh(i * 16);
            this.registerBlock(this.ash[i] = ashBlock, new ItemBlockForestry<Object>(ashBlock), "ash_block_" + i);
        }
        this.registerBlock(this.loam = new BlockLoam(), new ItemBlockForestry<Object>(this.loam), "loam");
    }
    
    public IBlockState getAshState(int amount) {
        if (amount > 63) {
            amount = 63;
        }
        final int i = amount / 16;
        return this.ash[i].func_176223_P().func_177226_a((IProperty)BlockAsh.AMOUNT, (Comparable)(amount % 16));
    }
}
