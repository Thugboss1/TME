// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import ic2.core.ref.IC2Material;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Set;

public enum ToolClass
{
    Axe("axe", new Object[] { Material.field_151575_d, Material.field_151585_k, Material.field_151582_l }), 
    Pickaxe("pickaxe", new Object[] { Material.field_151573_f, Material.field_151574_g, Material.field_151576_e }), 
    Shears("shears", new Object[] { Blocks.field_150321_G, Blocks.field_150325_L, Blocks.field_150488_af, Blocks.field_150473_bD, Material.field_151584_j }), 
    Shovel("shovel", new Object[] { Blocks.field_150431_aC, Blocks.field_150433_aE }), 
    Sword("sword", new Object[] { Blocks.field_150321_G, Material.field_151585_k, Material.field_151582_l, Material.field_151589_v, Material.field_151584_j, Material.field_151572_C }), 
    Hoe((String)null, new Object[] { Blocks.field_150346_d, Blocks.field_150349_c, Blocks.field_150391_bh }), 
    Wrench("wrench", new Object[] { IC2Material.MACHINE, IC2Material.PIPE }), 
    WireCutter("wire_cutter", new Object[] { IC2Material.CABLE }), 
    Crowbar("crowbar", new Object[] { Blocks.field_150448_aq, Blocks.field_150408_cc, Blocks.field_150319_E, Blocks.field_150318_D });
    
    public final String name;
    public final Set<Object> whitelist;
    
    private ToolClass(final String name, final Object[] whitelist) {
        this.name = name;
        this.whitelist = new HashSet<Object>(Arrays.asList(whitelist));
    }
}
