// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.effect.EntityLightningBolt;
import WayofTime.bloodmagic.client.render.alchemyArray.BindingAlchemyCircleRenderer;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;

public class AlchemyArrayEffectBinding extends AlchemyArrayEffectCrafting
{
    public AlchemyArrayEffectBinding(final String key, final ItemStack outputStack) {
        super(key, outputStack, 200);
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        if (ticksActive >= 50 && ticksActive <= 250) {
            this.spawnLightningOnCircle(tile.func_145831_w(), tile.func_174877_v(), ticksActive);
        }
        if (tile.func_145831_w().field_72995_K) {
            return false;
        }
        if (ticksActive >= 300) {
            final BlockPos pos = tile.func_174877_v();
            final ItemStack output = this.outputStack.func_77946_l();
            final EntityItem outputEntity = new EntityItem(tile.func_145831_w(), pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, output);
            tile.func_145831_w().func_72838_d((Entity)outputEntity);
            return true;
        }
        return false;
    }
    
    public void spawnLightningOnCircle(final World world, final BlockPos pos, final int ticksActive) {
        if (ticksActive % 50 == 0) {
            final int circle = ticksActive / 50 - 1;
            final float distance = BindingAlchemyCircleRenderer.getDistanceOfCircle(circle, (float)ticksActive);
            final float angle = BindingAlchemyCircleRenderer.getAngleOfCircle(circle, (float)ticksActive);
            final double dispX = distance * Math.sin(angle);
            final double dispZ = -distance * Math.cos(angle);
            final EntityLightningBolt lightning = new EntityLightningBolt(world, pos.func_177958_n() + dispX, (double)pos.func_177956_o(), pos.func_177952_p() + dispZ, true);
            world.func_72838_d((Entity)lightning);
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectBinding(this.key, this.outputStack);
    }
}
