// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.data;

import java.util.Iterator;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.constants.EnumAbilityType;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.ability.AbstractAbility;
import java.util.List;

public class DataAbilities
{
    public List<AbstractAbility> abilities;
    public EntityNPCInterface npc;
    
    public DataAbilities(final EntityNPCInterface npc) {
        this.abilities = new ArrayList<AbstractAbility>();
        this.npc = npc;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        return compound;
    }
    
    public void readToNBT(final NBTTagCompound compound) {
    }
    
    public AbstractAbility getAbility(final EnumAbilityType type) {
        final EntityLivingBase target = this.npc.func_70638_az();
        for (final AbstractAbility ability : this.abilities) {
            if (ability.isType(type) && ability.canRun(target)) {
                return ability;
            }
        }
        return null;
    }
}
