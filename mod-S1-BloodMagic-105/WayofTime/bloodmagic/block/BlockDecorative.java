// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.block.Block;
import WayofTime.bloodmagic.ConfigHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.block.enums.EnumDecorative;
import WayofTime.bloodmagic.block.base.BlockEnum;

public class BlockDecorative extends BlockEnum<EnumDecorative>
{
    public BlockDecorative() {
        super(Material.field_151576_e, EnumDecorative.class);
        this.func_149663_c("bloodmagic.");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    @Override
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> subBlocks) {
        for (final EnumDecorative type : EnumDecorative.values()) {
            Label_0071: {
                if (!ConfigHandler.general.enableTierSixEvenThoughThereIsNoContent) {
                    if (type == EnumDecorative.CRYSTAL_TILE) {
                        break Label_0071;
                    }
                    if (type == EnumDecorative.CRYSTAL_BRICK) {
                        break Label_0071;
                    }
                }
                subBlocks.add((Object)new ItemStack((Block)this, 1, type.ordinal()));
            }
        }
    }
}
