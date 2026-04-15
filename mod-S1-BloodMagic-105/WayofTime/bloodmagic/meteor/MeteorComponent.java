// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.meteor;

import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.block.state.IBlockState;

public class MeteorComponent
{
    public int weight;
    public String oreName;
    
    public MeteorComponent(final int weight, final String oreName) {
        this.weight = weight;
        this.oreName = oreName;
    }
    
    public IBlockState getStateFromOre() {
        if (this.oreName.contains(":")) {
            final String[] stringList = this.oreName.split(":");
            final String domain = stringList[0];
            final String block = stringList[1];
            int meta = 0;
            if (stringList.length > 2 && Utils.isInteger(stringList[2])) {
                meta = Integer.parseInt(stringList[2]);
            }
            final Block ore = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(domain, block));
            if (ore != Blocks.field_150350_a) {
                return ore.func_176203_a(meta);
            }
        }
        final List<ItemStack> list = (List<ItemStack>)OreDictionary.getOres(this.oreName);
        if (list != null && !list.isEmpty()) {
            for (final ItemStack stack : list) {
                if (stack != null && stack.func_77973_b() instanceof ItemBlock) {
                    final Block block2 = ((ItemBlock)stack.func_77973_b()).func_179223_d();
                    final IBlockState state = block2.func_176203_a(stack.func_77952_i());
                    return state;
                }
            }
        }
        return null;
    }
    
    public int getWeight() {
        return this.weight;
    }
    
    public void setWeight(final int weight) {
        this.weight = weight;
    }
    
    public String getOreName() {
        return this.oreName;
    }
    
    public void setOreName(final String oreName) {
        this.oreName = oreName;
    }
}
