// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.golem;

import thaumcraft.api.golems.EnumGolemTrait;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.golems.seals.ISealConfigToggles;

public class SealAttackAdvanced extends SealAttack implements ISealConfigToggles
{
    private static final ResourceLocation ICON;
    
    @Override
    public String getKey() {
        return "thaumicaugmentation:attack_advanced";
    }
    
    public ISealConfigToggles.SealToggle[] getToggles() {
        return this.props;
    }
    
    public void setToggle(final int index, final boolean val) {
        this.props[index].setValue(val);
    }
    
    @Override
    public int[] getGuiCategories() {
        return new int[] { 3, 0, 4 };
    }
    
    @Override
    public EnumGolemTrait[] getRequiredTags() {
        return new EnumGolemTrait[] { EnumGolemTrait.FIGHTER, EnumGolemTrait.SMART };
    }
    
    @Override
    public ResourceLocation getSealIcon() {
        return SealAttackAdvanced.ICON;
    }
    
    static {
        ICON = new ResourceLocation("thaumicaugmentation", "items/seal/seal_attack_advanced");
    }
}
