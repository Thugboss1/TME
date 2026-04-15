// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import WayofTime.bloodmagic.util.helper.PurificationHelper;
import net.minecraft.entity.passive.EntityAnimal;
import WayofTime.bloodmagic.iface.IPurificationAsh;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.ITickable;

public class TilePurificationAltar extends TileInventory implements ITickable
{
    public AreaDescriptor purityArea;
    public double totalPurity;
    public double maxPurity;
    public double purityRate;
    
    public TilePurificationAltar() {
        super(1, "purificationAltar");
        this.purityArea = new AreaDescriptor.Rectangle(new BlockPos(-5, -5, -5), 11);
        this.totalPurity = 0.0;
        this.maxPurity = 0.0;
        this.purityRate = 0.0;
    }
    
    public void func_73660_a() {
        if (this.totalPurity > 0.0) {
            return;
        }
        final ItemStack stack = this.func_70301_a(0);
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof IPurificationAsh) {
            this.totalPurity = ((IPurificationAsh)stack.func_77973_b()).getTotalPurity(stack);
            this.maxPurity = ((IPurificationAsh)stack.func_77973_b()).getMaxPurity(stack);
            this.purityRate = ((IPurificationAsh)stack.func_77973_b()).getPurityRate(stack);
        }
        final AxisAlignedBB aabb = this.purityArea.getAABB(this.func_174877_v());
        final List<EntityAnimal> animalList = this.func_145831_w().func_72872_a((Class)EntityAnimal.class, aabb);
        if (animalList.isEmpty()) {
            return;
        }
        boolean hasPerformed = false;
        for (final EntityAnimal animal : animalList) {
            final double added = PurificationHelper.addPurity(animal, Math.min(this.purityRate, this.totalPurity), this.maxPurity);
            if (added > 0.0) {
                this.totalPurity -= this.purityRate;
                hasPerformed = true;
            }
        }
        if (hasPerformed && this.func_145831_w().field_73012_v.nextInt(4) == 0 && this.func_145831_w() instanceof WorldServer) {
            final WorldServer server = (WorldServer)this.func_145831_w();
            server.func_175739_a(EnumParticleTypes.FLAME, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.2, this.field_174879_c.func_177952_p() + 0.5, 1, 0.02, 0.03, 0.02, 0.0, new int[0]);
        }
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        this.totalPurity = tag.func_74769_h("totalPurity");
        this.maxPurity = tag.func_74769_h("maxPurity");
        this.purityRate = tag.func_74769_h("purityRate");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        tag.func_74780_a("totalPurity", this.totalPurity);
        tag.func_74780_a("maxPurity", this.maxPurity);
        tag.func_74780_a("purityRate", this.purityRate);
        return tag;
    }
}
