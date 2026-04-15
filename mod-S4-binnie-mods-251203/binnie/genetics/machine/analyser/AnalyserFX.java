// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.analyser;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.particle.Particle;
import binnie.core.BinnieCore;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.core.machines.IMachine;
import binnie.core.util.EntityItemRenderer;
import binnie.core.machines.network.INetwork;
import binnie.core.machines.component.IRender;
import binnie.core.machines.MachineComponent;

public class AnalyserFX extends MachineComponent implements IRender.DisplayTick, IRender.Render, INetwork.TilePacketSync
{
    private final EntityItemRenderer entityItemRenderer;
    
    public AnalyserFX(final IMachine machine) {
        super(machine);
        this.entityItemRenderer = new EntityItemRenderer();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onDisplayTick(final World world, final BlockPos pos, final Random rand) {
        if (this.getUtil().getProcess().isInProgress()) {
            final ParticleManager effectRenderer = BinnieCore.getBinnieProxy().getMinecraftInstance().field_71452_i;
            effectRenderer.func_78873_a((Particle)new AnalyserParticle(world, pos, rand));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderInWorld(final double x, final double y, final double z) {
        if (!this.getUtil().getProcess().isInProgress()) {
            return;
        }
        final ItemStack itemstack = this.getUtil().getStack(6);
        final World world = this.getMachine().getWorld();
        this.entityItemRenderer.renderInWorld(itemstack, world, x + 0.5, y + 0.800000011920929, z + 0.5);
    }
    
    @Override
    public void syncToNBT(final NBTTagCompound nbt) {
        final NBTTagCompound item = new NBTTagCompound();
        final ItemStack stack = this.getUtil().getStack(6);
        if (!stack.func_190926_b()) {
            stack.func_77955_b(item);
            nbt.func_74782_a("item", (NBTBase)item);
        }
    }
    
    @Override
    public void syncFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("item")) {
            this.getUtil().setStack(6, new ItemStack(nbt.func_74775_l("item")));
        }
        else {
            this.getUtil().setStack(6, ItemStack.field_190927_a);
        }
    }
    
    @Override
    public void onInventoryUpdate() {
        if (this.getUtil().isServer()) {}
    }
    
    private static class AnalyserParticle extends Particle
    {
        public AnalyserParticle(final World world, final BlockPos pos, final Random rand) {
            super(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.3 + rand.nextDouble() * 0.2, pos.func_177952_p() + 0.5, 0.0, 0.0, 0.0);
            this.field_187129_i = 0.05 * (this.field_187136_p.nextDouble() - 0.5);
            this.field_187131_k = 0.05 * (this.field_187136_p.nextDouble() - 0.5);
            this.field_187130_j = 0.0;
            this.field_70547_e = 25;
            this.field_70545_g = 0.05f;
            this.field_190017_n = true;
            this.func_70538_b(0.6f, 0.0f, 1.0f);
        }
        
        @SideOnly(Side.CLIENT)
        public void func_189213_a() {
            super.func_189213_a();
            this.func_82338_g((float)Math.cos(1.57 * this.field_70546_d / this.field_70547_e));
        }
        
        public int func_70537_b() {
            return 0;
        }
    }
}
