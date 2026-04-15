// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity;

import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class EntityDialogNpc extends EntityNPCInterface
{
    public EntityDialogNpc(final World world) {
        super(world);
    }
    
    @Override
    public boolean func_98034_c(final EntityPlayer player) {
        return true;
    }
    
    @Override
    public boolean func_82150_aj() {
        return true;
    }
    
    @Override
    public void func_70071_h_() {
    }
    
    @Override
    public boolean func_184645_a(final EntityPlayer player, final EnumHand hand) {
        return false;
    }
}
