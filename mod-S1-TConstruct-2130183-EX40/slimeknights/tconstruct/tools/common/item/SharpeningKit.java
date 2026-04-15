// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.item;

import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import java.util.Collection;
import slimeknights.mantle.util.LocUtils;
import slimeknights.tconstruct.library.Util;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import java.util.Iterator;
import slimeknights.tconstruct.common.config.Config;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.tools.ToolPart;

public class SharpeningKit extends ToolPart
{
    public SharpeningKit() {
        super(288);
    }
    
    @Override
    public boolean canUseMaterial(final Material mat) {
        return mat.hasStats("head");
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (final Material mat : TinkerRegistry.getAllMaterialsWithStats("head")) {
                subItems.add((Object)this.getItemstackWithMaterial(mat));
                if (!Config.listAllPartMaterials) {
                    break;
                }
            }
        }
    }
    
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.addAll(LocUtils.getTooltips(Util.translate("item.tconstruct.sharpening_kit.tooltip", new Object[0])));
        if (!this.checkMissingMaterialTooltip(stack, tooltip, "head")) {
            final Material material = this.getMaterial(stack);
            final HeadMaterialStats stats = material.getStats("head");
            if (stats != null) {
                tooltip.add(HeadMaterialStats.formatHarvestLevel(stats.harvestLevel));
            }
        }
    }
}
