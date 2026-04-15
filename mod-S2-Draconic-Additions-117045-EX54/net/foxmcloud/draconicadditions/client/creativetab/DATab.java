// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.creativetab;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.client.creativetab.DETab;

public class DATab extends DETab
{
    private String label;
    private int tab;
    static ItemStack itemStackChaotic;
    
    public DATab(final String modid, final String label, final int tab) {
        super(modid, label, tab);
        this.label = label;
        this.tab = tab;
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_151244_d() {
        if (DATab.itemStackChaotic.func_190926_b()) {
            if (ModFeatureParser.isEnabled((Object)DAFeatures.chaoticHelm)) {
                DATab.itemStackChaotic = new ItemStack((Item)DAFeatures.chaoticHelm);
                DAFeatures.chaoticHelm.modifyEnergy(DATab.itemStackChaotic, DAFeatures.chaoticHelm.getMaxEnergyStored(DATab.itemStackChaotic));
            }
            else if (ModFeatureParser.isEnabled((Object)DAFeatures.chaoticEnergyCore)) {
                DATab.itemStackChaotic = new ItemStack((Item)DAFeatures.chaoticEnergyCore);
            }
            else {
                DATab.itemStackChaotic = new ItemStack(Items.field_151061_bv);
            }
        }
        return DATab.itemStackChaotic;
    }
    
    static {
        DATab.itemStackChaotic = ItemStack.field_190927_a;
    }
}
