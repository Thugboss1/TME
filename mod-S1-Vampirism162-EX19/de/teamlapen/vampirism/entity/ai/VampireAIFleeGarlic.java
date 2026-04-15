// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import de.teamlapen.vampirism.api.EnumStrength;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.entity.vampire.EntityVampireBase;

public class VampireAIFleeGarlic extends EntityAIFlee
{
    private final EntityVampireBase theCreature;
    
    public VampireAIFleeGarlic(final EntityVampireBase theCreature, final double movementSpeed, final boolean restrictHome) {
        super(theCreature, movementSpeed, restrictHome);
        this.theCreature = theCreature;
    }
    
    @Override
    protected boolean isPositionAcceptable(final World world, final BlockPos pos) {
        return this.theCreature.doesResistGarlic(Helper.getGarlicStrengthAt(world, pos));
    }
    
    @Override
    protected boolean shouldFlee() {
        return this.theCreature.isGettingGarlicDamage() != EnumStrength.NONE;
    }
}
