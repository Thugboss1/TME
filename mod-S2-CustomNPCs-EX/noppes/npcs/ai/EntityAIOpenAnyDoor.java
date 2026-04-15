// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.BlockDoor;
import net.minecraft.init.Blocks;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.pathfinding.Path;
import net.minecraft.entity.Entity;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIOpenAnyDoor extends EntityAIBase
{
    private EntityNPCInterface npc;
    private BlockPos position;
    private Block door;
    private IProperty property;
    private boolean hasStoppedDoorInteraction;
    private float entityX;
    private float entityZ;
    private int closeDoorTemporisation;
    
    public EntityAIOpenAnyDoor(final EntityNPCInterface npc) {
        this.npc = npc;
    }
    
    public boolean func_75250_a() {
        if (!this.npc.field_70123_F) {
            return false;
        }
        final Path pathentity = this.npc.func_70661_as().func_75505_d();
        if (pathentity != null && !pathentity.func_75879_b()) {
            for (int i = 0; i < Math.min(pathentity.func_75873_e() + 2, pathentity.func_75874_d()); ++i) {
                final PathPoint pathpoint = pathentity.func_75877_a(i);
                this.position = new BlockPos(pathpoint.field_75839_a, pathpoint.field_75837_b + 1, pathpoint.field_75838_c);
                if (this.npc.func_70092_e((double)this.position.func_177958_n(), this.npc.field_70163_u, (double)this.position.func_177952_p()) <= 2.25) {
                    this.door = this.getDoor(this.position);
                    if (this.door != null) {
                        return true;
                    }
                }
            }
            this.position = new BlockPos((Entity)this.npc).func_177984_a();
            this.door = this.getDoor(this.position);
            return this.door != null;
        }
        return false;
    }
    
    public boolean func_75253_b() {
        return this.closeDoorTemporisation > 0 && !this.hasStoppedDoorInteraction;
    }
    
    public void func_75249_e() {
        this.hasStoppedDoorInteraction = false;
        this.entityX = (float)(this.position.func_177958_n() + 0.5f - this.npc.field_70165_t);
        this.entityZ = (float)(this.position.func_177952_p() + 0.5f - this.npc.field_70161_v);
        this.closeDoorTemporisation = 20;
        this.setDoorState(this.door, this.position, true);
    }
    
    public void func_75251_c() {
        this.setDoorState(this.door, this.position, false);
    }
    
    public void func_75246_d() {
        --this.closeDoorTemporisation;
        final float f = (float)(this.position.func_177958_n() + 0.5f - this.npc.field_70165_t);
        final float f2 = (float)(this.position.func_177952_p() + 0.5f - this.npc.field_70161_v);
        final float f3 = this.entityX * f + this.entityZ * f2;
        if (f3 < 0.0f) {
            this.hasStoppedDoorInteraction = true;
        }
    }
    
    public Block getDoor(final BlockPos pos) {
        final IBlockState state = this.npc.field_70170_p.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (state.func_185913_b() || block == Blocks.field_150454_av) {
            return null;
        }
        if (block instanceof BlockDoor) {
            return block;
        }
        final Set<IProperty<?>> set = (Set<IProperty<?>>)state.func_177228_b().keySet();
        for (final IProperty prop : set) {
            if (prop instanceof PropertyBool && prop.func_177701_a().equals("open")) {
                this.property = prop;
                return block;
            }
        }
        return null;
    }
    
    public void setDoorState(final Block block, final BlockPos position, final boolean open) {
        if (block instanceof BlockDoor) {
            ((BlockDoor)block).func_176512_a(this.npc.field_70170_p, position, open);
        }
        else {
            final IBlockState state = this.npc.field_70170_p.func_180495_p(position);
            if (state.func_177230_c() != block) {
                return;
            }
            this.npc.field_70170_p.func_175656_a(position, state.func_177226_a(this.property, (Comparable)open));
            this.npc.field_70170_p.func_180498_a((EntityPlayer)null, open ? 1003 : 1006, position, 0);
        }
    }
}
