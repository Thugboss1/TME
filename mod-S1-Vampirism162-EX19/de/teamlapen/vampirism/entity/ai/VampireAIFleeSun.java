// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import net.minecraft.entity.EntityCreature;

public class VampireAIFleeSun<T extends EntityCreature & IVampire> extends EntityAIFlee
{
    private final T vampire;
    
    public VampireAIFleeSun(final T vampire, final double movementSpeed, final boolean restrictToHome) {
        super(vampire, movementSpeed, restrictToHome);
        this.vampire = vampire;
    }
    
    @Override
    protected boolean isPositionAcceptable(final World world, final BlockPos pos) {
        return !world.func_175710_j(pos);
    }
    
    @Override
    protected boolean shouldFlee() {
        return this.vampire.isGettingSundamage() && !this.vampire.isIgnoringSundamage();
    }
}
