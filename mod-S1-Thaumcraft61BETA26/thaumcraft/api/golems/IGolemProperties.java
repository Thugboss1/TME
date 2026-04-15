// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.golems;

import thaumcraft.api.golems.parts.GolemAddon;
import thaumcraft.api.golems.parts.GolemLeg;
import thaumcraft.api.golems.parts.GolemArm;
import thaumcraft.api.golems.parts.GolemHead;
import thaumcraft.api.golems.parts.GolemMaterial;
import net.minecraft.item.ItemStack;
import java.util.Set;

public interface IGolemProperties
{
    Set<EnumGolemTrait> getTraits();
    
    boolean hasTrait(final EnumGolemTrait p0);
    
    long toLong();
    
    ItemStack[] generateComponents();
    
    void setMaterial(final GolemMaterial p0);
    
    GolemMaterial getMaterial();
    
    void setHead(final GolemHead p0);
    
    GolemHead getHead();
    
    void setArms(final GolemArm p0);
    
    GolemArm getArms();
    
    void setLegs(final GolemLeg p0);
    
    GolemLeg getLegs();
    
    void setAddon(final GolemAddon p0);
    
    GolemAddon getAddon();
    
    void setRank(final int p0);
    
    int getRank();
}
