// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.golem;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thaumcraft.api.golems.EnumGolemTrait;
import java.util.Iterator;
import java.util.List;
import thaumcraft.common.golems.tasks.TaskHandler;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import thaumcraft.api.golems.seals.ISealEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.EntityCreature;
import thaumcraft.api.golems.tasks.Task;
import thaumcraft.api.golems.IGolemAPI;
import java.util.concurrent.ThreadLocalRandom;
import thaumcraft.api.golems.seals.ISealConfigToggles;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.golems.seals.ISealGui;
import thaumcraft.api.golems.seals.ISeal;

public class SealAttack implements ISeal, ISealGui
{
    private static final ResourceLocation ICON;
    protected int ticks;
    protected ISealConfigToggles.SealToggle[] props;
    
    public SealAttack() {
        this.ticks = ThreadLocalRandom.current().nextInt(20);
        this.props = new ISealConfigToggles.SealToggle[] { new ISealConfigToggles.SealToggle(true, "pmob", "golem.prop.mob"), new ISealConfigToggles.SealToggle(false, "panimal", "golem.prop.animal"), new ISealConfigToggles.SealToggle(false, "pplayer", "golem.prop.player"), new ISealConfigToggles.SealToggle(false, "pother", "golem.prop.other"), new ISealConfigToggles.SealToggle(true, "psight", "golem.prop.sight") };
    }
    
    public String getKey() {
        return "thaumicaugmentation:attack";
    }
    
    public boolean canGolemPerformTask(final IGolemAPI golem, final Task task) {
        return golem != task.getEntity() && task.getEntity().func_174831_c(golem.getGolemEntity().func_180425_c()) <= Math.pow(((EntityCreature)golem.getGolemEntity()).func_110174_bM(), 2.0) && (!(task.getEntity() instanceof IEntityOwnable) || ((IEntityOwnable)task.getEntity()).func_184753_b() == null || !((IEntityOwnable)task.getEntity()).func_184753_b().equals(((IEntityOwnable)golem.getGolemEntity()).func_184753_b())) && !golem.getGolemEntity().func_184191_r(task.getEntity()) && (!this.props[4].getValue() || ((EntityLiving)golem.getGolemEntity()).func_70635_at().func_75522_a(task.getEntity()));
    }
    
    public boolean canPlaceAt(final World world, final BlockPos pos, final EnumFacing face) {
        return !world.func_175623_d(pos);
    }
    
    protected boolean isValidTarget(final EntityLivingBase entity) {
        return (this.props[0].getValue() && entity instanceof IMob) || (this.props[1].getValue() && entity instanceof IAnimals) || (this.props[2].getValue() && FMLCommonHandler.instance().getMinecraftServerInstance().func_71219_W() && entity instanceof EntityPlayer) || (this.props[3].getValue() && !(entity instanceof IMob) && !(entity instanceof IAnimals) && !(entity instanceof EntityPlayer));
    }
    
    public void onTaskStarted(final World world, final IGolemAPI golem, final Task task) {
        if (task.getEntity() instanceof EntityLivingBase && this.isValidTarget((EntityLivingBase)task.getEntity())) {
            ((EntityLiving)golem.getGolemEntity()).func_70624_b((EntityLivingBase)task.getEntity());
        }
    }
    
    public boolean onTaskCompletion(final World world, final IGolemAPI golem, final Task task) {
        task.setSuspended(true);
        return true;
    }
    
    public void tickSeal(final World world, final ISealEntity seal) {
        if (++this.ticks % 20 == 0) {
            final BlockPos sealPos = seal.getSealPos().pos;
            final AxisAlignedBB box = new AxisAlignedBB(sealPos).func_186662_g(24.0);
            final List<EntityLivingBase> targets = world.func_72872_a((Class)EntityLivingBase.class, box);
            targets.sort((entity1, entity2) -> (int)Math.signum(entity1.func_174831_c(sealPos) - entity2.func_174831_c(sealPos)));
            for (final EntityLivingBase entity : targets) {
                if (this.isValidTarget(entity)) {
                    final Task task = new Task(seal.getSealPos(), (Entity)entity);
                    task.setPriority(seal.getPriority());
                    task.setLifespan((short)10);
                    TaskHandler.addTask(world.field_73011_w.getDimension(), task);
                }
            }
        }
    }
    
    public ResourceLocation getSealIcon() {
        return SealAttack.ICON;
    }
    
    public int[] getGuiCategories() {
        return new int[] { 0, 4 };
    }
    
    public EnumGolemTrait[] getRequiredTags() {
        return new EnumGolemTrait[] { EnumGolemTrait.FIGHTER };
    }
    
    public EnumGolemTrait[] getForbiddenTags() {
        return null;
    }
    
    public Object returnContainer(final World world, final EntityPlayer player, final BlockPos pos, final EnumFacing face, final ISealEntity seal) {
        return ThaumicAugmentation.proxy.getSealContainer(world, player, pos, face, seal);
    }
    
    @SideOnly(Side.CLIENT)
    public Object returnGui(final World world, final EntityPlayer player, final BlockPos pos, final EnumFacing face, final ISealEntity seal) {
        return ThaumicAugmentation.proxy.getSealGUI(world, player, pos, face, seal);
    }
    
    public void onTaskSuspension(final World world, final Task task) {
    }
    
    public void onRemoval(final World world, final BlockPos pos, final EnumFacing face) {
    }
    
    public void readCustomNBT(final NBTTagCompound tag) {
    }
    
    public void writeCustomNBT(final NBTTagCompound tag) {
    }
    
    static {
        ICON = new ResourceLocation("thaumicaugmentation", "items/seal/seal_attack");
    }
}
